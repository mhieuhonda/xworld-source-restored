package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final c ROOT = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f31671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f31672b;

    public c(@NotNull String str) {
        if (str == null) {
            a(1);
        }
        this.f31671a = new d(str, this);
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            case 8:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public static c topLevel(@NotNull f fVar) {
        if (fVar == null) {
            a(13);
        }
        return new c(d.topLevel(fVar));
    }

    @NotNull
    public String asString() {
        String strAsString = this.f31671a.asString();
        if (strAsString == null) {
            a(4);
        }
        return strAsString;
    }

    @NotNull
    public c child(@NotNull f fVar) {
        if (fVar == null) {
            a(8);
        }
        return new c(this.f31671a.child(fVar), this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f31671a.equals(((c) obj).f31671a);
    }

    public int hashCode() {
        return this.f31671a.hashCode();
    }

    public boolean isRoot() {
        return this.f31671a.isRoot();
    }

    @NotNull
    public c parent() {
        c cVar = this.f31672b;
        if (cVar != null) {
            if (cVar == null) {
                a(6);
            }
            return cVar;
        }
        if (isRoot()) {
            throw new IllegalStateException("root");
        }
        c cVar2 = new c(this.f31671a.parent());
        this.f31672b = cVar2;
        return cVar2;
    }

    @NotNull
    public List<f> pathSegments() {
        List<f> listPathSegments = this.f31671a.pathSegments();
        if (listPathSegments == null) {
            a(11);
        }
        return listPathSegments;
    }

    @NotNull
    public f shortName() {
        f fVarShortName = this.f31671a.shortName();
        if (fVarShortName == null) {
            a(9);
        }
        return fVarShortName;
    }

    @NotNull
    public f shortNameOrSpecial() {
        f fVarShortNameOrSpecial = this.f31671a.shortNameOrSpecial();
        if (fVarShortNameOrSpecial == null) {
            a(10);
        }
        return fVarShortNameOrSpecial;
    }

    public boolean startsWith(@NotNull f fVar) {
        if (fVar == null) {
            a(12);
        }
        return this.f31671a.startsWith(fVar);
    }

    public String toString() {
        return this.f31671a.toString();
    }

    @NotNull
    public d toUnsafe() {
        d dVar = this.f31671a;
        if (dVar == null) {
            a(5);
        }
        return dVar;
    }

    public c(@NotNull d dVar) {
        if (dVar == null) {
            a(2);
        }
        this.f31671a = dVar;
    }

    public c(d dVar, c cVar) {
        if (dVar == null) {
            a(3);
        }
        this.f31671a = dVar;
        this.f31672b = cVar;
    }
}
