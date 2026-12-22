package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class m2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16843a;

    @NonNull
    public final LinearLayout apps;

    @NonNull
    public final ImageView reward;

    @NonNull
    public final TextView tvAward;

    @NonNull
    public final TextView tvHour;

    @NonNull
    public final TextView tvHourSplit;

    @NonNull
    public final TextView tvMin;

    @NonNull
    public final TextView tvMinSplit;

    @NonNull
    public final TextView tvSec;

    public m2(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f16843a = constraintLayout;
        this.apps = linearLayout;
        this.reward = imageView;
        this.tvAward = textView;
        this.tvHour = textView2;
        this.tvHourSplit = textView3;
        this.tvMin = textView4;
        this.tvMinSplit = textView5;
        this.tvSec = textView6;
    }

    @NonNull
    public static m2 bind(@NonNull View view) {
        int i10 = R$id.apps;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.reward;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.tv_award;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.tv_hour;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        i10 = R$id.tv_hour_split;
                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView3 != null) {
                            i10 = R$id.tv_min;
                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView4 != null) {
                                i10 = R$id.tv_min_split;
                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView5 != null) {
                                    i10 = R$id.tv_sec;
                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView6 != null) {
                                        return new m2((ConstraintLayout) view, linearLayout, imageView, textView, textView2, textView3, textView4, textView5, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static m2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_daily_apps, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16843a;
    }
}
