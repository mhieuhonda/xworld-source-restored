package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32729a;

    @NotNull
    public final w writer;

    public m(@NotNull w writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.writer = writer;
        this.f32729a = true;
    }

    public final boolean getWritingFirst() {
        return this.f32729a;
    }

    public void indent() {
        this.f32729a = true;
    }

    public void nextItem() {
        this.f32729a = false;
    }

    public void nextItemIfNotFirst() {
        this.f32729a = false;
    }

    public final void print(char c10) {
        this.writer.writeChar(c10);
    }

    public void printQuoted(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.writer.writeQuoted(value);
    }

    public final void setWritingFirst(boolean z10) {
        this.f32729a = z10;
    }

    public void space() {
    }

    public void unIndent() {
    }

    public final void print(@NotNull String v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        this.writer.write(v10);
    }

    public void print(float f10) {
        this.writer.write(String.valueOf(f10));
    }

    public void print(double d10) {
        this.writer.write(String.valueOf(d10));
    }

    public void print(byte b10) {
        this.writer.writeLong(b10);
    }

    public void print(short s10) {
        this.writer.writeLong(s10);
    }

    public void print(int i10) {
        this.writer.writeLong(i10);
    }

    public void print(long j10) {
        this.writer.writeLong(j10);
    }

    public void print(boolean z10) {
        this.writer.write(String.valueOf(z10));
    }
}
