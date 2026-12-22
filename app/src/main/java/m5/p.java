package m5;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import j$.util.stream.IntStream;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33096a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f33097b;

    public static class a {
        public static IntStream a(CharSequence charSequence) {
            return IntStream.VivifiedWrapper.convert(charSequence.chars());
        }

        public static IntStream b(CharSequence charSequence) {
            return IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        }
    }

    public static class b {
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof c5.l;
        }
    }

    public static class c extends b {
        @Override // m5.p.b
        public boolean a(CharSequence charSequence) {
            return c5.d.a(charSequence) || (charSequence instanceof c5.l);
        }
    }

    public p(Spannable spannable) {
        this.f33097b = spannable;
    }

    public static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    public final void a() {
        Spannable spannable = this.f33097b;
        if (!this.f33096a && c().a(spannable)) {
            this.f33097b = new SpannableString(spannable);
        }
        this.f33096a = true;
    }

    public Spannable b() {
        return this.f33097b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f33097b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream chars() {
        return IntStream.Wrapper.convert(chars());
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream codePoints() {
        return IntStream.Wrapper.convert(codePoints());
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f33097b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f33097b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f33097b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f33097b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f33097b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f33097b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f33097b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f33097b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public CharSequence subSequence(int i10, int i11) {
        return this.f33097b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f33097b.toString();
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream chars() {
        return a.a(this.f33097b);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream codePoints() {
        return a.b(this.f33097b);
    }

    public p(CharSequence charSequence) {
        this.f33097b = new SpannableString(charSequence);
    }
}
