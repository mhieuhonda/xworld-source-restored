package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16992a = new ArrayList();

    public void a(u uVar) {
        this.f16992a.add(uVar);
    }

    public void apply(Path path) {
        for (int size = this.f16992a.size() - 1; size >= 0; size--) {
            com.airbnb.lottie.utils.o.applyTrimPathIfNeeded(path, (u) this.f16992a.get(size));
        }
    }
}
