package pro.xworld.app.ui.guideui;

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
import android.widget.TextView;
import cn.m0;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f38617a;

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
        public final /* synthetic */ Dialog f38618a;

        public d(Dialog dialog) {
            this.f38618a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.reportPageResult$default(SAUtils.INSTANCE, "item_click", "new_quit_dialog", null, "cancel", 4, null);
            this.f38618a.dismiss();
        }
    }

    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f38619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f38620b;

        public e(Dialog dialog, Function1<? super Boolean, Unit> function1) {
            this.f38619a = dialog;
            this.f38620b = function1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SAUtils.reportPageResult$default(SAUtils.INSTANCE, "item_click", "new_quit_dialog", null, "sure", 4, null);
            this.f38619a.dismiss();
            this.f38620b.invoke(Boolean.TRUE);
        }
    }

    public o(Activity activity) {
        this.f38617a = activity;
    }

    public final Activity getActivity() {
        return this.f38617a;
    }

    public final void show(@NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        SAUtils.reportPageResult$default(SAUtils.INSTANCE, "page_view", "new_quit_dialog", null, null, 12, null);
        m0 m0VarInflate = m0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(m0VarInflate, "inflate(...)");
        LinearLayout root = m0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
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
        TextView textView = m0VarInflate.tvSubTitle;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getActivity().getString(R$string.permission_quit_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getActivity().getString(R$string.product_name)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        m0VarInflate.tvCancel.setOnClickListener(new d(dialog));
        m0VarInflate.tvSure.setOnClickListener(new e(dialog, confirm));
    }
}
