package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class h3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16819a;

    @NonNull
    public final ConstraintLayout clUser;

    @NonNull
    public final ImageView ivGo;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final ImageView ivJoinDiscord;

    @NonNull
    public final LinearLayout llArena;

    @NonNull
    public final LinearLayout llInvite;

    @NonNull
    public final RelativeLayout llJoinDiscord;

    @NonNull
    public final LinearLayout llPropStore;

    @NonNull
    public final ProgressBar pbLevel;

    @NonNull
    public final TextView tvAccountSetting;

    @NonNull
    public final TextView tvAchievement;

    @NonNull
    public final TextView tvAiAgent;

    @NonNull
    public final TextView tvBusinessCard;

    @NonNull
    public final TextView tvCampaign;

    @NonNull
    public final TextView tvCopyright;

    @NonNull
    public final TextView tvCreateAgent;

    @NonNull
    public final TextView tvFeedback;

    @NonNull
    public final TextView tvFollowFans;

    @NonNull
    public final TextView tvGiftCode;

    @NonNull
    public final TextView tvInviteCode;

    @NonNull
    public final TextView tvJoinDiscord;

    @NonNull
    public final TextView tvJoinFans;

    @NonNull
    public final TextView tvLevel;

    @NonNull
    public final TextView tvNickname;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final TextView tvSetUp;

    @NonNull
    public final TextView tvSignOut;

    @NonNull
    public final TextView tvStore;

    @NonNull
    public final TextView tvUid;

    @NonNull
    public final TextView tvVersion;

    public h3(LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout, LinearLayout linearLayout4, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21) {
        this.f16819a = linearLayout;
        this.clUser = constraintLayout;
        this.ivGo = imageView;
        this.ivIcon = imageView2;
        this.ivJoinDiscord = imageView3;
        this.llArena = linearLayout2;
        this.llInvite = linearLayout3;
        this.llJoinDiscord = relativeLayout;
        this.llPropStore = linearLayout4;
        this.pbLevel = progressBar;
        this.tvAccountSetting = textView;
        this.tvAchievement = textView2;
        this.tvAiAgent = textView3;
        this.tvBusinessCard = textView4;
        this.tvCampaign = textView5;
        this.tvCopyright = textView6;
        this.tvCreateAgent = textView7;
        this.tvFeedback = textView8;
        this.tvFollowFans = textView9;
        this.tvGiftCode = textView10;
        this.tvInviteCode = textView11;
        this.tvJoinDiscord = textView12;
        this.tvJoinFans = textView13;
        this.tvLevel = textView14;
        this.tvNickname = textView15;
        this.tvPrivacy = textView16;
        this.tvSetUp = textView17;
        this.tvSignOut = textView18;
        this.tvStore = textView19;
        this.tvUid = textView20;
        this.tvVersion = textView21;
    }

    @NonNull
    public static h3 bind(@NonNull View view) {
        int i10 = R$id.cl_user;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.iv_go;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.iv_icon;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.iv_join_discord;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.ll_arena;
                        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                        if (linearLayout != null) {
                            i10 = R$id.ll_invite;
                            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                            if (linearLayout2 != null) {
                                i10 = R$id.ll_join_discord;
                                RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                if (relativeLayout != null) {
                                    i10 = R$id.ll_prop_store;
                                    LinearLayout linearLayout3 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                    if (linearLayout3 != null) {
                                        i10 = R$id.pb_level;
                                        ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
                                        if (progressBar != null) {
                                            i10 = R$id.tv_account_setting;
                                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView != null) {
                                                i10 = R$id.tv_achievement;
                                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView2 != null) {
                                                    i10 = R$id.tv_ai_agent;
                                                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView3 != null) {
                                                        i10 = R$id.tv_business_card;
                                                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView4 != null) {
                                                            i10 = R$id.tv_campaign;
                                                            TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView5 != null) {
                                                                i10 = R$id.tv_copyright;
                                                                TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView6 != null) {
                                                                    i10 = R$id.tv_create_agent;
                                                                    TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView7 != null) {
                                                                        i10 = R$id.tv_feedback;
                                                                        TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView8 != null) {
                                                                            i10 = R$id.tv_follow_fans;
                                                                            TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView9 != null) {
                                                                                i10 = R$id.tv_gift_code;
                                                                                TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView10 != null) {
                                                                                    i10 = R$id.tv_invite_code;
                                                                                    TextView textView11 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView11 != null) {
                                                                                        i10 = R$id.tv_join_discord;
                                                                                        TextView textView12 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView12 != null) {
                                                                                            i10 = R$id.tv_join_fans;
                                                                                            TextView textView13 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                            if (textView13 != null) {
                                                                                                i10 = R$id.tv_level;
                                                                                                TextView textView14 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                if (textView14 != null) {
                                                                                                    i10 = R$id.tv_nickname;
                                                                                                    TextView textView15 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                    if (textView15 != null) {
                                                                                                        i10 = R$id.tv_privacy;
                                                                                                        TextView textView16 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                        if (textView16 != null) {
                                                                                                            i10 = R$id.tv_set_up;
                                                                                                            TextView textView17 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                            if (textView17 != null) {
                                                                                                                i10 = R$id.tv_sign_out;
                                                                                                                TextView textView18 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                if (textView18 != null) {
                                                                                                                    i10 = R$id.tv_store;
                                                                                                                    TextView textView19 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                    if (textView19 != null) {
                                                                                                                        i10 = R$id.tv_uid;
                                                                                                                        TextView textView20 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                        if (textView20 != null) {
                                                                                                                            i10 = R$id.tv_version;
                                                                                                                            TextView textView21 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                            if (textView21 != null) {
                                                                                                                                return new h3((LinearLayout) view, constraintLayout, imageView, imageView2, imageView3, linearLayout, linearLayout2, relativeLayout, linearLayout3, progressBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static h3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_main_drawer, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16819a;
    }
}
