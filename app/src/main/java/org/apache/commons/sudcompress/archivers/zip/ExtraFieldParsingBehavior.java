package org.apache.commons.sudcompress.archivers.zip;

/* JADX INFO: loaded from: classes7.dex */
public interface ExtraFieldParsingBehavior extends UnparseableExtraFieldBehavior {
    ZipExtraField createExtraField(ZipShort zipShort);

    ZipExtraField fill(ZipExtraField zipExtraField, byte[] bArr, int i10, int i11, boolean z10);
}
