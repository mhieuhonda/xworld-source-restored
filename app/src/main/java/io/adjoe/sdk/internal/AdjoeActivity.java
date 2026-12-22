package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.a3;
import androidx.core.view.q1;
import androidx.core.view.w0;
import androidx.fragment.app.FragmentActivity;
import com.google.common.net.HttpHeaders;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.h7;
import io.adjoe.core.net.k9;
import io.adjoe.core.net.md;
import io.adjoe.core.net.n7;
import io.adjoe.core.net.t5;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.v;
import io.adjoe.core.net.w;
import io.adjoe.core.net.yf;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.R;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes6.dex */
public class AdjoeActivity extends FragmentActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final LogTag f27739s = f7.f26071m;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ByteArrayInputStream f27740t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Map f27741u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final WebResourceResponse f27742v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebView f27744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlaytimeParams f27745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f27748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProgressBar f27749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f27750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f27751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.adjoe.core.net.f f27752j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public cf f27755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z4 f27756n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueCallback f27757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f27758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashMap f27759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f27760r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Timer f27743a = new Timer();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f27753k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f27754l = false;

    static {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("".getBytes());
        f27740t = byteArrayInputStream;
        f27741u = Collections.EMPTY_MAP;
        HashMap map = new HashMap();
        map.put(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER);
        map.put(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, Marker.ANY_MARKER);
        f27742v = a(org.apache.http.protocol.e.PLAIN_TEXT_TYPE, 204, "No content", map, byteArrayInputStream);
    }

    public static Unit b(final WeakReference weakReference, final Context context) {
        ((JoeLogger) e7.f26033a.getValue()).trace("init in AdjoeActivity was successful").withTag(f27739s).log();
        ((JoExecutorScope) g9.f26138a.getValue()).getUi().execute(new Runnable() { // from class: gb.c
            @Override // java.lang.Runnable
            public final void run() {
                AdjoeActivity.a(weakReference, context);
            }
        });
        return null;
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uri = new URI(str);
            if (uri.isAbsolute() && !uri.isOpaque() && uri.getScheme().equals("https") && uri.getHost() != null && uri.getHost().equals("adjoeofferwallbundle.androidplatform.net")) {
                return !uri.getPath().contains("..");
            }
            return false;
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).error("validateRequestURL: Could not validate webview URL").withError(e10).withTag(f27739s).log();
            return false;
        }
    }

    public final void a(md mdVar, final String str) {
        try {
            if (h7.f26175a == null) {
                h7.f26175a = new h7(getApplicationContext());
            }
            WeakReference weakReference = h7.f26176b;
            if (weakReference == null || weakReference.get() == null || h7.f26176b.isEnqueued()) {
                h7.f26176b = new WeakReference(this);
            }
            h7 h7Var = h7.f26175a;
            String str2 = mdVar.f26332a;
            h7Var.getClass();
            h7.a(str2, str);
            if (!mdVar.f26334c.booleanValue()) {
                ((n7) z3.X.getValue()).a(mdVar.f26335d, mdVar.f26333b, new Function1() { // from class: gb.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.f25175a.a(str, (Boolean) obj);
                    }
                });
            } else if (!yf.a(this, mdVar.f26333b)) {
                HashMap map = new HashMap();
                map.put("ClickAppId", str);
                c9 event = new c9("campaign_s2s_click_open_browser_failed", d9.f25990a, new HashMap(), map, null);
                z4 z4Var = this.f27756n;
                z4Var.getClass();
                Intrinsics.checkNotNullParameter(this, "context");
                Intrinsics.checkNotNullParameter(event, "event");
                z4Var.a(this, event, null);
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in handleS2sClickResponse").withError(e10).withTag(f27739s).log();
        }
        runOnUiThread(new io.adjoe.core.net.d(this, str));
    }

    public final boolean d() {
        return ((Boolean) this.f27755m.a("config_UseHostedBundle", Boolean.class, Boolean.FALSE)).booleanValue() && !((String) this.f27755m.a("al", String.class, "")).isEmpty();
    }

    public final void e() {
        try {
            String originalUrl = this.f27744b.getOriginalUrl();
            if (originalUrl == null || originalUrl.isEmpty()) {
                return;
            }
            if (originalUrl.startsWith("data:text/html")) {
                j();
                c(getApplicationContext());
            } else {
                WebView webView = this.f27744b;
                JSHookAop.loadUrl(webView, originalUrl);
                webView.loadUrl(originalUrl);
            }
        } catch (Throwable th2) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in refreshPage").withError(th2).withTag(f27739s).log();
        }
    }

    public final void f() {
        runOnUiThread(new Runnable() { // from class: gb.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f25184a.e();
            }
        });
    }

    public final void g() {
        try {
            if (this.f27751i == null) {
                this.f27751i = new v();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            ((JoeLogger) e7.f26033a.getValue()).debug("Register package install receiver").withTag(f27739s).log();
            ContextCompat.registerReceiver(getApplicationContext(), this.f27751i, intentFilter, 2);
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in registerBroadcastReceivers").withError(e10).withTag(f27739s).log();
        }
    }

    public final void h() {
        int color;
        PlaytimeParams playtimeParamsA = w.a();
        this.f27745c = playtimeParamsA;
        if (playtimeParamsA != null) {
            ((JoeLogger) e7.f26033a.getValue()).trace("adjoe params is not null").withTag(f27739s).log();
        } else {
            ((JoeLogger) e7.f26033a.getValue()).trace("adjoe params is null").withTag(f27739s).log();
        }
        this.f27746d = getIntent().getBooleanExtra("suppress-campaign-cutoff", false);
        this.f27747e = getIntent().getIntExtra("adjoe-location", 0);
        setContentView(R.layout.adjoe_sdk_activity);
        q1.setOnApplyWindowInsetsListener(findViewById(R.id.main), new w0() { // from class: gb.g
            @Override // androidx.core.view.w0
            public final a3 onApplyWindowInsets(View view, a3 a3Var) {
                return AdjoeActivity.a(view, a3Var);
            }
        });
        try {
            color = Color.parseColor(((String) this.f27755m.a("config_bundle_highlight_color", String.class, "#DC9F08")).trim().toLowerCase(Locale.ROOT).replace("0x", "#"));
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("couldn't parse bundle_highlight_color").withData("hexColour", null).withError(e10).withTag(f27739s).log();
            color = -16776961;
        }
        this.f27744b = (WebView) findViewById(R.id.webView);
        this.f27748f = (RelativeLayout) findViewById(R.id.adjoe_webview_spinner_container);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.adjoe_webview_spinner);
        this.f27749g = progressBar;
        Drawable drawableMutate = progressBar.getIndeterminateDrawable().mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableMutate.setColorFilter(color, mode);
        this.f27749g.getProgressDrawable().mutate().setColorFilter(color, mode);
        i();
        this.f27750h = (FrameLayout) findViewById(R.id.playtime_webview_container);
        ((JoeLogger) e7.f26033a.getValue()).info("Launched AdjoeActivity for the offerwall.").withTag(f27739s).log();
    }

    public final void i() {
        Context applicationContext = getApplicationContext();
        boolean zBooleanValue = ((Boolean) this.f27755m.a("ba", Boolean.class, Boolean.FALSE)).booleanValue();
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.f27744b, true);
        this.f27744b.getSettings().setAllowContentAccess(false);
        this.f27744b.getSettings().setAllowFileAccess(false);
        this.f27744b.getSettings().setJavaScriptEnabled(true);
        this.f27744b.getSettings().setDomStorageEnabled(true);
        this.f27744b.getSettings().setDatabaseEnabled(true);
        this.f27744b.setWebViewClient(new io.adjoe.core.net.a(this, applicationContext));
        this.f27744b.setWebChromeClient(new io.adjoe.core.net.b(this));
        this.f27744b.addJavascriptInterface(new io.adjoe.core.net.n(this, applicationContext), "Adjoe");
        if (zBooleanValue) {
            RelativeLayout relativeLayout = this.f27748f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            WebView webView = this.f27744b;
            if (webView != null) {
                webView.setVisibility(8);
            }
            IntentFilter intentFilter = new IntentFilter("io.adjoe.sdk.DOWNLOAD_PROGRESS");
            io.adjoe.core.net.f fVar = new io.adjoe.core.net.f(this);
            this.f27752j = fVar;
            ContextCompat.registerReceiver(applicationContext, fVar, intentFilter, 4);
        } else {
            try {
                c(applicationContext);
            } catch (Exception e10) {
                ((JoeLogger) e7.f26033a.getValue()).error("Exception while loading bundle").withError(e10).withTag(f27739s).log();
                ((JoeLogger) e7.f26033a.getValue()).info("Device error while loading offerwall").withTag(f27739s).log();
                finish();
            }
        }
        String userAgentString = this.f27744b.getSettings().getUserAgentString();
        this.f27755m.a("d", userAgentString);
        if (this.f27755m.a("AJDOE_BROWSER_USER_AGENT", String.class, null) == null) {
            this.f27755m.a("AJDOE_BROWSER_USER_AGENT", userAgentString);
        }
    }

    public final void j() {
        if (this.f27748f.getVisibility() != 0) {
            RelativeLayout relativeLayout = this.f27748f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            this.f27749g.setIndeterminate(true);
            WebView webView = this.f27744b;
            if (webView != null) {
                webView.setVisibility(4);
            }
            FrameLayout frameLayout = this.f27750h;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
        }
    }

    public final void k() {
        try {
            if (this.f27752j != null) {
                ((JoeLogger) e7.f26033a.getValue()).debug("Unregister download progress receiver").withTag(f27739s).log();
                getApplicationContext().unregisterReceiver(this.f27752j);
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in unregisterDownloadReceiver").withError(e10).withTag(f27739s).log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1) {
            if (this.f27757o == null) {
                return;
            }
            Uri data = (intent == null || i11 != -1) ? null : intent.getData();
            Uri[] uriArr = {data};
            if (data == null) {
                uriArr = null;
            }
            this.f27757o.onReceiveValue(uriArr);
            this.f27757o = null;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        WebView webView = this.f27744b;
        if (webView == null || !webView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.f27744b.goBack();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        getApplicationContext();
        super.onCreate(bundle);
        ((JoeLogger) e7.f26033a.getValue()).info("Launching AdjoeActivity for the offerwall.").withTag(f27739s).log();
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            this.f27756n = (z4) z3.G.getValue();
            this.f27755m = (cf) z3.Z.getValue();
            this.f27758p = getIntent().getStringExtra("bundle_path");
            if (Build.VERSION.SDK_INT >= 33) {
                this.f27759q = (HashMap) getIntent().getSerializableExtra("bundle_query_map", HashMap.class);
            } else {
                this.f27759q = (HashMap) getIntent().getSerializableExtra("bundle_query_map");
            }
            this.f27760r = getIntent().getStringExtra("webview_url");
            if (this.f27758p == null) {
                this.f27758p = "";
            }
            if (this.f27759q == null) {
                this.f27759q = new HashMap();
            }
            int iA = t5.a(((Integer) this.f27755m.a("m", Integer.class, 0)).intValue());
            int iIntValue = ((Integer) this.f27755m.a("config_ForceOrientation", Integer.class, 0)).intValue();
            this.f27753k = iA == 2;
            if (iIntValue == 1) {
                setRequestedOrientation(1);
            } else if (iIntValue == 2) {
                setRequestedOrientation(0);
            }
            h();
            a();
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).error("Exception while launching AdjoeActivity for the offerwall.").withError(e10).withTag(f27739s).log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        try {
            if (this.f27751i != null) {
                ((JoeLogger) e7.f26033a.getValue()).debug("Unregister package install receiver").withTag(f27739s).log();
                getApplicationContext().unregisterReceiver(this.f27751i);
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in unregisterPackageInstallerReceiver").withError(e10).withTag(f27739s).log();
        }
        k();
        b("document.onAndroidDestroy && document.onAndroidDestroy();");
        ((JoeLogger) e7.f26033a.getValue()).info("Offerwall closed.").withTag(f27739s).log();
        if (this.f27754l || Playtime.getCatalogListener() == null) {
            return;
        }
        this.f27754l = true;
        Playtime.getCatalogListener().onCatalogClosed("offerwall");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        b("document.onAndroidPause && document.onAndroidPause();");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i10, final String[] strArr, final int[] iArr) {
        if (i10 == 111) {
            g9.a(new Function0() { // from class: gb.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f25179a.a(strArr, iArr);
                }
            });
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        b("document.onAndroidRestart && document.onAndroidRestart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            g();
            String stringExtra = getIntent().getStringExtra("source");
            if (stringExtra != null && stringExtra.equals("usage_screen")) {
                Intrinsics.checkNotNullParameter("usage_permission_activity_resumed", "name");
                this.f27756n.a(getApplicationContext(), new c9("usage_permission_activity_resumed", d9.f25990a));
            }
            b("document.onAndroidResume && document.onAndroidResume();");
            this.f27756n.a(getApplicationContext(), new c9("adjoe_activity_shown", d9.f25991b));
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).error("Exception in onResume").withError(e10).withTag(f27739s).log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        b("document.onAndroidStart && document.onAndroidStart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f27743a.cancel();
        b("document.onAndroidStop && document.onAndroidStop();");
    }

    public final void b(String str) {
        if (str == null || this.f27744b == null) {
            return;
        }
        this.f27744b.evaluateJavascript("try {" + str + "} catch (err) {}", null);
    }

    public static void c(final WeakReference weakReference, final Context context) {
        try {
            k9.a(z3.b().f25929a, InitType.IMPLICIT, new Function0() { // from class: gb.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdjoeActivity.b(weakReference, context);
                }
            }, new Function1() { // from class: gb.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AdjoeActivity.a((Exception) obj);
                }
            });
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public final void b(Context context) {
        if (d() && !o.p(context)) {
            c();
            WebView webView = this.f27744b;
            String strB = b();
            JSHookAop.loadDataWithBaseURL(webView, null, strB, "text/html", "UTF-8", null);
            webView.loadDataWithBaseURL(null, strB, "text/html", "UTF-8", null);
            return;
        }
        try {
            ((JoeLogger) e7.f26033a.getValue()).trace("loadUrl").withTag(f27739s).log();
            if (((Boolean) this.f27755m.a("ba", Boolean.class, Boolean.FALSE)).booleanValue()) {
                RelativeLayout relativeLayout = this.f27748f;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                WebView webView2 = this.f27744b;
                if (webView2 != null) {
                    webView2.setVisibility(8);
                }
                IntentFilter intentFilter = new IntentFilter("io.adjoe.sdk.DOWNLOAD_PROGRESS");
                io.adjoe.core.net.f fVar = new io.adjoe.core.net.f(this);
                this.f27752j = fVar;
                ContextCompat.registerReceiver(context, fVar, intentFilter, 4);
                return;
            }
            WebView webView3 = this.f27744b;
            String strA = a(context);
            JSHookAop.loadUrl(webView3, strA);
            webView3.loadUrl(strA);
        } catch (PlaytimeException e10) {
            ((JoeLogger) e7.f26033a.getValue()).error("Exception while loading bundle").withError(e10).withTag(f27739s).log();
        }
    }

    public final void c() {
        if (this.f27748f.getVisibility() != 8) {
            RelativeLayout relativeLayout = this.f27748f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f27749g.setIndeterminate(false);
            WebView webView = this.f27744b;
            if (webView != null) {
                webView.setVisibility(0);
            }
            FrameLayout frameLayout = this.f27750h;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }
    }

    public final void c(final Context context) {
        final WeakReference weakReference = new WeakReference(this);
        ((JoeLogger) e7.f26033a.getValue()).info("Loading the offerwall.").withTag(f27739s).log();
        j();
        if (!d6.f25984a) {
            b(context);
        } else {
            g9.a().execute(new Runnable() { // from class: gb.i
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeActivity.c(weakReference, context);
                }
            });
        }
    }

    public static Unit a(Exception exc) {
        ((JoeLogger) e7.f26033a.getValue()).error("Error on sending options").withTag(f27739s).log();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b() {
        /*
            r4 = this;
            android.content.res.AssetManager r0 = r4.getAssets()     // Catch: java.io.IOException -> L32
            java.lang.String r1 = "no_internet.html"
            java.io.InputStream r0 = r0.open(r1)     // Catch: java.io.IOException -> L32
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L35
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L35
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L35
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r2.<init>()     // Catch: java.lang.Throwable -> L23
        L19:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L25
            r2.append(r3)     // Catch: java.lang.Throwable -> L23
            goto L19
        L23:
            r2 = move-exception
            goto L37
        L25:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L23
            r1.close()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L34
            r0.close()     // Catch: java.io.IOException -> L32
            return r2
        L32:
            r0 = move-exception
            goto L4b
        L34:
            return r2
        L35:
            r1 = move-exception
            goto L40
        L37:
            r1.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch: java.lang.Throwable -> L35
        L3f:
            throw r2     // Catch: java.lang.Throwable -> L35
        L40:
            if (r0 == 0) goto L4a
            r0.close()     // Catch: java.lang.Throwable -> L46
            goto L4a
        L46:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.io.IOException -> L32
        L4a:
            throw r1     // Catch: java.io.IOException -> L32
        L4b:
            r0.printStackTrace()
            kotlin.i r0 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r0 = r0.getValue()
            io.adjoe.logger.JoeLogger r0 = (io.adjoe.logger.JoeLogger) r0
            java.lang.String r1 = "Error loading no_internet.html"
            io.adjoe.logger.JoeLogger$Log r0 = r0.trace(r1)
            r1 = 1
            io.adjoe.logger.LogTag[] r1 = new io.adjoe.logger.LogTag[r1]
            io.adjoe.logger.LogTag r2 = io.adjoe.sdk.internal.AdjoeActivity.f27739s
            r3 = 0
            r1[r3] = r2
            io.adjoe.logger.JoeLogger$Log r0 = r0.withTag(r1)
            r0.log()
            java.lang.String r0 = "<!DOCTYPE html><html><head><style>body { font-family: Arial, sans-serif; text-align: center; padding: 50px; }h1 { color: #333; }p { color: #666; }</style></head><body><h1>No Internet Connection</h1><p>Please check your network settings and try again.</p></body></html>"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AdjoeActivity.b():java.lang.String");
    }

    public static WebResourceResponse a(String str, int i10, String str2, Map map, InputStream inputStream) {
        return new WebResourceResponse(str, "utf-8", i10, str2, map, inputStream);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r1.equals("/v1/support/sdk") != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebResourceResponse a(java.lang.String r5) {
        /*
            boolean r0 = io.adjoe.core.net.Cif.a(r5)
            if (r0 == 0) goto L9
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.f27742v
            return r5
        L9:
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L7d
            java.lang.String r0 = r5.getHost()     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = r5.getPath()     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = r5.getScheme()     // Catch: java.lang.Exception -> L7d
            java.lang.String[] r2 = new java.lang.String[]{r0, r1, r5}     // Catch: java.lang.Exception -> L7d
            boolean r2 = io.adjoe.core.net.Cif.a(r2)     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L26
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.f27742v     // Catch: java.lang.Exception -> L7d
            return r5
        L26:
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L7d
            java.lang.String r2 = r0.toLowerCase(r2)     // Catch: java.lang.Exception -> L7d
            java.lang.String r3 = "adjoe.zone"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L7d
            r3 = 0
            if (r2 != 0) goto L36
            return r3
        L36:
            java.lang.String r2 = "https://prod.adjoe.zone/"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7d
            r4.<init>()     // Catch: java.lang.Exception -> L7d
            r4.append(r5)     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = "://"
            r4.append(r5)     // Catch: java.lang.Exception -> L7d
            r4.append(r0)     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> L7d
            boolean r5 = r2.equals(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            java.lang.String r5 = "/v1/user/"
            boolean r5 = r1.startsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            java.lang.String r5 = "event"
            boolean r5 = r1.endsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            return r3
        L63:
            java.lang.String r5 = "/legal/"
            boolean r5 = r1.startsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 != 0) goto L7c
            java.lang.String r5 = "/revoke-consent"
            boolean r5 = r1.endsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L74
            goto L7c
        L74:
            java.lang.String r5 = "/v1/support/sdk"
            boolean r5 = r1.equals(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L9f
        L7c:
            return r3
        L7d:
            r5 = move-exception
            kotlin.i r0 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r0 = r0.getValue()
            io.adjoe.logger.JoeLogger r0 = (io.adjoe.logger.JoeLogger) r0
            java.lang.String r1 = "Exception in handling WebView Request."
            io.adjoe.logger.JoeLogger$Log r0 = r0.error(r1)
            io.adjoe.logger.JoeLogger$Log r5 = r0.withError(r5)
            r0 = 1
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r0]
            io.adjoe.logger.LogTag r1 = io.adjoe.sdk.internal.AdjoeActivity.f27739s
            r2 = 0
            r0[r2] = r1
            io.adjoe.logger.JoeLogger$Log r5 = r5.withTag(r0)
            r5.log()
        L9f:
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.f27742v
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AdjoeActivity.a(java.lang.String):android.webkit.WebResourceResponse");
    }

    public final void a() {
        if (Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0 || ((Boolean) this.f27755m.a("config_DisableNotificationPermissionRequest", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return;
        }
        Intrinsics.checkNotNullParameter("notification_permission_shown", "name");
        c9 event = new c9("notification_permission_shown", d9.f25990a);
        z4 z4Var = this.f27756n;
        z4Var.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        z4Var.a(this, event, null);
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, NiceVideoPlayer.TYPE_IJK);
    }

    public final Unit a(String[] strArr, int[] iArr) {
        c9 event;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            int i11 = iArr[i10];
            if ("android.permission.POST_NOTIFICATIONS".equals(str)) {
                if (i11 == 0) {
                    Intrinsics.checkNotNullParameter("notification_permission_accepted", "name");
                    event = new c9("notification_permission_accepted", d9.f25990a);
                } else {
                    Intrinsics.checkNotNullParameter("notification_permission_rejected", "name");
                    event = new c9("notification_permission_rejected", d9.f25990a);
                }
                z4 z4Var = this.f27756n;
                z4Var.getClass();
                Intrinsics.checkNotNullParameter(this, "context");
                Intrinsics.checkNotNullParameter(event, "event");
                z4Var.a(this, event, null);
            }
        }
        return null;
    }

    public static /* synthetic */ a3 a(View view, a3 a3Var) {
        androidx.core.graphics.d insets = a3Var.getInsets(a3.m.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return a3Var;
    }

    public static /* synthetic */ void a(WeakReference weakReference, Context context) {
        AdjoeActivity adjoeActivity = (AdjoeActivity) weakReference.get();
        if (adjoeActivity == null || adjoeActivity.isDestroyed()) {
            return;
        }
        adjoeActivity.b(context);
    }

    public final String a(Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String[] strArrSplit = this.f27758p.split("/");
        for (String str : this.f27759q.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) this.f27759q.get(str));
        }
        for (String str2 : strArrSplit) {
            builderBuildUpon.appendPath(str2);
        }
        if (!d() && this.f27758p.isEmpty()) {
            builderBuildUpon.appendPath("index.html");
        }
        return builderBuildUpon.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(android.content.Context r17) throws io.adjoe.sdk.PlaytimeException {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AdjoeActivity.a(android.content.Context):java.lang.String");
    }

    public final void a(String value, String value2, String str, Exception exc) {
        try {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            u4 u4Var = new u4("s2s_tracking");
            u4Var.f26604e = "Error executing Tracking link from offerwall";
            Intrinsics.checkNotNullParameter("s2sClickUrl", "name");
            Intrinsics.checkNotNullParameter(value, "value");
            u4Var.f26601b.put("s2sClickUrl", value);
            Intrinsics.checkNotNullParameter("creativeSetUUID", "name");
            Intrinsics.checkNotNullParameter(value2, "value");
            u4Var.f26601b.put("creativeSetUUID", value2);
            u4Var.f26605f = exc;
            u4Var.a();
            yf.b(this, "market://details?id=".concat(str));
            runOnUiThread(new io.adjoe.core.net.d(this, str));
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Exception in handleS2sClickError").withError(e10).withTag(f27739s).log();
        }
    }

    public final Unit a(String str, Boolean bool) {
        if (!bool.booleanValue()) {
            HashMap map = new HashMap();
            map.put("ClickAppId", str);
            c9 event = new c9("campaign_s2s_click", d9.f25990a, new HashMap(), map, null);
            z4 z4Var = this.f27756n;
            z4Var.getClass();
            Intrinsics.checkNotNullParameter(this, "context");
            Intrinsics.checkNotNullParameter(event, "event");
            z4Var.a(this, event, null);
        }
        return Unit.INSTANCE;
    }
}
