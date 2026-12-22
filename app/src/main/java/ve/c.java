package ve;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Cloneable {
    public static final c DEFAULT = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47116b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47117a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47118b = -1;

        public c build() {
            return new c(this.f47117a, this.f47118b);
        }

        public a setMaxHeaderCount(int i10) {
            this.f47118b = i10;
            return this;
        }

        public a setMaxLineLength(int i10) {
            this.f47117a = i10;
            return this;
        }
    }

    public c(int i10, int i11) {
        this.f47115a = i10;
        this.f47116b = i11;
    }

    public static a copy(c cVar) {
        jf.a.notNull(cVar, "Message constraints");
        return new a().setMaxHeaderCount(cVar.getMaxHeaderCount()).setMaxLineLength(cVar.getMaxLineLength());
    }

    public static a custom() {
        return new a();
    }

    public static c lineLen(int i10) {
        return new c(jf.a.notNegative(i10, "Max line length"), -1);
    }

    public int getMaxHeaderCount() {
        return this.f47116b;
    }

    public int getMaxLineLength() {
        return this.f47115a;
    }

    public String toString() {
        return "[maxLineLength=" + this.f47115a + ", maxHeaderCount=" + this.f47116b + "]";
    }

    public c clone() throws CloneNotSupportedException {
        return (c) super.clone();
    }
}
