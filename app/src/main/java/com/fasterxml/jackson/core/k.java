package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public abstract l createArrayNode();

    public abstract l createObjectNode();

    public l missingNode() {
        return null;
    }

    public l nullNode() {
        return null;
    }

    public abstract <T extends l> T readTree(JsonParser jsonParser) throws IOException;

    public abstract JsonParser treeAsTokens(l lVar);

    public abstract void writeTree(JsonGenerator jsonGenerator, l lVar) throws IOException;
}
