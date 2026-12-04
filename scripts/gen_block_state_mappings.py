import sys
from enum import EnumType
from pathlib import Path

from constants import MOD_ID, EarthMaterialBlockType, MetalType
from lib import write_json, get_gen_assets_dir


def write_enum_mapping(dest_dir: Path, block_name: str, enum_type: EnumType):
  variant_table = { }
  for variant in enum_type:
    variant_table[variant.name] = { "model": f"{MOD_ID}:{block_name}/{variant.name}" }
  write_json(dest_dir / f"{block_name}.json", {
    "forge_marker": 1,
    "variants": { "type": variant_table }
  })


def run_gen(dest_dir: Path):
  dest_dir.mkdir(parents=True, exist_ok=True)
  write_enum_mapping(dest_dir, "earth_material_block", EarthMaterialBlockType)
  write_enum_mapping(dest_dir, "metal_block", MetalType)


def get_default_dest_dir() -> Path:
  return get_gen_assets_dir(Path(__file__).parent) / "blockstates"


if __name__ == "__main__":
  run_gen(Path(sys.argv[1]) if len(sys.argv) >= 2 else get_default_dest_dir())
