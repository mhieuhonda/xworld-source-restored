package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.ECIEncoderSet;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import he.e;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class MinimalEncoder {
    private final ErrorCorrectionLevel ecLevel;
    private final ECIEncoderSet encoders;
    private final boolean isGS1;
    private final String stringToEncode;

    /* JADX INFO: renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$qrcode$decoder$Mode;
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$google$zxing$qrcode$decoder$Mode = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$decoder$Mode[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$decoder$Mode[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$decoder$Mode[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$decoder$Mode[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            $SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final class Edge {
        private final int cachedTotalSize;
        private final int characterLength;
        private final int charsetEncoderIndex;
        private final int fromPosition;
        private final Mode mode;
        private final Edge previous;

        public /* synthetic */ Edge(MinimalEncoder minimalEncoder, Mode mode, int i10, int i11, int i12, Edge edge, Version version, AnonymousClass1 anonymousClass1) {
            this(mode, i10, i11, i12, edge, version);
        }

        private Edge(Mode mode, int i10, int i11, int i12, Edge edge, Version version) {
            this.mode = mode;
            this.fromPosition = i10;
            Mode mode2 = Mode.BYTE;
            int i13 = (mode == mode2 || edge == null) ? i11 : edge.charsetEncoderIndex;
            this.charsetEncoderIndex = i13;
            this.characterLength = i12;
            this.previous = edge;
            boolean z10 = false;
            int characterCountBits = edge != null ? edge.cachedTotalSize : 0;
            if ((mode == mode2 && edge == null && i13 != 0) || (edge != null && i13 != edge.charsetEncoderIndex)) {
                z10 = true;
            }
            characterCountBits = (edge == null || mode != edge.mode || z10) ? characterCountBits + mode.getCharacterCountBits(version) + 4 : characterCountBits;
            int i14 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[mode.ordinal()];
            if (i14 == 1) {
                characterCountBits += 13;
            } else if (i14 == 2) {
                characterCountBits += i12 == 1 ? 6 : 11;
            } else if (i14 == 3) {
                characterCountBits += i12 != 1 ? i12 == 2 ? 7 : 10 : 4;
            } else if (i14 == 4) {
                characterCountBits += MinimalEncoder.this.encoders.encode(MinimalEncoder.this.stringToEncode.substring(i10, i12 + i10), i11).length * 8;
                if (z10) {
                    characterCountBits += 12;
                }
            }
            this.cachedTotalSize = characterCountBits;
        }
    }

    public final class ResultList {
        private final List<ResultNode> list = new ArrayList();
        private final Version version;

        public final class ResultNode {
            private final int characterLength;
            private final int charsetEncoderIndex;
            private final int fromPosition;
            private final Mode mode;

            public ResultNode(Mode mode, int i10, int i11, int i12) {
                this.mode = mode;
                this.fromPosition = i10;
                this.charsetEncoderIndex = i11;
                this.characterLength = i12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void getBits(BitArray bitArray) throws WriterException {
                bitArray.appendBits(this.mode.getBits(), 4);
                if (this.characterLength > 0) {
                    bitArray.appendBits(getCharacterCountIndicator(), this.mode.getCharacterCountBits(ResultList.this.version));
                }
                if (this.mode == Mode.ECI) {
                    bitArray.appendBits(MinimalEncoder.this.encoders.getECIValue(this.charsetEncoderIndex), 8);
                } else if (this.characterLength > 0) {
                    String str = MinimalEncoder.this.stringToEncode;
                    int i10 = this.fromPosition;
                    Encoder.appendBytes(str.substring(i10, this.characterLength + i10), this.mode, bitArray, MinimalEncoder.this.encoders.getCharset(this.charsetEncoderIndex));
                }
            }

            private int getCharacterCountIndicator() {
                if (this.mode != Mode.BYTE) {
                    return this.characterLength;
                }
                ECIEncoderSet eCIEncoderSet = MinimalEncoder.this.encoders;
                String str = MinimalEncoder.this.stringToEncode;
                int i10 = this.fromPosition;
                return eCIEncoderSet.encode(str.substring(i10, this.characterLength + i10), this.charsetEncoderIndex).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int getSize(Version version) {
                int characterCountIndicator;
                int characterCountBits = this.mode.getCharacterCountBits(version);
                int i10 = characterCountBits + 4;
                int i11 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[this.mode.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        int i12 = this.characterLength;
                        return i10 + ((i12 / 2) * 11) + (i12 % 2 == 1 ? 6 : 0);
                    }
                    if (i11 == 3) {
                        int i13 = this.characterLength;
                        int i14 = i10 + ((i13 / 3) * 10);
                        int i15 = i13 % 3;
                        if (i15 == 1) {
                            i = 4;
                        } else if (i15 == 2) {
                            i = 7;
                        }
                        return i14 + i;
                    }
                    if (i11 != 4) {
                        return i11 != 5 ? i10 : characterCountBits + 12;
                    }
                    characterCountIndicator = getCharacterCountIndicator() * 8;
                } else {
                    characterCountIndicator = this.characterLength * 13;
                }
                return i10 + characterCountIndicator;
            }

            private String makePrintable(String str) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (str.charAt(i10) < ' ' || str.charAt(i10) > '~') {
                        sb2.append(e.EXTENSION_SEPARATOR);
                    } else {
                        sb2.append(str.charAt(i10));
                    }
                }
                return sb2.toString();
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.mode);
                sb2.append('(');
                if (this.mode == Mode.ECI) {
                    sb2.append(MinimalEncoder.this.encoders.getCharset(this.charsetEncoderIndex).displayName());
                } else {
                    String str = MinimalEncoder.this.stringToEncode;
                    int i10 = this.fromPosition;
                    sb2.append(makePrintable(str.substring(i10, this.characterLength + i10)));
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        public ResultList(Version version, Edge edge) {
            int i10;
            int i11;
            int i12;
            Edge edge2 = edge;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (edge2 == null) {
                    break;
                }
                int i15 = i13 + edge2.characterLength;
                Edge edge3 = edge2.previous;
                boolean z10 = (edge2.mode == Mode.BYTE && edge3 == null && edge2.charsetEncoderIndex != 0) || !(edge3 == null || edge2.charsetEncoderIndex == edge3.charsetEncoderIndex);
                i10 = z10 ? 1 : i14;
                if (edge3 == null || edge3.mode != edge2.mode || z10) {
                    this.list.add(0, new ResultNode(edge2.mode, edge2.fromPosition, edge2.charsetEncoderIndex, i15));
                    i12 = 0;
                } else {
                    i12 = i15;
                }
                if (z10) {
                    this.list.add(0, new ResultNode(Mode.ECI, edge2.fromPosition, edge2.charsetEncoderIndex, 0));
                }
                i14 = i10;
                edge2 = edge3;
                i13 = i12;
            }
            if (MinimalEncoder.this.isGS1) {
                ResultNode resultNode = this.list.get(0);
                if (resultNode != null) {
                    Mode mode = resultNode.mode;
                    int i16 = i14;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && i16 != 0) {
                        this.list.add(0, new ResultNode(mode2, 0, 0, 0));
                    }
                }
                this.list.add(this.list.get(0).mode == Mode.ECI ? 1 : 0, new ResultNode(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int versionNumber = version.getVersionNumber();
            int i17 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize[MinimalEncoder.getVersionSize(version).ordinal()];
            if (i17 == 1) {
                i11 = 9;
            } else if (i17 != 2) {
                i10 = 27;
                i11 = 40;
            } else {
                i10 = 10;
                i11 = 26;
            }
            int size = getSize(version);
            while (versionNumber < i11 && !Encoder.willFit(size, Version.getVersionForNumber(versionNumber), MinimalEncoder.this.ecLevel)) {
                versionNumber++;
            }
            while (versionNumber > i10 && Encoder.willFit(size, Version.getVersionForNumber(versionNumber - 1), MinimalEncoder.this.ecLevel)) {
                versionNumber--;
            }
            this.version = Version.getVersionForNumber(versionNumber);
        }

        public void getBits(BitArray bitArray) throws WriterException {
            Iterator<ResultNode> it = this.list.iterator();
            while (it.hasNext()) {
                it.next().getBits(bitArray);
            }
        }

        public int getSize() {
            return getSize(this.version);
        }

        public Version getVersion() {
            return this.version;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            ResultNode resultNode = null;
            for (ResultNode resultNode2 : this.list) {
                if (resultNode != null) {
                    sb2.append(",");
                }
                sb2.append(resultNode2.toString());
                resultNode = resultNode2;
            }
            return sb2.toString();
        }

        private int getSize(Version version) {
            Iterator<ResultNode> it = this.list.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += it.next().getSize(version);
            }
            return size;
        }
    }

    public enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public MinimalEncoder(String str, Charset charset, boolean z10, ErrorCorrectionLevel errorCorrectionLevel) {
        this.stringToEncode = str;
        this.isGS1 = z10;
        this.encoders = new ECIEncoderSet(str, charset, -1);
        this.ecLevel = errorCorrectionLevel;
    }

    public static ResultList encode(String str, Version version, Charset charset, boolean z10, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return new MinimalEncoder(str, charset, z10, errorCorrectionLevel).encode(version);
    }

    public static int getCompactedOrdinal(Mode mode) {
        int i10;
        if (mode == null || (i10 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    public static Version getVersion(VersionSize versionSize) {
        int i10 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$encoder$MinimalEncoder$VersionSize[versionSize.ordinal()];
        return i10 != 1 ? i10 != 2 ? Version.getVersionForNumber(40) : Version.getVersionForNumber(26) : Version.getVersionForNumber(9);
    }

    public static VersionSize getVersionSize(Version version) {
        return version.getVersionNumber() <= 9 ? VersionSize.SMALL : version.getVersionNumber() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    public static boolean isAlphanumeric(char c10) {
        return Encoder.getAlphanumericCode(c10) != -1;
    }

    public static boolean isDoubleByteKanji(char c10) {
        return Encoder.isOnlyDoubleByteKanji(String.valueOf(c10));
    }

    public static boolean isNumeric(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public void addEdge(Edge[][][] edgeArr, int i10, Edge edge) {
        Edge[] edgeArr2 = edgeArr[i10 + edge.characterLength][edge.charsetEncoderIndex];
        int compactedOrdinal = getCompactedOrdinal(edge.mode);
        Edge edge2 = edgeArr2[compactedOrdinal];
        if (edge2 == null || edge2.cachedTotalSize > edge.cachedTotalSize) {
            edgeArr2[compactedOrdinal] = edge;
        }
    }

    public void addEdges(Version version, Edge[][][] edgeArr, int i10, Edge edge) {
        int i11;
        int length = this.encoders.length();
        int priorityEncoderIndex = this.encoders.getPriorityEncoderIndex();
        if (priorityEncoderIndex < 0 || !this.encoders.canEncode(this.stringToEncode.charAt(i10), priorityEncoderIndex)) {
            priorityEncoderIndex = 0;
        } else {
            length = priorityEncoderIndex + 1;
        }
        int i12 = length;
        for (int i13 = priorityEncoderIndex; i13 < i12; i13++) {
            if (this.encoders.canEncode(this.stringToEncode.charAt(i10), i13)) {
                addEdge(edgeArr, i10, new Edge(this, Mode.BYTE, i10, i13, 1, edge, version, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (canEncode(mode, this.stringToEncode.charAt(i10))) {
            addEdge(edgeArr, i10, new Edge(this, mode, i10, 0, 1, edge, version, null));
        }
        int length2 = this.stringToEncode.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        int i14 = 2;
        if (canEncode(mode2, this.stringToEncode.charAt(i10))) {
            int i15 = i10 + 1;
            addEdge(edgeArr, i10, new Edge(this, mode2, i10, 0, (i15 >= length2 || !canEncode(mode2, this.stringToEncode.charAt(i15))) ? 1 : 2, edge, version, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (canEncode(mode3, this.stringToEncode.charAt(i10))) {
            int i16 = i10 + 1;
            if (i16 >= length2 || !canEncode(mode3, this.stringToEncode.charAt(i16))) {
                i11 = 1;
            } else {
                int i17 = i10 + 2;
                if (i17 < length2 && canEncode(mode3, this.stringToEncode.charAt(i17))) {
                    i14 = 3;
                }
                i11 = i14;
            }
            addEdge(edgeArr, i10, new Edge(this, mode3, i10, 0, i11, edge, version, null));
        }
    }

    public boolean canEncode(Mode mode, char c10) {
        int i10 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[mode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 == 4 : isNumeric(c10) : isAlphanumeric(c10) : isDoubleByteKanji(c10);
    }

    public ResultList encodeSpecificVersion(Version version) throws WriterException {
        int length = this.stringToEncode.length();
        Edge[][][] edgeArr = (Edge[][][]) Array.newInstance((Class<?>) Edge.class, length + 1, this.encoders.length(), 4);
        addEdges(version, edgeArr, 0, null);
        for (int i10 = 1; i10 <= length; i10++) {
            for (int i11 = 0; i11 < this.encoders.length(); i11++) {
                for (int i12 = 0; i12 < 4; i12++) {
                    Edge edge = edgeArr[i10][i11][i12];
                    if (edge != null && i10 < length) {
                        addEdges(version, edgeArr, i10, edge);
                    }
                }
            }
        }
        int i13 = -1;
        int i14 = Integer.MAX_VALUE;
        int i15 = -1;
        for (int i16 = 0; i16 < this.encoders.length(); i16++) {
            for (int i17 = 0; i17 < 4; i17++) {
                Edge edge2 = edgeArr[length][i16][i17];
                if (edge2 != null && edge2.cachedTotalSize < i14) {
                    i14 = edge2.cachedTotalSize;
                    i13 = i16;
                    i15 = i17;
                }
            }
        }
        if (i13 >= 0) {
            return new ResultList(version, edgeArr[length][i13][i15]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.stringToEncode + "\"");
    }

    public ResultList encode(Version version) throws WriterException {
        if (version != null) {
            ResultList resultListEncodeSpecificVersion = encodeSpecificVersion(version);
            if (Encoder.willFit(resultListEncodeSpecificVersion.getSize(), getVersion(getVersionSize(resultListEncodeSpecificVersion.getVersion())), this.ecLevel)) {
                return resultListEncodeSpecificVersion;
            }
            throw new WriterException("Data too big for version" + version);
        }
        Version[] versionArr = {getVersion(VersionSize.SMALL), getVersion(VersionSize.MEDIUM), getVersion(VersionSize.LARGE)};
        ResultList[] resultListArr = {encodeSpecificVersion(versionArr[0]), encodeSpecificVersion(versionArr[1]), encodeSpecificVersion(versionArr[2])};
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 3; i12++) {
            int size = resultListArr[i12].getSize();
            if (Encoder.willFit(size, versionArr[i12], this.ecLevel) && size < i10) {
                i10 = size;
                i11 = i12;
            }
        }
        if (i11 >= 0) {
            return resultListArr[i11];
        }
        throw new WriterException("Data too big for any version");
    }
}
