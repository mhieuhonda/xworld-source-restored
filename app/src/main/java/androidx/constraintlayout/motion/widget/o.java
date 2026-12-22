package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public interface o extends a, MotionLayout.l {
    @Override // androidx.constraintlayout.motion.widget.a
    /* synthetic */ float getProgress();

    boolean isDecorator();

    boolean isUseOnHide();

    boolean isUsedOnShow();

    void onFinishedMotionScene(MotionLayout motionLayout);

    void onPostDraw(Canvas canvas);

    void onPreDraw(Canvas canvas);

    void onPreSetup(MotionLayout motionLayout, HashMap<View, n> map);

    /* synthetic */ void onTransitionChange(MotionLayout motionLayout, int i10, int i11, float f10);

    /* synthetic */ void onTransitionCompleted(MotionLayout motionLayout, int i10);

    /* synthetic */ void onTransitionStarted(MotionLayout motionLayout, int i10, int i11);

    /* synthetic */ void onTransitionTrigger(MotionLayout motionLayout, int i10, boolean z10, float f10);

    @Override // androidx.constraintlayout.motion.widget.a
    /* synthetic */ void setProgress(float f10);
}
