package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public interface i extends c {
    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ Bitmap.Config getBitmapConfig();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getByteCount();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getExifOrientation();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ ImageFrom getImageFrom();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getInfo();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getKey();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getMimeType();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getOriginHeight();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getOriginWidth();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getUri();

    boolean isRecycled();

    void setIsDisplayed(String str, boolean z10);

    void setIsWaitingUse(String str, boolean z10);
}
