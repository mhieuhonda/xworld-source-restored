package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public class n0 {
    public static final n0 DEFAULT = new b().setAlpha(1.0f).setOffset(0.0f, 0.0f).setScale(1.0f, 1.0f).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.util.e f3122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.core.util.e f3123c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.core.util.e f3125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.core.util.e f3126c;

        public b() {
            Float fValueOf = Float.valueOf(1.0f);
            this.f3124a = 1.0f;
            Float fValueOf2 = Float.valueOf(0.0f);
            this.f3125b = androidx.core.util.e.create(fValueOf2, fValueOf2);
            this.f3126c = androidx.core.util.e.create(fValueOf, fValueOf);
        }

        public n0 build() {
            return new n0(this.f3124a, this.f3125b, this.f3126c);
        }

        public b setAlpha(float f10) {
            this.f3124a = f10;
            return this;
        }

        public b setOffset(float f10, float f11) {
            this.f3125b = androidx.core.util.e.create(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }

        public b setScale(float f10, float f11) {
            this.f3126c = androidx.core.util.e.create(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }
    }

    public float getAlpha() {
        return this.f3121a;
    }

    public androidx.core.util.e getOffset() {
        return this.f3122b;
    }

    public androidx.core.util.e getScale() {
        return this.f3123c;
    }

    public n0(float f10, androidx.core.util.e eVar, androidx.core.util.e eVar2) {
        this.f3121a = f10;
        this.f3122b = eVar;
        this.f3123c = eVar2;
    }
}
