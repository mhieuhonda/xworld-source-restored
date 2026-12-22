package com.sharp.photopicker.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.sharp.photopicker.utils.OtherUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SquareImageView extends ImageView {
    private float corner;
    Context mContext;
    int mWidth;

    public SquareImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Path path = new Path();
        path.moveTo(this.corner, 0.0f);
        path.lineTo(this.mWidth - this.corner, 0.0f);
        int i10 = this.mWidth;
        path.quadTo(i10, 0.0f, i10, this.corner);
        path.lineTo(this.mWidth, r1 - 12);
        int i11 = this.mWidth;
        path.quadTo(i11, i11, i11 - this.corner, i11);
        path.lineTo(this.corner, this.mWidth);
        int i12 = this.mWidth;
        path.quadTo(0.0f, i12, 0.0f, i12 - this.corner);
        path.lineTo(0.0f, this.corner);
        path.quadTo(0.0f, 0.0f, this.corner, 0.0f);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = this.mWidth;
        setMeasuredDimension(i12, i12);
    }

    public SquareImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SquareImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.corner = 12.0f;
        this.mContext = context;
        this.mWidth = (OtherUtils.getWidthInPx(context) - OtherUtils.dip2px(this.mContext, 8.0f)) / 3;
    }
}
