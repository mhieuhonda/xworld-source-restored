package io.opencensus.trace;

import io.opencensus.common.Function;
import io.opencensus.internal.Utils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AttributeValue {

    public static abstract class AttributeValueBoolean extends AttributeValue {
        public static AttributeValue create(Boolean bool) {
            return new AutoValue_AttributeValue_AttributeValueBoolean((Boolean) Utils.checkNotNull(bool, "booleanValue"));
        }

        public abstract Boolean getBooleanValue();

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<Object, T> function4) {
            return function2.apply(getBooleanValue());
        }

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<? super Double, T> function4, Function<Object, T> function5) {
            return function2.apply(getBooleanValue());
        }
    }

    public static abstract class AttributeValueDouble extends AttributeValue {
        public static AttributeValue create(Double d10) {
            return new AutoValue_AttributeValue_AttributeValueDouble((Double) Utils.checkNotNull(d10, "doubleValue"));
        }

        public abstract Double getDoubleValue();

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<Object, T> function4) {
            return function4.apply(getDoubleValue());
        }

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<? super Double, T> function4, Function<Object, T> function5) {
            return function4.apply(getDoubleValue());
        }
    }

    public static abstract class AttributeValueLong extends AttributeValue {
        public static AttributeValue create(Long l10) {
            return new AutoValue_AttributeValue_AttributeValueLong((Long) Utils.checkNotNull(l10, "longValue"));
        }

        public abstract Long getLongValue();

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<Object, T> function4) {
            return function3.apply(getLongValue());
        }

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<? super Double, T> function4, Function<Object, T> function5) {
            return function3.apply(getLongValue());
        }
    }

    public static abstract class AttributeValueString extends AttributeValue {
        public static AttributeValue create(String str) {
            return new AutoValue_AttributeValue_AttributeValueString((String) Utils.checkNotNull(str, "stringValue"));
        }

        public abstract String getStringValue();

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<Object, T> function4) {
            return function.apply(getStringValue());
        }

        @Override // io.opencensus.trace.AttributeValue
        public final <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<? super Double, T> function4, Function<Object, T> function5) {
            return function.apply(getStringValue());
        }
    }

    public static AttributeValue booleanAttributeValue(boolean z10) {
        return AttributeValueBoolean.create(Boolean.valueOf(z10));
    }

    public static AttributeValue doubleAttributeValue(double d10) {
        return AttributeValueDouble.create(Double.valueOf(d10));
    }

    public static AttributeValue longAttributeValue(long j10) {
        return AttributeValueLong.create(Long.valueOf(j10));
    }

    public static AttributeValue stringAttributeValue(String str) {
        return AttributeValueString.create(str);
    }

    @Deprecated
    public abstract <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<Object, T> function4);

    public abstract <T> T match(Function<? super String, T> function, Function<? super Boolean, T> function2, Function<? super Long, T> function3, Function<? super Double, T> function4, Function<Object, T> function5);
}
