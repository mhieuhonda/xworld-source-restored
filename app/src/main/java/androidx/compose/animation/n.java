package androidx.compose.animation;

import kotlin.collections.c1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4579a = new o(new e0(null, null, null, null, false, null, 63, null));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f4580b = new o(new e0(null, null, null, null, true, null, 47, null));

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n getKeepUntilTransitionsFinished$animation_release() {
            return n.f4580b;
        }

        @NotNull
        public final n getNone() {
            return n.f4579a;
        }

        public a() {
        }
    }

    public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean equals(Object obj) {
        return (obj instanceof n) && Intrinsics.areEqual(((n) obj).getData$animation_release(), getData$animation_release());
    }

    @NotNull
    public abstract e0 getData$animation_release();

    public int hashCode() {
        return getData$animation_release().hashCode();
    }

    @NotNull
    public final n plus(@NotNull n nVar) {
        p fade = getData$animation_release().getFade();
        if (fade == null) {
            fade = nVar.getData$animation_release().getFade();
        }
        a0 slide = getData$animation_release().getSlide();
        if (slide == null) {
            slide = nVar.getData$animation_release().getSlide();
        }
        ChangeSize changeSize = getData$animation_release().getChangeSize();
        if (changeSize == null) {
            changeSize = nVar.getData$animation_release().getChangeSize();
        }
        w scale = getData$animation_release().getScale();
        if (scale == null) {
            scale = nVar.getData$animation_release().getScale();
        }
        return new o(new e0(fade, slide, changeSize, scale, getData$animation_release().getHold() || nVar.getData$animation_release().getHold(), c1.plus(getData$animation_release().getEffectsMap(), nVar.getData$animation_release().getEffectsMap())));
    }

    @NotNull
    public String toString() {
        if (Intrinsics.areEqual(this, f4579a)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.areEqual(this, f4580b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        e0 data$animation_release = getData$animation_release();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ExitTransition: \nFade - ");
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
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(data$animation_release.getHold());
        return sb2.toString();
    }

    public n() {
    }
}
