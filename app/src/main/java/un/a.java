package un;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f46822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f46824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f46825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f46826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f46827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f46828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f46829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f46830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f46831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f46832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f46833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View f46834n;

    public a(@NotNull View view, @NotNull Context context, AttributeSet attributeSet, @NotNull int[] attrs, @NotNull int[] attrIndex) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attrIndex, "attrIndex");
        this.f46829i = true;
        this.f46834n = view;
        a(context, attributeSet, attrs, attrIndex);
    }

    public final void a(Context context, AttributeSet attributeSet, int[] iArr, int[] iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f46821a = typedArrayObtainStyledAttributes.getBoolean(iArr2[0], false);
        this.f46822b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[1], 0);
        this.f46823c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[2], 0);
        this.f46824d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[3], 0);
        this.f46825e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[4], 0);
        this.f46826f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[5], 0);
        ColorDrawable colorDrawable = new ColorDrawable(typedArrayObtainStyledAttributes.getColor(iArr2[6], 0));
        this.f46827g = colorDrawable;
        this.f46828h = getBitmapFromDrawable(colorDrawable);
        if (typedArrayObtainStyledAttributes.hasValue(iArr2[7])) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(iArr2[7]);
            this.f46827g = drawable;
            this.f46828h = getBitmapFromDrawable(drawable);
        }
        this.f46829i = typedArrayObtainStyledAttributes.getBoolean(iArr2[8], true);
        this.f46830j = typedArrayObtainStyledAttributes.getDimensionPixelSize(iArr2[9], 0);
        this.f46831k = typedArrayObtainStyledAttributes.getColor(iArr2[10], SQLiteDatabase.CREATE_IF_NECESSARY);
        this.f46832l = typedArrayObtainStyledAttributes.getDimensionPixelSize(iArr2[11], 0);
        this.f46833m = typedArrayObtainStyledAttributes.getDimensionPixelSize(iArr2[12], 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // un.b
    public abstract /* synthetic */ void afterDispatchDraw(Canvas canvas);

    @Override // un.b
    public abstract /* synthetic */ void beforeDispatchDraw(Canvas canvas);

    @NotNull
    public final RectF calculateBounds() {
        return new RectF(0.0f, 0.0f, this.f46834n.getWidth(), this.f46834n.getHeight());
    }

    public final int dp2px(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmapCreateBitmap = Bitmap.createBitmap(2, 2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNull(bitmapCreateBitmap);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNull(bitmapCreateBitmap);
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final float getMBottomLeft() {
        return this.f46825e;
    }

    public final float getMBottomRight() {
        return this.f46826f;
    }

    @NotNull
    public final View getMContainer() {
        return this.f46834n;
    }

    public final Bitmap getMRoundBackgroundBitmap() {
        return this.f46828h;
    }

    public final Drawable getMRoundBackgroundDrawable() {
        return this.f46827g;
    }

    public final float getMRoundRadius() {
        return this.f46822b;
    }

    public final int getMShadowColor() {
        return this.f46831k;
    }

    public final int getMShadowOffsetX() {
        return this.f46832l;
    }

    public final int getMShadowOffsetY() {
        return this.f46833m;
    }

    public final int getMShadowSize() {
        return this.f46830j;
    }

    public final float getMTopLeft() {
        return this.f46823c;
    }

    public final float getMTopRight() {
        return this.f46824d;
    }

    public final boolean isBGCenterCrop() {
        return this.f46829i;
    }

    public final boolean isCircleType() {
        return this.f46821a;
    }

    @Override // un.b
    public boolean isCustomRound() {
        return this.f46823c > 0.0f || this.f46824d > 0.0f || this.f46825e > 0.0f || this.f46826f > 0.0f;
    }

    @Override // un.b
    public boolean onDraw(Canvas canvas) {
        return true;
    }

    @Override // un.b
    public abstract /* synthetic */ void onLayout(int i10, int i11, int i12, int i13);

    public final void setBGCenterCrop(boolean z10) {
        this.f46829i = z10;
    }

    @Override // un.b
    public abstract /* synthetic */ void setBackground(Drawable drawable);

    @Override // un.b
    public abstract /* synthetic */ void setBackgroundColor(int i10);

    @Override // un.b
    public abstract /* synthetic */ void setBackgroundDrawable(Drawable drawable);

    @Override // un.b
    public abstract /* synthetic */ void setBackgroundResource(int i10);

    public final void setCircleType(boolean z10) {
        this.f46821a = z10;
    }

    public final void setMBottomLeft(float f10) {
        this.f46825e = f10;
    }

    public final void setMBottomRight(float f10) {
        this.f46826f = f10;
    }

    public final void setMRoundBackgroundBitmap(Bitmap bitmap) {
        this.f46828h = bitmap;
    }

    public final void setMRoundBackgroundDrawable(Drawable drawable) {
        this.f46827g = drawable;
    }

    public final void setMRoundRadius(float f10) {
        this.f46822b = f10;
    }

    public final void setMShadowColor(int i10) {
        this.f46831k = i10;
    }

    public final void setMShadowOffsetX(int i10) {
        this.f46832l = i10;
    }

    public final void setMShadowOffsetY(int i10) {
        this.f46833m = i10;
    }

    public final void setMShadowSize(int i10) {
        this.f46830j = i10;
    }

    public final void setMTopLeft(float f10) {
        this.f46823c = f10;
    }

    public final void setMTopRight(float f10) {
        this.f46824d = f10;
    }

    @Override // un.b
    public void setNativeDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f46827g = drawable;
        this.f46828h = getBitmapFromDrawable(drawable);
    }
}
