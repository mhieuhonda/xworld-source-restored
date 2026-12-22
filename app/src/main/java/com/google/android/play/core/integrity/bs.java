package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.play.integrity.internal.ae f18641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TaskCompletionSource f18644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ay f18645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f18646f;

    public bs(Context context, com.google.android.play.integrity.internal.s sVar, ay ayVar, t tVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18644d = taskCompletionSource;
        this.f18643c = context.getPackageName();
        this.f18642b = sVar;
        this.f18645e = ayVar;
        this.f18646f = tVar;
        com.google.android.play.integrity.internal.ae aeVar = new com.google.android.play.integrity.internal.ae(context, sVar, "ExpressIntegrityService", bt.f18647a, new com.google.android.play.integrity.internal.z() { // from class: com.google.android.play.core.integrity.bi
            @Override // com.google.android.play.integrity.internal.z
            public final Object a(IBinder iBinder) {
                return com.google.android.play.integrity.internal.h.b(iBinder);
            }
        }, null);
        this.f18641a = aeVar;
        aeVar.c().post(new bj(this, taskCompletionSource, context));
    }

    public static /* bridge */ /* synthetic */ Bundle a(bs bsVar, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j10, long j11, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.f18643c);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", standardIntegrityTokenRequest.requestHash());
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(standardIntegrityTokenRequest.verdictOptOut()));
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.d.b(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.d.a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Bundle b(bs bsVar, long j10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.f18643c);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.d.b(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.d.a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean l(bs bsVar, int i10) {
        TaskCompletionSource taskCompletionSource = bsVar.f18644d;
        return taskCompletionSource.getTask().isSuccessful() && ((Integer) taskCompletionSource.getTask().getResult()).intValue() < 83420000;
    }

    public static /* bridge */ /* synthetic */ boolean m(bs bsVar) {
        TaskCompletionSource taskCompletionSource = bsVar.f18644d;
        return taskCompletionSource.getTask().isSuccessful() && ((Integer) taskCompletionSource.getTask().getResult()).intValue() == 0;
    }

    public final Task c(Activity activity, Bundle bundle) {
        int i10 = bundle.getInt("dialog.intent.type");
        this.f18642b.d("requestAndShowDialog(%s)", Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18641a.u(new bm(this, taskCompletionSource, bundle, activity, taskCompletionSource, i10), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j10, long j11, int i10) {
        this.f18642b.d("requestExpressIntegrityToken(%s)", Long.valueOf(j11));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18641a.u(new bl(this, taskCompletionSource, 0, standardIntegrityTokenRequest, j10, j11, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequest) {
        if (!standardIntegrityDialogRequest.standardIntegrityResponse().b(standardIntegrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        standardIntegrityDialogRequest.standardIntegrityResponse().a(true);
        Activity activity = standardIntegrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", standardIntegrityDialogRequest.typeCode());
        bundle.putString("package.name", this.f18643c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse = standardIntegrityDialogRequest.standardIntegrityResponse();
        if (standardIntegrityResponse instanceof StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) {
            StandardIntegrityManager.StandardIntegrityToken token = ((StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) standardIntegrityResponse).getToken();
            if (token instanceof bw) {
                bundle.putLong("request.token.sid", ((bw) token).a());
            }
        }
        return c(activity, bundle);
    }

    public final Task f(long j10, int i10) {
        this.f18642b.d("warmUpIntegrityToken(%s)", Long.valueOf(j10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18641a.u(new bk(this, taskCompletionSource, 0, j10, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
