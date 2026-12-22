package tl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k {
    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        g.mul(iArr, iArr2, iArr3);
        g.mul(iArr, 8, iArr2, 8, iArr3, 16);
        int iAddToEachOther = g.addToEachOther(iArr3, 8, iArr3, 16);
        int iAddTo = iAddToEachOther + g.addTo(iArr3, 24, iArr3, 16, g.addTo(iArr3, 0, iArr3, 8, 0) + iAddToEachOther);
        int[] iArrCreate = g.create();
        int[] iArrCreate2 = g.create();
        boolean z10 = g.diff(iArr, 8, iArr, 0, iArrCreate, 0) != g.diff(iArr2, 8, iArr2, 0, iArrCreate2, 0);
        int[] iArrCreateExt = g.createExt();
        g.mul(iArrCreate, iArrCreate2, iArrCreateExt);
        m.addWordAt(32, iAddTo + (z10 ? m.addTo(16, iArrCreateExt, 0, iArr3, 8) : m.subFrom(16, iArrCreateExt, 0, iArr3, 8)), iArr3, 24);
    }

    public static void square(int[] iArr, int[] iArr2) {
        g.square(iArr, iArr2);
        g.square(iArr, 8, iArr2, 16);
        int iAddToEachOther = g.addToEachOther(iArr2, 8, iArr2, 16);
        int iAddTo = iAddToEachOther + g.addTo(iArr2, 24, iArr2, 16, g.addTo(iArr2, 0, iArr2, 8, 0) + iAddToEachOther);
        int[] iArrCreate = g.create();
        g.diff(iArr, 8, iArr, 0, iArrCreate, 0);
        int[] iArrCreateExt = g.createExt();
        g.square(iArrCreate, iArrCreateExt);
        m.addWordAt(32, iAddTo + m.subFrom(16, iArrCreateExt, 0, iArr2, 8), iArr2, 24);
    }
}
