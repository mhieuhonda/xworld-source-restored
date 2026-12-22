package pro.xworld.app.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;
import pro.xworld.app.WorldApplication;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SpanUtil {

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f41370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f41371b;

        public abstract Object a(f fVar, Object obj, CharSequence charSequence);

        public Object append(String str) {
            return a(this.f41370a, this, str);
        }

        public final void b(SpannableStringBuilder spannableStringBuilder, String str, e eVar, int i10) {
            if (i10 <= -1 || spannableStringBuilder == null || eVar == null || TextUtils.isEmpty(str) || str.length() + i10 <= 0) {
                return;
            }
            if (eVar.f41384h != 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.f41384h), i10, str.length() + i10, 33);
            }
            int i11 = eVar.f41383g;
            Typeface typeface = Typeface.DEFAULT;
            if (i11 != typeface.getStyle()) {
                spannableStringBuilder.setSpan(new StyleSpan(eVar.f41383g), i10, str.length() + i10, 33);
            } else if (eVar.f41382f != typeface) {
                spannableStringBuilder.setSpan(new StyleSpan(eVar.f41382f.getStyle()), i10, str.length() + i10, 33);
            }
            if (eVar.f41381e != -1) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(eVar.f41381e), i10, str.length() + i10, 33);
            }
            if (eVar.f41385i) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, str.length() + i10, 33);
            }
            if (eVar.f41387k) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, str.length() + i10, 33);
            }
            if (eVar.f41386j) {
                spannableStringBuilder.setSpan(new UrlSpanEx(str, eVar.f41389m, eVar.f41388l), i10, str.length() + i10, 33);
            }
            if (eVar.f41390n != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(eVar.f41390n), i10, str.length() + i10, 33);
            }
            if (eVar.f41391o != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(eVar.f41391o), i10, str.length() + i10, 33);
            }
            if (eVar.f41392p != null) {
                spannableStringBuilder.setSpan(new c(eVar.f41392p).setTextColor(eVar.f41384h).setNeedUnderLine(eVar.f41385i), i10, str.length() + i10, 33);
            }
            if (eVar.f41393q != 0) {
                try {
                    d dVar = new d(WorldApplication.INSTANCE.instance().getResources().getDrawable(eVar.f41393q));
                    dVar.setAequilate(eVar.f41394r);
                    dVar.setImagePadding(eVar.f41395s);
                    spannableStringBuilder.setSpan(dVar, i10, str.length() + i10, 17);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        public String getKeyWord() {
            return TextUtils.isEmpty(this.f41371b) ? "" : this.f41371b.toString();
        }

        public SpannableStringBuilder getSpannableStringBuilder(int i10) {
            append(null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f41370a.f41396a);
            if (i10 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), 0, this.f41370a.f41396a.length(), 33);
            }
            if (!TextUtils.isEmpty(this.f41370a.f41396a)) {
                int length = this.f41370a.f41396a.length();
                String strB = this.f41370a.b();
                for (e eVar : this.f41370a.f41397b) {
                    if (!TextUtils.isEmpty(eVar.getKeyWord())) {
                        if (eVar.f41380d) {
                            int iLastIndexOf = strB.lastIndexOf(eVar.getKeyWord());
                            if (iLastIndexOf < length && iLastIndexOf >= 0) {
                                b(spannableStringBuilder, eVar.getKeyWord(), eVar, iLastIndexOf);
                            }
                        } else {
                            int iIndexOf = strB.indexOf(eVar.getKeyWord());
                            if (iIndexOf >= 0) {
                                while (iIndexOf < length && iIndexOf >= 0) {
                                    b(spannableStringBuilder, eVar.getKeyWord(), eVar, iIndexOf);
                                    iIndexOf = eVar.f41379c ? -1 : strB.indexOf(eVar.getKeyWord(), iIndexOf + eVar.getKeyWord().length());
                                }
                            }
                        }
                    }
                }
            }
            return spannableStringBuilder;
        }

        public void into(TextView textView) {
            List<e> list;
            if (textView == null) {
                return;
            }
            textView.setText(getSpannableStringBuilder(textView.getCurrentTextColor()));
            f fVar = this.f41370a;
            if (fVar == null || (list = fVar.f41397b) == null) {
                return;
            }
            for (e eVar : list) {
                if (eVar.f41392p != null || eVar.f41386j) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        }

        public b(CharSequence charSequence, f fVar) {
            this.f41370a = fVar;
            this.f41371b = charSequence;
        }
    }

    public static class d extends ImageSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f41378c;

        public d(Drawable drawable) {
            super(drawable);
            this.f41376a = true;
            this.f41378c = new Rect();
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i15 = ((((fontMetricsInt.descent + i13) + i13) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
            canvas.save();
            canvas.translate(f10, i15);
            drawable.draw(canvas);
            canvas.restore();
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Drawable drawable = getDrawable();
            if (this.f41378c.isEmpty()) {
                this.f41378c.set(drawable.getBounds());
            }
            Rect bounds = drawable.getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                if (this.f41376a) {
                    float fAbs = (Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent)) / this.f41378c.height();
                    drawable.setBounds(0, 0, (int) (this.f41378c.width() * fAbs), (int) (this.f41378c.height() * fAbs));
                    bounds = drawable.getBounds();
                }
                int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i13 = (bounds.bottom - bounds.top) / 2;
                int i14 = i12 / 4;
                int i15 = i13 - i14;
                int i16 = -(i13 + i14);
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = i16;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
            return bounds.right + this.f41377b;
        }

        public d setAequilate(boolean z10) {
            this.f41376a = z10;
            return this;
        }

        public d setImagePadding(int i10) {
            this.f41377b = i10;
            return this;
        }
    }

    public static class e extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f41379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f41380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Typeface f41382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f41383g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f41384h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f41385i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f41386j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f41387k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View.OnClickListener f41388l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f41389m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f41390n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Layout.Alignment f41391o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public View.OnClickListener f41392p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f41393q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f41394r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f41395s;

        public e(CharSequence charSequence, f fVar) {
            super(charSequence, fVar);
            this.f41379c = false;
            this.f41380d = false;
            this.f41381e = -1;
            Typeface typeface = Typeface.DEFAULT;
            this.f41382f = typeface;
            this.f41383g = typeface.getStyle();
            this.f41384h = 0;
            this.f41385i = false;
            this.f41386j = false;
            this.f41387k = false;
            this.f41389m = -1;
            this.f41390n = -1;
            this.f41391o = null;
        }

        @Override // pro.xworld.app.utils.SpanUtil.b
        public /* bridge */ /* synthetic */ Object append(String str) {
            return super.append(str);
        }

        @Override // pro.xworld.app.utils.SpanUtil.b
        public /* bridge */ /* synthetic */ String getKeyWord() {
            return super.getKeyWord();
        }

        @Override // pro.xworld.app.utils.SpanUtil.b
        public /* bridge */ /* synthetic */ SpannableStringBuilder getSpannableStringBuilder(int i10) {
            return super.getSpannableStringBuilder(i10);
        }

        @Override // pro.xworld.app.utils.SpanUtil.b
        public /* bridge */ /* synthetic */ void into(TextView textView) {
            super.into(textView);
        }

        public e matchFirst(boolean z10) {
            this.f41379c = z10;
            return this;
        }

        public e matchLast(boolean z10) {
            this.f41380d = z10;
            return this;
        }

        public e setAequilate(boolean z10) {
            this.f41394r = z10;
            return this;
        }

        public e setBackgroundResourceColor(int i10) {
            this.f41390n = SpanUtil.getColor(i10);
            return this;
        }

        public e setDeleteLine(boolean z10) {
            this.f41387k = z10;
            return this;
        }

        public e setImageId(int i10) {
            this.f41393q = i10;
            return this;
        }

        public e setImagePadding(int i10) {
            this.f41395s = i10;
            return this;
        }

        public e setSpanClickListener(View.OnClickListener onClickListener) {
            this.f41392p = onClickListener;
            return this;
        }

        public e setTextColor(int i10) {
            this.f41384h = i10;
            return this;
        }

        public e setTextColorRes(int i10) {
            return setTextColor(SpanUtil.getColor(i10));
        }

        public e setTextGravity(Layout.Alignment alignment) {
            this.f41391o = alignment;
            return this;
        }

        public e setTextSize(int i10) {
            this.f41381e = SpanUtil.sp2px(i10);
            return this;
        }

        public e setTextStyle(Typeface typeface) {
            this.f41382f = typeface;
            return this;
        }

        public e setTextStyleD(int i10) {
            this.f41383g = i10;
            return this;
        }

        public e setUnderLine(boolean z10) {
            this.f41385i = z10;
            return this;
        }

        public e setUrl(boolean z10) {
            return setUrl(z10, null);
        }

        @Override // pro.xworld.app.utils.SpanUtil.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public e a(f fVar, e eVar, CharSequence charSequence) {
            return fVar.a(eVar, charSequence);
        }

        public e setUrl(boolean z10, View.OnClickListener onClickListener) {
            return setUrl(z10, -1, onClickListener);
        }

        public e setUrl(boolean z10, int i10, View.OnClickListener onClickListener) {
            this.f41386j = z10;
            this.f41389m = i10;
            this.f41388l = onClickListener;
            return this;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f41396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f41397b;

        public e a(e eVar, CharSequence charSequence) {
            e eVar2 = new e(charSequence, this);
            if (eVar != null) {
                this.f41397b.add(eVar);
            }
            return eVar2;
        }

        public e append(String str) {
            return a(null, str);
        }

        public String b() {
            return this.f41396a.toString();
        }

        public f(String str) {
            this.f41396a = TextUtils.isEmpty(str) ? "" : str;
            this.f41397b = new ArrayList();
        }
    }

    public static f create(CharSequence charSequence) {
        return new f(charSequence);
    }

    public static int getColor(int i10) {
        try {
            return ContextCompat.getColor(WorldApplication.INSTANCE.instance(), i10);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getString(int i10, Object... objArr) {
        if (i10 == 0) {
            return null;
        }
        return WorldApplication.INSTANCE.instance().getResources().getString(i10, objArr);
    }

    public static int sp2px(float f10) {
        return (int) TypedValue.applyDimension(1, f10, WorldApplication.INSTANCE.instance().getResources().getDisplayMetrics());
    }

    public static class UrlSpanEx extends URLSpan {
        int color;
        private View.OnClickListener mOnClickListener;

        public UrlSpanEx(String str) {
            super(str);
            this.color = -1;
        }

        public View.OnClickListener getOnClickListener() {
            return this.mOnClickListener;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.mOnClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            } else {
                super.onClick(view);
            }
        }

        public void setOnClickListener(View.OnClickListener onClickListener) {
            this.mOnClickListener = onClickListener;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            int i10 = this.color;
            if (i10 != -1) {
                textPaint.setColor(i10);
            }
            textPaint.setUnderlineText(false);
        }

        public UrlSpanEx(Parcel parcel) {
            super(parcel);
            this.color = -1;
        }

        public UrlSpanEx(String str, int i10) {
            super(str);
            this.color = i10;
        }

        public UrlSpanEx(String str, int i10, View.OnClickListener onClickListener) {
            super(str);
            this.color = i10;
            this.mOnClickListener = onClickListener;
        }

        public UrlSpanEx(Parcel parcel, int i10) {
            super(parcel);
            this.color = i10;
        }
    }

    public static class c extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f41374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View.OnClickListener f41375d;

        public c() {
            this.f41372a = -1;
            this.f41373b = -1;
        }

        public int getBackgroundColor() {
            return this.f41372a;
        }

        public View.OnClickListener getOnClickListener() {
            return this.f41375d;
        }

        public int getTextColor() {
            return this.f41373b;
        }

        public boolean isNeedUnderLine() {
            return this.f41374c;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f41375d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        public c setBackgroundColor(int i10) {
            this.f41372a = i10;
            return this;
        }

        public c setNeedUnderLine(boolean z10) {
            this.f41374c = z10;
            return this;
        }

        public c setOnClickListener(View.OnClickListener onClickListener) {
            this.f41375d = onClickListener;
            return this;
        }

        public c setTextColor(int i10) {
            this.f41373b = i10;
            return this;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(this.f41374c);
            int i10 = this.f41372a;
            if (i10 == -1 && (i10 = this.f41373b) == -1) {
                i10 = textPaint.linkColor;
            }
            textPaint.setColor(i10);
        }

        public c(View.OnClickListener onClickListener) {
            this.f41372a = -1;
            this.f41373b = -1;
            this.f41375d = onClickListener;
        }

        public c(int i10) {
            this(i10, true);
        }

        public c(int i10, boolean z10) {
            this(i10, -1, z10);
        }

        public c(int i10, int i11, boolean z10) {
            this.f41372a = i10;
            this.f41373b = i11;
            this.f41374c = z10;
        }
    }
}
