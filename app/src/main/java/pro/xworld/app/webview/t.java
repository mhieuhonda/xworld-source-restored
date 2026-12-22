package pro.xworld.app.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import com.airbnb.lottie.LottieAnimationView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.net.base.UserAgentManager;
import pro.xworld.app.webview.t;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f43068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LottieAnimationView f43069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f43070c;

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView webView) {
            t.this.dismiss();
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            if (t.this.f43069b != null) {
                if (i10 == 100) {
                    t.this.f43069b.setVisibility(4);
                    if (t.this.f43069b.isAnimating()) {
                        t.this.f43069b.cancelAnimation();
                        return;
                    }
                    return;
                }
                t.this.f43069b.setVisibility(0);
                if (t.this.f43069b.isAnimating()) {
                    return;
                }
                t.this.f43069b.playAnimation();
            }
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (t.this.f43068a != null) {
                try {
                    t.this.f43068a.destroy();
                    t.this.f43068a = null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static final class d {
        public static /* synthetic */ void a(t tVar) {
            if (tVar.canGoBack()) {
                tVar.goBack();
            } else {
                tVar.dismiss();
            }
        }

        public static void b(final t tVar, Dialog dialog) {
            if (Build.VERSION.SDK_INT >= 33) {
                dialog.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(kotlin.time.g.NANOS_IN_MILLIS, new OnBackInvokedCallback() { // from class: pro.xworld.app.webview.v
                    public final void onBackInvoked() {
                        t.d.a(tVar);
                    }
                });
            }
        }
    }

    public static /* synthetic */ boolean b(t tVar, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        tVar.getClass();
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (tVar.canGoBack()) {
            tVar.goBack();
            return true;
        }
        tVar.dismiss();
        return true;
    }

    public boolean canGoBack() {
        WebView webView;
        if (isShowing() && (webView = this.f43068a) != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public void dismiss() {
        WebView webView = this.f43068a;
        if (webView != null) {
            try {
                webView.destroy();
                this.f43068a = null;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        AlertDialog alertDialog = this.f43070c;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
                this.f43070c = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void goBack() {
        this.f43068a.goBack();
    }

    public boolean isShowing() {
        AlertDialog alertDialog = this.f43070c;
        return alertDialog != null && alertDialog.isShowing();
    }

    public void show(Activity activity, WebView webView, Message message) {
        View viewInflate = activity.getLayoutInflater().inflate(R$layout.dialog_webview, (ViewGroup) null, false);
        this.f43069b = (LottieAnimationView) ((FrameLayout) viewInflate.findViewById(R$id.framelayout)).findViewById(R$id.loading_progress);
        viewInflate.findViewById(R$id.close).setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.webview.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f43066a.dismiss();
            }
        });
        WebView webView2 = (WebView) viewInflate.findViewById(R$id.webview);
        this.f43068a = webView2;
        webView2.setVerticalScrollBarEnabled(false);
        this.f43068a.setHorizontalScrollBarEnabled(false);
        this.f43068a.setWebChromeClient(new a());
        this.f43068a.setWebViewClient(new b());
        this.f43068a.getSettings().setJavaScriptEnabled(true);
        this.f43068a.getSettings().setSaveFormData(true);
        this.f43068a.getSettings().setEnableSmoothTransition(true);
        String userAgent = UserAgentManager.getUserAgent(activity);
        if (userAgent != null) {
            this.f43068a.getSettings().setUserAgentString(userAgent.replace("; wv", ""));
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setTitle("").setView(viewInflate).setOnDismissListener(new c()).create();
        this.f43070c = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(false);
        this.f43070c.setCancelable(false);
        this.f43070c.getWindow().clearFlags(131080);
        this.f43070c.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: pro.xworld.app.webview.s
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return t.b(this.f43067a, dialogInterface, i10, keyEvent);
            }
        });
        this.f43070c.show();
        if (Build.VERSION.SDK_INT >= 33) {
            d.b(this, this.f43070c);
        }
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this.f43068a, true);
            cookieManager.setAcceptThirdPartyCookies(webView, true);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        ((WebView.WebViewTransport) message.obj).setWebView(this.f43068a);
        message.sendToTarget();
    }

    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (t.this.f43069b != null) {
                if (t.this.f43069b.isAnimating()) {
                    t.this.f43069b.cancelAnimation();
                }
                t.this.f43069b.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (t.this.f43069b != null) {
                t.this.f43069b.setVisibility(0);
                if (t.this.f43069b.isAnimating()) {
                    return;
                }
                t.this.f43069b.playAnimation();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            if (t.this.f43069b != null) {
                if (t.this.f43069b.isAnimating()) {
                    t.this.f43069b.cancelAnimation();
                }
                t.this.f43069b.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (t.this.f43069b != null) {
                if (t.this.f43069b.isAnimating()) {
                    t.this.f43069b.cancelAnimation();
                }
                t.this.f43069b.setVisibility(8);
            }
        }
    }
}
