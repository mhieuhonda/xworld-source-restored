package com.google.zxing.datamatrix.encoder;

import com.google.common.base.Ascii;
import com.google.zxing.common.MinimalECIInput;
import he.e;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class MinimalEncoder {
    static final char[] C40_SHIFT2_CHARS = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', b.COMMA, '-', e.EXTENSION_SEPARATOR, '/', b.COLON, ';', '<', '=', '>', '?', '@', b.BEGIN_LIST, '\\', b.END_LIST, '^', '_'};

    /* JADX INFO: renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode;
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$datamatrix$encoder$SymbolShapeHint;

        static {
            int[] iArr = new int[SymbolShapeHint.values().length];
            $SwitchMap$com$google$zxing$datamatrix$encoder$SymbolShapeHint = iArr;
            try {
                iArr[SymbolShapeHint.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$SymbolShapeHint[SymbolShapeHint.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode = iArr2;
            try {
                iArr2[Mode.ASCII.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[Mode.B256.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[Mode.C40.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[Mode.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[Mode.X12.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[Mode.EDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static final class Edge {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int cachedTotalSize;
        private final int characterLength;
        private final int fromPosition;
        private final Input input;
        private final Mode mode;
        private final Edge previous;
        private static final int[] allCodewordCapacities = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] squareCodewordCapacities = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] rectangularCodewordCapacities = {5, 10, 16, 33, 32, 49};

        public /* synthetic */ Edge(Input input, Mode mode, int i10, int i11, Edge edge, AnonymousClass1 anonymousClass1) {
            this(input, mode, i10, i11, edge);
        }

        public static byte[] getBytes(int i10) {
            return new byte[]{(byte) i10};
        }

        private static int getC40Value(boolean z10, int i10, char c10, int i11) {
            if (c10 == i11) {
                return 27;
            }
            if (z10) {
                if (c10 <= 31) {
                    return c10;
                }
                if (c10 == ' ') {
                    return 3;
                }
                return c10 <= '/' ? c10 - '!' : c10 <= '9' ? c10 - ',' : c10 <= '@' ? c10 - '+' : c10 <= 'Z' ? c10 - '3' : c10 <= '_' ? c10 - 'E' : c10 <= 127 ? c10 - '`' : c10;
            }
            if (c10 == 0) {
                return 0;
            }
            if (i10 == 0 && c10 <= 3) {
                return c10 - 1;
            }
            if (i10 == 1 && c10 <= 31) {
                return c10;
            }
            if (c10 == ' ') {
                return 3;
            }
            if (c10 >= '!' && c10 <= '/') {
                return c10 - '!';
            }
            if (c10 >= '0' && c10 <= '9') {
                return c10 - ',';
            }
            if (c10 >= ':' && c10 <= '@') {
                return c10 - '+';
            }
            if (c10 >= 'A' && c10 <= 'Z') {
                return c10 - '@';
            }
            if (c10 >= '[' && c10 <= '_') {
                return c10 - 'E';
            }
            if (c10 == '`') {
                return 0;
            }
            return (c10 < 'a' || c10 > 'z') ? (c10 < '{' || c10 > 127) ? c10 : c10 - '`' : c10 - 'S';
        }

        public static int getShiftValue(char c10, boolean z10, int i10) {
            if (z10 && MinimalEncoder.isInC40Shift1Set(c10)) {
                return 0;
            }
            if (!z10 && MinimalEncoder.isInTextShift1Set(c10)) {
                return 0;
            }
            if (z10 && MinimalEncoder.isInC40Shift2Set(c10, i10)) {
                return 1;
            }
            return (z10 || !MinimalEncoder.isInTextShift2Set(c10, i10)) ? 2 : 1;
        }

        private static int getX12Value(char c10) {
            if (c10 == '\r') {
                return 0;
            }
            if (c10 == '*') {
                return 1;
            }
            if (c10 == '>') {
                return 2;
            }
            if (c10 == ' ') {
                return 3;
            }
            return (c10 < '0' || c10 > '9') ? (c10 < 'A' || c10 > 'Z') ? c10 : c10 - '3' : c10 - ',';
        }

        public static void setC40Word(byte[] bArr, int i10, int i11, int i12, int i13) {
            int i14 = ((i11 & 255) * 1600) + ((i12 & 255) * 40) + (i13 & 255) + 1;
            bArr[i10] = (byte) (i14 / 256);
            bArr[i10 + 1] = (byte) (i14 % 256);
        }

        public int getB256Size() {
            int i10 = 0;
            for (Edge edge = this; edge != null && edge.mode == Mode.B256 && i10 <= 250; edge = edge.previous) {
                i10++;
            }
            return i10;
        }

        public byte[] getC40Words(boolean z10, int i10) {
            Byte bValueOf = Byte.valueOf(Ascii.RS);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.characterLength; i11++) {
                char cCharAt = this.input.charAt(this.fromPosition + i11);
                if ((z10 && HighLevelEncoder.isNativeC40(cCharAt)) || (!z10 && HighLevelEncoder.isNativeText(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) getC40Value(z10, 0, cCharAt, i10)));
                } else if (MinimalEncoder.isExtendedASCII(cCharAt, i10)) {
                    char c10 = (char) ((cCharAt & 255) - 128);
                    if (!(z10 && HighLevelEncoder.isNativeC40(c10)) && (z10 || !HighLevelEncoder.isNativeText(c10))) {
                        arrayList.add((byte) 1);
                        arrayList.add(bValueOf);
                        int shiftValue = getShiftValue(c10, z10, i10);
                        arrayList.add(Byte.valueOf((byte) shiftValue));
                        arrayList.add(Byte.valueOf((byte) getC40Value(z10, shiftValue, c10, i10)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add(bValueOf);
                        arrayList.add(Byte.valueOf((byte) getC40Value(z10, 0, c10, i10)));
                    }
                } else {
                    int shiftValue2 = getShiftValue(cCharAt, z10, i10);
                    arrayList.add(Byte.valueOf((byte) shiftValue2));
                    arrayList.add(Byte.valueOf((byte) getC40Value(z10, shiftValue2, cCharAt, i10)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i12 = 0;
            for (int i13 = 0; i13 < arrayList.size(); i13 += 3) {
                setC40Word(bArr, i12, ((Byte) arrayList.get(i13)).byteValue() & 255, ((Byte) arrayList.get(i13 + 1)).byteValue() & 255, ((Byte) arrayList.get(i13 + 2)).byteValue() & 255);
                i12 += 2;
            }
            return bArr;
        }

        public int getCodewordsRemaining(int i10) {
            return getMinSymbolSize(i10) - i10;
        }

        public byte[] getDataBytes() {
            switch (AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode[this.mode.ordinal()]) {
                case 1:
                    return this.input.isECI(this.fromPosition) ? getBytes(241, this.input.getECIValue(this.fromPosition) + 1) : MinimalEncoder.isExtendedASCII(this.input.charAt(this.fromPosition), this.input.getFNC1Character()) ? getBytes(235, this.input.charAt(this.fromPosition) - 127) : this.characterLength == 2 ? getBytes(((this.input.charAt(this.fromPosition) - '0') * 10) + this.input.charAt(this.fromPosition + 1) + 82) : this.input.isFNC1(this.fromPosition) ? getBytes(232) : getBytes(this.input.charAt(this.fromPosition) + 1);
                case 2:
                    return getBytes(this.input.charAt(this.fromPosition));
                case 3:
                    return getC40Words(true, this.input.getFNC1Character());
                case 4:
                    return getC40Words(false, this.input.getFNC1Character());
                case 5:
                    return getX12Words();
                case 6:
                    return getEDFBytes();
                default:
                    return new byte[0];
            }
        }

        public byte[] getEDFBytes() {
            int iCeil = (int) Math.ceil(((double) this.characterLength) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i10 = this.fromPosition;
            int iMin = Math.min((this.characterLength + i10) - 1, this.input.length() - 1);
            for (int i11 = 0; i11 < iCeil; i11 += 3) {
                int[] iArr = new int[4];
                for (int i12 = 0; i12 < 4; i12++) {
                    if (i10 <= iMin) {
                        iArr[i12] = this.input.charAt(i10) & '?';
                        i10++;
                    } else {
                        iArr[i12] = i10 == iMin + 1 ? 31 : 0;
                    }
                }
                int i13 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i11] = (byte) ((i13 >> 16) & 255);
                bArr[i11 + 1] = (byte) ((i13 >> 8) & 255);
                bArr[i11 + 2] = (byte) (i13 & 255);
            }
            return bArr;
        }

        public Mode getEndMode() {
            if (this.mode == Mode.EDF) {
                if (this.characterLength < 4) {
                    return Mode.ASCII;
                }
                int lastASCII = getLastASCII();
                if (lastASCII > 0 && getCodewordsRemaining(this.cachedTotalSize + lastASCII) <= 2 - lastASCII) {
                    return Mode.ASCII;
                }
            }
            Mode mode = this.mode;
            if (mode == Mode.C40 || mode == Mode.TEXT || mode == Mode.X12) {
                if (this.fromPosition + this.characterLength >= this.input.length() && getCodewordsRemaining(this.cachedTotalSize) == 0) {
                    return Mode.ASCII;
                }
                if (getLastASCII() == 1 && getCodewordsRemaining(this.cachedTotalSize + 1) == 0) {
                    return Mode.ASCII;
                }
            }
            return this.mode;
        }

        public int getLastASCII() {
            int length = this.input.length();
            int i10 = this.fromPosition + this.characterLength;
            int i11 = length - i10;
            if (i11 <= 4 && i10 < length) {
                if (i11 == 1) {
                    return MinimalEncoder.isExtendedASCII(this.input.charAt(i10), this.input.getFNC1Character()) ? 0 : 1;
                }
                if (i11 == 2) {
                    if (!MinimalEncoder.isExtendedASCII(this.input.charAt(i10), this.input.getFNC1Character())) {
                        int i12 = i10 + 1;
                        if (!MinimalEncoder.isExtendedASCII(this.input.charAt(i12), this.input.getFNC1Character())) {
                            return (HighLevelEncoder.isDigit(this.input.charAt(i10)) && HighLevelEncoder.isDigit(this.input.charAt(i12))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i11 == 3) {
                    if (HighLevelEncoder.isDigit(this.input.charAt(i10)) && HighLevelEncoder.isDigit(this.input.charAt(i10 + 1)) && !MinimalEncoder.isExtendedASCII(this.input.charAt(i10 + 2), this.input.getFNC1Character())) {
                        return 2;
                    }
                    return (HighLevelEncoder.isDigit(this.input.charAt(i10 + 1)) && HighLevelEncoder.isDigit(this.input.charAt(i10 + 2)) && !MinimalEncoder.isExtendedASCII(this.input.charAt(i10), this.input.getFNC1Character())) ? 2 : 0;
                }
                if (HighLevelEncoder.isDigit(this.input.charAt(i10)) && HighLevelEncoder.isDigit(this.input.charAt(i10 + 1)) && HighLevelEncoder.isDigit(this.input.charAt(i10 + 2)) && HighLevelEncoder.isDigit(this.input.charAt(i10 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        public byte[] getLatchBytes() {
            int[] iArr = AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$encoder$MinimalEncoder$Mode;
            switch (iArr[getPreviousMode().ordinal()]) {
                case 1:
                case 2:
                    int i10 = iArr[this.mode.ordinal()];
                    if (i10 == 2) {
                        return getBytes(231);
                    }
                    if (i10 == 3) {
                        return getBytes(230);
                    }
                    if (i10 == 4) {
                        return getBytes(239);
                    }
                    if (i10 == 5) {
                        return getBytes(238);
                    }
                    if (i10 == 6) {
                        return getBytes(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.mode != getPreviousMode()) {
                        switch (iArr[this.mode.ordinal()]) {
                            case 1:
                                return getBytes(254);
                            case 2:
                                return getBytes(254, 231);
                            case 3:
                                return getBytes(254, 230);
                            case 4:
                                return getBytes(254, 239);
                            case 5:
                                return getBytes(254, 238);
                            case 6:
                                return getBytes(254, 240);
                        }
                    }
                    break;
            }
            return new byte[0];
        }

        public int getMinSymbolSize(int i10) {
            int i11 = AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$encoder$SymbolShapeHint[this.input.getShapeHint().ordinal()];
            if (i11 == 1) {
                for (int i12 : squareCodewordCapacities) {
                    if (i12 >= i10) {
                        return i12;
                    }
                }
            } else if (i11 == 2) {
                for (int i13 : rectangularCodewordCapacities) {
                    if (i13 >= i10) {
                        return i13;
                    }
                }
            }
            for (int i14 : allCodewordCapacities) {
                if (i14 >= i10) {
                    return i14;
                }
            }
            int[] iArr = allCodewordCapacities;
            return iArr[iArr.length - 1];
        }

        public Mode getMode() {
            return this.mode;
        }

        public Mode getPreviousMode() {
            Edge edge = this.previous;
            return edge == null ? Mode.ASCII : edge.getEndMode();
        }

        public Mode getPreviousStartMode() {
            Edge edge = this.previous;
            return edge == null ? Mode.ASCII : edge.mode;
        }

        public byte[] getX12Words() {
            int i10 = (this.characterLength / 3) * 2;
            byte[] bArr = new byte[i10];
            for (int i11 = 0; i11 < i10; i11 += 2) {
                int i12 = (i11 / 2) * 3;
                setC40Word(bArr, i11, getX12Value(this.input.charAt(this.fromPosition + i12)), getX12Value(this.input.charAt(this.fromPosition + i12 + 1)), getX12Value(this.input.charAt(this.fromPosition + i12 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x0073 A[PHI: r10
          0x0073: PHI (r10v12 int) = (r10v8 int), (r10v8 int), (r10v8 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:55:0x0093, B:57:0x0097, B:59:0x009b, B:38:0x006b, B:40:0x006f, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0076 A[PHI: r10
          0x0076: PHI (r10v10 int) = (r10v5 int), (r10v5 int), (r10v5 int), (r10v8 int), (r10v15 int), (r10v15 int) binds: [B:69:0x00bb, B:71:0x00bf, B:73:0x00c3, B:52:0x008e, B:32:0x0060, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private Edge(com.google.zxing.datamatrix.encoder.MinimalEncoder.Input r6, com.google.zxing.datamatrix.encoder.MinimalEncoder.Mode r7, int r8, int r9, com.google.zxing.datamatrix.encoder.MinimalEncoder.Edge r10) {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.MinimalEncoder.Edge.<init>(com.google.zxing.datamatrix.encoder.MinimalEncoder$Input, com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode, int, int, com.google.zxing.datamatrix.encoder.MinimalEncoder$Edge):void");
        }

        public static byte[] getBytes(int i10, int i11) {
            return new byte[]{(byte) i10, (byte) i11};
        }
    }

    public static final class Input extends MinimalECIInput {
        private final int macroId;
        private final SymbolShapeHint shape;

        public /* synthetic */ Input(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11, AnonymousClass1 anonymousClass1) {
            this(str, charset, i10, symbolShapeHint, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getMacroId() {
            return this.macroId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SymbolShapeHint getShapeHint() {
            return this.shape;
        }

        private Input(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11) {
            super(str, charset, i10);
            this.shape = symbolShapeHint;
            this.macroId = i11;
        }
    }

    public enum Mode {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    public static final class Result {
        private final byte[] bytes;

        public Result(Edge edge) {
            int i10;
            Input input = edge.input;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i11 = 0;
            int iPrepend = ((edge.mode == Mode.C40 || edge.mode == Mode.TEXT || edge.mode == Mode.X12) && edge.getEndMode() != Mode.ASCII) ? prepend(Edge.getBytes(254), arrayList) : 0;
            for (Edge edge2 = edge; edge2 != null; edge2 = edge2.previous) {
                iPrepend += prepend(edge2.getDataBytes(), arrayList);
                if (edge2.previous == null || edge2.getPreviousStartMode() != edge2.getMode()) {
                    if (edge2.getMode() == Mode.B256) {
                        if (iPrepend <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iPrepend));
                            i10 = iPrepend + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iPrepend % 250)));
                            arrayList.add(0, Byte.valueOf((byte) ((iPrepend / 250) + 249)));
                            i10 = iPrepend + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i10));
                    }
                    prepend(edge2.getLatchBytes(), arrayList);
                    iPrepend = 0;
                }
            }
            if (input.getMacroId() == 5) {
                prepend(Edge.getBytes(236), arrayList);
            } else if (input.getMacroId() == 6) {
                prepend(Edge.getBytes(237), arrayList);
            }
            if (input.getFNC1Character() > 0) {
                prepend(Edge.getBytes(232), arrayList);
            }
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                applyRandomPattern(arrayList, arrayList.size() - ((Integer) arrayList2.get(i12)).intValue(), ((Integer) arrayList3.get(i12)).intValue());
            }
            int minSymbolSize = edge.getMinSymbolSize(arrayList.size());
            if (arrayList.size() < minSymbolSize) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < minSymbolSize) {
                arrayList.add(Byte.valueOf((byte) randomize253State(arrayList.size() + 1)));
            }
            this.bytes = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.bytes;
                if (i11 >= bArr.length) {
                    return;
                }
                bArr[i11] = ((Byte) arrayList.get(i11)).byteValue();
                i11++;
            }
        }

        public static void applyRandomPattern(List<Byte> list, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                int iByteValue = (list.get(i13).byteValue() & 255) + (((i13 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i13, Byte.valueOf((byte) iByteValue));
            }
        }

        public static int prepend(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        private static int randomize253State(int i10) {
            int i11 = (i10 * 149) % 253;
            int i12 = i11 + 130;
            return i12 <= 254 ? i12 : i11 - 124;
        }

        public byte[] getBytes() {
            return this.bytes;
        }
    }

    private MinimalEncoder() {
    }

    public static void addEdge(Edge[][] edgeArr, Edge edge) {
        int i10 = edge.fromPosition + edge.characterLength;
        if (edgeArr[i10][edge.getEndMode().ordinal()] == null || edgeArr[i10][edge.getEndMode().ordinal()].cachedTotalSize > edge.cachedTotalSize) {
            edgeArr[i10][edge.getEndMode().ordinal()] = edge;
        }
    }

    public static void addEdges(Input input, Edge[][] edgeArr, int i10, Edge edge) {
        if (input.isECI(i10)) {
            addEdge(edgeArr, new Edge(input, Mode.ASCII, i10, 1, edge, null));
            return;
        }
        char cCharAt = input.charAt(i10);
        int i11 = 0;
        if (edge == null || edge.getEndMode() != Mode.EDF) {
            if (HighLevelEncoder.isDigit(cCharAt) && input.haveNCharacters(i10, 2) && HighLevelEncoder.isDigit(input.charAt(i10 + 1))) {
                addEdge(edgeArr, new Edge(input, Mode.ASCII, i10, 2, edge, null));
            } else {
                addEdge(edgeArr, new Edge(input, Mode.ASCII, i10, 1, edge, null));
            }
            Mode[] modeArr = {Mode.C40, Mode.TEXT};
            for (int i12 = 0; i12 < 2; i12++) {
                Mode mode = modeArr[i12];
                int[] iArr = new int[1];
                if (getNumberOfC40Words(input, i10, mode == Mode.C40, iArr) > 0) {
                    addEdge(edgeArr, new Edge(input, mode, i10, iArr[0], edge, null));
                }
            }
            if (input.haveNCharacters(i10, 3) && HighLevelEncoder.isNativeX12(input.charAt(i10)) && HighLevelEncoder.isNativeX12(input.charAt(i10 + 1)) && HighLevelEncoder.isNativeX12(input.charAt(i10 + 2))) {
                addEdge(edgeArr, new Edge(input, Mode.X12, i10, 3, edge, null));
            }
            addEdge(edgeArr, new Edge(input, Mode.B256, i10, 1, edge, null));
        }
        while (i11 < 3) {
            int i13 = i10 + i11;
            if (!input.haveNCharacters(i13, 1) || !HighLevelEncoder.isNativeEDIFACT(input.charAt(i13))) {
                break;
            }
            int i14 = i11 + 1;
            addEdge(edgeArr, new Edge(input, Mode.EDF, i10, i14, edge, null));
            i11 = i14;
        }
        if (i11 == 3 && input.haveNCharacters(i10, 4) && HighLevelEncoder.isNativeEDIFACT(input.charAt(i10 + 3))) {
            addEdge(edgeArr, new Edge(input, Mode.EDF, i10, 4, edge, null));
        }
    }

    public static byte[] encode(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11) {
        return encodeMinimally(new Input(str, charset, i10, symbolShapeHint, i11, null)).getBytes();
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, null, -1, SymbolShapeHint.FORCE_NONE);
    }

    public static Result encodeMinimally(Input input) {
        int length = input.length();
        int i10 = 0;
        Edge[][] edgeArr = (Edge[][]) Array.newInstance((Class<?>) Edge.class, length + 1, 6);
        addEdges(input, edgeArr, 0, null);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < 6; i12++) {
                Edge edge = edgeArr[i11][i12];
                if (edge != null && i11 < length) {
                    addEdges(input, edgeArr, i11, edge);
                }
            }
            for (int i13 = 0; i13 < 6; i13++) {
                edgeArr[i11 - 1][i13] = null;
            }
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        while (i10 < 6) {
            Edge edge2 = edgeArr[length][i10];
            if (edge2 != null) {
                int i16 = (i10 < 1 || i10 > 3) ? edge2.cachedTotalSize : edge2.cachedTotalSize + 1;
                if (i16 < i15) {
                    i14 = i10;
                    i15 = i16;
                }
            }
            i10++;
        }
        if (i14 >= 0) {
            return new Result(edgeArr[length][i14]);
        }
        throw new RuntimeException("Internal error: failed to encode \"" + input + "\"");
    }

    public static int getNumberOfC40Words(Input input, int i10, boolean z10, int[] iArr) {
        int i11 = 0;
        for (int i12 = i10; i12 < input.length(); i12++) {
            if (input.isECI(i12)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = input.charAt(i12);
            if ((z10 && HighLevelEncoder.isNativeC40(cCharAt)) || (!z10 && HighLevelEncoder.isNativeText(cCharAt))) {
                i11++;
            } else if (isExtendedASCII(cCharAt, input.getFNC1Character())) {
                int i13 = cCharAt & 255;
                i11 = (i13 < 128 || (!(z10 && HighLevelEncoder.isNativeC40((char) (i13 + (-128)))) && (z10 || !HighLevelEncoder.isNativeText((char) (i13 + (-128)))))) ? i11 + 4 : i11 + 3;
            } else {
                i11 += 2;
            }
            if (i11 % 3 == 0 || ((i11 - 2) % 3 == 0 && i12 + 1 == input.length())) {
                iArr[0] = (i12 - i10) + 1;
                return (int) Math.ceil(((double) i11) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    public static boolean isExtendedASCII(char c10, int i10) {
        return c10 != i10 && c10 >= 128 && c10 <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInC40Shift1Set(char c10) {
        return c10 <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInC40Shift2Set(char c10, int i10) {
        for (char c11 : C40_SHIFT2_CHARS) {
            if (c11 == c10) {
                return true;
            }
        }
        return c10 == i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInTextShift1Set(char c10) {
        return isInC40Shift1Set(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInTextShift2Set(char c10, int i10) {
        return isInC40Shift2Set(c10, i10);
    }

    public static String encodeHighLevel(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint) {
        int i11;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i11 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i11 = 6;
        } else {
            i11 = 0;
        }
        return new String(encode(str, charset, i10, symbolShapeHint, i11), StandardCharsets.ISO_8859_1);
    }
}
