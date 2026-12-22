package kotlin.io.path;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Path f30437d;

    public k() {
        this(0, 1, null);
    }

    public final void collect(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f30435b++;
        if (this.f30436c.size() < this.f30434a) {
            if (this.f30437d != null) {
                com.google.common.io.f0.a();
                Throwable thInitCause = h.a(String.valueOf(this.f30437d)).initCause(exception);
                Intrinsics.checkNotNull(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception = j.a(thInitCause);
            }
            this.f30436c.add(exception);
        }
    }

    public final void enterEntry(@NotNull Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.f30437d;
        this.f30437d = path != null ? path.resolve(name) : null;
    }

    public final void exitEntry(@NotNull Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.f30437d;
        if (!Intrinsics.areEqual(name, path != null ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.f30437d;
        this.f30437d = path2 != null ? path2.getParent() : null;
    }

    @NotNull
    public final List<Exception> getCollectedExceptions() {
        return this.f30436c;
    }

    public final Path getPath() {
        return this.f30437d;
    }

    public final int getTotalExceptions() {
        return this.f30435b;
    }

    public final void setPath(Path path) {
        this.f30437d = path;
    }

    public k(int i10) {
        this.f30434a = i10;
        this.f30436c = new ArrayList();
    }

    public /* synthetic */ k(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 64 : i10);
    }
}
