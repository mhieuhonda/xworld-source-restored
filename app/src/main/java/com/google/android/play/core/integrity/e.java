package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.play.core.integrity.IntegrityDialogRequest;

/* JADX INFO: loaded from: classes4.dex */
final class e extends IntegrityDialogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f18666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IntegrityDialogRequest.IntegrityResponse f18667c;

    public /* synthetic */ e(int i10, Activity activity, IntegrityDialogRequest.IntegrityResponse integrityResponse, d dVar) {
        this.f18665a = i10;
        this.f18666b = activity;
        this.f18667c = integrityResponse;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final Activity activity() {
        return this.f18666b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityDialogRequest) {
            IntegrityDialogRequest integrityDialogRequest = (IntegrityDialogRequest) obj;
            if (this.f18665a == integrityDialogRequest.typeCode() && this.f18666b.equals(integrityDialogRequest.activity()) && this.f18667c.equals(integrityDialogRequest.integrityResponse())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18665a ^ 1000003) * 1000003) ^ this.f18666b.hashCode()) * 1000003) ^ this.f18667c.hashCode();
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final IntegrityDialogRequest.IntegrityResponse integrityResponse() {
        return this.f18667c;
    }

    public final String toString() {
        IntegrityDialogRequest.IntegrityResponse integrityResponse = this.f18667c;
        return "IntegrityDialogRequest{typeCode=" + this.f18665a + ", activity=" + this.f18666b.toString() + ", integrityResponse=" + integrityResponse.toString() + "}";
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final int typeCode() {
        return this.f18665a;
    }
}
