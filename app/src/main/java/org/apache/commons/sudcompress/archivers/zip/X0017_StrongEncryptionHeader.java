package org.apache.commons.sudcompress.archivers.zip;

import java.util.Arrays;
import java.util.zip.ZipException;
import org.apache.commons.sudcompress.archivers.zip.PKWareExtraHeader;

/* JADX INFO: loaded from: classes7.dex */
public class X0017_StrongEncryptionHeader extends PKWareExtraHeader {
    private PKWareExtraHeader.EncryptionAlgorithm algId;
    private int bitlen;
    private byte[] erdData;
    private int flags;
    private int format;
    private PKWareExtraHeader.HashAlgorithm hashAlg;
    private int hashSize;
    private byte[] ivData;
    private byte[] keyBlob;
    private long rcount;
    private byte[] recipientKeyHash;
    private byte[] vCRC32;
    private byte[] vData;

    public X0017_StrongEncryptionHeader() {
        super(new ZipShort(23));
    }

    private void assertDynamicLengthFits(String str, int i10, int i11, int i12) throws ZipException {
        if (i11 + i10 <= i12) {
            return;
        }
        throw new ZipException("Invalid X0017_StrongEncryptionHeader: " + str + " " + i10 + " doesn't fit into " + i12 + " bytes of data at position " + i11);
    }

    public PKWareExtraHeader.EncryptionAlgorithm getEncryptionAlgorithm() {
        return this.algId;
    }

    public PKWareExtraHeader.HashAlgorithm getHashAlgorithm() {
        return this.hashAlg;
    }

    public long getRecordCount() {
        return this.rcount;
    }

    public void parseCentralDirectoryFormat(byte[] bArr, int i10, int i11) throws ZipException {
        assertMinimalLength(12, i11);
        this.format = ZipShort.getValue(bArr, i10);
        this.algId = PKWareExtraHeader.EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i10 + 2));
        this.bitlen = ZipShort.getValue(bArr, i10 + 4);
        this.flags = ZipShort.getValue(bArr, i10 + 6);
        long value = ZipLong.getValue(bArr, i10 + 8);
        this.rcount = value;
        if (value > 0) {
            assertMinimalLength(16, i11);
            this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i10 + 12));
            this.hashSize = ZipShort.getValue(bArr, i10 + 14);
            for (long j10 = 0; j10 < this.rcount; j10++) {
                for (int i12 = 0; i12 < this.hashSize; i12++) {
                }
            }
        }
    }

    public void parseFileFormat(byte[] bArr, int i10, int i11) throws ZipException {
        assertMinimalLength(4, i11);
        int value = ZipShort.getValue(bArr, i10);
        assertDynamicLengthFits("ivSize", value, 4, i11);
        this.ivData = Arrays.copyOfRange(bArr, i10 + 4, value);
        int i12 = value + 16;
        assertMinimalLength(i12, i11);
        int i13 = i10 + value;
        this.format = ZipShort.getValue(bArr, i13 + 6);
        this.algId = PKWareExtraHeader.EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 8));
        this.bitlen = ZipShort.getValue(bArr, i13 + 10);
        this.flags = ZipShort.getValue(bArr, i13 + 12);
        int value2 = ZipShort.getValue(bArr, i13 + 14);
        assertDynamicLengthFits("erdSize", value2, i12, i11);
        int i14 = i13 + 16;
        this.erdData = Arrays.copyOfRange(bArr, i14, value2);
        int i15 = value + 20 + value2;
        assertMinimalLength(i15, i11);
        long value3 = ZipLong.getValue(bArr, i14 + value2);
        this.rcount = value3;
        if (value3 == 0) {
            assertMinimalLength(i15 + 2, i11);
            int value4 = ZipShort.getValue(bArr, i13 + 20 + value2);
            assertDynamicLengthFits("vSize", value4, value + 22 + value2, i11);
            if (value4 >= 4) {
                int i16 = i13 + 22 + value2;
                this.vData = Arrays.copyOfRange(bArr, i16, value4 - 4);
                this.vCRC32 = Arrays.copyOfRange(bArr, (i16 + value4) - 4, 4);
                return;
            } else {
                throw new ZipException("Invalid X0017_StrongEncryptionHeader: vSize " + value4 + " is too small to hold CRC");
            }
        }
        assertMinimalLength(i15 + 6, i11);
        this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 20 + value2));
        int i17 = i13 + 22 + value2;
        this.hashSize = ZipShort.getValue(bArr, i17);
        int i18 = i13 + 24 + value2;
        int value5 = ZipShort.getValue(bArr, i18);
        int i19 = this.hashSize;
        this.recipientKeyHash = new byte[i19];
        if (value5 < i19) {
            throw new ZipException("Invalid X0017_StrongEncryptionHeader: resize " + value5 + " is too small to hold hashSize" + this.hashSize);
        }
        this.keyBlob = new byte[value5 - i19];
        assertDynamicLengthFits("resize", value5, value + 24 + value2, i11);
        System.arraycopy(bArr, i18, this.recipientKeyHash, 0, this.hashSize);
        int i20 = this.hashSize;
        System.arraycopy(bArr, i18 + i20, this.keyBlob, 0, value5 - i20);
        assertMinimalLength(value + 26 + value2 + value5 + 2, i11);
        int value6 = ZipShort.getValue(bArr, i13 + 26 + value2 + value5);
        if (value6 < 4) {
            throw new ZipException("Invalid X0017_StrongEncryptionHeader: vSize " + value6 + " is too small to hold CRC");
        }
        assertDynamicLengthFits("vSize", value6, value + 22 + value2 + value5, i11);
        int i21 = value6 - 4;
        byte[] bArr2 = new byte[i21];
        this.vData = bArr2;
        this.vCRC32 = new byte[4];
        int i22 = i17 + value5;
        System.arraycopy(bArr, i22, bArr2, 0, i21);
        System.arraycopy(bArr, (i22 + value6) - 4, this.vCRC32, 0, 4);
    }

    @Override // org.apache.commons.sudcompress.archivers.zip.PKWareExtraHeader, org.apache.commons.sudcompress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i10, int i11) throws ZipException {
        super.parseFromCentralDirectoryData(bArr, i10, i11);
        parseCentralDirectoryFormat(bArr, i10, i11);
    }

    @Override // org.apache.commons.sudcompress.archivers.zip.PKWareExtraHeader, org.apache.commons.sudcompress.archivers.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i10, int i11) throws ZipException {
        super.parseFromLocalFileData(bArr, i10, i11);
        parseFileFormat(bArr, i10, i11);
    }
}
