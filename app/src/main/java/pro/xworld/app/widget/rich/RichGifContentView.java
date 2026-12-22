package pro.xworld.app.widget.rich;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import pro.xworld.app.R$drawable;
import pro.xworld.app.net.bean.RichGif;
import pro.xworld.app.net.bean.rich.RichGifContent;
import pro.xworld.app.widget.AspectRatioImageView;

/* JADX INFO: loaded from: classes8.dex */
public class RichGifContentView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AspectRatioImageView f43234a;

    public RichGifContentView(@NonNull Context context) {
        super(context);
        a();
    }

    public final void a() {
    }

    public void show(RichGifContent richGifContent) {
        RichGif data = richGifContent.getData();
        if (data == null) {
            setVisibility(8);
            return;
        }
        if (data.getUrl() == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.f43234a == null) {
            AspectRatioImageView aspectRatioImageView = new AspectRatioImageView(getContext());
            this.f43234a = aspectRatioImageView;
            aspectRatioImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            addView(this.f43234a, new FrameLayout.LayoutParams(-1, -2));
        }
        if (data.getW() <= 0 || data.getH() <= 0) {
            this.f43234a.setAspectRatio(1.79f);
        } else {
            this.f43234a.setAspectRatio(data.getW() / data.getH());
        }
        Glide.with(getContext()).asBitmap().load(Uri.parse(data.getUrl())).placeholder(new ColorDrawable(Color.parseColor("#f7f7f7"))).error(R$drawable.draweeview_overlay_failure).into(this.f43234a);
    }

    public RichGifContentView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public RichGifContentView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }
}
