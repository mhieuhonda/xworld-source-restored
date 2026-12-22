package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends f1 {

    public class a implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z1 f2558a;

        public a(z1 z1Var) {
            this.f2558a = z1Var;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            this.f2558a.close();
        }

        @Override // n2.c
        public void onSuccess(Void r12) {
        }
    }

    @Override // androidx.camera.core.f1
    public z1 c(androidx.camera.core.impl.h2 h2Var) {
        return h2Var.acquireNextImage();
    }

    @Override // androidx.camera.core.f1
    public void e() {
    }

    @Override // androidx.camera.core.f1
    public void k(z1 z1Var) {
        n2.n.addCallback(d(z1Var), new a(z1Var), androidx.camera.core.impl.utils.executor.c.directExecutor());
    }
}
