package kotlin.io;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.NoSuchElementException;
import kotlin.collections.c0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: kotlin.io.a$a, reason: collision with other inner class name */
    public static final class C0414a extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30396a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ BufferedInputStream f30399d;

        public C0414a(BufferedInputStream bufferedInputStream) {
            this.f30399d = bufferedInputStream;
        }

        public final void a() throws IOException {
            if (this.f30397b || this.f30398c) {
                return;
            }
            int i10 = this.f30399d.read();
            this.f30396a = i10;
            this.f30397b = true;
            this.f30398c = i10 == -1;
        }

        public final boolean getFinished() {
            return this.f30398c;
        }

        public final int getNextByte() {
            return this.f30396a;
        }

        public final boolean getNextPrepared() {
            return this.f30397b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            a();
            return !this.f30398c;
        }

        @Override // kotlin.collections.c0
        public byte nextByte() throws IOException {
            a();
            if (this.f30398c) {
                throw new NoSuchElementException("Input stream is over.");
            }
            byte b10 = (byte) this.f30396a;
            this.f30397b = false;
            return b10;
        }

        public final void setFinished(boolean z10) {
            this.f30398c = z10;
        }

        public final void setNextByte(int i10) {
            this.f30396a = i10;
        }

        public final void setNextPrepared(boolean z10) {
            this.f30397b = z10;
        }
    }

    public static final long copyTo(@NotNull InputStream inputStream, @NotNull OutputStream out, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(bArr, 0, i11);
            j10 += (long) i11;
            i11 = inputStream.read(bArr);
        }
        return j10;
    }

    public static /* synthetic */ long copyTo$default(InputStream inputStream, OutputStream outputStream, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return copyTo(inputStream, outputStream, i10);
    }

    @NotNull
    public static final c0 iterator(@NotNull BufferedInputStream bufferedInputStream) {
        Intrinsics.checkNotNullParameter(bufferedInputStream, "<this>");
        return new C0414a(bufferedInputStream);
    }

    @NotNull
    public static final byte[] readBytes(@NotNull InputStream inputStream, int i10) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i10, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static /* synthetic */ byte[] readBytes$default(InputStream inputStream, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8192;
        }
        return readBytes(inputStream, i10);
    }

    @NotNull
    public static final byte[] readBytes(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
