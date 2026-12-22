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
public final class i implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16820a;

    @NonNull
    public final ConstraintLayout clPrivacy;

    @NonNull
    public final LinearLayout game;

    @NonNull
    public final ImageView gameCheck;

    @NonNull
    public final TextView gameDesc;

    @NonNull
    public final ImageView gameIcon;

    @NonNull
    public final TextView gameTitle;

    @NonNull
    public final TextView submit;

    @NonNull
    public final TextView subtitle;

    @NonNull
    public final TextView title;

    @NonNull
    public final LinearLayout web3;

    @NonNull
    public final ImageView web3Check;

    @NonNull
    public final TextView web3Desc;

    @NonNull
    public final ImageView web3Icon;

    @NonNull
    public final TextView web3Title;

    public i(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, LinearLayout linearLayout2, ImageView imageView3, TextView textView6, ImageView imageView4, TextView textView7) {
        this.f16820a = constraintLayout;
        this.clPrivacy = constraintLayout2;
        this.game = linearLayout;
        this.gameCheck = imageView;
        this.gameDesc = textView;
        this.gameIcon = imageView2;
        this.gameTitle = textView2;
        this.submit = textView3;
        this.subtitle = textView4;
        this.title = textView5;
        this.web3 = linearLayout2;
        this.web3Check = imageView3;
        this.web3Desc = textView6;
        this.web3Icon = imageView4;
        this.web3Title = textView7;
    }

    @NonNull
    public static i bind(@NonNull View view) {
        int i10 = R$id.cl_privacy;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.game;
            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout != null) {
                i10 = R$id.game_check;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.game_desc;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.game_icon;
                        ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView2 != null) {
                            i10 = R$id.game_title;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.submit;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    i10 = R$id.subtitle;
                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView4 != null) {
                                        i10 = R$id.title;
                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView5 != null) {
                                            i10 = R$id.web3;
                                            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                            if (linearLayout2 != null) {
                                                i10 = R$id.web3_check;
                                                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                                if (imageView3 != null) {
                                                    i10 = R$id.web3_desc;
                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView6 != null) {
                                                        i10 = R$id.web3_icon;
                                                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                                        if (imageView4 != null) {
                                                            i10 = R$id.web3_title;
                                                            TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView7 != null) {
                                                                return new i((ConstraintLayout) view, constraintLayout, linearLayout, imageView, textView, imageView2, textView2, textView3, textView4, textView5, linearLayout2, imageView3, textView6, imageView4, textView7);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static i inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static i inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_interest_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16820a;
    }
}
