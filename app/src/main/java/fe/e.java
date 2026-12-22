package fe;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e extends b1, WritableByteChannel {
    @NotNull
    d buffer();

    @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close() throws IOException;

    @NotNull
    e emit() throws IOException;

    @NotNull
    e emitCompleteSegments() throws IOException;

    @Override // fe.b1, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    d getBuffer();

    @NotNull
    OutputStream outputStream();

    @Override // fe.b1
    @NotNull
    /* synthetic */ d1 timeout();

    @NotNull
    e write(@NotNull ByteString byteString) throws IOException;

    @NotNull
    e write(@NotNull ByteString byteString, int i10, int i11) throws IOException;

    @NotNull
    e write(@NotNull Source source, long j10) throws IOException;

    @NotNull
    e write(@NotNull byte[] bArr) throws IOException;

    @NotNull
    e write(@NotNull byte[] bArr, int i10, int i11) throws IOException;

    @Override // fe.b1
    /* synthetic */ void write(@NotNull d dVar, long j10) throws IOException;

    long writeAll(@NotNull Source source) throws IOException;

    @NotNull
    e writeByte(int i10) throws IOException;

    @NotNull
    e writeDecimalLong(long j10) throws IOException;

    @NotNull
    e writeHexadecimalUnsignedLong(long j10) throws IOException;

    @NotNull
    e writeInt(int i10) throws IOException;

    @NotNull
    e writeIntLe(int i10) throws IOException;

    @NotNull
    e writeLong(long j10) throws IOException;

    @NotNull
    e writeLongLe(long j10) throws IOException;

    @NotNull
    e writeShort(int i10) throws IOException;

    @NotNull
    e writeShortLe(int i10) throws IOException;

    @NotNull
    e writeString(@NotNull String str, int i10, int i11, @NotNull Charset charset) throws IOException;

    @NotNull
    e writeString(@NotNull String str, @NotNull Charset charset) throws IOException;

    @NotNull
    e writeUtf8(@NotNull String str) throws IOException;

    @NotNull
    e writeUtf8(@NotNull String str, int i10, int i11) throws IOException;

    @NotNull
    e writeUtf8CodePoint(int i10) throws IOException;
}
