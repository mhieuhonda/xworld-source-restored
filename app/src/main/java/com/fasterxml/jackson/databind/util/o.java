package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o {
    protected a _bufferHead;
    protected a _bufferTail;
    protected int _bufferedEntryCount;
    protected Object _freeBuffer;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f18245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f18247c;

        public a(Object obj, int i10) {
            this.f18245a = obj;
            this.f18246b = i10;
        }

        public int copyData(Object obj, int i10) {
            System.arraycopy(this.f18245a, 0, obj, i10, this.f18246b);
            return i10 + this.f18246b;
        }

        public Object getData() {
            return this.f18245a;
        }

        public void linkNext(a aVar) {
            if (this.f18247c != null) {
                throw new IllegalStateException();
            }
            this.f18247c = aVar;
        }

        public a next() {
            return this.f18247c;
        }
    }

    public abstract Object _constructArray(int i10);

    public void _reset() {
        a aVar = this._bufferTail;
        if (aVar != null) {
            this._freeBuffer = aVar.getData();
        }
        this._bufferTail = null;
        this._bufferHead = null;
        this._bufferedEntryCount = 0;
    }

    public final Object appendCompletedChunk(Object obj, int i10) {
        a aVar = new a(obj, i10);
        if (this._bufferHead == null) {
            this._bufferTail = aVar;
            this._bufferHead = aVar;
        } else {
            this._bufferTail.linkNext(aVar);
            this._bufferTail = aVar;
        }
        this._bufferedEntryCount += i10;
        return _constructArray(i10 < 16384 ? i10 + i10 : i10 + (i10 >> 2));
    }

    public int bufferedSize() {
        return this._bufferedEntryCount;
    }

    public Object completeAndClearBuffer(Object obj, int i10) {
        int i11 = this._bufferedEntryCount + i10;
        Object obj_constructArray = _constructArray(i11);
        int iCopyData = 0;
        for (a next = this._bufferHead; next != null; next = next.next()) {
            iCopyData = next.copyData(obj_constructArray, iCopyData);
        }
        System.arraycopy(obj, 0, obj_constructArray, iCopyData, i10);
        int i12 = iCopyData + i10;
        if (i12 == i11) {
            return obj_constructArray;
        }
        throw new IllegalStateException("Should have gotten " + i11 + " entries, got " + i12);
    }

    public Object resetAndStart() {
        _reset();
        Object obj = this._freeBuffer;
        return obj == null ? _constructArray(12) : obj;
    }
}
