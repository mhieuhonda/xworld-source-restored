package pro.xworld.app.offerwall;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import com.airbnb.lottie.LottieAnimationView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$style;
import pro.xworld.app.offerwall.OfferWallActivity;

/* JADX INFO: loaded from: classes7.dex */
public abstract class OfferWallActivity extends Activity implements DialogInterface.OnCancelListener {
    public static final String EXTRA_PLACEMENT = "extra.placement";
    public static final String EXTRA_TYPE = "extra.type";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dialog f38194a;
    protected boolean mDestoryed = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38195b = false;

    public static final class a {
        public static /* synthetic */ void a(OfferWallActivity offerWallActivity) {
            if (offerWallActivity.f38195b) {
                return;
            }
            offerWallActivity.finish();
        }

        public static void b(final OfferWallActivity offerWallActivity) {
            if (Build.VERSION.SDK_INT >= 33) {
                offerWallActivity.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new OnBackInvokedCallback() { // from class: pro.xworld.app.offerwall.b
                    public final void onBackInvoked() {
                        OfferWallActivity.a.a(offerWallActivity);
                    }
                });
            }
        }
    }

    public static Intent createIntent(Context context, String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_TYPE, str);
        intent.putExtra(EXTRA_PLACEMENT, str2);
        if ("tapjoy".equals(str)) {
            intent.setClass(context, TapjoyOfferWallActivity.class);
            return intent;
        }
        if (!"adjoy".equals(str) && !"adjoe".equals(str)) {
            return null;
        }
        intent.setClass(context, AdjoeOfferWallActivity.class);
        return intent;
    }

    public void dismissProgressDialog() {
        Dialog dialog = this.f38194a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        ((LottieAnimationView) this.f38194a.findViewById(R$id.lav_loading)).cancelAnimation();
        this.f38194a.dismiss();
    }

    public boolean isHasSaveInstanceState() {
        return this.f38195b;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f38195b) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDestoryed = false;
        String stringExtra = getIntent().getStringExtra(EXTRA_TYPE);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_PLACEMENT);
        if (stringExtra == null) {
            finish();
        } else {
            show(stringExtra2);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.b(this);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mDestoryed = true;
    }

    @Override // android.app.Activity
    @SensorsDataInstrumented
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        PushAutoTrackHelper.onNewIntent(this, intent);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f38195b = false;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f38195b = true;
        super.onSaveInstanceState(bundle);
    }

    public abstract void show(String str);

    public void showProgressDialog(String str, boolean z10) {
        Dialog dialog = this.f38194a;
        if (dialog != null && dialog.isShowing()) {
            this.f38194a.dismiss();
        }
        if (this.f38194a == null) {
            this.f38194a = new Dialog(this, R$style.ProgressDialog);
            this.f38194a.setContentView(getLayoutInflater().inflate(R$layout.layout_progress_dialog1, (ViewGroup) null));
            this.f38194a.setCanceledOnTouchOutside(false);
            this.f38194a.setOnCancelListener(this);
        }
        this.f38194a.setCancelable(z10);
        TextView textView = (TextView) this.f38194a.findViewById(R$id.tv_text);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
        this.f38194a.show();
    }
}
