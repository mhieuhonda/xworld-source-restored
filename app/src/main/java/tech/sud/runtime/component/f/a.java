package tech.sud.runtime.component.f;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tech.sud.runtime.component.h.f;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f46297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f46298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f46300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f46303g;

    /* JADX INFO: renamed from: tech.sud.runtime.component.f.a$a, reason: collision with other inner class name */
    public final class C0682a extends Button {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f46312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f46313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f46314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f46315f;

        public C0682a(Context context) {
            super(context);
        }

        @Override // android.widget.TextView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        int i10 = (this.f46313d + rawX) - this.f46311b;
                        int i11 = (this.f46314e + rawY) - this.f46312c;
                        int width = getWidth();
                        int height = getHeight();
                        int width2 = a.this.getWidth() - width;
                        int height2 = a.this.getHeight() - height;
                        if (i10 < 0) {
                            i10 = 0;
                        } else if (i10 > width2) {
                            i10 = width2;
                        }
                        int i12 = i11 >= 0 ? i11 > height2 ? height2 : i11 : 0;
                        if (Math.pow(rawY - this.f46312c, 2.0d) + Math.pow(rawX - this.f46311b, 2.0d) > Math.pow(40.0d, 2.0d)) {
                            this.f46315f = true;
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
                            layoutParams.leftMargin = i10;
                            layoutParams.topMargin = i12;
                            setLayoutParams(layoutParams);
                        }
                    }
                } else if (this.f46315f) {
                    this.f46315f = false;
                } else {
                    callOnClick();
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(true);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
                this.f46313d = layoutParams2.leftMargin;
                this.f46314e = layoutParams2.topMargin;
                this.f46311b = rawX;
                this.f46312c = rawY;
            }
            return true;
        }
    }

    public a(Context context, FrameLayout frameLayout) {
        super(context);
        this.f46297a = null;
        this.f46298b = null;
        this.f46299c = false;
        this.f46300d = new ArrayList();
        this.f46301e = false;
        this.f46302f = 0;
        this.f46303g = 0;
        this.f46299c = true;
        if (!tech.sud.runtime.component.h.a.a(context, "file:////android_asset/JSConsole/index.html")) {
            this.f46301e = true;
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WebView webView = new WebView(context);
        this.f46298b = webView;
        addView(webView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this, new FrameLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f46298b.getSettings();
        settings.setAppCacheEnabled(false);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        this.f46298b.setWebChromeClient(new WebChromeClient());
        this.f46298b.setWebViewClient(new WebViewClient() { // from class: tech.sud.runtime.component.f.a.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                a.this.e();
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (Build.VERSION.SDK_INT < 26) {
                    Log.e("WebView", "RenderProcessGone: ");
                    return true;
                }
                Log.e("WebView", "RenderProcessGone: " + renderProcessGoneDetail.didCrash());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                return true;
            }
        });
        this.f46297a = new C0682a(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16749902);
        gradientDrawable.setCornerRadius(displayMetrics.density * 15.0f);
        gradientDrawable.setStroke(1, -16777216);
        this.f46297a.setPadding(30, 7, 30, 7);
        this.f46297a.setText("JSConsole");
        this.f46297a.setTextSize(15.0f);
        this.f46297a.setBackground(gradientDrawable);
        this.f46297a.setTextColor(-1);
        addView(this.f46297a, new FrameLayout.LayoutParams(-2, -2));
        post(new Runnable() { // from class: tech.sud.runtime.component.f.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.d();
            }
        });
        this.f46297a.setOnClickListener(new View.OnClickListener() { // from class: tech.sud.runtime.component.f.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.f46299c) {
                    a.this.b();
                } else {
                    a.this.a();
                }
            }
        });
        WebView webView2 = this.f46298b;
        JSHookAop.loadUrl(webView2, "file:////android_asset/JSConsole/index.html");
        webView2.loadUrl("file:////android_asset/JSConsole/index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f46297a.getLayoutParams();
        this.f46303g = this.f46297a.getWidth();
        this.f46302f = this.f46297a.getHeight();
        layoutParams.leftMargin = (getWidth() - r1) - 50;
        layoutParams.topMargin = (getHeight() - r2) - 30;
        this.f46297a.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f46301e = true;
        if (this.f46300d.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f46300d.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
        this.f46300d = new ArrayList();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        final int i14 = i12 - i10;
        final int i15 = i13 - i11;
        f.b("JSConsole", String.format("%d, %d", Integer.valueOf(i14), Integer.valueOf(i15)));
        post(new Runnable() { // from class: tech.sud.runtime.component.f.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(i14, i15);
            }
        });
    }

    public void b() {
        this.f46299c = false;
        WebView webView = this.f46298b;
        if (webView != null) {
            webView.setVisibility(4);
        }
    }

    public void c() {
        removeAllViews();
        WebView webView = this.f46298b;
        if (webView != null) {
            webView.setVisibility(8);
            this.f46298b.removeAllViews();
            this.f46298b.destroy();
            this.f46298b = null;
        }
    }

    public void a() {
        this.f46299c = true;
        WebView webView = this.f46298b;
        if (webView != null) {
            webView.setVisibility(0);
        }
    }

    private static String b(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, int i11) {
        boolean z10;
        TextView textView = this.f46297a;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        boolean z11 = true;
        if (layoutParams.leftMargin + this.f46303g > i10) {
            layoutParams.leftMargin = (i10 - r1) - 50;
            z10 = true;
        } else {
            z10 = false;
        }
        if (layoutParams.topMargin + this.f46302f > i11) {
            layoutParams.topMargin = (i11 - r1) - 30;
        } else {
            z11 = z10;
        }
        if (z11) {
            this.f46297a.setLayoutParams(layoutParams);
        }
    }

    private void c(String str) {
        WebView webView = this.f46298b;
        if (webView != null) {
            String str2 = "javascript:addLog('" + b(str) + "')";
            JSHookAop.loadUrl(webView, str2);
            webView.loadUrl(str2);
        }
    }

    public void a(String str) {
        if (this.f46298b == null) {
            return;
        }
        if (!this.f46301e) {
            this.f46300d.add(str);
        } else {
            c(str);
        }
    }
}
