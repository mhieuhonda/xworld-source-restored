package t;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Application.ActivityLifecycleCallbacks {
    public static final String Sudnew = "SudGIP ".concat(e.class.getSimpleName());
    public boolean Sudfor;
    public Activity Sudint;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f45805Suddo = 1;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final ArrayList f45806Sudif = new ArrayList();

    public final void Suddo(Application application) {
        if (this.Sudfor) {
            return;
        }
        this.Sudfor = true;
        Activity activitySudif = d.Sudif();
        if (activitySudif != null) {
            this.Sudint = activitySudif;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        SudLogger.d(Sudnew, "onActivityCreated:" + activity);
        LogUtils.file("SudActivityManager", "onActivityCreated:" + activity);
        this.Sudint = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        SudLogger.d(Sudnew, "onActivityDestroyed:" + activity);
        LogUtils.file("SudActivityManager", "onActivityDestroyed:" + activity);
        if (this.Sudint == activity) {
            this.Sudint = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        SudLogger.d(Sudnew, "onActivityPaused:" + activity);
        LogUtils.file("SudActivityManager", "onActivityPaused:" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        SudLogger.d(Sudnew, "onActivityResumed:" + activity);
        LogUtils.file("SudActivityManager", "onActivityResumed:" + activity);
        this.Sudint = activity;
        if (this.f45805Suddo != 3) {
            this.f45805Suddo = 3;
            Iterator it = this.f45806Sudif.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        SudLogger.d(Sudnew, "onActivitySaveInstanceState:" + activity);
        LogUtils.file("SudActivityManager", "onActivitySaveInstanceState:" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        SudLogger.d(Sudnew, "onActivityStarted:" + activity);
        LogUtils.file("SudActivityManager", "onActivityStarted:" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        SudLogger.d(Sudnew, "onActivityStopped:" + activity);
        LogUtils.file("SudActivityManager", "onActivityStopped:" + activity);
        Activity activity2 = this.Sudint;
        if (activity2 == null || activity2 != activity || this.f45805Suddo == 2) {
            return;
        }
        this.f45805Suddo = 2;
        Iterator it = this.f45806Sudif.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
