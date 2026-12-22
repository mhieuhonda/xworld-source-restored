package pro.xworld.app.ui.recommend;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.utils.ClickWebPageHandler;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lpro/xworld/app/ui/recommend/MoreView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", bf.a.PATH_ATTR, "", "resid", "<init>", "(Landroid/content/Context;Ljava/lang/String;I)V", "", "init", "()V", "a", "Ljava/lang/String;", "b", "I", "getResid", "()I", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MoreView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String path;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int resid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreView(@NotNull Context context, @NotNull String path, int i10) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.resid = i10;
        init();
    }

    public static final void b(MoreView moreView, View view) {
        ClickWebPageHandler.showWebView$default(ClickWebPageHandler.INSTANCE, moreView.getContext(), moreView.path, false, 4, null);
    }

    public final int getResid() {
        return this.resid;
    }

    public final void init() {
        View.inflate(getContext(), R$layout.item_recommend_more, this);
        ((FrameLayout) findViewById(R$id.fl_more)).setBackgroundResource(this.resid);
        setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.ui.recommend.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreView.b(this.f40574a, view);
            }
        });
    }

    public /* synthetic */ MoreView(Context context, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i11 & 4) != 0 ? R$drawable.bg_game_see_all : i10);
    }
}
