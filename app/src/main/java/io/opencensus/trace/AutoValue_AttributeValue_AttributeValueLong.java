package io.opencensus.trace;

import io.opencensus.trace.AttributeValue;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_AttributeValue_AttributeValueLong extends AttributeValue.AttributeValueLong {
    private final Long longValue;

    public AutoValue_AttributeValue_AttributeValueLong(Long l10) {
        if (l10 == null) {
            throw new NullPointerException("Null longValue");
        }
        this.longValue = l10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AttributeValue.AttributeValueLong) {
            return this.longValue.equals(((AttributeValue.AttributeValueLong) obj).getLongValue());
        }
        return false;
    }

    @Override // io.opencensus.trace.AttributeValue.AttributeValueLong
    public Long getLongValue() {
        return this.longValue;
    }

    public int hashCode() {
        return this.longValue.hashCode() ^ 1000003;
    }

    public String toString() {
        return "AttributeValueLong{longValue=" + this.longValue + "}";
    }
}
