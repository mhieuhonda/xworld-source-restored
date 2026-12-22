package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    public static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActivityOptions f12246a;

        public a(ActivityOptions activityOptions) {
            this.f12246a = activityOptions;
        }

        @Override // androidx.core.app.c
        public Rect getLaunchBounds() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            return d.a(this.f12246a);
        }

        @Override // androidx.core.app.c
        public void requestUsageTimeReport(@NonNull PendingIntent pendingIntent) {
            C0170c.c(this.f12246a, pendingIntent);
        }

        @Override // androidx.core.app.c
        @NonNull
        public c setLaunchBounds(Rect rect) {
            return Build.VERSION.SDK_INT < 24 ? this : new a(d.b(this.f12246a, rect));
        }

        @Override // androidx.core.app.c
        public c setShareIdentityEnabled(boolean z10) {
            return Build.VERSION.SDK_INT < 34 ? this : new a(e.a(this.f12246a, z10));
        }

        @Override // androidx.core.app.c
        public Bundle toBundle() {
            return this.f12246a.toBundle();
        }

        @Override // androidx.core.app.c
        public void update(@NonNull c cVar) {
            if (cVar instanceof a) {
                this.f12246a.update(((a) cVar).f12246a);
            }
        }
    }

    public static class b {
        public static ActivityOptions a(Activity activity, View view, String str) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
        }

        @SafeVarargs
        public static ActivityOptions b(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }

        public static ActivityOptions c() {
            return ActivityOptions.makeTaskLaunchBehind();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.c$c, reason: collision with other inner class name */
    public static class C0170c {
        public static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }

        public static ActivityOptions b(View view, int i10, int i11, int i12, int i13) {
            return ActivityOptions.makeClipRevealAnimation(view, i10, i11, i12, i13);
        }

        public static void c(ActivityOptions activityOptions, PendingIntent pendingIntent) {
            activityOptions.requestUsageTimeReport(pendingIntent);
        }
    }

    public static class d {
        public static Rect a(ActivityOptions activityOptions) {
            return activityOptions.getLaunchBounds();
        }

        public static ActivityOptions b(ActivityOptions activityOptions, Rect rect) {
            return activityOptions.setLaunchBounds(rect);
        }
    }

    public static class e {
        public static ActivityOptions a(ActivityOptions activityOptions, boolean z10) {
            return activityOptions.setShareIdentityEnabled(z10);
        }
    }

    @NonNull
    public static c makeBasic() {
        return new a(C0170c.a());
    }

    @NonNull
    public static c makeClipRevealAnimation(@NonNull View view, int i10, int i11, int i12, int i13) {
        return new a(C0170c.b(view, i10, i11, i12, i13));
    }

    @NonNull
    public static c makeCustomAnimation(@NonNull Context context, int i10, int i11) {
        return new a(ActivityOptions.makeCustomAnimation(context, i10, i11));
    }

    @NonNull
    public static c makeScaleUpAnimation(@NonNull View view, int i10, int i11, int i12, int i13) {
        return new a(ActivityOptions.makeScaleUpAnimation(view, i10, i11, i12, i13));
    }

    @NonNull
    public static c makeSceneTransitionAnimation(@NonNull Activity activity, @NonNull View view, @NonNull String str) {
        return new a(b.a(activity, view, str));
    }

    @NonNull
    public static c makeTaskLaunchBehind() {
        return new a(b.c());
    }

    @NonNull
    public static c makeThumbnailScaleUpAnimation(@NonNull View view, @NonNull Bitmap bitmap, int i10, int i11) {
        return new a(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i10, i11));
    }

    public Rect getLaunchBounds() {
        return null;
    }

    public void requestUsageTimeReport(@NonNull PendingIntent pendingIntent) {
    }

    @NonNull
    public c setLaunchBounds(Rect rect) {
        return this;
    }

    @NonNull
    public c setShareIdentityEnabled(boolean z10) {
        return this;
    }

    public Bundle toBundle() {
        return null;
    }

    public void update(@NonNull c cVar) {
    }

    @NonNull
    public static c makeSceneTransitionAnimation(@NonNull Activity activity, androidx.core.util.e... eVarArr) {
        Pair[] pairArr;
        if (eVarArr != null) {
            pairArr = new Pair[eVarArr.length];
            for (int i10 = 0; i10 < eVarArr.length; i10++) {
                androidx.core.util.e eVar = eVarArr[i10];
                pairArr[i10] = Pair.create((View) eVar.first, (String) eVar.second);
            }
        } else {
            pairArr = null;
        }
        return new a(b.b(activity, pairArr));
    }
}
