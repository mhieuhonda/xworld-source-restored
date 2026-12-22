package org.apache.commons.sudcompress.archivers.zip;

import b0.m;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
class UnshrinkingInputStream extends org.apache.commons.sudcompress.compressors.lzw.a {
    private static final int MAX_CODE_SIZE = 13;
    private static final int MAX_TABLE_SIZE = 8192;
    private final boolean[] isUsed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnshrinkingInputStream(InputStream inputStream) {
        super(inputStream);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        setClearCode(9);
        initializeTables(13);
        this.isUsed = new boolean[getPrefixesLength()];
        for (int i10 = 0; i10 < 256; i10++) {
            this.isUsed[i10] = true;
        }
        setTableSize(getClearCode() + 1);
    }

    private void partialClear() {
        boolean[] zArr = new boolean[8192];
        int i10 = 0;
        while (true) {
            boolean[] zArr2 = this.isUsed;
            if (i10 >= zArr2.length) {
                break;
            }
            if (zArr2[i10] && getPrefix(i10) != -1) {
                zArr[getPrefix(i10)] = true;
            }
            i10++;
        }
        for (int clearCode = getClearCode() + 1; clearCode < 8192; clearCode++) {
            if (!zArr[clearCode]) {
                this.isUsed[clearCode] = false;
                setPrefix(clearCode, -1);
            }
        }
    }

    @Override // org.apache.commons.sudcompress.compressors.lzw.a
    public int addEntry(int i10, byte b10) {
        int tableSize = getTableSize();
        while (tableSize < 8192 && this.isUsed[tableSize]) {
            tableSize++;
        }
        setTableSize(tableSize);
        int iAddEntry = addEntry(i10, b10, 8192);
        if (iAddEntry >= 0) {
            this.isUsed[iAddEntry] = true;
        }
        return iAddEntry;
    }

    @Override // org.apache.commons.sudcompress.compressors.lzw.a
    public int decompressNextSymbol() throws IOException {
        int nextCode = readNextCode();
        if (nextCode < 0) {
            return -1;
        }
        boolean z10 = false;
        if (nextCode != getClearCode()) {
            if (!this.isUsed[nextCode]) {
                nextCode = addRepeatOfPreviousCode();
                z10 = true;
            }
            return expandCodeToOutputStack(nextCode, z10);
        }
        int nextCode2 = readNextCode();
        if (nextCode2 < 0) {
            throw new IOException("Unexpected EOF;");
        }
        if (nextCode2 == 1) {
            if (getCodeSize() >= 13) {
                throw new IOException("Attempt to increase code size beyond maximum");
            }
            incrementCodeSize();
        } else {
            if (nextCode2 != 2) {
                throw new IOException(m.Suddo(nextCode2, "Invalid clear code subcode "));
            }
            partialClear();
            setTableSize(getClearCode() + 1);
        }
        return 0;
    }
}
