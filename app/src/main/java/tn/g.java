package tn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.e3;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.net.bean.Currency;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e3 f46577b;

    public g(int i10) {
        this.f46576a = i10;
    }

    @Override // tn.a
    public int getAnchor() {
        return 4;
    }

    @Override // tn.a
    public int getFitPosition() {
        return 64;
    }

    public final int getMarginX() {
        return this.f46576a;
    }

    @Override // tn.a
    @NotNull
    public View getView(@NotNull LayoutInflater inflater) {
        String code;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        e3 e3VarInflate = e3.inflate(inflater);
        this.f46577b = e3VarInflate;
        if (e3VarInflate != null) {
            ViewGroup.LayoutParams layoutParams = e3VarInflate.ivIndicator.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.setMarginStart(this.f46576a);
            e3VarInflate.ivIndicator.setVisibility(0);
            e3VarInflate.ivIndicator.setLayoutParams(bVar);
            Currency currency = (Currency) v2.INSTANCE.getNormalInstance().getObject(v2.CURRENCY_UNIT, Currency.class);
            if (currency == null || (code = currency.getCode()) == null) {
                code = "VND";
            }
            TextView textView = e3VarInflate.tvWithdrawTip;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = e3VarInflate.getRoot().getContext().getResources().getString(R$string.withdraw_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{code, e3VarInflate.getRoot().getContext().getResources().getString(R$string.product_name)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        e3 e3Var = this.f46577b;
        Intrinsics.checkNotNull(e3Var);
        ConstraintLayout root = e3Var.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // tn.a
    public int getXOffset() {
        return 0;
    }

    @Override // tn.a
    public int getYOffset() {
        return -12;
    }

    @Override // tn.a
    public void dismiss() {
    }
}
