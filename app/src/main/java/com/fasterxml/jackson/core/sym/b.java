package com.fasterxml.jackson.core.sym;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import g3.w;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int HASH_MULT = 33;
    protected a[] _buckets;
    protected boolean _canonicalize;
    protected final int _flags;
    protected boolean _hashShared;
    protected int _indexMask;
    protected int _longestCollisionList;
    protected BitSet _overflows;
    protected final b _parent;
    protected final int _seed;
    protected int _size;
    protected int _sizeThreshold;
    protected String[] _symbols;
    protected final AtomicReference<C0259b> _tableInfo;

    public static final class a {
        public final int length;
        public final a next;
        public final String symbol;

        public a(String str, a aVar) {
            this.symbol = str;
            this.next = aVar;
            this.length = aVar != null ? 1 + aVar.length : 1;
        }

        public String has(char[] cArr, int i10, int i11) {
            if (this.symbol.length() != i11) {
                return null;
            }
            int i12 = 0;
            while (this.symbol.charAt(i12) == cArr[i10 + i12]) {
                i12++;
                if (i12 >= i11) {
                    return this.symbol;
                }
            }
            return null;
        }
    }

    public b(int i10) {
        this._parent = null;
        this._seed = i10;
        this._canonicalize = true;
        this._flags = -1;
        this._hashShared = false;
        this._longestCollisionList = 0;
        this._tableInfo = new AtomicReference<>(C0259b.createInitial(64));
    }

    public static b createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    public static int d(int i10) {
        return i10 - (i10 >> 2);
    }

    public int _hashToIndex(int i10) {
        int i11 = i10 + (i10 >>> 15);
        int i12 = i11 ^ (i11 << 7);
        return (i12 + (i12 >>> 3)) & this._indexMask;
    }

    public void _reportTooManyCollisions(int i10) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this._size + ") now exceeds maximum, " + i10 + " -- suspect a DoS attack based on hash collisions");
    }

    public final String a(char[] cArr, int i10, int i11, int i12, int i13) {
        if (this._hashShared) {
            e();
            this._hashShared = false;
        } else if (this._size >= this._sizeThreshold) {
            g();
            i13 = _hashToIndex(calcHash(cArr, i10, i11));
        }
        String str = new String(cArr, i10, i11);
        if (JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(this._flags)) {
            str = InternCache.instance.intern(str);
        }
        this._size++;
        String[] strArr = this._symbols;
        if (strArr[i13] == null) {
            strArr[i13] = str;
            return str;
        }
        int i14 = i13 >> 1;
        a aVar = new a(str, this._buckets[i14]);
        int i15 = aVar.length;
        if (i15 > 150) {
            c(i14, aVar, i13);
            return str;
        }
        this._buckets[i14] = aVar;
        this._longestCollisionList = Math.max(i15, this._longestCollisionList);
        return str;
    }

    public final String b(char[] cArr, int i10, int i11, a aVar) {
        while (aVar != null) {
            String strHas = aVar.has(cArr, i10, i11);
            if (strHas != null) {
                return strHas;
            }
            aVar = aVar.next;
        }
        return null;
    }

    public int bucketCount() {
        return this._symbols.length;
    }

    public final void c(int i10, a aVar, int i11) {
        BitSet bitSet = this._overflows;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this._overflows = bitSet2;
            bitSet2.set(i10);
        } else if (bitSet.get(i10)) {
            if (JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(this._flags)) {
                _reportTooManyCollisions(150);
            }
            this._canonicalize = false;
        } else {
            this._overflows.set(i10);
        }
        this._symbols[i11] = aVar.symbol;
        this._buckets[i10] = null;
        this._size -= aVar.length;
        this._longestCollisionList = -1;
    }

    public int calcHash(char[] cArr, int i10, int i11) {
        int i12 = this._seed;
        int i13 = i11 + i10;
        while (i10 < i13) {
            i12 = (i12 * 33) + cArr[i10];
            i10++;
        }
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    public int collisionCount() {
        int i10 = 0;
        for (a aVar : this._buckets) {
            if (aVar != null) {
                i10 += aVar.length;
            }
        }
        return i10;
    }

    public final void e() {
        String[] strArr = this._symbols;
        this._symbols = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this._buckets;
        this._buckets = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    public final void f(C0259b c0259b) {
        int i10 = c0259b.f17993a;
        C0259b c0259b2 = this._tableInfo.get();
        if (i10 == c0259b2.f17993a) {
            return;
        }
        if (i10 > 12000) {
            c0259b = C0259b.createInitial(64);
        }
        w.a(this._tableInfo, c0259b2, c0259b);
    }

    public String findSymbol(char[] cArr, int i10, int i11, int i12) {
        if (i11 < 1) {
            return "";
        }
        if (!this._canonicalize) {
            return new String(cArr, i10, i11);
        }
        int i_hashToIndex = _hashToIndex(i12);
        String str = this._symbols[i_hashToIndex];
        if (str != null) {
            if (str.length() == i11) {
                int i13 = 0;
                while (str.charAt(i13) == cArr[i10 + i13]) {
                    i13++;
                    if (i13 == i11) {
                        return str;
                    }
                }
            }
            a aVar = this._buckets[i_hashToIndex >> 1];
            if (aVar != null) {
                String strHas = aVar.has(cArr, i10, i11);
                if (strHas != null) {
                    return strHas;
                }
                String strB = b(cArr, i10, i11, aVar.next);
                if (strB != null) {
                    return strB;
                }
            }
        }
        return a(cArr, i10, i11, i12, i_hashToIndex);
    }

    public final void g() {
        String[] strArr = this._symbols;
        int length = strArr.length;
        int i10 = length + length;
        if (i10 > 65536) {
            this._size = 0;
            this._canonicalize = false;
            this._symbols = new String[64];
            this._buckets = new a[32];
            this._indexMask = 63;
            this._hashShared = false;
            return;
        }
        a[] aVarArr = this._buckets;
        this._symbols = new String[i10];
        this._buckets = new a[i10 >> 1];
        this._indexMask = i10 - 1;
        this._sizeThreshold = d(i10);
        int i11 = 0;
        int iMax = 0;
        for (String str : strArr) {
            if (str != null) {
                i11++;
                int i_hashToIndex = _hashToIndex(calcHash(str));
                String[] strArr2 = this._symbols;
                if (strArr2[i_hashToIndex] == null) {
                    strArr2[i_hashToIndex] = str;
                } else {
                    int i12 = i_hashToIndex >> 1;
                    a aVar = new a(str, this._buckets[i12]);
                    this._buckets[i12] = aVar;
                    iMax = Math.max(iMax, aVar.length);
                }
            }
        }
        int i13 = length >> 1;
        for (int i14 = 0; i14 < i13; i14++) {
            for (a aVar2 = aVarArr[i14]; aVar2 != null; aVar2 = aVar2.next) {
                i11++;
                String str2 = aVar2.symbol;
                int i_hashToIndex2 = _hashToIndex(calcHash(str2));
                String[] strArr3 = this._symbols;
                if (strArr3[i_hashToIndex2] == null) {
                    strArr3[i_hashToIndex2] = str2;
                } else {
                    int i15 = i_hashToIndex2 >> 1;
                    a aVar3 = new a(str2, this._buckets[i15]);
                    this._buckets[i15] = aVar3;
                    iMax = Math.max(iMax, aVar3.length);
                }
            }
        }
        this._longestCollisionList = iMax;
        this._overflows = null;
        if (i11 != this._size) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this._size), Integer.valueOf(i11)));
        }
    }

    public int hashSeed() {
        return this._seed;
    }

    public b makeChild(int i10) {
        return new b(this, i10, this._seed, this._tableInfo.get());
    }

    public int maxCollisionLength() {
        return this._longestCollisionList;
    }

    public boolean maybeDirty() {
        return !this._hashShared;
    }

    public void release() {
        b bVar;
        if (maybeDirty() && (bVar = this._parent) != null && this._canonicalize) {
            bVar.f(new C0259b(this));
            this._hashShared = true;
        }
    }

    public int size() {
        AtomicReference<C0259b> atomicReference = this._tableInfo;
        return atomicReference != null ? atomicReference.get().f17993a : this._size;
    }

    public void verifyInternalConsistency() {
        int length = this._symbols.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (this._symbols[i11] != null) {
                i10++;
            }
        }
        int i12 = length >> 1;
        for (int i13 = 0; i13 < i12; i13++) {
            for (a aVar = this._buckets[i13]; aVar != null; aVar = aVar.next) {
                i10++;
            }
        }
        if (i10 != this._size) {
            throw new IllegalStateException(String.format("Internal error: expected internal size %d vs calculated count %d", Integer.valueOf(this._size), Integer.valueOf(i10)));
        }
    }

    public static b createRoot(int i10) {
        return new b(i10);
    }

    public int calcHash(String str) {
        int length = str.length();
        int iCharAt = this._seed;
        for (int i10 = 0; i10 < length; i10++) {
            iCharAt = (iCharAt * 33) + str.charAt(i10);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.sym.b$b, reason: collision with other inner class name */
    public static final class C0259b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String[] f17995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a[] f17996d;

        public C0259b(int i10, int i11, String[] strArr, a[] aVarArr) {
            this.f17993a = i10;
            this.f17994b = i11;
            this.f17995c = strArr;
            this.f17996d = aVarArr;
        }

        public static C0259b createInitial(int i10) {
            return new C0259b(0, 0, new String[i10], new a[i10 >> 1]);
        }

        public C0259b(b bVar) {
            this.f17993a = bVar._size;
            this.f17994b = bVar._longestCollisionList;
            this.f17995c = bVar._symbols;
            this.f17996d = bVar._buckets;
        }
    }

    public b(b bVar, int i10, int i11, C0259b c0259b) {
        this._parent = bVar;
        this._seed = i11;
        this._tableInfo = null;
        this._flags = i10;
        this._canonicalize = JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i10);
        String[] strArr = c0259b.f17995c;
        this._symbols = strArr;
        this._buckets = c0259b.f17996d;
        this._size = c0259b.f17993a;
        this._longestCollisionList = c0259b.f17994b;
        int length = strArr.length;
        this._sizeThreshold = d(length);
        this._indexMask = length - 1;
        this._hashShared = true;
    }
}
