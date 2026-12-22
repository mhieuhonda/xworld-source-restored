package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: classes4.dex */
final class l extends StandardIntegrityManager.StandardIntegrityDialogRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f18676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse f18677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f18678d;

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityDialogRequest build() {
        Activity activity;
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse;
        if (this.f18678d == 1 && (activity = this.f18676b) != null && (standardIntegrityResponse = this.f18677c) != null) {
            return new n(this.f18675a, activity, standardIntegrityResponse, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18678d == 0) {
            sb2.append(" typeCode");
        }
        if (this.f18676b == null) {
            sb2.append(" activity");
        }
        if (this.f18677c == null) {
            sb2.append(" standardIntegrityResponse");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityDialogRequest.Builder setActivity(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Null activity");
        }
        this.f18676b = activity;
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityDialogRequest.Builder setStandardIntegrityResponse(StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse) {
        if (standardIntegrityResponse == null) {
            throw new NullPointerException("Null standardIntegrityResponse");
        }
        this.f18677c = standardIntegrityResponse;
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityDialogRequest.Builder setTypeCode(int i10) {
        this.f18675a = i10;
        this.f18678d = (byte) 1;
        return this;
    }
}
