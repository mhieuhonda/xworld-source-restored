package d7;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24049a;

    public p(Object obj) {
        this(Collections.singletonList(new com.airbnb.lottie.value.a(obj)));
    }

    @Override // d7.o
    public abstract /* synthetic */ com.airbnb.lottie.animation.keyframe.a createAnimation();

    @Override // d7.o
    public List<com.airbnb.lottie.value.a> getKeyframes() {
        return this.f24049a;
    }

    @Override // d7.o
    public boolean isStatic() {
        return this.f24049a.isEmpty() || (this.f24049a.size() == 1 && ((com.airbnb.lottie.value.a) this.f24049a.get(0)).isStatic());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f24049a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f24049a.toArray()));
        }
        return sb2.toString();
    }

    public p(List list) {
        this.f24049a = list;
    }
}
