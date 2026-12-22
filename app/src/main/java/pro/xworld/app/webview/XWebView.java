package pro.xworld.app.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import pro.xworld.app.net.base.UserAgentManager;
import pro.xworld.app.net.bean.WebData;
import pro.xworld.app.notify.SAUtils;
import pro.xworld.app.utils.j2;
import pro.xworld.app.utils.m0;
import pro.xworld.app.webview.p;

/* JADX INFO: loaded from: classes8.dex */
public class XWebView extends WebView implements q, p.a, pro.xworld.app.ui.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f42966w = "XWebView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f42967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f42968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f42970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f42975i;
    protected boolean isLoadingBar;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueCallback f42979m;
    public String mLink;
    public Long mOfferId;
    protected List<e> mOnActionListeners;
    protected ProgressBar mProgressBar;
    protected String mStartOriginUrl;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ValueCallback f42980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WebViewClient f42981o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WebChromeClient f42982p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public t f42983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final yn.d f42984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Map f42985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final WebChromeClient f42986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final DownloadListener f42987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p f42988v;

    public class b implements DownloadListener {
        public b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
            String unused = XWebView.f42966w;
            Activity activity = XWebView.this.f42967a != null ? (Activity) XWebView.this.f42967a.get() : null;
            if (activity == null || XWebView.this.f42974h) {
                return;
            }
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused2) {
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yn.c f42992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference f42993b;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ XWebView f42994a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Activity f42995b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f42996c;

            public a(XWebView xWebView, Activity activity, String str) {
                this.f42994a = xWebView;
                this.f42995b = activity;
                this.f42996c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f42994a.f42974h || d.this.f42992a == null) {
                    return;
                }
                d.this.f42992a.handle(this.f42995b, this.f42994a, this.f42994a.getUrl(), this.f42996c);
            }
        }

        public d(yn.c cVar, XWebView xWebView) {
            this.f42992a = cVar;
            this.f42993b = new WeakReference(xWebView);
        }

        @JavascriptInterface
        public void jsbridge(String str) {
            XWebView xWebView = (XWebView) this.f42993b.get();
            if (xWebView == null) {
                return;
            }
            Activity activity = xWebView.f42967a != null ? (Activity) xWebView.f42967a.get() : null;
            if (activity == null) {
                return;
            }
            activity.runOnUiThread(new a(xWebView, activity, str));
        }
    }

    public interface e {
        void doUpdateVisitedHistory(boolean z10, String str);

        void onBlankRedirectOtherPage();

        void onPageBack();

        void onPageClose();

        void onPageCommitVisible(boolean z10);

        void onPageError(boolean z10, boolean z11, int i10, String str, String str2, WebResourceRequest webResourceRequest);

        void onPageFinished(boolean z10);

        void onPageStart(boolean z10, String str);

        void onProgress(int i10);

        void onReceivedTitle(String str);

        void onWebTouch(WebData webData);

        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    public XWebView(Context context) {
        super(x(context));
        this.mOnActionListeners = new ArrayList();
        this.f42973g = false;
        this.f42974h = false;
        this.f42975i = false;
        this.f42976j = false;
        this.f42977k = false;
        this.f42978l = false;
        this.f42984r = new yn.d();
        this.f42985s = new HashMap();
        this.f42986t = new a();
        this.f42987u = new b();
    }

    public static String A(Object obj) {
        if (!(obj instanceof String)) {
            return ((obj instanceof Object[]) || (obj instanceof boolean[]) || (obj instanceof byte[]) || (obj instanceof char[]) || (obj instanceof short[]) || (obj instanceof int[]) || (obj instanceof long[]) || (obj instanceof float[]) || (obj instanceof double[])) ? w(obj) : String.valueOf(obj);
        }
        return "'" + obj + "'";
    }

    private void setWebSetting(boolean z10) {
    }

    public static String w(Object obj) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (int i10 = 0; i10 < Array.getLength(obj); i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append(A(Array.get(obj, i10)));
        }
        sb2.append("]");
        return sb2.toString();
    }

    public static Context x(Context context) {
        return context;
    }

    public final void B(String str, boolean z10) {
        ComponentCallbacks2 componentCallbacks2;
        WeakReference weakReference = this.f42967a;
        if (weakReference == null || (componentCallbacks2 = (Activity) weakReference.get()) == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, str);
        if (componentCallbacks2 instanceof pro.xworld.app.ui.a) {
            try {
                ((pro.xworld.app.ui.a) componentCallbacks2).startActivityForResult(intent, 101, this);
            } catch (Exception unused) {
            }
        }
    }

    public void addJsProvider(String str, yn.h hVar) {
        d dVar = new d(new yn.c(hVar, this.f42984r), this);
        this.f42985s.put(str, dVar);
        addJavascriptInterface(dVar, str);
    }

    public void addOnActionListener(e eVar) {
        this.mOnActionListeners.add(eVar);
    }

    public void attach(Activity activity, View view, ProgressBar progressBar, Intent intent) {
        this.f42967a = new WeakReference(activity);
        this.f42968b = view;
        this.mProgressBar = progressBar;
        if (view != null) {
            view.setVisibility(8);
        }
        ProgressBar progressBar2 = this.mProgressBar;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        boolean z10 = false;
        if (this.f42988v == null) {
            y((Context) this.f42967a.get(), false);
            z10 = true;
        }
        setWebSetting(z10);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f42974h = true;
        WeakReference weakReference = this.f42967a;
        if (weakReference != null) {
            weakReference.clear();
        }
        p pVar = this.f42988v;
        if (pVar != null) {
            pVar.destroy();
        }
        this.mProgressBar = null;
        this.f42968b = null;
        this.mOnActionListeners.clear();
        Iterator it = this.f42985s.keySet().iterator();
        while (it.hasNext()) {
            removeJavascriptInterface((String) it.next());
        }
        this.f42985s.clear();
        this.f42981o = null;
        super.destroy();
    }

    public void detach() {
        WeakReference weakReference = this.f42967a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f42968b = null;
        this.mProgressBar = null;
    }

    public void enableOfflineHtml() {
        this.f42977k = true;
    }

    @Override // pro.xworld.app.webview.q
    public void excuteJavascript(String str, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("(");
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append(A(objArr[i10]));
        }
        sb2.append(")");
        evaluateJavascript(sb2.toString(), null);
    }

    public Activity getActivity() {
        WeakReference weakReference = this.f42967a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public String getCurrentUrl() {
        return this.f42972f;
    }

    public String getStartOriginUrl() {
        return this.mStartOriginUrl;
    }

    public long getStartWebLevel() {
        return this.f42970d;
    }

    @Override // android.view.View
    public void invalidate() {
        String url;
        super.invalidate();
        if (!this.f42974h && (url = getUrl()) != null && getContentHeight() > 20 && j2.equals(url, this.f42972f) && this.f42971e == null) {
            if (!this.f42973g) {
                this.f42975i = false;
                boolean zEquals = j2.equals(url, this.f42969c);
                Iterator<e> it = this.mOnActionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onPageCommitVisible(zEquals);
                }
            }
            if (j2.equals(url, this.f42971e) && getVisibility() == 0) {
                JSHookAop.loadUrl(this, "javascript:document.body.innerHTML=''");
                loadUrl("javascript:document.body.innerHTML=''");
                setVisibility(8);
            }
            if (this.mProgressBar != null && getVisibility() == 0) {
                this.mProgressBar.setVisibility(8);
            }
            this.f42973g = true;
        }
    }

    public boolean isAttached() {
        WeakReference weakReference = this.f42967a;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public boolean isLoading() {
        return this.f42975i;
    }

    @Override // android.webkit.WebView, pro.xworld.app.webview.q
    public void loadUrl(String str) {
        p pVar = this.f42988v;
        if (pVar != null) {
            pVar.setStartUrl(str);
        }
        super.loadUrl(str);
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 101) {
            Uri data = (intent == null || i11 != -1) ? null : intent.getData();
            ValueCallback valueCallback = this.f42979m;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(data);
                this.f42979m = null;
            }
            ValueCallback valueCallback2 = this.f42980n;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(data != null ? new Uri[]{data} : null);
                this.f42980n = null;
            }
        }
    }

    public void onAppear() {
        if (isLoading()) {
            return;
        }
        excuteJavascript("vnnative.onappear", new Object[0]);
    }

    public void onBackground() {
        if (isLoading()) {
            return;
        }
        excuteJavascript("vnnative.onbackground", new Object[0]);
    }

    @Override // pro.xworld.app.webview.p.a
    public void onClose() {
        Iterator<e> it = this.mOnActionListeners.iterator();
        while (it.hasNext()) {
            it.next().onPageClose();
        }
    }

    public void onDisappear() {
        if (isLoading()) {
            return;
        }
        excuteJavascript("vnnative.ondisappear", new Object[0]);
    }

    public void onForeground() {
        if (isLoading()) {
            return;
        }
        excuteJavascript("vnnative.onforeground", new Object[0]);
    }

    public void onScrollTop() {
        if (isLoading()) {
            return;
        }
        excuteJavascript("vnnative.onscrolltop", new Object[0]);
    }

    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Iterator<e> it = this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onWebTouch(null);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void preload(Context context) {
        if (context instanceof Activity) {
            this.f42967a = new WeakReference((Activity) context);
        }
        if (context instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            if (mutableContextWrapper.getBaseContext() instanceof Activity) {
                this.f42967a = new WeakReference((Activity) mutableContextWrapper.getBaseContext());
            }
        }
        if (this.f42988v == null) {
            y(context, true);
        }
    }

    public void reportLoad(String str, String str2, boolean z10) {
        String str3 = this.mLink;
        if (str3 == null || this.mOfferId == null || TextUtils.isEmpty(str3) || this.mOfferId.longValue() == 0) {
            return;
        }
        SAUtils.INSTANCE.reportOfferLink(str, str2, this.mLink, this.mOfferId);
        if (z10) {
            this.mLink = null;
            this.mOfferId = null;
        }
    }

    public void setIgnoreHtmlPath() {
        this.f42978l = true;
    }

    public void setLoadingBar() {
        this.isLoadingBar = true;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f42982p = webChromeClient;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.f42981o = webViewClient;
    }

    public boolean shouldOverrideApkUrl(String str) {
        if (!str.endsWith(".apk") && !str.contains("apk/download")) {
            return false;
        }
        pro.xworld.app.utils.f.tryOpenInChromeTabs(getActivity(), str);
        reportLoad("success", "apk_link", true);
        return true;
    }

    public boolean shouldOverrideGPUrl(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (!str.startsWith("https://play.google.com/store/apps/details")) {
                return false;
            }
            String queryParameter = uri.getQueryParameter("id");
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            pro.xworld.app.utils.f.gotoGooglePlay(getActivity(), queryParameter);
            reportLoad("success", "gp_link", true);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public void startLoad(String str) {
        if (this.f42988v == null) {
            Log.e(f42966w, "startLoad, WebViewClient not initialized.");
            return;
        }
        this.mStartOriginUrl = str;
        this.f42969c = str;
        this.f42970d = zn.a.getInstance().getWebLevel(str);
        if (str.contains("bitgame.win") || str.contains("cua=1")) {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(getContext());
            if (!defaultUserAgent.contains("Chrome/")) {
                defaultUserAgent = defaultUserAgent + " Chrome/116.0.0.0";
            }
            getSettings().setUserAgentString(defaultUserAgent);
        }
        String str2 = this.f42969c;
        JSHookAop.loadUrl(this, str2);
        loadUrl(str2);
    }

    public final void y(Context context, boolean z10) {
        this.f42988v = new c(context, this);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
        settings.setSupportZoom(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setTextZoom(100);
        settings.setCacheMode(-1);
        settings.setSaveFormData(true);
        settings.setEnableSmoothTransition(true);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        String userAgent = UserAgentManager.getUserAgent(getContext());
        if (userAgent != null) {
            settings.setUserAgentString(userAgent.replace("; wv", ""));
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        super.setWebViewClient(this.f42988v);
        super.setWebChromeClient(this.f42986t);
        super.setDownloadListener(this.f42987u);
        if (this.f42977k) {
            this.f42988v.enableOfflineHtml();
        }
        if (this.f42978l) {
            this.f42988v.setIgnoreHtmlPath();
        }
        setBackgroundColor(0);
    }

    public final boolean z(String str) {
        return str.startsWith(xd.j.SCHEME);
    }

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            Activity activity = XWebView.this.getActivity();
            if (!z10 || activity == null) {
                return super.onCreateWindow(webView, z10, z11, message);
            }
            XWebView.this.f42983q = new t();
            XWebView.this.f42983q.show(activity, webView, message);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            String unused = XWebView.f42966w;
            ProgressBar progressBar = XWebView.this.mProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(i10);
                XWebView xWebView = XWebView.this;
                if (i10 >= (xWebView.isLoadingBar ? 90 : 100)) {
                    xWebView.mProgressBar.setVisibility(4);
                } else {
                    xWebView.mProgressBar.setVisibility(0);
                }
            }
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onProgress(i10);
            }
            if (XWebView.this.f42974h || XWebView.this.f42982p == null) {
                return;
            }
            XWebView.this.f42982p.onProgressChanged(webView, i10);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            String url = webView.getUrl();
            if (url == null || str == null || str.contains(url)) {
                return;
            }
            String unused = XWebView.f42966w;
            if (!XWebView.this.f42974h) {
                if (j2.equals(url, XWebView.this.f42971e)) {
                    JSHookAop.loadUrl(webView, "javascript:document.body.innerHTML=''");
                    webView.loadUrl("javascript:document.body.innerHTML=''");
                    webView.setVisibility(8);
                }
                Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onReceivedTitle(str);
                }
            }
            if (XWebView.this.f42974h || XWebView.this.f42982p == null) {
                return;
            }
            XWebView.this.f42982p.onReceivedTitle(webView, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
        @Override // android.webkit.WebChromeClient
        @android.annotation.TargetApi(21)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onShowFileChooser(android.webkit.WebView r1, android.webkit.ValueCallback<android.net.Uri[]> r2, android.webkit.WebChromeClient.FileChooserParams r3) {
            /*
                r0 = this;
                pro.xworld.app.webview.XWebView.n()
                java.lang.String[] r1 = r3.getAcceptTypes()
                java.util.Arrays.toString(r1)
                r3.isCaptureEnabled()
                pro.xworld.app.webview.XWebView r1 = pro.xworld.app.webview.XWebView.this
                pro.xworld.app.webview.XWebView.t(r1, r2)
                java.lang.String[] r1 = r3.getAcceptTypes()
                int r1 = r1.length
                if (r1 <= 0) goto L3b
                java.lang.String[] r1 = r3.getAcceptTypes()
                r2 = 0
                r1 = r1[r2]
                java.lang.String r2 = ".png"
                boolean r2 = r1.endsWith(r2)
                if (r2 != 0) goto L38
                java.lang.String r2 = ".jpg"
                boolean r2 = r1.endsWith(r2)
                if (r2 != 0) goto L38
                java.lang.String r2 = ".jpeg"
                boolean r1 = r1.endsWith(r2)
                if (r1 == 0) goto L3b
            L38:
                java.lang.String r1 = "image/*"
                goto L3d
            L3b:
            */
            //  java.lang.String r1 = "*/*"
            /*
            L3d:
                pro.xworld.app.webview.XWebView r2 = pro.xworld.app.webview.XWebView.this
                boolean r3 = r3.isCaptureEnabled()
                pro.xworld.app.webview.XWebView.s(r2, r1, r3)
                r1 = 1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.webview.XWebView.a.onShowFileChooser(android.webkit.WebView, android.webkit.ValueCallback, android.webkit.WebChromeClient$FileChooserParams):boolean");
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            String unused = XWebView.f42966w;
            XWebView.this.f42979m = valueCallback;
            XWebView.this.B(str, false);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            String unused = XWebView.f42966w;
            XWebView.this.f42979m = valueCallback;
            XWebView.this.B(str, false);
        }
    }

    public class c extends p {
        public c(Context context, p.a aVar) {
            super(context, aVar);
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
            boolean zEquals = j2.equals(str, XWebView.this.f42969c);
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().doUpdateVisitedHistory(zEquals, str);
            }
            super.doUpdateVisitedHistory(webView, str, z10);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
            String unused = XWebView.f42966w;
            if (XWebView.this.f42974h || XWebView.this.f42981o == null) {
                return;
            }
            XWebView.this.f42981o.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            super.onPageCommitVisible(webView, str);
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onPageCommitVisible(webView, str);
            }
            if (!XWebView.this.f42974h) {
                boolean zEquals = j2.equals(str, XWebView.this.f42969c);
                if (!XWebView.this.f42973g) {
                    Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onPageCommitVisible(zEquals);
                    }
                }
                XWebView.this.f42973g = true;
            }
            String unused = XWebView.f42966w;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ProgressBar progressBar;
            super.onPageFinished(webView, str);
            String unused = XWebView.f42966w;
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onPageFinished(webView, str);
            }
            if (XWebView.this.f42974h) {
                return;
            }
            XWebView.this.f42975i = false;
            boolean zEquals = j2.equals(str, XWebView.this.f42969c);
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageFinished(zEquals);
            }
            if (zEquals) {
                XWebView.this.f42976j = true;
            }
            String unused2 = XWebView.f42966w;
            XWebView.this.isLoading();
            XWebView xWebView = XWebView.this;
            if (!xWebView.isLoadingBar && (progressBar = xWebView.mProgressBar) != null) {
                progressBar.setVisibility(8);
            }
            m0.a aVar = m0.Companion;
            if (str.contains(aVar.getInstance().getH5Url1())) {
                return;
            }
            String str2 = "javascript:window.xwLang = '" + aVar.getInstance().getH5Language() + "';\nif (!document.getElementById('offerWallInject')) {\n  const script = document.createElement('script');\n  script.id = 'offerWallInject';\n  script.type = 'text/javascript';\n  script.src = '" + aVar.getInstance().getH5Url1() + "/xwInject.js' + '?v=' + Math.random();\n  document.head.appendChild(script);\n}";
            JSHookAop.loadUrl(webView, str2);
            webView.loadUrl(str2);
        }

        @Override // pro.xworld.app.webview.p, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String unused = XWebView.f42966w;
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onPageStarted(webView, str, bitmap);
            }
            if (XWebView.this.f42974h) {
                return;
            }
            XWebView.this.f42972f = str;
            XWebView.this.f42971e = null;
            if (XWebView.this.f42968b != null) {
                XWebView.this.f42968b.setVisibility(8);
            }
            ProgressBar progressBar = XWebView.this.mProgressBar;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            webView.setVisibility(0);
            XWebView.this.f42973g = false;
            XWebView.this.f42975i = true;
            boolean zEquals = j2.equals(str, XWebView.this.f42969c);
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageStart(zEquals, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onReceivedError(webView, i10, str, str2);
            }
            if (XWebView.this.f42974h || !j2.equals(str2, XWebView.this.f42972f)) {
                return;
            }
            boolean zEquals = str2 != null ? j2.equals(str2, XWebView.this.f42969c) : false;
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageError(false, zEquals, i10, str, str2, null);
            }
            if (str2 != null) {
                XWebView.this.f42971e = str2;
                if (XWebView.this.f42968b != null) {
                    XWebView.this.f42968b.setVisibility(0);
                }
                ProgressBar progressBar = XWebView.this.mProgressBar;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                JSHookAop.loadUrl(webView, "javascript:document.body.innerHTML=''");
                webView.loadUrl("javascript:document.body.innerHTML=''");
                webView.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
            String string = webResourceRequest.getUrl().toString();
            if (XWebView.this.f42974h) {
                return;
            }
            boolean zEquals = j2.equals(string, XWebView.this.f42969c);
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageError(true, zEquals, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), string, webResourceRequest);
            }
        }

        @Override // pro.xworld.app.webview.p, android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponseShouldInterceptRequest;
            return (XWebView.this.f42974h || XWebView.this.f42981o == null || (webResourceResponseShouldInterceptRequest = XWebView.this.f42981o.shouldInterceptRequest(webView, webResourceRequest)) == null) ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseShouldInterceptRequest;
        }

        @Override // pro.xworld.app.webview.p, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String unused = XWebView.f42966w;
            if (XWebView.this.z(str)) {
                return true;
            }
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null && XWebView.this.f42981o.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                if (it.next().shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
            }
            if (Pattern.compile("^market://details?\\S+$").matcher(str).find()) {
                if (pro.xworld.app.utils.f.jumpToAppStore(XWebView.this.f42967a != null ? (Activity) XWebView.this.f42967a.get() : null, "com.android.vending", str)) {
                    XWebView.this.reportLoad("success", "gp_link", true);
                    return true;
                }
            }
            if (XWebView.this.shouldOverrideGPUrl(str) || XWebView.this.shouldOverrideApkUrl(str)) {
                return true;
            }
            boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(webView, str);
            if (zShouldOverrideUrlLoading && !XWebView.this.f42976j) {
                Iterator<e> it2 = XWebView.this.mOnActionListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onBlankRedirectOtherPage();
                }
            }
            if (URLUtil.isNetworkUrl(str)) {
                return zShouldOverrideUrlLoading;
            }
            return true;
        }

        @Override // pro.xworld.app.webview.p, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                try {
                    WebResourceResponse webResourceResponseShouldInterceptRequest = XWebView.this.f42981o.shouldInterceptRequest(webView, str);
                    if (webResourceResponseShouldInterceptRequest != null) {
                        return webResourceResponseShouldInterceptRequest;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            String unused = XWebView.f42966w;
            webResourceError.getErrorCode();
            Objects.toString(webResourceError.getDescription());
            if (!XWebView.this.f42974h && XWebView.this.f42981o != null) {
                XWebView.this.f42981o.onReceivedError(webView, webResourceRequest, webResourceError);
            }
            String string = webResourceRequest.getUrl().toString();
            if (XWebView.this.f42974h || !j2.equals(string, XWebView.this.f42972f)) {
                return;
            }
            boolean zEquals = j2.equals(string, XWebView.this.f42969c);
            Iterator<e> it = XWebView.this.mOnActionListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageError(false, zEquals, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), string, webResourceRequest);
            }
            XWebView.this.f42971e = string;
            if (XWebView.this.f42968b != null) {
                XWebView.this.f42968b.setVisibility(0);
            }
            ProgressBar progressBar = XWebView.this.mProgressBar;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            JSHookAop.loadUrl(webView, "javascript:document.body.innerHTML=''");
            webView.loadUrl("javascript:document.body.innerHTML=''");
            webView.setVisibility(8);
        }
    }

    public XWebView(Context context, AttributeSet attributeSet) {
        super(x(context), attributeSet);
        this.mOnActionListeners = new ArrayList();
        this.f42973g = false;
        this.f42974h = false;
        this.f42975i = false;
        this.f42976j = false;
        this.f42977k = false;
        this.f42978l = false;
        this.f42984r = new yn.d();
        this.f42985s = new HashMap();
        this.f42986t = new a();
        this.f42987u = new b();
    }

    public XWebView(Context context, AttributeSet attributeSet, int i10) {
        super(x(context), attributeSet, i10);
        this.mOnActionListeners = new ArrayList();
        this.f42973g = false;
        this.f42974h = false;
        this.f42975i = false;
        this.f42976j = false;
        this.f42977k = false;
        this.f42978l = false;
        this.f42984r = new yn.d();
        this.f42985s = new HashMap();
        this.f42986t = new a();
        this.f42987u = new b();
    }

    @TargetApi(21)
    public XWebView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(x(context), attributeSet, i10, i11);
        this.mOnActionListeners = new ArrayList();
        this.f42973g = false;
        this.f42974h = false;
        this.f42975i = false;
        this.f42976j = false;
        this.f42977k = false;
        this.f42978l = false;
        this.f42984r = new yn.d();
        this.f42985s = new HashMap();
        this.f42986t = new a();
        this.f42987u = new b();
    }
}
