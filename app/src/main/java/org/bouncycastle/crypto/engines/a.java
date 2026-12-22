package org.bouncycastle.crypto.engines;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import eg.l0;
import fe.f1;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.i;
import org.bouncycastle.crypto.l;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.n;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public class a extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f35248e = {99, 124, 119, 123, -14, 107, 111, c.a.BIN16, 48, 1, 103, 43, -2, c.a.FIXEXT8, -85, 118, c.a.FLOAT32, -126, c.a.EXT32, 125, -6, 89, 71, -16, -83, c.a.FIXEXT1, -94, -81, -100, -92, 114, c.a.NIL, -73, -3, -109, 38, 54, f1.REPLACEMENT_BYTE, -9, c.a.UINT8, 52, -91, -27, -15, 113, c.a.FIXEXT16, 49, Ascii.NAK, 4, c.a.EXT8, 35, c.a.TRUE, Ascii.CAN, -106, 5, -102, 7, Ascii.DC2, -128, -30, -21, 39, -78, 117, 9, -125, 44, Ascii.SUB, Ascii.ESC, 110, 90, c.a.FIXSTR_PREFIX, 82, 59, c.a.FIXEXT4, -77, 41, -29, 47, -124, 83, c.a.INT16, 0, -19, 32, -4, -79, 91, 106, c.a.FLOAT64, -66, 57, 74, 76, 88, c.a.UINT64, c.a.INT8, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, SignedBytes.MAX_POWER_OF_TWO, -113, -110, -99, 56, -11, -68, -74, c.a.STR16, 33, 16, -1, -13, c.a.INT32, c.a.UINT16, Ascii.FF, 19, -20, 95, -105, 68, Ascii.ETB, c.a.BIN8, -89, 126, 61, 100, 93, Ascii.EM, 115, 96, -127, 79, c.a.ARRAY16, 34, 42, c.a.FIXARRAY_PREFIX, -120, 70, -18, -72, Ascii.DC4, c.a.MAP16, 94, Ascii.VT, c.a.STR32, c.a.NEGFIXINT_PREFIX, 50, 58, 10, 73, 6, 36, 92, c.a.FALSE, c.a.INT64, -84, 98, -111, -107, -28, 121, -25, c.a.EXT16, 55, 109, -115, c.a.FIXEXT2, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, Ascii.FS, -90, -76, c.a.BIN32, -24, c.a.ARRAY32, 116, Ascii.US, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, Ascii.SO, 97, 53, 87, -71, -122, c.a.NEVER_USED, Ascii.GS, -98, -31, -8, -104, 17, 105, c.a.STR8, -114, -108, -101, Ascii.RS, -121, -23, c.a.UINT32, 85, 40, c.a.MAP32, -116, -95, -119, Ascii.CR, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, -26, 66, 104, 65, -103, 45, Ascii.SI, -80, 84, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, Ascii.SYN};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f35249f = {82, 9, 106, c.a.FIXEXT2, 48, 54, -91, 56, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, SignedBytes.MAX_POWER_OF_TWO, -93, -98, -127, -13, c.a.FIXEXT8, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, c.a.BIN8, c.a.MAP16, -23, c.a.FLOAT64, 84, 123, -108, 50, -90, c.a.FALSE, 35, 61, -18, 76, -107, Ascii.VT, 66, -6, c.a.TRUE, 78, 8, 46, -95, 102, 40, c.a.STR8, 36, -78, 118, 91, -94, 73, 109, -117, c.a.INT16, 37, 114, -8, -10, 100, -122, 104, -104, Ascii.SYN, c.a.FIXEXT1, -92, 92, c.a.UINT8, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, c.a.STR16, 94, Ascii.NAK, 70, 87, -89, -115, -99, -124, c.a.FIXARRAY_PREFIX, c.a.FIXEXT16, -85, 0, -116, -68, c.a.INT64, 10, -9, -28, 88, 5, -72, -77, 69, 6, c.a.INT8, 44, Ascii.RS, -113, c.a.FLOAT32, f1.REPLACEMENT_BYTE, Ascii.SI, 2, c.a.NEVER_USED, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, c.a.ARRAY16, -22, -105, -14, c.a.UINT64, c.a.UINT32, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, Ascii.FS, 117, c.a.MAP32, 110, 71, -15, Ascii.SUB, 113, Ascii.GS, 41, c.a.BIN16, -119, 111, -73, 98, Ascii.SO, -86, Ascii.CAN, -66, Ascii.ESC, -4, 86, 62, 75, c.a.BIN32, c.a.INT32, 121, 32, -102, c.a.STR32, c.a.NIL, -2, 120, c.a.UINT16, 90, -12, Ascii.US, c.a.ARRAY32, -88, 51, -120, 7, c.a.EXT8, 49, -79, Ascii.DC2, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, Ascii.EM, -75, 74, Ascii.CR, 45, -27, 122, -97, -109, c.a.EXT32, -100, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, c.a.FIXSTR_PREFIX, c.a.NEGFIXINT_PREFIX, 59, 77, -82, 42, -11, -80, c.a.EXT16, -21, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, 60, -125, 83, -103, 97, Ascii.ETB, 43, 4, 126, -70, 119, c.a.FIXEXT4, 38, -31, 105, Ascii.DC4, 99, 85, 33, Ascii.FF, 125};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f35250g = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, androidx.appcompat.app.f.FEATURE_SUPPORT_ACTION_BAR, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, 250, 239, 197, 145};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f35251h = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f35252i = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f35254b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f35256d;

    public a() {
        i.checkConstraints(new zf.b(getAlgorithmName(), 256));
    }

    public static int a(int i10) {
        return (((i10 & (-2139062144)) >>> 7) * 27) ^ ((2139062143 & i10) << 1);
    }

    public static int b(int i10) {
        int i11 = (1061109567 & i10) << 2;
        int i12 = i10 & (-1061109568);
        int i13 = i12 ^ (i12 >>> 1);
        return (i13 >>> 5) ^ (i11 ^ (i13 >>> 2));
    }

    private int c() {
        if (this.f35254b == null) {
            return 256;
        }
        return (r0.length - 7) << 5;
    }

    public static int g(int i10) {
        int iH = h(i10, 8) ^ i10;
        int iA = i10 ^ a(iH);
        int iB = iH ^ b(iA);
        return iA ^ (iB ^ h(iB, 16));
    }

    public static int h(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    public static int i(int i10) {
        byte[] bArr = f35248e;
        return (bArr[(i10 >> 24) & 255] << Ascii.CAN) | (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 8) & 255] & 255) << 8) | ((bArr[(i10 >> 16) & 255] & 255) << 16);
    }

    public static s newInstance() {
        return new a();
    }

    public final void d(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iLittleEndianToInt = n.littleEndianToInt(bArr, i10);
        int iLittleEndianToInt2 = n.littleEndianToInt(bArr, i10 + 4);
        int iLittleEndianToInt3 = n.littleEndianToInt(bArr, i10 + 8);
        int iLittleEndianToInt4 = n.littleEndianToInt(bArr, i10 + 12);
        int i12 = this.f35253a;
        int[] iArr2 = iArr[i12];
        char c10 = 0;
        int i13 = iLittleEndianToInt ^ iArr2[0];
        int i14 = 1;
        int i15 = iLittleEndianToInt2 ^ iArr2[1];
        char c11 = 2;
        int i16 = iLittleEndianToInt3 ^ iArr2[2];
        int i17 = i12 - 1;
        char c12 = 3;
        int iH = iLittleEndianToInt4 ^ iArr2[3];
        while (i17 > i14) {
            int[] iArr3 = f35252i;
            char c13 = c10;
            int i18 = i14;
            int iH2 = (((iArr3[i13 & 255] ^ h(iArr3[(iH >> 8) & 255], 24)) ^ h(iArr3[(i16 >> 16) & 255], 16)) ^ h(iArr3[(i15 >> 24) & 255], 8)) ^ iArr[i17][c13];
            char c14 = c11;
            int iH3 = (((iArr3[i15 & 255] ^ h(iArr3[(i13 >> 8) & 255], 24)) ^ h(iArr3[(iH >> 16) & 255], 16)) ^ h(iArr3[(i16 >> 24) & 255], 8)) ^ iArr[i17][i18];
            char c15 = c12;
            int iH4 = (((iArr3[i16 & 255] ^ h(iArr3[(i15 >> 8) & 255], 24)) ^ h(iArr3[(i13 >> 16) & 255], 16)) ^ h(iArr3[(iH >> 24) & 255], 8)) ^ iArr[i17][c14];
            int iH5 = ((iArr3[iH & 255] ^ h(iArr3[(i16 >> 8) & 255], 24)) ^ h(iArr3[(i15 >> 16) & 255], 16)) ^ h(iArr3[(i13 >> 24) & 255], 8);
            int i19 = i17 - 1;
            int i20 = iH5 ^ iArr[i17][c15];
            int iH6 = (((iArr3[iH2 & 255] ^ h(iArr3[(i20 >> 8) & 255], 24)) ^ h(iArr3[(iH4 >> 16) & 255], 16)) ^ h(iArr3[(iH3 >> 24) & 255], 8)) ^ iArr[i19][c13];
            int iH7 = (((iArr3[iH3 & 255] ^ h(iArr3[(iH2 >> 8) & 255], 24)) ^ h(iArr3[(i20 >> 16) & 255], 16)) ^ h(iArr3[(iH4 >> 24) & 255], 8)) ^ iArr[i19][i18];
            int iH8 = (((iArr3[iH4 & 255] ^ h(iArr3[(iH3 >> 8) & 255], 24)) ^ h(iArr3[(iH2 >> 16) & 255], 16)) ^ h(iArr3[(i20 >> 24) & 255], 8)) ^ iArr[i19][c14];
            i17 -= 2;
            iH = (((iArr3[i20 & 255] ^ h(iArr3[(iH4 >> 8) & 255], 24)) ^ h(iArr3[(iH3 >> 16) & 255], 16)) ^ h(iArr3[(iH2 >> 24) & 255], 8)) ^ iArr[i19][c15];
            c10 = c13;
            i14 = i18;
            i13 = iH6;
            i15 = iH7;
            i16 = iH8;
            c11 = c14;
            c12 = c15;
        }
        char c16 = c10;
        int i21 = i14;
        char c17 = c11;
        char c18 = c12;
        int[] iArr4 = f35252i;
        int iH9 = (((iArr4[i13 & 255] ^ h(iArr4[(iH >> 8) & 255], 24)) ^ h(iArr4[(i16 >> 16) & 255], 16)) ^ h(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i17][c16];
        int iH10 = (((iArr4[i15 & 255] ^ h(iArr4[(i13 >> 8) & 255], 24)) ^ h(iArr4[(iH >> 16) & 255], 16)) ^ h(iArr4[(i16 >> 24) & 255], 8)) ^ iArr[i17][i21];
        int iH11 = (((iArr4[i16 & 255] ^ h(iArr4[(i15 >> 8) & 255], 24)) ^ h(iArr4[(i13 >> 16) & 255], 16)) ^ h(iArr4[(iH >> 24) & 255], 8)) ^ iArr[i17][c17];
        int iH12 = (((iArr4[iH & 255] ^ h(iArr4[(i16 >> 8) & 255], 24)) ^ h(iArr4[(i15 >> 16) & 255], 16)) ^ h(iArr4[(i13 >> 24) & 255], 8)) ^ iArr[i17][c18];
        byte[] bArr3 = f35249f;
        int i22 = bArr3[iH9 & 255] & 255;
        byte[] bArr4 = this.f35256d;
        int i23 = ((i22 ^ ((bArr4[(iH12 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iH11 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iH10 >> 24) & 255] << Ascii.CAN);
        int[] iArr5 = iArr[c16];
        int i24 = i23 ^ iArr5[c16];
        int i25 = ((((bArr4[iH10 & 255] & 255) ^ ((bArr4[(iH9 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iH12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iH11 >> 24) & 255] << Ascii.CAN)) ^ iArr5[i21];
        int i26 = ((((bArr4[iH11 & 255] & 255) ^ ((bArr3[(iH10 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iH9 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iH12 >> 24) & 255] << Ascii.CAN)) ^ iArr5[c17];
        int i27 = ((((bArr3[iH12 & 255] & 255) ^ ((bArr4[(iH11 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iH10 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iH9 >> 24) & 255] << Ascii.CAN)) ^ iArr5[c18];
        n.intToLittleEndian(i24, bArr2, i11);
        n.intToLittleEndian(i25, bArr2, i11 + 4);
        n.intToLittleEndian(i26, bArr2, i11 + 8);
        n.intToLittleEndian(i27, bArr2, i11 + 12);
    }

    public final void e(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iLittleEndianToInt = n.littleEndianToInt(bArr, i10);
        int iLittleEndianToInt2 = n.littleEndianToInt(bArr, i10 + 4);
        int iLittleEndianToInt3 = n.littleEndianToInt(bArr, i10 + 8);
        int iLittleEndianToInt4 = n.littleEndianToInt(bArr, i10 + 12);
        char c10 = 0;
        int[] iArr2 = iArr[0];
        int i12 = iLittleEndianToInt ^ iArr2[0];
        int i13 = 1;
        int i14 = iLittleEndianToInt2 ^ iArr2[1];
        char c11 = 2;
        int i15 = iLittleEndianToInt3 ^ iArr2[2];
        char c12 = 3;
        int iH = iLittleEndianToInt4 ^ iArr2[3];
        int i16 = 1;
        while (i16 < this.f35253a - i13) {
            int[] iArr3 = f35251h;
            char c13 = c10;
            int i17 = i13;
            int iH2 = (((iArr3[i12 & 255] ^ h(iArr3[(i14 >> 8) & 255], 24)) ^ h(iArr3[(i15 >> 16) & 255], 16)) ^ h(iArr3[(iH >> 24) & 255], 8)) ^ iArr[i16][c13];
            char c14 = c11;
            int iH3 = (((iArr3[i14 & 255] ^ h(iArr3[(i15 >> 8) & 255], 24)) ^ h(iArr3[(iH >> 16) & 255], 16)) ^ h(iArr3[(i12 >> 24) & 255], 8)) ^ iArr[i16][i17];
            char c15 = c12;
            int iH4 = (((iArr3[i15 & 255] ^ h(iArr3[(iH >> 8) & 255], 24)) ^ h(iArr3[(i12 >> 16) & 255], 16)) ^ h(iArr3[(i14 >> 24) & 255], 8)) ^ iArr[i16][c14];
            int iH5 = ((iArr3[iH & 255] ^ h(iArr3[(i12 >> 8) & 255], 24)) ^ h(iArr3[(i14 >> 16) & 255], 16)) ^ h(iArr3[(i15 >> 24) & 255], 8);
            int i18 = i16 + 1;
            int i19 = iH5 ^ iArr[i16][c15];
            int iH6 = (((iArr3[iH2 & 255] ^ h(iArr3[(iH3 >> 8) & 255], 24)) ^ h(iArr3[(iH4 >> 16) & 255], 16)) ^ h(iArr3[(i19 >> 24) & 255], 8)) ^ iArr[i18][c13];
            int iH7 = (((iArr3[iH3 & 255] ^ h(iArr3[(iH4 >> 8) & 255], 24)) ^ h(iArr3[(i19 >> 16) & 255], 16)) ^ h(iArr3[(iH2 >> 24) & 255], 8)) ^ iArr[i18][i17];
            int iH8 = (((iArr3[iH4 & 255] ^ h(iArr3[(i19 >> 8) & 255], 24)) ^ h(iArr3[(iH2 >> 16) & 255], 16)) ^ h(iArr3[(iH3 >> 24) & 255], 8)) ^ iArr[i18][c14];
            i16 += 2;
            iH = (((iArr3[i19 & 255] ^ h(iArr3[(iH2 >> 8) & 255], 24)) ^ h(iArr3[(iH3 >> 16) & 255], 16)) ^ h(iArr3[(iH4 >> 24) & 255], 8)) ^ iArr[i18][c15];
            c10 = c13;
            i13 = i17;
            i12 = iH6;
            i14 = iH7;
            i15 = iH8;
            c11 = c14;
            c12 = c15;
        }
        char c16 = c10;
        int i20 = i13;
        char c17 = c11;
        char c18 = c12;
        int[] iArr4 = f35251h;
        int iH9 = (((iArr4[i12 & 255] ^ h(iArr4[(i14 >> 8) & 255], 24)) ^ h(iArr4[(i15 >> 16) & 255], 16)) ^ h(iArr4[(iH >> 24) & 255], 8)) ^ iArr[i16][c16];
        int iH10 = (((iArr4[i14 & 255] ^ h(iArr4[(i15 >> 8) & 255], 24)) ^ h(iArr4[(iH >> 16) & 255], 16)) ^ h(iArr4[(i12 >> 24) & 255], 8)) ^ iArr[i16][i20];
        int iH11 = (((iArr4[i15 & 255] ^ h(iArr4[(iH >> 8) & 255], 24)) ^ h(iArr4[(i12 >> 16) & 255], 16)) ^ h(iArr4[(i14 >> 24) & 255], 8)) ^ iArr[i16][c17];
        int iH12 = (((iArr4[iH & 255] ^ h(iArr4[(i12 >> 8) & 255], 24)) ^ h(iArr4[(i14 >> 16) & 255], 16)) ^ h(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i16][c18];
        byte[] bArr3 = f35248e;
        int i21 = (bArr3[iH9 & 255] & 255) ^ ((bArr3[(iH10 >> 8) & 255] & 255) << 8);
        byte[] bArr4 = this.f35256d;
        int i22 = (i21 ^ ((bArr4[(iH11 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iH12 >> 24) & 255] << Ascii.CAN);
        int[] iArr5 = iArr[i16 + 1];
        int i23 = i22 ^ iArr5[c16];
        int i24 = ((((bArr4[iH10 & 255] & 255) ^ ((bArr3[(iH11 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iH12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iH9 >> 24) & 255] << Ascii.CAN)) ^ iArr5[i20];
        int i25 = ((((bArr4[iH11 & 255] & 255) ^ ((bArr3[(iH12 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iH9 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iH10 >> 24) & 255] << Ascii.CAN)) ^ iArr5[c17];
        int i26 = ((((bArr4[iH12 & 255] & 255) ^ ((bArr4[(iH9 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iH10 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iH11 >> 24) & 255] << Ascii.CAN)) ^ iArr5[c18];
        n.intToLittleEndian(i23, bArr2, i11);
        n.intToLittleEndian(i24, bArr2, i11 + 4);
        n.intToLittleEndian(i25, bArr2, i11 + 8);
        n.intToLittleEndian(i26, bArr2, i11 + 12);
    }

    public final int[][] f(byte[] bArr, boolean z10) {
        int i10;
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i11 = length >>> 2;
        this.f35253a = i11 + 6;
        int i12 = 1;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11 + 7, 4);
        char c10 = 3;
        if (i11 == 4) {
            i10 = 1;
            int iLittleEndianToInt = n.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt;
            int iLittleEndianToInt2 = n.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt2;
            int iLittleEndianToInt3 = n.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt3;
            int iLittleEndianToInt4 = n.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt4;
            for (int i13 = 1; i13 <= 10; i13++) {
                iLittleEndianToInt ^= i(h(iLittleEndianToInt4, 8)) ^ f35250g[i13 - 1];
                int[] iArr2 = iArr[i13];
                iArr2[0] = iLittleEndianToInt;
                iLittleEndianToInt2 ^= iLittleEndianToInt;
                iArr2[1] = iLittleEndianToInt2;
                iLittleEndianToInt3 ^= iLittleEndianToInt2;
                iArr2[2] = iLittleEndianToInt3;
                iLittleEndianToInt4 ^= iLittleEndianToInt3;
                iArr2[3] = iLittleEndianToInt4;
            }
        } else if (i11 == 6) {
            i10 = 1;
            int iLittleEndianToInt5 = n.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt5;
            int iLittleEndianToInt6 = n.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt6;
            int iLittleEndianToInt7 = n.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt7;
            int iLittleEndianToInt8 = n.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt8;
            int iLittleEndianToInt9 = n.littleEndianToInt(bArr, 16);
            int iLittleEndianToInt10 = n.littleEndianToInt(bArr, 20);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr3 = iArr[i14];
                iArr3[0] = iLittleEndianToInt9;
                iArr3[1] = iLittleEndianToInt10;
                int i16 = iLittleEndianToInt5 ^ (i(h(iLittleEndianToInt10, 8)) ^ i15);
                int[] iArr4 = iArr[i14];
                iArr4[2] = i16;
                int i17 = iLittleEndianToInt6 ^ i16;
                iArr4[3] = i17;
                int i18 = iLittleEndianToInt7 ^ i17;
                int[] iArr5 = iArr[i14 + 1];
                iArr5[0] = i18;
                int i19 = iLittleEndianToInt8 ^ i18;
                iArr5[1] = i19;
                int i20 = iLittleEndianToInt9 ^ i19;
                iArr5[2] = i20;
                int i21 = iLittleEndianToInt10 ^ i20;
                iArr5[3] = i21;
                int i22 = i(h(i21, 8)) ^ (i15 << 1);
                i15 <<= 2;
                iLittleEndianToInt5 = i16 ^ i22;
                int[] iArr6 = iArr[i14 + 2];
                iArr6[0] = iLittleEndianToInt5;
                iLittleEndianToInt6 = i17 ^ iLittleEndianToInt5;
                iArr6[1] = iLittleEndianToInt6;
                iLittleEndianToInt7 = i18 ^ iLittleEndianToInt6;
                iArr6[2] = iLittleEndianToInt7;
                iLittleEndianToInt8 = i19 ^ iLittleEndianToInt7;
                iArr6[3] = iLittleEndianToInt8;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                iLittleEndianToInt9 = i20 ^ iLittleEndianToInt8;
                iLittleEndianToInt10 = i21 ^ iLittleEndianToInt9;
            }
        } else {
            if (i11 != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iLittleEndianToInt11 = n.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt11;
            int iLittleEndianToInt12 = n.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt12;
            int iLittleEndianToInt13 = n.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt13;
            int iLittleEndianToInt14 = n.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt14;
            int iLittleEndianToInt15 = n.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt15;
            int iLittleEndianToInt16 = n.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt16;
            int iLittleEndianToInt17 = n.littleEndianToInt(bArr, 24);
            iArr[1][2] = iLittleEndianToInt17;
            int iLittleEndianToInt18 = n.littleEndianToInt(bArr, 28);
            iArr[1][3] = iLittleEndianToInt18;
            int i23 = 1;
            int i24 = 2;
            while (true) {
                int i25 = i(h(iLittleEndianToInt18, 8)) ^ i23;
                i23 <<= i12;
                iLittleEndianToInt11 ^= i25;
                int[] iArr7 = iArr[i24];
                iArr7[0] = iLittleEndianToInt11;
                iLittleEndianToInt12 ^= iLittleEndianToInt11;
                iArr7[i12] = iLittleEndianToInt12;
                iLittleEndianToInt13 ^= iLittleEndianToInt12;
                iArr7[2] = iLittleEndianToInt13;
                iLittleEndianToInt14 ^= iLittleEndianToInt13;
                iArr7[c10] = iLittleEndianToInt14;
                i10 = i12;
                int i26 = i24 + 1;
                char c11 = c10;
                if (i26 >= 15) {
                    break;
                }
                iLittleEndianToInt15 ^= i(iLittleEndianToInt14);
                int[] iArr8 = iArr[i26];
                iArr8[0] = iLittleEndianToInt15;
                iLittleEndianToInt16 ^= iLittleEndianToInt15;
                iArr8[i10] = iLittleEndianToInt16;
                iLittleEndianToInt17 ^= iLittleEndianToInt16;
                iArr8[2] = iLittleEndianToInt17;
                iLittleEndianToInt18 ^= iLittleEndianToInt17;
                iArr8[c11] = iLittleEndianToInt18;
                i24 += 2;
                i12 = i10;
                c10 = c11;
            }
        }
        if (!z10) {
            for (int i27 = i10; i27 < this.f35253a; i27++) {
                for (int i28 = 0; i28 < 4; i28++) {
                    int[] iArr9 = iArr[i27];
                    iArr9[i28] = g(iArr9[i28]);
                }
            }
        }
        return iArr;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public String getAlgorithmName() {
        return BouncyCastleKeyManagementRepository.AES;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void init(boolean z10, org.bouncycastle.crypto.f fVar) {
        if (!(fVar instanceof l0)) {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + fVar.getClass().getName());
        }
        this.f35254b = f(((l0) fVar).getKey(), z10);
        this.f35255c = z10;
        if (z10) {
            this.f35256d = org.bouncycastle.util.a.clone(f35248e);
        } else {
            this.f35256d = org.bouncycastle.util.a.clone(f35249f);
        }
        i.checkConstraints(new zf.b(getAlgorithmName(), c(), fVar, g.a(z10)));
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.f35254b;
        if (iArr == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i10 > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        }
        if (i11 > bArr2.length - 16) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.f35255c) {
            e(bArr, i10, bArr2, i11, iArr);
        } else {
            d(bArr, i10, bArr2, i11, iArr);
        }
        return 16;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void reset() {
    }
}
