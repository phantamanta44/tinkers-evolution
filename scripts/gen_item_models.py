import sys
from enum import EnumType
from pathlib import Path
from typing import Optional

from constants import MOD_ID, EarthMaterialBlockType, EdibleType, MaterialType, MetalForm, MetalType
from lib import write_json, get_gen_assets_dir


def write_enum_block_models(dest_dir: Path, block_name: str, enum_type: EnumType):
  sub_dir = dest_dir / block_name
  sub_dir.mkdir(exist_ok=True)
  for variant in enum_type:
    write_json(sub_dir / f"{variant.name}.json", { "parent": f"{MOD_ID}:block/{block_name}/{variant.name}" })


def write_enum2_models(dest_dir: Path, item_name: str, enum1_type: EnumType, enum2_type: EnumType):
  sub_dir = dest_dir / item_name
  sub_dir.mkdir(exist_ok=True)
  for variant in enum1_type:
    sub_sub_dir = sub_dir / variant.name
    sub_sub_dir.mkdir(exist_ok=True)
    for sub_variant in enum2_type:
      write_json(sub_sub_dir / f"{sub_variant.name}.json", {
        "parent": "item/generated",
        "textures": {
          "layer0": f"{MOD_ID}:items/{item_name}/{sub_variant.name}/{variant.name}"
        }
      })


def write_enum_models(dest_dir: Path, item_name: str, enum_type: EnumType):
  sub_dir = dest_dir / item_name
  sub_dir.mkdir(exist_ok=True)
  for variant in enum_type:
    write_json(sub_dir / f"{variant.name}.json", {
      "parent": "item/generated",
      "textures": {
        "layer0": f"{MOD_ID}:items/{variant.name}"
      }
    })


def run_gen(dest_dir: Path):
  dest_dir.mkdir(parents=True, exist_ok=True)
  write_enum_block_models(dest_dir, "earth_material_block", EarthMaterialBlockType)
  write_enum_block_models(dest_dir, "metal_block", MetalType)
  write_enum2_models(dest_dir, "metal", MetalType, MetalForm)
  write_enum_models(dest_dir, "edible", EdibleType)
  write_enum_models(dest_dir, "material", MaterialType)


def get_default_dest_dir() -> Path:
  return get_gen_assets_dir(Path(__file__).parent) / "models" / "item"


if __name__ == "__main__":
  run_gen(Path(sys.argv[1]) if len(sys.argv) >= 2 else get_default_dest_dir())
