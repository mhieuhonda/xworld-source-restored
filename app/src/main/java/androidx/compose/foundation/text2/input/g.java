package androidx.compose.foundation.text2.input;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    @NotNull
    public static final a Companion = a.f6432a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6432a = new a();

        @NotNull
        public final g byValue(@NotNull Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
            return new h(function2);
        }
    }

    androidx.compose.foundation.text.k getKeyboardOptions();

    void transformInput(@NotNull n nVar, @NotNull l lVar);
}
