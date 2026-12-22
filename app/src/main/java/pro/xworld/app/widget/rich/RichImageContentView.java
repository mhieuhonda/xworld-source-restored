package pro.xworld.app.widget.rich;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import pro.xworld.app.R$drawable;
import pro.xworld.app.net.bean.RichImage;
import pro.xworld.app.net.bean.rich.RichImageContent;
import pro.xworld.app.widget.AspectRatioImageView;
import pro.xworld.app.widget.LargeImageView;

/* JADX INFO: loaded from: classes8.dex */
public class RichImageContentView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LargeImageView f43235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AspectRatioImageView f43236b;

    public class a extends CustomTarget {
        public a() {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, Transition<? super Bitmap> transition) {
            if (RichImageContentView.this.f43235a == null) {
                return;
            }
            RichImageContentView.this.f43235a.setImageBitmap(bitmap);
        }
    }

    public RichImageContentView(@NonNull Context context) {
        super(context);
        b();
    }

    public final void b() {
    }

    public final void c(RichImage.ImageMeta imageMeta) {
        LargeImageView largeImageView = this.f43235a;
        if (largeImageView != null) {
            removeView(largeImageView);
            this.f43235a = null;
        }
        if (this.f43236b == null) {
            AspectRatioImageView aspectRatioImageView = new AspectRatioImageView(getContext());
            this.f43236b = aspectRatioImageView;
            aspectRatioImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            addView(this.f43236b, new FrameLayout.LayoutParams(-1, -2));
        }
        if (imageMeta.getW() <= 0 || imageMeta.getH() <= 0) {
            this.f43236b.setAspectRatio(1.79f);
        } else {
            this.f43236b.setAspectRatio(imageMeta.getW() / imageMeta.getH());
        }
        Glide.with(getContext()).asBitmap().load(Uri.parse(imageMeta.getUrl())).placeholder(new ColorDrawable(Color.parseColor("#f7f7f7"))).error(R$drawable.draweeview_overlay_failure).into(this.f43236b);
    }

    public final void d(RichImage.ImageMeta imageMeta) {
        AspectRatioImageView aspectRatioImageView = this.f43236b;
        if (aspectRatioImageView != null) {
            removeView(aspectRatioImageView);
            this.f43236b = null;
        }
        LargeImageView largeImageView = this.f43235a;
        if (largeImageView == null) {
            this.f43235a = new LargeImageView(getContext());
            addView(this.f43235a, new FrameLayout.LayoutParams(getResources().getDisplayMetrics().widthPixels, -2));
        } else {
            largeImageView.removeAllViews();
        }
        Glide.with(getContext()).asBitmap().load(Uri.parse(imageMeta.getUrl())).into(new a());
    }

    public void show(RichImageContent richImageContent) {
        RichImage data = richImageContent.getData();
        if (data == null) {
            setVisibility(8);
            return;
        }
        RichImage.ImageMeta medium = data.getMedium();
        if (medium == null) {
            medium = data.getSmall();
        }
        if (medium == null) {
            medium = data.getOrigin();
        }
        if (medium == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (medium.getW() <= 0 || medium.getH() <= 0 || medium.getH() / medium.getW() <= 5) {
            c(medium);
        } else {
            d(medium);
        }
    }

    public RichImageContentView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public RichImageContentView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b();
    }
}
