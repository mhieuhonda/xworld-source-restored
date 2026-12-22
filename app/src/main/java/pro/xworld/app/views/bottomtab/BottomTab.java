package pro.xworld.app.views.bottomtab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import cn.a3;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.b;
import pro.xworld.app.utils.g0;
import pro.xworld.app.views.bottomtab.BottomTab;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0019\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001e\u0010\u001cJ!\u0010!\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010\u000eJ!\u0010'\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u0006¢\u0006\u0004\b'\u0010\"J\u0017\u0010(\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b(\u0010$J!\u0010!\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u00192\b\u0010*\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b!\u0010+J\r\u0010,\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\n¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0000¢\u0006\u0004\b4\u0010-J\u001f\u00106\u001a\u00020\u00002\b\b\u0002\u00105\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\u00002\b\b\u0001\u00108\u001a\u00020\u00062\b\b\u0001\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\"J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010\u0012J\u0017\u0010?\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010\u000eJ\u0017\u0010A\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010\u000eJ\u0019\u0010G\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bI\u0010HJ\u0015\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\n¢\u0006\u0004\bK\u0010\u000eJ\u0015\u0010L\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\bL\u0010\u000eR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010VR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010YR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010TR\u0018\u0010`\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010TR\u0014\u0010b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010YR\u0016\u0010e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bf\u0010YR\u0016\u0010i\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010dR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010v\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010dR\u0018\u0010x\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010TR\u0018\u0010z\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010VR\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010dR\u0018\u0010}\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010VR\u0016\u0010\u007f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b~\u0010YR,\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u0088\u0001\u001a\u00020\u00062\u0007\u0010\u0084\u0001\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0005\b\u0087\u0001\u0010B¨\u0006\u0089\u0001"}, d2 = {"Lpro/xworld/app/views/bottomtab/BottomTab;", "Lpro/xworld/app/views/bottomtab/BaseTabItem;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "checked", "", "setTipBg", "(Z)V", "useNormal", "g", "d", "()V", "isOnResume", "f", "", "value", "b", "(F)I", "", "identifier", "setTabIdentifier", "(Ljava/lang/String;)Lpro/xworld/app/views/bottomtab/BottomTab;", "title", "setTabTitle", "res", "checkedRes", "setTabImage", "(II)Lpro/xworld/app/views/bottomtab/BottomTab;", "setTabImageTripe", "(I)Lpro/xworld/app/views/bottomtab/BottomTab;", "useTripe", "updateTabImageTripe", "setTabIcon", "setTabUpdate", "glideRes", "glideCheckedRes", "(Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/views/bottomtab/BottomTab;", "notifyTabImage", "()Lpro/xworld/app/views/bottomtab/BottomTab;", "update", "updateTabImage", "(Z)Lpro/xworld/app/views/bottomtab/BottomTab;", "tip", "notifyTabTip", "(Ljava/lang/String;Z)Lpro/xworld/app/views/bottomtab/BottomTab;", "setTabTip", TJAdUnitConstants.String.BEACON_SHOW_PATH, "notifyTabBadge", "(ZZ)Lpro/xworld/app/views/bottomtab/BottomTab;", "color", "checkedColor", "setTabTextColor", "Landroid/view/View;", "getTabIcon", "()Landroid/view/View;", "clearAnimator", "setChecked", "number", "setMessageNumber", "(I)V", "hasMessage", "setHasMessage", "Landroid/graphics/drawable/Drawable;", "drawable", "setDefaultDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setSelectedDrawable", "checkLogin", "setCheckLogin", "startTabBadgeAnimator", "Lcn/a3;", "Lcn/a3;", "binding", "Lcom/bumptech/glide/RequestManager;", "c", "Lcom/bumptech/glide/RequestManager;", "requestManager", "Ljava/lang/String;", "e", "Landroid/graphics/drawable/Drawable;", "defaultDrawable", "checkedDrawable", "I", "defaultTextColor", "h", "checkedTextColor", "i", "glideDefault", "j", "glideChecked", "k", "padding", "l", "Z", "isUseUrl", "m", "defaultRes", "n", "isChecked", "o", "Landroid/animation/ValueAnimator;", "p", "Landroid/animation/ValueAnimator;", "valueAnimator", "Landroid/animation/ObjectAnimator;", "q", "Landroid/animation/ObjectAnimator;", "objectAnimator", "r", "objectAnimator1", "s", "isTipVisible", "t", "currentTitle", "u", "updateDrawable", "v", "w", "tripeDrawable", "x", "checkedLottie", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "_", "getClickType", "()I", "setClickType", "clickType", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomTab.kt\npro/xworld/app/views/bottomtab/BottomTab\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,488:1\n172#2,2:489\n172#2,2:491\n*S KotlinDebug\n*F\n+ 1 BottomTab.kt\npro/xworld/app/views/bottomtab/BottomTab\n*L\n144#1:489,2\n168#1:491,2\n*E\n"})
public final class BottomTab extends BaseTabItem {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final a3 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final RequestManager requestManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String identifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Drawable defaultDrawable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Drawable checkedDrawable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int defaultTextColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int checkedTextColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String glideDefault;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public String glideChecked;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final int padding;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean isUseUrl;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int defaultRes;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isChecked;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean checkLogin;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator valueAnimator;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator objectAnimator;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator objectAnimator1;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean isTipVisible;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public String currentTitle;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public Drawable updateDrawable;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public boolean useTripe;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public Drawable tripeDrawable;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public int checkedLottie;

    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f42138a;

