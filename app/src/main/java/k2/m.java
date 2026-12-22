package k2;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f29899b;

    public m(List<androidx.camera.core.impl.g1> list, z0 z0Var) {
        this.f29898a = list;
        this.f29899b = z0Var;
    }

    public List a() {
        return this.f29898a;
    }

    public boolean b() {
        return this.f29899b.isAborted();
    }
}
