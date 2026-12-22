package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.q1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 0;

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f8960k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f8966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8970j;

    public static final class a {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f8972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f8973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f8974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f8975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f8976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f8977g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f8978h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ArrayList f8979i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public C0142a f8980j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f8981k;

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.c$a$a, reason: collision with other inner class name */
        public static final class C0142a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f8982a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public float f8983b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public float f8984c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f8985d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f8986e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public float f8987f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public float f8988g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public float f8989h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public List f8990i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public List f8991j;

            public C0142a() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            }

            @NotNull
            public final List<p> getChildren() {
                return this.f8991j;
            }

            @NotNull
            public final List<f> getClipPathData() {
                return this.f8990i;
            }

            @NotNull
            public final String getName() {
                return this.f8982a;
            }

            public final float getPivotX() {
                return this.f8984c;
            }

            public final float getPivotY() {
                return this.f8985d;
            }

            public final float getRotate() {
                return this.f8983b;
            }

            public final float getScaleX() {
                return this.f8986e;
            }

            public final float getScaleY() {
                return this.f8987f;
            }

            public final float getTranslationX() {
                return this.f8988g;
            }

            public final float getTranslationY() {
                return this.f8989h;
            }

            public final void setChildren(@NotNull List<p> list) {
                this.f8991j = list;
            }

            public final void setClipPathData(@NotNull List<? extends f> list) {
                this.f8990i = list;
            }

            public final void setName(@NotNull String str) {
                this.f8982a = str;
            }

            public final void setPivotX(float f10) {
                this.f8984c = f10;
            }

            public final void setPivotY(float f10) {
                this.f8985d = f10;
            }

            public final void setRotate(float f10) {
                this.f8983b = f10;
            }

            public final void setScaleX(float f10) {
                this.f8986e = f10;
            }

            public final void setScaleY(float f10) {
                this.f8987f = f10;
            }

            public final void setTranslationX(float f10) {
                this.f8988g = f10;
            }

            public final void setTranslationY(float f10) {
                this.f8989h = f10;
            }

            public C0142a(@NotNull String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @NotNull List<? extends f> list, @NotNull List<p> list2) {
                this.f8982a = str;
                this.f8983b = f10;
                this.f8984c = f11;
                this.f8985d = f12;
                this.f8986e = f13;
                this.f8987f = f14;
                this.f8988g = f15;
                this.f8989h = f16;
                this.f8990i = list;
                this.f8991j = list2;
            }

            public /* synthetic */ C0142a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? o.getEmptyPath() : list, (i10 & 512) != 0 ? new ArrayList() : list2);
            }
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f10, f11, f12, f13, j10, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a addGroup$default(a aVar, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f11 = 0.0f;
            }
            if ((i10 & 8) != 0) {
                f12 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f13 = 1.0f;
            }
            if ((i10 & 32) != 0) {
                f14 = 1.0f;
            }
            if ((i10 & 64) != 0) {
                f15 = 0.0f;
            }
            if ((i10 & 128) != 0) {
                f16 = 0.0f;
            }
            if ((i10 & 256) != 0) {
                list = o.getEmptyPath();
            }
            float f17 = f16;
            List list2 = list;
            float f18 = f15;
            float f19 = f13;
            return aVar.addGroup(str, f10, f11, f12, f19, f14, f18, f17, list2);
        }

        /* JADX INFO: renamed from: addPath-oIyEayM$default, reason: not valid java name */
        public static /* synthetic */ a m2788addPathoIyEayM$default(a aVar, List list, int i10, String str, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, int i13, Object obj) {
            return aVar.m2789addPathoIyEayM(list, (i13 & 2) != 0 ? o.getDefaultFillType() : i10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? null : q1Var, (i13 & 16) != 0 ? 1.0f : f10, (i13 & 32) == 0 ? q1Var2 : null, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? 0.0f : f12, (i13 & 256) != 0 ? o.getDefaultStrokeLineCap() : i11, (i13 & 512) != 0 ? o.getDefaultStrokeLineJoin() : i12, (i13 & 1024) != 0 ? 4.0f : f13, (i13 & 2048) != 0 ? 0.0f : f14, (i13 & 4096) == 0 ? f15 : 1.0f, (i13 & 8192) != 0 ? 0.0f : f16);
        }

        public final n a(C0142a c0142a) {
            return new n(c0142a.getName(), c0142a.getRotate(), c0142a.getPivotX(), c0142a.getPivotY(), c0142a.getScaleX(), c0142a.getScaleY(), c0142a.getTranslationX(), c0142a.getTranslationY(), c0142a.getClipPathData(), c0142a.getChildren());
        }

        @NotNull
        public final a addGroup(@NotNull String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @NotNull List<? extends f> list) {
            b();
            d.c(this.f8979i, new C0142a(str, f10, f11, f12, f13, f14, f15, f16, list, null, 512, null));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: addPath-oIyEayM, reason: not valid java name */
        public final a m2789addPathoIyEayM(@NotNull List<? extends f> list, int i10, @NotNull String str, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
            b();
            c().getChildren().add(new q(str, list, i10, q1Var, f10, q1Var2, f11, f12, i11, i12, f13, f14, f15, f16, null));
            return this;
        }

        public final void b() {
            if (this.f8981k) {
                throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        @NotNull
        public final c build() {
            b();
            while (this.f8979i.size() > 1) {
                clearGroup();
            }
            c cVar = new c(this.f8971a, this.f8972b, this.f8973c, this.f8974d, this.f8975e, a(this.f8980j), this.f8976f, this.f8977g, this.f8978h, 0, 512, null);
            this.f8981k = true;
            return cVar;
        }

        public final C0142a c() {
            return (C0142a) d.a(this.f8979i);
        }

        @NotNull
        public final a clearGroup() {
            b();
            c().getChildren().add(a((C0142a) d.b(this.f8979i)));
            return this;
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f10, f11, f12, f13, j10, i10, z10);
        }

        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10) {
            this.f8971a = str;
            this.f8972b = f10;
            this.f8973c = f11;
            this.f8974d = f12;
            this.f8975e = f13;
            this.f8976f = j10;
            this.f8977g = i10;
            this.f8978h = z10;
            ArrayList arrayList = new ArrayList();
            this.f8979i = arrayList;
            C0142a c0142a = new C0142a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            this.f8980j = c0142a;
            d.c(arrayList, c0142a);
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, f10, f11, f12, f13, (i11 & 32) != 0 ? b2.Companion.m2349getUnspecified0d7_KjU() : j10, (i11 & 64) != 0 ? i1.Companion.m2558getSrcIn0nO6VwU() : i10, (i11 & 128) != 0 ? false : z10, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, f10, f11, f12, f13, (i11 & 32) != 0 ? b2.Companion.m2349getUnspecified0d7_KjU() : j10, (i11 & 64) != 0 ? i1.Companion.m2558getSrcIn0nO6VwU() : i10, (DefaultConstructorMarker) null);
        }

        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10) {
            this(str, f10, f11, f12, f13, j10, i10, false, (DefaultConstructorMarker) null);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int generateImageVectorId$ui_release() {
            int i10;
            synchronized (this) {
                i10 = c.f8960k;
                c.f8960k = i10 + 1;
            }
            return i10;
        }

        public b() {
        }
    }

    public /* synthetic */ c(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, nVar, j10, i10, z10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f8961a, cVar.f8961a) && o4.i.m5607equalsimpl0(this.f8962b, cVar.f8962b) && o4.i.m5607equalsimpl0(this.f8963c, cVar.f8963c) && this.f8964d == cVar.f8964d && this.f8965e == cVar.f8965e && Intrinsics.areEqual(this.f8966f, cVar.f8966f) && b2.m2314equalsimpl0(this.f8967g, cVar.f8967g) && i1.m2529equalsimpl0(this.f8968h, cVar.f8968h) && this.f8969i == cVar.f8969i;
    }

    public final boolean getAutoMirror() {
        return this.f8969i;
    }

    /* JADX INFO: renamed from: getDefaultHeight-D9Ej5fM, reason: not valid java name */
    public final float m2784getDefaultHeightD9Ej5fM() {
        return this.f8963c;
    }

    /* JADX INFO: renamed from: getDefaultWidth-D9Ej5fM, reason: not valid java name */
    public final float m2785getDefaultWidthD9Ej5fM() {
        return this.f8962b;
    }

    public final int getGenId$ui_release() {
        return this.f8970j;
    }

    @NotNull
    public final String getName() {
        return this.f8961a;
    }

    @NotNull
    public final n getRoot() {
        return this.f8966f;
    }

    /* JADX INFO: renamed from: getTintBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2786getTintBlendMode0nO6VwU() {
        return this.f8968h;
    }

    /* JADX INFO: renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m2787getTintColor0d7_KjU() {
        return this.f8967g;
    }

    public final float getViewportHeight() {
        return this.f8965e;
    }

    public final float getViewportWidth() {
        return this.f8964d;
    }

    public int hashCode() {
        return (((((((((((((((this.f8961a.hashCode() * 31) + o4.i.m5608hashCodeimpl(this.f8962b)) * 31) + o4.i.m5608hashCodeimpl(this.f8963c)) * 31) + Float.floatToIntBits(this.f8964d)) * 31) + Float.floatToIntBits(this.f8965e)) * 31) + this.f8966f.hashCode()) * 31) + b2.m2320hashCodeimpl(this.f8967g)) * 31) + i1.m2530hashCodeimpl(this.f8968h)) * 31) + androidx.compose.animation.f.a(this.f8969i);
    }

    public c(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11) {
        this.f8961a = str;
        this.f8962b = f10;
        this.f8963c = f11;
        this.f8964d = f12;
        this.f8965e = f13;
        this.f8966f = nVar;
        this.f8967g = j10;
        this.f8968h = i10;
        this.f8969i = z10;
        this.f8970j = i11;
    }

    public /* synthetic */ c(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, nVar, j10, i10, z10, (i12 & 512) != 0 ? Companion.generateImageVectorId$ui_release() : i11, null);
    }
}
