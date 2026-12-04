import json
from pathlib import Path
from typing import Any

from constants import MOD_ID

JsonObject = dict[str, Any]


def get_gen_assets_dir(scripts_dir: Path) -> Path:
  return scripts_dir / ".." / "src" / "main" / "resources_generated" / "assets" / MOD_ID


def write_json(dest_file: Path, dto: JsonObject):
  print(f"Writing file: {dest_file}")
  with dest_file.open("w") as dest_file_out:
    json.dump(dto, dest_file_out, indent=2)
