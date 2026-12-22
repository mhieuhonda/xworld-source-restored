package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes3.dex */
public class b implements c.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f13688b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f13689a;

    public b() {
        TextPaint textPaint = new TextPaint();
        this.f13689a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    public static StringBuilder a() {
        ThreadLocal threadLocal = f13688b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.c.e
    public boolean hasGlyph(@NonNull CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbA = a();
        sbA.setLength(0);
        while (i10 < i11) {
            sbA.append(charSequence.charAt(i10));
            i10++;
        }
        return androidx.core.graphics.e.hasGlyph(this.f13689a, sbA.toString());
    }
}
