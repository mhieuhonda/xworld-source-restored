package com.alphawallet.app.util;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StyledStringBuilder extends SpannableStringBuilder {
    private final List<SpanType> spanners = new ArrayList();
    private int startGroup = -1;
    private int startIndex;

    public void applyStyles() {
        for (SpanType spanType : this.spanners) {
            Object obj = spanType.style;
            if (obj == null) {
                obj = spanType.styleColour;
            }
            setSpan(obj, spanType.begin, spanType.end, 34);
        }
    }

    public SpannableStringBuilder setColor(int i10) {
        int i11 = this.startGroup;
        if (i11 == -1) {
            i11 = this.startIndex;
        }
        this.spanners.add(new SpanType(i11, length(), new ForegroundColorSpan(i10)));
        this.startGroup = -1;
        return this;
    }

    public SpannableStringBuilder setStyle(StyleSpan styleSpan) {
        int i10 = this.startGroup;
        if (i10 == -1) {
            i10 = this.startIndex;
        }
        this.spanners.add(new SpanType(i10, length(), styleSpan));
        this.startGroup = -1;
        return this;
    }

    public SpannableStringBuilder startStyleGroup() {
        this.startGroup = length();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        this.startIndex = length();
        return super.append(charSequence);
    }

    public static class SpanType {
        int begin;
        int end;
        StyleSpan style;
        ForegroundColorSpan styleColour;

        public SpanType(int i10, int i11, StyleSpan styleSpan) {
            this.begin = i10;
            this.end = i11;
            this.style = styleSpan;
            this.styleColour = null;
        }

        public SpanType(int i10, int i11, ForegroundColorSpan foregroundColorSpan) {
            this.begin = i10;
            this.end = i11;
            this.style = null;
            this.styleColour = foregroundColorSpan;
        }
    }
}
