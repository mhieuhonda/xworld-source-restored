package com.google.android.play.core.integrity;

import android.text.TextUtils;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: classes4.dex */
final class be implements StandardIntegrityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bs f18612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final by f18613b;

    public be(bs bsVar, by byVar) {
        this.f18612a = bsVar;
        this.f18613b = byVar;
    }

    public static /* synthetic */ Task a(be beVar, StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest, Long l10) {
        long jB = prepareIntegrityTokenRequest.b();
        long jLongValue = l10.longValue();
        prepareIntegrityTokenRequest.a();
        return Tasks.forResult(new bx(beVar.f18613b, jB, jLongValue, 0));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest) {
        prepareIntegrityTokenRequest.c();
        if (TextUtils.isEmpty(null)) {
            bs bsVar = this.f18612a;
            long jB = prepareIntegrityTokenRequest.b();
            prepareIntegrityTokenRequest.a();
            return bsVar.f(jB, 0).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.play.core.integrity.bd
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final Task then(Object obj) {
                    return be.a(this.f18610a, prepareIntegrityTokenRequest, (Long) obj);
                }
            });
        }
        try {
            by byVar = this.f18613b;
            long jB2 = prepareIntegrityTokenRequest.b();
            prepareIntegrityTokenRequest.c();
            long j10 = Long.parseLong(null);
            prepareIntegrityTokenRequest.a();
            return Tasks.forResult(new bx(byVar, jB2, j10, 0));
        } catch (NumberFormatException e10) {
            return Tasks.forException(e10);
        }
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<Integer> showDialog(StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequest) {
        return this.f18612a.e(standardIntegrityDialogRequest);
    }
}
