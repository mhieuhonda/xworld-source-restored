package org.apache.commons.sudcompress.archivers.zip;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class ZipArchiveEntryRequest {
    private final int method;
    private final f0.f payloadSupplier;
    private final ZipArchiveEntry zipArchiveEntry;

    private ZipArchiveEntryRequest(ZipArchiveEntry zipArchiveEntry, f0.f fVar) {
        this.zipArchiveEntry = zipArchiveEntry;
        this.method = zipArchiveEntry.getMethod();
    }

    public static ZipArchiveEntryRequest createZipArchiveEntryRequest(ZipArchiveEntry zipArchiveEntry, f0.f fVar) {
        return new ZipArchiveEntryRequest(zipArchiveEntry, fVar);
    }

    public int getMethod() {
        return this.method;
    }

    public InputStream getPayloadStream() {
        throw null;
    }

    public ZipArchiveEntry getZipArchiveEntry() {
        return this.zipArchiveEntry;
    }
}
