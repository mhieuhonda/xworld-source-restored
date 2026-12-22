package n4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f33398a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g getCurrent() {
            return k.getPlatformLocaleDelegate().getCurrent().get(0);
        }

        public a() {
        }
    }

    public g(@NotNull i iVar) {
        this.f33398a = iVar;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Intrinsics.areEqual(toLanguageTag(), ((g) obj).toLanguageTag());
    }

    @NotNull
    public final String getLanguage() {
        return this.f33398a.getLanguage();
    }

    @NotNull
    public final i getPlatformLocale$ui_text_release() {
        return this.f33398a;
    }

    @NotNull
    public final String getRegion() {
        return this.f33398a.getRegion();
    }

    @NotNull
    public final String getScript() {
        return this.f33398a.getScript();
    }

    public int hashCode() {
        return toLanguageTag().hashCode();
    }

    @NotNull
    public final String toLanguageTag() {
        return this.f33398a.toLanguageTag();
    }

    @NotNull
    public String toString() {
        return toLanguageTag();
    }

    public g(@NotNull String str) {
        this(k.getPlatformLocaleDelegate().parseLanguageTag(str));
    }
}
