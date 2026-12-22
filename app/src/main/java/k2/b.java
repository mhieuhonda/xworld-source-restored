package k2;

import android.util.Size;
import androidx.camera.core.a2;
import java.util.List;
import k2.x;

/* JADX INFO: loaded from: classes.dex */
public final class b extends x.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Size f29832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f29834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f29836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.core.processing.u f29837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.camera.core.processing.u f29838l;

    public b(Size size, int i10, List list, boolean z10, a2 a2Var, j0 j0Var, androidx.camera.core.processing.u uVar, androidx.camera.core.processing.u uVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f29832f = size;
        this.f29833g = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f29834h = list;
        this.f29835i = z10;
        this.f29836j = j0Var;
        if (uVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f29837k = uVar;
        if (uVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f29838l = uVar2;
    }

    @Override // k2.x.c
    public androidx.camera.core.processing.u b() {
        return this.f29838l;
    }

    @Override // k2.x.c
    public a2 c() {
        return null;
    }

    @Override // k2.x.c
    public int d() {
        return this.f29833g;
    }

    @Override // k2.x.c
    public List e() {
        return this.f29834h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x.c) {
            x.c cVar = (x.c) obj;
            if (this.f29832f.equals(cVar.k()) && this.f29833g == cVar.d() && this.f29834h.equals(cVar.e()) && this.f29835i == cVar.m()) {
                cVar.c();
                j0 j0Var = this.f29836j;
                if (j0Var != null ? j0Var.equals(cVar.f()) : cVar.f() == null) {
                    if (this.f29837k.equals(cVar.h()) && this.f29838l.equals(cVar.b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // k2.x.c
    public j0 f() {
        return this.f29836j;
    }

    @Override // k2.x.c
    public androidx.camera.core.processing.u h() {
        return this.f29837k;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f29832f.hashCode() ^ 1000003) * 1000003) ^ this.f29833g) * 1000003) ^ this.f29834h.hashCode()) * 1000003) ^ (this.f29835i ? 1231 : 1237)) * (-721379959);
        j0 j0Var = this.f29836j;
        return ((((iHashCode ^ (j0Var == null ? 0 : j0Var.hashCode())) * 1000003) ^ this.f29837k.hashCode()) * 1000003) ^ this.f29838l.hashCode();
    }

    @Override // k2.x.c
    public Size k() {
        return this.f29832f;
    }

    @Override // k2.x.c
    public boolean m() {
        return this.f29835i;
    }

    public String toString() {
        return "In{size=" + this.f29832f + ", inputFormat=" + this.f29833g + ", outputFormats=" + this.f29834h + ", virtualCamera=" + this.f29835i + ", imageReaderProxyProvider=" + ((Object) null) + ", postviewSettings=" + this.f29836j + ", requestEdge=" + this.f29837k + ", errorEdge=" + this.f29838l + "}";
    }
}
