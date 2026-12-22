package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;

/* JADX INFO: loaded from: classes7.dex */
public class f extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f35212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35213j;

    public f() {
        this(CryptoServicePurpose.ANY);
    }

    public final int a(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public final void b(f fVar) {
        super.copyIn(fVar);
        this.f35207d = fVar.f35207d;
        this.f35208e = fVar.f35208e;
        this.f35209f = fVar.f35209f;
        this.f35210g = fVar.f35210g;
        this.f35211h = fVar.f35211h;
        int[] iArr = fVar.f35212i;
        System.arraycopy(iArr, 0, this.f35212i, 0, iArr.length);
        this.f35213j = fVar.f35213j;
    }

    public final int c(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new f(this);
    }

    @Override // org.bouncycastle.crypto.digests.c
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.a(this, 128, this.purpose);
    }

    public final int d(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.bouncycastle.util.n.intToLittleEndian(this.f35207d, bArr, i10);
        org.bouncycastle.util.n.intToLittleEndian(this.f35208e, bArr, i10 + 4);
        org.bouncycastle.util.n.intToLittleEndian(this.f35209f, bArr, i10 + 8);
        org.bouncycastle.util.n.intToLittleEndian(this.f35210g, bArr, i10 + 12);
        org.bouncycastle.util.n.intToLittleEndian(this.f35211h, bArr, i10 + 16);
        reset();
        return 20;
    }

    public final int e(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    public final int f(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    public final int g(int i10, int i11, int i12) {
        return i10 ^ (i11 | (~i12));
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "RIPEMD160";
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processBlock() {
        int i10 = this.f35207d;
        int i11 = this.f35208e;
        int i12 = this.f35209f;
        int i13 = this.f35210g;
        int i14 = this.f35211h;
        int iA = a(c(i11, i12, i13) + i10 + this.f35212i[0], 11) + i14;
        int iA2 = a(i12, 10);
        int iA3 = a(c(iA, i11, iA2) + i14 + this.f35212i[1], 14) + i13;
        int iA4 = a(i11, 10);
        int iA5 = a(c(iA3, iA, iA4) + i13 + this.f35212i[2], 15) + iA2;
        int iA6 = a(iA, 10);
        int iA7 = a(iA2 + c(iA5, iA3, iA6) + this.f35212i[3], 12) + iA4;
        int iA8 = a(iA3, 10);
        int iA9 = a(iA4 + c(iA7, iA5, iA8) + this.f35212i[4], 5) + iA6;
        int iA10 = a(iA5, 10);
        int iA11 = a(iA6 + c(iA9, iA7, iA10) + this.f35212i[5], 8) + iA8;
        int iA12 = a(iA7, 10);
        int iA13 = a(iA8 + c(iA11, iA9, iA12) + this.f35212i[6], 7) + iA10;
        int iA14 = a(iA9, 10);
        int iA15 = a(iA10 + c(iA13, iA11, iA14) + this.f35212i[7], 9) + iA12;
        int iA16 = a(iA11, 10);
        int iA17 = a(iA12 + c(iA15, iA13, iA16) + this.f35212i[8], 11) + iA14;
        int iA18 = a(iA13, 10);
        int iA19 = a(iA14 + c(iA17, iA15, iA18) + this.f35212i[9], 13) + iA16;
        int iA20 = a(iA15, 10);
        int iA21 = a(iA16 + c(iA19, iA17, iA20) + this.f35212i[10], 14) + iA18;
        int iA22 = a(iA17, 10);
        int iA23 = a(iA18 + c(iA21, iA19, iA22) + this.f35212i[11], 15) + iA20;
        int iA24 = a(iA19, 10);
        int iA25 = a(iA20 + c(iA23, iA21, iA24) + this.f35212i[12], 6) + iA22;
        int iA26 = a(iA21, 10);
        int iA27 = a(iA22 + c(iA25, iA23, iA26) + this.f35212i[13], 7) + iA24;
        int iA28 = a(iA23, 10);
        int iA29 = a(iA24 + c(iA27, iA25, iA28) + this.f35212i[14], 9) + iA26;
        int iA30 = a(iA25, 10);
        int iA31 = a(iA26 + c(iA29, iA27, iA30) + this.f35212i[15], 8) + iA28;
        int iA32 = a(iA27, 10);
        int iA33 = a(i10 + g(i11, i12, i13) + this.f35212i[5] + 1352829926, 8) + i14;
        int iA34 = a(i12, 10);
        int iA35 = a(i14 + g(iA33, i11, iA34) + this.f35212i[14] + 1352829926, 9) + i13;
        int iA36 = a(i11, 10);
        int iA37 = a(i13 + g(iA35, iA33, iA36) + this.f35212i[7] + 1352829926, 9) + iA34;
        int iA38 = a(iA33, 10);
        int iA39 = a(iA34 + g(iA37, iA35, iA38) + this.f35212i[0] + 1352829926, 11) + iA36;
        int iA40 = a(iA35, 10);
        int iA41 = a(iA36 + g(iA39, iA37, iA40) + this.f35212i[9] + 1352829926, 13) + iA38;
        int iA42 = a(iA37, 10);
        int iA43 = a(iA38 + g(iA41, iA39, iA42) + this.f35212i[2] + 1352829926, 15) + iA40;
        int iA44 = a(iA39, 10);
        int iA45 = a(iA40 + g(iA43, iA41, iA44) + this.f35212i[11] + 1352829926, 15) + iA42;
        int iA46 = a(iA41, 10);
        int iA47 = a(iA42 + g(iA45, iA43, iA46) + this.f35212i[4] + 1352829926, 5) + iA44;
        int iA48 = a(iA43, 10);
        int iA49 = a(iA44 + g(iA47, iA45, iA48) + this.f35212i[13] + 1352829926, 7) + iA46;
        int iA50 = a(iA45, 10);
        int iA51 = a(iA46 + g(iA49, iA47, iA50) + this.f35212i[6] + 1352829926, 7) + iA48;
        int iA52 = a(iA47, 10);
        int iA53 = a(iA48 + g(iA51, iA49, iA52) + this.f35212i[15] + 1352829926, 8) + iA50;
        int iA54 = a(iA49, 10);
        int iA55 = a(iA50 + g(iA53, iA51, iA54) + this.f35212i[8] + 1352829926, 11) + iA52;
        int iA56 = a(iA51, 10);
        int iA57 = a(iA52 + g(iA55, iA53, iA56) + this.f35212i[1] + 1352829926, 14) + iA54;
        int iA58 = a(iA53, 10);
        int iA59 = a(iA54 + g(iA57, iA55, iA58) + this.f35212i[10] + 1352829926, 14) + iA56;
        int iA60 = a(iA55, 10);
        int iA61 = a(iA56 + g(iA59, iA57, iA60) + this.f35212i[3] + 1352829926, 12) + iA58;
        int iA62 = a(iA57, 10);
        int iA63 = a(iA58 + g(iA61, iA59, iA62) + this.f35212i[12] + 1352829926, 6) + iA60;
        int iA64 = a(iA59, 10);
        int iA65 = a(iA28 + d(iA31, iA29, iA32) + this.f35212i[7] + 1518500249, 7) + iA30;
        int iA66 = a(iA29, 10);
        int iA67 = a(iA30 + d(iA65, iA31, iA66) + this.f35212i[4] + 1518500249, 6) + iA32;
        int iA68 = a(iA31, 10);
        int iA69 = a(iA32 + d(iA67, iA65, iA68) + this.f35212i[13] + 1518500249, 8) + iA66;
        int iA70 = a(iA65, 10);
        int iA71 = a(iA66 + d(iA69, iA67, iA70) + this.f35212i[1] + 1518500249, 13) + iA68;
        int iA72 = a(iA67, 10);
        int iA73 = a(iA68 + d(iA71, iA69, iA72) + this.f35212i[10] + 1518500249, 11) + iA70;
        int iA74 = a(iA69, 10);
        int iA75 = a(iA70 + d(iA73, iA71, iA74) + this.f35212i[6] + 1518500249, 9) + iA72;
        int iA76 = a(iA71, 10);
        int iA77 = a(iA72 + d(iA75, iA73, iA76) + this.f35212i[15] + 1518500249, 7) + iA74;
        int iA78 = a(iA73, 10);
        int iA79 = a(iA74 + d(iA77, iA75, iA78) + this.f35212i[3] + 1518500249, 15) + iA76;
        int iA80 = a(iA75, 10);
        int iA81 = a(iA76 + d(iA79, iA77, iA80) + this.f35212i[12] + 1518500249, 7) + iA78;
        int iA82 = a(iA77, 10);
        int iA83 = a(iA78 + d(iA81, iA79, iA82) + this.f35212i[0] + 1518500249, 12) + iA80;
        int iA84 = a(iA79, 10);
        int iA85 = a(iA80 + d(iA83, iA81, iA84) + this.f35212i[9] + 1518500249, 15) + iA82;
        int iA86 = a(iA81, 10);
        int iA87 = a(iA82 + d(iA85, iA83, iA86) + this.f35212i[5] + 1518500249, 9) + iA84;
        int iA88 = a(iA83, 10);
        int iA89 = a(iA84 + d(iA87, iA85, iA88) + this.f35212i[2] + 1518500249, 11) + iA86;
        int iA90 = a(iA85, 10);
        int iA91 = a(iA86 + d(iA89, iA87, iA90) + this.f35212i[14] + 1518500249, 7) + iA88;
        int iA92 = a(iA87, 10);
        int iA93 = a(iA88 + d(iA91, iA89, iA92) + this.f35212i[11] + 1518500249, 13) + iA90;
        int iA94 = a(iA89, 10);
        int iA95 = a(iA90 + d(iA93, iA91, iA94) + this.f35212i[8] + 1518500249, 12) + iA92;
        int iA96 = a(iA91, 10);
        int iA97 = a(iA60 + f(iA63, iA61, iA64) + this.f35212i[6] + 1548603684, 9) + iA62;
        int iA98 = a(iA61, 10);
        int iA99 = a(iA62 + f(iA97, iA63, iA98) + this.f35212i[11] + 1548603684, 13) + iA64;
        int iA100 = a(iA63, 10);
        int iA101 = a(iA64 + f(iA99, iA97, iA100) + this.f35212i[3] + 1548603684, 15) + iA98;
        int iA102 = a(iA97, 10);
        int iA103 = a(iA98 + f(iA101, iA99, iA102) + this.f35212i[7] + 1548603684, 7) + iA100;
        int iA104 = a(iA99, 10);
        int iA105 = a(iA100 + f(iA103, iA101, iA104) + this.f35212i[0] + 1548603684, 12) + iA102;
        int iA106 = a(iA101, 10);
        int iA107 = a(iA102 + f(iA105, iA103, iA106) + this.f35212i[13] + 1548603684, 8) + iA104;
        int iA108 = a(iA103, 10);
        int iA109 = a(iA104 + f(iA107, iA105, iA108) + this.f35212i[5] + 1548603684, 9) + iA106;
        int iA110 = a(iA105, 10);
        int iA111 = a(iA106 + f(iA109, iA107, iA110) + this.f35212i[10] + 1548603684, 11) + iA108;
        int iA112 = a(iA107, 10);
        int iA113 = a(iA108 + f(iA111, iA109, iA112) + this.f35212i[14] + 1548603684, 7) + iA110;
        int iA114 = a(iA109, 10);
        int iA115 = a(iA110 + f(iA113, iA111, iA114) + this.f35212i[15] + 1548603684, 7) + iA112;
        int iA116 = a(iA111, 10);
        int iA117 = a(iA112 + f(iA115, iA113, iA116) + this.f35212i[8] + 1548603684, 12) + iA114;
        int iA118 = a(iA113, 10);
        int iA119 = a(iA114 + f(iA117, iA115, iA118) + this.f35212i[12] + 1548603684, 7) + iA116;
        int iA120 = a(iA115, 10);
        int iA121 = a(iA116 + f(iA119, iA117, iA120) + this.f35212i[4] + 1548603684, 6) + iA118;
        int iA122 = a(iA117, 10);
        int iA123 = a(iA118 + f(iA121, iA119, iA122) + this.f35212i[9] + 1548603684, 15) + iA120;
        int iA124 = a(iA119, 10);
        int iA125 = a(iA120 + f(iA123, iA121, iA124) + this.f35212i[1] + 1548603684, 13) + iA122;
        int iA126 = a(iA121, 10);
        int iA127 = a(iA122 + f(iA125, iA123, iA126) + this.f35212i[2] + 1548603684, 11) + iA124;
        int iA128 = a(iA123, 10);
        int iA129 = a(iA92 + e(iA95, iA93, iA96) + this.f35212i[3] + 1859775393, 11) + iA94;
        int iA130 = a(iA93, 10);
        int iA131 = a(iA94 + e(iA129, iA95, iA130) + this.f35212i[10] + 1859775393, 13) + iA96;
        int iA132 = a(iA95, 10);
        int iA133 = a(iA96 + e(iA131, iA129, iA132) + this.f35212i[14] + 1859775393, 6) + iA130;
        int iA134 = a(iA129, 10);
        int iA135 = a(iA130 + e(iA133, iA131, iA134) + this.f35212i[4] + 1859775393, 7) + iA132;
        int iA136 = a(iA131, 10);
        int iA137 = a(iA132 + e(iA135, iA133, iA136) + this.f35212i[9] + 1859775393, 14) + iA134;
        int iA138 = a(iA133, 10);
        int iA139 = a(iA134 + e(iA137, iA135, iA138) + this.f35212i[15] + 1859775393, 9) + iA136;
        int iA140 = a(iA135, 10);
        int iA141 = a(iA136 + e(iA139, iA137, iA140) + this.f35212i[8] + 1859775393, 13) + iA138;
        int iA142 = a(iA137, 10);
        int iA143 = a(iA138 + e(iA141, iA139, iA142) + this.f35212i[1] + 1859775393, 15) + iA140;
        int iA144 = a(iA139, 10);
        int iA145 = a(iA140 + e(iA143, iA141, iA144) + this.f35212i[2] + 1859775393, 14) + iA142;
        int iA146 = a(iA141, 10);
        int iA147 = a(iA142 + e(iA145, iA143, iA146) + this.f35212i[7] + 1859775393, 8) + iA144;
        int iA148 = a(iA143, 10);
        int iA149 = a(iA144 + e(iA147, iA145, iA148) + this.f35212i[0] + 1859775393, 13) + iA146;
        int iA150 = a(iA145, 10);
        int iA151 = a(iA146 + e(iA149, iA147, iA150) + this.f35212i[6] + 1859775393, 6) + iA148;
        int iA152 = a(iA147, 10);
        int iA153 = a(iA148 + e(iA151, iA149, iA152) + this.f35212i[13] + 1859775393, 5) + iA150;
        int iA154 = a(iA149, 10);
        int iA155 = a(iA150 + e(iA153, iA151, iA154) + this.f35212i[11] + 1859775393, 12) + iA152;
        int iA156 = a(iA151, 10);
        int iA157 = a(iA152 + e(iA155, iA153, iA156) + this.f35212i[5] + 1859775393, 7) + iA154;
        int iA158 = a(iA153, 10);
        int iA159 = a(iA154 + e(iA157, iA155, iA158) + this.f35212i[12] + 1859775393, 5) + iA156;
        int iA160 = a(iA155, 10);
        int iA161 = a(iA124 + e(iA127, iA125, iA128) + this.f35212i[15] + 1836072691, 9) + iA126;
        int iA162 = a(iA125, 10);
        int iA163 = a(iA126 + e(iA161, iA127, iA162) + this.f35212i[5] + 1836072691, 7) + iA128;
        int iA164 = a(iA127, 10);
        int iA165 = a(iA128 + e(iA163, iA161, iA164) + this.f35212i[1] + 1836072691, 15) + iA162;
        int iA166 = a(iA161, 10);
        int iA167 = a(iA162 + e(iA165, iA163, iA166) + this.f35212i[3] + 1836072691, 11) + iA164;
        int iA168 = a(iA163, 10);
        int iA169 = a(iA164 + e(iA167, iA165, iA168) + this.f35212i[7] + 1836072691, 8) + iA166;
        int iA170 = a(iA165, 10);
        int iA171 = a(iA166 + e(iA169, iA167, iA170) + this.f35212i[14] + 1836072691, 6) + iA168;
        int iA172 = a(iA167, 10);
        int iA173 = a(iA168 + e(iA171, iA169, iA172) + this.f35212i[6] + 1836072691, 6) + iA170;
        int iA174 = a(iA169, 10);
        int iA175 = a(iA170 + e(iA173, iA171, iA174) + this.f35212i[9] + 1836072691, 14) + iA172;
        int iA176 = a(iA171, 10);
        int iA177 = a(iA172 + e(iA175, iA173, iA176) + this.f35212i[11] + 1836072691, 12) + iA174;
        int iA178 = a(iA173, 10);
        int iA179 = a(iA174 + e(iA177, iA175, iA178) + this.f35212i[8] + 1836072691, 13) + iA176;
        int iA180 = a(iA175, 10);
        int iA181 = a(iA176 + e(iA179, iA177, iA180) + this.f35212i[12] + 1836072691, 5) + iA178;
        int iA182 = a(iA177, 10);
        int iA183 = a(iA178 + e(iA181, iA179, iA182) + this.f35212i[2] + 1836072691, 14) + iA180;
        int iA184 = a(iA179, 10);
        int iA185 = a(iA180 + e(iA183, iA181, iA184) + this.f35212i[10] + 1836072691, 13) + iA182;
        int iA186 = a(iA181, 10);
        int iA187 = a(iA182 + e(iA185, iA183, iA186) + this.f35212i[0] + 1836072691, 13) + iA184;
        int iA188 = a(iA183, 10);
        int iA189 = a(iA184 + e(iA187, iA185, iA188) + this.f35212i[4] + 1836072691, 7) + iA186;
        int iA190 = a(iA185, 10);
        int iA191 = a(iA186 + e(iA189, iA187, iA190) + this.f35212i[13] + 1836072691, 5) + iA188;
        int iA192 = a(iA187, 10);
        int iA193 = a(((iA156 + f(iA159, iA157, iA160)) + this.f35212i[1]) - 1894007588, 11) + iA158;
        int iA194 = a(iA157, 10);
        int iA195 = a(((iA158 + f(iA193, iA159, iA194)) + this.f35212i[9]) - 1894007588, 12) + iA160;
        int iA196 = a(iA159, 10);
        int iA197 = a(((iA160 + f(iA195, iA193, iA196)) + this.f35212i[11]) - 1894007588, 14) + iA194;
        int iA198 = a(iA193, 10);
        int iA199 = a(((iA194 + f(iA197, iA195, iA198)) + this.f35212i[10]) - 1894007588, 15) + iA196;
        int iA200 = a(iA195, 10);
        int iA201 = a(((iA196 + f(iA199, iA197, iA200)) + this.f35212i[0]) - 1894007588, 14) + iA198;
        int iA202 = a(iA197, 10);
        int iA203 = a(((iA198 + f(iA201, iA199, iA202)) + this.f35212i[8]) - 1894007588, 15) + iA200;
        int iA204 = a(iA199, 10);
        int iA205 = a(((iA200 + f(iA203, iA201, iA204)) + this.f35212i[12]) - 1894007588, 9) + iA202;
        int iA206 = a(iA201, 10);
        int iA207 = a(((iA202 + f(iA205, iA203, iA206)) + this.f35212i[4]) - 1894007588, 8) + iA204;
        int iA208 = a(iA203, 10);
        int iA209 = a(((iA204 + f(iA207, iA205, iA208)) + this.f35212i[13]) - 1894007588, 9) + iA206;
        int iA210 = a(iA205, 10);
        int iA211 = a(((iA206 + f(iA209, iA207, iA210)) + this.f35212i[3]) - 1894007588, 14) + iA208;
        int iA212 = a(iA207, 10);
        int iA213 = a(((iA208 + f(iA211, iA209, iA212)) + this.f35212i[7]) - 1894007588, 5) + iA210;
        int iA214 = a(iA209, 10);
        int iA215 = a(((iA210 + f(iA213, iA211, iA214)) + this.f35212i[15]) - 1894007588, 6) + iA212;
        int iA216 = a(iA211, 10);
        int iA217 = a(((iA212 + f(iA215, iA213, iA216)) + this.f35212i[14]) - 1894007588, 8) + iA214;
        int iA218 = a(iA213, 10);
        int iA219 = a(((iA214 + f(iA217, iA215, iA218)) + this.f35212i[5]) - 1894007588, 6) + iA216;
        int iA220 = a(iA215, 10);
        int iA221 = a(((iA216 + f(iA219, iA217, iA220)) + this.f35212i[6]) - 1894007588, 5) + iA218;
        int iA222 = a(iA217, 10);
        int iA223 = a(((iA218 + f(iA221, iA219, iA222)) + this.f35212i[2]) - 1894007588, 12) + iA220;
        int iA224 = a(iA219, 10);
        int iA225 = a(iA188 + d(iA191, iA189, iA192) + this.f35212i[8] + 2053994217, 15) + iA190;
        int iA226 = a(iA189, 10);
        int iA227 = a(iA190 + d(iA225, iA191, iA226) + this.f35212i[6] + 2053994217, 5) + iA192;
        int iA228 = a(iA191, 10);
        int iA229 = a(iA192 + d(iA227, iA225, iA228) + this.f35212i[4] + 2053994217, 8) + iA226;
        int iA230 = a(iA225, 10);
        int iA231 = a(iA226 + d(iA229, iA227, iA230) + this.f35212i[1] + 2053994217, 11) + iA228;
        int iA232 = a(iA227, 10);
        int iA233 = a(iA228 + d(iA231, iA229, iA232) + this.f35212i[3] + 2053994217, 14) + iA230;
        int iA234 = a(iA229, 10);
        int iA235 = a(iA230 + d(iA233, iA231, iA234) + this.f35212i[11] + 2053994217, 14) + iA232;
        int iA236 = a(iA231, 10);
        int iA237 = a(iA232 + d(iA235, iA233, iA236) + this.f35212i[15] + 2053994217, 6) + iA234;
        int iA238 = a(iA233, 10);
        int iA239 = a(iA234 + d(iA237, iA235, iA238) + this.f35212i[0] + 2053994217, 14) + iA236;
        int iA240 = a(iA235, 10);
        int iA241 = a(iA236 + d(iA239, iA237, iA240) + this.f35212i[5] + 2053994217, 6) + iA238;
        int iA242 = a(iA237, 10);
        int iA243 = a(iA238 + d(iA241, iA239, iA242) + this.f35212i[12] + 2053994217, 9) + iA240;
        int iA244 = a(iA239, 10);
        int iA245 = a(iA240 + d(iA243, iA241, iA244) + this.f35212i[2] + 2053994217, 12) + iA242;
        int iA246 = a(iA241, 10);
        int iA247 = a(iA242 + d(iA245, iA243, iA246) + this.f35212i[13] + 2053994217, 9) + iA244;
        int iA248 = a(iA243, 10);
        int iA249 = a(iA244 + d(iA247, iA245, iA248) + this.f35212i[9] + 2053994217, 12) + iA246;
        int iA250 = a(iA245, 10);
        int iA251 = a(iA246 + d(iA249, iA247, iA250) + this.f35212i[7] + 2053994217, 5) + iA248;
        int iA252 = a(iA247, 10);
        int iA253 = a(iA248 + d(iA251, iA249, iA252) + this.f35212i[10] + 2053994217, 15) + iA250;
        int iA254 = a(iA249, 10);
        int iA255 = a(iA250 + d(iA253, iA251, iA254) + this.f35212i[14] + 2053994217, 8) + iA252;
        int iA256 = a(iA251, 10);
        int iA257 = a(((iA220 + g(iA223, iA221, iA224)) + this.f35212i[4]) - 1454113458, 9) + iA222;
        int iA258 = a(iA221, 10);
        int iA259 = a(((iA222 + g(iA257, iA223, iA258)) + this.f35212i[0]) - 1454113458, 15) + iA224;
        int iA260 = a(iA223, 10);
        int iA261 = a(((iA224 + g(iA259, iA257, iA260)) + this.f35212i[5]) - 1454113458, 5) + iA258;
        int iA262 = a(iA257, 10);
        int iA263 = a(((iA258 + g(iA261, iA259, iA262)) + this.f35212i[9]) - 1454113458, 11) + iA260;
        int iA264 = a(iA259, 10);
        int iA265 = a(((iA260 + g(iA263, iA261, iA264)) + this.f35212i[7]) - 1454113458, 6) + iA262;
        int iA266 = a(iA261, 10);
        int iA267 = a(((iA262 + g(iA265, iA263, iA266)) + this.f35212i[12]) - 1454113458, 8) + iA264;
        int iA268 = a(iA263, 10);
        int iA269 = a(((iA264 + g(iA267, iA265, iA268)) + this.f35212i[2]) - 1454113458, 13) + iA266;
        int iA270 = a(iA265, 10);
        int iA271 = a(((iA266 + g(iA269, iA267, iA270)) + this.f35212i[10]) - 1454113458, 12) + iA268;
        int iA272 = a(iA267, 10);
        int iA273 = a(((iA268 + g(iA271, iA269, iA272)) + this.f35212i[14]) - 1454113458, 5) + iA270;
        int iA274 = a(iA269, 10);
        int iA275 = a(((iA270 + g(iA273, iA271, iA274)) + this.f35212i[1]) - 1454113458, 12) + iA272;
        int iA276 = a(iA271, 10);
        int iA277 = a(((iA272 + g(iA275, iA273, iA276)) + this.f35212i[3]) - 1454113458, 13) + iA274;
        int iA278 = a(iA273, 10);
        int iA279 = a(((iA274 + g(iA277, iA275, iA278)) + this.f35212i[8]) - 1454113458, 14) + iA276;
        int iA280 = a(iA275, 10);
        int iA281 = a(((iA276 + g(iA279, iA277, iA280)) + this.f35212i[11]) - 1454113458, 11) + iA278;
        int iA282 = a(iA277, 10);
        int iA283 = a(((iA278 + g(iA281, iA279, iA282)) + this.f35212i[6]) - 1454113458, 8) + iA280;
        int iA284 = a(iA279, 10);
        int iA285 = a(((iA280 + g(iA283, iA281, iA284)) + this.f35212i[15]) - 1454113458, 5) + iA282;
        int iA286 = a(iA281, 10);
        int iA287 = a(((iA282 + g(iA285, iA283, iA286)) + this.f35212i[13]) - 1454113458, 6) + iA284;
        int iA288 = a(iA283, 10);
        int iA289 = a(iA252 + c(iA255, iA253, iA256) + this.f35212i[12], 8) + iA254;
        int iA290 = a(iA253, 10);
        int iA291 = a(iA254 + c(iA289, iA255, iA290) + this.f35212i[15], 5) + iA256;
        int iA292 = a(iA255, 10);
        int iA293 = a(iA256 + c(iA291, iA289, iA292) + this.f35212i[10], 12) + iA290;
        int iA294 = a(iA289, 10);
        int iA295 = a(iA290 + c(iA293, iA291, iA294) + this.f35212i[4], 9) + iA292;
        int iA296 = a(iA291, 10);
        int iA297 = a(iA292 + c(iA295, iA293, iA296) + this.f35212i[1], 12) + iA294;
        int iA298 = a(iA293, 10);
        int iA299 = a(iA294 + c(iA297, iA295, iA298) + this.f35212i[5], 5) + iA296;
        int iA300 = a(iA295, 10);
        int iA301 = a(iA296 + c(iA299, iA297, iA300) + this.f35212i[8], 14) + iA298;
        int iA302 = a(iA297, 10);
        int iA303 = a(iA298 + c(iA301, iA299, iA302) + this.f35212i[7], 6) + iA300;
        int iA304 = a(iA299, 10);
        int iA305 = a(iA300 + c(iA303, iA301, iA304) + this.f35212i[6], 8) + iA302;
        int iA306 = a(iA301, 10);
        int iA307 = a(iA302 + c(iA305, iA303, iA306) + this.f35212i[2], 13) + iA304;
        int iA308 = a(iA303, 10);
        int iA309 = a(iA304 + c(iA307, iA305, iA308) + this.f35212i[13], 6) + iA306;
        int iA310 = a(iA305, 10);
        int iA311 = a(iA306 + c(iA309, iA307, iA310) + this.f35212i[14], 5) + iA308;
        int iA312 = a(iA307, 10);
        int iA313 = a(iA308 + c(iA311, iA309, iA312) + this.f35212i[0], 15) + iA310;
        int iA314 = a(iA309, 10);
        int iA315 = a(iA310 + c(iA313, iA311, iA314) + this.f35212i[3], 13) + iA312;
        int iA316 = a(iA311, 10);
        int iA317 = a(iA312 + c(iA315, iA313, iA316) + this.f35212i[9], 11) + iA314;
        int iA318 = a(iA313, 10);
        int iA319 = a(iA314 + c(iA317, iA315, iA318) + this.f35212i[11], 11) + iA316;
        int iA320 = a(iA315, 10) + iA285 + this.f35208e;
        this.f35208e = this.f35209f + iA288 + iA318;
        this.f35209f = this.f35210g + iA286 + iA316;
        this.f35210g = this.f35211h + iA284 + iA319;
        this.f35211h = this.f35207d + iA287 + iA317;
        this.f35207d = iA320;
        this.f35213j = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f35212i;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processLength(long j10) {
        if (this.f35213j > 14) {
            processBlock();
        }
        int[] iArr = this.f35212i;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processWord(byte[] bArr, int i10) {
        int[] iArr = this.f35212i;
        int i11 = this.f35213j;
        this.f35213j = i11 + 1;
        iArr[i11] = org.bouncycastle.util.n.littleEndianToInt(bArr, i10);
        if (this.f35213j == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        super.reset();
        this.f35207d = 1732584193;
        this.f35208e = -271733879;
        this.f35209f = -1732584194;
        this.f35210g = 271733878;
        this.f35211h = -1009589776;
        this.f35213j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35212i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public f(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        this.f35212i = new int[16];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        b((f) lVar);
    }

    public f(f fVar) {
        super(fVar);
        this.f35212i = new int[16];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        b(fVar);
    }
}
