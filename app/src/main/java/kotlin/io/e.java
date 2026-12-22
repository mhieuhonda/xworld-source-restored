package kotlin.io;

import java.io.File;
import java.util.List;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f30400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30401b;

    public e(@NotNull File root, @NotNull List<? extends File> segments) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.f30400a = root;
        this.f30401b = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e copy$kotlin_stdlib$default(e eVar, File file, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = eVar.f30400a;
        }
        if ((i10 & 2) != 0) {
            list = eVar.f30401b;
        }
        return eVar.copy$kotlin_stdlib(file, list);
    }

    @NotNull
    public final File component1() {
        return this.f30400a;
    }

    @NotNull
    public final List<File> component2() {
        return this.f30401b;
    }

    @NotNull
    public final e copy$kotlin_stdlib(@NotNull File root, @NotNull List<? extends File> segments) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new e(root, segments);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f30400a, eVar.f30400a) && Intrinsics.areEqual(this.f30401b, eVar.f30401b);
    }

    @NotNull
    public final File getRoot() {
        return this.f30400a;
    }

    @NotNull
    public final String getRootName() {
        String path = this.f30400a.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final List<File> getSegments() {
        return this.f30401b;
    }

    public final int getSize() {
        return this.f30401b.size();
    }

    public int hashCode() {
        return (this.f30400a.hashCode() * 31) + this.f30401b.hashCode();
    }

    public final boolean isRooted() {
        String path = this.f30400a.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path.length() > 0;
    }

    @NotNull
    public final File subPath(int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > getSize()) {
            throw new IllegalArgumentException();
        }
        List listSubList = this.f30401b.subList(i10, i11);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        return new File(p0.joinToString$default(listSubList, separator, null, null, 0, null, null, 62, null));
    }

    @NotNull
    public String toString() {
        return "FilePathComponents(root=" + this.f30400a + ", segments=" + this.f30401b + ')';
    }
}
