package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class x implements ef.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.i f34764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f34765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34766c;

    public x(ef.i iVar, f0 f0Var, String str) {
        this.f34764a = iVar;
        this.f34765b = f0Var;
        this.f34766c = str == null ? org.apache.http.b.ASCII.name() : str;
    }

    @Override // ef.i
    public void flush() throws IOException {
        this.f34764a.flush();
    }

    @Override // ef.i
    public ef.g getMetrics() {
        return this.f34764a.getMetrics();
    }

    @Override // ef.i
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f34764a.write(bArr, i10, i11);
        if (this.f34765b.enabled()) {
            this.f34765b.output(bArr, i10, i11);
        }
    }

    @Override // ef.i
    public void writeLine(CharArrayBuffer charArrayBuffer) throws IOException {
        this.f34764a.writeLine(charArrayBuffer);
        if (this.f34765b.enabled()) {
            this.f34765b.output((new String(charArrayBuffer.buffer(), 0, charArrayBuffer.length()) + he.f.LINE_SEPARATOR_WINDOWS).getBytes(this.f34766c));
        }
    }

    @Override // ef.i
    public void write(int i10) throws IOException {
        this.f34764a.write(i10);
        if (this.f34765b.enabled()) {
            this.f34765b.output(i10);
        }
    }

    public x(ef.i iVar, f0 f0Var) {
        this(iVar, f0Var, null);
    }

    @Override // ef.i
    public void writeLine(String str) throws IOException {
        this.f34764a.writeLine(str);
        if (this.f34765b.enabled()) {
            this.f34765b.output((str + he.f.LINE_SEPARATOR_WINDOWS).getBytes(this.f34766c));
        }
    }

    @Override // ef.i
    public void write(byte[] bArr) throws IOException {
        this.f34764a.write(bArr);
        if (this.f34765b.enabled()) {
            this.f34765b.output(bArr);
        }
    }
}
