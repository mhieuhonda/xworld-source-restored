package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f12501a;

    public s(Object obj) {
        this.f12501a = j.a(obj);
    }

    public boolean equals(Object obj) {
        return this.f12501a.equals(((m) obj).getLocaleList());
    }

    @Override // androidx.core.os.m
    public Locale get(int i10) {
        return this.f12501a.get(i10);
    }

    @Override // androidx.core.os.m
    public Locale getFirstMatch(@NonNull String[] strArr) {
        return this.f12501a.getFirstMatch(strArr);
    }

    @Override // androidx.core.os.m
    public Object getLocaleList() {
        return this.f12501a;
    }

    public int hashCode() {
        return this.f12501a.hashCode();
    }

    @Override // androidx.core.os.m
    public int indexOf(Locale locale) {
        return this.f12501a.indexOf(locale);
    }

    @Override // androidx.core.os.m
    public boolean isEmpty() {
        return this.f12501a.isEmpty();
    }

    @Override // androidx.core.os.m
    public int size() {
        return this.f12501a.size();
    }

    @Override // androidx.core.os.m
    public String toLanguageTags() {
        return this.f12501a.toLanguageTags();
    }

    public String toString() {
        return this.f12501a.toString();
    }
}
