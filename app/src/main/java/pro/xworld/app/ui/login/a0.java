package pro.xworld.app.ui.login;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import cn.g0;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f38718a;

    public static final class a implements DialogInterface.OnShowListener {
        public static final a INSTANCE = new a();

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
        }
    }

    public static final class b implements DialogInterface.OnDismissListener {
        public static final b INSTANCE = new b();

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
        }
    }

    public static final class c implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f38719a;

        public c(Function1<? super Boolean, Unit> function1) {
            this.f38719a = function1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            this.f38719a.invoke(Boolean.FALSE);
        }
    }

    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f38720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f38721b;

        public d(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f38720a = function1;
            this.f38721b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.INSTANCE.reportClick("thrice_login_dialog", "thrice_login", "cancel");
            this.f38720a.invoke(Boolean.FALSE);
            this.f38721b.dismiss();
        }
    }

    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f38722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f38723b;

        public e(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f38722a = function1;
            this.f38723b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.INSTANCE.reportClick("thrice_login_dialog", "thrice_login", "sure");
            this.f38722a.invoke(Boolean.TRUE);
            this.f38723b.dismiss();
        }
    }

    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f38724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f38725b;

        public f(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f38724a = function1;
            this.f38725b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.INSTANCE.reportClick("thrice_login_dialog", "thrice_login", TJAdUnitConstants.String.CLOSE);
            this.f38724a.invoke(Boolean.FALSE);
            this.f38725b.dismiss();
        }
    }

    public a0(Activity activity) {
        this.f38718a = activity;
    }

    public final Activity getActivity() {
        return this.f38718a;
    }

    public final void show(String str, String str2, @NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        SAUtils.reportPageView$default(SAUtils.INSTANCE, "thrice_login_dialog", null, 2, null);
        g0 g0VarInflate = g0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(g0VarInflate, "inflate(...)");
        FrameLayout root = g0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        dialog.setOnShowListener(a.INSTANCE);
        dialog.setOnDismissListener(b.INSTANCE);
        dialog.setOnCancelListener(new c(confirm));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
            window.setLayout(displayMetrics.widthPixels - ((int) TypedValue.applyDimension(1, 36.0f, displayMetrics)), -2);
        }
        if (str != null) {
            g0VarInflate.tvTitle.setText(str);
        }
        if (str2 != null) {
            g0VarInflate.tvSubTitle.setText(str2);
        }
        TextView textView = g0VarInflate.tvSubTitle;
        if (str2 == null) {
            str2 = getActivity().getResources().getString(R$string.app_update_content);
            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
        }
        textView.setText(str2);
        dialog.show();
        g0VarInflate.tvCancel.setOnClickListener(new d(confirm, dialog));
        g0VarInflate.tvSure.setOnClickListener(new e(confirm, dialog));
        g0VarInflate.close.setOnClickListener(new f(confirm, dialog));
    }
}
