package ru.ok.android.sdk;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.sdk.AbstractWidgetActivity;

/* JADX INFO: loaded from: classes8.dex */
public class OkPostingActivity extends AbstractWidgetActivity {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkPostingActivity.this.b();
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f45322a;

        public b(String str) {
            this.f45322a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OkPostingActivity.this.processResult(this.f45322a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        String strPrepareUrl = prepareUrl(null);
        WebView webView = (WebView) findViewById(R$id.web_view);
        JSHookAop.loadUrl(webView, strPrepareUrl);
        webView.loadUrl(strPrepareUrl);
    }

    private void c() {
        WebView webView = (WebView) findViewById(R$id.web_view);
        webView.setWebViewClient(new AbstractWidgetActivity.a(this));
        webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public int getCancelledMessageId() {
        return R$string.posting_canceled;
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity
    public String getWidgetId() {
        return "WidgetMediatopicPost";
    }

    @Override // ru.ok.android.sdk.AbstractWidgetActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.ok_posting_activity);
        c();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.args.put("st.attachment", extras.getString(d.PARAM_ATTACHMENT));
            this.args.put("st.utext", extras.getBoolean(d.PARAM_USER_TEXT_ENABLE, false) ? "on" : DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        }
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
                if ("error".equals(jSONObject.getString("type"))) {
                    intent.putExtra("error", jSONObject.getString("message"));
                } else {
                    intent.putExtra("result", jSONObject.toString());
                }
            } catch (JSONException unused) {
                intent.putExtra("error", str);
            }
        }
        setResult(-1, intent);
        finish();
    }
}
