package net.mikaelzero.mojito.view.sketch.core.request;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView.ScaleType f33664c;

    public static class b extends c0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f33665d = new b();

        public b() {
            super();
        }
    }

    @NonNull
    public static c0 byViewFixedSize() {
        return b.f33665d;
    }

    public void a(ImageView.ScaleType scaleType) {
        this.f33664c = scaleType;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f33662a == c0Var.f33662a && this.f33663b == c0Var.f33663b) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f33663b;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f33664c;
    }

    public int getWidth() {
        return this.f33662a;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "ShapeSize(%dx%d)", Integer.valueOf(this.f33662a), Integer.valueOf(this.f33663b));
    }

    public c0(int i10, int i11) {
        this.f33662a = i10;
        this.f33663b = i11;
    }

    public c0(int i10, int i11, ImageView.ScaleType scaleType) {
        this.f33662a = i10;
        this.f33663b = i11;
        this.f33664c = scaleType;
    }

    public c0() {
    }
}
