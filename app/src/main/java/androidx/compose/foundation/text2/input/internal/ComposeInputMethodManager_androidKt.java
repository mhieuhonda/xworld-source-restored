package androidx.compose.foundation.text2.input.internal;

import android.os.Build;
import android.view.View;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComposeInputMethodManager_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Function1 f6437a = new Function1<View, f>() { // from class: androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager_androidKt$ComposeInputMethodManagerFactory$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final f invoke(@NotNull View view) {
            return Build.VERSION.SDK_INT >= 24 ? new j(view) : new h(view);
        }
    };

    @NotNull
    public static final f ComposeInputMethodManager(@NotNull View view) {
        return (f) f6437a.invoke(view);
    }

    @NotNull
    public static final Function1<View, f> overrideComposeInputMethodManagerFactoryForTests(@NotNull Function1<? super View, ? extends f> function1) {
        Function1<View, f> function12 = f6437a;
        f6437a = function1;
        return function12;
    }
}
