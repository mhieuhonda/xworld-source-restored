package pro.xworld.app.ui;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.m3;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import pro.xworld.app.R$style;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Dialog f38473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m3 f38474d;

    public g(Context context, boolean z10) {
        this.f38471a = context;
        this.f38472b = z10;
    }

    public static final void e(DialogInterface dialogInterface) {
    }

    public static final void f(DialogInterface dialogInterface) {
    }

    public static final void g(DialogInterface dialogInterface) {
    }

    public static final void h(g gVar) {
        Dialog dialog = gVar.f38473c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        gVar.dismiss();
    }

    public static /* synthetic */ void show$default(g gVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        gVar.show(str);
    }

    public final void dismiss() {
        LottieAnimationView lottieAnimationView;
        m3 m3Var = this.f38474d;
        if (m3Var != null && (lottieAnimationView = m3Var.lavLoading) != null) {
            lottieAnimationView.cancelAnimation();
        }
        Dialog dialog = this.f38473c;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f38473c = null;
    }

    public final Context getContext() {
        return this.f38471a;
    }

    public final void show(String str) {
        ConstraintLayout root;
        TextView textView;
        TextView textView2;
        Context context = this.f38471a;
        if (context == null) {
            return;
        }
        m3 m3VarInflate = m3.inflate(LayoutInflater.from(context));
        this.f38474d = m3VarInflate;
        if (m3VarInflate == null || (root = m3VarInflate.getRoot()) == null) {
            return;
        }
        root.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        Dialog dialog = new Dialog(this.f38471a, R$style.ProgressDialog);
        this.f38473c = dialog;
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(this.f38472b);
        dialog.setCancelable(this.f38472b);
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: pro.xworld.app.ui.c
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                g.e(dialogInterface);
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pro.xworld.app.ui.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                g.f(dialogInterface);
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: pro.xworld.app.ui.e
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                g.g(dialogInterface);
            }
        });
        Dialog dialog2 = this.f38473c;
        Window window = dialog2 != null ? dialog2.getWindow() : null;
        if (window != null) {
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            window.setLayout(-2, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            attributes.gravity = 17;
            window.setAttributes(attributes);
        }
        if (str == null || str.length() == 0) {
            m3 m3Var = this.f38474d;
            if (m3Var != null && (textView = m3Var.tvText) != null) {
                textView.setVisibility(8);
            }
        } else {
            m3 m3Var2 = this.f38474d;
            if (m3Var2 != null && (textView2 = m3Var2.tvText) != null) {
                textView2.setText(str);
            }
        }
        Dialog dialog3 = this.f38473c;
        if (dialog3 != null) {
            dialog3.show();
        }
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: pro.xworld.app.ui.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.h(this.f38470a);
                }
            }, 10000L);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public /* synthetic */ g(Context context, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? false : z10);
    }
}
