package org.apache.commons.sudcompress.archivers.zip;

import java.util.zip.ZipException;
import org.apache.commons.sudcompress.archivers.zip.PKWareExtraHeader;

/* JADX INFO: loaded from: classes7.dex */
public class X0015_CertificateIdForFile extends PKWareExtraHeader {
    private PKWareExtraHeader.HashAlgorithm hashAlg;
    private int rcount;

    public X0015_CertificateIdForFile() {
        super(new ZipShort(21));
    }

    public PKWareExtraHeader.HashAlgorithm getHashAlgorithm() {
        return this.hashAlg;
    }

    public int getRecordCount() {
        return this.rcount;
    }

    @Override // org.apache.commons.sudcompress.archivers.zip.PKWareExtraHeader, org.apache.commons.sudcompress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i10, int i11) throws ZipException {
        assertMinimalLength(4, i11);
        super.parseFromCentralDirectoryData(bArr, i10, i11);
        this.rcount = ZipShort.getValue(bArr, i10);
        this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i10 + 2));
    }
}
