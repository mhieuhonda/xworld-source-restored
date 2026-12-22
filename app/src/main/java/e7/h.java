package e7;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.q;
import d7.o;

/* JADX INFO: loaded from: classes3.dex */
public class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f24363b;

    public h(String str, o oVar) {
        this.f24362a = str;
        this.f24363b = oVar;
    }

    public o getCornerRadius() {
        return this.f24363b;
    }

    public String getName() {
        return this.f24362a;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, com.airbnb.lottie.h hVar, com.airbnb.lottie.model.layer.b bVar) {
        return new q(lottieDrawable, bVar, this);
    }
}
