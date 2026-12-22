package ru.ok.android.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.net.URLEncoder;
import ru.ok.android.sdk.util.OkAuthType;

/* JADX INFO: loaded from: classes8.dex */
public class OkAuthActivity extends Activity {
    public static final int RESULT_FAILED = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f45309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f45311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f45312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OkAuthType f45313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f45314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f45315g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebView f45316h;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkAuthActivity.this.d();
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f45318a;

        public b(String str) {
            this.f45318a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkAuthActivity.this.onFail(this.f45318a);
        }
    }

    public class c extends ru.ok.android.sdk.c {
        public c(Context context) {
            super(context);
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            OkAuthActivity.this.i(getErrorMessage(i10));
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            OkAuthActivity.this.i(getErrorMessage(sslError));
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2;
            if (!str.startsWith(OkAuthActivity.this.f45311c)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            String[] strArrSplit = Uri.parse(str).getFragment().split("&");
            int length = strArrSplit.length;
            String str3 = null;
            int i10 = 0;
            long j10 = 0;
            String str4 = null;
            String str5 = null;
            while (true) {
                if (i10 >= length) {
                    if (str3 != null) {
                        OkAuthActivity.this.onSuccess(str3, str5, j10);
                    } else {
                        OkAuthActivity.this.onFail(str4);
                    }
                    return true;
                }
                String[] strArrSplit2 = strArrSplit[i10].split("=");
                if (strArrSplit2.length == 2) {
                    String str6 = strArrSplit2[0];
                    str2 = strArrSplit2[1];
                    str6.getClass();
                    switch (str6) {
                        case "access_token":
                            str3 = str2;
                            break;
                        case "refresh_token":
                        case "session_secret_key":
                            str5 = str2;
                            break;
                        case "expires_in":
                            if (!str2.isEmpty()) {
                                j10 = Long.parseLong(str2);
                                break;
                            } else {
                                j10 = 0;
                                break;
                            }
                            break;
                        case "error":
                            str4 = str2;
                            break;
                    }
                }
                i10++;
            }
        }
    }

    public final void d() {
        if (!f()) {
            onFail(getString(R$string.no_application_data));
            return;
        }
        OkAuthType okAuthType = this.f45313e;
        OkAuthType okAuthType2 = OkAuthType.NATIVE_SSO;
        if (okAuthType == okAuthType2 || okAuthType == OkAuthType.ANY) {
            if (j()) {
                this.f45315g = true;
                return;
            } else if (this.f45313e == okAuthType2) {
                onFail(getString(R$string.no_ok_application_installed));
                return;
            }
        }
        OkAuthType okAuthType3 = this.f45313e;
        if (okAuthType3 == OkAuthType.WEBVIEW_OAUTH || okAuthType3 == OkAuthType.ANY) {
            WebView webView = this.f45316h;
            String strE = e();
            JSHookAop.loadUrl(webView, strE);
            webView.loadUrl(strE);
        }
    }

    public final String e() {
        String str = String.format(d.OAUTH_GET_TOKEN_URL, this.f45309a, this.f45311c);
        String[] strArr = this.f45312d;
        if (strArr == null || strArr.length <= 0) {
            return str;
        }
        return str + "&scope=" + URLEncoder.encode(TextUtils.join(";", strArr));
    }

    public final boolean f() {
        return (this.f45309a == null || this.f45310b == null) ? false : true;
    }

    public final void g() {
        WebView webView = (WebView) findViewById(R$id.web_view);
        this.f45316h = webView;
        webView.setWebViewClient(new c(this));
        this.f45316h.getSettings().setJavaScriptEnabled(true);
    }

    public final ResolveInfo h(Intent intent, String str) {
        intent.setClassName(str, "ru.ok.android.external.LoginExternal");
        return getPackageManager().resolveActivity(intent, 0);
    }

    public final void i(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str);
        builder.setPositiveButton(getString(R$string.retry), new a());
        builder.setNegativeButton(getString(R$string.cancel), new b(str));
        builder.show();
    }

    public final boolean j() {
        boolean z10;
        Intent intent = new Intent();
        ResolveInfo resolveInfoH = h(intent, "ru.ok.android");
        if (this.f45314f && resolveInfoH == null) {
            resolveInfoH = h(intent, "ru.ok.android.debug");
        }
        if (resolveInfoH == null) {
            return false;
        }
        try {
            z10 = false;
            for (Signature signature : getPackageManager().getPackageInfo(resolveInfoH.activityInfo.packageName, 64).signatures) {
                try {
                    if (signature.toCharsString().equals("3082025b308201c4a00302010202044f6760f9300d06092a864886f70d01010505003071310c300a06035504061303727573310c300a06035504081303737062310c300a0603550407130373706231163014060355040a130d4f646e6f6b6c6173736e696b6931143012060355040b130b6d6f62696c65207465616d311730150603550403130e416e647265792041736c616d6f763020170d3132303331393136333831375a180f32303636313232313136333831375a3071310c300a06035504061303727573310c300a06035504081303737062310c300a0603550407130373706231163014060355040a130d4f646e6f6b6c6173736e696b6931143012060355040b130b6d6f62696c65207465616d311730150603550403130e416e647265792041736c616d6f7630819f300d06092a864886f70d010101050003818d003081890281810080bea15bf578b898805dfd26346b2fbb662889cd6aba3f8e53b5b27c43a984eeec9a5d21f6f11667d987b77653f4a9651e20b94ff10594f76a93a6a36e6a42f4d851847cf1da8d61825ce020b7020cd1bc2eb435b0d416908be9393516ca1976ff736733c1d48ff17cd57f21ad49e05fc99384273efc5546e4e53c5e9f391c430203010001300d06092a864886f70d0101050500038181007d884df69a9748eabbdcfe55f07360433b23606d3b9d4bca03109c3ffb80fccb7809dfcbfd5a466347f1daf036fbbf1521754c2d1d999f9cbc66b884561e8201459aa414677e411e66360c3840ca4727da77f6f042f2c011464e99f34ba7df8b4bceb4fa8231f1d346f4063f7ba0e887918775879e619786728a8078c76647ed")) {
                        z10 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            z10 = false;
        }
        if (z10) {
            intent.putExtra("client_id", this.f45309a);
            intent.putExtra(d.PARAM_CLIENT_SECRET, "6C6B6397C2BCE5EDB7290039");
            intent.putExtra("redirect_uri", this.f45311c);
            String[] strArr = this.f45312d;
            if (strArr != null && strArr.length > 0) {
                intent.putExtra(d.PARAM_SCOPES, strArr);
            }
            try {
                startActivityForResult(intent, 31337);
            } catch (ActivityNotFoundException unused3) {
                return false;
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            r0 = 31337(0x7a69, float:4.3912E-41)
            if (r6 != r0) goto L40
            r6 = 0
            r5.f45315g = r6
            if (r8 == 0) goto L10
            java.lang.String r6 = "error"
            java.lang.String r6 = r8.getStringExtra(r6)
            goto L12
        L10:
            java.lang.String r6 = ""
        L12:
            r0 = -1
            if (r7 != r0) goto L39
            java.lang.String r7 = "access_token"
            java.lang.String r7 = r8.getStringExtra(r7)
            java.lang.String r0 = "session_secret_key"
            java.lang.String r0 = r8.getStringExtra(r0)
            java.lang.String r1 = "refresh_token"
            java.lang.String r1 = r8.getStringExtra(r1)
            java.lang.String r2 = "expires_in"
            r3 = 0
            long r2 = r8.getLongExtra(r2, r3)
            if (r7 == 0) goto L39
            if (r0 == 0) goto L34
            goto L35
        L34:
            r0 = r1
        L35:
            r5.onSuccess(r7, r0, r2)
            goto L3c
        L39:
            r5.onFail(r6)
        L3c:
            r5.finish()
            return
        L40:
            super.onActivityResult(r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.sdk.OkAuthActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.ok_auth_activity);
        g();
        if (bundle == null) {
            bundle = getIntent().getExtras();
        }
        this.f45309a = bundle.getString("client_id");
        this.f45310b = bundle.getString(d.PARAM_APP_KEY);
        String string = bundle.getString("redirect_uri");
        this.f45311c = string;
        if (string == null) {
            this.f45311c = "okauth://auth";
        }
        this.f45312d = bundle.getStringArray(d.PARAM_SCOPES);
        this.f45313e = (OkAuthType) bundle.getSerializable("auth_type");
        this.f45314f = bundle.getBoolean(d.PARAM_ALLOW_DEBUG_OK_SSO);
        boolean z10 = bundle.getBoolean("SSO_STARTED", false);
        this.f45315g = z10;
        if (z10) {
            return;
        }
        d();
    }

    public final void onFail(String str) {
        Intent intent = new Intent();
        intent.putExtra("error", str);
        setResult(2, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (4 != i10) {
            return false;
        }
        i(getString(R$string.authorization_canceled));
        return true;
    }

    @Override // android.app.Activity
    @SensorsDataInstrumented
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        PushAutoTrackHelper.onNewIntent(this, intent);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("client_id", this.f45309a);
        bundle.putString(d.PARAM_APP_KEY, this.f45310b);
        bundle.putString("redirect_uri", this.f45311c);
        bundle.putStringArray(d.PARAM_SCOPES, this.f45312d);
        bundle.putSerializable("auth_type", this.f45313e);
        bundle.putBoolean("SSO_STARTED", this.f45315g);
    }

    public final void onSuccess(String str, String str2, long j10) {
        e.f(this, str, str2);
        Intent intent = new Intent();
        intent.putExtra("access_token", str);
        intent.putExtra(d.PARAM_SESSION_SECRET_KEY, str2);
        if (j10 > 0) {
            intent.putExtra("expires_in", j10);
        }
        setResult(-1, intent);
        finish();
    }
}
