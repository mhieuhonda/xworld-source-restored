package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f30465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f30467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f30468d;

    public r(@NotNull Path path, Object obj, r rVar) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f30465a = path;
        this.f30466b = obj;
        this.f30467c = rVar;
    }

    public final Iterator<r> getContentIterator() {
        return this.f30468d;
    }

    public final Object getKey() {
        return this.f30466b;
    }

    public final r getParent() {
        return this.f30467c;
    }

    @NotNull
    public final Path getPath() {
        return this.f30465a;
    }

    public final void setContentIterator(Iterator<r> it) {
        this.f30468d = it;
    }
}
