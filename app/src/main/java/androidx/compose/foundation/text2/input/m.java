package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.l;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final void delete(@NotNull l lVar, int i10, int i11) {
        lVar.replace(i10, i11, "");
    }

    public static final void findCommonPrefixAndSuffix(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull ub.o oVar) {
        int i10;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i11 = 0;
        if (charSequence.length() <= 0 || charSequence2.length() <= 0) {
            i10 = 0;
        } else {
            int i12 = 0;
            i10 = 0;
            boolean z10 = false;
            while (true) {
                if (i11 == 0) {
                    if (charSequence.charAt(i12) == charSequence2.charAt(i10)) {
                        i12++;
                        i10++;
                    } else {
                        i11 = 1;
                    }
                }
                if (!z10) {
                    if (charSequence.charAt(length - 1) == charSequence2.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z10 = true;
                    }
                }
                if (i12 >= length || i10 >= length2 || (i11 != 0 && z10)) {
                    break;
                }
            }
            i11 = i12;
        }
        if (i11 < length || i10 < length2) {
            oVar.invoke(Integer.valueOf(i11), Integer.valueOf(length), Integer.valueOf(i10), Integer.valueOf(length2));
        }
    }

    public static final void forEachChange(@NotNull l.a aVar, @NotNull Function2<? super d0, ? super d0, Unit> function2) {
        for (int i10 = 0; i10 < aVar.getChangeCount(); i10++) {
            function2.invoke(d0.m3316boximpl(aVar.mo1024getRangejx7JFs(i10)), d0.m3316boximpl(aVar.mo1023getOriginalRangejx7JFs(i10)));
        }
    }

    public static final void forEachChangeReversed(@NotNull l.a aVar, @NotNull Function2<? super d0, ? super d0, Unit> function2) {
        for (int changeCount = aVar.getChangeCount() - 1; changeCount >= 0; changeCount--) {
            function2.invoke(d0.m3316boximpl(aVar.mo1024getRangejx7JFs(changeCount)), d0.m3316boximpl(aVar.mo1023getOriginalRangejx7JFs(changeCount)));
        }
    }

    public static final void insert(@NotNull l lVar, int i10, @NotNull String str) {
        lVar.replace(i10, i10, str);
    }

    public static final void placeCursorAtEnd(@NotNull l lVar) {
        lVar.placeCursorBeforeCharAt(lVar.getLength());
    }

    public static final void selectAll(@NotNull l lVar) {
        lVar.m1099selectCharsIn5zctL8(e0.TextRange(0, lVar.getLength()));
    }
}
