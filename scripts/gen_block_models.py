import sys
from enum import EnumType
from pathlib import Path
from typing import Optional

from constants import MOD_ID, EarthMaterialBlockType, MetalType
from lib import write_json, get_gen_assets_dir


def write_enum_models(dest_dir: Path, block_name: str, tex_dir: Optional[str], enum_type: EnumType):
  sub_dir = dest_dir / block_name
  sub_dir.mkdir(exist_ok=True)
  for variant in enum_type:
    write_json(sub_dir / f"{variant.name}.json", {
      "parent": "block/cube_all",
      "textures": {
        "all": f"{MOD_ID}:blocks/{tex_dir}/{variant.name}" if tex_dir else f"{MOD_ID}:blocks/{variant.name}"
      }
    })


def run_gen(dest_dir: Path):
  dest_dir.mkdir(parents=True, exist_ok=True)
  write_enum_models(dest_dir, "earth_material_block", None, EarthMaterialBlockType)
  write_enum_models(dest_dir, "metal_block", "metal", MetalType)


def get_default_dest_dir() -> Path:
  return get_gen_assets_dir(Path(__file__).parent) / "models" / "block"


if __name__ == "__main__":
  run_gen(Path(sys.argv[1]) if len(sys.argv) >= 2 else get_default_dest_dir())
