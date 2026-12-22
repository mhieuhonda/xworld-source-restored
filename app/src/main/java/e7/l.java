package e7;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.r;

/* JADX INFO: loaded from: classes3.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.h f24378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24379d;

    public l(String str, int i10, d7.h hVar, boolean z10) {
        this.f24376a = str;
        this.f24377b = i10;
        this.f24378c = hVar;
        this.f24379d = z10;
    }

    public String getName() {
        return this.f24376a;
    }

    public d7.h getShapePath() {
        return this.f24378c;
    }

    public boolean isHidden() {
        return this.f24379d;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, com.airbnb.lottie.h hVar, com.airbnb.lottie.model.layer.b bVar) {
        return new r(lottieDrawable, bVar, this);
    }

    public String toString() {
        return "ShapePath{name=" + this.f24376a + ", index=" + this.f24377b + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
