package com.fasterxml.jackson.core.sym;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import g3.w;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    protected static final int MAX_ENTRIES_FOR_REUSE = 6000;
    protected int _count;
    protected final boolean _failOnDoS;
    protected int[] _hashArea;
    protected boolean _hashShared;
    protected int _hashSize;
    protected final boolean _intern;
    protected int _longNameOffset;
    protected String[] _names;
    protected final a _parent;
    protected int _secondaryStart;
    protected final int _seed;
    protected int _spilloverEnd;
    protected final AtomicReference<C0258a> _tableInfo;
    protected int _tertiaryShift;
    protected int _tertiaryStart;

    public a(int i10, int i11) {
        this._parent = null;
        this._count = 0;
        this._hashShared = true;
        this._seed = i11;
        this._intern = false;
        this._failOnDoS = true;
        int i12 = 16;
        if (i10 < 16) {
            i10 = i12;
        } else if (((i10 - 1) & i10) != 0) {
            while (i12 < i10) {
                i12 += i12;
            }
            i10 = i12;
        }
        this._tableInfo = new AtomicReference<>(C0258a.createInitial(i10));
    }

    public static int c(int i10) {
        int i11 = i10 >> 2;
        if (i11 < 64) {
            return 4;
        }
        if (i11 <= 256) {
            return 5;
        }
        return i11 <= 1024 ? 6 : 7;
    }

    public static a createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    public void _reportTooManyCollisions() {
        if (this._hashSize <= 1024) {
            return;
        }
        throw new IllegalStateException("Spill-over slots in symbol table with " + this._count + " entries, hash area of " + this._hashSize + " slots is now full (all " + (this._hashSize >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    public final int a(int[] iArr, int i10) {
        int i11 = this._longNameOffset;
        int i12 = i11 + i10;
        int[] iArr2 = this._hashArea;
        if (i12 > iArr2.length) {
            this._hashArea = Arrays.copyOf(this._hashArea, this._hashArea.length + Math.max(i12 - iArr2.length, Math.min(4096, this._hashSize)));
        }
        System.arraycopy(iArr, 0, this._hashArea, i11, i10);
        this._longNameOffset += i10;
        return i11;
    }

    public String addName(String str, int i10) {
        n();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int iE = e(calcHash(i10));
        int[] iArr = this._hashArea;
        iArr[iE] = i10;
        iArr[iE + 3] = 1;
        this._names[iE >> 2] = str;
        this._count++;
        return str;
    }

    public final int b(int i10) {
        return (i10 & (this._hashSize - 1)) << 2;
    }

    public int bucketCount() {
        return this._hashSize;
    }

    public int calcHash(int i10) {
        int i11 = i10 ^ this._seed;
        int i12 = i11 + (i11 >>> 16);
        int i13 = i12 ^ (i12 << 3);
        return i13 + (i13 >>> 12);
    }

    public final boolean d() {
        if (this._count <= (this._hashSize >> 1)) {
            return false;
        }
        int iK = (this._spilloverEnd - k()) >> 2;
        int i10 = this._count;
        return iK > ((i10 + 1) >> 7) || ((double) i10) > ((double) this._hashSize) * 0.8d;
    }

    public final int e(int i10) {
        int iB = b(i10);
        int[] iArr = this._hashArea;
        if (iArr[iB + 3] == 0) {
            return iB;
        }
        if (d()) {
            return j(i10);
        }
        int i11 = this._secondaryStart + ((iB >> 3) << 2);
        if (iArr[i11 + 3] == 0) {
            return i11;
        }
        int i12 = this._tertiaryStart;
        int i13 = this._tertiaryShift;
        int i14 = i12 + ((iB >> (i13 + 2)) << i13);
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            if (iArr[i14 + 3] == 0) {
                return i14;
            }
            i14 += 4;
        }
        int i16 = this._spilloverEnd;
        int i17 = i16 + 4;
        this._spilloverEnd = i17;
        if (i17 < (this._hashSize << 3)) {
            return i16;
        }
        if (this._failOnDoS) {
            _reportTooManyCollisions();
        }
        return j(i10);
    }

    public final String f(int i10, int i11) {
        int i12 = this._tertiaryStart;
        int i13 = this._tertiaryShift;
        int i14 = i12 + ((i10 >> (i13 + 2)) << i13);
        int[] iArr = this._hashArea;
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            int i16 = iArr[i14 + 3];
            if (i11 == iArr[i14] && 1 == i16) {
                return this._names[i14 >> 2];
            }
            if (i16 == 0) {
                return null;
            }
            i14 += 4;
        }
        for (int iK = k(); iK < this._spilloverEnd; iK += 4) {
            if (i11 == iArr[iK] && 1 == iArr[iK + 3]) {
                return this._names[iK >> 2];
            }
        }
        return null;
    }

    public String findName(int i10) {
        int iB = b(calcHash(i10));
        int[] iArr = this._hashArea;
        int i11 = iArr[iB + 3];
        if (i11 == 1) {
            if (iArr[iB] == i10) {
                return this._names[iB >> 2];
            }
        } else if (i11 == 0) {
            return null;
        }
        int i12 = this._secondaryStart + ((iB >> 3) << 2);
        int i13 = iArr[i12 + 3];
        if (i13 == 1) {
            if (iArr[i12] == i10) {
                return this._names[i12 >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        return f(iB, i10);
    }

    public final String g(int i10, int i11, int i12) {
        int i13 = this._tertiaryStart;
        int i14 = this._tertiaryShift;
        int i15 = i13 + ((i10 >> (i14 + 2)) << i14);
        int[] iArr = this._hashArea;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr[i15 + 3];
            if (i11 == iArr[i15] && i12 == iArr[i15 + 1] && 2 == i17) {
                return this._names[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int iK = k(); iK < this._spilloverEnd; iK += 4) {
            if (i11 == iArr[iK] && i12 == iArr[iK + 1] && 2 == iArr[iK + 3]) {
                return this._names[iK >> 2];
            }
        }
        return null;
    }

    public final String h(int i10, int i11, int i12, int i13) {
        int i14 = this._tertiaryStart;
        int i15 = this._tertiaryShift;
        int i16 = i14 + ((i10 >> (i15 + 2)) << i15);
        int[] iArr = this._hashArea;
        int i17 = (1 << i15) + i16;
        while (i16 < i17) {
            int i18 = iArr[i16 + 3];
            if (i11 == iArr[i16] && i12 == iArr[i16 + 1] && i13 == iArr[i16 + 2] && 3 == i18) {
                return this._names[i16 >> 2];
            }
            if (i18 == 0) {
                return null;
            }
            i16 += 4;
        }
        for (int iK = k(); iK < this._spilloverEnd; iK += 4) {
            if (i11 == iArr[iK] && i12 == iArr[iK + 1] && i13 == iArr[iK + 2] && 3 == iArr[iK + 3]) {
                return this._names[iK >> 2];
            }
        }
        return null;
    }

    public int hashSeed() {
        return this._seed;
    }

    public final String i(int i10, int i11, int[] iArr, int i12) {
        int i13 = this._tertiaryStart;
        int i14 = this._tertiaryShift;
        int i15 = i13 + ((i10 >> (i14 + 2)) << i14);
        int[] iArr2 = this._hashArea;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr2[i15 + 3];
            if (i11 == iArr2[i15] && i12 == i17 && l(iArr, i12, iArr2[i15 + 1])) {
                return this._names[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int iK = k(); iK < this._spilloverEnd; iK += 4) {
            if (i11 == iArr2[iK] && i12 == iArr2[iK + 3] && l(iArr, i12, iArr2[iK + 1])) {
                return this._names[iK >> 2];
            }
        }
        return null;
    }

    public boolean isCanonicalizing() {
        return this._parent != null;
    }

    public final int j(int i10) {
        q();
        int iB = b(i10);
        int[] iArr = this._hashArea;
        if (iArr[iB + 3] == 0) {
            return iB;
        }
        int i11 = this._secondaryStart + ((iB >> 3) << 2);
        if (iArr[i11 + 3] == 0) {
            return i11;
        }
        int i12 = this._tertiaryStart;
        int i13 = this._tertiaryShift;
        int i14 = i12 + ((iB >> (i13 + 2)) << i13);
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            if (iArr[i14 + 3] == 0) {
                return i14;
            }
            i14 += 4;
        }
        int i16 = this._spilloverEnd;
        this._spilloverEnd = i16 + 4;
        return i16;
    }

    public final int k() {
        int i10 = this._hashSize;
        return (i10 << 3) - i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(int[] r8, int r9, int r10) {
        /*
            r7 = this;
            int[] r0 = r7._hashArea
            r1 = 1
            r2 = 0
            switch(r9) {
                case 4: goto L42;
                case 5: goto L34;
                case 6: goto L26;
                case 7: goto L18;
                case 8: goto Lc;
                default: goto L7;
            }
        L7:
            boolean r8 = r7.m(r8, r9, r10)
            return r8
        Lc:
            r9 = r8[r2]
            int r3 = r10 + 1
            r10 = r0[r10]
            if (r9 == r10) goto L15
            return r2
        L15:
            r9 = r1
            r10 = r3
            goto L19
        L18:
            r9 = r2
        L19:
            int r3 = r9 + 1
            r9 = r8[r9]
            int r4 = r10 + 1
            r10 = r0[r10]
            if (r9 == r10) goto L24
            return r2
        L24:
            r10 = r4
            goto L27
        L26:
            r3 = r2
        L27:
            int r9 = r3 + 1
            r3 = r8[r3]
            int r4 = r10 + 1
            r10 = r0[r10]
            if (r3 == r10) goto L32
            return r2
        L32:
            r10 = r4
            goto L35
        L34:
            r9 = r2
        L35:
            int r3 = r9 + 1
            r9 = r8[r9]
            int r4 = r10 + 1
            r10 = r0[r10]
            if (r9 == r10) goto L40
            return r2
        L40:
            r10 = r4
            goto L43
        L42:
            r3 = r2
        L43:
            int r9 = r3 + 1
            r4 = r8[r3]
            int r5 = r10 + 1
            r6 = r0[r10]
            if (r4 == r6) goto L4e
            return r2
        L4e:
            int r4 = r3 + 2
            r9 = r8[r9]
            int r6 = r10 + 2
            r5 = r0[r5]
            if (r9 == r5) goto L59
            return r2
        L59:
            int r3 = r3 + 3
            r9 = r8[r4]
            int r10 = r10 + 3
            r4 = r0[r6]
            if (r9 == r4) goto L64
            return r2
        L64:
            r8 = r8[r3]
            r9 = r0[r10]
            if (r8 == r9) goto L6b
            return r2
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.sym.a.l(int[], int, int):boolean");
    }

    public final boolean m(int[] iArr, int i10, int i11) {
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            int i14 = i11 + 1;
            if (iArr[i12] != this._hashArea[i11]) {
                return false;
            }
            if (i13 >= i10) {
                return true;
            }
            i12 = i13;
            i11 = i14;
        }
    }

    public a makeChild(int i10) {
        return new a(this, this._seed, this._tableInfo.get(), JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i10), JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i10));
    }

    public a makeChildOrPlaceholder(int i10) {
        return JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i10) ? new a(this, this._seed, this._tableInfo.get(), JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i10), JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i10)) : new a(this._tableInfo.get());
    }

    public boolean maybeDirty() {
        return !this._hashShared;
    }

    public final void n() {
        if (this._hashShared) {
            if (this._parent == null) {
                if (this._count != 0) {
                    throw new IllegalStateException("Cannot add names to Placeholder symbol table");
                }
                throw new IllegalStateException("Cannot add names to Root symbol table");
            }
            int[] iArr = this._hashArea;
            this._hashArea = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this._names;
            this._names = (String[]) Arrays.copyOf(strArr, strArr.length);
            this._hashShared = false;
        }
    }

    public final void o(C0258a c0258a) {
        int i10 = c0258a.count;
        C0258a c0258a2 = this._tableInfo.get();
        if (i10 == c0258a2.count) {
            return;
        }
        if (i10 > MAX_ENTRIES_FOR_REUSE) {
            c0258a = C0258a.createInitial(64);
        }
        w.a(this._tableInfo, c0258a2, c0258a);
    }

    public final void p(boolean z10) {
        this._count = 0;
        this._spilloverEnd = k();
        this._longNameOffset = this._hashSize << 3;
        if (z10) {
            Arrays.fill(this._hashArea, 0);
            Arrays.fill(this._names, (Object) null);
        }
    }

    public int primaryCount() {
        int i10 = this._secondaryStart;
        int i11 = 0;
        for (int i12 = 3; i12 < i10; i12 += 4) {
            if (this._hashArea[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    public final void q() {
        this._hashShared = false;
        int[] iArr = this._hashArea;
        String[] strArr = this._names;
        int i10 = this._hashSize;
        int i11 = this._count;
        int i12 = i10 + i10;
        int i13 = this._spilloverEnd;
        if (i12 > 65536) {
            p(true);
            return;
        }
        this._hashArea = new int[iArr.length + (i10 << 3)];
        this._hashSize = i12;
        int i14 = i12 << 2;
        this._secondaryStart = i14;
        this._tertiaryStart = i14 + (i14 >> 1);
        this._tertiaryShift = c(i12);
        this._names = new String[strArr.length << 1];
        p(false);
        int[] iArr2 = new int[16];
        int i15 = 0;
        for (int i16 = 0; i16 < i13; i16 += 4) {
            int i17 = iArr[i16 + 3];
            if (i17 != 0) {
                i15++;
                String str = strArr[i16 >> 2];
                if (i17 == 1) {
                    iArr2[0] = iArr[i16];
                    addName(str, iArr2, 1);
                } else if (i17 == 2) {
                    iArr2[0] = iArr[i16];
                    iArr2[1] = iArr[i16 + 1];
                    addName(str, iArr2, 2);
                } else if (i17 != 3) {
                    if (i17 > iArr2.length) {
                        iArr2 = new int[i17];
                    }
                    System.arraycopy(iArr, iArr[i16 + 1], iArr2, 0, i17);
                    addName(str, iArr2, i17);
                } else {
                    iArr2[0] = iArr[i16];
                    iArr2[1] = iArr[i16 + 1];
                    iArr2[2] = iArr[i16 + 2];
                    addName(str, iArr2, 3);
                }
            }
        }
        if (i15 == i11) {
            return;
        }
        throw new IllegalStateException("Failed rehash(): old count=" + i11 + ", copyCount=" + i15);
    }

    public void release() {
        if (this._parent == null || !maybeDirty()) {
            return;
        }
        this._parent.o(new C0258a(this));
        this._hashShared = true;
    }

    public int secondaryCount() {
        int i10 = this._tertiaryStart;
        int i11 = 0;
        for (int i12 = this._secondaryStart + 3; i12 < i10; i12 += 4) {
            if (this._hashArea[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    public int size() {
        AtomicReference<C0258a> atomicReference = this._tableInfo;
        return atomicReference != null ? atomicReference.get().count : this._count;
    }

    public int spilloverCount() {
        return (this._spilloverEnd - k()) >> 2;
    }

    public int tertiaryCount() {
        int i10 = this._tertiaryStart + 3;
        int i11 = this._hashSize + i10;
        int i12 = 0;
        while (i10 < i11) {
            if (this._hashArea[i10] != 0) {
                i12++;
            }
            i10 += 4;
        }
        return i12;
    }

    public String toString() {
        int iPrimaryCount = primaryCount();
        int iSecondaryCount = secondaryCount();
        int iTertiaryCount = tertiaryCount();
        int iSpilloverCount = spilloverCount();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", a.class.getName(), Integer.valueOf(this._count), Integer.valueOf(this._hashSize), Integer.valueOf(iPrimaryCount), Integer.valueOf(iSecondaryCount), Integer.valueOf(iTertiaryCount), Integer.valueOf(iSpilloverCount), Integer.valueOf(iPrimaryCount + iSecondaryCount + iTertiaryCount + iSpilloverCount), Integer.valueOf(totalCount()));
    }

    public int totalCount() {
        int i10 = this._hashSize << 3;
        int i11 = 0;
        for (int i12 = 3; i12 < i10; i12 += 4) {
            if (this._hashArea[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    public int calcHash(int i10, int i11) {
        int i12 = i10 + (i10 >>> 15);
        int i13 = ((i12 ^ (i12 >>> 9)) + (i11 * 33)) ^ this._seed;
        int i14 = i13 + (i13 >>> 16);
        int i15 = i14 ^ (i14 >>> 4);
        return i15 + (i15 << 3);
    }

    public static a createRoot(int i10) {
        return new a(64, i10);
    }

    public int calcHash(int i10, int i11, int i12) {
        int i13 = i10 ^ this._seed;
        int i14 = (((i13 + (i13 >>> 9)) * 31) + i11) * 33;
        int i15 = (i14 + (i14 >>> 15)) ^ i12;
        int i16 = i15 + (i15 >>> 4);
        int i17 = i16 + (i16 >>> 15);
        return i17 ^ (i17 << 9);
    }

    public int calcHash(int[] iArr, int i10) {
        if (i10 >= 4) {
            int i11 = iArr[0] ^ this._seed;
            int i12 = i11 + (i11 >>> 9) + iArr[1];
            int i13 = ((i12 + (i12 >>> 15)) * 33) ^ iArr[2];
            int i14 = i13 + (i13 >>> 4);
            for (int i15 = 3; i15 < i10; i15++) {
                int i16 = iArr[i15];
                i14 += i16 ^ (i16 >> 21);
            }
            int i17 = i14 * 65599;
            int i18 = i17 + (i17 >>> 19);
            return (i18 << 5) ^ i18;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.sym.a$a, reason: collision with other inner class name */
    public static final class C0258a {
        public final int count;
        public final int longNameOffset;
        public final int[] mainHash;
        public final String[] names;
        public final int size;
        public final int spilloverEnd;
        public final int tertiaryShift;

        public C0258a(int i10, int i11, int i12, int[] iArr, String[] strArr, int i13, int i14) {
            this.size = i10;
            this.count = i11;
            this.tertiaryShift = i12;
            this.mainHash = iArr;
            this.names = strArr;
            this.spilloverEnd = i13;
            this.longNameOffset = i14;
        }

        public static C0258a createInitial(int i10) {
            int i11 = i10 << 3;
            return new C0258a(i10, 0, a.c(i10), new int[i11], new String[i10 << 1], i11 - i10, i11);
        }

        public C0258a(a aVar) {
            this.size = aVar._hashSize;
            this.count = aVar._count;
            this.tertiaryShift = aVar._tertiaryShift;
            this.mainHash = aVar._hashArea;
            this.names = aVar._names;
            this.spilloverEnd = aVar._spilloverEnd;
            this.longNameOffset = aVar._longNameOffset;
        }
    }

    public a(a aVar, int i10, C0258a c0258a, boolean z10, boolean z11) {
        this._parent = aVar;
        this._seed = i10;
        this._intern = z10;
        this._failOnDoS = z11;
        this._tableInfo = null;
        this._count = c0258a.count;
        int i11 = c0258a.size;
        this._hashSize = i11;
        int i12 = i11 << 2;
        this._secondaryStart = i12;
        this._tertiaryStart = i12 + (i12 >> 1);
        this._tertiaryShift = c0258a.tertiaryShift;
        this._hashArea = c0258a.mainHash;
        this._names = c0258a.names;
        this._spilloverEnd = c0258a.spilloverEnd;
        this._longNameOffset = c0258a.longNameOffset;
        this._hashShared = true;
    }

    public String addName(String str, int i10, int i11) {
        n();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int iE = e(calcHash(i10, i11));
        int[] iArr = this._hashArea;
        iArr[iE] = i10;
        iArr[iE + 1] = i11;
        iArr[iE + 3] = 2;
        this._names[iE >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int i10, int i11) {
        int iB = b(calcHash(i10, i11));
        int[] iArr = this._hashArea;
        int i12 = iArr[iB + 3];
        if (i12 == 2) {
            if (i10 == iArr[iB] && i11 == iArr[iB + 1]) {
                return this._names[iB >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this._secondaryStart + ((iB >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 2) {
            if (i10 == iArr[i13] && i11 == iArr[i13 + 1]) {
                return this._names[i13 >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        return g(iB, i10, i11);
    }

    public String addName(String str, int i10, int i11, int i12) {
        n();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int iE = e(calcHash(i10, i11, i12));
        int[] iArr = this._hashArea;
        iArr[iE] = i10;
        iArr[iE + 1] = i11;
        iArr[iE + 2] = i12;
        iArr[iE + 3] = 3;
        this._names[iE >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int i10, int i11, int i12) {
        int iB = b(calcHash(i10, i11, i12));
        int[] iArr = this._hashArea;
        int i13 = iArr[iB + 3];
        if (i13 == 3) {
            if (i10 == iArr[iB] && iArr[iB + 1] == i11 && iArr[iB + 2] == i12) {
                return this._names[iB >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        int i14 = this._secondaryStart + ((iB >> 3) << 2);
        int i15 = iArr[i14 + 3];
        if (i15 == 3) {
            if (i10 == iArr[i14] && iArr[i14 + 1] == i11 && iArr[i14 + 2] == i12) {
                return this._names[i14 >> 2];
            }
        } else if (i15 == 0) {
            return null;
        }
        return h(iB, i10, i11, i12);
    }

    public a(C0258a c0258a) {
        this._parent = null;
        this._seed = 0;
        this._intern = false;
        this._failOnDoS = true;
        this._tableInfo = null;
        this._count = -1;
        int[] iArr = c0258a.mainHash;
        this._hashArea = iArr;
        this._names = c0258a.names;
        this._hashSize = c0258a.size;
        int length = iArr.length;
        this._secondaryStart = length;
        this._tertiaryStart = length;
        this._tertiaryShift = 1;
        this._spilloverEnd = length;
        this._longNameOffset = length;
        this._hashShared = true;
    }

    public String addName(String str, int[] iArr, int i10) {
        int iE;
        n();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        if (i10 == 1) {
            iE = e(calcHash(iArr[0]));
            int[] iArr2 = this._hashArea;
            iArr2[iE] = iArr[0];
            iArr2[iE + 3] = 1;
        } else if (i10 == 2) {
            iE = e(calcHash(iArr[0], iArr[1]));
            int[] iArr3 = this._hashArea;
            iArr3[iE] = iArr[0];
            iArr3[iE + 1] = iArr[1];
            iArr3[iE + 3] = 2;
        } else if (i10 != 3) {
            int iCalcHash = calcHash(iArr, i10);
            iE = e(iCalcHash);
            this._hashArea[iE] = iCalcHash;
            int iA = a(iArr, i10);
            int[] iArr4 = this._hashArea;
            iArr4[iE + 1] = iA;
            iArr4[iE + 3] = i10;
        } else {
            int iE2 = e(calcHash(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this._hashArea;
            iArr5[iE2] = iArr[0];
            iArr5[iE2 + 1] = iArr[1];
            iArr5[iE2 + 2] = iArr[2];
            iArr5[iE2 + 3] = 3;
            iE = iE2;
        }
        this._names[iE >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int[] iArr, int i10) {
        if (i10 < 4) {
            if (i10 == 1) {
                return findName(iArr[0]);
            }
            if (i10 == 2) {
                return findName(iArr[0], iArr[1]);
            }
            if (i10 != 3) {
                return "";
            }
            return findName(iArr[0], iArr[1], iArr[2]);
        }
        int iCalcHash = calcHash(iArr, i10);
        int iB = b(iCalcHash);
        int[] iArr2 = this._hashArea;
        int i11 = iArr2[iB + 3];
        if (iCalcHash == iArr2[iB] && i11 == i10 && l(iArr, i10, iArr2[iB + 1])) {
            return this._names[iB >> 2];
        }
        if (i11 == 0) {
            return null;
        }
        int i12 = this._secondaryStart + ((iB >> 3) << 2);
        int i13 = iArr2[i12 + 3];
        if (iCalcHash == iArr2[i12] && i13 == i10 && l(iArr, i10, iArr2[i12 + 1])) {
            return this._names[i12 >> 2];
        }
        return i(iB, iCalcHash, iArr, i10);
    }
}
