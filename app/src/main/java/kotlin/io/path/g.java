package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends SimpleFileVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f30432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.collections.m f30433c = new kotlin.collections.m();

    public g(boolean z10) {
        this.f30431a = z10;
    }

    public final boolean getFollowLinks() {
        return this.f30431a;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return preVisitDirectory(com.fasterxml.jackson.databind.ext.f.a(obj), basicFileAttributes);
    }

    @NotNull
    public final List<r> readEntries(@NotNull r directoryNode) throws IOException {
        Intrinsics.checkNotNullParameter(directoryNode, "directoryNode");
        this.f30432b = directoryNode;
        Files.walkFileTree(directoryNode.getPath(), q.INSTANCE.toVisitOptions(this.f30431a), 1, e.a(this));
        this.f30433c.removeFirst();
        kotlin.collections.m mVar = this.f30433c;
        this.f30433c = new kotlin.collections.m();
        return mVar;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return visitFile(com.fasterxml.jackson.databind.ext.f.a(obj), basicFileAttributes);
    }

    @NotNull
    public FileVisitResult preVisitDirectory(@NotNull Path dir, @NotNull BasicFileAttributes attrs) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f30433c.add(new r(dir, attrs.fileKey(), this.f30432b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        Intrinsics.checkNotNullExpressionValue(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @NotNull
    public FileVisitResult visitFile(@NotNull Path file, @NotNull BasicFileAttributes attrs) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f30433c.add(new r(file, null, this.f30432b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        Intrinsics.checkNotNullExpressionValue(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }
}
