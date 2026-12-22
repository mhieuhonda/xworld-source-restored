package io.adjoe.protection;

import android.app.Activity;
import android.content.Context;
import com.facetec.sdk.FaceTecSDK;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.vk.silentauth.SilentAuthInfo;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.AdjoeRequestVerification;
import io.adjoe.protection.DeviceUtils;
import io.adjoe.protection.e;
import org.json.JSONException;
import org.json.JSONObject;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class AdjoeProtectionLibrary {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f27381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f27382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f27383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f27384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f27385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static io.adjoe.protection.core.u f27386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static CampaignType f27387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Callback f27388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static l f27389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static AdjoeRequestVerification f27390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile boolean f27391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f27392l;

    public interface Callback {
        void onError(Exception exc);

        void onFinished(String str, String str2);
    }

    public enum CampaignType {
        ORGANIC("organic"),
        AFFILIATE("affiliate"),
        INCENT("incent"),
        NETWORK(TokenDetailActivity.TOKEN_NETWORK),
        NONE("none");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27394a;

        CampaignType(String str) {
            this.f27394a = str;
        }
    }

    public interface FaceVerificationCallback {
        void onAlreadyVerified();

        void onCancel();

        void onError(Exception exc);

        void onLivenessCheckFailed();

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onPendingReview();

        void onSuccess();

        void onTosIsNotAccepted();
    }

    public interface FaceVerificationStatusCallback {
        void onError(Exception exc);

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onNotVerified();

        void onPendingReview();

        void onTosIsNotAccepted();

        void onVerified();
    }

    public interface RequestVerificationCallback {
        void onError(Exception exc);

        void onSuccess(String str);
    }

    public class a implements AdjoeRequestVerification.RequestVerificationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RequestVerificationCallback f27395a;

        public a(RequestVerificationCallback requestVerificationCallback) {
            this.f27395a = requestVerificationCallback;
        }

        @Override // io.adjoe.protection.AdjoeRequestVerification.RequestVerificationCallback
        public final void onError(Exception exc) {
            RequestVerificationCallback requestVerificationCallback = this.f27395a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onError(exc);
            }
        }

        @Override // io.adjoe.protection.AdjoeRequestVerification.RequestVerificationCallback
        public final void onSuccess(String str) {
            RequestVerificationCallback requestVerificationCallback = this.f27395a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onSuccess(str);
            }
        }
    }

    public class d extends e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ m f27407e;

        public d(Context context, boolean z10, String str, boolean z11, m mVar) {
            this.f27403a = context;
            this.f27404b = z10;
            this.f27405c = str;
            this.f27406d = z11;
            this.f27407e = mVar;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(final JSONObject jSONObject) {
            io.adjoe.protection.core.b bVarA = io.adjoe.protection.core.b.a();
            final Context context = this.f27403a;
            final boolean z10 = this.f27404b;
            final String str = this.f27405c;
            final boolean z11 = this.f27406d;
            final m mVar = this.f27407e;
            bVarA.a(new Runnable() { // from class: io.adjoe.protection.x
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.d.a(jSONObject, context, z10, str, z11, mVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(JSONObject jSONObject, Context context, boolean z10, String str, boolean z11, m mVar) {
            try {
                Long lValueOf = Long.valueOf(jSONObject.getLong(ClientData.KEY_CHALLENGE));
                RegisterTokenExtra registerTokenExtra = new RegisterTokenExtra();
                DeviceUtils.f fVarA = DeviceUtils.a(context, String.valueOf(lValueOf), registerTokenExtra, z10);
                AdjoeProtectionLibrary.a(context, str, new p(lValueOf, fVarA.a(), fVarA.b(), registerTokenExtra.udsNames), z10, z11);
            } catch (Throwable th2) {
                if (th2 instanceof UnsatisfiedLinkError) {
                    AdjoeProtectionLibrary.f27381a.a("register_token_error", mVar, th2);
                } else {
                    AdjoeProtectionLibrary.f27381a.a("challenge_error", mVar, th2);
                }
                AdjoeProtectionLibrary.c(new AdjoeProtectionException("Prepare create error", th2));
                AdjoeProtectionLibrary.f27391k = false;
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            AdjoeProtectionLibrary.f27381a.a("challenge_error", this.f27407e, exc);
            AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not get register challenge", exc));
            AdjoeProtectionLibrary.f27391k = false;
        }
    }

    public static void faceVerification(Activity activity, FaceVerificationCallback faceVerificationCallback) throws AdjoeFaceVerificationPluginMissingException {
        try {
            Class.forName("com.facetec.sdk.FaceTecSDK");
            j jVar = new j();
            if (!f27392l) {
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onNotInitialized();
                    return;
                }
                return;
            }
            if (!isTosAccepted(activity)) {
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onTosIsNotAccepted();
                    return;
                }
                return;
            }
            s sVar = new s(activity.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, f27382b, f27384d, f27385e);
            m mVarA = n.a(activity, sVar, f27386f);
            f27381a.a("passport_verification_started", mVarA);
            try {
                f27381a.a(f.a(sVar).toString(), (e.d) new c(activity, jVar, faceVerificationCallback, mVarA));
            } catch (JSONException e10) {
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to create the face verification init body", e10);
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new AdjoeFaceVerificationPluginMissingException();
        }
    }

    public static void faceVerificationStatus(Context context, FaceVerificationStatusCallback faceVerificationStatusCallback) throws AdjoeFaceVerificationPluginMissingException {
        try {
            Class.forName("com.facetec.sdk.FaceTecSDK");
            if (!f27392l) {
                if (faceVerificationStatusCallback != null) {
                    faceVerificationStatusCallback.onNotInitialized();
                }
            } else {
                if (!isTosAccepted(context)) {
                    if (faceVerificationStatusCallback != null) {
                        faceVerificationStatusCallback.onTosIsNotAccepted();
                        return;
                    }
                    return;
                }
                String string = context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(SilentAuthInfo.KEY_UUID, string);
                    f27381a.a(jSONObject.toString(), (e.c) new b(faceVerificationStatusCallback));
                } catch (JSONException e10) {
                    if (faceVerificationStatusCallback != null) {
                        faceVerificationStatusCallback.onError(new AdjoeProtectionException("failed to build the face verification status body", e10));
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new AdjoeFaceVerificationPluginMissingException();
        }
    }

    public static void init(Context context, String str, String str2, String str3, CampaignType campaignType, boolean z10, boolean z11, Callback callback) {
        try {
            initWithException(context, str, str2, str3, campaignType, z10, z11, callback);
        } catch (AdjoeProtectionException e10) {
            if (callback != null) {
                callback.onError(e10);
            }
        }
    }

    public static synchronized void initWithException(Context context, String str, String str2, String str3, CampaignType campaignType, boolean z10, boolean z11, Callback callback) throws AdjoeProtectionException {
        String str4;
        Throwable thB;
        if (f27391k) {
            if (callback != null) {
                callback.onError(new AdjoeProtectionException("already initializing"));
            }
            return;
        }
        f27383c = str2;
        f27381a = e.a(str);
        f27387g = campaignType;
        f27388h = callback;
        String string = context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID);
        String packageName = context.getPackageName();
        f27385e = packageName;
        s sVar = new s(string, f27383c, f27382b, f27384d, packageName);
        int i10 = DeviceUtils.f27411b;
        try {
            str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str4 = null;
        }
        io.adjoe.protection.core.u uVar = new io.adjoe.protection.core.u(str3, str4);
        f27386f = uVar;
        m mVarA = n.a(context, sVar, uVar);
        f27381a.a("init_started", mVarA);
        f27391k = true;
        try {
            thB = DeviceUtils.b();
        } catch (Exception e10) {
            f27381a.a("init_error", mVarA, e10);
            f27391k = false;
            if (e10 instanceof AdjoeProtectionNativeException) {
                throw e10;
            }
            if (callback != null) {
                callback.onError(new AdjoeProtectionException("Init error", e10));
            }
        }
        if (thB == null) {
            a(context, z10, z11);
        } else {
            f27381a.a("init_error", mVarA, thB);
            f27391k = false;
            throw new AdjoeProtectionNativeException(thB);
        }
    }

    public static boolean isTosAccepted(Context context) {
        return context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
    }

    public static void requestVerification(Context context, String str, RequestVerificationCallback requestVerificationCallback) {
        if (f27390j == null) {
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onError(new AdjoeProtectionException("not initialized"));
            }
        } else if (f27392l) {
            f27390j.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, f27382b, f27384d, f27385e), str, new a(requestVerificationCallback));
        } else if (requestVerificationCallback != null) {
            requestVerificationCallback.onError(new AdjoeProtectionException("not initialized"));
        }
    }

    public static void setAdvertisingId(String str) {
        f27382b = str;
    }

    public static void setClientUserId(String str) {
        f27384d = str;
    }

    public static void setTosAccepted(Context context, boolean z10) {
        q.a(context, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Exception exc) {
        f27388h.onError(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(final Exception exc) {
        if (f27388h != null) {
            io.adjoe.protection.core.b.a().c(new Runnable() { // from class: io.adjoe.protection.u
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.b(exc);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, String str2) {
        f27388h.onFinished(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(final String str, final String str2) {
        if (f27388h != null) {
            io.adjoe.protection.core.b.a().c(new Runnable() { // from class: io.adjoe.protection.w
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.b(str, str2);
                }
            });
        }
    }

    private static void a(final Context context, final boolean z10, final boolean z11) {
        final m mVarA = n.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, f27382b, f27384d, f27385e), f27386f);
        String str = f27382b;
        if (str != null) {
            try {
                a(context, str, z10, z11);
                return;
            } catch (Exception e10) {
                f27381a.a("register_token_error", mVarA, e10);
                c(new AdjoeProtectionException("Prepare advertisingId error", e10));
                f27391k = false;
                return;
            }
        }
        DeviceUtils.a(context, new DeviceUtils.b() { // from class: io.adjoe.protection.v
            @Override // io.adjoe.protection.DeviceUtils.b
            public final void a(String str2) {
                AdjoeProtectionLibrary.a(context, z10, z11, mVarA, str2);
            }
        });
    }

    public class c extends e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f27397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f27398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FaceVerificationCallback f27399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f27400d;

        public class a implements FaceTecSDK.InitializeCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f27401a;

            public a(int i10) {
                this.f27401a = i10;
            }

            public final void onCompletion(boolean z10) {
                if (z10) {
                    c cVar = c.this;
                    AdjoeProtectionLibrary.a(cVar.f27397a, cVar.f27399c, this.f27401a);
                    return;
                }
                c cVar2 = c.this;
                j jVar = cVar2.f27398b;
                FaceVerificationCallback faceVerificationCallback = cVar2.f27399c;
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to initialize the face verification");
                jVar.getClass();
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        }

        public c(Activity activity, j jVar, FaceVerificationCallback faceVerificationCallback, m mVar) {
            this.f27397a = activity;
            this.f27398b = jVar;
            this.f27399c = faceVerificationCallback;
            this.f27400d = mVar;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                String string = jSONObject.getString("deviceLicenseKey");
                String string2 = jSONObject.getString("publicFaceMapEncryptionKey");
                String string3 = jSONObject.getString("licenseText");
                int i10 = jSONObject.getInt("verificationMode");
                FaceTecSDK.setCustomization(t.a());
                FaceTecSDK.initializeInProductionMode(this.f27397a, string3, string, string2, new a(i10));
            } catch (Exception e10) {
                AdjoeProtectionLibrary.f27381a.a("passport_verification_error_init", this.f27400d, e10);
                j jVar = this.f27398b;
                FaceVerificationCallback faceVerificationCallback = this.f27399c;
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("face verification error", e10);
                jVar.getClass();
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            AdjoeProtectionLibrary.f27381a.a("passport_verification_error_init", this.f27400d, exc);
            j jVar = this.f27398b;
            FaceVerificationCallback faceVerificationCallback = this.f27399c;
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("Could not init face verification", exc);
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onError(adjoeProtectionException);
            }
        }
    }

    public class b extends e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FaceVerificationStatusCallback f27396a;

        public b(FaceVerificationStatusCallback faceVerificationStatusCallback) {
            this.f27396a = faceVerificationStatusCallback;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                boolean z10 = jSONObject.getBoolean("verified");
                boolean z11 = jSONObject.getBoolean("pendingReview");
                boolean z12 = jSONObject.getBoolean("maxAttemptsReached");
                FaceVerificationStatusCallback faceVerificationStatusCallback = this.f27396a;
                if (faceVerificationStatusCallback == null) {
                    return;
                }
                if (z11) {
                    faceVerificationStatusCallback.onPendingReview();
                    return;
                }
                if (z12) {
                    faceVerificationStatusCallback.onMaxAttemptsReached();
                } else if (z10) {
                    faceVerificationStatusCallback.onVerified();
                } else {
                    faceVerificationStatusCallback.onNotVerified();
                }
            } catch (Exception e10) {
                FaceVerificationStatusCallback faceVerificationStatusCallback2 = this.f27396a;
                if (faceVerificationStatusCallback2 != null) {
                    faceVerificationStatusCallback2.onError(new AdjoeProtectionException("face verification status response body error", e10));
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            FaceVerificationStatusCallback faceVerificationStatusCallback = this.f27396a;
            if (faceVerificationStatusCallback != null) {
                faceVerificationStatusCallback.onError(new AdjoeProtectionException("face verification status response error", exc));
            }
        }
    }

    private static void a(Context context, String str, boolean z10, boolean z11) throws JSONException {
        f27381a.a(new d(context, z10, str, z11, n.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, str, f27384d, f27385e), f27386f)));
    }

    public static void a(Activity activity, FaceVerificationCallback faceVerificationCallback, int i10) {
        j jVar = new j();
        s sVar = new s(activity.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, f27382b, f27384d, f27385e);
        m mVarA = n.a(activity, sVar, f27386f);
        try {
            f27381a.b(f.a(sVar).toString(), (e.d) new io.adjoe.protection.b(i10, sVar, faceVerificationCallback, activity, mVarA, jVar));
        } catch (JSONException e10) {
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to create the face verification init body", e10);
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onError(adjoeProtectionException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context, boolean z10, boolean z11, m mVar, String str) {
        f27382b = str;
        try {
            a(context, str, z10, z11);
        } catch (Exception e10) {
            f27381a.a("register_token_error", mVar, e10);
            c(new AdjoeProtectionException("Prepare advertisingId error", e10));
            f27391k = false;
        }
    }

    public static void a(Context context, String str, p pVar, boolean z10, boolean z11) throws JSONException {
        f27381a.a();
        if (f27392l) {
            String string = f.b(context, f27383c, f27384d, str, pVar, f27387g.f27394a, f27386f, z10).toString();
            String string2 = context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID);
            m mVarA = n.a(context, new s(string2, f27383c, f27382b, f27384d, f27385e), f27386f);
            mVarA.a("event", "update");
            f27381a.e(string, new io.adjoe.protection.c(mVarA, context, z10, string2));
            return;
        }
        String string3 = f.a(context, f27383c, f27384d, str, pVar, f27387g.f27394a, f27386f, z10, z11).toString();
        m mVarA2 = n.a(context, new s("", f27383c, f27382b, f27384d, f27385e), f27386f);
        mVarA2.a("event", "create");
        f27381a.d(string3, new io.adjoe.protection.d(mVarA2, context, z10));
    }

    public static void a(Context context, String str, boolean z10) {
        f27391k = false;
        f27392l = true;
        if (f27392l && str != null && !str.isEmpty()) {
            l lVarA = l.a(f27381a, f27386f, Long.parseLong(str));
            f27389i = lVarA;
            f27390j = AdjoeRequestVerification.a(lVarA);
        }
        if (f27389i == null) {
            return;
        }
        f27389i.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID), f27383c, f27382b, f27384d, f27385e), z10);
    }
}
