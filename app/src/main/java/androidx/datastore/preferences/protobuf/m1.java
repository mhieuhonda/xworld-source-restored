package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtoSyntax f13466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f13468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s[] f13469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f13470e;

    public m1(ProtoSyntax protoSyntax, boolean z10, int[] iArr, s[] sVarArr, Object obj) {
        this.f13466a = protoSyntax;
        this.f13467b = z10;
        this.f13468c = iArr;
        this.f13469d = sVarArr;
        this.f13470e = (t0) y.b(obj, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.f13468c;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public t0 getDefaultInstance() {
        return this.f13470e;
    }

    public s[] getFields() {
        return this.f13469d;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public ProtoSyntax getSyntax() {
        return this.f13466a;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public boolean isMessageSetWireFormat() {
        return this.f13467b;
    }

    public static a newBuilder(int i10) {
        return new a(i10);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f13471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ProtoSyntax f13472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f13475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f13476f;

        public a() {
            this.f13475e = null;
            this.f13471a = new ArrayList();
        }

        public m1 build() {
            if (this.f13473c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f13472b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f13473c = true;
            Collections.sort(this.f13471a);
            return new m1(this.f13472b, this.f13474d, this.f13475e, (s[]) this.f13471a.toArray(new s[0]), this.f13476f);
        }

        public void withCheckInitialized(int[] iArr) {
            this.f13475e = iArr;
        }

        public void withDefaultInstance(Object obj) {
            this.f13476f = obj;
        }

        public void withField(s sVar) {
            if (this.f13473c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f13471a.add(sVar);
        }

        public void withMessageSetWireFormat(boolean z10) {
            this.f13474d = z10;
        }

        public void withSyntax(ProtoSyntax protoSyntax) {
            this.f13472b = (ProtoSyntax) y.b(protoSyntax, "syntax");
        }

        public a(int i10) {
            this.f13475e = null;
            this.f13471a = new ArrayList(i10);
        }
    }
}
