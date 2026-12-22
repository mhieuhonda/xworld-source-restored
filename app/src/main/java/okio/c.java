package okio;

import fe.b1;
import fe.j;
import fe.k;
import fe.p0;
import fe.q0;
import fe.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import okio.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class c extends b {
    private final List a(f fVar, boolean z10) throws IOException {
        File file = fVar.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Intrinsics.checkNotNull(str);
                arrayList.add(fVar.resolve(str));
            }
            j0.sort(arrayList);
            return arrayList;
        }
        if (!z10) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + fVar);
        }
        throw new FileNotFoundException("no such file: " + fVar);
    }

    @Override // okio.b
    @NotNull
    public b1 appendingSink(@NotNull f file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z10) {
            c(file);
        }
        return p0.sink(file.toFile(), true);
    }

    @Override // okio.b
    public void atomicMove(@NotNull f source, @NotNull f target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    public final void b(f fVar) throws IOException {
        if (exists(fVar)) {
            throw new IOException(fVar + " already exists.");
        }
    }

    public final void c(f fVar) throws IOException {
        if (exists(fVar)) {
            return;
        }
        throw new IOException(fVar + " doesn't exist.");
    }

    @Override // okio.b
    @NotNull
    public f canonicalize(@NotNull f path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        File canonicalFile = path.toFile().getCanonicalFile();
        if (!canonicalFile.exists()) {
            throw new FileNotFoundException("no such file");
        }
        f.a aVar = f.Companion;
        Intrinsics.checkNotNull(canonicalFile);
        return f.a.get$default(aVar, canonicalFile, false, 1, (Object) null);
    }

    @Override // okio.b
    public void createDirectory(@NotNull f dir, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        k kVarMetadataOrNull = metadataOrNull(dir);
        if (kVarMetadataOrNull == null || !kVarMetadataOrNull.isDirectory()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (z10) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // okio.b
    public void createSymlink(@NotNull f source, @NotNull f target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.b
    public void delete(@NotNull f path, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (z10) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // okio.b
    @NotNull
    public List<f> list(@NotNull f dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<f> listA = a(dir, true);
        Intrinsics.checkNotNull(listA);
        return listA;
    }

    @Override // okio.b
    public List<f> listOrNull(@NotNull f dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return a(dir, false);
    }

    @Override // okio.b
    public k metadataOrNull(@NotNull f path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
        }
        return null;
    }

    @Override // okio.b
    @NotNull
    public j openReadOnly(@NotNull f file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new w(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // okio.b
    @NotNull
    public j openReadWrite(@NotNull f file, boolean z10, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z10 && z11) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z10) {
            b(file);
        }
        if (z11) {
            c(file);
        }
        return new w(true, new RandomAccessFile(file.toFile(), "rw"));
    }

    @Override // okio.b
    @NotNull
    public b1 sink(@NotNull f file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z10) {
            b(file);
        }
        return q0.sink$default(file.toFile(), false, 1, null);
    }

    @Override // okio.b
    @NotNull
    public Source source(@NotNull f file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return p0.source(file.toFile());
    }

    @NotNull
    public String toString() {
        return "JvmSystemFileSystem";
    }
}
