package v;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public volatile String f46915Suddo;

    public c() {
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof c) {
            return this.f46915Suddo == null ? ((c) obj).f46915Suddo == null : this.f46915Suddo.equals(((c) obj).f46915Suddo);
        }
        return false;
    }

    public final int hashCode() {
        if (this.f46915Suddo == null) {
            return 0;
        }
        return this.f46915Suddo.hashCode();
    }

    public c(String str) {
        this.f46915Suddo = str;
    }
}
