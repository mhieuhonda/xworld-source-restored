package k4;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f29990a;

    public a(@NotNull Locale locale, @NotNull CharSequence charSequence) {
        this.f29990a = new b(charSequence, 0, charSequence.length(), locale);
    }

    public final int getWordEnd(int i10) {
        int punctuationEnd = this.f29990a.isAfterPunctuation(this.f29990a.nextBoundary(i10)) ? this.f29990a.getPunctuationEnd(i10) : this.f29990a.getNextWordEndOnTwoWordBoundary(i10);
        return punctuationEnd == -1 ? i10 : punctuationEnd;
    }

    public final int getWordStart(int i10) {
        int punctuationBeginning = this.f29990a.isOnPunctuation(this.f29990a.prevBoundary(i10)) ? this.f29990a.getPunctuationBeginning(i10) : this.f29990a.getPrevWordBeginningOnTwoWordsBoundary(i10);
        return punctuationBeginning == -1 ? i10 : punctuationBeginning;
    }
}