        public a(ValueAnimator valueAnimator) {
            this.f42138a = valueAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f42138a.cancel();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTab(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ int c(BottomTab bottomTab, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 2.0f;
        }
        return bottomTab.b(f10);
    }

    public static final void e(BottomTab bottomTab, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        bottomTab.binding.flIcon.setScaleX(fFloatValue);
        bottomTab.binding.flIcon.setScaleY(fFloatValue);
    }

    public static /* synthetic */ BottomTab notifyTabBadge$default(BottomTab bottomTab, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return bottomTab.notifyTabBadge(z10, z11);
    }

    private final void setTipBg(boolean checked) {
        if (this.isTipVisible) {
            if (checked) {
                this.binding.tvTip.setTextColor(Color.parseColor("#FFFFFF"));
                this.binding.tvTip.setBackgroundResource(R$drawable.bg_icon_tip);
            } else {
                this.binding.tvTip.setTextColor(Color.parseColor("#01050E"));
                this.binding.tvTip.setBackgroundResource(R$drawable.bg_icon_tip_light);
            }
        }
    }

    public final int b(float value) {
        try {
            return (int) TypedValue.applyDimension(1, value, getResources().getDisplayMetrics());
        } catch (Exception unused) {
            return (int) ((value * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
        }
    }

    public final void clearAnimator() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.removeAllListeners();
        }
        this.valueAnimator = null;
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            objectAnimator.removeAllListeners();
        }
        this.objectAnimator = null;
        ObjectAnimator objectAnimator2 = this.objectAnimator1;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            objectAnimator2.removeAllListeners();
        }
        this.objectAnimator1 = null;
        this.binding.lavIcon.cancelAnimation();
    }

    public final void d() {
        if (this.binding.flIcon.getVisibility() == 8) {
            return;
        }
        if (this.valueAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.1f, 1.0f);
            this.valueAnimator = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(340L);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qn.b
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        BottomTab.e(this.f43568a, valueAnimator);
                    }
                });
                valueAnimatorOfFloat.addListener(new a(valueAnimatorOfFloat));
            }
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public final void f(boolean isOnResume) {
        if (!isOnResume) {
            ObjectAnimator objectAnimator = this.objectAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                return;
            }
            return;
        }
        if (this.objectAnimator == null) {
            Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat, "ofFloat(...)");
            Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.25f, -10.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat2, "ofFloat(...)");
            keyframeOfFloat2.setInterpolator(new AccelerateInterpolator());
            Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.5f, 10.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat3, "ofFloat(...)");
            Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.75f, -10.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat4, "ofFloat(...)");
            Keyframe keyframeOfFloat5 = Keyframe.ofFloat(1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat5, "ofFloat(...)");
            PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("rotation", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5);
            Keyframe keyframeOfFloat6 = Keyframe.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat6, "ofFloat(...)");
            Keyframe keyframeOfFloat7 = Keyframe.ofFloat(0.25f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat7, "ofFloat(...)");
            Keyframe keyframeOfFloat8 = Keyframe.ofFloat(0.5f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat8, "ofFloat(...)");
            Keyframe keyframeOfFloat9 = Keyframe.ofFloat(0.75f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat9, "ofFloat(...)");
            Keyframe keyframeOfFloat10 = Keyframe.ofFloat(1.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat10, "ofFloat(...)");
            PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe("ScaleX", keyframeOfFloat6, keyframeOfFloat7, keyframeOfFloat8, keyframeOfFloat9, keyframeOfFloat10);
            Keyframe keyframeOfFloat11 = Keyframe.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat11, "ofFloat(...)");
            Keyframe keyframeOfFloat12 = Keyframe.ofFloat(0.25f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat12, "ofFloat(...)");
            Keyframe keyframeOfFloat13 = Keyframe.ofFloat(0.5f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat13, "ofFloat(...)");
            Keyframe keyframeOfFloat14 = Keyframe.ofFloat(0.75f, 1.1f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat14, "ofFloat(...)");
            Keyframe keyframeOfFloat15 = Keyframe.ofFloat(1.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat15, "ofFloat(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.binding.tvTip, propertyValuesHolderOfKeyframe, propertyValuesHolderOfKeyframe2, PropertyValuesHolder.ofKeyframe("ScaleY", keyframeOfFloat11, keyframeOfFloat12, keyframeOfFloat13, keyframeOfFloat14, keyframeOfFloat15));
            this.objectAnimator = objectAnimatorOfPropertyValuesHolder;
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        }
        ObjectAnimator objectAnimator2 = this.objectAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator3 = this.objectAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void g(boolean useNormal) {
        if (!useNormal && this.checkedLottie <= 0) {
            this.binding.flIcon.setVisibility(0);
            this.binding.lavIcon.setVisibility(8);
            this.binding.icon.setImageDrawable(this.checkedDrawable);
        } else if (useNormal) {
            this.binding.flIcon.setVisibility(0);
            this.binding.lavIcon.setVisibility(8);
            this.binding.lavIcon.cancelAnimation();
        } else {
            this.binding.flIcon.setVisibility(8);
            this.binding.lavIcon.setVisibility(0);
            this.binding.lavIcon.playAnimation();
        }
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public int getClickType() {
        return (!this.checkLogin || b.getInstance(WorldApplication.INSTANCE.instance()).isLogined()) ? 0 : 1;
    }

    @NotNull
    public final View getTabIcon() {
        ImageView icon = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        return icon;
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public String getTitle() {
        return this.binding.title.getText().toString();
    }

    @NotNull
    public final BottomTab notifyTabBadge(boolean show, boolean isOnResume) {
        this.binding.iconBg1.setVisibility(show ? 0 : 8);
        startTabBadgeAnimator(isOnResume);
        return this;
    }

    @NotNull
    public final BottomTab notifyTabImage() {
        String str = this.glideDefault;
        if (str == null || str.length() == 0) {
            this.isUseUrl = false;
            this.binding.iconBg.setVisibility(8);
            if (this.isChecked) {
                g(false);
            } else {
                g(true);
                if (Intrinsics.areEqual(g0.giveFlavor(), "mj")) {
                    updateTabImageTripe(this.useTripe);
                } else {
                    this.binding.icon.setImageDrawable(this.defaultDrawable);
                }
            }
            FrameLayout flIcon = this.binding.flIcon;
            Intrinsics.checkNotNullExpressionValue(flIcon, "flIcon");
            flIcon.setPadding(0, 0, 0, 0);
            return this;
        }
        this.isUseUrl = true;
        g(true);
        FrameLayout flIcon2 = this.binding.flIcon;
        Intrinsics.checkNotNullExpressionValue(flIcon2, "flIcon");
        int i10 = this.padding;
        flIcon2.setPadding(i10, i10, i10, i10);
        this.requestManager.load(this.glideDefault).transform(new CircleCrop()).error(this.defaultRes).into(this.binding.icon);
        if (this.isChecked) {
            this.binding.iconBg.setVisibility(0);
            return this;
        }
        this.binding.iconBg.setVisibility(8);
        return this;
    }

    @NotNull
    public final BottomTab notifyTabTip(@NotNull String tip, boolean isOnResume) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        this.binding.tvTip.setText(tip);
        this.binding.tvTip.setVisibility(0);
        this.isTipVisible = true;
        setTipBg(this.isChecked);
        f(isOnResume);
        return this;
    }

    public final void setCheckLogin(boolean checkLogin) {
        this.checkLogin = checkLogin;
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setChecked(boolean checked) {
        if (checked) {
            if (this.isUseUrl) {
                g(true);
                String str = this.glideChecked;
                if (str == null) {
                    this.binding.iconBg.setVisibility(0);
                } else {
                    Intrinsics.checkNotNull(this.requestManager.load(str).transform(new CircleCrop()).error(this.defaultRes).diskCacheStrategy(DiskCacheStrategy.DATA).into(this.binding.icon));
                }
            } else {
                g(false);
            }
            this.binding.title.setTextColor(this.checkedTextColor);
            setTipBg(true);
            d();
        } else {
            g(true);
            this.binding.iconBg.setVisibility(8);
            if (this.isUseUrl) {
                Intrinsics.checkNotNull(this.requestManager.load(this.glideDefault).transform(new CircleCrop()).error(this.defaultRes).diskCacheStrategy(DiskCacheStrategy.DATA).into(this.binding.icon));
            } else if (Intrinsics.areEqual(g0.giveFlavor(), "mj")) {
                updateTabImageTripe(this.useTripe);
            } else {
                this.binding.icon.setImageDrawable(this.defaultDrawable);
            }
            this.binding.title.setTextColor(this.defaultTextColor);
            setTipBg(false);
        }
        this.isChecked = checked;
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setClickType(int i10) {
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setDefaultDrawable(Drawable drawable) {
        this.defaultDrawable = drawable;
        if (this.isChecked) {
            return;
        }
        this.binding.icon.setImageDrawable(drawable);
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setHasMessage(boolean hasMessage) {
        this.binding.messages.setHasMessage(hasMessage);
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setMessageNumber(int number) {
        this.binding.messages.setMessageNumber(number);
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setSelectedDrawable(Drawable drawable) {
        this.checkedDrawable = drawable;
        if (!this.isChecked || this.checkedLottie > 0) {
            return;
        }
        this.binding.icon.setImageDrawable(drawable);
    }

    @NotNull
    public final BottomTab setTabIcon(int res, int checkedRes) {
        this.isUseUrl = false;
        this.defaultDrawable = ContextCompat.getDrawable(getContext(), res);
        this.checkedLottie = checkedRes;
        this.binding.lavIcon.setAnimation(checkedRes);
        return this;
    }

    @NotNull
    public final BottomTab setTabIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }

    @NotNull
    public final BottomTab setTabImage(int res, int checkedRes) {
        this.isUseUrl = false;
        this.defaultDrawable = ContextCompat.getDrawable(getContext(), res);
        this.checkedDrawable = ContextCompat.getDrawable(getContext(), checkedRes);
        return this;
    }

    @NotNull
    public final BottomTab setTabImageTripe(int res) {
        this.useTripe = true;
        this.tripeDrawable = ContextCompat.getDrawable(getContext(), res);
        return this;
    }

    @NotNull
    public final BottomTab setTabTextColor(int color, int checkedColor) {
        this.defaultTextColor = color;
        this.checkedTextColor = checkedColor;
        return this;
    }

    @NotNull
    public final BottomTab setTabTip() {
        this.binding.tvTip.setVisibility(8);
        return this;
    }

    @NotNull
    public final BottomTab setTabTitle(String title) {
        this.currentTitle = title;
        this.binding.title.setText(title);
        return this;
    }

    @NotNull
    public final BottomTab setTabUpdate(int res) {
        this.updateDrawable = ContextCompat.getDrawable(getContext(), res);
        return this;
    }

    @Override // pro.xworld.app.views.bottomtab.BaseTabItem
    public void setTitle(String str) {
        this.binding.title.setText(str);
    }

    public final void startTabBadgeAnimator(boolean isOnResume) {
        if (this.binding.iconBg1.getVisibility() != 0) {
            ObjectAnimator objectAnimator = this.objectAnimator1;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.objectAnimator1 = null;
            return;
        }
        if (!isOnResume) {
            ObjectAnimator objectAnimator2 = this.objectAnimator1;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                return;
            }
            return;
        }
        if (this.objectAnimator1 == null) {
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
            PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.2f, 0.8f, 1.1f, 0.9f, 1.0f);
            PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.2f, 0.8f, 1.1f, 0.9f, 1.0f);
            this.binding.iconBg1.setPivotX(0.0f);
            this.binding.iconBg1.setPivotY(r3.getHeight());
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.binding.iconBg1, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat3);
            this.objectAnimator1 = objectAnimatorOfPropertyValuesHolder;
            if (objectAnimatorOfPropertyValuesHolder != null) {
                objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfPropertyValuesHolder.setDuration(600L);
            }
        }
        ObjectAnimator objectAnimator3 = this.objectAnimator1;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ObjectAnimator objectAnimator4 = this.objectAnimator1;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    @NotNull
    public final BottomTab updateTabImage(boolean update) {
        if (!this.isChecked) {
            g(true);
            if (Intrinsics.areEqual(g0.giveFlavor(), "mj")) {
                updateTabImageTripe(this.useTripe);
                return this;
            }
            this.binding.icon.setImageDrawable(this.defaultDrawable);
            return this;
        }
        if (!update || this.updateDrawable == null) {
            g(false);
            return this;
        }
        g(true);
        this.binding.icon.setImageDrawable(this.updateDrawable);
        return this;
    }

    public final void updateTabImageTripe(boolean useTripe) {
        Drawable drawable;
        if (this.isChecked || this.isUseUrl) {
            return;
        }
        this.useTripe = useTripe;
        if (!useTripe || (drawable = this.tripeDrawable) == null) {
            this.binding.icon.setImageDrawable(this.defaultDrawable);
        } else {
            this.binding.icon.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTab(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomTab(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultTextColor = Color.parseColor("#FF848484");
        this.checkedTextColor = Color.parseColor("#FF01050E");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        setClipChildren(false);
        setClipToPadding(false);
        a3 a3VarInflate = a3.inflate(layoutInflaterFrom, this, true);
        Intrinsics.checkNotNullExpressionValue(a3VarInflate, "inflate(...)");
        this.binding = a3VarInflate;
        RequestManager requestManagerWith = Glide.with(context);
        Intrinsics.checkNotNullExpressionValue(requestManagerWith, "with(...)");
        this.requestManager = requestManagerWith;
        this.padding = c(this, 0.0f, 1, null);
    }

    @NotNull
    public final BottomTab setTabImage(String glideRes, String glideCheckedRes) {
        this.isUseUrl = true;
        this.glideDefault = glideRes;
        this.glideChecked = glideCheckedRes;
        this.defaultRes = R$drawable.bg_icon;
        return this;
    }

    public /* synthetic */ BottomTab(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
