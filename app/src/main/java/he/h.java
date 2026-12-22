package he;

import j$.util.function.Consumer$CC;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes7.dex */
public class h implements Iterator, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f25485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25487c = false;

    public h(Reader reader) throws IllegalArgumentException {
        if (reader == null) {
            throw new IllegalArgumentException("Reader must not be null");
        }
        if (reader instanceof BufferedReader) {
            this.f25485a = (BufferedReader) reader;
        } else {
            this.f25485a = new BufferedReader(reader);
        }
    }

    @Deprecated
    public static void closeQuietly(h hVar) {
        f.closeQuietly(hVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25487c = true;
        this.f25486b = null;
        f.close(this.f25485a);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        String line;
        if (this.f25486b != null) {
            return true;
        }
        if (this.f25487c) {
            return false;
        }
        do {
            try {
                line = this.f25485a.readLine();
                if (line == null) {
                    this.f25487c = true;
                    return false;
                }
            } catch (IOException e10) {
                f.closeQuietly(this, new Consumer() { // from class: he.g
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        e10.addSuppressed((IOException) obj);
                    }

                    public /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                throw new IllegalStateException(e10);
            }
        } while (!isValidLine(line));
        this.f25486b = line;
        return true;
    }

    public boolean isValidLine(String str) {
        return true;
    }

    public String nextLine() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more lines");
        }
        String str = this.f25486b;
        this.f25486b = null;
        return str;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Remove unsupported on LineIterator");
    }

    @Override // java.util.Iterator
    public String next() {
        return nextLine();
    }
}
