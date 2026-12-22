package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f10287a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10288b = VerticalPaddings(0, 0);

    public static final long VerticalPaddings(int i10, int i11) {
        return b1.m3302constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    public static final Paint.FontMetricsInt a(TextLayout textLayout, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, l4.h[] hVarArr) {
        int lineCount = textLayout.getLineCount() - 1;
        if (textLayout.getLayout().getLineStart(lineCount) != textLayout.getLayout().getLineEnd(lineCount)) {
            return null;
        }
        if (hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        l4.h hVar = (l4.h) kotlin.collections.z.first(hVarArr);
        spannableString.setSpan(hVar.copy$ui_text_release(0, spannableString.length(), (lineCount == 0 || !hVar.getTrimLastLineBottom()) ? hVar.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutCreate$default = e0.create$default(e0.INSTANCE, spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, null, 0, null, 0, 0.0f, 0.0f, 0, textLayout.getIncludePadding(), textLayout.getFallbackLineSpacing(), 0, 0, 0, 0, null, null, 2072512, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutCreate$default.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutCreate$default.getLineDescent(0);
        fontMetricsInt.top = staticLayoutCreate$default.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutCreate$default.getLineBottom(0);
        return fontMetricsInt;
    }

    public static final long b(TextLayout textLayout, l4.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (l4.h hVar : hVarArr) {
            if (hVar.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.getFirstAscentDiff()));
            }
            if (hVar.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f10288b : VerticalPaddings(iMax, iMax2);
    }

    public static final l4.h[] c(TextLayout textLayout) {
        if (!(textLayout.getText() instanceof Spanned)) {
            return new l4.h[0];
        }
        CharSequence text = textLayout.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        l4.h[] hVarArr = (l4.h[]) ((Spanned) text).getSpans(0, textLayout.getText().length(), l4.h.class);
        return hVarArr.length == 0 ? new l4.h[0] : hVarArr;
    }

    public static final long d(TextLayout textLayout) {
        if (textLayout.getIncludePadding() || textLayout.isFallbackLinespacingApplied$ui_text_release()) {
            return f10288b;
        }
        TextPaint paint = textLayout.getLayout().getPaint();
        CharSequence text = textLayout.getLayout().getText();
        Rect charSequenceBounds = q.getCharSequenceBounds(paint, text, textLayout.getLayout().getLineStart(0), textLayout.getLayout().getLineEnd(0));
        int lineAscent = textLayout.getLayout().getLineAscent(0);
        int i10 = charSequenceBounds.top;
        int topPadding = i10 < lineAscent ? lineAscent - i10 : textLayout.getLayout().getTopPadding();
        if (textLayout.getLineCount() != 1) {
            int lineCount = textLayout.getLineCount() - 1;
            charSequenceBounds = q.getCharSequenceBounds(paint, text, textLayout.getLayout().getLineStart(lineCount), textLayout.getLayout().getLineEnd(lineCount));
        }
        int lineDescent = textLayout.getLayout().getLineDescent(textLayout.getLineCount() - 1);
        int i11 = charSequenceBounds.bottom;
        int bottomPadding = i11 > lineDescent ? i11 - lineDescent : textLayout.getLayout().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f10288b : VerticalPaddings(topPadding, bottomPadding);
    }

    @NotNull
    public static final TextDirectionHeuristic getTextDirectionHeuristic(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }

    public static final boolean isLineEllipsized(@NotNull Layout layout, int i10) {
        return layout.getEllipsisCount(i10) > 0;
    }
}
