package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f33678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.decode.g f33679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFrom f33680c;

    public g(@NonNull Drawable drawable, @NonNull ImageFrom imageFrom, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar) {
        this.f33678a = drawable;
        this.f33680c = imageFrom;
        this.f33679b = gVar;
    }

    @NonNull
    public Drawable getDrawable() {
        return this.f33678a;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.decode.g getImageAttrs() {
        return this.f33679b;
    }

    @NonNull
    public ImageFrom getImageFrom() {
        return this.f33680c;
    }
}
