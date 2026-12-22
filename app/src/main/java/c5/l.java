package c5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class l implements Spannable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f16437e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Executor f16438f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spannable f16439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f16440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f16441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PrecomputedText f16442d;

    public static class c extends FutureTask {

        public static class a implements Callable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public b f16452a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public CharSequence f16453b;

            public a(b bVar, CharSequence charSequence) {
                this.f16452a = bVar;
                this.f16453b = charSequence;
            }

            @Override // java.util.concurrent.Callable
            public l call() throws Exception {
                return l.create(this.f16453b, this.f16452a);
            }
        }

        public c(b bVar, CharSequence charSequence) {
            super(new a(bVar, charSequence));
        }
    }

    public l(CharSequence charSequence, b bVar, int[] iArr) {
        this.f16439a = new SpannableString(charSequence);
        this.f16440b = bVar;
        this.f16441c = iArr;
        this.f16442d = null;
    }

    @SuppressLint({"WrongConstant"})
    public static l create(@NonNull CharSequence charSequence, @NonNull b bVar) {
        PrecomputedText.Params params;
        androidx.core.util.i.checkNotNull(charSequence);
        androidx.core.util.i.checkNotNull(bVar);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params = bVar.f16447e) != null) {
                return new l(PrecomputedText.create(charSequence, params), bVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i10 = 0;
            while (i10 < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i10, length);
                i10 = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i10));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), bVar.getTextPaint(), Integer.MAX_VALUE).setBreakStrategy(bVar.getBreakStrategy()).setHyphenationFrequency(bVar.getHyphenationFrequency()).setTextDirection(bVar.getTextDirection()).build();
            return new l(charSequence, bVar, iArr);
        } finally {
            Trace.endSection();
        }
    }

    public static Future<l> getTextFuture(@NonNull CharSequence charSequence, @NonNull b bVar, Executor executor) {
        c cVar = new c(bVar, charSequence);
        if (executor == null) {
            synchronized (f16437e) {
                try {
                    if (f16438f == null) {
                        f16438f = Executors.newFixedThreadPool(1);
                    }
                    executor = f16438f;
                } finally {
                }
            }
        }
        executor.execute(cVar);
        return cVar;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f16439a.charAt(i10);
    }

    public int getParagraphCount() {
        return Build.VERSION.SDK_INT >= 29 ? this.f16442d.getParagraphCount() : this.f16441c.length;
    }

    public int getParagraphEnd(int i10) {
        androidx.core.util.i.checkArgumentInRange(i10, 0, getParagraphCount(), "paraIndex");
        return Build.VERSION.SDK_INT >= 29 ? this.f16442d.getParagraphEnd(i10) : this.f16441c[i10];
    }

    public int getParagraphStart(int i10) {
        androidx.core.util.i.checkArgumentInRange(i10, 0, getParagraphCount(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f16442d.getParagraphStart(i10);
        }
        if (i10 == 0) {
            return 0;
        }
        return this.f16441c[i10 - 1];
    }

    @NonNull
    public b getParams() {
        return this.f16440b;
    }

    public PrecomputedText getPrecomputedText() {
        if (d.a(this.f16439a)) {
            return e.a(this.f16439a);
        }
        return null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f16439a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f16439a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f16439a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f16442d.getSpans(i10, i11, cls) : (T[]) this.f16439a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f16439a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f16439a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16442d.removeSpan(obj);
        } else {
            this.f16439a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16442d.setSpan(obj, i10, i11, i12);
        } else {
            this.f16439a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f16439a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f16439a.toString();
    }

    public l(PrecomputedText precomputedText, b bVar) {
        this.f16439a = a.a(precomputedText);
        this.f16440b = bVar;
        this.f16441c = null;
        this.f16442d = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f16443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f16444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f16446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final PrecomputedText.Params f16447e;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final TextPaint f16448a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f16450c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f16451d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public TextDirectionHeuristic f16449b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public a(@NonNull TextPaint textPaint) {
                this.f16448a = textPaint;
            }

            @NonNull
            public b build() {
                return new b(this.f16448a, this.f16449b, this.f16450c, this.f16451d);
            }

            public a setBreakStrategy(int i10) {
                this.f16450c = i10;
                return this;
            }

            public a setHyphenationFrequency(int i10) {
                this.f16451d = i10;
                return this;
            }

            public a setTextDirection(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f16449b = textDirectionHeuristic;
                return this;
            }
        }

        public b(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f16447e = n.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f16447e = null;
            }
            this.f16443a = textPaint;
            this.f16444b = textDirectionHeuristic;
            this.f16445c = i10;
            this.f16446d = i11;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return equalsWithoutTextDirection(bVar) && this.f16444b == bVar.getTextDirection();
        }

        public boolean equalsWithoutTextDirection(@NonNull b bVar) {
            int i10 = Build.VERSION.SDK_INT;
            if (this.f16445c != bVar.getBreakStrategy() || this.f16446d != bVar.getHyphenationFrequency() || this.f16443a.getTextSize() != bVar.getTextPaint().getTextSize() || this.f16443a.getTextScaleX() != bVar.getTextPaint().getTextScaleX() || this.f16443a.getTextSkewX() != bVar.getTextPaint().getTextSkewX() || this.f16443a.getLetterSpacing() != bVar.getTextPaint().getLetterSpacing() || !TextUtils.equals(this.f16443a.getFontFeatureSettings(), bVar.getTextPaint().getFontFeatureSettings()) || this.f16443a.getFlags() != bVar.getTextPaint().getFlags()) {
                return false;
            }
            if (i10 >= 24) {
                if (!this.f16443a.getTextLocales().equals(bVar.getTextPaint().getTextLocales())) {
                    return false;
                }
            } else if (!this.f16443a.getTextLocale().equals(bVar.getTextPaint().getTextLocale())) {
                return false;
            }
            return this.f16443a.getTypeface() == null ? bVar.getTextPaint().getTypeface() == null : this.f16443a.getTypeface().equals(bVar.getTextPaint().getTypeface());
        }

        public int getBreakStrategy() {
            return this.f16445c;
        }

        public int getHyphenationFrequency() {
            return this.f16446d;
        }

        public TextDirectionHeuristic getTextDirection() {
            return this.f16444b;
        }

        @NonNull
        public TextPaint getTextPaint() {
            return this.f16443a;
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? androidx.core.util.d.hash(Float.valueOf(this.f16443a.getTextSize()), Float.valueOf(this.f16443a.getTextScaleX()), Float.valueOf(this.f16443a.getTextSkewX()), Float.valueOf(this.f16443a.getLetterSpacing()), Integer.valueOf(this.f16443a.getFlags()), this.f16443a.getTextLocales(), this.f16443a.getTypeface(), Boolean.valueOf(this.f16443a.isElegantTextHeight()), this.f16444b, Integer.valueOf(this.f16445c), Integer.valueOf(this.f16446d)) : androidx.core.util.d.hash(Float.valueOf(this.f16443a.getTextSize()), Float.valueOf(this.f16443a.getTextScaleX()), Float.valueOf(this.f16443a.getTextSkewX()), Float.valueOf(this.f16443a.getLetterSpacing()), Integer.valueOf(this.f16443a.getFlags()), this.f16443a.getTextLocale(), this.f16443a.getTypeface(), Boolean.valueOf(this.f16443a.isElegantTextHeight()), this.f16444b, Integer.valueOf(this.f16445c), Integer.valueOf(this.f16446d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f16443a.getTextSize());
            sb2.append(", textScaleX=" + this.f16443a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f16443a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f16443a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f16443a.isElegantTextHeight());
            if (i10 >= 24) {
                sb2.append(", textLocale=" + this.f16443a.getTextLocales());
            } else {
                sb2.append(", textLocale=" + this.f16443a.getTextLocale());
            }
            sb2.append(", typeface=" + this.f16443a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f16443a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f16444b);
            sb2.append(", breakStrategy=" + this.f16445c);
            sb2.append(", hyphenationFrequency=" + this.f16446d);
            sb2.append("}");
            return sb2.toString();
        }

        public b(@NonNull PrecomputedText.Params params) {
            this.f16443a = params.getTextPaint();
            this.f16444b = params.getTextDirection();
            this.f16445c = params.getBreakStrategy();
            this.f16446d = params.getHyphenationFrequency();
            this.f16447e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }

    public static class a {
        public static Spannable a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }
}
