package dg;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.f;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    int doFinal(byte[] bArr, int i10) throws InvalidCipherTextException, IllegalStateException;

    String getAlgorithmName();

    byte[] getMac();

    int getOutputSize(int i10);

    int getUpdateOutputSize(int i10);

    void init(boolean z10, f fVar) throws IllegalArgumentException;

    void processAADByte(byte b10);

    void processAADBytes(byte[] bArr, int i10, int i11);

    int processByte(byte b10, byte[] bArr, int i10) throws DataLengthException;

    int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    void reset();
}
