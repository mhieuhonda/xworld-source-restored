package pro.xworld.usagewindow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lpro/xworld/usagewindow/FloatServiceView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "iconUrl", "title", "desc", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "resId", "(ILjava/lang/String;Ljava/lang/String;)V", "appName", "setAppName", "(Ljava/lang/String;)V", "", "seconds", "setRunningTime", "(J)V", "", "collapse", "setCollapse", "(Z)V", "b", "()V", "Landroid/view/View;", "vCollapse", "Landroid/view/View;", "getVCollapse", "()Landroid/view/View;", "setVCollapse", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "setIvIcon", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "setTvTitle", "(Landroid/widget/TextView;)V", "tvTime", "getTvTime", "setTvTime", "Lpro/xworld/usagewindow/a0;", "a", "Lpro/xworld/usagewindow/a0;", "getOnCollapseClickedListener", "()Lpro/xworld/usagewindow/a0;", "setOnCollapseClickedListener", "(Lpro/xworld/usagewindow/a0;)V", "onCollapseClickedListener", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatServiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public a0 onCollapseClickedListener;
    public ImageView ivIcon;
    public TextView tvTime;
    public TextView tvTitle;
    public View vCollapse;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatServiceView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        b();
    }

    public static final void c(FloatServiceView floatServiceView, View view) {
        a0 a0Var = floatServiceView.onCollapseClickedListener;
        if (a0Var != null) {
            a0Var.onCollapseClicked();
        }
    }

    public final void b() {
        View.inflate(getContext(), R$layout.layout_float_service_view, this);
        View viewFindViewById = findViewById(R$id.collapse);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setVCollapse(viewFindViewById);
        View viewFindViewById2 = findViewById(R$id.icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setIvIcon((ImageView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setTvTitle((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R$id.tv_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setTvTime((TextView) viewFindViewById4);
        getVCollapse().setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.usagewindow.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FloatServiceView.c(this.f43373a, view);
            }
        });
    }

    @NotNull
    public final ImageView getIvIcon() {
        ImageView imageView = this.ivIcon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
        return null;
    }

    public final a0 getOnCollapseClickedListener() {
        return this.onCollapseClickedListener;
    }

    @NotNull
    public final TextView getTvTime() {
        TextView textView = this.tvTime;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        return null;
    }

    @NotNull
    public final TextView getTvTitle() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        return null;
    }

    @NotNull
    public final View getVCollapse() {
        View view = this.vCollapse;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vCollapse");
        return null;
    }

    public final void setAppName(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        getTvTitle().setText(appName);
    }

    public final void setCollapse(boolean collapse) {
        getVCollapse().setVisibility(collapse ? 4 : 0);
    }

    public final void setIvIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivIcon = imageView;
    }

    public final void setOnCollapseClickedListener(a0 a0Var) {
        this.onCollapseClickedListener = a0Var;
    }

    public final void setRunningTime(long seconds) {
        getTvTitle().setText(getResources().getString(R$string.window_usage_minute_title));
        getTvTime().setText(getResources().getString(R$string.window_usage_minute_format, Long.valueOf(seconds / ((long) 60))));
    }

    public final void setTvTime(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTime = textView;
    }

    public final void setTvTitle(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTitle = textView;
    }

    public final void setVCollapse(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.vCollapse = view;
    }

    public final void show(String iconUrl, @NotNull String title, @NotNull String desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        getTvTitle().setText(title);
        getTvTime().setText(desc);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatServiceView(@NotNull Context context, @NotNull AttributeSet attrs) {
        this(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        b();
    }

    public final void show(int resId, @NotNull String title, @NotNull String desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        getIvIcon().setImageResource(resId);
        getTvTitle().setText(title);
        getTvTime().setText(desc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatServiceView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        b();
    }
}
