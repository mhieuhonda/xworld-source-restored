package k2;

import java.util.List;
import k2.t0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends t0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.u f29863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.processing.u f29864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f29866d;

    public f(androidx.camera.core.processing.u uVar, androidx.camera.core.processing.u uVar2, int i10, List list) {
        if (uVar == null) {
            throw new NullPointerException("Null edge");
        }
        this.f29863a = uVar;
        if (uVar2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f29864b = uVar2;
        this.f29865c = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f29866d = list;
    }

    @Override // k2.t0.a
    public androidx.camera.core.processing.u a() {
        return this.f29863a;
    }

    @Override // k2.t0.a
    public int b() {
        return this.f29865c;
    }

    @Override // k2.t0.a
    public List c() {
        return this.f29866d;
    }

    @Override // k2.t0.a
    public androidx.camera.core.processing.u d() {
        return this.f29864b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0.a) {
            t0.a aVar = (t0.a) obj;
            if (this.f29863a.equals(aVar.a()) && this.f29864b.equals(aVar.d()) && this.f29865c == aVar.b() && this.f29866d.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f29863a.hashCode() ^ 1000003) * 1000003) ^ this.f29864b.hashCode()) * 1000003) ^ this.f29865c) * 1000003) ^ this.f29866d.hashCode();
    }

    public String toString() {
        return "In{edge=" + this.f29863a + ", postviewEdge=" + this.f29864b + ", inputFormat=" + this.f29865c + ", outputFormats=" + this.f29866d + "}";
    }
}
