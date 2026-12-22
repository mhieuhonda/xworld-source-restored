package d3;

import androidx.camera.core.impl.w1;
import d3.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1.c f23839c;

    public static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f23841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public w1.c f23842c;

        @Override // d3.g.a
        public g.a setCompatibleVideoProfile(w1.c cVar) {
            this.f23842c = cVar;
            return this;
        }

        @Override // d3.g.a, d3.c.a
        public g build() {
            String str = "";
            if (this.f23840a == null) {
                str = " mimeType";
            }
            if (this.f23841b == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new a(this.f23840a, this.f23841b.intValue(), this.f23842c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d3.c.a
        public g.a setMimeType(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f23840a = str;
            return this;
        }

        @Override // d3.c.a
        public g.a setProfile(int i10) {
            this.f23841b = Integer.valueOf(i10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        w1.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f23837a.equals(gVar.getMimeType()) && this.f23838b == gVar.getProfile() && ((cVar = this.f23839c) != null ? cVar.equals(gVar.getCompatibleVideoProfile()) : gVar.getCompatibleVideoProfile() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // d3.g
    public w1.c getCompatibleVideoProfile() {
        return this.f23839c;
    }

    @Override // d3.c
    public String getMimeType() {
        return this.f23837a;
    }

    @Override // d3.c
    public int getProfile() {
        return this.f23838b;
    }

    public int hashCode() {
        int iHashCode = (((this.f23837a.hashCode() ^ 1000003) * 1000003) ^ this.f23838b) * 1000003;
        w1.c cVar = this.f23839c;
        return iHashCode ^ (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.f23837a + ", profile=" + this.f23838b + ", compatibleVideoProfile=" + this.f23839c + "}";
    }

    public a(String str, int i10, w1.c cVar) {
        this.f23837a = str;
        this.f23838b = i10;
        this.f23839c = cVar;
    }
}
