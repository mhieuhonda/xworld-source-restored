package ve;

import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes7.dex */
public class a implements Cloneable {
    public static final a DEFAULT = new C0695a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Charset f47105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CodingErrorAction f47106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CodingErrorAction f47107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f47108f;

    /* JADX INFO: renamed from: ve.a$a, reason: collision with other inner class name */
    public static class C0695a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47110b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Charset f47111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CodingErrorAction f47112d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CodingErrorAction f47113e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f47114f;

        public a build() {
            Charset charset = this.f47111c;
            if (charset == null && (this.f47112d != null || this.f47113e != null)) {
                charset = org.apache.http.b.ASCII;
            }
            Charset charset2 = charset;
            int i10 = this.f47109a;
            if (i10 <= 0) {
                i10 = 8192;
            }
            int i11 = i10;
            int i12 = this.f47110b;
            return new a(i11, i12 >= 0 ? i12 : i11, charset2, this.f47112d, this.f47113e, this.f47114f);
        }

        public C0695a setBufferSize(int i10) {
            this.f47109a = i10;
            return this;
        }

        public C0695a setCharset(Charset charset) {
            this.f47111c = charset;
            return this;
        }

        public C0695a setFragmentSizeHint(int i10) {
            this.f47110b = i10;
            return this;
        }

        public C0695a setMalformedInputAction(CodingErrorAction codingErrorAction) {
            this.f47112d = codingErrorAction;
            if (codingErrorAction != null && this.f47111c == null) {
                this.f47111c = org.apache.http.b.ASCII;
            }
            return this;
        }

        public C0695a setMessageConstraints(c cVar) {
            this.f47114f = cVar;
            return this;
        }

        public C0695a setUnmappableInputAction(CodingErrorAction codingErrorAction) {
            this.f47113e = codingErrorAction;
            if (codingErrorAction != null && this.f47111c == null) {
                this.f47111c = org.apache.http.b.ASCII;
            }
            return this;
        }
    }

    public a(int i10, int i11, Charset charset, CodingErrorAction codingErrorAction, CodingErrorAction codingErrorAction2, c cVar) {
        this.f47103a = i10;
        this.f47104b = i11;
        this.f47105c = charset;
        this.f47106d = codingErrorAction;
        this.f47107e = codingErrorAction2;
        this.f47108f = cVar;
    }

    public static C0695a copy(a aVar) {
        jf.a.notNull(aVar, "Connection config");
        return new C0695a().setBufferSize(aVar.getBufferSize()).setCharset(aVar.getCharset()).setFragmentSizeHint(aVar.getFragmentSizeHint()).setMalformedInputAction(aVar.getMalformedInputAction()).setUnmappableInputAction(aVar.getUnmappableInputAction()).setMessageConstraints(aVar.getMessageConstraints());
    }

    public static C0695a custom() {
        return new C0695a();
    }

    public int getBufferSize() {
        return this.f47103a;
    }

    public Charset getCharset() {
        return this.f47105c;
    }

    public int getFragmentSizeHint() {
        return this.f47104b;
    }

    public CodingErrorAction getMalformedInputAction() {
        return this.f47106d;
    }

    public c getMessageConstraints() {
        return this.f47108f;
    }

    public CodingErrorAction getUnmappableInputAction() {
        return this.f47107e;
    }

    public String toString() {
        return "[bufferSize=" + this.f47103a + ", fragmentSizeHint=" + this.f47104b + ", charset=" + this.f47105c + ", malformedInputAction=" + this.f47106d + ", unmappableInputAction=" + this.f47107e + ", messageConstraints=" + this.f47108f + "]";
    }

    public a clone() throws CloneNotSupportedException {
        return (a) super.clone();
    }
}
