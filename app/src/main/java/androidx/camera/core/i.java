package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.q2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends q2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f2593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2595c;

    public static final class b extends q2.a.AbstractC0024a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Size f2596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Rect f2597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f2598c;

        @Override // androidx.camera.core.q2.a.AbstractC0024a
        public q2.a a() {
            String str = "";
            if (this.f2596a == null) {
                str = " resolution";
            }
            if (this.f2597b == null) {
                str = str + " cropRect";
            }
            if (this.f2598c == null) {
                str = str + " rotationDegrees";
            }
            if (str.isEmpty()) {
                return new i(this.f2596a, this.f2597b, this.f2598c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.q2.a.AbstractC0024a
        public q2.a.AbstractC0024a b(Rect rect) {
            if (rect == null) {
                throw new NullPointerException("Null cropRect");
            }
            this.f2597b = rect;
            return this;
        }

        @Override // androidx.camera.core.q2.a.AbstractC0024a
        public q2.a.AbstractC0024a c(int i10) {
            this.f2598c = Integer.valueOf(i10);
            return this;
        }

        public q2.a.AbstractC0024a d(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f2596a = size;
            return this;
        }
    }

    @Override // androidx.camera.core.q2.a
    public Rect a() {
        return this.f2594b;
    }

    @Override // androidx.camera.core.q2.a
    public Size b() {
        return this.f2593a;
    }

    @Override // androidx.camera.core.q2.a
    public int c() {
        return this.f2595c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q2.a) {
            q2.a aVar = (q2.a) obj;
            if (this.f2593a.equals(aVar.b()) && this.f2594b.equals(aVar.a()) && this.f2595c == aVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2593a.hashCode() ^ 1000003) * 1000003) ^ this.f2594b.hashCode()) * 1000003) ^ this.f2595c;
    }

    public String toString() {
        return "ResolutionInfoInternal{resolution=" + this.f2593a + ", cropRect=" + this.f2594b + ", rotationDegrees=" + this.f2595c + "}";
    }

    public i(Size size, Rect rect, int i10) {
        this.f2593a = size;
        this.f2594b = rect;
        this.f2595c = i10;
    }
}
