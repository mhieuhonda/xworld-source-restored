package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.drawable.d f33581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f33582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFrom f33583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33585e;

    public f(@NonNull g gVar, @NonNull net.mikaelzero.mojito.view.sketch.core.drawable.d dVar) {
        this.f33582b = gVar;
        this.f33581a = dVar;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d getGifDrawable() {
        return this.f33581a;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public g getImageAttrs() {
        return this.f33582b;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public ImageFrom getImageFrom() {
        return this.f33583c;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public boolean isBanProcess() {
        return this.f33584d;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public boolean isProcessed() {
        return this.f33585e;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public void recycle(@NonNull od.a aVar) {
        net.mikaelzero.mojito.view.sketch.core.drawable.d dVar = this.f33581a;
        if (dVar != null) {
            dVar.recycle();
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public void setImageFrom(@NonNull ImageFrom imageFrom) {
        this.f33583c = imageFrom;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public f setBanProcess(boolean z10) {
        this.f33584d = z10;
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public f setProcessed(boolean z10) {
        this.f33585e = z10;
        return this;
    }
}
