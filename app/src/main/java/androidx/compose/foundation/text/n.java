package androidx.compose.foundation.text;

import java.text.BreakIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final androidx.emoji2.text.c a() {
        if (androidx.emoji2.text.c.isConfigured()) {
            androidx.emoji2.text.c cVar = androidx.emoji2.text.c.get();
            if (cVar.getLoadState() == 1) {
                return cVar;
            }
        }
        return null;
    }

    public static final int findFollowingBreak(@NotNull String str, int i10) {
        androidx.emoji2.text.c cVarA = a();
        Integer num = null;
        if (cVarA != null) {
            Integer numValueOf = Integer.valueOf(cVarA.getEmojiEnd(str, i10));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i10);
    }

    public static final int findPrecedingBreak(@NotNull String str, int i10) {
        androidx.emoji2.text.c cVarA = a();
        Integer num = null;
        if (cVarA != null) {
            Integer numValueOf = Integer.valueOf(cVarA.getEmojiStart(str, Math.max(0, i10 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }
}
