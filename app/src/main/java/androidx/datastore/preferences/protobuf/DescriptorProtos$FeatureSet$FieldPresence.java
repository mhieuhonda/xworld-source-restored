package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$FieldPresence implements y.c {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$FieldPresence.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$FeatureSet$FieldPresence findValueByNumber(int i10) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13276a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$FieldPresence(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$FieldPresence forNumber(int i10) {
        if (i10 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i10 == 1) {
            return EXPLICIT;
        }
        if (i10 == 2) {
            return IMPLICIT;
        }
        if (i10 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13276a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i10) {
        return forNumber(i10);
    }
}
