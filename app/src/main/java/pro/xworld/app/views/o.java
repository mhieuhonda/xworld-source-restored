package pro.xworld.app.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.z2;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$font;
import pro.xworld.app.R$id;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.R$string;
import pro.xworld.app.net.bean.AiAgent;
import pro.xworld.app.net.bean.LatestPower;
import pro.xworld.app.net.bean.TokenData;
import pro.xworld.app.notify.SAUtils;
import pro.xworld.app.utils.ClickWebPageHandler;
import pro.xworld.app.utils.SpanUtil;
import pro.xworld.app.views.AiAgentBanner;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f42298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiAgentBanner.a f42299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Typeface f42300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f42303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f42304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f42305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnimatorSet f42307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f42308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PropertyValuesHolder f42309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PropertyValuesHolder f42310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final PropertyValuesHolder f42311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final PropertyValuesHolder f42312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f42313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f42314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f42315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f42316s;

    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            o oVar = o.this;
            oVar.g(oVar.f42306i);
        }
    }

    public o(@NotNull Context context, @NotNull List<TokenData> banners, @NotNull AiAgentBanner.a handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(banners, "banners");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f42298a = banners;
        this.f42299b = handler;
        this.f42300c = v4.h.getFont(context, R$font.inter_regular);
        int iD = d(this, context, 0.0f, 2, null);
        this.f42301d = iD;
        String string = context.getString(R$string.join);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f42302e = string;
        this.f42303f = new ArrayList();
        this.f42304g = new ArrayList();
        this.f42305h = new ArrayList();
        this.f42308k = iD * 9.0f;
        this.f42309l = PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f);
        this.f42310m = PropertyValuesHolder.ofFloat("translationY", 0.0f, this.f42308k);
        this.f42311n = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        this.f42312o = PropertyValuesHolder.ofFloat("translationY", this.f42308k, 0.0f);
        this.f42313p = iD;
        this.f42314q = iD * 3;
        this.f42315r = iD * 5.0f;
        this.f42316s = (int) (iD * 1.5f);
        int size = banners.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f42303f.add(null);
            this.f42304g.add(null);
            this.f42305h.add(0);
        }
    }

    public static /* synthetic */ int d(o oVar, Context context, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 2.0f;
        }
        return oVar.c(context, f10);
    }

    public static final void e(o oVar, int i10, View view) {
        Integer aiAgentId;
        AiAgent tokenInfo = ((TokenData) oVar.f42298a.get(i10)).getTokenInfo();
        if (tokenInfo == null || (aiAgentId = tokenInfo.getAiAgentId()) == null) {
            return;
        }
        int iIntValue = aiAgentId.intValue();
        ClickWebPageHandler clickWebPageHandler = ClickWebPageHandler.INSTANCE;
        ClickWebPageHandler.showWebView$default(clickWebPageHandler, view.getContext(), clickWebPageHandler.getAgentDetailPath("v2_home_page", iIntValue), false, 4, null);
        SAUtils.INSTANCE.reportClick("v2_home_page", "ai_agent", String.valueOf(iIntValue));
    }

    public final TextView b(Context context, String str, boolean z10) {
        TextView textView = new TextView(context);
        textView.setText(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (!z10) {
            layoutParams.leftMargin = this.f42316s;
        }
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(Color.parseColor("#59FFFFFF"));
        textView.setTextSize(0, this.f42315r);
        int i10 = this.f42314q;
        int i11 = this.f42313p;
        textView.setPadding(i10, i11, i10, i11);
        textView.setBackgroundResource(R$drawable.bg_agent_tag);
        try {
            textView.setTypeface(this.f42300c);
            return textView;
        } catch (Exception e10) {
            e10.printStackTrace();
            return textView;
        }
    }

    public final int c(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public final void clear() {
        stopAnimator();
        this.f42303f.clear();
        this.f42304g.clear();
        this.f42305h.clear();
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NotNull ViewGroup container, int i10, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView((View) this.f42303f.get(i10));
    }

    public final void f(LatestPower latestPower, ImageView imageView, TextView textView) {
        if (latestPower == null) {
            return;
        }
        String headUrl = latestPower.getHeadUrl();
        if (headUrl != null) {
            Glide.with(imageView.getContext()).asDrawable().load(headUrl).error(R$mipmap.ic_default_avatar).transform(new CircleCrop()).into(imageView);
        }
        String username = latestPower.getUsername();
        if (username == null) {
            username = "";
        }
        if (username.length() >= 5) {
            StringBuilder sb2 = new StringBuilder();
            String strSubstring = username.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            sb2.append(" *** ");
            String strSubstring2 = username.substring(username.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            username = sb2.toString();
        }
        String string = textView.getContext().getString(R$string.join_to_mining, username, this.f42302e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        SpanUtil.create(sb3).append(this.f42302e).setTextColor(Color.parseColor("#FF1F8EFE")).setTextSize(12).setTextStyle(Typeface.DEFAULT_BOLD).into(textView);
        textView.setHighlightColor(Color.parseColor("#00000000"));
    }

    public final void g(int i10) {
        AiAgent tokenInfo;
        List<LatestPower> latestPowers;
        int size;
        View view = (View) this.f42303f.get(i10);
        if (view == null || (tokenInfo = ((TokenData) this.f42298a.get(i10)).getTokenInfo()) == null || (latestPowers = tokenInfo.getLatestPowers()) == null || (size = latestPowers.size()) == 0) {
            return;
        }
        int iIntValue = ((Number) this.f42305h.get(i10)).intValue() + 1;
        if (iIntValue >= size) {
            iIntValue = 0;
        }
        this.f42305h.set(i10, Integer.valueOf(iIntValue));
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_icon);
        TextView textView = (TextView) view.findViewById(R$id.tv_des);
        LatestPower latestPower = latestPowers.get(iIntValue);
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNull(textView);
        f(latestPower, imageView, textView);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f42298a.size();
    }

    @Override // androidx.viewpager.widget.a
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, final int i10) {
        LatestPower latestPower;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = (View) this.f42303f.get(i10);
        if (view == null) {
            z2 z2VarInflate = z2.inflate(LayoutInflater.from(container.getContext()));
            Intrinsics.checkNotNullExpressionValue(z2VarInflate, "inflate(...)");
            ConstraintLayout root = z2VarInflate.getRoot();
            this.f42303f.set(i10, root);
            this.f42304g.set(i10, z2VarInflate.flFlipper);
            this.f42305h.set(i10, 0);
            z2VarInflate.llTag.removeAllViews();
            AiAgent tokenInfo = ((TokenData) this.f42298a.get(i10)).getTokenInfo();
            if (tokenInfo != null) {
                z2VarInflate.tvAgentTitle.setText(tokenInfo.getName());
                String symbol = tokenInfo.getSymbol();
                if (symbol == null || symbol.length() == 0) {
                    z2VarInflate.vDot.setVisibility(8);
                    z2VarInflate.tvSymbol.setVisibility(8);
                } else {
                    z2VarInflate.tvSymbol.setText(tokenInfo.getSymbol());
                    z2VarInflate.vDot.setVisibility(0);
                    z2VarInflate.tvSymbol.setVisibility(0);
                }
                z2VarInflate.tvDollar.setText(tokenInfo.getCurrentPrice());
                z2VarInflate.tvPercent.setText(tokenInfo.getCurrentPercent());
                if (tokenInfo.getUp()) {
                    z2VarInflate.ivPercent.setImageResource(R$mipmap.ic_agent_up);
                    z2VarInflate.tvPercent.setTextColor(Color.parseColor("#43C760"));
                } else {
                    z2VarInflate.ivPercent.setImageResource(R$mipmap.ic_agent_down);
                    z2VarInflate.tvPercent.setTextColor(Color.parseColor("#FF4A36"));
                }
                Glide.with(container.getContext()).asBitmap().load(tokenInfo.getBackgroundImg()).into(z2VarInflate.ivAgent);
                List<String> tags = tokenInfo.getTags();
                if (tags != null) {
                    int iCoerceAtMost = kotlin.ranges.f.coerceAtMost(3, tags.size());
                    int i11 = 0;
                    while (i11 < iCoerceAtMost) {
                        LinearLayout linearLayout = z2VarInflate.llTag;
                        Context context = container.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        linearLayout.addView(b(context, tags.get(i11), i11 == 0));
                        i11++;
                    }
                }
                List<LatestPower> latestPowers = tokenInfo.getLatestPowers();
                if (latestPowers != null && (latestPower = latestPowers.get(0)) != null) {
                    ImageView ivIcon = z2VarInflate.ivIcon;
                    Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
                    TextView tvDes = z2VarInflate.tvDes;
                    Intrinsics.checkNotNullExpressionValue(tvDes, "tvDes");
                    f(latestPower, ivIcon, tvDes);
                }
            }
            root.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    o.e(this.f42295a, i10, view2);
                }
            });
            view = root;
        }
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    public final void startAnimator(int i10) {
        this.f42306i = i10;
        stopAnimator();
        this.f42299b.sendEmptyMessageDelayed(2, 2000L);
    }

    public final void stopAnimator() {
        AnimatorSet animatorSet = this.f42307j;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f42307j = null;
        this.f42299b.removeMessages(2);
    }

    public final void updateAnimator() {
        List<LatestPower> latestPowers;
        stopAnimator();
        FrameLayout frameLayout = (FrameLayout) this.f42304g.get(this.f42306i);
        if (frameLayout == null) {
            return;
        }
        AiAgent tokenInfo = ((TokenData) this.f42298a.get(this.f42306i)).getTokenInfo();
        if (((tokenInfo == null || (latestPowers = tokenInfo.getLatestPowers()) == null) ? 0 : latestPowers.size()) <= 1) {
            return;
        }
        this.f42299b.sendEmptyMessageDelayed(2, 2400L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(frameLayout, this.f42309l, this.f42310m);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.addListener(new a());
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(frameLayout, this.f42311n, this.f42312o);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder2.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfPropertyValuesHolder).before(objectAnimatorOfPropertyValuesHolder2);
        animatorSet.start();
        this.f42307j = animatorSet;
    }
}
