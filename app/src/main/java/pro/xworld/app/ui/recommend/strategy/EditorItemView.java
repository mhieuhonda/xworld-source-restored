package pro.xworld.app.ui.recommend.strategy;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.net.bean.CPLTask;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lpro/xworld/app/ui/recommend/strategy/EditorItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", "imageWidth", "<init>", "(Landroid/content/Context;I)V", "Lpro/xworld/app/net/bean/CPLTask;", "cplTask", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Lpro/xworld/app/net/bean/CPLTask;)V", "a", "I", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class EditorItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int imageWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorItemView(@NotNull Context context, int i10) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageWidth = i10;
        View.inflate(context, R$layout.item_recommend_editor, this);
    }

    public final void show(CPLTask cplTask) {
        if (cplTask == null) {
            return;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, getContext().getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 10.0f, getContext().getResources().getDisplayMetrics());
        ImageView imageView = (ImageView) findViewById(R$id.iv_cover);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_logo);
        TextView textView = (TextView) findViewById(R$id.tv_title);
        imageView.getLayoutParams().width = this.imageWidth;
        List<String> imgs = cplTask.getImgs();
        String str = imgs != null ? (String) p0.firstOrNull((List) imgs) : null;
        if (!TextUtils.isEmpty(str)) {
            Glide.with(getContext()).asBitmap().placeholder(R$drawable.cpl_image_placeholder).load(Uri.parse(str)).transform(new CenterCrop(), new RoundedCorners(iApplyDimension)).into(imageView);
        }
        if (!TextUtils.isEmpty(cplTask.getLogoImageUrl())) {
            Glide.with(getContext()).asBitmap().placeholder(R$mipmap.ic_task_default).load(Uri.parse(cplTask.getLogoImageUrl())).transform(new CenterCrop(), new RoundedCorners(iApplyDimension2)).into(imageView2);
        }
        String title = cplTask.getTitle();
        textView.setText(title != null ? e0.trim(title).toString() : null);
    }
}
