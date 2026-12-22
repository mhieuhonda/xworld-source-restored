package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityDialogRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.play.integrity.internal.ae f18579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f18582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ay f18583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f18584f;

    public ar(Context context, com.google.android.play.integrity.internal.s sVar, ay ayVar, t tVar) {
        this.f18581c = context.getPackageName();
        this.f18580b = sVar;
        this.f18583e = ayVar;
        this.f18584f = tVar;
        this.f18582d = context;
        if (com.google.android.play.integrity.internal.ai.b(context)) {
            this.f18579a = new com.google.android.play.integrity.internal.ae(context, sVar, "IntegrityService", as.f18585a, new com.google.android.play.integrity.internal.z() { // from class: com.google.android.play.core.integrity.am
                @Override // com.google.android.play.integrity.internal.z
                public final Object a(IBinder iBinder) {
                    return com.google.android.play.integrity.internal.m.b(iBinder);
                }
            }, null);
        } else {
            sVar.b("Phonesky is not installed.", new Object[0]);
            this.f18579a = null;
        }
    }

    public static /* bridge */ /* synthetic */ Bundle a(ar arVar, byte[] bArr, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", arVar.f18581c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.d.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.d.a(arrayList)));
        return bundle;
    }

    public final Task b(Activity activity, Bundle bundle) {
        com.google.android.play.integrity.internal.ae aeVar = this.f18579a;
        if (aeVar == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        int i10 = bundle.getInt("dialog.intent.type");
        this.f18580b.d("requestAndShowDialog(%s, %s)", this.f18581c, Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        aeVar.u(new ao(this, taskCompletionSource, bundle, activity, taskCompletionSource, i10), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f18579a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        if (com.google.android.play.integrity.internal.ai.a(this.f18582d) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, false, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            this.f18580b.d("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f18579a.u(new an(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e10) {
            return Tasks.forException(new IntegrityServiceException(-13, false, e10));
        }
    }

    public final Task d(IntegrityDialogRequest integrityDialogRequest) {
        if (!integrityDialogRequest.integrityResponse().b(integrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        integrityDialogRequest.integrityResponse().a(true);
        this.f18580b.a("checkAndShowDialog(%s)", Integer.valueOf(integrityDialogRequest.typeCode()));
        Activity activity = integrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", integrityDialogRequest.typeCode());
        bundle.putString("package.name", this.f18581c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        IntegrityDialogRequest.IntegrityResponse integrityResponse = integrityDialogRequest.integrityResponse();
        if (integrityResponse instanceof IntegrityDialogRequest.IntegrityResponse.TokenResponse) {
            IntegrityTokenResponse integrityTokenResponseC = ((IntegrityDialogRequest.IntegrityResponse.TokenResponse) integrityResponse).c();
            if (integrityTokenResponseC instanceof av) {
                bundle.putLong("request.token.sid", ((av) integrityTokenResponseC).a());
            }
        }
        return b(activity, bundle);
    }
}
