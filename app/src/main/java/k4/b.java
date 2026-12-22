package k4;

import androidx.compose.ui.text.android.g;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f29991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BreakIterator f29994d;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isPunctuation$ui_text_release(int i10) {
            int type = Character.getType(i10);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public a() {
        }
    }

    public b(@NotNull CharSequence charSequence, int i10, int i11, Locale locale) {
        this.f29991a = charSequence;
        if (i10 < 0 || i10 > charSequence.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i11 < 0 || i11 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f29994d = wordInstance;
        this.f29992b = Math.max(0, i10 - 50);
        this.f29993c = Math.min(charSequence.length(), i11 + 50);
        wordInstance.setText(new g(charSequence, i10, i11));
    }

    public final void a(int i10) {
        int i11 = this.f29992b;
        if (i10 > this.f29993c || i11 > i10) {
            throw new IllegalArgumentException(("Invalid offset: " + i10 + ". Valid range is [" + this.f29992b + " , " + this.f29993c + kotlinx.serialization.json.internal.b.END_LIST).toString());
        }
    }

    public final int b(int i10, boolean z10) {
        a(i10);
        if (e(i10)) {
            return (!this.f29994d.isBoundary(i10) || (d(i10) && z10)) ? this.f29994d.preceding(i10) : i10;
        }
        if (d(i10)) {
            return this.f29994d.preceding(i10);
        }
        return -1;
    }

    public final int c(int i10, boolean z10) {
        a(i10);
        if (d(i10)) {
            return (!this.f29994d.isBoundary(i10) || (e(i10) && z10)) ? this.f29994d.following(i10) : i10;
        }
        if (e(i10)) {
            return this.f29994d.following(i10);
        }
        return -1;
    }

    public final boolean d(int i10) {
        return i10 <= this.f29993c && this.f29992b + 1 <= i10 && Character.isLetterOrDigit(Character.codePointBefore(this.f29991a, i10));
    }

    public final boolean e(int i10) {
        return i10 < this.f29993c && this.f29992b <= i10 && Character.isLetterOrDigit(Character.codePointAt(this.f29991a, i10));
    }

    public final boolean f(int i10) {
        return !isOnPunctuation(i10) && isAfterPunctuation(i10);
    }

    public final boolean g(int i10) {
        return isOnPunctuation(i10) && !isAfterPunctuation(i10);
    }

    public final int getNextWordEndOnTwoWordBoundary(int i10) {
        return c(i10, true);
    }

    public final int getPrevWordBeginningOnTwoWordsBoundary(int i10) {
        return b(i10, true);
    }

    public final int getPunctuationBeginning(int i10) {
        a(i10);
        while (i10 != -1 && !g(i10)) {
            i10 = prevBoundary(i10);
        }
        return i10;
    }

    public final int getPunctuationEnd(int i10) {
        a(i10);
        while (i10 != -1 && !f(i10)) {
            i10 = nextBoundary(i10);
        }
        return i10;
    }

    public final boolean isAfterPunctuation(int i10) {
        int i11 = this.f29992b + 1;
        if (i10 > this.f29993c || i11 > i10) {
            return false;
        }
        return Companion.isPunctuation$ui_text_release(Character.codePointBefore(this.f29991a, i10));
    }

    public final boolean isOnPunctuation(int i10) {
        int i11 = this.f29992b;
        if (i10 >= this.f29993c || i11 > i10) {
            return false;
        }
        return Companion.isPunctuation$ui_text_release(Character.codePointAt(this.f29991a, i10));
    }

    public final int nextBoundary(int i10) {
        a(i10);
        return this.f29994d.following(i10);
    }

    public final int prevBoundary(int i10) {
        a(i10);
        return this.f29994d.preceding(i10);
    }
}
