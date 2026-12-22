package org.msgpack.core;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f36393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36394b;

    public a(byte b10, int i10) {
        i.checkArgument(i10 >= 0, "length must be >= 0");
        this.f36393a = b10;
        this.f36394b = i10;
    }

    public static byte checkedCastToByte(int i10) {
        i.checkArgument(-128 <= i10 && i10 <= 127, "Extension type code must be within the range of byte");
        return (byte) i10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f36393a == aVar.f36393a && this.f36394b == aVar.f36394b) {
                return true;
            }
        }
        return false;
    }

    public int getLength() {
        return this.f36394b;
    }

    public byte getType() {
        return this.f36393a;
    }

    public int hashCode() {
        return ((this.f36393a + Ascii.US) * 31) + this.f36394b;
    }

    public boolean isTimestampType() {
        return this.f36393a == -1;
    }

    public String toString() {
        return String.format("ExtensionTypeHeader(type:%d, length:%,d)", Byte.valueOf(this.f36393a), Integer.valueOf(this.f36394b));
    }
}
