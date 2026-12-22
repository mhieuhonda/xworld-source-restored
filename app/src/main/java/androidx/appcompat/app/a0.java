package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static androidx.core.os.k a(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < kVar.size() + kVar2.size()) {
            Locale locale = i10 < kVar.size() ? kVar.get(i10) : kVar2.get(i10 - kVar.size());
            if (locale != null) {
                linkedHashSet.add(locale);
            }
            i10++;
        }
        return androidx.core.os.k.create((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static androidx.core.os.k b(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        return (kVar == null || kVar.isEmpty()) ? androidx.core.os.k.getEmptyLocaleList() : a(kVar, kVar2);
    }
}
