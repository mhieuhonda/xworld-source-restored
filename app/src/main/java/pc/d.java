package pc;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.reflect.jvm.internal.impl.name.c f37503b;

    public d(String str) {
        if (str == null) {
            a(5);
        }
        this.f37502a = str;
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i10 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i10 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static d byClassId(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar) {
        if (bVar == null) {
            a(1);
        }
        kotlin.reflect.jvm.internal.impl.name.c packageFqName = bVar.getPackageFqName();
        String strReplace = bVar.getRelativeClassName().asString().replace(he.e.EXTENSION_SEPARATOR, '$');
        if (packageFqName.isRoot()) {
            return new d(strReplace);
        }
        return new d(packageFqName.asString().replace(he.e.EXTENSION_SEPARATOR, '/') + "/" + strReplace);
    }

    @NotNull
    public static d byFqNameWithoutInnerClasses(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar == null) {
            a(2);
        }
        d dVar = new d(cVar.asString().replace(he.e.EXTENSION_SEPARATOR, '/'));
        dVar.f37503b = cVar;
        return dVar;
    }

    @NotNull
    public static d byInternalName(@NotNull String str) {
        if (str == null) {
            a(0);
        }
        return new d(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f37502a.equals(((d) obj).f37502a);
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.c getFqNameForTopLevelClassMaybeWithDollars() {
        return new kotlin.reflect.jvm.internal.impl.name.c(this.f37502a.replace('/', he.e.EXTENSION_SEPARATOR));
    }

    @NotNull
    public String getInternalName() {
        String str = this.f37502a;
        if (str == null) {
            a(8);
        }
        return str;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.c getPackageFqName() {
        int iLastIndexOf = this.f37502a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new kotlin.reflect.jvm.internal.impl.name.c(this.f37502a.substring(0, iLastIndexOf).replace('/', he.e.EXTENSION_SEPARATOR));
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.name.c.ROOT;
        if (cVar == null) {
            a(7);
        }
        return cVar;
    }

    public int hashCode() {
        return this.f37502a.hashCode();
    }

    public String toString() {
        return this.f37502a;
    }
}
