package androidx.compose.animation;

import kotlin.collections.c1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f4577a = new m(new e0(null, null, null, null, false, null, 63, null));

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l getNone() {
            return l.f4577a;
        }

        public a() {
        }
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean equals(Object obj) {
        return (obj instanceof l) && Intrinsics.areEqual(((l) obj).getData$animation_release(), getData$animation_release());
    }

    @NotNull
    public abstract e0 getData$animation_release();

    public int hashCode() {
        return getData$animation_release().hashCode();
    }

    @NotNull
    public final l plus(@NotNull l lVar) {
        p fade = getData$animation_release().getFade();
        if (fade == null) {
            fade = lVar.getData$animation_release().getFade();
        }
        a0 slide = getData$animation_release().getSlide();
        if (slide == null) {
            slide = lVar.getData$animation_release().getSlide();
        }
        ChangeSize changeSize = getData$animation_release().getChangeSize();
        if (changeSize == null) {
            changeSize = lVar.getData$animation_release().getChangeSize();
        }
        w scale = getData$animation_release().getScale();
        if (scale == null) {
            scale = lVar.getData$animation_release().getScale();
        }
        return new m(new e0(fade, slide, changeSize, scale, false, c1.plus(getData$animation_release().getEffectsMap(), lVar.getData$animation_release().getEffectsMap()), 16, null));
    }

    @NotNull
    public String toString() {
        if (Intrinsics.areEqual(this, f4577a)) {
            return "EnterTransition.None";
        }
        e0 data$animation_release = getData$animation_release();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("EnterTransition: \nFade - ");
        p fade = data$animation_release.getFade();
        sb2.append(fade != null ? fade.toString() : null);
        sb2.append(",\nSlide - ");
        a0 slide = data$animation_release.getSlide();
        sb2.append(slide != null ? slide.toString() : null);
        sb2.append(",\nShrink - ");
        ChangeSize changeSize = data$animation_release.getChangeSize();
        sb2.append(changeSize != null ? changeSize.toString() : null);
        sb2.append(",\nScale - ");
        w scale = data$animation_release.getScale();
        sb2.append(scale != null ? scale.toString() : null);
        return sb2.toString();
    }

    public l() {
    }
}
