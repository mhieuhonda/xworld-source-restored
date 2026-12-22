package pro.xworld.app.widget.rich;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import pro.xworld.app.R$drawable;
import pro.xworld.app.net.bean.rich.RichTextContent;

/* JADX INFO: loaded from: classes8.dex */
public class RichTextContentView extends LinearLayout {
    public int LIST_MARGIN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RichTextView f43240c;

    public RichTextContentView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        setOrientation(1);
        this.LIST_MARGIN = (int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics());
    }

    public ColorStateList getTextColors() {
        if (getChildCount() == 0) {
            return null;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof TextView) {
            return ((TextView) childAt).getTextColors();
        }
        return null;
    }

    public float getTextSize() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof TextView) {
            return ((TextView) childAt).getTextSize();
        }
        return 0.0f;
    }

    public void setTextColor(int i10) {
        this.f43239b = i10;
    }

    public void setTextSize(int i10) {
        this.f43238a = i10;
    }

    public void show(RichTextContent richTextContent) {
        RichTextContent.RichText[] data = richTextContent.getData();
        if (data == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.f43240c == null) {
            RichTextView richTextView = new RichTextView(getContext());
            this.f43240c = richTextView;
            addView(richTextView, new LinearLayout.LayoutParams(-1, -2));
        }
        this.f43240c.setRichTexts(data);
        if (RichTextContent.RichTextFormat.ALT == richTextContent.getFormat()) {
            this.f43240c.setGravity(1);
            this.f43240c.setTextColor(Color.parseColor("#989898"));
        } else {
            this.f43240c.setGravity(3);
            int i10 = this.f43239b;
            if (i10 != 0) {
                this.f43240c.setTextColor(i10);
            } else {
                this.f43240c.setTextColor(RichTextView.NORMAL_COLOR);
            }
        }
        if (RichTextContent.RichTextFormat.BLOCKQUOTE == richTextContent.getFormat()) {
            this.f43240c.setBackgroundResource(R$drawable.bg_rich_blockquote);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
            this.f43240c.setPadding((int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()), iApplyDimension, (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()), iApplyDimension);
        } else {
            this.f43240c.setBackgroundColor(0);
            this.f43240c.setPadding(0, 0, 0, 0);
        }
        if (RichTextContent.RichTextFormat.H2 == richTextContent.getFormat()) {
            this.f43240c.setTextSize(16.0f);
            this.f43240c.getPaint().setFlags(33);
            return;
        }
        int i11 = this.f43238a;
        if (i11 > 0) {
            this.f43240c.setTextSize(i11);
        } else {
            this.f43240c.setTextSize(15.0f);
        }
        this.f43240c.getPaint().setFlags(1);
    }

    public RichTextContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public RichTextContentView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }
}
