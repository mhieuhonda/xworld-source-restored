package d7;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24036a;

    public e(List<com.airbnb.lottie.value.a> list) {
        this.f24036a = list;
    }

    @Override // d7.o
    public com.airbnb.lottie.animation.keyframe.a createAnimation() {
        return ((com.airbnb.lottie.value.a) this.f24036a.get(0)).isStatic() ? new com.airbnb.lottie.animation.keyframe.k(this.f24036a) : new com.airbnb.lottie.animation.keyframe.j(this.f24036a);
    }

    @Override // d7.o
    public List<com.airbnb.lottie.value.a> getKeyframes() {
        return this.f24036a;
    }

    @Override // d7.o
    public boolean isStatic() {
        return this.f24036a.size() == 1 && ((com.airbnb.lottie.value.a) this.f24036a.get(0)).isStatic();
    }
}
