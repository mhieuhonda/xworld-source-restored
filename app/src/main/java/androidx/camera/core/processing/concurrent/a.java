package androidx.camera.core.processing.concurrent;

import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;
import androidx.camera.core.processing.p0;
import java.util.List;
import t2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends DualSurfaceProcessorNode.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f3197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f3198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3199c;

    public a(p0 p0Var, p0 p0Var2, List list) {
        if (p0Var == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f3197a = p0Var;
        if (p0Var2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f3198b = p0Var2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f3199c = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DualSurfaceProcessorNode.b) {
            DualSurfaceProcessorNode.b bVar = (DualSurfaceProcessorNode.b) obj;
            if (this.f3197a.equals(bVar.getPrimarySurfaceEdge()) && this.f3198b.equals(bVar.getSecondarySurfaceEdge()) && this.f3199c.equals(bVar.getOutConfigs())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.b
    public List<c> getOutConfigs() {
        return this.f3199c;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.b
    public p0 getPrimarySurfaceEdge() {
        return this.f3197a;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.b
    public p0 getSecondarySurfaceEdge() {
        return this.f3198b;
    }

    public int hashCode() {
        return ((((this.f3197a.hashCode() ^ 1000003) * 1000003) ^ this.f3198b.hashCode()) * 1000003) ^ this.f3199c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f3197a + ", secondarySurfaceEdge=" + this.f3198b + ", outConfigs=" + this.f3199c + "}";
    }
}
