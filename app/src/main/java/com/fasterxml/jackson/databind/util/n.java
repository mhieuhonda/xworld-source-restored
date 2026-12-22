package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f18241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f18242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f18244d;

    public final void _copyTo(Object obj, int i10, Object[] objArr, int i11) {
        int i12 = 0;
        for (k next = this.f18241a; next != null; next = next.next()) {
            Object[] objArr2 = (Object[]) next.value();
            int length = objArr2.length;
            System.arraycopy(objArr2, 0, obj, i12, length);
            i12 += length;
        }
        System.arraycopy(objArr, 0, obj, i12, i11);
        int i13 = i12 + i11;
        if (i13 == i10) {
            return;
        }
        throw new IllegalStateException("Should have gotten " + i10 + " entries, got " + i13);
    }

    public void _reset() {
        k kVar = this.f18242b;
        if (kVar != null) {
            this.f18244d = (Object[]) kVar.value();
        }
        this.f18242b = null;
        this.f18241a = null;
        this.f18243c = 0;
    }

    public Object[] appendCompletedChunk(Object[] objArr) {
        k kVar = new k(objArr, null);
        if (this.f18241a == null) {
            this.f18242b = kVar;
            this.f18241a = kVar;
        } else {
            this.f18242b.linkNext(kVar);
            this.f18242b = kVar;
        }
        int length = objArr.length;
        this.f18243c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    public int bufferedSize() {
        return this.f18243c;
    }

    public Object[] completeAndClearBuffer(Object[] objArr, int i10) {
        int i11 = this.f18243c + i10;
        Object[] objArr2 = new Object[i11];
        _copyTo(objArr2, i11, objArr, i10);
        _reset();
        return objArr2;
    }

    public int initialCapacity() {
        Object[] objArr = this.f18244d;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public Object[] resetAndStart() {
        _reset();
        Object[] objArr = this.f18244d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f18244d = objArr2;
        return objArr2;
    }

    public Object[] resetAndStart(Object[] objArr, int i10) {
        _reset();
        Object[] objArr2 = this.f18244d;
        if (objArr2 == null || objArr2.length < i10) {
            this.f18244d = new Object[Math.max(12, i10)];
        }
        System.arraycopy(objArr, 0, this.f18244d, 0, i10);
        return this.f18244d;
    }

    public <T> T[] completeAndClearBuffer(Object[] objArr, int i10, Class<T> cls) {
        int i11 = this.f18243c + i10;
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i11));
        _copyTo(tArr, i11, objArr, i10);
        _reset();
        return tArr;
    }

    public void completeAndClearBuffer(Object[] objArr, int i10, List<Object> list) {
        int i11;
        k next = this.f18241a;
        while (true) {
            i11 = 0;
            if (next == null) {
                break;
            }
            Object[] objArr2 = (Object[]) next.value();
            int length = objArr2.length;
            while (i11 < length) {
                list.add(objArr2[i11]);
                i11++;
            }
            next = next.next();
        }
        while (i11 < i10) {
            list.add(objArr[i11]);
            i11++;
        }
        _reset();
    }
}
