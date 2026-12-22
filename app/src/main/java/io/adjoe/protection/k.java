package io.adjoe.protection;

import com.facetec.sdk.FaceTecFaceScanResultCallback;
import io.adjoe.protection.AdjoeProtectionLibrary;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f27538g;

    public k(e eVar, s sVar, io.adjoe.protection.core.u uVar, String str, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        super(eVar, sVar, uVar, str, faceVerificationCallback);
        this.f27538g = new j();
    }

    @Override // io.adjoe.protection.a
    public final void a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        faceTecFaceScanResultCallback.succeed();
        this.f27538g.getClass();
        if (faceVerificationCallback != null) {
            faceVerificationCallback.onSuccess();
        }
    }
}
