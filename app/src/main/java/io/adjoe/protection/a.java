package io.adjoe.protection;

import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import com.tapjoy.TapjoyConstants;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends io.adjoe.protection.core.q implements FaceTecFaceScanProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f27427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f27428b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AdjoeProtectionLibrary.FaceVerificationCallback f27429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected s f27430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f27431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected m f27432f;

    public a(e eVar, s sVar, io.adjoe.protection.core.u uVar, String str, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        this.f27427a = eVar;
        this.f27429c = faceVerificationCallback;
        this.f27430d = sVar;
        this.f27431e = str;
    }

    public abstract void a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback);

    public final void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        if (faceTecSessionResult == null) {
            this.f27427a.b("passport_verification_null_session_result", this.f27432f);
            faceTecFaceScanResultCallback.cancel();
            j jVar = this.f27428b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.f27429c;
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onCancel();
                return;
            }
            return;
        }
        if (faceTecSessionResult.getStatus() != FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY) {
            this.f27427a.b("passport_verification_liveness_not_completed_successfully", this.f27432f.a("reason", faceTecSessionResult.getStatus().toString()));
            faceTecFaceScanResultCallback.cancel();
            j jVar2 = this.f27428b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = this.f27429c;
            jVar2.getClass();
            if (faceVerificationCallback2 != null) {
                faceVerificationCallback2.onCancel();
                return;
            }
            return;
        }
        try {
            JSONObject jSONObjectA = f.a(this.f27430d, faceTecSessionResult);
            if (jSONObjectA != null) {
                this.f27427a.b(jSONObjectA.toString(), (e.c) new C0396a(faceTecFaceScanResultCallback));
                return;
            }
            this.f27427a.b("passport_verification_error", this.f27432f);
            faceTecFaceScanResultCallback.cancel();
            j jVar3 = this.f27428b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback3 = this.f27429c;
            jVar3.getClass();
            if (faceVerificationCallback3 != null) {
                faceVerificationCallback3.onCancel();
            }
        } catch (JSONException e10) {
            this.f27427a.a("passport_verification_error", this.f27432f, e10);
            faceTecFaceScanResultCallback.cancel();
            j jVar4 = this.f27428b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback4 = this.f27429c;
            jVar4.getClass();
            if (faceVerificationCallback4 != null) {
                faceVerificationCallback4.onLivenessCheckFailed();
            }
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.a$a, reason: collision with other inner class name */
    public class C0396a extends e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FaceTecFaceScanResultCallback f27433a;

        public C0396a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
            this.f27433a = faceTecFaceScanResultCallback;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                boolean z10 = jSONObject.getBoolean("ok");
                boolean z11 = jSONObject.getBoolean(TapjoyConstants.TJC_RETRY);
                boolean z12 = jSONObject.getBoolean("alreadyEnrolled");
                boolean z13 = jSONObject.getBoolean("maxAttemptsReached");
                boolean z14 = jSONObject.getBoolean("pendingReview");
                if (z13) {
                    a aVar = a.this;
                    aVar.f27427a.a("passport_verification_max_attemtps", aVar.f27432f);
                    this.f27433a.cancel();
                    j jVar = a.this.f27428b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = a.this.f27429c;
                    jVar.getClass();
                    if (faceVerificationCallback != null) {
                        faceVerificationCallback.onMaxAttemptsReached();
                        return;
                    }
                    return;
                }
                if (z14) {
                    a aVar2 = a.this;
                    aVar2.f27427a.a("passport_verification_pending_review", aVar2.f27432f);
                    this.f27433a.cancel();
                    j jVar2 = a.this.f27428b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = a.this.f27429c;
                    jVar2.getClass();
                    if (faceVerificationCallback2 != null) {
                        faceVerificationCallback2.onPendingReview();
                        return;
                    }
                    return;
                }
                if (z12) {
                    a aVar3 = a.this;
                    aVar3.f27427a.a("passport_verification_already_enrolled", aVar3.f27432f);
                    this.f27433a.cancel();
                    j jVar3 = a.this.f27428b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback3 = a.this.f27429c;
                    jVar3.getClass();
                    if (faceVerificationCallback3 != null) {
                        faceVerificationCallback3.onAlreadyVerified();
                        return;
                    }
                    return;
                }
                if (z11) {
                    a aVar4 = a.this;
                    aVar4.f27427a.a("passport_verification_retry", aVar4.f27432f);
                    this.f27433a.retry();
                    return;
                }
                if (z10) {
                    a aVar5 = a.this;
                    aVar5.f27427a.a("passport_verification_success", aVar5.f27432f);
                    a.this.getClass();
                    a aVar6 = a.this;
                    aVar6.a(this.f27433a, aVar6.f27429c);
                    return;
                }
                a aVar7 = a.this;
                aVar7.f27427a.a("passport_verification_failed", aVar7.f27432f);
                this.f27433a.cancel();
                j jVar4 = a.this.f27428b;
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback4 = a.this.f27429c;
                jVar4.getClass();
                if (faceVerificationCallback4 != null) {
                    faceVerificationCallback4.onLivenessCheckFailed();
                }
            } catch (Exception e10) {
                a aVar8 = a.this;
                aVar8.f27427a.a("passport_verification_error", aVar8.f27432f, e10);
                this.f27433a.cancel();
                j jVar5 = a.this.f27428b;
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback5 = a.this.f27429c;
                jVar5.getClass();
                if (faceVerificationCallback5 != null) {
                    faceVerificationCallback5.onLivenessCheckFailed();
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            a aVar = a.this;
            aVar.f27427a.a("passport_verification_error", aVar.f27432f, exc);
            this.f27433a.cancel();
            j jVar = a.this.f27428b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = a.this.f27429c;
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onLivenessCheckFailed();
            }
        }
    }
}
