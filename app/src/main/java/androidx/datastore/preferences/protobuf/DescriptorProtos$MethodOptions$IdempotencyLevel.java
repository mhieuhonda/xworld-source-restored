package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$MethodOptions$IdempotencyLevel implements y.c {
    IDEMPOTENCY_UNKNOWN(0),
    NO_SIDE_EFFECTS(1),
    IDEMPOTENT(2);

    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$MethodOptions$IdempotencyLevel.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$MethodOptions$IdempotencyLevel findValueByNumber(int i10) {
            return DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13289a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i10) != null;
        }
    }

    DescriptorProtos$MethodOptions$IdempotencyLevel(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$MethodOptions$IdempotencyLevel forNumber(int i10) {
        if (i10 == 0) {
            return IDEMPOTENCY_UNKNOWN;
        }
        if (i10 == 1) {
            return NO_SIDE_EFFECTS;
        }
        if (i10 != 2) {
            return null;
        }
        return IDEMPOTENT;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13289a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$MethodOptions$IdempotencyLevel valueOf(int i10) {
        return forNumber(i10);
    }
}
