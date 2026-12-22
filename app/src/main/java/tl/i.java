package tl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        e.mul(iArr, iArr2, iArr3);
        e.mul(iArr, 6, iArr2, 6, iArr3, 12);
        int iAddToEachOther = e.addToEachOther(iArr3, 6, iArr3, 12);
        int iAddTo = iAddToEachOther + e.addTo(iArr3, 18, iArr3, 12, e.addTo(iArr3, 0, iArr3, 6, 0) + iAddToEachOther);
        int[] iArrCreate = e.create();
        int[] iArrCreate2 = e.create();
        boolean z10 = e.diff(iArr, 6, iArr, 0, iArrCreate, 0) != e.diff(iArr2, 6, iArr2, 0, iArrCreate2, 0);
        int[] iArrCreateExt = e.createExt();
        e.mul(iArrCreate, iArrCreate2, iArrCreateExt);
        m.addWordAt(24, iAddTo + (z10 ? m.addTo(12, iArrCreateExt, 0, iArr3, 6) : m.subFrom(12, iArrCreateExt, 0, iArr3, 6)), iArr3, 18);
    }

    public static void square(int[] iArr, int[] iArr2) {
        e.square(iArr, iArr2);
        e.square(iArr, 6, iArr2, 12);
        int iAddToEachOther = e.addToEachOther(iArr2, 6, iArr2, 12);
        int iAddTo = iAddToEachOther + e.addTo(iArr2, 18, iArr2, 12, e.addTo(iArr2, 0, iArr2, 6, 0) + iAddToEachOther);
        int[] iArrCreate = e.create();
        e.diff(iArr, 6, iArr, 0, iArrCreate, 0);
        int[] iArrCreateExt = e.createExt();
        e.square(iArrCreate, iArrCreateExt);
        m.addWordAt(24, iAddTo + m.subFrom(12, iArrCreateExt, 0, iArr2, 6), iArr2, 18);
    }
}
