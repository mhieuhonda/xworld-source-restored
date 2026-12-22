package mn;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$style;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f33272a;

    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f33273a;

        public d(Dialog dialog) {
            this.f33273a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f33273a.dismiss();
        }
    }

    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f33274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f33275b;

        public e(Function0<Unit> function0, Dialog dialog) {
            this.f33274a = function0;
            this.f33275b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f33274a.invoke();
            this.f33275b.dismiss();
        }
    }

    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f33276a;

        public f(Dialog dialog) {
            this.f33276a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f33276a.dismiss();
        }
    }

    public q(Activity activity) {
        this.f33272a = activity;
    }

    public final Activity getActivity() {
        return this.f33272a;
    }

    public final void show(@NotNull Function0<Unit> invoke) {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        if (getActivity() == null) {
            return;
        }
        o0 o0VarInflate = o0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(o0VarInflate, "inflate(...)");
        ConstraintLayout root = o0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setWindowAnimations(R$style.SlideBottomAnim);
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        dialog.setOnShowListener(a.INSTANCE);
        dialog.setOnDismissListener(b.INSTANCE);
        dialog.setOnCancelListener(c.INSTANCE);
        dialog.show();
        o0VarInflate.ivClose.setOnClickListener(new d(dialog));
        o0VarInflate.tvSure.setOnClickListener(new e(invoke, dialog));
        o0VarInflate.tvCancel.setOnClickListener(new f(dialog));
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
