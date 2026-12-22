package pro.xworld.app.ui.main;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f39968a;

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
        public static final c INSTANCE = new c();

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
        }
    }

    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f39969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39970b;

        public d(boolean z10, Dialog dialog) {
            this.f39969a = z10;
            this.f39970b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f39969a) {
                return;
            }
            SAUtils.INSTANCE.reportClick("update_app_dialog", "update_app", "cancel");
            this.f39970b.dismiss();
        }
    }

    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Dialog f39973c;

        public e(Function1<? super Boolean, Unit> function1, boolean z10, Dialog dialog) {
            this.f39971a = function1;
            this.f39972b = z10;
            this.f39973c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.INSTANCE.reportClick("update_app_dialog", "update_app", "sure");
            this.f39971a.invoke(Boolean.TRUE);
            if (this.f39972b) {
                return;
            }
            this.f39973c.dismiss();
        }
    }

    public wd(Activity activity) {
        this.f39968a = activity;
    }

    public final Activity getActivity() {
        return this.f39968a;
    }

    public final void show(boolean z10, String str, String str2, @NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        SAUtils.reportPageView$default(SAUtils.INSTANCE, "update_app_dialog", null, 2, null);
        cn.r0 r0VarInflate = cn.r0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(r0VarInflate, "inflate(...)");
        FrameLayout root = r0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.setOnShowListener(a.INSTANCE);
        dialog.setOnDismissListener(b.INSTANCE);
        dialog.setOnCancelListener(c.INSTANCE);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
            window.setLayout(displayMetrics.widthPixels - ((int) TypedValue.applyDimension(1, 36.0f, displayMetrics)), -2);
        }
        TextView textView = r0VarInflate.tvTitle;
        if (str == null) {
            str = getActivity().getResources().getString(R$string.app_update_title);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        textView.setText(str);
        TextView textView2 = r0VarInflate.tvSubTitle;
        if (str2 == null) {
            str2 = getActivity().getResources().getString(R$string.app_update_content);
            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
        }
        textView2.setText(str2);
        if (z10) {
            r0VarInflate.tvCancel.setVisibility(8);
            r0VarInflate.tvSure.setText(getActivity().getResources().getString(R$string.app_update_now));
        }
        r0VarInflate.tvSubTitle.setMovementMethod(ScrollingMovementMethod.getInstance());
        dialog.show();
        r0VarInflate.tvCancel.setOnClickListener(new d(z10, dialog));
        r0VarInflate.tvSure.setOnClickListener(new e(confirm, z10, dialog));
    }
}
