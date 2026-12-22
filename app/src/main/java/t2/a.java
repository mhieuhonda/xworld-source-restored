package t2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.util.e f45823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.processing.util.e f45824b;

    public a(androidx.camera.core.processing.util.e eVar, androidx.camera.core.processing.util.e eVar2) {
        if (eVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f45823a = eVar;
        if (eVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f45824b = eVar2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f45823a.equals(cVar.getPrimaryOutConfig()) && this.f45824b.equals(cVar.getSecondaryOutConfig())) {
                return true;
            }
        }
        return false;
    }

    @Override // t2.c
    public androidx.camera.core.processing.util.e getPrimaryOutConfig() {
        return this.f45823a;
    }

    @Override // t2.c
    public androidx.camera.core.processing.util.e getSecondaryOutConfig() {
        return this.f45824b;
    }

    public int hashCode() {
        return ((this.f45823a.hashCode() ^ 1000003) * 1000003) ^ this.f45824b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f45823a + ", secondaryOutConfig=" + this.f45824b + "}";
    }
}
