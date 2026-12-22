package xi;

import cj.h;

/* JADX INFO: loaded from: classes7.dex */
public class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cj.d f47746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47747b;

    public d(cj.d dVar, Object obj) {
        this.f47746a = dVar;
        this.f47747b = obj;
    }

    @Override // cj.h
    public void evaluate() throws Throwable {
        this.f47746a.invokeExplosively(this.f47747b, new Object[0]);
    }
}
