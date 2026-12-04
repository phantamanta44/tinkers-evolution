import sys
from pathlib import Path

from constants import MOD_ID, MetalForm, MetalType
from lib import JsonObject, write_json, get_gen_assets_dir


def get_metal_item_ore(type: MetalType, form: MetalForm) -> JsonObject:
  return { "type": "forge:ore_dict", "ore": f"{form.ore_prefix}{type.ore_suffix}" }


def get_metal_block_ore(type: MetalType) -> JsonObject:
  return { "type": "forge:ore_dict", "ore": f"block{type.ore_suffix}" }


def get_metal_item(type: MetalType, form: MetalForm, count: int) -> JsonObject:
  return { "item": f"{MOD_ID}:metal", "count": count, "data": type.meta * len(MetalForm) + form.meta }


def get_metal_block(type: MetalType, count: int) -> JsonObject:
  return { "item": f"{MOD_ID}:metal_block", "count": count, "data": type.meta }


def write_shaped(dest_file: Path, pattern: list[str], key: dict[str, JsonObject], result: JsonObject):
  write_json(dest_file, { "type": "forge:ore_shaped", "pattern": pattern, "key": key, "result": result })


def write_shapeless(dest_file: Path, ingredients: list[JsonObject], result: JsonObject):
  write_json(dest_file, { "type": "forge:ore_shapeless", "ingredients": ingredients, "result": result })


def run_gen(dest_dir: Path):
  dest_dir.mkdir(parents=True, exist_ok=True)
  for mtype in MetalType:
    # ingot <-> nugget
    write_shapeless(dest_dir / f"metal_nugget_split_{mtype.name}.json",
                    [get_metal_item_ore(mtype, MetalForm.ingot)],
                    get_metal_item(mtype, MetalForm.nugget, 9))
    write_shaped(dest_dir / f"metal_nugget_join_{mtype.name}.json",
                 ["nnn", "nnn", "nnn"],
                 { "n": get_metal_item_ore(mtype, MetalForm.nugget) },
                 get_metal_item(mtype, MetalForm.ingot, 1))

    # ingot <-> block
    write_shapeless(dest_dir / f"metal_block_split_{mtype.name}.json",
                    [get_metal_block_ore(mtype)],
                    get_metal_item(mtype, MetalForm.ingot, 9))
    write_shaped(dest_dir / f"metal_block_join_{mtype.name}.json",
                 ["iii", "iii", "iii"],
                 { "i": get_metal_item_ore(mtype, MetalForm.ingot) },
                 get_metal_block(mtype, 1))

    # ingot -> gear
    write_shaped(dest_dir / f"metal_gear_{mtype.name}.json",
                 [" i ", "i i", " i "],
                 { "i": get_metal_item_ore(mtype, MetalForm.ingot) },
                 get_metal_item(mtype, MetalForm.gear, 1))
    pass


def get_default_dest_dir() -> Path:
  return get_gen_assets_dir(Path(__file__).parent) / "recipes"


if __name__ == "__main__":
  run_gen(Path(sys.argv[1]) if len(sys.argv) >= 2 else get_default_dest_dir())
