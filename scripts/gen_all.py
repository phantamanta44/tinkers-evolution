import sys
from pathlib import Path

import gen_block_models
import gen_item_models
import gen_block_state_mappings
import gen_metal_recipes
from lib import get_gen_assets_dir


def run_gen(dest_dir: Path):
  print("Generating block state mappings...")
  gen_block_state_mappings.run_gen(dest_dir / "blockstates")
  print()

  print("Generating block models...")
  gen_block_models.run_gen(dest_dir / "models" / "block")
  print()

  print("Generating item models...")
  gen_item_models.run_gen(dest_dir / "models" / "item")
  print()

  print("Generating recipes...")
  gen_metal_recipes.run_gen(dest_dir / "recipes")
  print()

  print("Done!")


if __name__ == "__main__":
  run_gen(Path(sys.argv[1]) if len(sys.argv) >= 2 else get_gen_assets_dir(Path(__file__).parent))
