package l4;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends CharacterStyle {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32867b;

    public n(boolean z10, boolean z11) {
        this.f32866a = z10;
        this.f32867b = z11;
    }

    public final boolean isStrikethroughText() {
        return this.f32867b;
    }

    public final boolean isUnderlineText() {
        return this.f32866a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.f32866a);
        textPaint.setStrikeThruText(this.f32867b);
    }
}
