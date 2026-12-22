package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonParser;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NumericNode extends ValueNode {
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.e
    public final double asDouble() {
        return doubleValue();
    }

    @Override // com.fasterxml.jackson.databind.e
    public final int asInt() {
        return intValue();
    }

    @Override // com.fasterxml.jackson.databind.e
    public final long asLong() {
        return longValue();
    }

    @Override // com.fasterxml.jackson.databind.e
    public abstract String asText();

    @Override // com.fasterxml.jackson.databind.e
    public abstract BigInteger bigIntegerValue();

    @Override // com.fasterxml.jackson.databind.e
    public abstract boolean canConvertToInt();

    @Override // com.fasterxml.jackson.databind.e
    public abstract boolean canConvertToLong();

    @Override // com.fasterxml.jackson.databind.e
    public abstract BigDecimal decimalValue();

    @Override // com.fasterxml.jackson.databind.e
    public abstract double doubleValue();

    @Override // com.fasterxml.jackson.databind.e
    public final JsonNodeType getNodeType() {
        return JsonNodeType.NUMBER;
    }

    @Override // com.fasterxml.jackson.databind.e
    public abstract int intValue();

    public boolean isNaN() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.e
    public abstract long longValue();

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public abstract JsonParser.NumberType numberType();

    @Override // com.fasterxml.jackson.databind.e
    public abstract Number numberValue();

    @Override // com.fasterxml.jackson.databind.e
    public final double asDouble(double d10) {
        return doubleValue();
    }

    @Override // com.fasterxml.jackson.databind.e
    public final int asInt(int i10) {
        return intValue();
    }

    @Override // com.fasterxml.jackson.databind.e
    public final long asLong(long j10) {
        return longValue();
    }
}
