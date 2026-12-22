package j$.util.stream;

import j$.lang.Iterable;
import j$.util.C1229q;
import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.Spliterators;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.stream.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1247c3 extends AbstractC1243c implements Consumer, Iterable, Iterable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f29442e = new Object[1 << 4];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[][] f29443f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    public final void p(long j10) {
        long length;
        int i10 = this.f29438c;
        if (i10 == 0) {
            length = this.f29442e.length;
        } else {
            length = this.f29439d[i10] + ((long) this.f29443f[i10].length);
        }
        if (j10 > length) {
            if (this.f29443f == null) {
                Object[][] objArr = new Object[8][];
                this.f29443f = objArr;
                this.f29439d = new long[8];
                objArr[0] = this.f29442e;
            }
            int i11 = i10 + 1;
            while (j10 > length) {
                Object[][] objArr2 = this.f29443f;
                if (i11 >= objArr2.length) {
                    int length2 = objArr2.length * 2;
                    this.f29443f = (Object[][]) Arrays.copyOf(objArr2, length2);
                    this.f29439d = Arrays.copyOf(this.f29439d, length2);
                }
                int iMin = this.f29436a;
                if (i11 != 0 && i11 != 1) {
                    iMin = Math.min((iMin + i11) - 1, 30);
                }
                int i12 = 1 << iMin;
                Object[][] objArr3 = this.f29443f;
                objArr3[i11] = new Object[i12];
                long[] jArr = this.f29439d;
                int i13 = i11 - 1;
                jArr[i11] = jArr[i13] + ((long) objArr3[i13].length);
                length += (long) i12;
                i11++;
            }
        }
    }

    @Override // j$.util.stream.AbstractC1243c
    public final void clear() {
        Object[][] objArr = this.f29443f;
        if (objArr != null) {
            this.f29442e = objArr[0];
            int i10 = 0;
            while (true) {
                Object[] objArr2 = this.f29442e;
                if (i10 >= objArr2.length) {
                    break;
                }
                objArr2[i10] = null;
                i10++;
            }
            this.f29443f = null;
            this.f29439d = null;
        } else {
            for (int i11 = 0; i11 < this.f29437b; i11++) {
                this.f29442e[i11] = null;
            }
        }
        this.f29437b = 0;
        this.f29438c = 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Spliterators.iterator(spliterator());
    }

    @Override // java.lang.Iterable, j$.lang.Iterable
    public void forEach(Consumer consumer) {
        for (int i10 = 0; i10 < this.f29438c; i10++) {
            for (Object obj : this.f29443f[i10]) {
                consumer.accept(obj);
            }
        }
        for (int i11 = 0; i11 < this.f29437b; i11++) {
            consumer.accept(this.f29442e[i11]);
        }
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        long length;
        int i10 = this.f29437b;
        Object[] objArr = this.f29442e;
        if (i10 == objArr.length) {
            if (this.f29443f == null) {
                Object[][] objArr2 = new Object[8][];
                this.f29443f = objArr2;
                this.f29439d = new long[8];
                objArr2[0] = objArr;
            }
            int i11 = this.f29438c;
            int i12 = i11 + 1;
            Object[][] objArr3 = this.f29443f;
            if (i12 >= objArr3.length || objArr3[i12] == null) {
                if (i11 == 0) {
                    length = objArr.length;
                } else {
                    length = ((long) objArr3[i11].length) + this.f29439d[i11];
                }
                p(length + 1);
            }
            this.f29437b = 0;
            int i13 = this.f29438c + 1;
            this.f29438c = i13;
            this.f29442e = this.f29443f[i13];
        }
        Object[] objArr4 = this.f29442e;
        int i14 = this.f29437b;
        this.f29437b = i14 + 1;
        objArr4[i14] = obj;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new C1229q(11, arrayList));
        return "SpinedBuffer:" + arrayList.toString();
    }

    @Override // java.lang.Iterable, j$.lang.Iterable, j$.util.Collection
    public j$.util.Spliterator spliterator() {
        return new T2(this, 0, this.f29438c, 0, this.f29437b);
    }
}
