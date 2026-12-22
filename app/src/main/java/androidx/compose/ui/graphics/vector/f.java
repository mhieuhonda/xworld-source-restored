package androidx.compose.ui.graphics.vector;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8994b;

    public static final class a extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f8995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f8996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f8997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f8998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f8999g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f9000h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f9001i;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.f8995c = f10;
            this.f8996d = f11;
            this.f8997e = f12;
            this.f8998f = z10;
            this.f8999g = z11;
            this.f9000h = f13;
            this.f9001i = f14;
        }

        public static /* synthetic */ a copy$default(a aVar, float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f8995c;
            }
            if ((i10 & 2) != 0) {
                f11 = aVar.f8996d;
            }
            if ((i10 & 4) != 0) {
                f12 = aVar.f8997e;
            }
            if ((i10 & 8) != 0) {
                z10 = aVar.f8998f;
            }
            if ((i10 & 16) != 0) {
                z11 = aVar.f8999g;
            }
            if ((i10 & 32) != 0) {
                f13 = aVar.f9000h;
            }
            if ((i10 & 64) != 0) {
                f14 = aVar.f9001i;
            }
            float f15 = f13;
            float f16 = f14;
            boolean z12 = z11;
            float f17 = f12;
            return aVar.copy(f10, f11, f17, z10, z12, f15, f16);
        }

        public final float component1() {
            return this.f8995c;
        }

        public final float component2() {
            return this.f8996d;
        }

        public final float component3() {
            return this.f8997e;
        }

        public final boolean component4() {
            return this.f8998f;
        }

        public final boolean component5() {
            return this.f8999g;
        }

        public final float component6() {
            return this.f9000h;
        }

        public final float component7() {
            return this.f9001i;
        }

        @NotNull
        public final a copy(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            return new a(f10, f11, f12, z10, z11, f13, f14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f8995c, aVar.f8995c) == 0 && Float.compare(this.f8996d, aVar.f8996d) == 0 && Float.compare(this.f8997e, aVar.f8997e) == 0 && this.f8998f == aVar.f8998f && this.f8999g == aVar.f8999g && Float.compare(this.f9000h, aVar.f9000h) == 0 && Float.compare(this.f9001i, aVar.f9001i) == 0;
        }

        public final float getArcStartX() {
            return this.f9000h;
        }

        public final float getArcStartY() {
            return this.f9001i;
        }

        public final float getHorizontalEllipseRadius() {
            return this.f8995c;
        }

        public final float getTheta() {
            return this.f8997e;
        }

        public final float getVerticalEllipseRadius() {
            return this.f8996d;
        }

        public int hashCode() {
            return (((((((((((Float.floatToIntBits(this.f8995c) * 31) + Float.floatToIntBits(this.f8996d)) * 31) + Float.floatToIntBits(this.f8997e)) * 31) + androidx.compose.animation.f.a(this.f8998f)) * 31) + androidx.compose.animation.f.a(this.f8999g)) * 31) + Float.floatToIntBits(this.f9000h)) * 31) + Float.floatToIntBits(this.f9001i);
        }

        public final boolean isMoreThanHalf() {
            return this.f8998f;
        }

        public final boolean isPositiveArc() {
            return this.f8999g;
        }

        @NotNull
        public String toString() {
            return "ArcTo(horizontalEllipseRadius=" + this.f8995c + ", verticalEllipseRadius=" + this.f8996d + ", theta=" + this.f8997e + ", isMoreThanHalf=" + this.f8998f + ", isPositiveArc=" + this.f8999g + ", arcStartX=" + this.f9000h + ", arcStartY=" + this.f9001i + ')';
        }
    }

    public static final class b extends f {

        @NotNull
        public static final b INSTANCE = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            boolean z10 = false;
            super(z10, z10, 3, null);
        }
    }

    public static final class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f9006g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f9007h;

        public c(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f9002c = f10;
            this.f9003d = f11;
            this.f9004e = f12;
            this.f9005f = f13;
            this.f9006g = f14;
            this.f9007h = f15;
        }

        public static /* synthetic */ c copy$default(c cVar, float f10, float f11, float f12, float f13, float f14, float f15, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = cVar.f9002c;
            }
            if ((i10 & 2) != 0) {
                f11 = cVar.f9003d;
            }
            if ((i10 & 4) != 0) {
                f12 = cVar.f9004e;
            }
            if ((i10 & 8) != 0) {
                f13 = cVar.f9005f;
            }
            if ((i10 & 16) != 0) {
                f14 = cVar.f9006g;
            }
            if ((i10 & 32) != 0) {
                f15 = cVar.f9007h;
            }
            float f16 = f14;
            float f17 = f15;
            return cVar.copy(f10, f11, f12, f13, f16, f17);
        }

        public final float component1() {
            return this.f9002c;
        }

        public final float component2() {
            return this.f9003d;
        }

        public final float component3() {
            return this.f9004e;
        }

        public final float component4() {
            return this.f9005f;
        }

        public final float component5() {
            return this.f9006g;
        }

        public final float component6() {
            return this.f9007h;
        }

        @NotNull
        public final c copy(float f10, float f11, float f12, float f13, float f14, float f15) {
            return new c(f10, f11, f12, f13, f14, f15);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f9002c, cVar.f9002c) == 0 && Float.compare(this.f9003d, cVar.f9003d) == 0 && Float.compare(this.f9004e, cVar.f9004e) == 0 && Float.compare(this.f9005f, cVar.f9005f) == 0 && Float.compare(this.f9006g, cVar.f9006g) == 0 && Float.compare(this.f9007h, cVar.f9007h) == 0;
        }

        public final float getX1() {
            return this.f9002c;
        }

        public final float getX2() {
            return this.f9004e;
        }

        public final float getX3() {
            return this.f9006g;
        }

        public final float getY1() {
            return this.f9003d;
        }

        public final float getY2() {
            return this.f9005f;
        }

        public final float getY3() {
            return this.f9007h;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.f9002c) * 31) + Float.floatToIntBits(this.f9003d)) * 31) + Float.floatToIntBits(this.f9004e)) * 31) + Float.floatToIntBits(this.f9005f)) * 31) + Float.floatToIntBits(this.f9006g)) * 31) + Float.floatToIntBits(this.f9007h);
        }

        @NotNull
        public String toString() {
            return "CurveTo(x1=" + this.f9002c + ", y1=" + this.f9003d + ", x2=" + this.f9004e + ", y2=" + this.f9005f + ", x3=" + this.f9006g + ", y3=" + this.f9007h + ')';
        }
    }

    public static final class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9008c;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9008c = f10;
        }

        public static /* synthetic */ d copy$default(d dVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = dVar.f9008c;
            }
            return dVar.copy(f10);
        }

        public final float component1() {
            return this.f9008c;
        }

        @NotNull
        public final d copy(float f10) {
            return new d(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.f9008c, ((d) obj).f9008c) == 0;
        }

        public final float getX() {
            return this.f9008c;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f9008c);
        }

        @NotNull
        public String toString() {
            return "HorizontalTo(x=" + this.f9008c + ')';
        }
    }

    public static final class e extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9010d;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9009c = f10;
            this.f9010d = f11;
        }

        public static /* synthetic */ e copy$default(e eVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = eVar.f9009c;
            }
            if ((i10 & 2) != 0) {
                f11 = eVar.f9010d;
            }
            return eVar.copy(f10, f11);
        }

        public final float component1() {
            return this.f9009c;
        }

        public final float component2() {
            return this.f9010d;
        }

        @NotNull
        public final e copy(float f10, float f11) {
            return new e(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.f9009c, eVar.f9009c) == 0 && Float.compare(this.f9010d, eVar.f9010d) == 0;
        }

        public final float getX() {
            return this.f9009c;
        }

        public final float getY() {
            return this.f9010d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9009c) * 31) + Float.floatToIntBits(this.f9010d);
        }

        @NotNull
        public String toString() {
            return "LineTo(x=" + this.f9009c + ", y=" + this.f9010d + ')';
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.f$f, reason: collision with other inner class name */
    public static final class C0143f extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9012d;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0143f(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9011c = f10;
            this.f9012d = f11;
        }

        public static /* synthetic */ C0143f copy$default(C0143f c0143f, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = c0143f.f9011c;
            }
            if ((i10 & 2) != 0) {
                f11 = c0143f.f9012d;
            }
            return c0143f.copy(f10, f11);
        }

        public final float component1() {
            return this.f9011c;
        }

        public final float component2() {
            return this.f9012d;
        }

        @NotNull
        public final C0143f copy(float f10, float f11) {
            return new C0143f(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0143f)) {
                return false;
            }
            C0143f c0143f = (C0143f) obj;
            return Float.compare(this.f9011c, c0143f.f9011c) == 0 && Float.compare(this.f9012d, c0143f.f9012d) == 0;
        }

        public final float getX() {
            return this.f9011c;
        }

        public final float getY() {
            return this.f9012d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9011c) * 31) + Float.floatToIntBits(this.f9012d);
        }

        @NotNull
        public String toString() {
            return "MoveTo(x=" + this.f9011c + ", y=" + this.f9012d + ')';
        }
    }

    public static final class g extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9016f;

        public g(float f10, float f11, float f12, float f13) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f9013c = f10;
            this.f9014d = f11;
            this.f9015e = f12;
            this.f9016f = f13;
        }

        public static /* synthetic */ g copy$default(g gVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = gVar.f9013c;
            }
            if ((i10 & 2) != 0) {
                f11 = gVar.f9014d;
            }
            if ((i10 & 4) != 0) {
                f12 = gVar.f9015e;
            }
            if ((i10 & 8) != 0) {
                f13 = gVar.f9016f;
            }
            return gVar.copy(f10, f11, f12, f13);
        }

        public final float component1() {
            return this.f9013c;
        }

        public final float component2() {
            return this.f9014d;
        }

        public final float component3() {
            return this.f9015e;
        }

        public final float component4() {
            return this.f9016f;
        }

        @NotNull
        public final g copy(float f10, float f11, float f12, float f13) {
            return new g(f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Float.compare(this.f9013c, gVar.f9013c) == 0 && Float.compare(this.f9014d, gVar.f9014d) == 0 && Float.compare(this.f9015e, gVar.f9015e) == 0 && Float.compare(this.f9016f, gVar.f9016f) == 0;
        }

        public final float getX1() {
            return this.f9013c;
        }

        public final float getX2() {
            return this.f9015e;
        }

        public final float getY1() {
            return this.f9014d;
        }

        public final float getY2() {
            return this.f9016f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f9013c) * 31) + Float.floatToIntBits(this.f9014d)) * 31) + Float.floatToIntBits(this.f9015e)) * 31) + Float.floatToIntBits(this.f9016f);
        }

        @NotNull
        public String toString() {
            return "QuadTo(x1=" + this.f9013c + ", y1=" + this.f9014d + ", x2=" + this.f9015e + ", y2=" + this.f9016f + ')';
        }
    }

    public static final class h extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9019e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9020f;

        public h(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f9017c = f10;
            this.f9018d = f11;
            this.f9019e = f12;
            this.f9020f = f13;
        }

        public static /* synthetic */ h copy$default(h hVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = hVar.f9017c;
            }
            if ((i10 & 2) != 0) {
                f11 = hVar.f9018d;
            }
            if ((i10 & 4) != 0) {
                f12 = hVar.f9019e;
            }
            if ((i10 & 8) != 0) {
                f13 = hVar.f9020f;
            }
            return hVar.copy(f10, f11, f12, f13);
        }

        public final float component1() {
            return this.f9017c;
        }

        public final float component2() {
            return this.f9018d;
        }

        public final float component3() {
            return this.f9019e;
        }

        public final float component4() {
            return this.f9020f;
        }

        @NotNull
        public final h copy(float f10, float f11, float f12, float f13) {
            return new h(f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Float.compare(this.f9017c, hVar.f9017c) == 0 && Float.compare(this.f9018d, hVar.f9018d) == 0 && Float.compare(this.f9019e, hVar.f9019e) == 0 && Float.compare(this.f9020f, hVar.f9020f) == 0;
        }

        public final float getX1() {
            return this.f9017c;
        }

        public final float getX2() {
            return this.f9019e;
        }

        public final float getY1() {
            return this.f9018d;
        }

        public final float getY2() {
            return this.f9020f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f9017c) * 31) + Float.floatToIntBits(this.f9018d)) * 31) + Float.floatToIntBits(this.f9019e)) * 31) + Float.floatToIntBits(this.f9020f);
        }

        @NotNull
        public String toString() {
            return "ReflectiveCurveTo(x1=" + this.f9017c + ", y1=" + this.f9018d + ", x2=" + this.f9019e + ", y2=" + this.f9020f + ')';
        }
    }

    public static final class i extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9022d;

        public i(float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f9021c = f10;
            this.f9022d = f11;
        }

        public static /* synthetic */ i copy$default(i iVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = iVar.f9021c;
            }
            if ((i10 & 2) != 0) {
                f11 = iVar.f9022d;
            }
            return iVar.copy(f10, f11);
        }

        public final float component1() {
            return this.f9021c;
        }

        public final float component2() {
            return this.f9022d;
        }

        @NotNull
        public final i copy(float f10, float f11) {
            return new i(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.f9021c, iVar.f9021c) == 0 && Float.compare(this.f9022d, iVar.f9022d) == 0;
        }

        public final float getX() {
            return this.f9021c;
        }

        public final float getY() {
            return this.f9022d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9021c) * 31) + Float.floatToIntBits(this.f9022d);
        }

        @NotNull
        public String toString() {
            return "ReflectiveQuadTo(x=" + this.f9021c + ", y=" + this.f9022d + ')';
        }
    }

    public static final class j extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9025e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f9026f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f9027g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f9028h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f9029i;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.f9023c = f10;
            this.f9024d = f11;
            this.f9025e = f12;
            this.f9026f = z10;
            this.f9027g = z11;
            this.f9028h = f13;
            this.f9029i = f14;
        }

        public static /* synthetic */ j copy$default(j jVar, float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = jVar.f9023c;
            }
            if ((i10 & 2) != 0) {
                f11 = jVar.f9024d;
            }
            if ((i10 & 4) != 0) {
                f12 = jVar.f9025e;
            }
            if ((i10 & 8) != 0) {
                z10 = jVar.f9026f;
            }
            if ((i10 & 16) != 0) {
                z11 = jVar.f9027g;
            }
            if ((i10 & 32) != 0) {
                f13 = jVar.f9028h;
            }
            if ((i10 & 64) != 0) {
                f14 = jVar.f9029i;
            }
            float f15 = f13;
            float f16 = f14;
            boolean z12 = z11;
            float f17 = f12;
            return jVar.copy(f10, f11, f17, z10, z12, f15, f16);
        }

        public final float component1() {
            return this.f9023c;
        }

        public final float component2() {
            return this.f9024d;
        }

        public final float component3() {
            return this.f9025e;
        }

        public final boolean component4() {
            return this.f9026f;
        }

        public final boolean component5() {
            return this.f9027g;
        }

        public final float component6() {
            return this.f9028h;
        }

        public final float component7() {
            return this.f9029i;
        }

        @NotNull
        public final j copy(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            return new j(f10, f11, f12, z10, z11, f13, f14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.f9023c, jVar.f9023c) == 0 && Float.compare(this.f9024d, jVar.f9024d) == 0 && Float.compare(this.f9025e, jVar.f9025e) == 0 && this.f9026f == jVar.f9026f && this.f9027g == jVar.f9027g && Float.compare(this.f9028h, jVar.f9028h) == 0 && Float.compare(this.f9029i, jVar.f9029i) == 0;
        }

        public final float getArcStartDx() {
            return this.f9028h;
        }

        public final float getArcStartDy() {
            return this.f9029i;
        }

        public final float getHorizontalEllipseRadius() {
            return this.f9023c;
        }

        public final float getTheta() {
            return this.f9025e;
        }

        public final float getVerticalEllipseRadius() {
            return this.f9024d;
        }

        public int hashCode() {
            return (((((((((((Float.floatToIntBits(this.f9023c) * 31) + Float.floatToIntBits(this.f9024d)) * 31) + Float.floatToIntBits(this.f9025e)) * 31) + androidx.compose.animation.f.a(this.f9026f)) * 31) + androidx.compose.animation.f.a(this.f9027g)) * 31) + Float.floatToIntBits(this.f9028h)) * 31) + Float.floatToIntBits(this.f9029i);
        }

        public final boolean isMoreThanHalf() {
            return this.f9026f;
        }

        public final boolean isPositiveArc() {
            return this.f9027g;
        }

        @NotNull
        public String toString() {
            return "RelativeArcTo(horizontalEllipseRadius=" + this.f9023c + ", verticalEllipseRadius=" + this.f9024d + ", theta=" + this.f9025e + ", isMoreThanHalf=" + this.f9026f + ", isPositiveArc=" + this.f9027g + ", arcStartDx=" + this.f9028h + ", arcStartDy=" + this.f9029i + ')';
        }
    }

    public static final class k extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9031d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9032e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9033f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f9034g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f9035h;

        public k(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f9030c = f10;
            this.f9031d = f11;
            this.f9032e = f12;
            this.f9033f = f13;
            this.f9034g = f14;
            this.f9035h = f15;
        }

        public static /* synthetic */ k copy$default(k kVar, float f10, float f11, float f12, float f13, float f14, float f15, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = kVar.f9030c;
            }
            if ((i10 & 2) != 0) {
                f11 = kVar.f9031d;
            }
            if ((i10 & 4) != 0) {
                f12 = kVar.f9032e;
            }
            if ((i10 & 8) != 0) {
                f13 = kVar.f9033f;
            }
            if ((i10 & 16) != 0) {
                f14 = kVar.f9034g;
            }
            if ((i10 & 32) != 0) {
                f15 = kVar.f9035h;
            }
            float f16 = f14;
            float f17 = f15;
            return kVar.copy(f10, f11, f12, f13, f16, f17);
        }

        public final float component1() {
            return this.f9030c;
        }

        public final float component2() {
            return this.f9031d;
        }

        public final float component3() {
            return this.f9032e;
        }

        public final float component4() {
            return this.f9033f;
        }

        public final float component5() {
            return this.f9034g;
        }

        public final float component6() {
            return this.f9035h;
        }

        @NotNull
        public final k copy(float f10, float f11, float f12, float f13, float f14, float f15) {
            return new k(f10, f11, f12, f13, f14, f15);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.f9030c, kVar.f9030c) == 0 && Float.compare(this.f9031d, kVar.f9031d) == 0 && Float.compare(this.f9032e, kVar.f9032e) == 0 && Float.compare(this.f9033f, kVar.f9033f) == 0 && Float.compare(this.f9034g, kVar.f9034g) == 0 && Float.compare(this.f9035h, kVar.f9035h) == 0;
        }

        public final float getDx1() {
            return this.f9030c;
        }

        public final float getDx2() {
            return this.f9032e;
        }

        public final float getDx3() {
            return this.f9034g;
        }

        public final float getDy1() {
            return this.f9031d;
        }

        public final float getDy2() {
            return this.f9033f;
        }

        public final float getDy3() {
            return this.f9035h;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.f9030c) * 31) + Float.floatToIntBits(this.f9031d)) * 31) + Float.floatToIntBits(this.f9032e)) * 31) + Float.floatToIntBits(this.f9033f)) * 31) + Float.floatToIntBits(this.f9034g)) * 31) + Float.floatToIntBits(this.f9035h);
        }

        @NotNull
        public String toString() {
            return "RelativeCurveTo(dx1=" + this.f9030c + ", dy1=" + this.f9031d + ", dx2=" + this.f9032e + ", dy2=" + this.f9033f + ", dx3=" + this.f9034g + ", dy3=" + this.f9035h + ')';
        }
    }

    public static final class l extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9036c;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9036c = f10;
        }

        public static /* synthetic */ l copy$default(l lVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = lVar.f9036c;
            }
            return lVar.copy(f10);
        }

        public final float component1() {
            return this.f9036c;
        }

        @NotNull
        public final l copy(float f10) {
            return new l(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.f9036c, ((l) obj).f9036c) == 0;
        }

        public final float getDx() {
            return this.f9036c;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f9036c);
        }

        @NotNull
        public String toString() {
            return "RelativeHorizontalTo(dx=" + this.f9036c + ')';
        }
    }

    public static final class m extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9038d;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9037c = f10;
            this.f9038d = f11;
        }

        public static /* synthetic */ m copy$default(m mVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = mVar.f9037c;
            }
            if ((i10 & 2) != 0) {
                f11 = mVar.f9038d;
            }
            return mVar.copy(f10, f11);
        }

        public final float component1() {
            return this.f9037c;
        }

        public final float component2() {
            return this.f9038d;
        }

        @NotNull
        public final m copy(float f10, float f11) {
            return new m(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.f9037c, mVar.f9037c) == 0 && Float.compare(this.f9038d, mVar.f9038d) == 0;
        }

        public final float getDx() {
            return this.f9037c;
        }

        public final float getDy() {
            return this.f9038d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9037c) * 31) + Float.floatToIntBits(this.f9038d);
        }

        @NotNull
        public String toString() {
            return "RelativeLineTo(dx=" + this.f9037c + ", dy=" + this.f9038d + ')';
        }
    }

    public static final class n extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9040d;

        /* JADX WARN: Illegal instructions before constructor call */
        public n(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9039c = f10;
            this.f9040d = f11;
        }

        public static /* synthetic */ n copy$default(n nVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = nVar.f9039c;
            }
            if ((i10 & 2) != 0) {
                f11 = nVar.f9040d;
            }
            return nVar.copy(f10, f11);
        }

        public final float component1() {
            return this.f9039c;
        }

        public final float component2() {
            return this.f9040d;
        }

        @NotNull
        public final n copy(float f10, float f11) {
            return new n(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.f9039c, nVar.f9039c) == 0 && Float.compare(this.f9040d, nVar.f9040d) == 0;
        }

        public final float getDx() {
            return this.f9039c;
        }

        public final float getDy() {
            return this.f9040d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9039c) * 31) + Float.floatToIntBits(this.f9040d);
        }

        @NotNull
        public String toString() {
            return "RelativeMoveTo(dx=" + this.f9039c + ", dy=" + this.f9040d + ')';
        }
    }

    public static final class o extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9044f;

        public o(float f10, float f11, float f12, float f13) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f9041c = f10;
            this.f9042d = f11;
            this.f9043e = f12;
            this.f9044f = f13;
        }

        public static /* synthetic */ o copy$default(o oVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = oVar.f9041c;
            }
            if ((i10 & 2) != 0) {
                f11 = oVar.f9042d;
            }
            if ((i10 & 4) != 0) {
                f12 = oVar.f9043e;
            }
            if ((i10 & 8) != 0) {
                f13 = oVar.f9044f;
            }
            return oVar.copy(f10, f11, f12, f13);
        }

        public final float component1() {
            return this.f9041c;
        }

        public final float component2() {
            return this.f9042d;
        }

        public final float component3() {
            return this.f9043e;
        }

        public final float component4() {
            return this.f9044f;
        }

        @NotNull
        public final o copy(float f10, float f11, float f12, float f13) {
            return new o(f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.f9041c, oVar.f9041c) == 0 && Float.compare(this.f9042d, oVar.f9042d) == 0 && Float.compare(this.f9043e, oVar.f9043e) == 0 && Float.compare(this.f9044f, oVar.f9044f) == 0;
        }

        public final float getDx1() {
            return this.f9041c;
        }

        public final float getDx2() {
            return this.f9043e;
        }

        public final float getDy1() {
            return this.f9042d;
        }

        public final float getDy2() {
            return this.f9044f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f9041c) * 31) + Float.floatToIntBits(this.f9042d)) * 31) + Float.floatToIntBits(this.f9043e)) * 31) + Float.floatToIntBits(this.f9044f);
        }

        @NotNull
        public String toString() {
            return "RelativeQuadTo(dx1=" + this.f9041c + ", dy1=" + this.f9042d + ", dx2=" + this.f9043e + ", dy2=" + this.f9044f + ')';
        }
    }

    public static final class p extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f9047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f9048f;

        public p(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f9045c = f10;
            this.f9046d = f11;
            this.f9047e = f12;
            this.f9048f = f13;
        }

        public static /* synthetic */ p copy$default(p pVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = pVar.f9045c;
            }
            if ((i10 & 2) != 0) {
                f11 = pVar.f9046d;
            }
            if ((i10 & 4) != 0) {
                f12 = pVar.f9047e;
            }
            if ((i10 & 8) != 0) {
                f13 = pVar.f9048f;
            }
            return pVar.copy(f10, f11, f12, f13);
        }

        public final float component1() {
            return this.f9045c;
        }

        public final float component2() {
            return this.f9046d;
        }

        public final float component3() {
            return this.f9047e;
        }

        public final float component4() {
            return this.f9048f;
        }

        @NotNull
        public final p copy(float f10, float f11, float f12, float f13) {
            return new p(f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.f9045c, pVar.f9045c) == 0 && Float.compare(this.f9046d, pVar.f9046d) == 0 && Float.compare(this.f9047e, pVar.f9047e) == 0 && Float.compare(this.f9048f, pVar.f9048f) == 0;
        }

        public final float getDx1() {
            return this.f9045c;
        }

        public final float getDx2() {
            return this.f9047e;
        }

        public final float getDy1() {
            return this.f9046d;
        }

        public final float getDy2() {
            return this.f9048f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f9045c) * 31) + Float.floatToIntBits(this.f9046d)) * 31) + Float.floatToIntBits(this.f9047e)) * 31) + Float.floatToIntBits(this.f9048f);
        }

        @NotNull
        public String toString() {
            return "RelativeReflectiveCurveTo(dx1=" + this.f9045c + ", dy1=" + this.f9046d + ", dx2=" + this.f9047e + ", dy2=" + this.f9048f + ')';
        }
    }

    public static final class q extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f9050d;

        public q(float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f9049c = f10;
            this.f9050d = f11;
        }

        public static /* synthetic */ q copy$default(q qVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = qVar.f9049c;
            }
            if ((i10 & 2) != 0) {
                f11 = qVar.f9050d;
            }
            return qVar.copy(f10, f11);
        }

        public final float component1() {
            return this.f9049c;
        }

        public final float component2() {
            return this.f9050d;
        }

        @NotNull
        public final q copy(float f10, float f11) {
            return new q(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.f9049c, qVar.f9049c) == 0 && Float.compare(this.f9050d, qVar.f9050d) == 0;
        }

        public final float getDx() {
            return this.f9049c;
        }

        public final float getDy() {
            return this.f9050d;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f9049c) * 31) + Float.floatToIntBits(this.f9050d);
        }

        @NotNull
        public String toString() {
            return "RelativeReflectiveQuadTo(dx=" + this.f9049c + ", dy=" + this.f9050d + ')';
        }
    }

    public static final class r extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9051c;

        /* JADX WARN: Illegal instructions before constructor call */
        public r(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9051c = f10;
        }

        public static /* synthetic */ r copy$default(r rVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = rVar.f9051c;
            }
            return rVar.copy(f10);
        }

        public final float component1() {
            return this.f9051c;
        }

        @NotNull
        public final r copy(float f10) {
            return new r(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.f9051c, ((r) obj).f9051c) == 0;
        }

        public final float getDy() {
            return this.f9051c;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f9051c);
        }

        @NotNull
        public String toString() {
            return "RelativeVerticalTo(dy=" + this.f9051c + ')';
        }
    }

    public static final class s extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9052c;

        /* JADX WARN: Illegal instructions before constructor call */
        public s(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f9052c = f10;
        }

        public static /* synthetic */ s copy$default(s sVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = sVar.f9052c;
            }
            return sVar.copy(f10);
        }

        public final float component1() {
            return this.f9052c;
        }

        @NotNull
        public final s copy(float f10) {
            return new s(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.f9052c, ((s) obj).f9052c) == 0;
        }

        public final float getY() {
            return this.f9052c;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f9052c);
        }

        @NotNull
        public String toString() {
            return "VerticalTo(y=" + this.f9052c + ')';
        }
    }

    public /* synthetic */ f(boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11);
    }

    public final boolean isCurve() {
        return this.f8993a;
    }

    public final boolean isQuad() {
        return this.f8994b;
    }

    public f(boolean z10, boolean z11) {
        this.f8993a = z10;
        this.f8994b = z11;
    }

    public /* synthetic */ f(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, null);
    }
}
