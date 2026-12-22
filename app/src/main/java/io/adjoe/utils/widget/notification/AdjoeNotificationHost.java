package io.adjoe.utils.widget.notification;

import android.app.Activity;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/utils/widget/notification/AdjoeNotificationHost;", "Landroid/widget/LinearLayout;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "", "addNotification", "(Landroid/view/View;)V", "removeNotification", "", "getZIndexCounter", "()F", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeNotificationHost extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28094b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjoeNotificationHost(@NotNull Activity activity) {
        DisplayCutout displayCutout;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f28093a = 1;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            activity.getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        int safeInsetTop = (i10 < 28 || (displayCutout = activity.getWindow().getDecorView().getRootView().getRootWindowInsets().getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        layoutParams.setMargins(0, safeInsetTop, 0, 0);
        setLayoutParams(layoutParams);
        setClickable(false);
    }

    public final void addNotification(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        addView(view, 0);
        this.f28093a++;
        this.f28094b++;
    }

    public final float getZIndexCounter() {
        return this.f28093a;
    }

    public final void removeNotification(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        removeView(view);
        int i10 = this.f28094b - 1;
        this.f28094b = i10;
        if (i10 == 0) {
            this.f28093a = 1;
        }
    }
}
