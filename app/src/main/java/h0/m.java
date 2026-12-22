package h0;

import java.io.DataInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static long Suddo(DataInputStream dataInputStream) {
        long unsignedByte = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            unsignedByte |= ((long) dataInputStream.readUnsignedByte()) << (i10 * 8);
        }
        return unsignedByte;
    }

    public static void Suddo(byte[] bArr, long j10, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i10 + i12] = (byte) (255 & j10);
            j10 >>= 8;
        }
    }
}
