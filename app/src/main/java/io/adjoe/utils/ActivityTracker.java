package io.adjoe.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import io.adjoe.utils.ActivityLifecycleCallbacksListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/ActivityTracker;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function1;", "Landroid/app/Activity;", "", NativeProtocol.WEB_DIALOG_ACTION, "runWithActivity", "(Lkotlin/jvm/functions/Function1;)V", "setup", "()V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityTracker.kt\nio/adjoe/utils/ActivityTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1855#2,2:45\n*S KotlinDebug\n*F\n+ 1 ActivityTracker.kt\nio/adjoe/utils/ActivityTracker\n*L\n40#1:45,2\n*E\n"})
public final class ActivityTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f27995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f27997c;

    public ActivityTracker(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f27995a = application;
        this.f27996b = new ArrayList();
    }

    public static final void access$executePendingList(ActivityTracker activityTracker) {
        Iterator it = activityTracker.f27996b.iterator();
        while (it.hasNext()) {
            activityTracker.runWithActivity((Function1) it.next());
        }
        activityTracker.f27996b.clear();
    }

    public static final Activity access$getCurrentActivity(ActivityTracker activityTracker) {
        WeakReference weakReference = activityTracker.f27997c;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final void runWithActivity(@NotNull Function1<? super Activity, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        WeakReference weakReference = this.f27997c;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null) {
            action.invoke(activity);
        } else {
            this.f27996b.add(action);
        }
    }

    public final void setup() {
        this.f27995a.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacksListener() { // from class: io.adjoe.utils.ActivityTracker.setup.1
            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivityCreated(this, activity, bundle);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivityDestroyed(this, activity);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(ActivityTracker.access$getCurrentActivity(ActivityTracker.this), activity)) {
                    ActivityTracker.this.f27997c = null;
                }
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityTracker.this.f27997c = new WeakReference(activity);
                ActivityTracker.access$executePendingList(ActivityTracker.this);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivityStarted(this, activity);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivityStopped(this, activity);
            }
        });
    }
}
