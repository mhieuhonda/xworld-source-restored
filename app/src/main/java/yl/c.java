package yl;

import org.spongycastle.crypto.h;

/* JADX INFO: loaded from: classes7.dex */
public class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f48011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f48012b;

    public c() {
        int[] iArr = {6, 12, 17, 22, 33};
        this.f48011a = iArr;
        this.f48012b = iArr;
    }

    public final void a() throws Exception {
        int[] iArr;
        int i10;
        int[] iArr2 = this.f48012b;
        if (iArr2 == null) {
            throw new Exception("no layers defined.");
        }
        if (iArr2.length <= 1) {
            throw new Exception("Rainbow needs at least 1 layer, such that v1 < v2.");
        }
        int i11 = 0;
        do {
            iArr = this.f48012b;
            if (i11 >= iArr.length - 1) {
                return;
            }
            i10 = iArr[i11];
            i11++;
        } while (i10 < iArr[i11]);
        throw new Exception("v[i] has to be smaller than v[i+1]");
    }

    public int getDocLength() {
        int[] iArr = this.f48012b;
        return iArr[iArr.length - 1] - iArr[0];
    }

    public int getNumOfLayers() {
        return this.f48012b.length - 1;
    }

    public int[] getVi() {
        return this.f48012b;
    }

    public c(int[] iArr) {
        this.f48011a = new int[]{6, 12, 17, 22, 33};
        this.f48012b = iArr;
        try {
            a();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
