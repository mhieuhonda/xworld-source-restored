package com.vk.id.auth;

import android.content.Context;
import android.os.Build;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.vk.id.OAuth;
import kotlin.Metadata;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class VKIDAuthParams {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f23637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Theme f23638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OAuth f23640d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/vk/id/auth/VKIDAuthParams$Locale;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "RUS", "UKR", "ENG", "SPA", ViewHierarchyConstants.GERMAN, "POL", "FRA", "TURKEY", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Locale {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ Locale[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Locale RUS = new Locale("RUS", 0);
        public static final Locale UKR = new Locale("UKR", 1);
        public static final Locale ENG = new Locale("ENG", 2);
        public static final Locale SPA = new Locale("SPA", 3);
        public static final Locale GERMAN = new Locale(ViewHierarchyConstants.GERMAN, 4);
        public static final Locale POL = new Locale("POL", 5);
        public static final Locale FRA = new Locale("FRA", 6);
        public static final Locale TURKEY = new Locale("TURKEY", 7);

        /* JADX INFO: renamed from: com.vk.id.auth.VKIDAuthParams$Locale$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Locale systemLocale(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String language = (Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale).getLanguage();
                if (language == null) {
                    return null;
                }
                int iHashCode = language.hashCode();
                if (iHashCode == 3201) {
                    if (language.equals("de")) {
                        return Locale.GERMAN;
                    }
                    return null;
                }
                if (iHashCode == 3241) {
                    if (language.equals("en")) {
                        return Locale.ENG;
                    }
                    return null;
                }
                if (iHashCode == 3246) {
                    if (language.equals("es")) {
                        return Locale.SPA;
                    }
                    return null;
                }
                if (iHashCode == 3276) {
                    if (language.equals("fr")) {
                        return Locale.FRA;
                    }
                    return null;
                }
                if (iHashCode == 3580) {
                    if (language.equals("pl")) {
                        return Locale.POL;
                    }
                    return null;
                }
                if (iHashCode == 3651) {
                    if (language.equals("ru")) {
                        return Locale.RUS;
                    }
                    return null;
                }
                if (iHashCode == 3710) {
                    if (language.equals("tr")) {
                        return Locale.TURKEY;
                    }
                    return null;
                }
                if (iHashCode == 3734 && language.equals("uk")) {
                    return Locale.UKR;
                }
                return null;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Locale[] $values() {
            return new Locale[]{RUS, UKR, ENG, SPA, GERMAN, POL, FRA, TURKEY};
        }

        static {
            Locale[] localeArr$values = $values();
            $VALUES = localeArr$values;
            $ENTRIES = b.enumEntries(localeArr$values);
            INSTANCE = new Companion(null);
        }

        private Locale(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static Locale valueOf(String str) {
            return (Locale) Enum.valueOf(Locale.class, str);
        }

        public static Locale[] values() {
            return (Locale[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vk/id/auth/VKIDAuthParams$Theme;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Light", "Dark", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Theme {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ Theme[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Theme Light = new Theme("Light", 0);
        public static final Theme Dark = new Theme("Dark", 1);

        /* JADX INFO: renamed from: com.vk.id.auth.VKIDAuthParams$Theme$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Theme systemTheme(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                int i10 = context.getResources().getConfiguration().uiMode & 48;
                if (i10 == 16) {
                    return Theme.Light;
                }
                if (i10 != 32) {
                    return null;
                }
                return Theme.Dark;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Theme[] $values() {
            return new Theme[]{Light, Dark};
        }

        static {
            Theme[] themeArr$values = $values();
            $VALUES = themeArr$values;
            $ENTRIES = b.enumEntries(themeArr$values);
            INSTANCE = new Companion(null);
        }

        private Theme(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static Theme valueOf(String str) {
            return (Theme) Enum.valueOf(Theme.class, str);
        }

        public static Theme[] values() {
            return (Theme[]) $VALUES.clone();
        }
    }

    public static final class a {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Locale f23641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Theme f23642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f23643c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public OAuth f23644d;

        @NotNull
        public final VKIDAuthParams build() {
            return new VKIDAuthParams(this.f23641a, this.f23642b, this.f23643c, this.f23644d, null);
        }

        public final Locale getLocale() {
            return this.f23641a;
        }

        public final OAuth getOAuth() {
            return this.f23644d;
        }

        public final Theme getTheme() {
            return this.f23642b;
        }

        public final boolean getUseOAuthProviderIfPossible() {
            return this.f23643c;
        }

        public final void setLocale(Locale locale) {
            this.f23641a = locale;
        }

        public final void setOAuth(OAuth oAuth) {
            this.f23644d = oAuth;
        }

        public final void setTheme(Theme theme) {
            this.f23642b = theme;
        }

        public final void setUseOAuthProviderIfPossible(boolean z10) {
            this.f23643c = z10;
        }
    }

    public /* synthetic */ VKIDAuthParams(Locale locale, Theme theme, boolean z10, OAuth oAuth, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale, theme, z10, oAuth);
    }

    public final Locale getLocale() {
        return this.f23637a;
    }

    public final OAuth getOAuth() {
        return this.f23640d;
    }

    public final Theme getTheme() {
        return this.f23638b;
    }

    public final boolean getUseOAuthProviderIfPossible() {
        return this.f23639c;
    }

    public VKIDAuthParams(Locale locale, Theme theme, boolean z10, OAuth oAuth) {
        this.f23637a = locale;
        this.f23638b = theme;
        this.f23639c = z10;
        this.f23640d = oAuth;
    }
}
