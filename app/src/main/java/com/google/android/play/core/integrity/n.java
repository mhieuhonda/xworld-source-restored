package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: classes4.dex */
final class n extends StandardIntegrityManager.StandardIntegrityDialogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f18684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse f18685c;

    public /* synthetic */ n(int i10, Activity activity, StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse, m mVar) {
        this.f18683a = i10;
        this.f18684b = activity;
        this.f18685c = standardIntegrityResponse;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest
    public final Activity activity() {
        return this.f18684b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof StandardIntegrityManager.StandardIntegrityDialogRequest) {
            StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequest = (StandardIntegrityManager.StandardIntegrityDialogRequest) obj;
            if (this.f18683a == standardIntegrityDialogRequest.typeCode() && this.f18684b.equals(standardIntegrityDialogRequest.activity()) && this.f18685c.equals(standardIntegrityDialogRequest.standardIntegrityResponse())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18683a ^ 1000003) * 1000003) ^ this.f18684b.hashCode()) * 1000003) ^ this.f18685c.hashCode();
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest
    public final StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse() {
        return this.f18685c;
    }

    public final String toString() {
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse = this.f18685c;
        return "StandardIntegrityDialogRequest{typeCode=" + this.f18683a + ", activity=" + this.f18684b.toString() + ", standardIntegrityResponse=" + standardIntegrityResponse.toString() + "}";
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest
    public final int typeCode() {
        return this.f18683a;
    }
}
