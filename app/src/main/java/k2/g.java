package k2;

import androidx.camera.core.z1;
import k2.t0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends t0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f29869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1 f29870b;

    public g(u0 u0Var, z1 z1Var) {
        if (u0Var == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f29869a = u0Var;
        if (z1Var == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f29870b = z1Var;
    }

    @Override // k2.t0.b
    public z1 a() {
        return this.f29870b;
    }

    @Override // k2.t0.b
    public u0 b() {
        return this.f29869a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0.b) {
            t0.b bVar = (t0.b) obj;
            if (this.f29869a.equals(bVar.b()) && this.f29870b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29869a.hashCode() ^ 1000003) * 1000003) ^ this.f29870b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f29869a + ", imageProxy=" + this.f29870b + "}";
    }
}
