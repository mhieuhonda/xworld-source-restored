package pro.xworld.app.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import pro.xworld.app.R$string;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
public class ExpandableTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeSizeSpan f43128c;

    public static class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43129a;

        public a(String str) {
            this.f43129a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            TextView textView = (TextView) view;
            textView.setMaxLines(100);
            textView.setText(this.f43129a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#989898"));
            textPaint.setUnderlineText(false);
        }
    }

    public ExpandableTextView(Context context) {
        super(context);
    }

    public final void a() {
        if (TextUtils.isEmpty(this.f43126a)) {
            this.f43126a = getResources().getString(R$string.expandable_text_prompt);
        }
        this.f43127b = "… " + this.f43126a;
        this.f43128c = new RelativeSizeSpan(0.86f);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandableTextView);
        this.f43126a = typedArrayObtainStyledAttributes.getString(R$styleable.ExpandableTextView_prompt);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int lineCount;
        super.onLayout(z10, i10, i11, i12, i13);
        Layout layout = getLayout();
        if (layout == null || (lineCount = layout.getLineCount()) <= 0) {
            return;
        }
        int i14 = lineCount - 1;
        int lineVisibleEnd = layout.getLineVisibleEnd(i14);
        int ellipsisCount = layout.getEllipsisCount(i14);
        String string = getText().toString();
        int length = ((lineVisibleEnd - ellipsisCount) - this.f43127b.length()) - 3;
        if (ellipsisCount <= 0 || length <= 0 || length > string.length()) {
            return;
        }
        a aVar = new a(string);
        String strConcat = string.substring(0, length).concat(this.f43127b);
        SpannableString spannableString = new SpannableString(strConcat);
        int length2 = strConcat.length() - this.f43126a.length();
        int length3 = strConcat.length();
        if (length2 >= 0) {
            spannableString.setSpan(aVar, length2, length3, 17);
            spannableString.setSpan(this.f43128c, length2, length3, 17);
            setMovementMethod(LinkMovementMethod.getInstance());
            setFocusable(false);
            setClickable(false);
            setLongClickable(false);
            setHighlightColor(0);
            setText(spannableString);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(getText());
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int totalPaddingLeft = x10 - getTotalPaddingLeft();
            int totalPaddingTop = y10 - getTotalPaddingTop();
            int scrollX = totalPaddingLeft + getScrollX();
            int scrollY = totalPaddingTop + getScrollY();
            Layout layout = getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableNewSpannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                if (action == 1) {
                    clickableSpanArr[0].onClick(this);
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        a();
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
        a();
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b(context, attributeSet);
        a();
    }
}
