package com.nineoldandroids.animation;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d8.c f19649a = new f("alpha");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d8.c f19650b = new g("pivotX");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d8.c f19651c = new h("pivotY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d8.c f19652d = new i("translationX");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d8.c f19653e = new C0301j("translationY");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static d8.c f19654f = new k("rotation");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static d8.c f19655g = new l("rotationX");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static d8.c f19656h = new m("rotationY");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static d8.c f19657i = new n("scaleX");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static d8.c f19658j = new a("scaleY");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static d8.c f19659k = new b("scrollX");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static d8.c f19660l = new c("scrollY");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static d8.c f19661m = new d("x");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static d8.c f19662n = new e("y");

    public static class a extends d8.a {
        public a(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getScaleY());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setScaleY(f10);
        }
    }

    public static class b extends d8.b {
        public b(String str) {
            super(str);
        }

        @Override // d8.c
        public Integer get(View view) {
            return Integer.valueOf(e8.a.wrap(view).getScrollX());
        }

        @Override // d8.b
        public void setValue(View view, int i10) {
            e8.a.wrap(view).setScrollX(i10);
        }
    }

    public static class c extends d8.b {
        public c(String str) {
            super(str);
        }

        @Override // d8.c
        public Integer get(View view) {
            return Integer.valueOf(e8.a.wrap(view).getScrollY());
        }

        @Override // d8.b
        public void setValue(View view, int i10) {
            e8.a.wrap(view).setScrollY(i10);
        }
    }

    public static class d extends d8.a {
        public d(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getX());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setX(f10);
        }
    }

    public static class e extends d8.a {
        public e(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getY());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setY(f10);
        }
    }

    public static class f extends d8.a {
        public f(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getAlpha());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setAlpha(f10);
        }
    }

    public static class g extends d8.a {
        public g(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getPivotX());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setPivotX(f10);
        }
    }

    public static class h extends d8.a {
        public h(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getPivotY());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setPivotY(f10);
        }
    }

    public static class i extends d8.a {
        public i(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getTranslationX());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setTranslationX(f10);
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.j$j, reason: collision with other inner class name */
    public static class C0301j extends d8.a {
        public C0301j(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getTranslationY());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setTranslationY(f10);
        }
    }

    public static class k extends d8.a {
        public k(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getRotation());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setRotation(f10);
        }
    }

    public static class l extends d8.a {
        public l(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getRotationX());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setRotationX(f10);
        }
    }

    public static class m extends d8.a {
        public m(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getRotationY());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setRotationY(f10);
        }
    }

    public static class n extends d8.a {
        public n(String str) {
            super(str);
        }

        @Override // d8.c
        public Float get(View view) {
            return Float.valueOf(e8.a.wrap(view).getScaleX());
        }

        @Override // d8.a
        public void setValue(View view, float f10) {
            e8.a.wrap(view).setScaleX(f10);
        }
    }
}
