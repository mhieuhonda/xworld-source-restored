package ra;

import com.facebook.appevents.AppEventsConstants;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f45180a;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(long j10, long j11) {
            if (j10 < j11) {
                return -1;
            }
            return j10 > j11 ? 1 : 0;
        }

        @NotNull
        public final h parse(String str) {
            List listEmptyList;
            if (str == null) {
                return new h(new long[0]);
            }
            List<String> listSplit = new Regex("[^0-9]+").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = f0.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = p0.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = f0.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            long[] jArr = new long[strArr.length];
            int i10 = 0;
            for (String str2 : strArr) {
                if (str2.length() != 0) {
                    jArr[i10] = Long.parseLong(str2);
                    i10++;
                }
            }
            do {
                i10--;
                if (i10 < 0) {
                    break;
                }
            } while (jArr[i10] <= 0);
            int i11 = i10 + 1;
            long[] jArr2 = new long[i11];
            System.arraycopy(jArr, 0, jArr2, 0, i11);
            return new h(jArr2);
        }

        public a() {
        }
    }

    public h(@NotNull long[] mNumericParts) {
        Intrinsics.checkNotNullParameter(mNumericParts, "mNumericParts");
        this.f45180a = mNumericParts;
    }

    @NotNull
    public static final h parse(String str) {
        return Companion.parse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof h) && compareTo((h) obj) == 0;
    }

    public int hashCode() {
        int i10 = 0;
        for (long j10 : this.f45180a) {
            i10 = (i10 * 92821) + ((int) j10);
        }
        return i10;
    }

    @NotNull
    public String toString() {
        if (this.f45180a.length == 0) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f45180a[0]);
        for (int i10 = 1; i10 < this.f45180a.length; i10++) {
            sb2.append(he.e.EXTENSION_SEPARATOR);
            sb2.append(this.f45180a[i10]);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return ra.h.Companion.a(r1.length, r7.f45180a.length);
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(@org.jetbrains.annotations.NotNull ra.h r7) {
        /*
            r6 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
        L6:
            long[] r1 = r6.f45180a
            int r2 = r1.length
            if (r0 >= r2) goto L20
            long[] r2 = r7.f45180a
            int r3 = r2.length
            if (r0 >= r3) goto L20
            ra.h$a r3 = ra.h.Companion
            r4 = r1[r0]
            r1 = r2[r0]
            int r1 = ra.h.a.access$compareLongs(r3, r4, r1)
            if (r1 == 0) goto L1d
            return r1
        L1d:
            int r0 = r0 + 1
            goto L6
        L20:
            ra.h$a r0 = ra.h.Companion
            int r1 = r1.length
            long r1 = (long) r1
            long[] r7 = r7.f45180a
            int r7 = r7.length
            long r3 = (long) r7
            int r7 = ra.h.a.access$compareLongs(r0, r1, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ra.h.compareTo(ra.h):int");
    }
}
