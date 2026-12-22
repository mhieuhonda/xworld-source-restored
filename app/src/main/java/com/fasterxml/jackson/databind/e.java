package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.MissingNode;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends f.a implements com.fasterxml.jackson.core.l, Iterable {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18094a;

        static {
            int[] iArr = new int[JsonNodeType.values().length];
            f18094a = iArr;
            try {
                iArr[JsonNodeType.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18094a[JsonNodeType.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18094a[JsonNodeType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public abstract e _at(com.fasterxml.jackson.core.e eVar);

    public <T> T _reportRequiredViolation(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends e> T _this() {
        return this;
    }

    public boolean asBoolean(boolean z10) {
        return z10;
    }

    public double asDouble(double d10) {
        return d10;
    }

    public int asInt(int i10) {
        return i10;
    }

    public long asLong(long j10) {
        return j10;
    }

    public abstract String asText();

    public String asText(String str) {
        String strAsText = asText();
        return strAsText == null ? str : strAsText;
    }

    @Override // com.fasterxml.jackson.core.l
    public abstract /* synthetic */ JsonToken asToken();

    public BigInteger bigIntegerValue() {
        return BigInteger.ZERO;
    }

    public byte[] binaryValue() throws IOException {
        return null;
    }

    public boolean booleanValue() {
        return false;
    }

    public boolean canConvertToExactIntegral() {
        return isIntegralNumber();
    }

    public boolean canConvertToInt() {
        return false;
    }

    public boolean canConvertToLong() {
        return false;
    }

    public BigDecimal decimalValue() {
        return BigDecimal.ZERO;
    }

    public abstract <T extends e> T deepCopy();

    public double doubleValue() {
        return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
    }

    public Iterator<e> elements() {
        return com.fasterxml.jackson.databind.util.g.emptyIterator();
    }

    public abstract boolean equals(Object obj);

    public boolean equals(Comparator<e> comparator, e eVar) {
        return comparator.compare(this, eVar) == 0;
    }

    @Override // com.fasterxml.jackson.core.l
    public Iterator<String> fieldNames() {
        return com.fasterxml.jackson.databind.util.g.emptyIterator();
    }

    public Iterator<Map.Entry<String, e>> fields() {
        return com.fasterxml.jackson.databind.util.g.emptyIterator();
    }

    public abstract e findParent(String str);

    public final List<e> findParents(String str) {
        List<e> listFindParents = findParents(str, null);
        return listFindParents == null ? Collections.EMPTY_LIST : listFindParents;
    }

    public abstract List<e> findParents(String str, List<e> list);

    public abstract e findPath(String str);

    public abstract e findValue(String str);

    public final List<e> findValues(String str) {
        List<e> listFindValues = findValues(str, null);
        return listFindValues == null ? Collections.EMPTY_LIST : listFindValues;
    }

    public abstract List<e> findValues(String str, List<e> list);

    public final List<String> findValuesAsText(String str) {
        List<String> listFindValuesAsText = findValuesAsText(str, null);
        return listFindValuesAsText == null ? Collections.EMPTY_LIST : listFindValuesAsText;
    }

    public abstract List<String> findValuesAsText(String str, List<String> list);

    public float floatValue() {
        return 0.0f;
    }

    @Override // com.fasterxml.jackson.core.l
    public abstract e get(int i10);

    @Override // com.fasterxml.jackson.core.l
    public e get(String str) {
        return null;
    }

    public abstract JsonNodeType getNodeType();

    public boolean has(String str) {
        return get(str) != null;
    }

    public boolean hasNonNull(String str) {
        e eVar = get(str);
        return (eVar == null || eVar.isNull()) ? false : true;
    }

    public int intValue() {
        return 0;
    }

    @Override // com.fasterxml.jackson.core.l
    public boolean isArray() {
        return false;
    }

    public boolean isBigDecimal() {
        return false;
    }

    public boolean isBigInteger() {
        return false;
    }

    public final boolean isBinary() {
        return getNodeType() == JsonNodeType.BINARY;
    }

    public final boolean isBoolean() {
        return getNodeType() == JsonNodeType.BOOLEAN;
    }

    @Override // com.fasterxml.jackson.core.l
    public final boolean isContainerNode() {
        JsonNodeType nodeType = getNodeType();
        return nodeType == JsonNodeType.OBJECT || nodeType == JsonNodeType.ARRAY;
    }

    public boolean isDouble() {
        return false;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isFloat() {
        return false;
    }

    public boolean isFloatingPointNumber() {
        return false;
    }

    public boolean isInt() {
        return false;
    }

    public boolean isIntegralNumber() {
        return false;
    }

    public boolean isLong() {
        return false;
    }

    @Override // com.fasterxml.jackson.core.l
    public boolean isMissingNode() {
        return false;
    }

    public final boolean isNull() {
        return getNodeType() == JsonNodeType.NULL;
    }

    public final boolean isNumber() {
        return getNodeType() == JsonNodeType.NUMBER;
    }

    @Override // com.fasterxml.jackson.core.l
    public boolean isObject() {
        return false;
    }

    public final boolean isPojo() {
        return getNodeType() == JsonNodeType.POJO;
    }

    public boolean isShort() {
        return false;
    }

    public final boolean isTextual() {
        return getNodeType() == JsonNodeType.STRING;
    }

    @Override // com.fasterxml.jackson.core.l
    public final boolean isValueNode() {
        int i10 = a.f18094a[getNodeType().ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    @Override // java.lang.Iterable
    public final Iterator<e> iterator() {
        return elements();
    }

    public long longValue() {
        return 0L;
    }

    @Override // com.fasterxml.jackson.core.l
    public abstract /* synthetic */ JsonParser.NumberType numberType();

    public Number numberValue() {
        return null;
    }

    @Override // com.fasterxml.jackson.core.l
    public abstract e path(int i10);

    @Override // com.fasterxml.jackson.core.l
    public abstract e path(String str);

    public <T extends e> T require() throws IllegalArgumentException {
        return (T) _this();
    }

    public <T extends e> T requireNonNull() throws IllegalArgumentException {
        return (T) _this();
    }

    public e required(String str) throws IllegalArgumentException {
        return (e) _reportRequiredViolation("Node of type `%s` has no fields", getClass().getName());
    }

    public e requiredAt(String str) throws IllegalArgumentException {
        return requiredAt(com.fasterxml.jackson.core.e.compile(str));
    }

    @Override // com.fasterxml.jackson.databind.f.a, com.fasterxml.jackson.databind.f
    public abstract /* synthetic */ void serialize(JsonGenerator jsonGenerator, l lVar) throws IOException;

    @Override // com.fasterxml.jackson.databind.f.a, com.fasterxml.jackson.databind.f
    public abstract /* synthetic */ void serializeWithType(JsonGenerator jsonGenerator, l lVar, com.fasterxml.jackson.databind.jsontype.f fVar) throws IOException;

    public short shortValue() {
        return (short) 0;
    }

    @Override // com.fasterxml.jackson.core.l
    public int size() {
        return 0;
    }

    public String textValue() {
        return null;
    }

    public String toPrettyString() {
        return toString();
    }

    public abstract String toString();

    @Override // com.fasterxml.jackson.core.l
    public abstract /* synthetic */ JsonParser traverse();

    @Override // com.fasterxml.jackson.core.l
    public abstract /* synthetic */ JsonParser traverse(com.fasterxml.jackson.core.g gVar);

    public <T extends e> T with(String str) {
        throw new UnsupportedOperationException("JsonNode not of type ObjectNode (but " + getClass().getName() + "), cannot call with() on it");
    }

    public <T extends e> T withArray(String str) {
        throw new UnsupportedOperationException("JsonNode not of type ObjectNode (but " + getClass().getName() + "), cannot call withArray() on it");
    }

    public boolean asBoolean() {
        return asBoolean(false);
    }

    public double asDouble() {
        return asDouble(androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);
    }

    public int asInt() {
        return asInt(0);
    }

    public long asLong() {
        return asLong(0L);
    }

    public boolean has(int i10) {
        return get(i10) != null;
    }

    public e required(int i10) throws IllegalArgumentException {
        return (e) _reportRequiredViolation("Node of type `%s` has no indexed values", getClass().getName());
    }

    public final e requiredAt(com.fasterxml.jackson.core.e eVar) throws IllegalArgumentException {
        e eVar_at = this;
        for (com.fasterxml.jackson.core.e eVarTail = eVar; !eVarTail.matches(); eVarTail = eVarTail.tail()) {
            eVar_at = eVar_at._at(eVarTail);
            if (eVar_at == null) {
                _reportRequiredViolation("No node at '%s' (unmatched part: '%s')", eVar, eVarTail);
            }
        }
        return eVar_at;
    }

    @Override // com.fasterxml.jackson.core.l
    public final e at(com.fasterxml.jackson.core.e eVar) {
        if (eVar.matches()) {
            return this;
        }
        e eVar_at = _at(eVar);
        if (eVar_at == null) {
            return MissingNode.getInstance();
        }
        return eVar_at.at(eVar.tail());
    }

    public boolean hasNonNull(int i10) {
        e eVar = get(i10);
        return (eVar == null || eVar.isNull()) ? false : true;
    }

    @Override // com.fasterxml.jackson.core.l
    public final e at(String str) {
        return at(com.fasterxml.jackson.core.e.compile(str));
    }
}
