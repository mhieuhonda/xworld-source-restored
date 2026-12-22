package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
final class ax extends com.google.android.play.integrity.internal.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f18595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.play.integrity.internal.ae f18596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18597c = new com.google.android.play.integrity.internal.s("RequestDialogCallbackImpl");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f18599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Activity f18600f;

    public ax(Context context, t tVar, Activity activity, TaskCompletionSource taskCompletionSource, com.google.android.play.integrity.internal.ae aeVar) {
        this.f18598d = context.getPackageName();
        this.f18599e = tVar;
        this.f18595a = taskCompletionSource;
        this.f18600f = activity;
        this.f18596b = aeVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b(Bundle bundle) {
        com.google.android.play.integrity.internal.ae aeVar = this.f18596b;
        TaskCompletionSource taskCompletionSource = this.f18595a;
        aeVar.v(taskCompletionSource);
        String str = this.f18598d;
        com.google.android.play.integrity.internal.s sVar = this.f18597c;
        sVar.d("onRequestDialog(%s)", str);
        ApiException apiExceptionA = this.f18599e.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            sVar.b("onRequestDialog(%s): got null dialog intent", str);
            taskCompletionSource.trySetResult(0);
            return;
        }
        Activity activity = this.f18600f;
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING);
        intent.putExtra("result_receiver", new aw(this, aeVar.c()));
        sVar.a("Starting dialog intent...", new Object[0]);
        activity.startActivityForResult(intent, 0);
    }
}
