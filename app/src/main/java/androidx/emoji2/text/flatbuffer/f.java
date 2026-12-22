package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.e;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {
    public static void ValidateVersion() {
        b.FLATBUFFERS_1_12_0();
    }

    public static void addList(c cVar, int i10) {
        cVar.addOffset(1, i10, 0);
    }

    public static void addSourceSha(c cVar, int i10) {
        cVar.addOffset(2, i10, 0);
    }

    public static void addVersion(c cVar, int i10) {
        cVar.addInt(0, i10, 0);
    }

    public static int createListVector(c cVar, int[] iArr) {
        cVar.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            cVar.addOffset(iArr[length]);
        }
        return cVar.endVector();
    }

    public static int createMetadataList(c cVar, int i10, int i11, int i12) {
        cVar.startTable(3);
        addSourceSha(cVar, i12);
        addList(cVar, i11);
        addVersion(cVar, i10);
        return endMetadataList(cVar);
    }

    public static int endMetadataList(c cVar) {
        return cVar.endTable();
    }

    public static void finishMetadataListBuffer(c cVar, int i10) {
        cVar.finish(i10);
    }

    public static void finishSizePrefixedMetadataListBuffer(c cVar, int i10) {
        cVar.finishSizePrefixed(i10);
    }

    public static f getRootAsMetadataList(ByteBuffer byteBuffer) {
        return getRootAsMetadataList(byteBuffer, new f());
    }

    public static void startListVector(c cVar, int i10) {
        cVar.startVector(4, i10, 4);
    }

    public static void startMetadataList(c cVar) {
        cVar.startTable(3);
    }

    public f __assign(int i10, ByteBuffer byteBuffer) {
        __init(i10, byteBuffer);
        return this;
    }

    public void __init(int i10, ByteBuffer byteBuffer) {
        __reset(i10, byteBuffer);
    }

    public e list(int i10) {
        return list(new e(), i10);
    }

    public int listLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public e.a listVector() {
        return listVector(new e.a());
    }

    public String sourceSha() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer sourceShaAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer sourceShaInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public int version() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.f13782bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public static f getRootAsMetadataList(ByteBuffer byteBuffer, f fVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return fVar.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public e list(e eVar, int i10) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return eVar.__assign(__indirect(__vector(i__offset) + (i10 * 4)), this.f13782bb);
        }
        return null;
    }

    public e.a listVector(e.a aVar) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return aVar.__assign(__vector(i__offset), 4, this.f13782bb);
        }
        return null;
    }
}
