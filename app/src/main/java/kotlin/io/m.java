package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f30424a;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30426b;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f30425a == null && !this.f30426b) {
                String line = m.this.f30424a.readLine();
                this.f30425a = line;
                if (line == null) {
                    this.f30426b = true;
                }
            }
            return this.f30425a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f30425a;
            this.f30425a = null;
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    public m(@NotNull BufferedReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f30424a = reader;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<String> iterator() {
        return new a();
    }
}
