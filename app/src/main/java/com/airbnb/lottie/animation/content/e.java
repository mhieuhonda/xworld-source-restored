package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface e extends c {
    void draw(Canvas canvas, Matrix matrix, int i10, com.airbnb.lottie.utils.d dVar);

    void getBounds(RectF rectF, Matrix matrix, boolean z10);

    /* synthetic */ String getName();

    /* synthetic */ void setContents(List list, List list2);
}
