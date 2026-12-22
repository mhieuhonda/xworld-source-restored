package pro.xworld.app.utils;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes8.dex */
public class i2 {

    public class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f41471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f41472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SpannableString f41473c;

        public a(TextView textView, CharSequence charSequence, SpannableString spannableString) {
            this.f41471a = textView;
            this.f41472b = charSequence;
            this.f41473c = spannableString;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f41471a.removeOnLayoutChangeListener(this);
            CharSequence charSequenceB = i2.b(this.f41471a, this.f41472b, this.f41473c);
            if (charSequenceB != null) {
                this.f41471a.setText(charSequenceB);
            }
        }
    }

    public static CharSequence b(TextView textView, CharSequence charSequence, SpannableString spannableString) {
        int maxLines;
        StaticLayout staticLayout = new StaticLayout(charSequence, textView.getPaint(), textView.getWidth(), Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), true);
        int lineCount = staticLayout.getLineCount();
        if (lineCount <= 0 || lineCount <= (maxLines = textView.getMaxLines())) {
            return null;
        }
        String string = spannableString.toString();
        int i10 = maxLines - 1;
        int lineVisibleEnd = ((staticLayout.getLineVisibleEnd(i10) - staticLayout.getEllipsisCount(i10)) - string.length()) - 3;
        if (lineVisibleEnd <= 0 || lineVisibleEnd > charSequence.length()) {
            return null;
        }
        int length = string.length() + lineVisibleEnd;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        SpannableStringBuilder spannableStringBuilderDelete = spannableStringBuilder.delete(lineVisibleEnd, spannableStringBuilder.length());
        spannableStringBuilderDelete.append((CharSequence) string);
        int length2 = length - string.length();
        spannableStringBuilderDelete.toString();
        if (length2 < 0) {
            return null;
        }
        for (Object obj : spannableString.getSpans(0, spannableString.length(), Object.class)) {
            spannableStringBuilderDelete.setSpan(obj, spannableString.getSpanStart(obj) + length2, spannableString.getSpanEnd(obj) + length2, spannableString.getSpanFlags(obj));
        }
        return spannableStringBuilderDelete;
    }

    public static void setTextWithEllipsis(TextView textView, CharSequence charSequence, SpannableString spannableString) {
        textView.setText(charSequence);
        textView.addOnLayoutChangeListener(new a(textView, charSequence, spannableString));
    }
}
