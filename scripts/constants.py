from collections import namedtuple
from enum import Enum

MOD_ID: str = "tconevo"


class EarthMaterialBlockType(Enum):
  def __init__(self, meta: int):
    self.meta = meta

  pink_slimy_mud = 0


class MetalType(Enum):
  def __init__(self, meta: int, ore_suffix: str):
    self.meta = meta
    self.ore_suffix = ore_suffix

  wyvern_metal = 0, "WyvernMetal"
  draconic_metal = 1, "DraconicMetal"
  chaotic_metal = 2, "ChaoticMetal"
  essence_metal = 3, "EssenceMetal"
  primal_metal = 4, "Primordial"
  bound_metal = 5, "BoundMetal"
  sentient_metal = 6, "SentientMetal"
  energetic_metal = 7, "Energium"
  universal_metal = 8, "UUMatter"


class MetalForm(Enum):
  def __init__(self, meta: int, ore_prefix: str):
    self.meta = meta
    self.ore_prefix = ore_prefix

  ingot = 0, "ingot"
  dust = 1, "dust"
  nugget = 2, "nugget"
  plate = 3, "plate"
  gear = 4, "gear"


class EdibleType(Enum):
  def __init__(self, meta: int):
    self.meta = meta

  meat_ingot_raw = 0
  meat_ingot_cooked = 1


class MaterialType(Enum):
  def __init__(self, meta: int):
    self.meta = meta

  coalescence_matrix = 0
  pink_slime_crystal = 1
  artifact_unsealer = 2
  wide_lens = 3
