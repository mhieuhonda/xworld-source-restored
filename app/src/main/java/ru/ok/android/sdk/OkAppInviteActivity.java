package ru.ok.android.sdk;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.sdk.AbstractWidgetActivity;

/* JADX INFO: loaded from: classes8.dex */
public class OkAppInviteActivity extends AbstractWidgetActivity {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkAppInviteActivity.this.b();
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f45307a;

        public b(String str) {
            this.f45307a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkAppInviteActivity.this.processResult(this.f45307a);
        }
    }

    public final void b() {
        String strPrepareUrl = prepareUrl(null);
        WebView webView = (WebView) findViewById(R$id.web_view);
        JSHookAop.loadUrl(webView, strPrepareUrl);
        webView.loadUrl(strPrepareUrl);
    }

    public final void c() {
        WebView webView = (WebView) findViewById(R$id.web_view);
        webView.setWebViewClient(new AbstractWidgetActivity.a(this));
        webView.getSettings().setJavaScriptEnabled(true);
    }

    public int getActivityView() {
        return R$layout.ok_app_invite_activity;
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public int getCancelledMessageId() {
        return R$string.invite_canceled;
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public String getWidgetId() {
        return "WidgetInvite";
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getActivityView());
        c();
        b();
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public void processError(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str);
        builder.setPositiveButton(getString(R$string.retry), new a());
        builder.setNegativeButton(getString(R$string.cancel), new b(str));
        builder.show();
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public void processResult(String str) {
        ru.ok.android.sdk.a aVar = ru.ok.android.sdk.a.getInstance();
        Intent intent = new Intent();
        if (aVar != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if ("ok".equalsIgnoreCase(jSONObject.optString(d.PARAM_CODE))) {
                    intent.putExtra("result", jSONObject.toString());
                } else {
                    intent.putExtra("error", jSONObject.getString("message"));
                }
            } catch (JSONException unused) {
                intent.putExtra("error", str);
            }
        }
        setResult(-1, intent);
        finish();
    }
}
