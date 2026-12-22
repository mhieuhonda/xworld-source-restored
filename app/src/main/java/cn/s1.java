package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class s1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16873a;

    @NonNull
    public final FrameLayout fragmentContainer;

    @NonNull
    public final RadioButton rbExpress;

    @NonNull
    public final RadioButton rbHot;

    @NonNull
    public final RadioButton rbNewbie;

    @NonNull
    public final LinearLayout recyclerView;

    public s1(LinearLayout linearLayout, FrameLayout frameLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, LinearLayout linearLayout2) {
        this.f16873a = linearLayout;
        this.fragmentContainer = frameLayout;
        this.rbExpress = radioButton;
        this.rbHot = radioButton2;
        this.rbNewbie = radioButton3;
        this.recyclerView = linearLayout2;
    }

    @NonNull
    public static s1 bind(@NonNull View view) {
        int i10 = R$id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
        if (frameLayout != null) {
            i10 = R$id.rb_express;
            RadioButton radioButton = (RadioButton) i6.b.findChildViewById(view, i10);
            if (radioButton != null) {
                i10 = R$id.rb_hot;
                RadioButton radioButton2 = (RadioButton) i6.b.findChildViewById(view, i10);
                if (radioButton2 != null) {
                    i10 = R$id.rb_newbie;
                    RadioButton radioButton3 = (RadioButton) i6.b.findChildViewById(view, i10);
                    if (radioButton3 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new s1(linearLayout, frameLayout, radioButton, radioButton2, radioButton3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static s1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_web3, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16873a;
    }
}
