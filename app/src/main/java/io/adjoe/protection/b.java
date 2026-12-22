package io.adjoe.protection;

import android.app.Activity;
import com.facetec.sdk.FaceTecSessionActivity;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class b extends e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f27435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f27436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AdjoeProtectionLibrary.FaceVerificationCallback f27437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Activity f27438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m f27439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f27440f;

    public b(int i10, s sVar, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback, Activity activity, m mVar, j jVar) {
        this.f27435a = i10;
        this.f27436b = sVar;
        this.f27437c = faceVerificationCallback;
        this.f27438d = activity;
        this.f27439e = mVar;
        this.f27440f = jVar;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("sessionToken");
            if (this.f27435a != 2) {
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.f27437c;
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(new AdjoeProtectionException("server error"));
                    return;
                }
                return;
            }
            e eVar = AdjoeProtectionLibrary.f27381a;
            s sVar = this.f27436b;
            io.adjoe.protection.core.u uVar = AdjoeProtectionLibrary.f27386f;
            k kVar = new k(eVar, sVar, uVar, string, this.f27437c);
            Activity activity = this.f27438d;
            kVar.f27432f = n.a(activity, sVar, uVar);
            FaceTecSessionActivity.createAndLaunchSession(activity, kVar, kVar.f27431e);
        } catch (Exception e10) {
            AdjoeProtectionLibrary.f27381a.a("passport_verification_error_session", this.f27439e, e10);
            j jVar = this.f27440f;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = this.f27437c;
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("face verification error", e10);
            jVar.getClass();
            if (faceVerificationCallback2 != null) {
                faceVerificationCallback2.onError(adjoeProtectionException);
            }
        }
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.f27381a.a("passport_verification_error_session", this.f27439e, exc);
        j jVar = this.f27440f;
        AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.f27437c;
        AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("Could not get the face verification session", exc);
        jVar.getClass();
        if (faceVerificationCallback != null) {
            faceVerificationCallback.onError(adjoeProtectionException);
        }
    }
}
