package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.e;
import com.fasterxml.jackson.databind.jsontype.f;
import com.fasterxml.jackson.databind.l;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ValueNode extends BaseJsonNode {
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.e
    public e _at(com.fasterxml.jackson.core.e eVar) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public abstract JsonToken asToken();

    @Override // com.fasterxml.jackson.databind.e
    public <T extends e> T deepCopy() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final ObjectNode findParent(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final List<e> findParents(String str, List<e> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final e findValue(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final List<e> findValues(String str, List<e> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final List<String> findValuesAsText(String str, List<String> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public final e get(int i10) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final boolean has(int i10) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final boolean hasNonNull(int i10) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.e
    public boolean isEmpty() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.databind.f.a, com.fasterxml.jackson.databind.f
    public void serializeWithType(JsonGenerator jsonGenerator, l lVar, f fVar) throws IOException {
        WritableTypeId writableTypeIdWriteTypePrefix = fVar.writeTypePrefix(jsonGenerator, fVar.typeId(this, asToken()));
        serialize(jsonGenerator, lVar);
        fVar.writeTypeSuffix(jsonGenerator, writableTypeIdWriteTypePrefix);
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public final e get(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final boolean has(String str) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.e
    public final boolean hasNonNull(String str) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public final e path(int i10) {
        return MissingNode.getInstance();
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public final e path(String str) {
        return MissingNode.getInstance();
    }
}
