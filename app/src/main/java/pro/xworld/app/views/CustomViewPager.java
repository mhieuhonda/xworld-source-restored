package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R0\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR0\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!0\u001cj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001f¨\u0006$"}, d2 = {"Lpro/xworld/app/views/CustomViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "size", "initIndexList", "(I)V", "current", "updateHeight", "u", "()V", "a", "I", "pagerHeight", "b", "curPosition", "c", "position", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "d", "Ljava/util/LinkedHashMap;", "childrenViews", "", "e", "indexList", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int pagerHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int curPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int position;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final LinkedHashMap childrenViews;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final LinkedHashMap indexList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomViewPager(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void initIndexList(int size) {
        this.pagerHeight = 0;
        this.curPosition = 0;
        this.position = 0;
        for (int i10 = 0; i10 < size; i10++) {
            this.indexList.put(Integer.valueOf(i10), Boolean.FALSE);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iIntValue = 0;
        if (this.indexList.size() > 0) {
            if (Intrinsics.areEqual(this.indexList.get(Integer.valueOf(this.position)), Boolean.TRUE)) {
                Integer num = (Integer) this.childrenViews.get(Integer.valueOf(this.position));
                if (num != null) {
                    iIntValue = num.intValue();
                }
            } else {
                int childCount = getChildCount();
                int i10 = 0;
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    childAt.measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (measuredHeight > i10) {
                        i10 = measuredHeight;
                    }
                }
                this.pagerHeight = i10;
                iIntValue = i10;
            }
        }
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824));
    }

    public final void u() {
        Object obj = this.indexList.get(Integer.valueOf(this.curPosition));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.indexList.put(Integer.valueOf(this.curPosition), bool);
        this.childrenViews.put(Integer.valueOf(this.curPosition), Integer.valueOf(this.pagerHeight));
    }

    public final void updateHeight(int current) {
        Integer num;
        this.position = current;
        if (this.indexList.size() > 0) {
            u();
            if (Intrinsics.areEqual(this.indexList.get(Integer.valueOf(current)), Boolean.TRUE)) {
                int iIntValue = 0;
                if (this.childrenViews.get(Integer.valueOf(current)) != null && (num = (Integer) this.childrenViews.get(Integer.valueOf(current))) != null) {
                    iIntValue = num.intValue();
                }
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    layoutParams2 = new LinearLayout.LayoutParams(-1, iIntValue);
                } else {
                    layoutParams2.height = iIntValue;
                }
                setLayoutParams(layoutParams2);
            }
            this.curPosition = current;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomViewPager(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.childrenViews = new LinkedHashMap();
        this.indexList = new LinkedHashMap();
    }

    public /* synthetic */ CustomViewPager(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }
}
