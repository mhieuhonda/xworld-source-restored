package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class w implements ef.h, ef.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.h f34760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ef.b f34761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f34762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34763d;

    public w(ef.h hVar, f0 f0Var, String str) {
        this.f34760a = hVar;
        this.f34761b = hVar instanceof ef.b ? (ef.b) hVar : null;
        this.f34762c = f0Var;
        this.f34763d = str == null ? org.apache.http.b.ASCII.name() : str;
    }

    @Override // ef.h
    public ef.g getMetrics() {
        return this.f34760a.getMetrics();
    }

    @Override // ef.h
    public boolean isDataAvailable(int i10) throws IOException {
        return this.f34760a.isDataAvailable(i10);
    }

    @Override // ef.b
    public boolean isEof() {
        ef.b bVar = this.f34761b;
        if (bVar != null) {
            return bVar.isEof();
        }
        return false;
    }

    @Override // ef.h
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f34760a.read(bArr, i10, i11);
        if (this.f34762c.enabled() && i12 > 0) {
            this.f34762c.input(bArr, i10, i12);
        }
        return i12;
    }

    @Override // ef.h
    public String readLine() throws IOException {
        String line = this.f34760a.readLine();
        if (this.f34762c.enabled() && line != null) {
            this.f34762c.input((line + he.f.LINE_SEPARATOR_WINDOWS).getBytes(this.f34763d));
        }
        return line;
    }

    @Override // ef.h
    public int read() throws IOException {
        int i10 = this.f34760a.read();
        if (this.f34762c.enabled() && i10 != -1) {
            this.f34762c.input(i10);
        }
        return i10;
    }

    @Override // ef.h
    public int readLine(CharArrayBuffer charArrayBuffer) throws IOException {
        int line = this.f34760a.readLine(charArrayBuffer);
        if (this.f34762c.enabled() && line >= 0) {
            this.f34762c.input((new String(charArrayBuffer.buffer(), charArrayBuffer.length() - line, line) + he.f.LINE_SEPARATOR_WINDOWS).getBytes(this.f34763d));
        }
        return line;
    }

    public w(ef.h hVar, f0 f0Var) {
        this(hVar, f0Var, null);
    }

    @Override // ef.h
    public int read(byte[] bArr) throws IOException {
        int i10 = this.f34760a.read(bArr);
        if (this.f34762c.enabled() && i10 > 0) {
            this.f34762c.input(bArr, 0, i10);
        }
        return i10;
    }
}
