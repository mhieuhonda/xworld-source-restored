package l4;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends CharacterStyle {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32864d;

    public l(int i10, float f10, float f11, float f12) {
        this.f32861a = i10;
        this.f32862b = f10;
        this.f32863c = f11;
        this.f32864d = f12;
    }

    public final int getColor() {
        return this.f32861a;
    }

    public final float getOffsetX() {
        return this.f32862b;
    }

    public final float getOffsetY() {
        return this.f32863c;
    }

    public final float getRadius() {
        return this.f32864d;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint textPaint) {
        textPaint.setShadowLayer(this.f32864d, this.f32862b, this.f32863c, this.f32861a);
    }
}
