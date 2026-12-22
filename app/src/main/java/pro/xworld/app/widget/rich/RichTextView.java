package pro.xworld.app.widget.rich;

import android.content.Context;
import android.graphics.Color;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.rich.RichTextContent;
import pro.xworld.app.utils.f;

/* JADX INFO: loaded from: classes8.dex */
public class RichTextView extends TextView {
    public static final int NORMAL_COLOR = Color.parseColor("#121722");
    public static final int NORMAL_SIZE = 15;

    public class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TextView textView = (TextView) view;
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(textView.getText());
            int action = motionEvent.getAction();
            if (action == 1 || action == 0) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                int totalPaddingLeft = x10 - textView.getTotalPaddingLeft();
                int totalPaddingTop = y10 - textView.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + textView.getScrollX();
                int scrollY = totalPaddingTop + textView.getScrollY();
                Layout layout = textView.getLayout();
                int lineForVertical = layout.getLineForVertical(scrollY);
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
                int lineEnd = layout.getLineEnd(lineForVertical);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableNewSpannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0 && lineEnd != offsetForHorizontal) {
                    if (action == 1) {
                        clickableSpanArr[0].onClick(textView);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static class b extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43242b = Color.parseColor("#3474F8");

        public b(String str) {
            this.f43241a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            f.showLink(view.getContext(), this.f43241a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f43242b);
            textPaint.setUnderlineText(false);
        }
    }

    public RichTextView(Context context) {
        super(context);
        a();
    }

    public static void setTextLinkClick(TextView textView) {
        textView.setOnTouchListener(new a());
    }

    public final void a() {
        setTextSize(15.0f);
        setTextColor(NORMAL_COLOR);
        setLineSpacing(TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics()), 1.0f);
    }

    public void setRichTexts(RichTextContent.RichText[] richTextArr) {
        Object[] objArr;
        if (richTextArr == null) {
            setText("");
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = richTextArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            RichTextContent.RichText richText = richTextArr[i11];
            if (richText.getContent() != null) {
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) richText.getContent());
                int length3 = spannableStringBuilder.length();
                RichTextContent.RichTextStyle[] styles = richText.getStyles();
                if (styles != null) {
                    int length4 = styles.length;
                    int i12 = i10;
                    while (i12 < length4) {
                        RichTextContent.RichTextStyle richTextStyle = styles[i12];
                        if (RichTextContent.RichTextStyle.STRONG == richTextStyle) {
                            objArr = new Object[1];
                            objArr[i10] = new StyleSpan(1);
                        } else if (RichTextContent.RichTextStyle.ITALIC == richTextStyle) {
                            objArr = new Object[1];
                            objArr[i10] = new StyleSpan(2);
                        } else if (RichTextContent.RichTextStyle.UNDERLINE == richTextStyle) {
                            objArr = new Object[1];
                            objArr[i10] = new UnderlineSpan();
                        } else if (RichTextContent.RichTextStyle.STRIKETHROUGH == richTextStyle) {
                            objArr = new Object[1];
                            objArr[i10] = new StrikethroughSpan();
                        } else if (RichTextContent.RichTextStyle.HYPERLINK == richTextStyle) {
                            Object[] objArr2 = new Object[1];
                            objArr2[i10] = new b(richText.getHyperLink());
                            setTextLinkClick(this);
                            objArr = objArr2;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            int length5 = objArr.length;
                            for (int i13 = i10; i13 < length5; i13++) {
                                spannableStringBuilder.setSpan(objArr[i13], length2, length3, 17);
                            }
                        }
                        i12++;
                        i10 = 0;
                    }
                }
            }
            i11++;
            i10 = 0;
        }
        setText(spannableStringBuilder);
    }

    public RichTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public RichTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }
}
