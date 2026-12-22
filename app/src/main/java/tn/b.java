package tn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.c3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c3 f46572b;

    public b(int i10) {
        this.f46571a = i10;
    }

    @Override // tn.a
    public int getAnchor() {
        return 2;
    }

    @Override // tn.a
    public int getFitPosition() {
        return 64;
    }

    public final int getMarginX() {
        return this.f46571a;
    }

    @Override // tn.a
    @NotNull
    public View getView(@NotNull LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        c3 c3VarInflate = c3.inflate(inflater);
        this.f46572b = c3VarInflate;
        if (c3VarInflate != null) {
            ViewGroup.LayoutParams layoutParams = c3VarInflate.ivIndicator.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.setMarginStart(this.f46571a);
            c3VarInflate.ivIndicator.setVisibility(0);
            c3VarInflate.ivIndicator.setLayoutParams(bVar);
        }
        c3 c3Var = this.f46572b;
        Intrinsics.checkNotNull(c3Var);
        ConstraintLayout root = c3Var.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // tn.a
    public int getXOffset() {
        return 0;
    }

    @Override // tn.a
    public int getYOffset() {
        return -5;
    }

    @Override // tn.a
    public void dismiss() {
    }
}
