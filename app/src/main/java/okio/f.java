package okio;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements Comparable {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final String DIRECTORY_SEPARATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f34276a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f get$default(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.get(str, z10);
        }

        @NotNull
        public final f get(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            return get$default(this, file, false, 1, (Object) null);
        }

        public a() {
        }

        public static /* synthetic */ f get$default(a aVar, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.get(file, z10);
        }

        @NotNull
        public final f get(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return get$default(this, str, false, 1, (Object) null);
        }

        public static /* synthetic */ f get$default(a aVar, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.get(path, z10);
        }

        @NotNull
        public final f get(@NotNull Path path) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return get$default(this, path, false, 1, (Object) null);
        }

        @NotNull
        public final f get(@NotNull String str, boolean z10) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return okio.internal.d.commonToPath(str, z10);
        }

        @NotNull
        public final f get(@NotNull File file, boolean z10) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return get(string, z10);
        }

        @NotNull
        public final f get(@NotNull Path path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return get(path.toString(), z10);
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        DIRECTORY_SEPARATOR = separator;
    }

    public f(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f34276a = bytes;
    }

    @NotNull
    public static final f get(@NotNull File file) {
        return Companion.get(file);
    }

    public static /* synthetic */ f resolve$default(f fVar, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fVar.resolve(str, z10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && Intrinsics.areEqual(((f) obj).getBytes$okio(), getBytes$okio());
    }

    @NotNull
    public final ByteString getBytes$okio() {
        return this.f34276a;
    }

    public final f getRoot() {
        int iD = okio.internal.d.d(this);
        if (iD == -1) {
            return null;
        }
        return new f(getBytes$okio().substring(0, iD));
    }

    @NotNull
    public final List<String> getSegments() {
        ArrayList arrayList = new ArrayList();
        int iD = okio.internal.d.d(this);
        if (iD == -1) {
            iD = 0;
        } else if (iD < getBytes$okio().size() && getBytes$okio().getByte(iD) == 92) {
            iD++;
        }
        int size = getBytes$okio().size();
        int i10 = iD;
        while (iD < size) {
            if (getBytes$okio().getByte(iD) == 47 || getBytes$okio().getByte(iD) == 92) {
                arrayList.add(getBytes$okio().substring(i10, iD));
                i10 = iD + 1;
            }
            iD++;
        }
        if (i10 < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i10, getBytes$okio().size()));
        }
        ArrayList arrayList2 = new ArrayList(g0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    @NotNull
    public final List<ByteString> getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iD = okio.internal.d.d(this);
        if (iD == -1) {
            iD = 0;
        } else if (iD < getBytes$okio().size() && getBytes$okio().getByte(iD) == 92) {
            iD++;
        }
        int size = getBytes$okio().size();
        int i10 = iD;
        while (iD < size) {
            if (getBytes$okio().getByte(iD) == 47 || getBytes$okio().getByte(iD) == 92) {
                arrayList.add(getBytes$okio().substring(i10, iD));
                i10 = iD + 1;
            }
            iD++;
        }
        if (i10 < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i10, getBytes$okio().size()));
        }
        return arrayList;
    }

    public int hashCode() {
        return getBytes$okio().hashCode();
    }

    public final boolean isAbsolute() {
        return okio.internal.d.d(this) != -1;
    }

    public final boolean isRelative() {
        return okio.internal.d.d(this) == -1;
    }

    public final boolean isRoot() {
        return okio.internal.d.d(this) == getBytes$okio().size();
    }

    @NotNull
    public final String name() {
        return nameBytes().utf8();
    }

    @NotNull
    public final ByteString nameBytes() {
        int iA = okio.internal.d.a(this);
        return iA != -1 ? ByteString.substring$default(getBytes$okio(), iA + 1, 0, 2, null) : (volumeLetter() == null || getBytes$okio().size() != 2) ? getBytes$okio() : ByteString.EMPTY;
    }

    @NotNull
    public final f normalized() {
        return Companion.get(toString(), true);
    }

    public final f parent() {
        if (Intrinsics.areEqual(getBytes$okio(), okio.internal.d.f34289d) || Intrinsics.areEqual(getBytes$okio(), okio.internal.d.f34286a) || Intrinsics.areEqual(getBytes$okio(), okio.internal.d.f34287b) || okio.internal.d.c(this)) {
            return null;
        }
        int iA = okio.internal.d.a(this);
        if (iA == 2 && volumeLetter() != null) {
            if (getBytes$okio().size() == 3) {
                return null;
            }
            return new f(ByteString.substring$default(getBytes$okio(), 0, 3, 1, null));
        }
        if (iA == 1 && getBytes$okio().startsWith(okio.internal.d.f34287b)) {
            return null;
        }
        if (iA != -1 || volumeLetter() == null) {
            return iA == -1 ? new f(okio.internal.d.f34289d) : iA == 0 ? new f(ByteString.substring$default(getBytes$okio(), 0, 1, 1, null)) : new f(ByteString.substring$default(getBytes$okio(), 0, iA, 1, null));
        }
        if (getBytes$okio().size() == 2) {
            return null;
        }
        return new f(ByteString.substring$default(getBytes$okio(), 0, 2, 1, null));
    }

    @NotNull
    public final f relativeTo(@NotNull f other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(getRoot(), other.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<ByteString> segmentsBytes = getSegmentsBytes();
        List<ByteString> segmentsBytes2 = other.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.areEqual(segmentsBytes.get(i10), segmentsBytes2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && getBytes$okio().size() == other.getBytes$okio().size()) {
            return a.get$default(Companion, v8.a.JWT_DELIMITER, false, 1, (Object) null);
        }
        if (segmentsBytes2.subList(i10, segmentsBytes2.size()).indexOf(okio.internal.d.f34290e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(other.getBytes$okio(), okio.internal.d.f34289d)) {
            return this;
        }
        fe.d dVar = new fe.d();
        ByteString byteStringB = okio.internal.d.b(other);
        if (byteStringB == null && (byteStringB = okio.internal.d.b(this)) == null) {
            byteStringB = okio.internal.d.g(DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        for (int i11 = i10; i11 < size; i11++) {
            dVar.write(okio.internal.d.f34290e);
            dVar.write(byteStringB);
        }
        int size2 = segmentsBytes.size();
        while (i10 < size2) {
            dVar.write(segmentsBytes.get(i10));
            dVar.write(byteStringB);
            i10++;
        }
        return okio.internal.d.toPath(dVar, false);
    }

    @NotNull
    public final f resolve(@NotNull f child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, child, false);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @NotNull
    public final Path toNioPath() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @NotNull
    public String toString() {
        return getBytes$okio().utf8();
    }

    public final Character volumeLetter() {
        if (ByteString.indexOf$default(getBytes$okio(), okio.internal.d.f34286a, 0, 2, (Object) null) != -1 || getBytes$okio().size() < 2 || getBytes$okio().getByte(1) != 58) {
            return null;
        }
        char c10 = (char) getBytes$okio().getByte(0);
        if (('a' > c10 || c10 >= '{') && ('A' > c10 || c10 >= '[')) {
            return null;
        }
        return Character.valueOf(c10);
    }

    @NotNull
    public static final f get(@NotNull File file, boolean z10) {
        return Companion.get(file, z10);
    }

    public static /* synthetic */ f resolve$default(f fVar, ByteString byteString, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fVar.resolve(byteString, z10);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull f other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getBytes$okio().compareTo(other.getBytes$okio());
    }

    @NotNull
    public final f resolve(@NotNull f child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, child, z10);
    }

    @NotNull
    public static final f get(@NotNull String str) {
        return Companion.get(str);
    }

    public static /* synthetic */ f resolve$default(f fVar, f fVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fVar.resolve(fVar2, z10);
    }

    @NotNull
    public final f resolve(@NotNull String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, okio.internal.d.toPath(new fe.d().writeUtf8(child), false), false);
    }

    @NotNull
    public static final f get(@NotNull String str, boolean z10) {
        return Companion.get(str, z10);
    }

    @NotNull
    public static final f get(@NotNull Path path) {
        return Companion.get(path);
    }

    @NotNull
    public final f resolve(@NotNull ByteString child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, okio.internal.d.toPath(new fe.d().write(child), false), false);
    }

    @NotNull
    public static final f get(@NotNull Path path, boolean z10) {
        return Companion.get(path, z10);
    }

    @NotNull
    public final f resolve(@NotNull String child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, okio.internal.d.toPath(new fe.d().writeUtf8(child), false), z10);
    }

    @NotNull
    public final f resolve(@NotNull ByteString child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.d.commonResolve(this, okio.internal.d.toPath(new fe.d().write(child), false), z10);
    }
}
