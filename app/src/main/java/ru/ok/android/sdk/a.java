package ru.ok.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.io.IOException;
import java.util.Collection;
import java.util.Currency;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.sdk.util.OkAuthType;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f45324b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f45325a;
    protected boolean allowDebugOkSso;
    protected String mAccessToken;
    protected final String mAppId;
    protected final String mAppKey;
    protected String mSessionSecretKey;
    protected final eo.b okPayment;
    protected String sdkToken;

    /* JADX INFO: renamed from: ru.ok.android.sdk.a$a, reason: collision with other inner class name */
    public class RunnableC0650a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ru.ok.android.sdk.b f45326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45327b;

        public RunnableC0650a(ru.ok.android.sdk.b bVar, String str) {
            this.f45326a = bVar;
            this.f45327b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45326a.onError(this.f45327b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ru.ok.android.sdk.b f45329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f45330b;

        public b(ru.ok.android.sdk.b bVar, JSONObject jSONObject) {
            this.f45329a = bVar;
            this.f45330b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45329a.onSuccess(this.f45330b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ru.ok.android.sdk.b f45332a;

        public c(ru.ok.android.sdk.b bVar) {
            this.f45332a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strRequest = a.this.request("users.getLoggedInUser", (Map<String, String>) null, "get");
                if (strRequest == null || strRequest.length() <= 2 || !TextUtils.isDigitsOnly(strRequest.substring(1, strRequest.length() - 1))) {
                    try {
                        JSONObject jSONObject = new JSONObject(strRequest);
                        if (jSONObject.has(d.PARAM_ERROR_MSG)) {
                            a.this.notifyFailed(this.f45332a, jSONObject.getString(d.PARAM_ERROR_MSG));
                            return;
                        }
                    } catch (JSONException unused) {
                    }
                    a.this.notifyFailed(this.f45332a, strRequest);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("access_token", a.this.mAccessToken);
                    jSONObject2.put(d.PARAM_SESSION_SECRET_KEY, a.this.mSessionSecretKey);
                    jSONObject2.put(d.PARAM_LOGGED_IN_USER, strRequest);
                } catch (JSONException unused2) {
                }
                a.this.c();
                a.this.notifySuccess(this.f45332a, jSONObject2);
            } catch (IOException e10) {
                a.this.notifyFailed(this.f45332a, e10.getMessage());
            }
        }
    }

    public a(Context context, String str, String str2) {
        this.f45325a = context;
        this.mAppId = str;
        this.mAppKey = str2;
        this.okPayment = new eo.b(context);
        this.mAccessToken = e.c(context);
        this.mSessionSecretKey = e.d(context);
        this.sdkToken = e.b(context);
    }

    public static a createInstance(Context context, String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException(context.getString(R$string.no_application_data));
        }
        if (f45324b == null) {
            f45324b = new a(context.getApplicationContext(), str, str2);
        }
        return f45324b;
    }

    public static a getInstance() {
        a aVar = f45324b;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("No instance available. Odnoklassniki.createInstance() needs to be called before Odnoklassniki.getInstance()");
    }

    public static boolean hasInstance() {
        return f45324b != null;
    }

    public final void b() {
        CookieManager.getInstance().removeAllCookies(null);
    }

    public final void c() {
        this.okPayment.init();
    }

    public final void checkValidTokens(ru.ok.android.sdk.b bVar) {
        if (this.mAccessToken == null || this.mSessionSecretKey == null) {
            notifyFailed(bVar, this.f45325a.getString(R$string.no_valid_token));
        } else {
            new Thread(new c(bVar)).start();
        }
    }

    public final void clearTokens() {
        this.mAccessToken = null;
        this.mSessionSecretKey = null;
        this.sdkToken = null;
        e.e(this.f45325a);
        b();
    }

    public final void d(Activity activity, Class cls, HashMap map, int i10) {
        Intent intent = new Intent(activity, (Class<?>) cls);
        intent.putExtra(d.PARAM_APP_ID, this.mAppId);
        intent.putExtra("access_token", this.mAccessToken);
        intent.putExtra(d.PARAM_SESSION_SECRET_KEY, this.mSessionSecretKey);
        intent.putExtra(d.PARAM_WIDGET_ARGS, map);
        activity.startActivityForResult(intent, i10);
    }

    public final void e(Map map) {
        StringBuilder sb2 = new StringBuilder(100);
        for (Map.Entry entry : map.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append("=");
            sb2.append((String) entry.getValue());
        }
        map.put(d.PARAM_SIGN, eo.a.toMD5(sb2.toString() + this.mSessionSecretKey));
    }

    public final String inviteFriends(Collection<String> collection, String str, String... strArr) throws IOException {
        if (collection == null || collection.isEmpty()) {
            throw new IllegalArgumentException(this.f45325a.getString(R$string.friend_uids_cant_be_empty));
        }
        String strJoin = TextUtils.join(",", collection);
        HashMap map = new HashMap();
        map.put("uids", strJoin);
        if (!TextUtils.isEmpty(str)) {
            map.put("text", str);
        }
        if (strArr != null && strArr.length > 0) {
            map.put("devices", TextUtils.join(",", strArr));
        }
        return request("friends.appInvite", map, "get");
    }

    public boolean isActivityRequestInvite(int i10) {
        return i10 == 22892;
    }

    public boolean isActivityRequestOAuth(int i10) {
        return i10 == 22890;
    }

    public boolean isActivityRequestPost(int i10) {
        return i10 == 22891;
    }

    public boolean isActivityRequestSuggest(int i10) {
        return i10 == 22893;
    }

    public boolean isActivityRequestViral(int i10) {
        return isActivityRequestPost(i10) || isActivityRequestInvite(i10) || isActivityRequestSuggest(i10);
    }

    public final void notifyFailed(ru.ok.android.sdk.b bVar, String str) {
        if (bVar != null) {
            eo.d.executeOnMain(new RunnableC0650a(bVar, str));
        }
    }

    public final void notifySuccess(ru.ok.android.sdk.b bVar, JSONObject jSONObject) {
        if (bVar != null) {
            eo.d.executeOnMain(new b(bVar, jSONObject));
        }
    }

    public boolean onActivityResultResult(int i10, int i11, @Nullable Intent intent, ru.ok.android.sdk.b bVar) {
        if (!isActivityRequestViral(i10)) {
            return false;
        }
        if (intent == null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d.PARAM_ACTIVITY_RESULT, i11);
            } catch (JSONException unused) {
            }
            bVar.onError(jSONObject.toString());
            return true;
        }
        if (intent.hasExtra("error")) {
            bVar.onError(intent.getStringExtra("error"));
            return true;
        }
        try {
            bVar.onSuccess(new JSONObject(intent.getStringExtra("result")));
            return true;
        } catch (JSONException unused2) {
            bVar.onError(intent.getStringExtra("result"));
            return true;
        }
    }

    public boolean onAuthActivityResult(int i10, int i11, @Nullable Intent intent, ru.ok.android.sdk.b bVar) {
        if (!isActivityRequestOAuth(i10)) {
            return false;
        }
        if (intent == null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d.PARAM_ACTIVITY_RESULT, i11);
            } catch (JSONException unused) {
            }
            bVar.onError(jSONObject.toString());
            return true;
        }
        String stringExtra = intent.getStringExtra("access_token");
        if (stringExtra == null) {
            bVar.onError(intent.getStringExtra("error"));
            return true;
        }
        String stringExtra2 = intent.getStringExtra(d.PARAM_SESSION_SECRET_KEY);
        String stringExtra3 = intent.getStringExtra(d.PARAM_REFRESH_TOKEN);
        long longExtra = intent.getLongExtra("expires_in", 0L);
        this.mAccessToken = stringExtra;
        if (stringExtra2 == null) {
            stringExtra2 = stringExtra3;
        }
        this.mSessionSecretKey = stringExtra2;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("access_token", this.mAccessToken);
            jSONObject2.put(d.PARAM_SESSION_SECRET_KEY, this.mSessionSecretKey);
            if (longExtra > 0) {
                jSONObject2.put("expires_in", longExtra);
            }
        } catch (JSONException unused2) {
        }
        c();
        bVar.onSuccess(jSONObject2);
        return true;
    }

    public void performAppInvite(Activity activity, HashMap<String, String> map) {
        d(activity, OkAppInviteActivity.class, map, d.OK_INVITING_REQUEST_CODE);
    }

    public void performAppSuggest(Activity activity, HashMap<String, String> map) {
        d(activity, OkAppSuggestActivity.class, map, d.OK_SUGGESTING_REQUEST_CODE);
    }

    public void performPosting(Activity activity, String str, boolean z10, @Nullable HashMap<String, String> map) {
        Intent intent = new Intent(activity, (Class<?>) OkPostingActivity.class);
        intent.putExtra(d.PARAM_APP_ID, this.mAppId);
        intent.putExtra(d.PARAM_ATTACHMENT, str);
        intent.putExtra("access_token", this.mAccessToken);
        intent.putExtra(d.PARAM_WIDGET_ARGS, map);
        intent.putExtra(d.PARAM_SESSION_SECRET_KEY, this.mSessionSecretKey);
        intent.putExtra(d.PARAM_USER_TEXT_ENABLE, z10);
        activity.startActivityForResult(intent, d.OK_POSTING_REQUEST_CODE);
    }

    public void reportPayment(String str, String str2, Currency currency) {
        this.okPayment.report(str, str2, currency);
    }

    @Deprecated
    public final String request(String str, Map<String, String> map, String str2) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(this.f45325a.getString(R$string.api_method_cant_be_empty));
        }
        TreeMap treeMap = new TreeMap();
        if (map != null && !map.isEmpty()) {
            treeMap.putAll(map);
        }
        treeMap.put(d.PARAM_APP_KEY, this.mAppKey);
        treeMap.put("method", str);
        treeMap.put("platform", d.APP_PLATFORM);
        e(treeMap);
        treeMap.put("access_token", this.mAccessToken);
        return eo.c.executeRequest(treeMap);
    }

    public final void requestAuthorization(Activity activity, @Nullable String str, OkAuthType okAuthType, String... strArr) {
        Intent intent = new Intent(activity, (Class<?>) OkAuthActivity.class);
        intent.putExtra("client_id", this.mAppId);
        intent.putExtra(d.PARAM_APP_KEY, this.mAppKey);
        intent.putExtra("redirect_uri", str);
        intent.putExtra("auth_type", okAuthType);
        intent.putExtra(d.PARAM_SCOPES, strArr);
        intent.putExtra(d.PARAM_ALLOW_DEBUG_OK_SSO, this.allowDebugOkSso);
        activity.startActivityForResult(intent, d.OK_AUTH_REQUEST_CODE);
    }

    public final String request(String str, @Nullable Map<String, String> map, @Nullable EnumSet<OkRequestMode> enumSet) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            if (enumSet == null) {
                enumSet = OkRequestMode.DEFAULT;
            }
            TreeMap treeMap = new TreeMap();
            if (map != null && !map.isEmpty()) {
                treeMap.putAll(map);
            }
            treeMap.put(d.PARAM_APP_KEY, this.mAppKey);
            treeMap.put("method", str);
            treeMap.put("platform", d.APP_PLATFORM);
            if (enumSet.contains(OkRequestMode.SDK_SESSION)) {
                if (!TextUtils.isEmpty(this.sdkToken)) {
                    treeMap.put(d.PARAM_SDK_TOKEN, this.sdkToken);
                } else {
                    throw new IllegalArgumentException("SDK token is required for method call, have not forget to call sdkInit?");
                }
            }
            if (enumSet.contains(OkRequestMode.SIGNED)) {
                e(treeMap);
                treeMap.put("access_token", this.mAccessToken);
            }
            return eo.c.executeRequest(treeMap);
        }
        throw new IllegalArgumentException(this.f45325a.getString(R$string.api_method_cant_be_empty));
    }

    public final void request(String str, Map<String, String> map, String str2, ru.ok.android.sdk.b bVar) throws IOException {
        String strRequest = request(str, map, str2);
        try {
            JSONObject jSONObject = new JSONObject(strRequest);
            if (jSONObject.has(d.PARAM_ERROR_MSG)) {
                notifyFailed(bVar, jSONObject.getString(d.PARAM_ERROR_MSG));
            } else {
                notifySuccess(bVar, jSONObject);
            }
        } catch (JSONException unused) {
            notifyFailed(bVar, strRequest);
        }
    }
}
