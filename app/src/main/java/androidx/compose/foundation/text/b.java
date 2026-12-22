package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f6067a;

    /* JADX INFO: renamed from: consume-ZmokQxo, reason: not valid java name */
    public final Integer m866consumeZmokQxo(@NotNull KeyEvent keyEvent) {
        int iM4687getUtf16CodePointZmokQxo = d4.d.m4687getUtf16CodePointZmokQxo(keyEvent);
        if ((Integer.MIN_VALUE & iM4687getUtf16CodePointZmokQxo) != 0) {
            this.f6067a = Integer.valueOf(iM4687getUtf16CodePointZmokQxo & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.f6067a;
        if (num == null) {
            return Integer.valueOf(iM4687getUtf16CodePointZmokQxo);
        }
        this.f6067a = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iM4687getUtf16CodePointZmokQxo));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        return num2 == null ? Integer.valueOf(iM4687getUtf16CodePointZmokQxo) : num2;
    }
}
