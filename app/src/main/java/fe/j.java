package fe;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantLock f24795d = g1.newLock();

    public static final class a implements b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f24796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f24797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24798c;

        public a(@NotNull j fileHandle, long j10) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f24796a = fileHandle;
            this.f24797b = j10;
        }

        @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f24798c) {
                return;
            }
            this.f24798c = true;
            ReentrantLock lock = this.f24796a.getLock();
            lock.lock();
            try {
                j jVar = this.f24796a;
                jVar.f24794c--;
                if (this.f24796a.f24794c == 0 && this.f24796a.f24793b) {
                    Unit unit = Unit.INSTANCE;
                    lock.unlock();
                    this.f24796a.protectedClose();
                }
            } finally {
                lock.unlock();
            }
        }

        @Override // fe.b1, java.io.Flushable
        public void flush() throws IOException {
            if (this.f24798c) {
                throw new IllegalStateException("closed");
            }
            this.f24796a.protectedFlush();
        }

        public final boolean getClosed() {
            return this.f24798c;
        }

        @NotNull
        public final j getFileHandle() {
            return this.f24796a;
        }

        public final long getPosition() {
            return this.f24797b;
        }

        public final void setClosed(boolean z10) {
            this.f24798c = z10;
        }

        public final void setPosition(long j10) {
            this.f24797b = j10;
        }

        @Override // fe.b1
        @NotNull
        public d1 timeout() {
            return d1.NONE;
        }

        @Override // fe.b1
        public void write(@NotNull d source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f24798c) {
                throw new IllegalStateException("closed");
            }
            this.f24796a.b(this.f24797b, source, j10);
            this.f24797b += j10;
        }
    }

    public static final class b implements Source {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f24799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f24800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24801c;

        public b(@NotNull j fileHandle, long j10) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f24799a = fileHandle;
            this.f24800b = j10;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f24801c) {
                return;
            }
            this.f24801c = true;
            ReentrantLock lock = this.f24799a.getLock();
            lock.lock();
            try {
                j jVar = this.f24799a;
                jVar.f24794c--;
                if (this.f24799a.f24794c == 0 && this.f24799a.f24793b) {
                    Unit unit = Unit.INSTANCE;
                    lock.unlock();
                    this.f24799a.protectedClose();
                }
            } finally {
                lock.unlock();
            }
        }

        public final boolean getClosed() {
            return this.f24801c;
        }

        @NotNull
        public final j getFileHandle() {
            return this.f24799a;
        }

        public final long getPosition() {
            return this.f24800b;
        }

        @Override // okio.Source
        public long read(@NotNull d sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f24801c) {
                throw new IllegalStateException("closed");
            }
            long jA = this.f24799a.a(this.f24800b, sink, j10);
            if (jA != -1) {
                this.f24800b += jA;
            }
            return jA;
        }

        public final void setClosed(boolean z10) {
            this.f24801c = z10;
        }

        public final void setPosition(long j10) {
            this.f24800b = j10;
        }

        @Override // okio.Source
        @NotNull
        public d1 timeout() {
            return d1.NONE;
        }
    }

    public j(boolean z10) {
        this.f24792a = z10;
    }

    public static /* synthetic */ b1 sink$default(j jVar, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return jVar.sink(j10);
    }

    public static /* synthetic */ Source source$default(j jVar, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return jVar.source(j10);
    }

    public final long a(long j10, d dVar, long j11) throws IOException {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (true) {
            if (j13 >= j12) {
                break;
            }
            z0 z0VarWritableSegment$okio = dVar.writableSegment$okio(1);
            int iProtectedRead = protectedRead(j13, z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, (int) Math.min(j12 - j13, 8192 - r7));
            if (iProtectedRead == -1) {
                if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
                    dVar.head = z0VarWritableSegment$okio.pop();
                    a1.recycle(z0VarWritableSegment$okio);
                }
                if (j10 == j13) {
                    return -1L;
                }
            } else {
                z0VarWritableSegment$okio.limit += iProtectedRead;
                long j14 = iProtectedRead;
                j13 += j14;
                dVar.setSize$okio(dVar.size() + j14);
            }
        }
        return j13 - j10;
    }

    @NotNull
    public final b1 appendingSink() throws IOException {
        return sink(size());
    }

    public final void b(long j10, d dVar, long j11) throws IOException {
        fe.a.checkOffsetAndCount(dVar.size(), 0L, j11);
        long j12 = j10 + j11;
        long j13 = j10;
        while (j13 < j12) {
            z0 z0Var = dVar.head;
            Intrinsics.checkNotNull(z0Var);
            int iMin = (int) Math.min(j12 - j13, z0Var.limit - z0Var.pos);
            protectedWrite(j13, z0Var.data, z0Var.pos, iMin);
            z0Var.pos += iMin;
            long j14 = iMin;
            j13 += j14;
            dVar.setSize$okio(dVar.size() - j14);
            if (z0Var.pos == z0Var.limit) {
                dVar.head = z0Var.pop();
                a1.recycle(z0Var);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                return;
            }
            this.f24793b = true;
            if (this.f24794c != 0) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            protectedClose();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void flush() throws IOException {
        if (!this.f24792a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            protectedFlush();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    public final ReentrantLock getLock() {
        return this.f24795d;
    }

    public final boolean getReadWrite() {
        return this.f24792a;
    }

    public final long position(@NotNull Source source) throws IOException {
        long size;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof y0) {
            y0 y0Var = (y0) source;
            size = y0Var.bufferField.size();
            source = y0Var.source;
        } else {
            size = 0;
        }
        if (!(source instanceof b) || ((b) source).getFileHandle() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar = (b) source;
        if (bVar.getClosed()) {
            throw new IllegalStateException("closed");
        }
        return bVar.getPosition() - size;
    }

    public abstract void protectedClose() throws IOException;

    public abstract void protectedFlush() throws IOException;

    public abstract int protectedRead(long j10, @NotNull byte[] bArr, int i10, int i11) throws IOException;

    public abstract void protectedResize(long j10) throws IOException;

    public abstract long protectedSize() throws IOException;

    public abstract void protectedWrite(long j10, @NotNull byte[] bArr, int i10, int i11) throws IOException;

    public final int read(long j10, @NotNull byte[] array, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(array, "array");
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return protectedRead(j10, array, i10, i11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void reposition(@NotNull Source source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!(source instanceof y0)) {
            if (!(source instanceof b) || ((b) source).getFileHandle() != this) {
                throw new IllegalArgumentException("source was not created by this FileHandle");
            }
            b bVar = (b) source;
            if (bVar.getClosed()) {
                throw new IllegalStateException("closed");
            }
            bVar.setPosition(j10);
            return;
        }
        y0 y0Var = (y0) source;
        Source source2 = y0Var.source;
        if (!(source2 instanceof b) || ((b) source2).getFileHandle() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar2 = (b) source2;
        if (bVar2.getClosed()) {
            throw new IllegalStateException("closed");
        }
        long size = y0Var.bufferField.size();
        long position = j10 - (bVar2.getPosition() - size);
        if (0 <= position && position < size) {
            y0Var.skip(position);
        } else {
            y0Var.bufferField.clear();
            bVar2.setPosition(j10);
        }
    }

    public final void resize(long j10) throws IOException {
        if (!this.f24792a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            protectedResize(j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    public final b1 sink(long j10) throws IOException {
        if (!this.f24792a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            this.f24794c++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return protectedSize();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    public final Source source(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            this.f24794c++;
            reentrantLock.unlock();
            return new b(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void write(long j10, @NotNull byte[] array, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(array, "array");
        if (!this.f24792a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (this.f24793b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            protectedWrite(j10, array, i10, i11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long read(long j10, @NotNull d sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        ReentrantLock reentrantLock = this.f24795d;
        reentrantLock.lock();
        try {
            if (!this.f24793b) {
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                return a(j10, sink, j11);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long position(@NotNull b1 sink) throws IOException {
        long size;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink instanceof x0) {
            x0 x0Var = (x0) sink;
            size = x0Var.bufferField.size();
            sink = x0Var.sink;
        } else {
            size = 0;
        }
        if ((sink instanceof a) && ((a) sink).getFileHandle() == this) {
            a aVar = (a) sink;
            if (!aVar.getClosed()) {
                return aVar.getPosition() + size;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("sink was not created by this FileHandle");
    }

    public final void write(long j10, @NotNull d source, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f24792a) {
            ReentrantLock reentrantLock = this.f24795d;
            reentrantLock.lock();
            try {
                if (!this.f24793b) {
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    b(j10, source, j11);
                    return;
                }
                throw new IllegalStateException("closed");
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        throw new IllegalStateException("file handle is read-only");
    }

    public final void reposition(@NotNull b1 sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink instanceof x0) {
            x0 x0Var = (x0) sink;
            b1 b1Var = x0Var.sink;
            if ((b1Var instanceof a) && ((a) b1Var).getFileHandle() == this) {
                a aVar = (a) b1Var;
                if (!aVar.getClosed()) {
                    x0Var.emit();
                    aVar.setPosition(j10);
                    return;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        if ((sink instanceof a) && ((a) sink).getFileHandle() == this) {
            a aVar2 = (a) sink;
            if (!aVar2.getClosed()) {
                aVar2.setPosition(j10);
                return;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("sink was not created by this FileHandle");
    }
}
