package io.opencensus.trace;

import io.opencensus.trace.AttributeValue;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_AttributeValue_AttributeValueDouble extends AttributeValue.AttributeValueDouble {
    private final Double doubleValue;

    public AutoValue_AttributeValue_AttributeValueDouble(Double d10) {
        if (d10 == null) {
            throw new NullPointerException("Null doubleValue");
        }
        this.doubleValue = d10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AttributeValue.AttributeValueDouble) {
            return this.doubleValue.equals(((AttributeValue.AttributeValueDouble) obj).getDoubleValue());
        }
        return false;
    }

    @Override // io.opencensus.trace.AttributeValue.AttributeValueDouble
    public Double getDoubleValue() {
        return this.doubleValue;
    }

    public int hashCode() {
        return this.doubleValue.hashCode() ^ 1000003;
    }

    public String toString() {
        return "AttributeValueDouble{doubleValue=" + this.doubleValue + "}";
    }
}
