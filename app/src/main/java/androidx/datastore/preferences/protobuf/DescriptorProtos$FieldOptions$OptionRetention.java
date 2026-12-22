package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FieldOptions$OptionRetention implements y.c {
    RETENTION_UNKNOWN(0),
    RETENTION_RUNTIME(1),
    RETENTION_SOURCE(2);

    public static final int RETENTION_RUNTIME_VALUE = 1;
    public static final int RETENTION_SOURCE_VALUE = 2;
    public static final int RETENTION_UNKNOWN_VALUE = 0;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionRetention.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$FieldOptions$OptionRetention findValueByNumber(int i10) {
            return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13285a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$OptionRetention(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$OptionRetention forNumber(int i10) {
        if (i10 == 0) {
            return RETENTION_UNKNOWN;
        }
        if (i10 == 1) {
            return RETENTION_RUNTIME;
        }
        if (i10 != 2) {
            return null;
        }
        return RETENTION_SOURCE;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13285a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$OptionRetention valueOf(int i10) {
        return forNumber(i10);
    }
}
