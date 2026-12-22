package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31670c;

    public b(@NotNull c cVar, @NotNull c cVar2, boolean z10) {
        if (cVar == null) {
            a(1);
        }
        if (cVar2 == null) {
            a(2);
        }
        this.f31668a = cVar;
        this.f31669b = cVar2;
        this.f31670c = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r10) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.name.b.a(int):void");
    }

    @NotNull
    public static b fromString(@NotNull String str) {
        if (str == null) {
            a(11);
        }
        return fromString(str, false);
    }

    @NotNull
    public static b topLevel(@NotNull c cVar) {
        if (cVar == null) {
            a(0);
        }
        return new b(cVar.parent(), cVar.shortName());
    }

    @NotNull
    public c asSingleFqName() {
        if (this.f31668a.isRoot()) {
            c cVar = this.f31669b;
            if (cVar == null) {
                a(9);
            }
            return cVar;
        }
        return new c(this.f31668a.asString() + v8.a.JWT_DELIMITER + this.f31669b.asString());
    }

    @NotNull
    public String asString() {
        if (this.f31668a.isRoot()) {
            String strAsString = this.f31669b.asString();
            if (strAsString == null) {
                a(13);
            }
            return strAsString;
        }
        String str = this.f31668a.asString().replace(he.e.EXTENSION_SEPARATOR, '/') + "/" + this.f31669b.asString();
        if (str == null) {
            a(14);
        }
        return str;
    }

    @NotNull
    public b createNestedClassId(@NotNull f fVar) {
        if (fVar == null) {
            a(8);
        }
        return new b(getPackageFqName(), this.f31669b.child(fVar), this.f31670c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f31668a.equals(bVar.f31668a) && this.f31669b.equals(bVar.f31669b) && this.f31670c == bVar.f31670c) {
                return true;
            }
        }
        return false;
    }

    public b getOuterClassId() {
        c cVarParent = this.f31669b.parent();
        if (cVarParent.isRoot()) {
            return null;
        }
        return new b(getPackageFqName(), cVarParent, this.f31670c);
    }

    @NotNull
    public c getPackageFqName() {
        c cVar = this.f31668a;
        if (cVar == null) {
            a(5);
        }
        return cVar;
    }

    @NotNull
    public c getRelativeClassName() {
        c cVar = this.f31669b;
        if (cVar == null) {
            a(6);
        }
        return cVar;
    }

    @NotNull
    public f getShortClassName() {
        f fVarShortName = this.f31669b.shortName();
        if (fVarShortName == null) {
            a(7);
        }
        return fVarShortName;
    }

    public int hashCode() {
        return (((this.f31668a.hashCode() * 31) + this.f31669b.hashCode()) * 31) + Boolean.valueOf(this.f31670c).hashCode();
    }

    public boolean isLocal() {
        return this.f31670c;
    }

    public boolean isNestedClass() {
        return !this.f31669b.parent().isRoot();
    }

    public String toString() {
        if (!this.f31668a.isRoot()) {
            return asString();
        }
        return "/" + asString();
    }

    @NotNull
    public static b fromString(@NotNull String str, boolean z10) {
        String str2;
        if (str == null) {
            a(12);
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            str2 = "";
        } else {
            String strReplace = str.substring(0, iLastIndexOf).replace('/', he.e.EXTENSION_SEPARATOR);
            str = str.substring(iLastIndexOf + 1);
            str2 = strReplace;
        }
        return new b(new c(str2), new c(str), z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c cVar, @NotNull f fVar) {
        this(cVar, c.topLevel(fVar), false);
        if (cVar == null) {
            a(3);
        }
        if (fVar == null) {
            a(4);
        }
    }
}
