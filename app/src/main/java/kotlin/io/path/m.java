package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f30438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function2 f30439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function2 f30440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f30441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30442e;

    public final void a() {
        if (this.f30442e) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    public final void b(Object obj, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException(str + " was already defined");
    }

    @NotNull
    public final FileVisitor<Path> build() {
        a();
        this.f30442e = true;
        return e.a(new o(this.f30438a, this.f30439b, this.f30440c, this.f30441d));
    }

    @Override // kotlin.io.path.l
    public void onPostVisitDirectory(@NotNull Function2<? super Path, ? super IOException, ? extends FileVisitResult> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f30441d, "onPostVisitDirectory");
        this.f30441d = function;
    }

    @Override // kotlin.io.path.l
    public void onPreVisitDirectory(@NotNull Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f30438a, "onPreVisitDirectory");
        this.f30438a = function;
    }

    @Override // kotlin.io.path.l
    public void onVisitFile(@NotNull Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f30439b, "onVisitFile");
        this.f30439b = function;
    }

    @Override // kotlin.io.path.l
    public void onVisitFileFailed(@NotNull Function2<? super Path, ? super IOException, ? extends FileVisitResult> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f30440c, "onVisitFileFailed");
        this.f30440c = function;
    }
}
