package kotlin.reflect.jvm.internal.impl.name;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f31673e = f.special("<root>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f31674f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Function1 f31675g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f31677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient d f31678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient f f31679d;

    public static class a implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public f invoke(String str) {
            return f.guessByFirstCharacter(str);
        }
    }

    public d(String str, c cVar) {
        if (str == null) {
            a(0);
        }
        if (cVar == null) {
            a(1);
        }
        this.f31676a = str;
        this.f31677b = cVar;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i11 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public static d topLevel(@NotNull f fVar) {
        if (fVar == null) {
            a(16);
        }
        return new d(fVar.asString(), c.ROOT.toUnsafe(), fVar);
    }

    @NotNull
    public String asString() {
        String str = this.f31676a;
        if (str == null) {
            a(4);
        }
        return str;
    }

    public final void b() {
        int iLastIndexOf = this.f31676a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f31679d = f.guessByFirstCharacter(this.f31676a.substring(iLastIndexOf + 1));
            this.f31678c = new d(this.f31676a.substring(0, iLastIndexOf));
        } else {
            this.f31679d = f.guessByFirstCharacter(this.f31676a);
            this.f31678c = c.ROOT.toUnsafe();
        }
    }

    @NotNull
    public d child(@NotNull f fVar) {
        String strAsString;
        if (fVar == null) {
            a(9);
        }
        if (isRoot()) {
            strAsString = fVar.asString();
        } else {
            strAsString = this.f31676a + v8.a.JWT_DELIMITER + fVar.asString();
        }
        return new d(strAsString, this, fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f31676a.equals(((d) obj).f31676a);
    }

    public int hashCode() {
        return this.f31676a.hashCode();
    }

    public boolean isRoot() {
        return this.f31676a.isEmpty();
    }

    public boolean isSafe() {
        return this.f31677b != null || asString().indexOf(60) < 0;
    }

    @NotNull
    public d parent() {
        d dVar = this.f31678c;
        if (dVar != null) {
            if (dVar == null) {
                a(7);
            }
            return dVar;
        }
        if (isRoot()) {
            throw new IllegalStateException("root");
        }
        b();
        d dVar2 = this.f31678c;
        if (dVar2 == null) {
            a(8);
        }
        return dVar2;
    }

    @NotNull
    public List<f> pathSegments() {
        List<f> map = isRoot() ? Collections.EMPTY_LIST : z.map(f31674f.split(this.f31676a), f31675g);
        if (map == null) {
            a(14);
        }
        return map;
    }

    @NotNull
    public f shortName() {
        f fVar = this.f31679d;
        if (fVar != null) {
            if (fVar == null) {
                a(10);
            }
            return fVar;
        }
        if (isRoot()) {
            throw new IllegalStateException("root");
        }
        b();
        f fVar2 = this.f31679d;
        if (fVar2 == null) {
            a(11);
        }
        return fVar2;
    }

    @NotNull
    public f shortNameOrSpecial() {
        if (isRoot()) {
            f fVar = f31673e;
            if (fVar == null) {
                a(12);
            }
            return fVar;
        }
        f fVarShortName = shortName();
        if (fVarShortName == null) {
            a(13);
        }
        return fVarShortName;
    }

    public boolean startsWith(@NotNull f fVar) {
        if (fVar == null) {
            a(15);
        }
        if (isRoot()) {
            return false;
        }
        int iIndexOf = this.f31676a.indexOf(46);
        String strAsString = fVar.asString();
        String str = this.f31676a;
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strAsString.length());
        }
        return str.regionMatches(0, strAsString, 0, iIndexOf);
    }

    @NotNull
    public c toSafe() {
        c cVar = this.f31677b;
        if (cVar != null) {
            if (cVar == null) {
                a(5);
            }
            return cVar;
        }
        c cVar2 = new c(this);
        this.f31677b = cVar2;
        return cVar2;
    }

    @NotNull
    public String toString() {
        String strAsString = isRoot() ? f31673e.asString() : this.f31676a;
        if (strAsString == null) {
            a(17);
        }
        return strAsString;
    }

    public d(@NotNull String str) {
        if (str == null) {
            a(2);
        }
        this.f31676a = str;
    }

    public d(String str, d dVar, f fVar) {
        if (str == null) {
            a(3);
        }
        this.f31676a = str;
        this.f31678c = dVar;
        this.f31679d = fVar;
    }
}
