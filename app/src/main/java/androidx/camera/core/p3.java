package androidx.camera.core;

import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public final class p3 {
    public static final int FILL_CENTER = 1;
    public static final int FILL_END = 2;
    public static final int FILL_START = 0;
    public static final int FIT = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rational f3160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3162d;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rational f3164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3165c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3163a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3166d = 0;

        public a(Rational rational, int i10) {
            this.f3164b = rational;
            this.f3165c = i10;
        }

        public p3 build() {
            androidx.core.util.i.checkNotNull(this.f3164b, "The crop aspect ratio must be set.");
            return new p3(this.f3163a, this.f3164b, this.f3165c, this.f3166d);
        }

        public a setLayoutDirection(int i10) {
            this.f3166d = i10;
            return this;
        }

        public a setScaleType(int i10) {
            this.f3163a = i10;
            return this;
        }
    }

    public p3(int i10, Rational rational, int i11, int i12) {
        this.f3159a = i10;
        this.f3160b = rational;
        this.f3161c = i11;
        this.f3162d = i12;
    }

    public Rational getAspectRatio() {
        return this.f3160b;
    }

    public int getLayoutDirection() {
        return this.f3162d;
    }

    public int getRotation() {
        return this.f3161c;
    }

    public int getScaleType() {
        return this.f3159a;
    }
}
