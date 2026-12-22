package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2775a;

    public m(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f2775a = obj;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a2) {
            return this.f2775a.equals(((a2) obj).getValue());
        }
        return false;
    }

    @Override // androidx.camera.core.impl.a2
    public Object getValue() {
        return this.f2775a;
    }

    public int hashCode() {
        return this.f2775a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f2775a + "}";
    }
}
