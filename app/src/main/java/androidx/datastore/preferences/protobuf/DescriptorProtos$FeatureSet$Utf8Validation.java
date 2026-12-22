package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$Utf8Validation implements y.c {
    UTF8_VALIDATION_UNKNOWN(0),
    VERIFY(2),
    NONE(3);

    public static final int NONE_VALUE = 3;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final int VERIFY_VALUE = 2;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$Utf8Validation.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$FeatureSet$Utf8Validation findValueByNumber(int i10) {
            return DescriptorProtos$FeatureSet$Utf8Validation.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13280a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$FeatureSet$Utf8Validation.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$Utf8Validation(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$Utf8Validation forNumber(int i10) {
        if (i10 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i10 == 2) {
            return VERIFY;
        }
        if (i10 != 3) {
            return null;
        }
        return NONE;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13280a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$Utf8Validation valueOf(int i10) {
        return forNumber(i10);
    }
}
