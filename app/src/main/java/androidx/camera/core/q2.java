package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.i;

/* JADX INFO: loaded from: classes.dex */
public class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3369a;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.camera.core.q2$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0024a {
            public abstract a a();

            public abstract AbstractC0024a b(Rect rect);

            public abstract AbstractC0024a c(int i10);
        }

        public abstract Rect a();

        public abstract Size b();

        public abstract int c();
    }

    public q2(Size size, Rect rect, int i10) {
        this.f3369a = new i.b().d(size).b(rect).c(i10).a();
    }

    public boolean equals(Object obj) {
        return this.f3369a.equals(obj);
    }

    public Rect getCropRect() {
        return this.f3369a.a();
    }

    public Size getResolution() {
        return this.f3369a.b();
    }

    public int getRotationDegrees() {
        return this.f3369a.c();
    }

    public int hashCode() {
        return this.f3369a.hashCode();
    }

    public String toString() {
        return this.f3369a.toString();
    }
}
