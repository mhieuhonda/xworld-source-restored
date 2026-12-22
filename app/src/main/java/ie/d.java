package ie;

import ie.e;
import j$.util.Objects;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class d extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CopyOption[] f25612f = new CopyOption[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOption[] f25613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f25614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f25615e;

    public d(e.h hVar, Path path, Path path2, CopyOption... copyOptionArr) {
        super(hVar);
        this.f25614d = path;
        this.f25615e = path2;
        this.f25613c = copyOptionArr == null ? f25612f : (CopyOption[]) copyOptionArr.clone();
    }

    public void copy(Path path, Path path2) throws IOException {
        Files.copy(path, path2, this.f25613c);
    }

    @Override // ie.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return Arrays.equals(this.f25613c, dVar.f25613c) && Objects.equals(this.f25614d, dVar.f25614d) && Objects.equals(this.f25615e, dVar.f25615e);
    }

    public CopyOption[] getCopyOptions() {
        return (CopyOption[]) this.f25613c.clone();
    }

    public Path getSourceDirectory() {
        return this.f25614d;
    }

    public Path getTargetDirectory() {
        return this.f25615e;
    }

    @Override // ie.g
    public int hashCode() {
        return (((super.hashCode() * 31) + Arrays.hashCode(this.f25613c)) * 31) + Objects.hash(this.f25614d, this.f25615e);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) throws IOException {
        return preVisitDirectory(com.fasterxml.jackson.databind.ext.f.a(obj), basicFileAttributes);
    }

    @Override // ie.g, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) throws IOException {
        return visitFile(com.fasterxml.jackson.databind.ext.f.a(obj), basicFileAttributes);
    }

    public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        Path pathResolve = this.f25615e.resolve(this.f25614d.relativize(path));
        if (Files.notExists(pathResolve, new LinkOption[0])) {
            Files.createDirectory(pathResolve, new FileAttribute[0]);
        }
        return super.preVisitDirectory(path, basicFileAttributes);
    }

    @Override // ie.g
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        Path pathResolve = this.f25615e.resolve(this.f25614d.relativize(path));
        copy(path, pathResolve);
        return super.visitFile(pathResolve, basicFileAttributes);
    }
}
