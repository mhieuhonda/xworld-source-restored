package kotlin.text;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {
    public static final MatchResult a(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new k(matcher, charSequence);
        }
        return null;
    }

    public static final MatchResult b(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new k(matcher, charSequence);
        }
        return null;
    }

    public static final IntRange c(java.util.regex.MatchResult matchResult) {
        return kotlin.ranges.f.until(matchResult.start(), matchResult.end());
    }

    public static final IntRange d(java.util.regex.MatchResult matchResult, int i10) {
        return kotlin.ranges.f.until(matchResult.start(i10), matchResult.end(i10));
    }

    public static final int e(Iterable iterable) {
        Iterator it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((d) it.next()).getValue();
        }
        return value;
    }
}
