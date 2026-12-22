package pro.xworld.app.pay;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.a3;
import androidx.core.view.c4;
import androidx.core.view.e2;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.o0;
import com.facebook.internal.NativeProtocol;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pro.xworld.app.R$anim;
import pro.xworld.app.R$id;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.net.bean.OrderInfo;
import pro.xworld.app.net.bean.PaySuccessInfo;
import pro.xworld.app.utils.z0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010(\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010-R$\u00105\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010>\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010@¨\u0006B"}, d2 = {"Lpro/xworld/app/pay/XWorldPayBase;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", o5.a.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/content/Intent;", "intent", "C", "(Landroid/content/Intent;)V", "D", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "toPayStatusFragment", "toMainActivity", "B", "F", "Lcn/y;", "w", "Lcn/y;", "binding", "", "x", "Ljava/lang/String;", "mchId", "y", "orderId", "z", "appName", "jumpPage", "Lpro/xworld/app/pay/PayPreFragment;", "Lpro/xworld/app/pay/PayPreFragment;", "payPreFragment", "Lpro/xworld/app/pay/b0;", "Lpro/xworld/app/pay/b0;", "payStatusFragment", "Lpro/xworld/app/net/bean/OrderInfo;", "Lpro/xworld/app/net/bean/OrderInfo;", "getOrder", "()Lpro/xworld/app/net/bean/OrderInfo;", "setOrder", "(Lpro/xworld/app/net/bean/OrderInfo;)V", "order", "", "Lpro/xworld/app/net/bean/PaySuccessInfo;", o5.a.LONGITUDE_EAST, "[Lpro/xworld/app/net/bean/PaySuccessInfo;", "getInfo", "()[Lpro/xworld/app/net/bean/PaySuccessInfo;", "setInfo", "([Lpro/xworld/app/net/bean/PaySuccessInfo;)V", TJAdUnitConstants.String.VIDEO_INFO, "Landroidx/core/util/b;", "Landroidx/core/util/b;", "intentListener", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nXWorldPayBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XWorldPayBase.kt\npro/xworld/app/pay/XWorldPayBase\n+ 2 XWorldPayBase.kt\npro/xworld/app/pay/XWorldPayBaseKt\n*L\n1#1,268:1\n198#2,2:269\n198#2,2:271\n198#2,2:273\n198#2,2:275\n*S KotlinDebug\n*F\n+ 1 XWorldPayBase.kt\npro/xworld/app/pay/XWorldPayBase\n*L\n103#1:269,2\n111#1:271,2\n122#1:273,2\n147#1:275,2\n*E\n"})
public abstract class XWorldPayBase extends AppCompatActivity {

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public PayPreFragment payPreFragment;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public b0 payStatusFragment;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    public OrderInfo order;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public PaySuccessInfo[] info;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public cn.y binding;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public String mchId = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public String orderId = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public String appName = "";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public String jumpPage = "";

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final androidx.core.util.b intentListener = new androidx.core.util.b() { // from class: pro.xworld.app.pay.k0
        @Override // androidx.core.util.b
        public final void accept(Object obj) {
            XWorldPayBase.E(this.f38310a, (Intent) obj);
        }
    };

    public static final class a extends androidx.activity.g0 {
        public a() {
            super(true);
        }

        @Override // androidx.activity.g0
        public void handleOnBackPressed() {
            XWorldPayBase.this.toMainActivity();
        }
    }

    private final void A() {
        getOnBackPressedDispatcher().addCallback(this, new a());
    }

    private final void C(Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        Uri data;
        String stringExtra4;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("mch_id")) == null) {
            stringExtra = "";
        }
        this.mchId = stringExtra;
        if (intent == null || (stringExtra2 = intent.getStringExtra("order_id")) == null) {
            stringExtra2 = "";
        }
        this.orderId = stringExtra2;
        if (intent == null || (stringExtra3 = intent.getStringExtra(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING)) == null) {
            stringExtra3 = "";
        }
        this.appName = stringExtra3;
        if (intent != null && (stringExtra4 = intent.getStringExtra("jump_page")) != null) {
            str = stringExtra4;
        }
        this.jumpPage = str;
        if ((this.mchId.length() > 0 && this.orderId.length() > 0) || intent == null || (data = intent.getData()) == null) {
            return;
        }
        String queryParameter = data.getQueryParameter("mch_id");
        if (queryParameter == null) {
            queryParameter = this.mchId;
        }
        this.mchId = queryParameter;
        String queryParameter2 = data.getQueryParameter("order_id");
        if (queryParameter2 == null) {
            queryParameter2 = this.orderId;
        }
        this.orderId = queryParameter2;
        String queryParameter3 = data.getQueryParameter(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING);
        if (queryParameter3 == null) {
            queryParameter3 = this.appName;
        }
        this.appName = queryParameter3;
        String queryParameter4 = data.getQueryParameter("jump_page");
        if (queryParameter4 == null) {
            queryParameter4 = this.jumpPage;
        }
        this.jumpPage = queryParameter4;
    }

    private final void D() {
        Window window = getWindow();
        e2.setDecorFitsSystemWindows(window, false);
        c4 c4Var = new c4(window, window.getDecorView());
        c4Var.hide(a3.m.systemBars());
        c4Var.setSystemBarsBehavior(2);
        if (Build.VERSION.SDK_INT >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
        }
    }

    public static final void E(XWorldPayBase xWorldPayBase, Intent intent) {
        xWorldPayBase.F();
        xWorldPayBase.B(intent);
    }

    public static final void G() {
    }

    public final void B(Intent intent) {
        try {
            C(intent);
        } catch (Exception unused) {
        }
        if (this.payPreFragment != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            o0 o0VarBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(o0VarBeginTransaction, "beginTransaction(...)");
            o0VarBeginTransaction.setReorderingAllowed(true);
            PayPreFragment payPreFragment = this.payPreFragment;
            Intrinsics.checkNotNull(payPreFragment);
            o0 o0VarRemove = o0VarBeginTransaction.remove(payPreFragment);
            Intrinsics.checkNotNullExpressionValue(o0VarRemove, "remove(...)");
            o0VarRemove.commitAllowingStateLoss();
            this.payPreFragment = null;
        }
        if (this.payStatusFragment != null) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            o0 o0VarBeginTransaction2 = supportFragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(o0VarBeginTransaction2, "beginTransaction(...)");
            o0VarBeginTransaction2.setReorderingAllowed(true);
            b0 b0Var = this.payStatusFragment;
            Intrinsics.checkNotNull(b0Var);
            o0 o0VarRemove2 = o0VarBeginTransaction2.remove(b0Var);
            Intrinsics.checkNotNullExpressionValue(o0VarRemove2, "remove(...)");
            o0VarRemove2.commitAllowingStateLoss();
            this.payStatusFragment = null;
        }
        this.payPreFragment = PayPreFragment.INSTANCE.newInstance(this.mchId, this.orderId);
        this.payStatusFragment = b0.INSTANCE.newInstance(this.appName);
        PayPreFragment payPreFragment2 = this.payPreFragment;
        if (payPreFragment2 != null) {
            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
            o0 o0VarBeginTransaction3 = supportFragmentManager3.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(o0VarBeginTransaction3, "beginTransaction(...)");
            o0VarBeginTransaction3.setReorderingAllowed(true);
            o0 o0VarAdd = o0VarBeginTransaction3.add(R$id.fl_pay, payPreFragment2);
            Intrinsics.checkNotNullExpressionValue(o0VarAdd, "add(...)");
            o0VarAdd.commitAllowingStateLoss();
        }
    }

    public final void F() {
        cn.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.flPay.postDelayed(new Runnable() { // from class: pro.xworld.app.pay.j0
            @Override // java.lang.Runnable
            public final void run() {
                XWorldPayBase.G();
            }
        }, 500L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        super.attachBaseContext(z0.attachBaseContext(newBase));
    }

    public final PaySuccessInfo[] getInfo() {
        return this.info;
    }

    public final OrderInfo getOrder() {
        return this.order;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        D();
        cn.y yVarInflate = cn.y.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(yVarInflate, "inflate(...)");
        this.binding = yVarInflate;
        if (yVarInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVarInflate = null;
        }
        setContentView(yVarInflate.getRoot());
        F();
        B(getIntent());
        if (!kotlin.text.z.equals("xworld", this.jumpPage, true)) {
            WorldApplication.INSTANCE.instance().getAppLifecycle().finishOtherActivities(getClass());
        }
        A();
        addOnNewIntentListener(this.intentListener);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeOnNewIntentListener(this.intentListener);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            D();
        }
    }

    public final void setInfo(PaySuccessInfo[] paySuccessInfoArr) {
        this.info = paySuccessInfoArr;
    }

    public final void setOrder(OrderInfo orderInfo) {
        this.order = orderInfo;
    }

    public final void toMainActivity() {
        if (kotlin.text.z.equals("xworld", this.jumpPage, true)) {
            finish();
        } else {
            startActivity(pro.xworld.app.utils.g0.giveMainIntent(this));
            WorldApplication.INSTANCE.instance().getAppLifecycle().finishOtherActivities(pro.xworld.app.utils.g0.giveMainClass());
        }
    }

    public final void toPayStatusFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        o0 o0VarBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(o0VarBeginTransaction, "beginTransaction(...)");
        o0VarBeginTransaction.setReorderingAllowed(true);
        o0VarBeginTransaction.setCustomAnimations(R$anim.slide_right_in, R$anim.fade_out);
        PayPreFragment payPreFragment = this.payPreFragment;
        if (payPreFragment != null) {
            Intrinsics.checkNotNull(payPreFragment);
            o0VarBeginTransaction.remove(payPreFragment);
        }
        int i10 = R$id.fl_pay;
        b0 b0Var = this.payStatusFragment;
        Intrinsics.checkNotNull(b0Var);
        o0 o0VarAdd = o0VarBeginTransaction.add(i10, b0Var);
        Intrinsics.checkNotNullExpressionValue(o0VarAdd, "add(...)");
        o0VarAdd.commitAllowingStateLoss();
    }
}
