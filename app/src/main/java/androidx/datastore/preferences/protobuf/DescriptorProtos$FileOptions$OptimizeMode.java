package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FileOptions$OptimizeMode implements y.c {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);

    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FileOptions$OptimizeMode.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$FileOptions$OptimizeMode findValueByNumber(int i10) {
            return DescriptorProtos$FileOptions$OptimizeMode.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13287a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$FileOptions$OptimizeMode.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FileOptions$OptimizeMode(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FileOptions$OptimizeMode forNumber(int i10) {
        if (i10 == 1) {
            return SPEED;
        }
        if (i10 == 2) {
            return CODE_SIZE;
        }
        if (i10 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13287a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FileOptions$OptimizeMode valueOf(int i10) {
        return forNumber(i10);
    }
}
