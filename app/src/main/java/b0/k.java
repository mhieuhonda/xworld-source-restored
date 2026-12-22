package b0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BitmapDrawable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public Drawable f16047Suddo;
    public boolean Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final long f16048Sudif;
    public int Sudint;

    static {
        new Paint();
    }

    public k(Context context, Bitmap bitmap, Drawable drawable, int i10) {
        super(context.getResources(), bitmap);
        this.Sudint = 255;
        float f10 = context.getResources().getDisplayMetrics().density;
        if (i10 != 1) {
            this.f16047Suddo = drawable;
            this.Sudfor = true;
            this.f16048Sudif = SystemClock.uptimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Suddo(ImageView imageView, Context context, Bitmap bitmap, int i10) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        imageView.setImageDrawable(new k(context, bitmap, drawable, i10));
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!this.Sudfor) {
            super.draw(canvas);
            return;
        }
        float fUptimeMillis = (SystemClock.uptimeMillis() - this.f16048Sudif) / 200.0f;
        if (fUptimeMillis >= 1.0f) {
            this.Sudfor = false;
            this.f16047Suddo = null;
            super.draw(canvas);
        } else {
            Drawable drawable = this.f16047Suddo;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            super.setAlpha((int) (this.Sudint * fUptimeMillis));
            super.draw(canvas);
            super.setAlpha(this.Sudint);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f16047Suddo;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.Sudint = i10;
        Drawable drawable = this.f16047Suddo;
        if (drawable != null) {
            drawable.setAlpha(i10);
        }
        super.setAlpha(i10);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f16047Suddo;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }

    public static void Suddo(ImageView imageView) {
        imageView.setImageDrawable(null);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }
}
