package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.animation.content.l;
import com.airbnb.lottie.h;
import com.airbnb.lottie.model.layer.b;
import com.airbnb.lottie.utils.g;
import e7.c;

/* JADX INFO: loaded from: classes3.dex */
public class MergePaths implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MergePathsMode f17283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17284c;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z10) {
        this.f17282a = str;
        this.f17283b = mergePathsMode;
        this.f17284c = z10;
    }

    public MergePathsMode getMode() {
        return this.f17283b;
    }

    public String getName() {
        return this.f17282a;
    }

    public boolean isHidden() {
        return this.f17284c;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, h hVar, b bVar) {
        if (lottieDrawable.isFeatureFlagEnabled(LottieFeatureFlag.MergePathsApi19)) {
            return new l(this);
        }
        g.warning("Animation contains merge paths but they are disabled.");
        return null;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f17283b + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
