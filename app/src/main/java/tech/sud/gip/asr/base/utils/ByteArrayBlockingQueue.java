package tech.sud.gip.asr.base.utils;

import java.io.Serializable;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.internal.b;
import okhttp3.internal.url._UrlKt;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes8.dex */
public class ByteArrayBlockingQueue implements Serializable {
    private static final long serialVersionUID = -817911632652898426L;
    int count;
    final byte[] items;
    final ReentrantLock lock;
    private final Condition notEmpty;
    private final Condition notFull;
    int putIndex;
    int takeIndex;

    public ByteArrayBlockingQueue(int i10) {
        this(i10, false);
    }

    private static void checkNotNull(Object obj) {
        obj.getClass();
    }

    private byte dequeue() {
        byte[] bArr = this.items;
        int i10 = this.takeIndex;
        byte b10 = bArr[i10];
        bArr[i10] = 0;
        this.takeIndex = inc(i10);
        this.count--;
        this.notFull.signal();
        return b10;
    }

    private void enqueue(byte b10) {
        byte[] bArr = this.items;
        int i10 = this.putIndex;
        bArr[i10] = b10;
        this.putIndex = inc(i10);
        this.count++;
        this.notEmpty.signal();
    }

    public void clear() {
        byte[] bArr = this.items;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i10 = this.count;
            if (i10 > 0) {
                int i11 = this.putIndex;
                int iInc = this.takeIndex;
                do {
                    bArr[iInc] = 0;
                    iInc = inc(iInc);
                } while (iInc != i11);
                this.takeIndex = i11;
                this.count = 0;
                while (i10 > 0) {
                    if (!reentrantLock.hasWaiters(this.notFull)) {
                        break;
                    }
                    this.notFull.signal();
                    i10--;
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        byte[] bArr = this.items;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.count > 0) {
                int i10 = this.putIndex;
                int iInc = this.takeIndex;
                while (!obj.equals(Byte.valueOf(bArr[iInc]))) {
                    iInc = inc(iInc);
                    if (iInc == i10) {
                    }
                }
                reentrantLock.unlock();
                return true;
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int dec(int i10) {
        if (i10 == 0) {
            i10 = this.items.length;
        }
        return i10 - 1;
    }

    public final int inc(int i10, int i11) {
        int length = this.items.length;
        int i12 = i10 + i11;
        return i12 >= length ? i12 % length : i12;
    }

    public final byte itemAt(int i10) {
        return this.items[i10];
    }

    public boolean offer(byte b10) {
        checkNotNull(Byte.valueOf(b10));
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.count == this.items.length) {
                reentrantLock.unlock();
                return false;
            }
            enqueue(b10);
            reentrantLock.unlock();
            return true;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public boolean offerBuffer(byte[] bArr) {
        checkNotNull(bArr);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i10 = this.count;
            byte[] bArr2 = this.items;
            int iEnqueue = 0;
            if (i10 != bArr2.length && i10 + bArr.length <= bArr2.length) {
                while (iEnqueue < bArr.length) {
                    iEnqueue += enqueue(bArr, iEnqueue);
                }
                this.notEmpty.signal();
                reentrantLock.unlock();
                return true;
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public byte peek() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return itemAt(this.takeIndex);
        } finally {
            reentrantLock.unlock();
        }
    }

    public byte poll() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.count == 0 ? (byte) 0 : dequeue();
        } finally {
            reentrantLock.unlock();
        }
    }

    public void put(byte b10) throws InterruptedException {
        checkNotNull(Byte.valueOf(b10));
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (this.count == this.items.length) {
            try {
                this.notFull.await();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        enqueue(b10);
        reentrantLock.unlock();
    }

    public int remainingCapacity() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.items.length - this.count;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        byte[] bArr = this.items;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.count > 0) {
                int i10 = this.putIndex;
                int iInc = this.takeIndex;
                while (!obj.equals(Byte.valueOf(bArr[iInc]))) {
                    iInc = inc(iInc);
                    if (iInc == i10) {
                    }
                }
                removeAt(iInc);
                reentrantLock.unlock();
                return true;
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeAt(int i10) {
        byte[] bArr = this.items;
        int i11 = this.takeIndex;
        if (i10 == i11) {
            bArr[i11] = 0;
            this.takeIndex = inc(i11);
            this.count--;
        } else {
            int i12 = this.putIndex;
            while (true) {
                int iInc = inc(i10);
                if (iInc == i12) {
                    break;
                }
                bArr[i10] = bArr[iInc];
                i10 = iInc;
            }
            bArr[i10] = 0;
            this.putIndex = i10;
            this.count--;
        }
        this.notFull.signal();
    }

    public int size() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.count;
        } finally {
            reentrantLock.unlock();
        }
    }

    public byte take() throws InterruptedException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (this.count == 0) {
            try {
                this.notEmpty.await();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        byte bDequeue = dequeue();
        reentrantLock.unlock();
        return bDequeue;
    }

    public int takeBuffer(byte[] bArr, int i10) throws InterruptedException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (this.count == 0) {
            try {
                this.notEmpty.await();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        int iDequeue = dequeue(bArr, i10);
        reentrantLock.unlock();
        return iDequeue;
    }

    public byte[] toArray() {
        byte[] bArr = this.items;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i10 = this.count;
            byte[] bArr2 = new byte[i10];
            int length = bArr.length;
            int i11 = this.takeIndex;
            int i12 = length - i11;
            if (i10 <= i12) {
                System.arraycopy(bArr, i11, bArr2, 0, i10);
            } else {
                System.arraycopy(bArr, i11, bArr2, 0, i12);
                System.arraycopy(bArr, 0, bArr2, i12, i10 - i12);
            }
            reentrantLock.unlock();
            return bArr2;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public String toString() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i10 = this.count;
            if (i10 == 0) {
                return _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b.BEGIN_LIST);
            int iInc = this.takeIndex;
            while (true) {
                Object objValueOf = Byte.valueOf(this.items[iInc]);
                if (objValueOf == this) {
                    objValueOf = "(this Collection)";
                }
                sb2.append(objValueOf);
                i10--;
                if (i10 == 0) {
                    sb2.append(b.END_LIST);
                    return sb2.toString();
                }
                sb2.append(b.COMMA);
                sb2.append(r.SP);
                iInc = inc(iInc);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public ByteArrayBlockingQueue(int i10, boolean z10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException();
        }
        this.items = new byte[i10];
        ReentrantLock reentrantLock = new ReentrantLock(z10);
        this.lock = reentrantLock;
        this.notEmpty = reentrantLock.newCondition();
        this.notFull = reentrantLock.newCondition();
    }

    public final int inc(int i10) {
        int i11 = i10 + 1;
        if (i11 == this.items.length) {
            return 0;
        }
        return i11;
    }

    private int enqueue(byte[] bArr, int i10) {
        int iMin = Math.min(this.items.length - this.putIndex, bArr.length - i10);
        System.arraycopy(bArr, i10, this.items, this.putIndex, iMin);
        this.putIndex = inc(this.putIndex, iMin);
        this.count += iMin;
        return iMin;
    }

    private int dequeue(byte[] bArr, int i10) {
        byte[] bArr2 = this.items;
        int iMin = Math.min(Math.min(this.count, bArr2.length - this.takeIndex), bArr.length - i10);
        System.arraycopy(bArr2, this.takeIndex, bArr, i10, iMin);
        this.takeIndex = inc(this.takeIndex, iMin);
        this.count -= iMin;
        this.notFull.signal();
        return iMin;
    }

    public byte poll(long j10, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (this.count == 0) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return (byte) 0;
                }
                nanos = this.notEmpty.awaitNanos(nanos);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        byte bDequeue = dequeue();
        reentrantLock.unlock();
        return bDequeue;
    }

    public ByteArrayBlockingQueue(int i10, boolean z10, Collection<Byte> collection) {
        this(i10, z10);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            try {
                int i11 = 0;
                int i12 = 0;
                for (Byte b10 : collection) {
                    checkNotNull(b10);
                    int i13 = i12 + 1;
                    this.items[i12] = b10.byteValue();
                    i12 = i13;
                }
                this.count = i12;
                if (i12 != i10) {
                    i11 = i12;
                }
                this.putIndex = i11;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean offer(byte b10, long j10, TimeUnit timeUnit) throws InterruptedException {
        checkNotNull(Byte.valueOf(b10));
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (this.count == this.items.length) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.notFull.awaitNanos(nanos);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        enqueue(b10);
        reentrantLock.unlock();
        return true;
    }
}
