package pro.xworld.app.utils;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.QuoteSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e2 {

    public static final class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f41443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f41444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f41445c;

        public a(Function0 function0, int i10, boolean z10) {
            this.f41443a = function0;
            this.f41444b = i10;
            this.f41445c = z10;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.f41443a.invoke();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            ds.setColor(this.f41444b);
            ds.setUnderlineText(this.f41445c);
        }
    }

    @NotNull
    public static final CharSequence alignSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, @NotNull Layout.Alignment align) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(align, "align");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(align), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView alignSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, Layout.Alignment alignment, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return alignSpan(textView, charSequence, charSequence2, intRange, alignment);
    }

    public static final TextView appendAlignSpan(TextView textView, String str, @NotNull Layout.Alignment align) {
        Intrinsics.checkNotNullParameter(align, "align");
        if (str != null && textView != null) {
            textView.append(alignSpan(str, new IntRange(0, str.length()), align));
        }
        return textView;
    }

    public static final TextView appendBackgroundColorIntSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(backgroundColorSpan(str, new IntRange(0, str.length()), i10));
        }
        return textView;
    }

    public static final TextView appendBackgroundColorSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(backgroundColorSpan(str, new IntRange(0, str.length()), textView.getResources().getColor(i10, null)));
        }
        return textView;
    }

    public static final TextView appendClickIntSpan(TextView textView, String str, int i10, boolean z10, @NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (str != null && textView != null) {
            textView.append(clickSpan(str, new IntRange(0, str.length()), i10, z10, clickAction));
        }
        return textView;
    }

    public static /* synthetic */ TextView appendClickIntSpan$default(TextView textView, String str, int i10, boolean z10, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return appendClickIntSpan(textView, str, i10, z10, function0);
    }

    public static final TextView appendClickSpan(TextView textView, String str, int i10, boolean z10, @NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (str != null && textView != null) {
            textView.append(clickSpan(str, new IntRange(0, str.length()), textView.getResources().getColor(i10, null), z10, clickAction));
        }
        return textView;
    }

    public static /* synthetic */ TextView appendClickSpan$default(TextView textView, String str, int i10, boolean z10, Function0 function0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return appendClickSpan(textView, str, i10, z10, function0);
    }

    public static final TextView appendFontSpan(TextView textView, String str, @NotNull String font) {
        Intrinsics.checkNotNullParameter(font, "font");
        if (str != null && textView != null) {
            textView.append(fontSpan(str, new IntRange(0, str.length()), font));
        }
        return textView;
    }

    public static final TextView appendForegroundColorIntSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(foregroundColorSpan(str, new IntRange(0, str.length()), i10));
        }
        return textView;
    }

    public static final TextView appendForegroundColorSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(foregroundColorSpan(str, new IntRange(0, str.length()), textView.getResources().getColor(i10, null)));
        }
        return textView;
    }

    public static final TextView appendProportionSpan(TextView textView, String str, float f10) {
        if (str != null && textView != null) {
            textView.append(proportionSpan(str, new IntRange(0, str.length()), f10));
        }
        return textView;
    }

    public static final TextView appendProportionXSpan(TextView textView, String str, float f10) {
        if (str != null && textView != null) {
            textView.append(proportionXSpan(str, new IntRange(0, str.length()), f10));
        }
        return textView;
    }

    public static final TextView appendQuoteColorIntSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(quoteColorSpan(str, new IntRange(0, str.length()), i10));
        }
        return textView;
    }

    public static final TextView appendQuoteColorSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(quoteColorSpan(str, new IntRange(0, str.length()), textView.getResources().getColor(i10, null)));
        }
        return textView;
    }

    public static final TextView appendSizeSpan(TextView textView, String str, float f10) {
        if (str != null && textView != null) {
            textView.append(sizeSpan(str, new IntRange(0, str.length()), f2.INSTANCE.dp2px(f10)));
        }
        return textView;
    }

    public static final TextView appendStrikethroughSpan(TextView textView, String str) {
        if (str != null && textView != null) {
            textView.append(strikethroughSpan(str, new IntRange(0, str.length())));
        }
        return textView;
    }

    public static final TextView appendSubscriptSpan(TextView textView, String str) {
        if (str != null && textView != null) {
            textView.append(subscriptSpan(str, new IntRange(0, str.length())));
        }
        return textView;
    }

    public static final TextView appendSuperscriptSpan(TextView textView, String str) {
        if (str != null && textView != null) {
            textView.append(superscriptSpan(str, new IntRange(0, str.length())));
        }
        return textView;
    }

    public static final TextView appendTypeSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(typeSpan(str, new IntRange(0, str.length()), i10));
        }
        return textView;
    }

    public static final TextView appendUnderlineSpan(TextView textView, String str) {
        if (str != null && textView != null) {
            textView.append(underlineSpan(str, new IntRange(0, str.length())));
        }
        return textView;
    }

    public static final TextView appendUrlSpan(TextView textView, String str, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (str != null && textView != null) {
            textView.append(urlSpan(str, new IntRange(0, str.length()), url));
        }
        return textView;
    }

    public static final TextView backgroundColorIntSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(backgroundColorSpan(charSequence, intRange, i10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(backgroundColorSpan(charSequence, range(charSequence, charSequence2), i10));
            }
        }
        return textView;
    }

    public static /* synthetic */ TextView backgroundColorIntSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return backgroundColorIntSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    @NotNull
    public static final CharSequence backgroundColorSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new BackgroundColorSpan(i10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ CharSequence backgroundColorSpan$default(CharSequence charSequence, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        return backgroundColorSpan(charSequence, intRange, i10);
    }

    public static final TextView clickIntSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, boolean z10, @NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
                textView.setText(clickSpan(charSequence, intRange, i10, z10, clickAction));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(clickSpan(charSequence, range(charSequence, charSequence2), i10, z10, clickAction));
            }
        }
        return textView;
    }

    public static /* synthetic */ TextView clickIntSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, boolean z10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        if ((i11 & 8) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        return clickIntSpan(textView, charSequence, charSequence2, intRange, i10, z10, function0);
    }

    @NotNull
    public static final CharSequence clickSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10, boolean z10, @NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new a(clickAction, i10, z10), range.getFirst(), range.getLast(), 33);
        return spannableString;
    }

    public static /* synthetic */ CharSequence clickSpan$default(CharSequence charSequence, IntRange intRange, int i10, boolean z10, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return clickSpan(charSequence, intRange, i10, z10, function0);
    }

    @NotNull
    public static final CharSequence fontSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, @NotNull String font) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(font, "font");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new TypefaceSpan(font), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView fontSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return fontSpan(textView, charSequence, charSequence2, intRange, str);
    }

    public static final TextView foregroundColorIntSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(foregroundColorSpan(charSequence, intRange, i10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(foregroundColorSpan(charSequence, range(charSequence, charSequence2), i10));
            }
        }
        return textView;
    }

    public static /* synthetic */ TextView foregroundColorIntSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return foregroundColorIntSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    @NotNull
    public static final CharSequence foregroundColorSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ CharSequence foregroundColorSpan$default(CharSequence charSequence, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        return foregroundColorSpan(charSequence, intRange, i10);
    }

    public static final boolean isNotNullOrEmpty(CharSequence charSequence) {
        return !(charSequence == null || charSequence.length() == 0);
    }

    @NotNull
    public static final CharSequence proportionSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, float f10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(f10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView proportionSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return proportionSpan(textView, charSequence, charSequence2, intRange, f10);
    }

    @NotNull
    public static final CharSequence proportionXSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, float f10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ScaleXSpan(f10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView proportionXSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return proportionXSpan(textView, charSequence, charSequence2, intRange, f10);
    }

    public static final TextView quoteColorIntSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(quoteColorSpan(charSequence, intRange, i10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(quoteColorSpan(charSequence, range(charSequence, charSequence2), i10));
            }
        }
        return textView;
    }

    public static /* synthetic */ TextView quoteColorIntSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return quoteColorIntSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    @NotNull
    public static final CharSequence quoteColorSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new QuoteSpan(i10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ CharSequence quoteColorSpan$default(CharSequence charSequence, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = y4.a.CATEGORY_MASK;
        }
        return quoteColorSpan(charSequence, intRange, i10);
    }

    @NotNull
    public static final IntRange range(@NotNull CharSequence charSequence, @NotNull CharSequence target) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        int iIndexOf$default = kotlin.text.e0.indexOf$default(charSequence, target.toString(), 0, false, 6, (Object) null);
        return new IntRange(iIndexOf$default, target.length() + iIndexOf$default);
    }

    @NotNull
    public static final CharSequence sizeSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView sizeSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return sizeSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    @NotNull
    public static final CharSequence strikethroughSpan(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new StrikethroughSpan(), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView strikethroughSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return strikethroughSpan(textView, charSequence, charSequence2, intRange);
    }

    @NotNull
    public static final CharSequence subscriptSpan(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new SubscriptSpan(), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView subscriptSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return subscriptSpan(textView, charSequence, charSequence2, intRange);
    }

    @NotNull
    public static final CharSequence superscriptSpan(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new SuperscriptSpan(), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView superscriptSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return superscriptSpan(textView, charSequence, charSequence2, intRange);
    }

    @NotNull
    public static final CharSequence typeSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new StyleSpan(i10), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView typeSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return typeSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    @NotNull
    public static final CharSequence underlineSpan(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new UnderlineSpan(), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView underlineSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return underlineSpan(textView, charSequence, charSequence2, intRange);
    }

    @NotNull
    public static final CharSequence urlSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, @NotNull String url) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(url, "url");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new URLSpan(url), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ TextView urlSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return urlSpan(textView, charSequence, charSequence2, intRange, str);
    }

    public static final TextView appendFontSpan(TextView textView, String str, @NotNull Typeface font) {
        Intrinsics.checkNotNullParameter(font, "font");
        if (str != null && textView != null) {
            textView.append(fontSpan(str, new IntRange(0, str.length()), font));
        }
        return textView;
    }

    public static final TextView appendSizeSpan(TextView textView, String str, int i10) {
        if (str != null && textView != null) {
            textView.append(sizeSpan(str, new IntRange(0, str.length()), textView.getResources().getDimensionPixelSize(i10)));
        }
        return textView;
    }

    public static /* synthetic */ TextView backgroundColorSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return backgroundColorSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    public static /* synthetic */ TextView clickSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, boolean z10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        return clickSpan(textView, charSequence, charSequence2, intRange, i10, z10, function0);
    }

    public static /* synthetic */ TextView foregroundColorSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return foregroundColorSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    public static /* synthetic */ TextView quoteColorSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i11 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i11 & 4) != 0) {
            intRange = null;
        }
        return quoteColorSpan(textView, charSequence, charSequence2, intRange, i10);
    }

    public static final TextView alignSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, @NotNull Layout.Alignment align) {
        Intrinsics.checkNotNullParameter(align, "align");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(alignSpan(charSequence, intRange, align));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(alignSpan(charSequence, range(charSequence, charSequence2), align));
            }
        }
        return textView;
    }

    public static final TextView backgroundColorSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(backgroundColorSpan(charSequence, intRange, textView.getResources().getColor(i10, null)));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(backgroundColorSpan(charSequence, range(charSequence, charSequence2), textView.getResources().getColor(i10, null)));
            }
        }
        return textView;
    }

    @NotNull
    public static final CharSequence fontSpan(@NotNull CharSequence charSequence, @NotNull IntRange range, @NotNull Typeface font) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(font, "font");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(d2.a(font), range.getFirst(), range.getLast(), 33);
        return spannableStringBuilder;
    }

    public static final TextView foregroundColorSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(foregroundColorSpan(charSequence, intRange, textView.getResources().getColor(i10, null)));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(foregroundColorSpan(charSequence, range(charSequence, charSequence2), textView.getResources().getColor(i10, null)));
            }
        }
        return textView;
    }

    public static final TextView proportionSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(proportionSpan(charSequence, intRange, f10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(proportionSpan(charSequence, range(charSequence, charSequence2), f10));
            }
        }
        return textView;
    }

    public static final TextView proportionXSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(proportionXSpan(charSequence, intRange, f10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(proportionXSpan(charSequence, range(charSequence, charSequence2), f10));
            }
        }
        return textView;
    }

    public static final TextView quoteColorSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(quoteColorSpan(charSequence, intRange, textView.getResources().getColor(i10, null)));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(quoteColorSpan(charSequence, range(charSequence, charSequence2), textView.getResources().getColor(i10, null)));
            }
        }
        return textView;
    }

    public static final TextView sizeSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && (((charSequence2 != null && charSequence2.length() != 0) || intRange != null) && i10 != 0)) {
            if (intRange != null) {
                textView.setText(sizeSpan(charSequence, intRange, textView.getResources().getDimensionPixelSize(i10)));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(sizeSpan(charSequence, range(charSequence, charSequence2), textView.getResources().getDimensionPixelSize(i10)));
            }
        }
        return textView;
    }

    public static final TextView strikethroughSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(strikethroughSpan(charSequence, intRange));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(strikethroughSpan(charSequence, range(charSequence, charSequence2)));
            }
        }
        return textView;
    }

    public static final TextView subscriptSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(subscriptSpan(charSequence, intRange));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(subscriptSpan(charSequence, range(charSequence, charSequence2)));
            }
        }
        return textView;
    }

    public static final TextView superscriptSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(superscriptSpan(charSequence, intRange));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(superscriptSpan(charSequence, range(charSequence, charSequence2)));
            }
        }
        return textView;
    }

    public static final TextView typeSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(typeSpan(charSequence, intRange, i10));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(typeSpan(charSequence, range(charSequence, charSequence2), i10));
            }
        }
        return textView;
    }

    public static final TextView underlineSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange) {
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(underlineSpan(charSequence, intRange));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(underlineSpan(charSequence, range(charSequence, charSequence2)));
            }
        }
        return textView;
    }

    public static final TextView urlSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setText(urlSpan(charSequence, intRange, url));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(urlSpan(charSequence, range(charSequence, charSequence2), url));
            }
        }
        return textView;
    }

    public static final TextView clickSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, int i10, boolean z10, @NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
                textView.setText(clickSpan(charSequence, intRange, textView.getResources().getColor(i10, null), z10, clickAction));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(clickSpan(charSequence, range(charSequence, charSequence2), textView.getResources().getColor(i10, null), z10, clickAction));
            }
        }
        return textView;
    }

    public static /* synthetic */ TextView fontSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, Typeface typeface, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return fontSpan(textView, charSequence, charSequence2, intRange, typeface);
    }

    public static /* synthetic */ TextView sizeSpan$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = textView != null ? textView.getText() : null;
        }
        if ((i10 & 2) != 0) {
            charSequence2 = textView != null ? textView.getText() : null;
        }
        if ((i10 & 4) != 0) {
            intRange = null;
        }
        return sizeSpan(textView, charSequence, charSequence2, intRange, f10);
    }

    public static final TextView fontSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, @NotNull String font) {
        Intrinsics.checkNotNullParameter(font, "font");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(fontSpan(charSequence, intRange, font));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(fontSpan(charSequence, range(charSequence, charSequence2), font));
            }
        }
        return textView;
    }

    public static final TextView sizeSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, float f10) {
        if (textView == null) {
            return null;
        }
        if (charSequence == null || charSequence.length() == 0 || (((charSequence2 == null || charSequence2.length() == 0) && intRange == null) || f10 == 0.0f)) {
            return textView;
        }
        if (intRange != null) {
            textView.setText(sizeSpan(charSequence, intRange, f2.INSTANCE.dp2px(f10)));
            return textView;
        }
        if (isNotNullOrEmpty(charSequence2)) {
            Intrinsics.checkNotNull(charSequence2);
            textView.setText(sizeSpan(charSequence, range(charSequence, charSequence2), f2.INSTANCE.dp2px(f10)));
        }
        return textView;
    }

    public static final TextView fontSpan(TextView textView, CharSequence charSequence, CharSequence charSequence2, IntRange intRange, @NotNull Typeface font) {
        Intrinsics.checkNotNullParameter(font, "font");
        if (textView == null) {
            return null;
        }
        if (charSequence != null && charSequence.length() != 0 && ((charSequence2 != null && charSequence2.length() != 0) || intRange != null)) {
            if (intRange != null) {
                textView.setText(fontSpan(charSequence, intRange, font));
                return textView;
            }
            if (isNotNullOrEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                textView.setText(fontSpan(charSequence, range(charSequence, charSequence2), font));
            }
        }
        return textView;
    }
}
