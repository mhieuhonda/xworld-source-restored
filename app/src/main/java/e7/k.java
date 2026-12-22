package e7;

import com.airbnb.lottie.LottieDrawable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f24374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24375c;

    public k(String str, List<c> list, boolean z10) {
        this.f24373a = str;
        this.f24374b = list;
        this.f24375c = z10;
    }

    public List<c> getItems() {
        return this.f24374b;
    }

    public String getName() {
        return this.f24373a;
    }

    public boolean isHidden() {
        return this.f24375c;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, com.airbnb.lottie.h hVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.d(lottieDrawable, bVar, this, hVar);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f24373a + "' Shapes: " + Arrays.toString(this.f24374b.toArray()) + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
