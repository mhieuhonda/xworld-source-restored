package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$ExtensionRangeOptions$VerificationState implements y.c {
    DECLARATION(0),
    UNVERIFIED(1);

    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$ExtensionRangeOptions$VerificationState.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$ExtensionRangeOptions$VerificationState findValueByNumber(int i10) {
            return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13274a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i10) != null;
        }
    }

    DescriptorProtos$ExtensionRangeOptions$VerificationState(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$ExtensionRangeOptions$VerificationState forNumber(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 != 1) {
            return null;
        }
        return UNVERIFIED;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13274a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$ExtensionRangeOptions$VerificationState valueOf(int i10) {
        return forNumber(i10);
    }
}
