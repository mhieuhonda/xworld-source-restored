package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

/* JADX INFO: loaded from: classes6.dex */
public class r extends kotlin.reflect.jvm.internal.impl.protobuf.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f31811g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.d f31813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.d f31814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31817f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack f31818a;

        public b() {
            this.f31818a = new Stack();
        }

        public final kotlin.reflect.jvm.internal.impl.protobuf.d b(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
            c(dVar);
            c(dVar2);
            kotlin.reflect.jvm.internal.impl.protobuf.d rVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.pop();
            while (!this.f31818a.isEmpty()) {
                rVar = new r((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.pop(), rVar);
            }
            return rVar;
        }

        public final void c(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            if (dVar.isBalanced()) {
                e(dVar);
                return;
            }
            if (dVar instanceof r) {
                r rVar = (r) dVar;
                c(rVar.f31813b);
                c(rVar.f31814c);
            } else {
                String strValueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        public final int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(r.f31811g, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        public final void e(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            int iD = d(dVar.size());
            int i10 = r.f31811g[iD + 1];
            if (this.f31818a.isEmpty() || ((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.peek()).size() >= i10) {
                this.f31818a.push(dVar);
                return;
            }
            int i11 = r.f31811g[iD];
            kotlin.reflect.jvm.internal.impl.protobuf.d rVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.pop();
            while (true) {
                if (this.f31818a.isEmpty() || ((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.peek()).size() >= i11) {
                    break;
                } else {
                    rVar = new r((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.pop(), rVar);
                }
            }
            r rVar2 = new r(rVar, dVar);
            while (!this.f31818a.isEmpty()) {
                if (((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.peek()).size() >= r.f31811g[d(rVar2.size()) + 1]) {
                    break;
                } else {
                    rVar2 = new r((kotlin.reflect.jvm.internal.impl.protobuf.d) this.f31818a.pop(), rVar2);
                }
            }
            this.f31818a.push(rVar2);
        }
    }

    public static class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack f31819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f31820b;

        public final m a(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            while (dVar instanceof r) {
                r rVar = (r) dVar;
                this.f31819a.push(rVar);
                dVar = rVar.f31813b;
            }
            return (m) dVar;
        }

        public final m b() {
            while (!this.f31819a.isEmpty()) {
                m mVarA = a(((r) this.f31819a.pop()).f31814c);
                if (!mVarA.isEmpty()) {
                    return mVarA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31820b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public c(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            this.f31819a = new Stack();
            this.f31820b = a(dVar);
        }

        @Override // java.util.Iterator
        public m next() {
            m mVar = this.f31820b;
            if (mVar == null) {
                throw new NoSuchElementException();
            }
            this.f31820b = b();
            return mVar;
        }
    }

    public class d implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f31821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d.a f31822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31823c;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31823c > 0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d.a
        public byte nextByte() {
            if (!this.f31822b.hasNext()) {
                this.f31822b = this.f31821a.next().iterator();
            }
            this.f31823c--;
            return this.f31822b.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public d() {
            c cVar = new c(r.this);
            this.f31821a = cVar;
            this.f31822b = cVar.next().iterator();
            this.f31823c = r.this.size();
        }

        @Override // java.util.Iterator
        public Byte next() {
            return Byte.valueOf(nextByte());
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f31811g = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f31811g;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    public static kotlin.reflect.jvm.internal.impl.protobuf.d h(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        r rVar = dVar instanceof r ? (r) dVar : null;
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() == 0) {
            return dVar2;
        }
        int size = dVar.size() + dVar2.size();
        if (size < 128) {
            return i(dVar, dVar2);
        }
        if (rVar != null && rVar.f31814c.size() + dVar2.size() < 128) {
            return new r(rVar.f31813b, i(rVar.f31814c, dVar2));
        }
        if (rVar == null || rVar.f31813b.getTreeDepth() <= rVar.f31814c.getTreeDepth() || rVar.getTreeDepth() <= dVar2.getTreeDepth()) {
            return size >= f31811g[Math.max(dVar.getTreeDepth(), dVar2.getTreeDepth()) + 1] ? new r(dVar, dVar2) : new b().b(dVar, dVar2);
        }
        return new r(rVar.f31813b, new r(rVar.f31814c, dVar2));
    }

    public static m i(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[size + size2];
        dVar.copyTo(bArr, 0, 0, size);
        dVar2.copyTo(bArr, 0, size, size2);
        return new m(bArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f31815d;
        if (i13 <= i14) {
            this.f31813b.copyToInternal(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f31814c.copyToInternal(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f31813b.copyToInternal(bArr, i10, i11, i15);
            this.f31814c.copyToInternal(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public void d(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f31815d;
        if (i12 <= i13) {
            this.f31813b.d(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f31814c.d(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f31813b.d(outputStream, i10, i14);
            this.f31814c.d(outputStream, 0, i11 - i14);
        }
    }

    public boolean equals(Object obj) {
        int iPeekCachedHashCode;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kotlin.reflect.jvm.internal.impl.protobuf.d)) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.d dVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
        if (this.f31812a != dVar.size()) {
            return false;
        }
        if (this.f31812a == 0) {
            return true;
        }
        if (this.f31817f == 0 || (iPeekCachedHashCode = dVar.peekCachedHashCode()) == 0 || this.f31817f == iPeekCachedHashCode) {
            return j(dVar);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int getTreeDepth() {
        return this.f31816e;
    }

    public int hashCode() {
        int iPartialHash = this.f31817f;
        if (iPartialHash == 0) {
            int i10 = this.f31812a;
            iPartialHash = partialHash(i10, 0, i10);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.f31817f = iPartialHash;
        }
        return iPartialHash;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public boolean isBalanced() {
        return this.f31812a >= f31811g[this.f31816e];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.f31813b.partialIsValidUtf8(0, 0, this.f31815d);
        kotlin.reflect.jvm.internal.impl.protobuf.d dVar = this.f31814c;
        return dVar.partialIsValidUtf8(iPartialIsValidUtf8, 0, dVar.size()) == 0;
    }

    public final boolean j(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
        c cVar = new c(this);
        m mVar = (m) cVar.next();
        c cVar2 = new c(dVar);
        m mVar2 = (m) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = mVar.size() - i10;
            int size2 = mVar2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? mVar.e(mVar2, i11, iMin) : mVar2.e(mVar, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f31812a;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                mVar = (m) cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                mVar2 = (m) cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public kotlin.reflect.jvm.internal.impl.protobuf.e newCodedInput() {
        return kotlin.reflect.jvm.internal.impl.protobuf.e.newInstance(new e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int partialHash(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f31815d;
        if (i13 <= i14) {
            return this.f31813b.partialHash(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f31814c.partialHash(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f31814c.partialHash(this.f31813b.partialHash(i10, i11, i15), 0, i12 - i15);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f31815d;
        if (i13 <= i14) {
            return this.f31813b.partialIsValidUtf8(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f31814c.partialIsValidUtf8(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f31814c.partialIsValidUtf8(this.f31813b.partialIsValidUtf8(i10, i11, i15), 0, i12 - i15);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int peekCachedHashCode() {
        return this.f31817f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int size() {
        return this.f31812a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public String toString(String str) throws UnsupportedEncodingException {
        return new String(toByteArray(), str);
    }

    public r(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        this.f31817f = 0;
        this.f31813b = dVar;
        this.f31814c = dVar2;
        int size = dVar.size();
        this.f31815d = size;
        this.f31812a = size + dVar2.size();
        this.f31816e = Math.max(dVar.getTreeDepth(), dVar2.getTreeDepth()) + 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d, java.lang.Iterable
    public d.a iterator() {
        return new d();
    }

    public class e extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f31825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f31826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31830f;

        public e() {
            e();
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return r.this.size() - (this.f31829e + this.f31828d);
        }

        public final void d() {
            if (this.f31826b != null) {
                int i10 = this.f31828d;
                int i11 = this.f31827c;
                if (i10 == i11) {
                    this.f31829e += i11;
                    this.f31828d = 0;
                    if (!this.f31825a.hasNext()) {
                        this.f31826b = null;
                        this.f31827c = 0;
                    } else {
                        m next = this.f31825a.next();
                        this.f31826b = next;
                        this.f31827c = next.size();
                    }
                }
            }
        }

        public final void e() {
            c cVar = new c(r.this);
            this.f31825a = cVar;
            m next = cVar.next();
            this.f31826b = next;
            this.f31827c = next.size();
            this.f31828d = 0;
            this.f31829e = 0;
        }

        public final int f(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                d();
                if (this.f31826b != null) {
                    int iMin = Math.min(this.f31827c - this.f31828d, i12);
                    if (bArr != null) {
                        this.f31826b.copyTo(bArr, this.f31828d, i10, iMin);
                        i10 += iMin;
                    }
                    this.f31828d += iMin;
                    i12 -= iMin;
                } else if (i12 == i11) {
                    return -1;
                }
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f31830f = this.f31829e + this.f31828d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            return f(bArr, i10, i11);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            e();
            f(null, 0, this.f31830f);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return f(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            d();
            m mVar = this.f31826b;
            if (mVar == null) {
                return -1;
            }
            int i10 = this.f31828d;
            this.f31828d = i10 + 1;
            return mVar.byteAt(i10) & 255;
        }
    }
}
