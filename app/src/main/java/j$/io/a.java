package j$.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f28654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f28655b = null;

    public a(BufferedReader bufferedReader) {
        this.f28654a = bufferedReader;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f28655b != null) {
            return true;
        }
        try {
            String line = this.f28654a.readLine();
            this.f28655b = line;
            return line != null;
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f28655b != null || hasNext()) {
            String str = this.f28655b;
            this.f28655b = null;
            return str;
        }
        throw new NoSuchElementException();
    }
}
