package m5;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f33090d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.emoji2.text.f f33092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f33093c = 0;

    public l(androidx.emoji2.text.f fVar, int i10) {
        this.f33092b = fVar;
        this.f33091a = i10;
    }

    public final androidx.emoji2.text.flatbuffer.e a() {
        ThreadLocal threadLocal = f33090d;
        androidx.emoji2.text.flatbuffer.e eVar = (androidx.emoji2.text.flatbuffer.e) threadLocal.get();
        if (eVar == null) {
            eVar = new androidx.emoji2.text.flatbuffer.e();
            threadLocal.set(eVar);
        }
        this.f33092b.getMetadataList().list(eVar, this.f33091a);
        return eVar;
    }

    public void draw(@NonNull Canvas canvas, float f10, float f11, @NonNull Paint paint) {
        Typeface typefaceD = this.f33092b.d();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceD);
        canvas.drawText(this.f33092b.getEmojiCharArray(), this.f33091a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int getCodepointAt(int i10) {
        return a().codepoints(i10);
    }

    public int getCodepointsLength() {
        return a().codepointsLength();
    }

    public short getCompatAdded() {
        return a().compatAdded();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getHasGlyph() {
        return this.f33093c & 3;
    }

    public int getHeight() {
        return a().height();
    }

    public int getId() {
        return a().id();
    }

    public short getSdkAdded() {
        return a().sdkAdded();
    }

    @NonNull
    public Typeface getTypeface() {
        return this.f33092b.d();
    }

    public int getWidth() {
        return a().width();
    }

    public boolean isDefaultEmoji() {
        return a().emojiStyle();
    }

    public boolean isPreferredSystemRender() {
        return (this.f33093c & 4) > 0;
    }

    public void resetHasGlyphCache() {
        if (isPreferredSystemRender()) {
            this.f33093c = 4;
        } else {
            this.f33093c = 0;
        }
    }

    public void setExclusion(boolean z10) {
        int hasGlyph = getHasGlyph();
        if (z10) {
            this.f33093c = hasGlyph | 4;
        } else {
            this.f33093c = hasGlyph;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setHasGlyph(boolean z10) {
        int i10 = this.f33093c & 4;
        this.f33093c = z10 ? i10 | 2 : i10 | 1;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(getId()));
        sb2.append(", codepoints:");
        int codepointsLength = getCodepointsLength();
        for (int i10 = 0; i10 < codepointsLength; i10++) {
            sb2.append(Integer.toHexString(getCodepointAt(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
