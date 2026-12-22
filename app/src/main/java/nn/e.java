package nn;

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
import android.widget.LinearLayout;
import cn.m0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f33966a;

    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f33967a;

        public d(Dialog dialog) {
            this.f33967a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f33967a.dismiss();
        }
    }

    /* JADX INFO: renamed from: nn.e$e, reason: collision with other inner class name */
    public static final class ViewOnClickListenerC0491e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f33968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f33969b;

        public ViewOnClickListenerC0491e(Dialog dialog, Function1<? super Boolean, Unit> function1) {
            this.f33968a = dialog;
            this.f33969b = function1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f33968a.dismiss();
            this.f33969b.invoke(Boolean.TRUE);
        }
    }

    public e(Activity activity) {
        this.f33966a = activity;
    }

    public final Activity getActivity() {
        return this.f33966a;
    }

    public final void show(@NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        m0 m0VarInflate = m0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(m0VarInflate, "inflate(...)");
        LinearLayout root = m0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        m0VarInflate.tvSubTitle.setText(getActivity().getResources().getString(R$string.setting_overlay_dialog_content));
        m0VarInflate.tvSure.setText(getActivity().getResources().getString(R$string.capture_playing_sure));
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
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
        dialog.show();
        m0VarInflate.tvCancel.setOnClickListener(new d(dialog));
        m0VarInflate.tvSure.setOnClickListener(new ViewOnClickListenerC0491e(dialog, confirm));
    }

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
}
