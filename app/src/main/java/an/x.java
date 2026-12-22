package an;

import an.x;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes7.dex */
public final class x {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f473a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"InflateParams"})
        @NotNull
        public final e0 create(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            cn.b0 b0VarInflate = cn.b0.inflate(LayoutInflater.from(activity));
            Intrinsics.checkNotNullExpressionValue(b0VarInflate, "inflate(...)");
            LinearLayout root = b0VarInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            e0 e0Var = new e0(activity, b0VarInflate);
            e0Var.requestWindowFeature(1);
            e0Var.setContentView(root);
            e0Var.setCanceledOnTouchOutside(false);
            e0Var.setCancelable(false);
            e0Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: an.u
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    x.a.d(dialogInterface);
                }
            });
            e0Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: an.v
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    x.a.e(dialogInterface);
                }
            });
            e0Var.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: an.w
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    x.a.f(dialogInterface);
                }
            });
            return e0Var;
        }

        public a() {
        }

        public static final void d(DialogInterface dialogInterface) {
        }

        public static final void e(DialogInterface dialogInterface) {
        }

        public static final void f(DialogInterface dialogInterface) {
        }
    }

    public x(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f473a = activity;
    }

    @NotNull
    public final Activity getActivity() {
        return this.f473a;
    }

    public final void showBiometric(String str, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function2<? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (i0.notSupportBiometric(this.f473a)) {
            e0 e0VarCreate = Companion.create(this.f473a);
            e0VarCreate.setData(1, onError, null);
            e0VarCreate.show();
            return;
        }
        int iCheckBiometric = i0.getBiometric(this.f473a).checkBiometric();
        if (iCheckBiometric == 14) {
            e0 e0VarCreate2 = Companion.create(this.f473a);
            e0VarCreate2.setData(2, onError, null);
            e0VarCreate2.show();
            return;
        }
        if (iCheckBiometric == 11) {
            e0 e0VarCreate3 = Companion.create(this.f473a);
            e0VarCreate3.setData(3, onError, null);
            e0VarCreate3.show();
            return;
        }
        if (str != null && str.length() != 0) {
            g0 biometric = i0.getBiometric(this.f473a);
            biometric.setEncrypt(true);
            biometric.setTitle(this.f473a.getResources().getString(R$string.finger_title));
            biometric.setSubTitle(this.f473a.getResources().getString(R$string.finger_tip_init));
            biometric.setHint(this.f473a.getResources().getString(R$string.finger_hint));
            biometric.setNegative(this.f473a.getResources().getString(R$string.capture_playing_cancel));
            i0.tryAuthenticate(biometric, this.f473a, new a0(str, this, onSuccess), new b0(onError));
            return;
        }
        g0 biometric2 = i0.getBiometric(this.f473a);
        biometric2.setEncrypt(false);
        biometric2.setTitle(this.f473a.getResources().getString(R$string.finger_title));
        biometric2.setSubTitle(this.f473a.getResources().getString(R$string.finger_tip_init));
        biometric2.setHint(this.f473a.getResources().getString(R$string.finger_hint));
        biometric2.setNegative(this.f473a.getResources().getString(R$string.capture_playing_cancel));
        String userFingerData = pro.xworld.app.b.getInstance(this.f473a).getUserFingerData();
        String strDecode = userFingerData != null ? i0.decode(userFingerData) : null;
        if (strDecode == null || strDecode.length() == 0) {
            String string = this.f473a.getResources().getString(R$string.finger_tip_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            onError.invoke(17, string);
        } else {
            String userCipherIvData = pro.xworld.app.b.getInstance(this.f473a).getUserCipherIvData();
            Intrinsics.checkNotNullExpressionValue(userCipherIvData, "getUserCipherIvData(...)");
            biometric2.setIvBytes(i0.toHexByteArray(i0.decode(userCipherIvData)));
            i0.tryAuthenticate(biometric2, this.f473a, new y(strDecode, onSuccess), new z(onError));
        }
    }
}
