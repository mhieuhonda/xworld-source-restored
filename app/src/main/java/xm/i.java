package xm;

import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.u;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47777a = 1179403647;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileChannel f47778b;

    public i(File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f47778b = new FileInputStream(file).getChannel();
    }

    public final long a(d dVar, long j10, long j11) throws IOException {
        for (long j12 = 0; j12 < j10; j12++) {
            e programHeader = dVar.getProgramHeader(j12);
            if (programHeader.type == 1) {
                long j13 = programHeader.vaddr;
                if (j13 <= j11 && j11 <= programHeader.memsz + j13) {
                    return (j11 - j13) + programHeader.offset;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f47778b.close();
    }

    public d parseHeader() throws IOException {
        this.f47778b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (readWord(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short s10 = readByte(byteBufferAllocate, 4L);
        boolean z10 = readByte(byteBufferAllocate, 5L) == 2;
        if (s10 == 1) {
            return new g(z10, this);
        }
        if (s10 == 2) {
            return new h(z10, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public List<String> parseNeededDependencies() throws IOException {
        long j10;
        long j11;
        this.f47778b.position(0L);
        ArrayList arrayList = new ArrayList();
        d header = parseHeader();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j12 = header.phnum;
        int i10 = 0;
        if (j12 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j12 = header.getSectionHeader(0).info;
        }
        long j13 = 0;
        while (true) {
            j10 = 1;
            if (j13 >= j12) {
                j11 = 0;
                break;
            }
            e programHeader = header.getProgramHeader(j13);
            if (programHeader.type == 2) {
                j11 = programHeader.offset;
                break;
            }
            j13++;
        }
        if (j11 == 0) {
            return DesugarCollections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j14 = 0;
        while (true) {
            c dynamicStructure = header.getDynamicStructure(j11, i10);
            long j15 = j10;
            long j16 = dynamicStructure.tag;
            if (j16 == j15) {
                arrayList2.add(Long.valueOf(dynamicStructure.val));
            } else if (j16 == 5) {
                j14 = dynamicStructure.val;
            }
            i10++;
            if (dynamicStructure.tag == 0) {
                break;
            }
            j10 = j15;
            j12 = j12;
        }
        if (j14 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(header, j12, j14);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(readString(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    public void read(ByteBuffer byteBuffer, long j10, int i10) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        long j11 = 0;
        while (j11 < i10) {
            int i11 = this.f47778b.read(byteBuffer, j10 + j11);
            if (i11 == -1) {
                throw new EOFException();
            }
            j11 += (long) i11;
        }
        byteBuffer.position(0);
    }

    public short readByte(ByteBuffer byteBuffer, long j10) throws IOException {
        read(byteBuffer, j10, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public int readHalf(ByteBuffer byteBuffer, long j10) throws IOException {
        read(byteBuffer, j10, 2);
        return byteBuffer.getShort() & u.MAX_VALUE;
    }

    public long readLong(ByteBuffer byteBuffer, long j10) throws IOException {
        read(byteBuffer, j10, 8);
        return byteBuffer.getLong();
    }

    public String readString(ByteBuffer byteBuffer, long j10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short s10 = readByte(byteBuffer, j10);
            if (s10 == 0) {
                return sb2.toString();
            }
            sb2.append((char) s10);
            j10 = j11;
        }
    }

    public long readWord(ByteBuffer byteBuffer, long j10) throws IOException {
        read(byteBuffer, j10, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }
}
