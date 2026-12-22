package net.mikaelzero.mojito.view.sketch.core.request;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class Resize implements nd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Mode f33638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView.ScaleType f33639d;

    public enum Mode {
        ASPECT_RATIO_SAME,
        EXACTLY_SAME
    }

    public static class b extends Resize {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static b f33640e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static b f33641f = new b(Mode.EXACTLY_SAME);

        public b(Mode mode) {
            super(0, 0, null, mode);
        }

        public b() {
            super();
        }
    }

    public static Resize byViewFixedSize(@NonNull Mode mode) {
        return mode == Mode.EXACTLY_SAME ? b.f33641f : b.f33640e;
    }

    public void a(ImageView.ScaleType scaleType) {
        this.f33639d = scaleType;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Resize) {
            Resize resize = (Resize) obj;
            if (this.f33636a == resize.f33636a && this.f33637b == resize.f33637b && this.f33639d == resize.f33639d) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f33637b;
    }

    @Override // nd.d
    public String getKey() {
        return toString();
    }

    @NonNull
    public Mode getMode() {
        return this.f33638c;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f33639d;
    }

    public int getWidth() {
        return this.f33636a;
    }

    @NonNull
    public String toString() {
        Locale locale = Locale.US;
        Integer numValueOf = Integer.valueOf(this.f33636a);
        Integer numValueOf2 = Integer.valueOf(this.f33637b);
        ImageView.ScaleType scaleType = this.f33639d;
        return String.format(locale, "Resize(%dx%d-%s-%s)", numValueOf, numValueOf2, scaleType != null ? scaleType.name() : kotlinx.serialization.json.internal.b.NULL, this.f33638c.name());
    }

    public Resize(int i10, int i11, ImageView.ScaleType scaleType, Mode mode) {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
        this.f33636a = i10;
        this.f33637b = i11;
        this.f33639d = scaleType;
        if (mode != null) {
            this.f33638c = mode;
        }
    }

    @NonNull
    public static Resize byViewFixedSize() {
        return b.f33640e;
    }

    public Resize(int i10, int i11, ImageView.ScaleType scaleType) {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
        this.f33636a = i10;
        this.f33637b = i11;
        this.f33639d = scaleType;
    }

    public Resize(int i10, int i11, Mode mode) {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
        this.f33636a = i10;
        this.f33637b = i11;
        if (mode != null) {
            this.f33638c = mode;
        }
    }

    public Resize(int i10, int i11) {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
        this.f33636a = i10;
        this.f33637b = i11;
    }

    public Resize(@NonNull Resize resize) {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
        this.f33636a = resize.f33636a;
        this.f33637b = resize.f33637b;
        this.f33639d = resize.f33639d;
        this.f33638c = resize.f33638c;
    }

    public Resize() {
        this.f33638c = Mode.ASPECT_RATIO_SAME;
    }
}
