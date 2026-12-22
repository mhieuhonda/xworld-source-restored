package com.journeyapps.barcodescanner;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class u implements Comparable {
    public final int height;
    public final int width;

    public u(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            u uVar = (u) obj;
            if (this.width == uVar.width && this.height == uVar.height) {
                return true;
            }
        }
        return false;
    }

    public boolean fitsIn(u uVar) {
        return this.width <= uVar.width && this.height <= uVar.height;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public u rotate() {
        return new u(this.height, this.width);
    }

    public u scale(int i10, int i11) {
        return new u((this.width * i10) / i11, (this.height * i10) / i11);
    }

    public u scaleCrop(u uVar) {
        int i10 = this.width;
        int i11 = uVar.height;
        int i12 = i10 * i11;
        int i13 = uVar.width;
        int i14 = this.height;
        return i12 <= i13 * i14 ? new u(i13, (i14 * i13) / i10) : new u((i10 * i11) / i14, i11);
    }

    public u scaleFit(u uVar) {
        int i10 = this.width;
        int i11 = uVar.height;
        int i12 = i10 * i11;
        int i13 = uVar.width;
        int i14 = this.height;
        return i12 >= i13 * i14 ? new u(i13, (i14 * i13) / i10) : new u((i10 * i11) / i14, i11);
    }

    public String toString() {
        return this.width + "x" + this.height;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull u uVar) {
        int i10 = this.height * this.width;
        int i11 = uVar.height * uVar.width;
        if (i11 < i10) {
            return 1;
        }
        return i11 > i10 ? -1 : 0;
    }
}
