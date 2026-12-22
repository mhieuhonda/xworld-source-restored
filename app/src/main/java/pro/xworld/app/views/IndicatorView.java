package pro.xworld.app.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0019¨\u0006("}, d2 = {"Lpro/xworld/app/views/IndicatorView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "e", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "count", "initIndicatorCount", "(I)V", "position", "changeIndicator", "f", "(Landroid/content/Context;)V", "", "selected", "d", "(IZ)V", "a", "I", "selectColor", "b", "normalColor", "c", "indicatorCount", "indicatorSelectWidth", "indicatorSelectHeight", "indicatorNormalWidth", "g", "indicatorNormalHeight", "h", "indicatorMargin", "i", "lastPosition", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IndicatorView extends LinearLayoutCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int selectColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int normalColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int indicatorCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int indicatorSelectWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int indicatorSelectHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int indicatorNormalWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int indicatorNormalHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int indicatorMargin;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int lastPosition;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndicatorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void e(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.IndicatorView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.indicatorSelectWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_indicator_select_width, 0.0f);
        this.indicatorSelectHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_indicator_select_height, 0.0f);
        this.indicatorNormalWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_indicator_normal_width, 0.0f);
        this.indicatorNormalHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_indicator_normal_height, 0.0f);
        this.indicatorMargin = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_indicator_margins, 0.0f);
        this.selectColor = typedArrayObtainStyledAttributes.getResourceId(R$styleable.IndicatorView_indicator_select_color, R$drawable.main_task_progress_bg);
        this.normalColor = typedArrayObtainStyledAttributes.getResourceId(R$styleable.IndicatorView_indicator_normal_color, R$drawable.shape_indicator_select_un);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void changeIndicator(int position) {
        if (position < 0 || position >= this.indicatorCount) {
            return;
        }
        d(position, true);
        int i10 = this.indicatorCount;
        int i11 = this.lastPosition;
        if (i11 >= 0 && i11 < i10) {
            d(i11, false);
        }
        this.lastPosition = position;
    }

    public final void d(int position, boolean selected) {
        View childAt = getChildAt(position);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        AppCompatImageView appCompatImageView = (AppCompatImageView) childAt;
        int i10 = selected ? this.indicatorSelectWidth : this.indicatorNormalWidth;
        int i11 = selected ? this.indicatorSelectHeight : this.indicatorNormalHeight;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        LinearLayoutCompat.a aVar = layoutParams instanceof LinearLayoutCompat.a ? (LinearLayoutCompat.a) layoutParams : null;
        if (aVar == null) {
            aVar = new LinearLayoutCompat.a(i10, i11);
        }
        ((LinearLayout.LayoutParams) aVar).width = i10;
        ((LinearLayout.LayoutParams) aVar).height = i11;
        ((LinearLayout.LayoutParams) aVar).leftMargin = position == 0 ? 0 : this.indicatorMargin;
        appCompatImageView.setLayoutParams(aVar);
        appCompatImageView.setBackgroundResource(selected ? this.selectColor : this.normalColor);
    }

    public final void f(Context context) {
        removeAllViews();
        int i10 = this.indicatorCount;
        int i11 = 0;
        while (i11 < i10) {
            View appCompatImageView = new AppCompatImageView(context);
            LinearLayoutCompat.a aVar = new LinearLayoutCompat.a(i11 == 0 ? this.indicatorSelectWidth : this.indicatorNormalWidth, i11 == 0 ? this.indicatorSelectHeight : this.indicatorNormalHeight);
            ((LinearLayout.LayoutParams) aVar).leftMargin = i11 == 0 ? 0 : this.indicatorMargin;
            appCompatImageView.setLayoutParams(aVar);
            appCompatImageView.setBackgroundResource(i11 == 0 ? this.selectColor : this.normalColor);
            addView(appCompatImageView);
            i11++;
        }
    }

    public final void initIndicatorCount(int count) {
        this.indicatorCount = count;
        this.lastPosition = -1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        f(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndicatorView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndicatorView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.indicatorMargin = 10;
        this.lastPosition = -1;
        e(context, attributeSet);
    }

    public /* synthetic */ IndicatorView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
