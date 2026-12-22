package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FieldOptions$JSType implements y.c {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);

    public static final int JS_NORMAL_VALUE = 0;
    public static final int JS_NUMBER_VALUE = 2;
    public static final int JS_STRING_VALUE = 1;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$JSType.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$FieldOptions$JSType findValueByNumber(int i10) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13284a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$JSType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$JSType forNumber(int i10) {
        if (i10 == 0) {
            return JS_NORMAL;
        }
        if (i10 == 1) {
            return JS_STRING;
        }
        if (i10 != 2) {
            return null;
        }
        return JS_NUMBER;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13284a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$JSType valueOf(int i10) {
        return forNumber(i10);
    }
}
