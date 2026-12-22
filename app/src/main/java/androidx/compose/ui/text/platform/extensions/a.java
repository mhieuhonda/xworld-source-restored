package androidx.compose.ui.text.platform.extensions;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    @NotNull
    public static final Locale toJavaLocale(@NotNull n4.g gVar) {
        i platformLocale$ui_text_release = gVar.getPlatformLocale$ui_text_release();
        Intrinsics.checkNotNull(platformLocale$ui_text_release, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
        return ((n4.a) platformLocale$ui_text_release).getJavaLocale();
    }
}
