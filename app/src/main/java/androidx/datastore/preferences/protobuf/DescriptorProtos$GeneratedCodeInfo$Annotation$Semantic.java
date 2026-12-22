package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;

/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic implements y.c {
    NONE(0),
    SET(1),
    ALIAS(2);

    public static final int ALIAS_VALUE = 2;
    public static final int NONE_VALUE = 0;
    public static final int SET_VALUE = 1;
    private static final y.d internalValueMap = new y.d() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.a
        @Override // androidx.datastore.preferences.protobuf.y.d
        public DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic findValueByNumber(int i10) {
            return DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements y.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y.e f13288a = new b();

        @Override // androidx.datastore.preferences.protobuf.y.e
        public boolean isInRange(int i10) {
            return DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.forNumber(i10) != null;
        }
    }

    DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic forNumber(int i10) {
        if (i10 == 0) {
            return NONE;
        }
        if (i10 == 1) {
            return SET;
        }
        if (i10 != 2) {
            return null;
        }
        return ALIAS;
    }

    public static y.d internalGetValueMap() {
        return internalValueMap;
    }

    public static y.e internalGetVerifier() {
        return b.f13288a;
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic valueOf(int i10) {
        return forNumber(i10);
    }
}
