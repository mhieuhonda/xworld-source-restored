package androidx.compose.foundation.text;

import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6075a = new a();

    public static final class a implements f {
        @Override // androidx.compose.foundation.text.f
        /* JADX INFO: renamed from: map-ZmokQxo */
        public KeyCommand mo838mapZmokQxo(@NotNull KeyEvent keyEvent) {
            KeyCommand keyCommand = null;
            if (d4.d.m4691isShiftPressedZmokQxo(keyEvent) && d4.d.m4688isAltPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m885getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_LEFT;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m886getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m887getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_HOME;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m884getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_END;
                }
            } else if (d4.d.m4688isAltPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo2 = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar2 = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m885getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.LINE_LEFT;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m886getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.LINE_RIGHT;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m887getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.HOME;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m884getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.END;
                }
            }
            return keyCommand == null ? KeyMappingKt.getDefaultKeyMapping().mo838mapZmokQxo(keyEvent) : keyCommand;
        }
    }

    @NotNull
    public static final f getPlatformDefaultKeyMapping() {
        return f6075a;
    }
}
