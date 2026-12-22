package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.CampaignImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class y3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CampaignImpView f16905a;

    @NonNull
    public final CampaignImpView impview;

    @NonNull
    public final ImageView ivActivity;

    @NonNull
    public final ImageView ivActivityIcon;

    @NonNull
    public final LinearLayout llActivity;

    @NonNull
    public final TextView tvActivity;

    @NonNull
    public final TextView tvActivityTitle;

    public y3(CampaignImpView campaignImpView, CampaignImpView campaignImpView2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f16905a = campaignImpView;
        this.impview = campaignImpView2;
        this.ivActivity = imageView;
        this.ivActivityIcon = imageView2;
        this.llActivity = linearLayout;
        this.tvActivity = textView;
        this.tvActivityTitle = textView2;
    }

    @NonNull
    public static y3 bind(@NonNull View view) {
        CampaignImpView campaignImpView = (CampaignImpView) view;
        int i10 = R$id.iv_activity;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_activity_icon;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.ll_activity;
                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                if (linearLayout != null) {
                    i10 = R$id.tv_activity;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.tv_activity_title;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null) {
                            return new y3(campaignImpView, campaignImpView, imageView, imageView2, linearLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static y3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_web3_campaign, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public CampaignImpView getRoot() {
        return this.f16905a;
    }
}
