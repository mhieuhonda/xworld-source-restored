package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 {
    @NotNull
    public static final e0 NullableInputConnectionWrapper(@NotNull InputConnection inputConnection, @NotNull Function0<Unit> function0) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 25 ? new l0(inputConnection, function0) : i10 >= 24 ? new j0(inputConnection, function0) : new f0(inputConnection, function0);
    }
}
