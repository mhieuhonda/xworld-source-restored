package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes4.dex */
abstract class ag {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18558c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18560e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18556a = new com.google.android.play.integrity.internal.s("IntegrityDialogWrapper");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18559d = new Object();

    public ag(String str, long j10) {
        this.f18557b = str;
        this.f18558c = j10;
    }

    public final Task a(Activity activity, int i10) {
        synchronized (this.f18559d) {
            try {
                if (this.f18560e) {
                    return Tasks.forResult(0);
                }
                this.f18560e = true;
                this.f18556a.a("checkAndShowDialog(%s)", Integer.valueOf(i10));
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i10);
                bundle.putString("package.name", this.f18557b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 5);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f18558c);
                return b(activity, bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
