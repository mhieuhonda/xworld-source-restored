package com.nineoldandroids.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f19634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f19635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f19636c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19637d = false;

    public static g ofFloat(float f10, float f11) {
        return new a(f10, f11);
    }

    public static g ofInt(float f10, int i10) {
        return new b(f10, i10);
    }

    public static g ofObject(float f10, Object obj) {
        return new c(f10, obj);
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public abstract g mo4220clone();

    public float getFraction() {
        return this.f19634a;
    }

    public Interpolator getInterpolator() {
        return this.f19636c;
    }

    public Class getType() {
        return this.f19635b;
    }

    public abstract Object getValue();

    public boolean hasValue() {
        return this.f19637d;
    }

    public void setFraction(float f10) {
        this.f19634a = f10;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f19636c = interpolator;
    }

    public abstract void setValue(Object obj);

    public static class a extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f19638e;

        public a(float f10, float f11) {
            this.f19634a = f10;
            this.f19638e = f11;
            this.f19635b = Float.TYPE;
            this.f19637d = true;
        }

        public float getFloatValue() {
            return this.f19638e;
        }

        @Override // com.nineoldandroids.animation.g
        public Object getValue() {
            return Float.valueOf(this.f19638e);
        }

        @Override // com.nineoldandroids.animation.g
        public void setValue(Object obj) {
            if (obj == null || obj.getClass() != Float.class) {
                return;
            }
            this.f19638e = ((Float) obj).floatValue();
            this.f19637d = true;
        }

        @Override // com.nineoldandroids.animation.g
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public a mo4220clone() {
            a aVar = new a(getFraction(), this.f19638e);
            aVar.setInterpolator(getInterpolator());
            return aVar;
        }

        public a(float f10) {
            this.f19634a = f10;
            this.f19635b = Float.TYPE;
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f19639e;

        public b(float f10, int i10) {
            this.f19634a = f10;
            this.f19639e = i10;
            this.f19635b = Integer.TYPE;
            this.f19637d = true;
        }

        public int getIntValue() {
            return this.f19639e;
        }

        @Override // com.nineoldandroids.animation.g
        public Object getValue() {
            return Integer.valueOf(this.f19639e);
        }

        @Override // com.nineoldandroids.animation.g
        public void setValue(Object obj) {
            if (obj == null || obj.getClass() != Integer.class) {
                return;
            }
            this.f19639e = ((Integer) obj).intValue();
            this.f19637d = true;
        }

        @Override // com.nineoldandroids.animation.g
        /* JADX INFO: renamed from: clone */
        public b mo4220clone() {
            b bVar = new b(getFraction(), this.f19639e);
            bVar.setInterpolator(getInterpolator());
            return bVar;
        }

        public b(float f10) {
            this.f19634a = f10;
            this.f19635b = Integer.TYPE;
        }
    }

    public static class c extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f19640e;

        public c(float f10, Object obj) {
            this.f19634a = f10;
            this.f19640e = obj;
            boolean z10 = obj != null;
            this.f19637d = z10;
            this.f19635b = z10 ? obj.getClass() : Object.class;
        }

        @Override // com.nineoldandroids.animation.g
        public Object getValue() {
            return this.f19640e;
        }

        @Override // com.nineoldandroids.animation.g
        public void setValue(Object obj) {
            this.f19640e = obj;
            this.f19637d = obj != null;
        }

        @Override // com.nineoldandroids.animation.g
        /* JADX INFO: renamed from: clone */
        public c mo4220clone() {
            c cVar = new c(getFraction(), this.f19640e);
            cVar.setInterpolator(getInterpolator());
            return cVar;
        }
    }

    public static g ofFloat(float f10) {
        return new a(f10);
    }

    public static g ofInt(float f10) {
        return new b(f10);
    }

    public static g ofObject(float f10) {
        return new c(f10, null);
    }
}
