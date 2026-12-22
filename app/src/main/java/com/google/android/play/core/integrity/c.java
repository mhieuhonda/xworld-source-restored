package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.play.core.integrity.IntegrityDialogRequest;

/* JADX INFO: loaded from: classes4.dex */
final class c extends IntegrityDialogRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f18662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IntegrityDialogRequest.IntegrityResponse f18663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f18664d;

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.Builder
    public final IntegrityDialogRequest build() {
        Activity activity;
        IntegrityDialogRequest.IntegrityResponse integrityResponse;
        if (this.f18664d == 1 && (activity = this.f18662b) != null && (integrityResponse = this.f18663c) != null) {
            return new e(this.f18661a, activity, integrityResponse, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18664d == 0) {
            sb2.append(" typeCode");
        }
        if (this.f18662b == null) {
            sb2.append(" activity");
        }
        if (this.f18663c == null) {
            sb2.append(" integrityResponse");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.Builder
    public final IntegrityDialogRequest.Builder setActivity(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Null activity");
        }
        this.f18662b = activity;
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.Builder
    public final IntegrityDialogRequest.Builder setIntegrityResponse(IntegrityDialogRequest.IntegrityResponse integrityResponse) {
        if (integrityResponse == null) {
            throw new NullPointerException("Null integrityResponse");
        }
        this.f18663c = integrityResponse;
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.Builder
    public final IntegrityDialogRequest.Builder setTypeCode(int i10) {
        this.f18661a = i10;
        this.f18664d = (byte) 1;
        return this;
    }
}
