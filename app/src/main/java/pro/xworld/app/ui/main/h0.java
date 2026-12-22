package pro.xworld.app.ui.main;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f39396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObjectAnimator f39397b;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cn.d0 f39398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f39399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f39400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f39401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f39402e;

        public a(cn.d0 d0Var, int i10, int i11, int i12, int i13) {
            this.f39398a = d0Var;
            this.f39399b = i10;
            this.f39400c = i11;
            this.f39401d = i12;
            this.f39402e = i13;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup.LayoutParams layoutParams = this.f39398a.ivIndicator.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(((this.f39399b - this.f39400c) + (this.f39401d / 2)) - this.f39402e);
            this.f39398a.ivIndicator.setVisibility(0);
            this.f39398a.ivIndicator.setLayoutParams(layoutParams2);
        }
    }

    public static final class b implements DialogInterface.OnShowListener {
        public static final b INSTANCE = new b();

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
        }
    }

    public static final class c implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f39404b;

        public c(Function1<? super String, Unit> function1) {
            this.f39404b = function1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            h0.this.stopAnimator();
            this.f39404b.invoke("dismiss");
        }
    }

    public static final class d implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f39406b;

        public d(Function1<? super String, Unit> function1) {
            this.f39406b = function1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            h0.this.stopAnimator();
            this.f39406b.invoke("dismiss");
        }
    }

    public static final class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f39408b;

        public e(LinearLayout linearLayout) {
            this.f39408b = linearLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0.this.startAnimator(this.f39408b);
        }
    }

    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39410b;

        public f(Function1<? super String, Unit> function1, Dialog dialog) {
            this.f39409a = function1;
            this.f39410b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39409a.invoke("graphic");
            this.f39410b.dismiss();
        }
    }

    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39412b;

        public g(Function1<? super String, Unit> function1, Dialog dialog) {
            this.f39411a = function1;
            this.f39412b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39411a.invoke("video");
            this.f39412b.dismiss();
        }
    }

    public h0(Activity activity) {
        this.f39396a = activity;
    }

    public final Activity getActivity() {
        return this.f39396a;
    }

    public final ObjectAnimator getAnimator() {
        return this.f39397b;
    }

    public final void setAnimator(ObjectAnimator objectAnimator) {
        this.f39397b = objectAnimator;
    }

    public final void show(int i10, int i11, int i12, @NotNull Function1<? super String, Unit> invoke) {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        if (getActivity() == null) {
            return;
        }
        cn.d0 d0VarInflate = cn.d0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(d0VarInflate, "inflate(...)");
        LinearLayout root = d0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 172.0f, getActivity().getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 124.0f, getActivity().getResources().getDisplayMetrics());
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        root.setAlpha(0.0f);
        root.setScaleY(0.0f);
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 2.0f, getActivity().getResources().getDisplayMetrics());
        int iApplyDimension4 = ((int) TypedValue.applyDimension(1, 4.0f, getActivity().getResources().getDisplayMetrics())) + pro.xworld.app.utils.g2.getStatusBarHeight1(getActivity());
        int iApplyDimension5 = (int) TypedValue.applyDimension(1, 21.0f, getActivity().getResources().getDisplayMetrics());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(8388659);
            window.setLayout(iApplyDimension, iApplyDimension2);
            int i13 = (getActivity().getResources().getDisplayMetrics().widthPixels - iApplyDimension) + iApplyDimension3;
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            attributes.x = i13;
            attributes.y = (i11 - iApplyDimension2) - iApplyDimension4;
            attributes.gravity = 8388659;
            window.setAttributes(attributes);
            d0VarInflate.ivIndicator.post(new a(d0VarInflate, i10, i13, i12, iApplyDimension5));
        }
        dialog.setOnShowListener(b.INSTANCE);
        dialog.setOnDismissListener(new c(invoke));
        dialog.setOnCancelListener(new d(invoke));
        dialog.show();
        root.post(new e(root));
        d0VarInflate.tvSelectGraphic.setOnClickListener(new f(invoke, dialog));
        d0VarInflate.tvSelectVideo.setOnClickListener(new g(invoke, dialog));
    }

    public final void startAnimator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f);
        view.setPivotX(view.getWidth());
        view.setPivotY(view.getHeight());
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        this.f39397b = objectAnimatorOfPropertyValuesHolder;
        Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.setDuration(120L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public final void stopAnimator() {
        ObjectAnimator objectAnimator = this.f39397b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            objectAnimator.removeAllListeners();
        }
        this.f39397b = null;
    }
}
