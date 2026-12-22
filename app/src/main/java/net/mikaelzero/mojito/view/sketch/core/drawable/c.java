package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    Bitmap.Config getBitmapConfig();

    int getByteCount();

    int getExifOrientation();

    ImageFrom getImageFrom();

    String getInfo();

    String getKey();

    String getMimeType();

    int getOriginHeight();

    int getOriginWidth();

    String getUri();
}
