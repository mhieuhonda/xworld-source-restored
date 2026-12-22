package androidx.camera.core.processing;

import androidx.camera.core.processing.SurfaceProcessorNode;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends SurfaceProcessorNode.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f3188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3189b;

    public c(p0 p0Var, List list) {
        if (p0Var == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f3188a = p0Var;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f3189b = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceProcessorNode.b) {
            SurfaceProcessorNode.b bVar = (SurfaceProcessorNode.b) obj;
            if (this.f3188a.equals(bVar.getSurfaceEdge()) && this.f3189b.equals(bVar.getOutConfigs())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.b
    public List<androidx.camera.core.processing.util.e> getOutConfigs() {
        return this.f3189b;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.b
    public p0 getSurfaceEdge() {
        return this.f3188a;
    }

    public int hashCode() {
        return ((this.f3188a.hashCode() ^ 1000003) * 1000003) ^ this.f3189b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f3188a + ", outConfigs=" + this.f3189b + "}";
    }
}
