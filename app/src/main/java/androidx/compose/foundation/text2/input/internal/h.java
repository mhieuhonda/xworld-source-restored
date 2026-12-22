package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BaseInputConnection f6535d;

    public h(@NotNull View view) {
        super(view);
    }

    @Override // androidx.compose.foundation.text2.input.internal.g, androidx.compose.foundation.text2.input.internal.f
    public void sendKeyEvent(@NotNull KeyEvent keyEvent) {
        BaseInputConnection baseInputConnection = this.f6535d;
        if (baseInputConnection == null) {
            baseInputConnection = new BaseInputConnection(getView(), false);
            this.f6535d = baseInputConnection;
        }
        baseInputConnection.sendKeyEvent(keyEvent);
    }
}
