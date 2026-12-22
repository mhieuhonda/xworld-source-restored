package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"Lpro/xworld/app/views/BuildSpeedView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "speed", "", "setSpeed", "(I)V", "a", "()V", "Landroid/view/View;", "Landroid/view/View;", "speed1", "b", "speed2", "c", "speed3", "d", "speed4", "e", "speed5", "f", "speed6", "g", "speed7", "h", "speed8", "i", "speed9", "j", "speed10", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildSpeedView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public View speed1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public View speed2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public View speed3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public View speed4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View speed5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View speed6;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View speed7;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public View speed8;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public View speed9;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public View speed10;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuildSpeedView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        View.inflate(getContext(), R$layout.layout_build_speed, this);
        this.speed1 = findViewById(R$id.speed1);
        this.speed2 = findViewById(R$id.speed2);
        this.speed3 = findViewById(R$id.speed3);
        this.speed4 = findViewById(R$id.speed4);
        this.speed5 = findViewById(R$id.speed5);
        this.speed6 = findViewById(R$id.speed6);
        this.speed7 = findViewById(R$id.speed7);
        this.speed8 = findViewById(R$id.speed8);
        this.speed9 = findViewById(R$id.speed9);
        this.speed10 = findViewById(R$id.speed10);
        setSpeed(0);
    }

    public final void setSpeed(int speed) {
        View view = this.speed1;
        if (view != null) {
            view.setEnabled(speed > 0);
        }
        View view2 = this.speed2;
        if (view2 != null) {
            view2.setEnabled(speed > 1);
        }
        View view3 = this.speed3;
        if (view3 != null) {
            view3.setEnabled(speed > 2);
        }
        View view4 = this.speed4;
        if (view4 != null) {
            view4.setEnabled(speed > 3);
        }
        View view5 = this.speed5;
        if (view5 != null) {
            view5.setEnabled(speed > 4);
        }
        View view6 = this.speed6;
        if (view6 != null) {
            view6.setEnabled(speed > 5);
        }
        View view7 = this.speed7;
        if (view7 != null) {
            view7.setEnabled(speed > 6);
        }
        View view8 = this.speed8;
        if (view8 != null) {
            view8.setEnabled(speed > 7);
        }
        View view9 = this.speed9;
        if (view9 != null) {
            view9.setEnabled(speed > 8);
        }
        View view10 = this.speed10;
        if (view10 != null) {
            view10.setEnabled(speed > 9);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuildSpeedView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildSpeedView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        a();
    }

    public /* synthetic */ BuildSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
