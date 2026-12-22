package com.github.razir.progressbutton;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f18275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable.Callback f18276b;

    public d(@NotNull Drawable drawable, @NotNull Drawable.Callback callback) {
        Intrinsics.checkParameterIsNotNull(drawable, "drawable");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.f18275a = drawable;
        this.f18276b = callback;
    }

    public static /* synthetic */ d copy$default(d dVar, Drawable drawable, Drawable.Callback callback, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = dVar.f18275a;
        }
        if ((i10 & 2) != 0) {
            callback = dVar.f18276b;
        }
        return dVar.copy(drawable, callback);
    }

    @NotNull
    public final Drawable component1() {
        return this.f18275a;
    }

    @NotNull
    public final Drawable.Callback component2() {
        return this.f18276b;
    }

    @NotNull
    public final d copy(@NotNull Drawable drawable, @NotNull Drawable.Callback callback) {
        Intrinsics.checkParameterIsNotNull(drawable, "drawable");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        return new d(drawable, callback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f18275a, dVar.f18275a) && Intrinsics.areEqual(this.f18276b, dVar.f18276b);
    }

    @NotNull
    public final Drawable.Callback getCallback() {
        return this.f18276b;
    }

    @NotNull
    public final Drawable getDrawable() {
        return this.f18275a;
    }

    public int hashCode() {
        Drawable drawable = this.f18275a;
        int iHashCode = (drawable != null ? drawable.hashCode() : 0) * 31;
        Drawable.Callback callback = this.f18276b;
        return iHashCode + (callback != null ? callback.hashCode() : 0);
    }

    public final void setDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkParameterIsNotNull(drawable, "<set-?>");
        this.f18275a = drawable;
    }

    @NotNull
    public String toString() {
        return "DrawableViewData(drawable=" + this.f18275a + ", callback=" + this.f18276b + ")";
    }
}
