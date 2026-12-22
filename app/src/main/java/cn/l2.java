package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.AutoPollRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class l2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f16838a;

    @NonNull
    public final AutoPollRecyclerView aprv1;

    @NonNull
    public final AutoPollRecyclerView aprv2;

    @NonNull
    public final AutoPollRecyclerView aprv3;

    @NonNull
    public final AutoPollRecyclerView aprv4;

    @NonNull
    public final CardView cvContainer;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvMore;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View vClick;

    public l2(CardView cardView, AutoPollRecyclerView autoPollRecyclerView, AutoPollRecyclerView autoPollRecyclerView2, AutoPollRecyclerView autoPollRecyclerView3, AutoPollRecyclerView autoPollRecyclerView4, CardView cardView2, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f16838a = cardView;
        this.aprv1 = autoPollRecyclerView;
        this.aprv2 = autoPollRecyclerView2;
        this.aprv3 = autoPollRecyclerView3;
        this.aprv4 = autoPollRecyclerView4;
        this.cvContainer = cardView2;
        this.tvContent = textView;
        this.tvMore = textView2;
        this.tvTitle = textView3;
        this.vClick = view;
    }

    @NonNull
    public static l2 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.aprv1;
        AutoPollRecyclerView autoPollRecyclerView = (AutoPollRecyclerView) i6.b.findChildViewById(view, i10);
        if (autoPollRecyclerView != null) {
            i10 = R$id.aprv2;
            AutoPollRecyclerView autoPollRecyclerView2 = (AutoPollRecyclerView) i6.b.findChildViewById(view, i10);
            if (autoPollRecyclerView2 != null) {
                i10 = R$id.aprv3;
                AutoPollRecyclerView autoPollRecyclerView3 = (AutoPollRecyclerView) i6.b.findChildViewById(view, i10);
                if (autoPollRecyclerView3 != null) {
                    i10 = R$id.aprv4;
                    AutoPollRecyclerView autoPollRecyclerView4 = (AutoPollRecyclerView) i6.b.findChildViewById(view, i10);
                    if (autoPollRecyclerView4 != null) {
                        CardView cardView = (CardView) view;
                        i10 = R$id.tv_content;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_more;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_title;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_click))) != null) {
                                    return new l2(cardView, autoPollRecyclerView, autoPollRecyclerView2, autoPollRecyclerView3, autoPollRecyclerView4, cardView, textView, textView2, textView3, viewFindChildViewById);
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
    public static l2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static l2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_airdrop1, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public CardView getRoot() {
        return this.f16838a;
    }
}
