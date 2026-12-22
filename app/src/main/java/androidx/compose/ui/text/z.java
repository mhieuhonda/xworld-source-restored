package androidx.compose.ui.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f10779a = androidx.compose.ui.text.platform.g.ActualStringDelegate();

    @NotNull
    public static final String capitalize(@NotNull String str, @NotNull n4.g gVar) {
        return f10779a.capitalize(str, gVar.getPlatformLocale$ui_text_release());
    }

    @NotNull
    public static final String decapitalize(@NotNull String str, @NotNull n4.g gVar) {
        return f10779a.decapitalize(str, gVar.getPlatformLocale$ui_text_release());
    }

    @NotNull
    public static final String toLowerCase(@NotNull String str, @NotNull n4.g gVar) {
        return f10779a.toLowerCase(str, gVar.getPlatformLocale$ui_text_release());
    }

    @NotNull
    public static final String toUpperCase(@NotNull String str, @NotNull n4.g gVar) {
        return f10779a.toUpperCase(str, gVar.getPlatformLocale$ui_text_release());
    }

    @NotNull
    public static final String capitalize(@NotNull String str, @NotNull n4.h hVar) {
        return capitalize(str, hVar.isEmpty() ? n4.g.Companion.getCurrent() : hVar.get(0));
    }

    @NotNull
    public static final String decapitalize(@NotNull String str, @NotNull n4.h hVar) {
        return decapitalize(str, hVar.isEmpty() ? n4.g.Companion.getCurrent() : hVar.get(0));
    }

    @NotNull
    public static final String toLowerCase(@NotNull String str, @NotNull n4.h hVar) {
        return toLowerCase(str, hVar.isEmpty() ? n4.g.Companion.getCurrent() : hVar.get(0));
    }

    @NotNull
    public static final String toUpperCase(@NotNull String str, @NotNull n4.h hVar) {
        return toUpperCase(str, hVar.isEmpty() ? n4.g.Companion.getCurrent() : hVar.get(0));
    }
}
