package ie;

import ie.e;
import j$.util.Objects;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public class g extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f25621b = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.h f25622a;

    public g(e.h hVar) {
        Objects.requireNonNull(hVar, "pathCounter");
        this.f25622a = hVar;
    }

    public static g withBigIntegerCounters() {
        return new g(e.bigIntegerPathCounters());
    }

    public static g withLongCounters() {
        return new g(e.longPathCounters());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return Objects.equals(this.f25622a, ((g) obj).f25622a);
        }
        return false;
    }

    public e.h getPathCounters() {
        return this.f25622a;
    }

    public int hashCode() {
        return Objects.hash(this.f25622a);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) throws IOException {
        return postVisitDirectory(com.fasterxml.jackson.databind.ext.f.a(obj), iOException);
    }

    public String toString() {
        return this.f25622a.toString();
    }

    public void updateFileCounters(Path path, BasicFileAttributes basicFileAttributes) {
        this.f25622a.getFileCounter().increment();
        this.f25622a.getByteCounter().add(basicFileAttributes.size());
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) throws IOException {
        return visitFile(com.fasterxml.jackson.databind.ext.f.a(obj), basicFileAttributes);
    }

    public FileVisitResult postVisitDirectory(Path path, IOException iOException) throws IOException {
        this.f25622a.getDirectoryCounter().increment();
        return FileVisitResult.CONTINUE;
    }

    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        if (Files.exists(path, new LinkOption[0])) {
            updateFileCounters(path, basicFileAttributes);
        }
        return FileVisitResult.CONTINUE;
    }
}
