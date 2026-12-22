package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends g {

    public static final class a extends androidx.emoji2.text.flatbuffer.a {
        public a __assign(int i10, int i11, ByteBuffer byteBuffer) {
            __reset(i10, i11, byteBuffer);
            return this;
        }

        public e get(int i10) {
            return get(new e(), i10);
        }

        public e get(e eVar, int i10) {
            return eVar.__assign(g.__indirect(__element(i10), this.f13763bb), this.f13763bb);
        }
    }

    public static void ValidateVersion() {
        b.FLATBUFFERS_1_12_0();
    }

    public static void addCodepoints(c cVar, int i10) {
        cVar.addOffset(6, i10, 0);
    }

    public static void addCompatAdded(c cVar, short s10) {
        cVar.addShort(3, s10, 0);
    }

    public static void addEmojiStyle(c cVar, boolean z10) {
        cVar.addBoolean(1, z10, false);
    }

    public static void addHeight(c cVar, short s10) {
        cVar.addShort(5, s10, 0);
    }

    public static void addId(c cVar, int i10) {
        cVar.addInt(0, i10, 0);
    }

    public static void addSdkAdded(c cVar, short s10) {
        cVar.addShort(2, s10, 0);
    }

    public static void addWidth(c cVar, short s10) {
        cVar.addShort(4, s10, 0);
    }

    public static int createCodepointsVector(c cVar, int[] iArr) {
        cVar.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            cVar.addInt(iArr[length]);
        }
        return cVar.endVector();
    }

    public static int createMetadataItem(c cVar, int i10, boolean z10, short s10, short s11, short s12, short s13, int i11) {
        cVar.startTable(7);
        addCodepoints(cVar, i11);
        addId(cVar, i10);
        addHeight(cVar, s13);
        addWidth(cVar, s12);
        addCompatAdded(cVar, s11);
        addSdkAdded(cVar, s10);
        addEmojiStyle(cVar, z10);
        return endMetadataItem(cVar);
    }

    public static int endMetadataItem(c cVar) {
        return cVar.endTable();
    }

    public static e getRootAsMetadataItem(ByteBuffer byteBuffer) {
        return getRootAsMetadataItem(byteBuffer, new e());
    }

    public static void startCodepointsVector(c cVar, int i10) {
        cVar.startVector(4, i10, 4);
    }

    public static void startMetadataItem(c cVar) {
        cVar.startTable(7);
    }

    public e __assign(int i10, ByteBuffer byteBuffer) {
        __init(i10, byteBuffer);
        return this;
    }

    public void __init(int i10, ByteBuffer byteBuffer) {
        __reset(i10, byteBuffer);
    }

    public int codepoints(int i10) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return this.f13782bb.getInt(__vector(i__offset) + (i10 * 4));
        }
        return 0;
    }

    public ByteBuffer codepointsAsByteBuffer() {
        return __vector_as_bytebuffer(16, 4);
    }

    public ByteBuffer codepointsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 16, 4);
    }

    public int codepointsLength() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public d codepointsVector() {
        return codepointsVector(new d());
    }

    public short compatAdded() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.f13782bb.getShort(i__offset + this.bb_pos);
        }
        return (short) 0;
    }

    public boolean emojiStyle() {
        int i__offset = __offset(6);
        return (i__offset == 0 || this.f13782bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public short height() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.f13782bb.getShort(i__offset + this.bb_pos);
        }
        return (short) 0;
    }

    public int id() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.f13782bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public short sdkAdded() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.f13782bb.getShort(i__offset + this.bb_pos);
        }
        return (short) 0;
    }

    public short width() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.f13782bb.getShort(i__offset + this.bb_pos);
        }
        return (short) 0;
    }

    public static e getRootAsMetadataItem(ByteBuffer byteBuffer, e eVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return eVar.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public d codepointsVector(d dVar) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return dVar.__assign(__vector(i__offset), this.f13782bb);
        }
        return null;
    }
}
