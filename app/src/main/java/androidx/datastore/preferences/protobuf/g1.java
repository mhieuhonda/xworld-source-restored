package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f13374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f13376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13377d;

    public g1(t0 t0Var, String str, Object[] objArr) {
        this.f13374a = t0Var;
        this.f13375b = str;
        this.f13376c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f13377d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f13377d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    public Object[] a() {
        return this.f13376c;
    }

    public String b() {
        return this.f13375b;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public t0 getDefaultInstance() {
        return this.f13374a;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public ProtoSyntax getSyntax() {
        int i10 = this.f13377d;
        return (i10 & 1) != 0 ? ProtoSyntax.PROTO2 : (i10 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public boolean isMessageSetWireFormat() {
        return (this.f13377d & 2) == 2;
    }
}
