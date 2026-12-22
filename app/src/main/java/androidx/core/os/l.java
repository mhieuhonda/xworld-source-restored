package androidx.core.os;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Locale[] f12495c = new Locale[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Locale f12496d = new Locale("en", "XA");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Locale f12497e = new Locale("ar", "XB");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Locale f12498f = k.a("en-Latn");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale[] f12499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12500b;

    public static class a {
        public static String a(Locale locale) {
            return locale.getScript();
        }
    }

    public l(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f12499a = f12495c;
            this.f12500b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < localeArr.length; i10++) {
            Locale locale = localeArr[i10];
            if (locale == null) {
                throw new NullPointerException("list[" + i10 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                g(sb2, locale2);
                if (i10 < localeArr.length - 1) {
                    sb2.append(kotlinx.serialization.json.internal.b.COMMA);
                }
                hashSet.add(locale2);
            }
        }
        this.f12499a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f12500b = sb2.toString();
    }

    public static String d(Locale locale) {
        String strA = a.a(locale);
        return !strA.isEmpty() ? strA : "";
    }

    public static boolean e(Locale locale) {
        return f12496d.equals(locale) || f12497e.equals(locale);
    }

    public static int f(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || e(locale) || e(locale2)) {
            return 0;
        }
        String strD = d(locale);
        if (!strD.isEmpty()) {
            return strD.equals(d(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        return (country.isEmpty() || country.equals(locale2.getCountry())) ? 1 : 0;
    }

    public static void g(StringBuilder sb2, Locale locale) {
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb2.append('-');
        sb2.append(locale.getCountry());
    }

    public final Locale a(Collection collection, boolean z10) {
        int iB = b(collection, z10);
        if (iB == -1) {
            return null;
        }
        return this.f12499a[iB];
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(java.util.Collection r5, boolean r6) {
        /*
            r4 = this;
            java.util.Locale[] r0 = r4.f12499a
            int r1 = r0.length
            r2 = 1
            r3 = 0
            if (r1 != r2) goto L8
            return r3
        L8:
            int r0 = r0.length
            if (r0 != 0) goto Ld
            r5 = -1
            return r5
        Ld:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == 0) goto L1e
            java.util.Locale r6 = androidx.core.os.l.f12498f
            int r6 = r4.c(r6)
            if (r6 != 0) goto L1b
            return r3
        L1b:
            if (r6 >= r0) goto L1e
            goto L1f
        L1e:
            r6 = r0
        L1f:
            java.util.Iterator r5 = r5.iterator()
        L23:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Locale r1 = androidx.core.os.k.a(r1)
            int r1 = r4.c(r1)
            if (r1 != 0) goto L3a
            return r3
        L3a:
            if (r1 >= r6) goto L23
            r6 = r1
            goto L23
        L3e:
            if (r6 != r0) goto L41
            return r3
        L41:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.l.b(java.util.Collection, boolean):int");
    }

    public final int c(Locale locale) {
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f12499a;
            if (i10 >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (f(locale, localeArr[i10]) > 0) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        Locale[] localeArr = ((l) obj).f12499a;
        if (this.f12499a.length != localeArr.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Locale[] localeArr2 = this.f12499a;
            if (i10 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i10].equals(localeArr[i10])) {
                return false;
            }
            i10++;
        }
    }

    @Override // androidx.core.os.m
    public Locale get(int i10) {
        if (i10 < 0) {
            return null;
        }
        Locale[] localeArr = this.f12499a;
        if (i10 < localeArr.length) {
            return localeArr[i10];
        }
        return null;
    }

    @Override // androidx.core.os.m
    public Locale getFirstMatch(@NonNull String[] strArr) {
        return a(Arrays.asList(strArr), false);
    }

    @Override // androidx.core.os.m
    public Object getLocaleList() {
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f12499a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.m
    public int indexOf(Locale locale) {
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f12499a;
            if (i10 >= localeArr.length) {
                return -1;
            }
            if (localeArr[i10].equals(locale)) {
                return i10;
            }
            i10++;
        }
    }

    @Override // androidx.core.os.m
    public boolean isEmpty() {
        return this.f12499a.length == 0;
    }

    @Override // androidx.core.os.m
    public int size() {
        return this.f12499a.length;
    }

    @Override // androidx.core.os.m
    public String toLanguageTags() {
        return this.f12500b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f12499a;
            if (i10 >= localeArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(localeArr[i10]);
            if (i10 < this.f12499a.length - 1) {
                sb2.append(kotlinx.serialization.json.internal.b.COMMA);
            }
            i10++;
        }
    }
}
