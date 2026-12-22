package n4;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements i {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f33394a;

    public a(@NotNull Locale locale) {
        this.f33394a = locale;
    }

    @NotNull
    public final Locale getJavaLocale() {
        return this.f33394a;
    }

    @Override // n4.i
    @NotNull
    public String getLanguage() {
        return this.f33394a.getLanguage();
    }

    @Override // n4.i
    @NotNull
    public String getRegion() {
        return this.f33394a.getCountry();
    }

    @Override // n4.i
    @NotNull
    public String getScript() {
        return this.f33394a.getScript();
    }

    @Override // n4.i
    @NotNull
    public String toLanguageTag() {
        return this.f33394a.toLanguageTag();
    }
}
