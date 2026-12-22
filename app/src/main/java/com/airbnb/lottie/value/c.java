package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f17557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.airbnb.lottie.animation.keyframe.a f17558b;
    protected Object value;

    public c() {
        this.f17557a = new b();
        this.value = null;
    }

    public Object getValue(b bVar) {
        return this.value;
    }

    public final Object getValueInternal(float f10, float f11, Object obj, Object obj2, float f12, float f13, float f14) {
        return getValue(this.f17557a.set(f10, f11, obj, obj2, f12, f13, f14));
    }

    public final void setAnimation(com.airbnb.lottie.animation.keyframe.a aVar) {
        this.f17558b = aVar;
    }

    public final void setValue(Object obj) {
        this.value = obj;
        com.airbnb.lottie.animation.keyframe.a aVar = this.f17558b;
        if (aVar != null) {
            aVar.notifyListeners();
        }
    }

    public c(Object obj) {
        this.f17557a = new b();
        this.value = obj;
    }
}
