package xyz.phanta.tconevo.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import st.evening.mc.prelude.api.data.inbt.ImmutableNbt;

import java.util.Map;

public enum TconEvoJsonUtils {
    ;

    // replicates libnine's questionable JSON-to-NBT behaviour for backwards-compatibility
    public static ImmutableNbt parseNbtL9(JsonElement dto) {
        if (dto.isJsonObject()) {
            return parseNbtCompoundL9(dto.getAsJsonObject());
        } else if (dto.isJsonArray()) {
            ImmutableList.Builder<ImmutableNbt> entries = ImmutableList.builder();
            for (JsonElement entry : dto.getAsJsonArray()) {
                entries.add(parseNbtL9(entry));
            }
            return new ImmutableNbt.List(entries.build());
        } else if (dto.isJsonPrimitive()) {
            JsonPrimitive primDto = dto.getAsJsonPrimitive();
            if (primDto.isNumber()) {
                return new ImmutableNbt.Int(primDto.getAsInt()); // note that we just assume any number is an integer
            } else if (primDto.isString()) {
                return new ImmutableNbt.String(primDto.getAsString());
            } else if (primDto.isBoolean()) {
                return new ImmutableNbt.Byte(primDto.getAsBoolean() ? (byte) 1 : 0);
            }
        }
        throw new IllegalArgumentException("Cannot parse NBT from JSON: " + new Gson().toJson(dto));
    }

    public static ImmutableNbt.Compound parseNbtCompoundL9(JsonObject dto) {
        ImmutableMap.Builder<String, ImmutableNbt> entries = ImmutableMap.builder();
        for (Map.Entry<String, JsonElement> entry : dto.entrySet()) {
            entries.put(entry.getKey(), parseNbtL9(entry.getValue()));
        }
        return new ImmutableNbt.Compound(entries.build());
    }
}
