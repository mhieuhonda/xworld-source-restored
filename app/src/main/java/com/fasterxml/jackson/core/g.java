package com.fasterxml.jackson.core;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends k implements m {
    @Override // com.fasterxml.jackson.core.k
    public abstract l createArrayNode();

    @Override // com.fasterxml.jackson.core.k
    public abstract l createObjectNode();

    public JsonFactory getFactory() {
        return getJsonFactory();
    }

    @Deprecated
    public JsonFactory getJsonFactory() {
        return getFactory();
    }

    @Override // com.fasterxml.jackson.core.k
    public abstract <T extends l> T readTree(JsonParser jsonParser) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, com.fasterxml.jackson.core.type.a aVar) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, com.fasterxml.jackson.core.type.b bVar) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, com.fasterxml.jackson.core.type.a aVar) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, com.fasterxml.jackson.core.type.b bVar) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, Class<T> cls) throws IOException;

    @Override // com.fasterxml.jackson.core.k
    public abstract JsonParser treeAsTokens(l lVar);

    public abstract <T> T treeToValue(l lVar, Class<T> cls) throws JsonProcessingException;

    @Override // com.fasterxml.jackson.core.m
    public abstract Version version();

    @Override // com.fasterxml.jackson.core.k
    public abstract void writeTree(JsonGenerator jsonGenerator, l lVar) throws IOException;

    public abstract void writeValue(JsonGenerator jsonGenerator, Object obj) throws IOException;
}
