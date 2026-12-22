package pro.xworld.app.views;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import cn.w3;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.SpanUtil;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lpro/xworld/app/views/PanelView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "tip1", "tip2", "Lkotlin/Function0;", "", TJAdUnitConstants.String.CLICK, "updateTip", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcn/w3;", "a", "Lcn/w3;", "binding", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PanelView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final w3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(Function0 function0, View view) {
        function0.invoke();
    }

    public final void updateTip(@NotNull String tip1, @NotNull String tip2, @NotNull final Function0<Unit> click) {
        Intrinsics.checkNotNullParameter(tip1, "tip1");
        Intrinsics.checkNotNullParameter(tip2, "tip2");
        Intrinsics.checkNotNullParameter(click, "click");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(tip1);
        SpanUtil.create(sb2).append(tip2).setTextStyleD(3).into(this.binding.tvTip);
        this.binding.tvTip.setHighlightColor(Color.parseColor("#00000000"));
        setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PanelView.b(click, view);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        w3 w3VarInflate = w3.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(w3VarInflate, "inflate(...)");
        this.binding = w3VarInflate;
    }

    public /* synthetic */ PanelView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
