package com.alphawallet.app.web3j;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.math.BigInteger;
import lm.h2;

/* JADX INFO: loaded from: classes3.dex */
public class Uint256JsonAdapter implements JsonSerializer<h2>, JsonDeserializer<h2> {
    @Override // com.google.gson.JsonDeserializer
    public h2 deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement == null) {
            return new h2(1L);
        }
        String asString = jsonElement.getAsString();
        return asString != null ? new h2(new BigInteger(asString)) : new h2(1L);
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(h2 h2Var, Type type, JsonSerializationContext jsonSerializationContext) {
        BigInteger value = h2Var.getValue();
        if (value != null) {
            return JsonParser.parseString(value.toString());
        }
        return null;
    }
}
