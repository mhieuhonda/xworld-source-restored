package pro.xworld.app.ui.main;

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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes8.dex */
public final class ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f39304a;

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
        public final /* synthetic */ Dialog f39305a;

        public d(Dialog dialog) {
            this.f39305a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39305a.dismiss();
        }
    }

    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39307b;

        public e(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39306a = function1;
            this.f39307b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39306a.invoke(Boolean.TRUE);
            this.f39307b.dismiss();
        }
    }

    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39309b;

        public f(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39308a = function1;
            this.f39309b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39308a.invoke(Boolean.FALSE);
            this.f39309b.dismiss();
        }
    }

    public static final class g implements DialogInterface.OnShowListener {
        public static final g INSTANCE = new g();

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
        }
    }

    public static final class h implements DialogInterface.OnDismissListener {
        public static final h INSTANCE = new h();

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
        }
    }

    public static final class i implements DialogInterface.OnCancelListener {
        public static final i INSTANCE = new i();

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
        }
    }

    public static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Dialog f39310a;

        public j(Dialog dialog) {
            this.f39310a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39310a.dismiss();
        }
    }

    public static final class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39312b;

        public k(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39311a = function1;
            this.f39312b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39311a.invoke(Boolean.TRUE);
            this.f39312b.dismiss();
        }
    }

    public static final class l implements DialogInterface.OnShowListener {
        public static final l INSTANCE = new l();

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
        }
    }

    public static final class m implements DialogInterface.OnDismissListener {
        public static final m INSTANCE = new m();

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
        }
    }

    public static final class n implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39313a;

        public n(Function1<? super Boolean, Unit> function1) {
            this.f39313a = function1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            this.f39313a.invoke(Boolean.FALSE);
        }
    }

    public static final class o implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39315b;

        public o(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39314a = function1;
            this.f39315b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39314a.invoke(Boolean.FALSE);
            this.f39315b.dismiss();
        }
    }

    public static final class p implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39317b;

        public p(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39316a = function1;
            this.f39317b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39316a.invoke(Boolean.FALSE);
            this.f39317b.dismiss();
        }
    }

    public static final class q implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f39319b;

        public q(Function1<? super Boolean, Unit> function1, Dialog dialog) {
            this.f39318a = function1;
            this.f39319b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f39318a.invoke(Boolean.TRUE);
            this.f39319b.dismiss();
        }
    }

    public ea(Activity activity) {
        this.f39304a = activity;
    }

    public static /* synthetic */ void show$default(ea eaVar, int i10, int i11, Function1 confirm, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (eaVar.getActivity() == null) {
            return;
        }
        cn.h0 h0VarInflate = cn.h0.inflate(LayoutInflater.from(eaVar.getActivity()));
        Intrinsics.checkNotNullExpressionValue(h0VarInflate, "inflate(...)");
        LinearLayout root = h0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(eaVar.getActivity());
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
            DisplayMetrics displayMetrics = eaVar.getActivity().getResources().getDisplayMetrics();
            window.setLayout(displayMetrics.widthPixels - ((int) TypedValue.applyDimension(1, 36.0f, displayMetrics)), -2);
        }
        h0VarInflate.tvTitle.setText(eaVar.getActivity().getResources().getString(R$string.permission_prompt));
        h0VarInflate.tvCancel.setVisibility(0);
        if (i11 == 1) {
            if (i10 < 1) {
                h0VarInflate.tvCancel.setText(eaVar.getActivity().getResources().getString(R$string.app_next_update));
                h0VarInflate.tvConfirm.setText(eaVar.getActivity().getResources().getString(R$string.sprite_obtain));
                h0VarInflate.tvSubTitle.setText(eaVar.getActivity().getResources().getString(R$string.sprite_obtain_title, eaVar.getActivity().getResources().getString(R$string.product_name)));
            } else {
                h0VarInflate.tvCancel.setText(eaVar.getActivity().getResources().getString(R$string.forge_sprite));
                h0VarInflate.tvConfirm.setText(eaVar.getActivity().getResources().getString(R$string.sprite_equip));
                h0VarInflate.tvSubTitle.setText(eaVar.getActivity().getResources().getString(R$string.sprite_equip_title, eaVar.getActivity().getResources().getString(R$string.product_name)));
            }
        }
        if (i11 == 2) {
            h0VarInflate.tvCancel.setText(eaVar.getActivity().getResources().getString(R$string.capture_playing_cancel));
            h0VarInflate.tvConfirm.setText(eaVar.getActivity().getResources().getString(R$string.capture_playing_sure));
            h0VarInflate.tvSubTitle.setText(eaVar.getActivity().getResources().getString(R$string.token_game_exit_room_tip));
        }
        dialog.show();
        h0VarInflate.ivClose.setOnClickListener(new d(dialog));
        h0VarInflate.tvConfirm.setOnClickListener(new e(confirm, dialog));
        h0VarInflate.tvCancel.setOnClickListener(new f(confirm, dialog));
    }

    public final Activity getActivity() {
        return this.f39304a;
    }

    public final void show(int i10, int i11, @NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        cn.h0 h0VarInflate = cn.h0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(h0VarInflate, "inflate(...)");
        LinearLayout root = h0VarInflate.getRoot();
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
        h0VarInflate.tvTitle.setText(getActivity().getResources().getString(R$string.permission_prompt));
        h0VarInflate.tvCancel.setVisibility(0);
        if (i11 == 1) {
            if (i10 < 1) {
                h0VarInflate.tvCancel.setText(getActivity().getResources().getString(R$string.app_next_update));
                h0VarInflate.tvConfirm.setText(getActivity().getResources().getString(R$string.sprite_obtain));
                h0VarInflate.tvSubTitle.setText(getActivity().getResources().getString(R$string.sprite_obtain_title, getActivity().getResources().getString(R$string.product_name)));
            } else {
                h0VarInflate.tvCancel.setText(getActivity().getResources().getString(R$string.forge_sprite));
                h0VarInflate.tvConfirm.setText(getActivity().getResources().getString(R$string.sprite_equip));
                h0VarInflate.tvSubTitle.setText(getActivity().getResources().getString(R$string.sprite_equip_title, getActivity().getResources().getString(R$string.product_name)));
            }
        }
        if (i11 == 2) {
            h0VarInflate.tvCancel.setText(getActivity().getResources().getString(R$string.capture_playing_cancel));
            h0VarInflate.tvConfirm.setText(getActivity().getResources().getString(R$string.capture_playing_sure));
            h0VarInflate.tvSubTitle.setText(getActivity().getResources().getString(R$string.token_game_exit_room_tip));
        }
        dialog.show();
        h0VarInflate.ivClose.setOnClickListener(new d(dialog));
        h0VarInflate.tvConfirm.setOnClickListener(new e(confirm, dialog));
        h0VarInflate.tvCancel.setOnClickListener(new f(confirm, dialog));
    }

    public final void show1(String str, @NotNull String subtitle, @NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        cn.h0 h0VarInflate = cn.h0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(h0VarInflate, "inflate(...)");
        LinearLayout root = h0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        dialog.setOnShowListener(g.INSTANCE);
        dialog.setOnDismissListener(h.INSTANCE);
        dialog.setOnCancelListener(i.INSTANCE);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
            window.setLayout(displayMetrics.widthPixels - ((int) TypedValue.applyDimension(1, 36.0f, displayMetrics)), -2);
        }
        h0VarInflate.tvTitle.setText(getActivity().getResources().getString(R$string.permission_prompt));
        h0VarInflate.tvCancel.setVisibility(8);
        if (str == null || str.length() == 0) {
            h0VarInflate.tvConfirm.setVisibility(8);
        } else {
            h0VarInflate.tvConfirm.setText(str);
        }
        h0VarInflate.tvSubTitle.setText(subtitle);
        dialog.show();
        h0VarInflate.ivClose.setOnClickListener(new j(dialog));
        h0VarInflate.tvConfirm.setOnClickListener(new k(confirm, dialog));
    }

    public final void show2(@NotNull String cancelText, @NotNull String confirmText, @NotNull String subtitle, @NotNull Function1<? super Boolean, Unit> confirm) {
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if (getActivity() == null) {
            return;
        }
        cn.h0 h0VarInflate = cn.h0.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNullExpressionValue(h0VarInflate, "inflate(...)");
        LinearLayout root = h0VarInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(root);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        dialog.setOnShowListener(l.INSTANCE);
        dialog.setOnDismissListener(m.INSTANCE);
        dialog.setOnCancelListener(new n(confirm));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
            window.setLayout(displayMetrics.widthPixels - ((int) TypedValue.applyDimension(1, 36.0f, displayMetrics)), -2);
        }
        h0VarInflate.tvTitle.setText(getActivity().getResources().getString(R$string.permission_prompt));
        h0VarInflate.tvCancel.setVisibility(0);
        h0VarInflate.tvSubTitle.setText(subtitle);
        h0VarInflate.tvConfirm.setText(confirmText);
        h0VarInflate.tvCancel.setText(cancelText);
        dialog.show();
        h0VarInflate.ivClose.setOnClickListener(new o(confirm, dialog));
        h0VarInflate.tvCancel.setOnClickListener(new p(confirm, dialog));
        h0VarInflate.tvConfirm.setOnClickListener(new q(confirm, dialog));
    }
}
