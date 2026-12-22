package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f17128c;
    protected com.airbnb.lottie.value.c valueCallback;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17126a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17127b = false;
    protected float progress = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17129d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17130e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17131f = -1.0f;

    public interface b {
        void onValueChanged();
    }

    public static final class c implements d {
        public c() {
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public com.airbnb.lottie.value.a getCurrentKeyframe() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getEndProgress() {
            return 1.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getStartDelayProgress() {
            return 0.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isCachedValueEnabled(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return true;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isValueChanged(float f10) {
            return false;
        }
    }

    public interface d {
        com.airbnb.lottie.value.a getCurrentKeyframe();

        float getEndProgress();

        float getStartDelayProgress();

        boolean isCachedValueEnabled(float f10);

        boolean isEmpty();

        boolean isValueChanged(float f10);
    }

    public static final class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f17132a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.airbnb.lottie.value.a f17134c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f17135d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.airbnb.lottie.value.a f17133b = a(0.0f);

        public e(List list) {
            this.f17132a = list;
        }

        public final com.airbnb.lottie.value.a a(float f10) {
            List list = this.f17132a;
            com.airbnb.lottie.value.a aVar = (com.airbnb.lottie.value.a) list.get(list.size() - 1);
            if (f10 >= aVar.getStartProgress()) {
                return aVar;
            }
            for (int size = this.f17132a.size() - 2; size >= 1; size--) {
                com.airbnb.lottie.value.a aVar2 = (com.airbnb.lottie.value.a) this.f17132a.get(size);
                if (this.f17133b != aVar2 && aVar2.containsProgress(f10)) {
                    return aVar2;
                }
            }
            return (com.airbnb.lottie.value.a) this.f17132a.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        @NonNull
        public com.airbnb.lottie.value.a getCurrentKeyframe() {
            return this.f17133b;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getEndProgress() {
            return ((com.airbnb.lottie.value.a) this.f17132a.get(r0.size() - 1)).getEndProgress();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getStartDelayProgress() {
            return ((com.airbnb.lottie.value.a) this.f17132a.get(0)).getStartProgress();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isCachedValueEnabled(float f10) {
            com.airbnb.lottie.value.a aVar = this.f17134c;
            com.airbnb.lottie.value.a aVar2 = this.f17133b;
            if (aVar == aVar2 && this.f17135d == f10) {
                return true;
            }
            this.f17134c = aVar2;
            this.f17135d = f10;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isValueChanged(float f10) {
            if (this.f17133b.containsProgress(f10)) {
                return !this.f17133b.isStatic();
            }
            this.f17133b = a(f10);
            return true;
        }
    }

    public static final class f implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.airbnb.lottie.value.a f17136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f17137b = -1.0f;

        public f(List list) {
            this.f17136a = (com.airbnb.lottie.value.a) list.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public com.airbnb.lottie.value.a getCurrentKeyframe() {
            return this.f17136a;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getEndProgress() {
            return this.f17136a.getEndProgress();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float getStartDelayProgress() {
            return this.f17136a.getStartProgress();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isCachedValueEnabled(float f10) {
            if (this.f17137b == f10) {
                return true;
            }
            this.f17137b = f10;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isValueChanged(float f10) {
            return !this.f17136a.isStatic();
        }
    }

    public a(List list) {
        this.f17128c = d(list);
    }

    public static d d(List list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public float a() {
        if (this.f17131f == -1.0f) {
            this.f17131f = this.f17128c.getEndProgress();
        }
        return this.f17131f;
    }

    public void addUpdateListener(b bVar) {
        this.f17126a.add(bVar);
    }

    public float b() {
        if (this.f17127b) {
            return 0.0f;
        }
        com.airbnb.lottie.value.a currentKeyframe = getCurrentKeyframe();
        if (currentKeyframe.isStatic()) {
            return 0.0f;
        }
        return (this.progress - currentKeyframe.getStartProgress()) / (currentKeyframe.getEndProgress() - currentKeyframe.getStartProgress());
    }

    public final float c() {
        if (this.f17130e == -1.0f) {
            this.f17130e = this.f17128c.getStartDelayProgress();
        }
        return this.f17130e;
    }

    public com.airbnb.lottie.value.a getCurrentKeyframe() {
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.beginSection("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        com.airbnb.lottie.value.a currentKeyframe = this.f17128c.getCurrentKeyframe();
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.endSection("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return currentKeyframe;
    }

    public float getInterpolatedCurrentKeyframeProgress() {
        Interpolator interpolator;
        com.airbnb.lottie.value.a currentKeyframe = getCurrentKeyframe();
        if (currentKeyframe == null || currentKeyframe.isStatic() || (interpolator = currentKeyframe.interpolator) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(b());
    }

    public float getProgress() {
        return this.progress;
    }

    public Object getValue() {
        float fB = b();
        if (this.valueCallback == null && this.f17128c.isCachedValueEnabled(fB) && !skipCache()) {
            return this.f17129d;
        }
        com.airbnb.lottie.value.a currentKeyframe = getCurrentKeyframe();
        Interpolator interpolator = currentKeyframe.xInterpolator;
        Object value = (interpolator == null || currentKeyframe.yInterpolator == null) ? getValue(currentKeyframe, getInterpolatedCurrentKeyframeProgress()) : getValue(currentKeyframe, fB, interpolator.getInterpolation(fB), currentKeyframe.yInterpolator.getInterpolation(fB));
        this.f17129d = value;
        return value;
    }

    public abstract Object getValue(com.airbnb.lottie.value.a aVar, float f10);

    public boolean hasValueCallback() {
        return this.valueCallback != null;
    }

    public void notifyListeners() {
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.beginSection("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.f17126a.size(); i10++) {
            ((b) this.f17126a.get(i10)).onValueChanged();
        }
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.endSection("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void setIsDiscrete() {
        this.f17127b = true;
    }

    public void setProgress(float f10) {
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.beginSection("BaseKeyframeAnimation#setProgress");
        }
        if (this.f17128c.isEmpty()) {
            if (com.airbnb.lottie.d.isTraceEnabled()) {
                com.airbnb.lottie.d.endSection("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < c()) {
            f10 = c();
        } else if (f10 > a()) {
            f10 = a();
        }
        if (f10 == this.progress) {
            if (com.airbnb.lottie.d.isTraceEnabled()) {
                com.airbnb.lottie.d.endSection("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.progress = f10;
            if (this.f17128c.isValueChanged(f10)) {
                notifyListeners();
            }
            if (com.airbnb.lottie.d.isTraceEnabled()) {
                com.airbnb.lottie.d.endSection("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void setValueCallback(com.airbnb.lottie.value.c cVar) {
        com.airbnb.lottie.value.c cVar2 = this.valueCallback;
        if (cVar2 != null) {
            cVar2.setAnimation(null);
        }
        this.valueCallback = cVar;
        if (cVar != null) {
            cVar.setAnimation(this);
        }
    }

    public boolean skipCache() {
        return false;
    }

    public Object getValue(com.airbnb.lottie.value.a aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }
}
