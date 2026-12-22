package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.internal.NativeProtocol;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wf implements Runnable, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf f26686e = new vf(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f26687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f26688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f26689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f26690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f26691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f26692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f26693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f26694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final pf f26695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final nf f26696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicReference f26697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicReference f26698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicInteger f26699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicInteger f26700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicReference f26701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicBoolean f26702u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f26703v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f26704w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f26705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f26706y;

    public wf(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, pf pfVar, boolean z10, nf nfVar) {
        LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
        this.f26687f = System.currentTimeMillis();
        this.f26688g = new Object();
        this.f26689h = new Object();
        this.f26702u = new AtomicBoolean(false);
        this.f26706y = z10;
        this.f26690i = str;
        this.f26692k = str3;
        this.f26693l = str4;
        this.f26694m = str5;
        this.f26691j = str2;
        this.f26695n = pfVar;
        this.f26696o = nfVar;
        this.f26697p = new AtomicReference(frameLayout);
        this.f26698q = new AtomicReference(null);
        this.f26699r = new AtomicInteger(0);
        this.f26700s = new AtomicInteger(0);
        this.f26701t = new AtomicReference("");
        if (pfVar == pf.AUTO || pfVar == pf.VIEW) {
            this.f26682a = 2500L;
            this.f26683b = 1;
            this.f26684c = 20;
            this.f26685d = false;
            return;
        }
        this.f26682a = 8000L;
        this.f26683b = 3;
        this.f26684c = 20;
        this.f26685d = true;
    }

    public static void a(wf wfVar, int i10, String str) {
        ((JoeLogger) e7.f26033a.getValue()).warn("Failed to load tracking link").withData("errorCode", Integer.valueOf(i10)).withData("failingUrl", str).withTag(xf.f26733a).log();
        wfVar.f26701t.set(str);
        if ((i10 == 181472784 || i10 == 181472785) && !wfVar.f26706y) {
            wfVar.b("crash_render_process_gone");
        }
        wfVar.c();
    }

    public final void b() {
        ((JoeLogger) e7.f26033a.getValue()).debug("Destroying WebView").withTag(xf.f26733a).log();
        if (this.f26697p.get() != null) {
            ((FrameLayout) this.f26697p.get()).removeAllViews();
        }
        WebView webView = (WebView) this.f26698q.getAndSet(null);
        if (webView != null) {
            webView.setWebViewClient(new WebViewClient());
            webView.stopLoading();
            webView.onPause();
            webView.removeAllViews();
            webView.destroy();
        }
    }

    public final void c() {
        String str;
        if (this.f26699r.getAndIncrement() >= this.f26683b) {
            if (this.f26695n != pf.CLICK) {
                a((String) this.f26701t.get(), "too_many_retries");
                return;
            }
            if (!this.f26706y) {
                b("too_many_retries");
            }
            if (this.f26706y) {
                str = this.f26690i;
            } else {
                str = "market://details?id=" + this.f26691j;
            }
            a(str, "too_many_retries");
            return;
        }
        kotlin.i iVar = e7.f26033a;
        JoeLogger.Log logWithData = ((JoeLogger) iVar.getValue()).debug("Retry").withData("retries", this.f26699r);
        LogTag logTag = xf.f26733a;
        logWithData.withTag(logTag).log();
        this.f26700s.set(0);
        WebView webView = (WebView) this.f26698q.get();
        String userAgentString = (String) ((cf) z3.Z.getValue()).a("d", String.class, null);
        if (userAgentString == null || userAgentString.isEmpty()) {
            userAgentString = webView.getSettings().getUserAgentString();
        }
        ((JoeLogger) iVar.getValue()).debug("Preparing WebView").withData(TJAdUnitConstants.String.USER_AGENT, webView.getSettings().getUserAgentString()).withTag(logTag).log();
        String strSubstring = userAgentString.substring(userAgentString.length() - 2);
        if (strSubstring.equals(" .") || strSubstring.equals(" ,") || strSubstring.equals(" :")) {
            userAgentString = userAgentString.substring(0, userAgentString.length() - 2);
        }
        int iOrdinal = this.f26695n.ordinal();
        if (iOrdinal == 0) {
            userAgentString = userAgentString + " .";
        } else if (iOrdinal == 1) {
            userAgentString = userAgentString + " ,";
        } else if (iOrdinal == 2) {
            userAgentString = userAgentString + " :";
        }
        ((JoeLogger) iVar.getValue()).debug("Set user agent").withData(TJAdUnitConstants.String.USER_AGENT, userAgentString).withTag(logTag).log();
        webView.getSettings().setUserAgentString(userAgentString);
        JSHookAop.loadUrl(webView, "about:blank");
        webView.loadUrl("about:blank");
        webView.clearHistory();
        webView.clearFormData();
        webView.clearMatches();
        webView.clearSslPreferences();
        if (this.f26704w) {
            ((JoeLogger) iVar.getValue()).debug("WebView is already prepared").withTag(logTag).log();
        } else {
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            webView.getSettings().setLoadsImagesAutomatically(false);
            webView.getSettings().setCacheMode(2);
            webView.setWebChromeClient(new rf(this));
            webView.setWebViewClient(new sf(this, webView));
            webView.setVisibility(4);
            this.f26704w = true;
        }
        ((JoeLogger) iVar.getValue()).debug("Loading URL").withData("trackingLink", this.f26690i).withTag(logTag).log();
        a(this.f26690i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wf wfVar = (wf) obj;
        if (wfVar == null) {
            return -1;
        }
        if (wfVar.f26695n.f26472b > this.f26695n.f26472b) {
            return 1;
        }
        return Long.valueOf(this.f26687f).compareTo(Long.valueOf(wfVar.f26687f));
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            synchronized (this.f26688g) {
                try {
                    LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
                    long jCurrentTimeMillis = System.currentTimeMillis() + this.f26682a;
                    xf.f26734b.post(new qf(this));
                    while (System.currentTimeMillis() < jCurrentTimeMillis && !this.f26702u.get()) {
                        this.f26688g.wait(this.f26682a);
                    }
                    xf.f26734b.postDelayed(new tf(this), androidx.compose.material3.n.TooltipDuration);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() + this.f26682a;
                    while (System.currentTimeMillis() < jCurrentTimeMillis2 && this.f26697p.get() != null) {
                        synchronized (this.f26689h) {
                            this.f26689h.wait(this.f26682a);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{xf.f26733a}, e10);
        }
    }

    public final String toString() {
        return "LoaderTask{waitTime=" + this.f26682a + ", maxRetries=" + this.f26683b + ", maxRedirects=" + this.f26684c + ", redirectAutoClicksManually=" + this.f26685d + ", waitingTask=" + this.f26686e + ", scheduledAt=" + this.f26687f + ", lock=" + this.f26688g + ", container=" + this.f26697p + ", webView=" + this.f26698q + ", trackingLink='" + this.f26690i + "', appId='" + this.f26691j + "', targetingGroupUUID='" + this.f26692k + "', clickUUID='" + this.f26693l + "', campaignUUID='" + this.f26694m + "', type=" + this.f26695n.f26471a + ", retries=" + this.f26699r + ", redirects=" + this.f26700s + ", currentUrl='" + this.f26701t + "', loadingStart=" + this.f26703v + ", webViewPrepared=" + this.f26704w + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.wf.a(java.lang.String, java.lang.String):void");
    }

    public final boolean b(String str, String str2) {
        FrameLayout frameLayout = (FrameLayout) this.f26697p.get();
        if (frameLayout != null && frameLayout.getContext() != null) {
            Context context = frameLayout.getContext();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(603979776);
            intent.setPackage("com.android.vending");
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                c("tracking_link_load", str2);
                ((JoeLogger) e7.f26033a.getValue()).debug("Started PlayStore").withData("url", str).withTag(xf.f26733a).log();
                return true;
            }
            ((JoeLogger) e7.f26033a.getValue()).error("Play Store not installed, or market deeplink changed").withData("url", str).withTag(xf.f26733a).log();
            c("tracking_link_load_no_playstore", str2);
        }
        return false;
    }

    public final void b(String str) {
        FrameLayout frameLayout = (FrameLayout) this.f26697p.get();
        if (frameLayout == null || frameLayout.getContext() == null) {
            return;
        }
        try {
            z3.b().a(frameLayout.getContext(), this.f26692k, this.f26693l, this.f26691j, this.f26694m, str, (String) this.f26701t.get(), this.f26690i);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).error("Error while posting failed tracking link"), new LogTag[]{xf.f26733a}, e10);
        }
    }

    public final void a(String str) {
        WebView webView = (WebView) this.f26698q.get();
        ((FrameLayout) this.f26697p.get()).getContext();
        if (this.f26695n == pf.AUTO && str.contains("https://prod.adjoe.zone/")) {
            str = Uri.parse(str).buildUpon().appendQueryParameter("type", "1").toString();
        }
        if (str.contains("{gaid}")) {
            str = str.replace("{gaid}", (CharSequence) ((cf) z3.Z.getValue()).a("c", String.class, null));
        }
        String str2 = this.f26690i;
        if (!str2.startsWith("http://play.google.com") && !str2.startsWith("https://play.google.com") && !str2.startsWith("market://")) {
            webView.setVisibility(0);
            JSHookAop.loadUrl(webView, str);
            webView.loadUrl(str);
        } else {
            ((JoeLogger) e7.f26033a.getValue()).debug("We got a market link.").withTag(xf.f26733a).log();
            c(this.f26690i);
        }
    }

    public final void c(String str) {
        String str2;
        this.f26701t.set(str);
        if (this.f26706y) {
            ((JoeLogger) e7.f26033a.getValue()).debug("openInBrowser=true, resolving with URL").withData("url", str).withTag(xf.f26733a).log();
            a(str, "resolved");
            return;
        }
        if (!str.startsWith("http://play.google.com") && !str.startsWith("https://play.google.com") && !str.startsWith("market://")) {
            if (!str.startsWith("msew:/") && this.f26700s.incrementAndGet() < this.f26684c) {
                ((JoeLogger) e7.f26033a.getValue()).debug("Redirect to").withData("url", str).withTag(xf.f26733a).log();
                this.f26700s.incrementAndGet();
                a(str);
                return;
            }
            c();
            return;
        }
        kotlin.i iVar = e7.f26033a;
        JoeLogger.Log logWithData = ((JoeLogger) iVar.getValue()).debug("Play Store URL detected").withData("url", str);
        LogTag logTag = xf.f26733a;
        logWithData.withTag(logTag).log();
        String str3 = this.f26691j;
        if ((str3 != null && !str3.isEmpty() && str.contains(this.f26691j)) || (this.f26691j == null && this.f26695n == pf.AUTO)) {
            a(str, "resolved");
            return;
        }
        if (this.f26695n == pf.CLICK) {
            b("resolved_no_appid");
            ((JoeLogger) iVar.getValue()).debug("Replacing URL with default").withTag(logTag).log();
            if (this.f26706y) {
                str2 = this.f26690i;
            } else {
                str2 = "market://details?id=" + this.f26691j;
            }
            a(str2, "resolved_no_appid");
            return;
        }
        a(str, "resolved_no_appid");
    }

    public final void a() {
        if (this.f26698q.get() != null) {
            ((JoeLogger) e7.f26033a.getValue()).error("createWebView called with existing WebView").withTag(xf.f26733a).log();
        }
        kotlin.i iVar = e7.f26033a;
        JoeLogger.Log logDebug = ((JoeLogger) iVar.getValue()).debug("Creating WebView");
        LogTag logTag = xf.f26733a;
        logDebug.withTag(logTag).log();
        Context context = ((FrameLayout) this.f26697p.get()).getContext();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        FrameLayout frameLayout = (FrameLayout) this.f26697p.get();
        WebView webView = (WebView) frameLayout.findViewById(708878);
        if (webView == null) {
            ((JoeLogger) iVar.getValue()).debug("No existing WebView found, creating it new").withTag(logTag).log();
            webView = new WebView(context.getApplicationContext());
            webView.setId(708878);
            frameLayout.addView(webView, layoutParams);
        }
        this.f26698q.set(webView);
    }

    public final void c(String str, String str2) {
        FrameLayout frameLayout = (FrameLayout) this.f26697p.get();
        if (frameLayout == null || frameLayout.getContext() == null) {
            return;
        }
        try {
            Context context = frameLayout.getContext();
            HashMap map = new HashMap();
            map.put("tracking_link", this.f26690i);
            map.put("resolved_url", this.f26701t.get());
            map.put("reason", str2);
            map.put("app_id", this.f26691j);
            map.put("click_uuid", this.f26693l);
            map.put("targeting_group_uuid", this.f26692k);
            map.put("campaign_uuid", this.f26694m);
            map.put("retries", Integer.valueOf(this.f26699r.get()));
            map.put("redirects", this.f26700s);
            LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.f26703v));
            ((z4) z3.G.getValue()).a(context, new c9(str, d9.f25992c, new HashMap(), map, null));
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{xf.f26733a}, e10);
        }
    }

    public static void a(wf wfVar, String str, WebView webView, String str2, Object[] objArr) {
        try {
            ((JoeLogger) e7.f26033a.getValue()).debug("logAction").withData(NativeProtocol.WEB_DIALOG_ACTION, str).withData("url", str2).withData("additionalInfo", Arrays.toString(objArr)).withTag(xf.f26733a).log();
            ArrayList arrayList = wfVar.f26705x;
            StringBuilder sb2 = new StringBuilder("[");
            LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
            sb2.append(io.adjoe.sdk.internal.o.a(System.currentTimeMillis()));
            sb2.append(" -::- ");
            sb2.append(str);
            sb2.append(" -::- ");
            sb2.append(webView);
            sb2.append(" -::- ");
            sb2.append(str2);
            sb2.append(" -::- ");
            sb2.append(Arrays.toString(objArr));
            sb2.append("]");
            arrayList.add(sb2.toString());
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{xf.f26733a}, e10);
        }
    }
}
