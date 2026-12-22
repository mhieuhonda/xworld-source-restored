package androidx.compose.foundation.text2.input.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final boolean a(char c10, char c11) {
        return Character.isHighSurrogate(c10) && Character.isLowSurrogate(c11);
    }

    public static final void backspace(@NotNull l lVar) {
        if (lVar.hasComposition()) {
            lVar.delete(lVar.getCompositionStart(), lVar.getCompositionEnd());
            return;
        }
        if (lVar.getCursor() != -1) {
            if (lVar.getCursor() != 0) {
                lVar.delete(androidx.compose.foundation.text.n.findPrecedingBreak(lVar.toString(), lVar.getCursor()), lVar.getCursor());
            }
        } else {
            int selectionStart = lVar.getSelectionStart();
            int selectionEnd = lVar.getSelectionEnd();
            lVar.setCursor(lVar.getSelectionStart());
            lVar.delete(selectionStart, selectionEnd);
        }
    }

    public static final void commitText(@NotNull l lVar, @NotNull String str, int i10) {
        if (lVar.hasComposition()) {
            lVar.replace(lVar.getCompositionStart(), lVar.getCompositionEnd(), str);
        } else {
            lVar.replace(lVar.getSelectionStart(), lVar.getSelectionEnd(), str);
        }
        lVar.setCursor(kotlin.ranges.f.coerceIn(i10 > 0 ? (r0 + i10) - 1 : (lVar.getCursor() + i10) - str.length(), 0, lVar.getLength()));
    }

    public static final void deleteAll(@NotNull l lVar) {
        lVar.replace(0, lVar.getLength(), "");
    }

    public static final void deleteSurroundingText(@NotNull l lVar, int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.").toString());
        }
        int selectionEnd = lVar.getSelectionEnd();
        int length = selectionEnd + i11;
        if (((i11 ^ length) & (selectionEnd ^ length)) < 0) {
            length = lVar.getLength();
        }
        lVar.delete(lVar.getSelectionEnd(), Math.min(length, lVar.getLength()));
        int selectionStart = lVar.getSelectionStart();
        int i12 = selectionStart - i10;
        if (((i10 ^ selectionStart) & (selectionStart ^ i12)) < 0) {
            i12 = 0;
        }
        lVar.delete(Math.max(0, i12), lVar.getSelectionStart());
    }

    public static final void deleteSurroundingTextInCodePoints(@NotNull l lVar, int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.").toString());
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = i12 + 1;
            i12 = (lVar.getSelectionStart() <= i14 || !a(lVar.get((lVar.getSelectionStart() - i14) + (-1)), lVar.get(lVar.getSelectionStart() - i14))) ? i14 : i12 + 2;
            if (i12 == lVar.getSelectionStart()) {
                break;
            }
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = i15 + 1;
            i15 = (lVar.getSelectionEnd() + i17 >= lVar.getLength() || !a(lVar.get((lVar.getSelectionEnd() + i17) + (-1)), lVar.get(lVar.getSelectionEnd() + i17))) ? i17 : i15 + 2;
            if (lVar.getSelectionEnd() + i15 == lVar.getLength()) {
                break;
            }
        }
        lVar.delete(lVar.getSelectionEnd(), lVar.getSelectionEnd() + i15);
        lVar.delete(lVar.getSelectionStart() - i12, lVar.getSelectionStart());
    }

    public static final void finishComposingText(@NotNull l lVar) {
        lVar.commitComposition();
    }

    public static final void moveCursor(@NotNull l lVar, int i10) {
        if (lVar.getCursor() == -1) {
            lVar.setCursor(lVar.getSelectionStart());
        }
        int selectionStart = lVar.getSelectionStart();
        String string = lVar.toString();
        int i11 = 0;
        if (i10 <= 0) {
            int i12 = -i10;
            while (i11 < i12) {
                int iFindPrecedingBreak = androidx.compose.foundation.text.n.findPrecedingBreak(string, selectionStart);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart = iFindPrecedingBreak;
            }
        } else {
            while (i11 < i10) {
                int iFindFollowingBreak = androidx.compose.foundation.text.n.findFollowingBreak(string, selectionStart);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart = iFindFollowingBreak;
            }
        }
        lVar.setCursor(selectionStart);
    }

    public static final void setComposingRegion(@NotNull l lVar, int i10, int i11) {
        if (lVar.hasComposition()) {
            lVar.commitComposition();
        }
        int iCoerceIn = kotlin.ranges.f.coerceIn(i10, 0, lVar.getLength());
        int iCoerceIn2 = kotlin.ranges.f.coerceIn(i11, 0, lVar.getLength());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                lVar.setComposition(iCoerceIn, iCoerceIn2);
            } else {
                lVar.setComposition(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public static final void setComposingText(@NotNull l lVar, @NotNull String str, int i10) {
        if (lVar.hasComposition()) {
            int compositionStart = lVar.getCompositionStart();
            lVar.replace(compositionStart, lVar.getCompositionEnd(), str);
            if (str.length() > 0) {
                lVar.setComposition(compositionStart, str.length() + compositionStart);
            }
        } else {
            int selectionStart = lVar.getSelectionStart();
            lVar.replace(selectionStart, lVar.getSelectionEnd(), str);
            if (str.length() > 0) {
                lVar.setComposition(selectionStart, str.length() + selectionStart);
            }
        }
        lVar.setCursor(kotlin.ranges.f.coerceIn(i10 > 0 ? (r0 + i10) - 1 : (lVar.getCursor() + i10) - str.length(), 0, lVar.getLength()));
    }
}
