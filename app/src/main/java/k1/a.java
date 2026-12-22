package k1;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && a.class == obj.getClass();
    }

    public final int hashCode() {
        return a.class.hashCode();
    }

    public final String toString() {
        return a.class.getSimpleName();
    }
}
