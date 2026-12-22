package pro.xworld.usagewindow;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f43405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f43406b;

    public w(@NotNull Context context, @NotNull View contentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.f43405a = context;
        this.f43406b = contentView;
    }

    public static final void d(FloatWindow floatWindow) {
        floatWindow.dismiss();
    }

    public static final void e(FloatWindow floatWindow) {
        floatWindow.dismiss();
    }

    public final int c(DisplayMetrics displayMetrics, float f10) {
        return (int) TypedValue.applyDimension(1, f10, displayMetrics);
    }

    @NotNull
    public final View getContentView() {
        return this.f43406b;
    }

    @NotNull
    public final Context getContext() {
        return this.f43405a;
    }

    public final void show(long j10) {
        final FloatWindow floatWindow = new FloatWindow(this.f43405a);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 175.0f, this.f43405a.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 52.0f, this.f43405a.getResources().getDisplayMetrics());
        floatWindow.show(this.f43406b, 0, (int) TypedValue.applyDimension(1, 10.0f, this.f43405a.getResources().getDisplayMetrics()), iApplyDimension, iApplyDimension2, true);
        if (j10 > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: pro.xworld.usagewindow.v
                @Override // java.lang.Runnable
                public final void run() {
                    w.d(floatWindow);
                }
            }, j10);
        }
    }

    public final void show1(long j10) {
        final FloatWindow floatWindow = new FloatWindow(this.f43405a);
        DisplayMetrics displayMetrics = this.f43405a.getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        Intrinsics.checkNotNull(displayMetrics);
        int iC = i10 - (c(displayMetrics, 13.0f) * 2);
        int iC2 = c(displayMetrics, 68.0f);
        floatWindow.show(this.f43406b, 0, c(displayMetrics, 26.0f), iC, iC2, true, false);
        if (j10 > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: pro.xworld.usagewindow.u
                @Override // java.lang.Runnable
                public final void run() {
                    w.e(floatWindow);
                }
            }, j10);
        }
    }
}
