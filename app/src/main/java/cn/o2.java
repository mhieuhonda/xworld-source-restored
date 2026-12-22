package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class o2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f16853a;

    @NonNull
    public final ImageView ivCover;

    @NonNull
    public final ImageView ivLogo1;

    @NonNull
    public final ImageView ivLogo2;

    @NonNull
    public final ImageView ivLogo3;

    @NonNull
    public final ImageView ivLogo4;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvMore;

    @NonNull
    public final TextView tvTitle;

    public o2(CardView cardView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3) {
        this.f16853a = cardView;
        this.ivCover = imageView;
        this.ivLogo1 = imageView2;
        this.ivLogo2 = imageView3;
        this.ivLogo3 = imageView4;
        this.ivLogo4 = imageView5;
        this.tvContent = textView;
        this.tvMore = textView2;
        this.tvTitle = textView3;
    }

    @NonNull
    public static o2 bind(@NonNull View view) {
        int i10 = R$id.iv_cover;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_logo1;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.iv_logo2;
                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView3 != null) {
                    i10 = R$id.iv_logo3;
                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView4 != null) {
                        i10 = R$id.iv_logo4;
                        ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView5 != null) {
                            i10 = R$id.tv_content;
                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView != null) {
                                i10 = R$id.tv_more;
                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView2 != null) {
                                    i10 = R$id.tv_title;
                                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView3 != null) {
                                        return new o2((CardView) view, imageView, imageView2, imageView3, imageView4, imageView5, textView, textView2, textView3);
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
    public static o2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static o2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_offer_center, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public CardView getRoot() {
        return this.f16853a;
    }
}
