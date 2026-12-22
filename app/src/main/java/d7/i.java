package d7;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f24037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f24038b;

    public i(b bVar, b bVar2) {
        this.f24037a = bVar;
        this.f24038b = bVar2;
    }

    @Override // d7.o
    public com.airbnb.lottie.animation.keyframe.a createAnimation() {
        return new com.airbnb.lottie.animation.keyframe.n(this.f24037a.createAnimation(), this.f24038b.createAnimation());
    }

    @Override // d7.o
    public List<com.airbnb.lottie.value.a> getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // d7.o
    public boolean isStatic() {
        return this.f24037a.isStatic() && this.f24038b.isStatic();
    }
}
