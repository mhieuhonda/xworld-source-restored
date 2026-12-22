package d7;

import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: loaded from: classes3.dex */
public class n implements e7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f24039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f24040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f24041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f24042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f24043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f24044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f24045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f24046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f24047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24048j;

    public n() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public com.airbnb.lottie.animation.keyframe.p createAnimation() {
        return new com.airbnb.lottie.animation.keyframe.p(this);
    }

    public e getAnchorPoint() {
        return this.f24039a;
    }

    public b getEndOpacity() {
        return this.f24047i;
    }

    public d getOpacity() {
        return this.f24043e;
    }

    public o getPosition() {
        return this.f24040b;
    }

    public b getRotation() {
        return this.f24042d;
    }

    public g getScale() {
        return this.f24041c;
    }

    public b getSkew() {
        return this.f24044f;
    }

    public b getSkewAngle() {
        return this.f24045g;
    }

    public b getStartOpacity() {
        return this.f24046h;
    }

    public boolean isAutoOrient() {
        return this.f24048j;
    }

    public void setAutoOrient(boolean z10) {
        this.f24048j = z10;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, com.airbnb.lottie.h hVar, com.airbnb.lottie.model.layer.b bVar) {
        return null;
    }

    public n(e eVar, o oVar, g gVar, b bVar, d dVar, b bVar2, b bVar3, b bVar4, b bVar5) {
        this.f24048j = false;
        this.f24039a = eVar;
        this.f24040b = oVar;
        this.f24041c = gVar;
        this.f24042d = bVar;
        this.f24043e = dVar;
        this.f24046h = bVar2;
        this.f24047i = bVar3;
        this.f24044f = bVar4;
        this.f24045g = bVar5;
    }
}
