package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16856a;

    @NonNull
    public final ConstraintLayout clContainer;

    @NonNull
    public final CardView cvSprite;

    @NonNull
    public final FrameLayout flBg;

    @NonNull
    public final FrameLayout flBox1;

    @NonNull
    public final FrameLayout flBox2;

    @NonNull
    public final FrameLayout flBox3;

    @NonNull
    public final FrameLayout flBox4;

    @NonNull
    public final FrameLayout flId;

    @NonNull
    public final FrameLayout flMarket;

    @NonNull
    public final FrameLayout flMySprite;

    @NonNull
    public final FrameLayout flSprite;

    @NonNull
    public final FrameLayout flUpgrade;

    @NonNull
    public final ImageView ivBg;

    @NonNull
    public final ImageView ivBox1;

    @NonNull
    public final ImageView ivBox1Lock;

    @NonNull
    public final ImageView ivBox2;

    @NonNull
    public final ImageView ivBox2Lock;

    @NonNull
    public final ImageView ivBox3;

    @NonNull
    public final ImageView ivBox3Lock;

    @NonNull
    public final ImageView ivBox4;

    @NonNull
    public final ImageView ivBox4Lock;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView ivPet;

    @NonNull
    public final ImageView ivPetBase;

    @NonNull
    public final ImageView ivPetBg;

    @NonNull
    public final ImageView ivSprite;

    @NonNull
    public final ImageView ivSpriteBg;

    @NonNull
    public final ConstraintLayout llForge;

    @NonNull
    public final LinearLayout llTask;

    @NonNull
    public final TextView tvBox1Lock;

    @NonNull
    public final TextView tvBox2Lock;

    @NonNull
    public final TextView tvBox3Lock;

    @NonNull
    public final TextView tvBox4Lock;

    @NonNull
    public final TextView tvForge;

    @NonNull
    public final TextView tvGameMore;

    @NonNull
    public final TextView tvGameName;

    @NonNull
    public final TextView tvId;

    @NonNull
    public final TextView tvPetAcc;

    @NonNull
    public final TextView tvPetTip;

    @NonNull
    public final TextView tvSpriteLevel;

    @NonNull
    public final TextView tvUpgrade;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f16857v;

    @NonNull
    public final View vBox1Red;

    @NonNull
    public final View vBox2Red;

    @NonNull
    public final View vBox3Red;

    @NonNull
    public final View vBox4Red;

    @NonNull
    public final View vPetBg;

    @NonNull
    public final View vPetRed;

    @NonNull
    public final View view;

    @NonNull
    public final View view1;

    @NonNull
    public final View viewClick;

    public p0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CardView cardView, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, FrameLayout frameLayout6, FrameLayout frameLayout7, FrameLayout frameLayout8, FrameLayout frameLayout9, FrameLayout frameLayout10, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11, ImageView imageView12, ImageView imageView13, ImageView imageView14, ImageView imageView15, ConstraintLayout constraintLayout3, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10) {
        this.f16856a = constraintLayout;
        this.clContainer = constraintLayout2;
        this.cvSprite = cardView;
        this.flBg = frameLayout;
        this.flBox1 = frameLayout2;
        this.flBox2 = frameLayout3;
        this.flBox3 = frameLayout4;
        this.flBox4 = frameLayout5;
        this.flId = frameLayout6;
        this.flMarket = frameLayout7;
        this.flMySprite = frameLayout8;
        this.flSprite = frameLayout9;
        this.flUpgrade = frameLayout10;
        this.ivBg = imageView;
        this.ivBox1 = imageView2;
        this.ivBox1Lock = imageView3;
        this.ivBox2 = imageView4;
        this.ivBox2Lock = imageView5;
        this.ivBox3 = imageView6;
        this.ivBox3Lock = imageView7;
        this.ivBox4 = imageView8;
        this.ivBox4Lock = imageView9;
        this.ivClose = imageView10;
        this.ivPet = imageView11;
        this.ivPetBase = imageView12;
        this.ivPetBg = imageView13;
        this.ivSprite = imageView14;
        this.ivSpriteBg = imageView15;
        this.llForge = constraintLayout3;
        this.llTask = linearLayout;
        this.tvBox1Lock = textView;
        this.tvBox2Lock = textView2;
        this.tvBox3Lock = textView3;
        this.tvBox4Lock = textView4;
        this.tvForge = textView5;
        this.tvGameMore = textView6;
        this.tvGameName = textView7;
        this.tvId = textView8;
        this.tvPetAcc = textView9;
        this.tvPetTip = textView10;
        this.tvSpriteLevel = textView11;
        this.tvUpgrade = textView12;
        this.f16857v = view;
        this.vBox1Red = view2;
        this.vBox2Red = view3;
        this.vBox3Red = view4;
        this.vBox4Red = view5;
        this.vPetBg = view6;
        this.vPetRed = view7;
        this.view = view8;
        this.view1 = view9;
        this.viewClick = view10;
    }

    @NonNull
    public static p0 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        View viewFindChildViewById8;
        View viewFindChildViewById9;
        View viewFindChildViewById10;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.cv_sprite;
        CardView cardView = (CardView) i6.b.findChildViewById(view, i10);
        if (cardView != null) {
            i10 = R$id.fl_bg;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                i10 = R$id.fl_box1;
                FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout2 != null) {
                    i10 = R$id.fl_box2;
                    FrameLayout frameLayout3 = (FrameLayout) i6.b.findChildViewById(view, i10);
                    if (frameLayout3 != null) {
                        i10 = R$id.fl_box3;
                        FrameLayout frameLayout4 = (FrameLayout) i6.b.findChildViewById(view, i10);
                        if (frameLayout4 != null) {
                            i10 = R$id.fl_box4;
                            FrameLayout frameLayout5 = (FrameLayout) i6.b.findChildViewById(view, i10);
                            if (frameLayout5 != null) {
                                i10 = R$id.fl_id;
                                FrameLayout frameLayout6 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                if (frameLayout6 != null) {
                                    i10 = R$id.fl_market;
                                    FrameLayout frameLayout7 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                    if (frameLayout7 != null) {
                                        i10 = R$id.fl_my_sprite;
                                        FrameLayout frameLayout8 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                        if (frameLayout8 != null) {
                                            i10 = R$id.fl_sprite;
                                            FrameLayout frameLayout9 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                            if (frameLayout9 != null) {
                                                i10 = R$id.fl_upgrade;
                                                FrameLayout frameLayout10 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                                if (frameLayout10 != null) {
                                                    i10 = R$id.iv_bg;
                                                    ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                                                    if (imageView != null) {
                                                        i10 = R$id.iv_box1;
                                                        ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                                        if (imageView2 != null) {
                                                            i10 = R$id.iv_box1_lock;
                                                            ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                                            if (imageView3 != null) {
                                                                i10 = R$id.iv_box2;
                                                                ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                if (imageView4 != null) {
                                                                    i10 = R$id.iv_box2_lock;
                                                                    ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                    if (imageView5 != null) {
                                                                        i10 = R$id.iv_box3;
                                                                        ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                        if (imageView6 != null) {
                                                                            i10 = R$id.iv_box3_lock;
                                                                            ImageView imageView7 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                            if (imageView7 != null) {
                                                                                i10 = R$id.iv_box4;
                                                                                ImageView imageView8 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                if (imageView8 != null) {
                                                                                    i10 = R$id.iv_box4_lock;
                                                                                    ImageView imageView9 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                    if (imageView9 != null) {
                                                                                        i10 = R$id.iv_close;
                                                                                        ImageView imageView10 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                        if (imageView10 != null) {
                                                                                            i10 = R$id.iv_pet;
                                                                                            ImageView imageView11 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                            if (imageView11 != null) {
                                                                                                i10 = R$id.iv_pet_base;
                                                                                                ImageView imageView12 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                                if (imageView12 != null) {
                                                                                                    i10 = R$id.iv_pet_bg;
                                                                                                    ImageView imageView13 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                                    if (imageView13 != null) {
                                                                                                        i10 = R$id.iv_sprite;
                                                                                                        ImageView imageView14 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                                        if (imageView14 != null) {
                                                                                                            i10 = R$id.iv_sprite_bg;
                                                                                                            ImageView imageView15 = (ImageView) i6.b.findChildViewById(view, i10);
                                                                                                            if (imageView15 != null) {
                                                                                                                i10 = R$id.ll_forge;
                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                                                                                                                if (constraintLayout2 != null) {
                                                                                                                    i10 = R$id.ll_task;
                                                                                                                    LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                                                                                    if (linearLayout != null) {
                                                                                                                        i10 = R$id.tv_box1_lock;
                                                                                                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                        if (textView != null) {
                                                                                                                            i10 = R$id.tv_box2_lock;
                                                                                                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                            if (textView2 != null) {
                                                                                                                                i10 = R$id.tv_box3_lock;
                                                                                                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                if (textView3 != null) {
                                                                                                                                    i10 = R$id.tv_box4_lock;
                                                                                                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                    if (textView4 != null) {
                                                                                                                                        i10 = R$id.tv_forge;
                                                                                                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                        if (textView5 != null) {
                                                                                                                                            i10 = R$id.tv_game_more;
                                                                                                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                            if (textView6 != null) {
                                                                                                                                                i10 = R$id.tv_game_name;
                                                                                                                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                if (textView7 != null) {
                                                                                                                                                    i10 = R$id.tv_id;
                                                                                                                                                    TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                        i10 = R$id.tv_pet_acc;
                                                                                                                                                        TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                            i10 = R$id.tv_pet_tip;
                                                                                                                                                            TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                i10 = R$id.tv_sprite_level;
                                                                                                                                                                TextView textView11 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                    i10 = R$id.tv_upgrade;
                                                                                                                                                                    TextView textView12 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                                                                                    if (textView12 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.f37844v))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.v_box1_red))) != null && (viewFindChildViewById3 = i6.b.findChildViewById(view, (i10 = R$id.v_box2_red))) != null && (viewFindChildViewById4 = i6.b.findChildViewById(view, (i10 = R$id.v_box3_red))) != null && (viewFindChildViewById5 = i6.b.findChildViewById(view, (i10 = R$id.v_box4_red))) != null && (viewFindChildViewById6 = i6.b.findChildViewById(view, (i10 = R$id.v_pet_bg))) != null && (viewFindChildViewById7 = i6.b.findChildViewById(view, (i10 = R$id.v_pet_red))) != null && (viewFindChildViewById8 = i6.b.findChildViewById(view, (i10 = R$id.view))) != null && (viewFindChildViewById9 = i6.b.findChildViewById(view, (i10 = R$id.view1))) != null && (viewFindChildViewById10 = i6.b.findChildViewById(view, (i10 = R$id.view_click))) != null) {
                                                                                                                                                                        return new p0(constraintLayout, constraintLayout, cardView, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, frameLayout6, frameLayout7, frameLayout8, frameLayout9, frameLayout10, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10, imageView11, imageView12, imageView13, imageView14, imageView15, constraintLayout2, linearLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6, viewFindChildViewById7, viewFindChildViewById8, viewFindChildViewById9, viewFindChildViewById10);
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
    public static p0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static p0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_sprite_panel, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16856a;
    }
}
