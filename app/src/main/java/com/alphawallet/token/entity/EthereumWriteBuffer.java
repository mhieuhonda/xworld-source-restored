package com.alphawallet.token.entity;

import com.alphawallet.token.tools.Convert;
import com.alphawallet.token.tools.Numeric;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class EthereumWriteBuffer extends DataOutputStream {
    public EthereumWriteBuffer(OutputStream outputStream) {
        super(outputStream);
    }

    public void write32(BigInteger bigInteger) throws IOException {
        write(Numeric.toBytesPadded(bigInteger, 32));
    }

    public void write4ByteMicroEth(BigInteger bigInteger) throws IOException {
        BigInteger bigInteger2 = new BigInteger(1, Numeric.hexStringToByteArray("FFFFFFFF"));
        BigInteger bigInteger3 = Convert.fromWei(new BigDecimal(bigInteger), Convert.Unit.SZABO).abs().toBigInteger();
        if (bigInteger3.compareTo(bigInteger2) <= 0) {
            bigInteger2 = bigInteger3;
        }
        write(UnsignedLong.createBytes(bigInteger2.longValue()));
    }

    public void writeAddress(BigInteger bigInteger) throws IOException {
        write(Numeric.toBytesPadded(bigInteger, 20));
    }

    public void writeBytes(String str, int i10) throws IOException {
        byte[] bArrHexStringToByteArray = Numeric.hexStringToByteArray(str);
        if (bArrHexStringToByteArray.length < i10) {
            for (int i11 = 0; i11 < i10 - bArrHexStringToByteArray.length; i11++) {
                writeByte(0);
            }
        }
        write(bArrHexStringToByteArray);
    }

    public void writeCompressedIndices(int[] iArr) throws IOException {
        for (int i10 : iArr) {
            if (i10 >= 65536) {
                throw new IOException("Index out of representation range: " + i10);
            }
            if (i10 < 128) {
                write(new byte[]{(byte) (i10 & (-129))});
            } else {
                write(new byte[]{(byte) (128 | (i10 >> 8)), (byte) (i10 & 255)});
            }
        }
    }

    public void writeSignature(byte[] bArr) throws IOException {
        write(bArr);
    }

    public void writeTokenIds(List<BigInteger> list) throws IOException {
        Iterator<BigInteger> it = list.iterator();
        while (it.hasNext()) {
            write(Numeric.toBytesPadded(it.next(), 32));
        }
    }

    public void writeUnsigned4(BigInteger bigInteger) throws IOException {
        write(Numeric.toBytesPadded(UnsignedLong.create(bigInteger), 4));
    }

    public void writeValue(String str, int i10) throws IOException {
        int length;
        BigInteger bigInteger = new BigInteger(str);
        byte[] byteArray = bigInteger.toByteArray();
        byte[] bArr = new byte[i10];
        int i11 = 0;
        if (bigInteger.compareTo(BigInteger.ZERO) < 0) {
            for (int i12 = 0; i12 < i10; i12++) {
                bArr[i12] = -1;
            }
        }
        if (byteArray.length > i10) {
            bArr = new byte[i10];
            System.arraycopy(bigInteger.toByteArray(), byteArray.length - i10, bArr, 0, i10);
        } else {
            if (byteArray[0] == 0) {
                i11 = 1;
                length = byteArray.length - 1;
            } else {
                length = byteArray.length;
            }
            System.arraycopy(byteArray, i11, bArr, i10 - length, length);
        }
        write(bArr);
    }

    public void writeAddress(String str) throws IOException {
        writeAddress(new BigInteger(Numeric.cleanHexPrefix(str), 16));
    }

    public void writeUnsigned4(long j10) throws IOException {
        write(Numeric.toBytesPadded(UnsignedLong.create(j10), 4));
    }
}
