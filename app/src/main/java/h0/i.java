package h0;

import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i implements SeekableByteChannel {
    private final List<SeekableByteChannel> channels;
    private int currentChannelIdx;
    private long globalPosition;

    public i(List list) {
        Objects.requireNonNull(list, "channels must not be null");
        this.channels = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    public static SeekableByteChannel forSeekableByteChannels(SeekableByteChannel... seekableByteChannelArr) {
        Objects.requireNonNull(seekableByteChannelArr, "channels must not be null");
        return seekableByteChannelArr.length == 1 ? seekableByteChannelArr[0] : new i(Arrays.asList(seekableByteChannelArr));
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        IOException iOException = null;
        while (it.hasNext()) {
            try {
                b.a(it.next()).close();
            } catch (IOException e10) {
                if (iOException == null) {
                    iOException = e10;
                }
            }
        }
        if (iOException != null) {
            throw new IOException("failed to close wrapped channel", iOException);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        while (it.hasNext()) {
            if (!b.a(it.next()).isOpen()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long position() {
        return this.globalPosition;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) {
        try {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            int i10 = 0;
            if (!byteBuffer.hasRemaining()) {
                return 0;
            }
            while (byteBuffer.hasRemaining() && this.currentChannelIdx < this.channels.size()) {
                SeekableByteChannel seekableByteChannelA = b.a(this.channels.get(this.currentChannelIdx));
                int i11 = seekableByteChannelA.read(byteBuffer);
                if (i11 == -1) {
                    this.currentChannelIdx++;
                } else {
                    if (seekableByteChannelA.position() >= seekableByteChannelA.size()) {
                        this.currentChannelIdx++;
                    }
                    i10 += i11;
                }
            }
            if (i10 <= 0) {
                return -1;
            }
            this.globalPosition += (long) i10;
            return i10;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() throws ClosedChannelException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        long size = 0;
        while (it.hasNext()) {
            size += b.a(it.next()).size();
        }
        return size;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long j10) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }

    public synchronized SeekableByteChannel position(long j10, long j11) {
        try {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            for (int i10 = 0; i10 < j10; i10++) {
                j11 += b.a(this.channels.get(i10)).size();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return position(j11);
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized SeekableByteChannel position(long j10) {
        try {
            if (j10 >= 0) {
                if (isOpen()) {
                    this.globalPosition = j10;
                    int i10 = 0;
                    while (i10 < this.channels.size()) {
                        SeekableByteChannel seekableByteChannelA = b.a(this.channels.get(i10));
                        long size = seekableByteChannelA.size();
                        long j11 = -1;
                        if (j10 == -1) {
                            j11 = j10;
                            j10 = 0;
                        } else if (j10 <= size) {
                            this.currentChannelIdx = i10;
                        } else {
                            j11 = j10 - size;
                            j10 = size;
                        }
                        seekableByteChannelA.position(j10);
                        i10++;
                        j10 = j11;
                    }
                } else {
                    throw new ClosedChannelException();
                }
            } else {
                throw new IllegalArgumentException("Negative position: " + j10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }
}
