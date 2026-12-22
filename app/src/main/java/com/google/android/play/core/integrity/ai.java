package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
final class ai implements IntegrityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ar f18562a;

    public ai(ar arVar) {
        this.f18562a = arVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.f18562a.c(integrityTokenRequest);
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<Integer> showDialog(IntegrityDialogRequest integrityDialogRequest) {
        return this.f18562a.d(integrityDialogRequest);
    }
}
