package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class r0 {
    public static j0 a(j0 j0Var) {
        return d(j0Var, 128);
    }

    public static j0 b(j0 j0Var, int i10, int i11) {
        if (j0Var.hasTag(i10, i11)) {
            return j0Var;
        }
        throw new IllegalStateException("Expected " + getTagText(i10, i11) + " tag but found " + getTagText(j0Var));
    }

    public static k0 c(k0 k0Var, int i10, int i11) {
        if (k0Var.hasTag(i10, i11)) {
            return k0Var;
        }
        throw new IllegalStateException("Expected " + getTagText(i10, i11) + " tag but found " + getTagText(k0Var));
    }

    public static j0 d(j0 j0Var, int i10) {
        if (j0Var.hasTagClass(i10)) {
            return j0Var;
        }
        throw new IllegalStateException("Expected " + getTagClassText(i10) + " tag but found " + getTagClassText(j0Var));
    }

    public static k0 e(k0 k0Var, int i10) {
        if (k0Var.hasTagClass(i10)) {
            return k0Var;
        }
        throw new IllegalStateException("Expected " + getTagClassText(i10) + " tag but found " + getTagClassText(k0Var));
    }

    public static y getBaseUniversal(j0 j0Var, int i10, int i11, boolean z10, int i12) {
        return b(j0Var, i10, i11).getBaseUniversal(z10, i12);
    }

    public static y getContextBaseUniversal(j0 j0Var, int i10, boolean z10, int i11) {
        return getBaseUniversal(j0Var, 128, i10, z10, i11);
    }

    public static s getExplicitBaseObject(j0 j0Var, int i10, int i11) {
        return b(j0Var, i10, i11).getExplicitBaseObject();
    }

    public static j0 getExplicitBaseTagged(j0 j0Var, int i10) {
        return d(j0Var, i10).getExplicitBaseTagged();
    }

    public static s getExplicitContextBaseObject(j0 j0Var, int i10) {
        return getExplicitBaseObject(j0Var, 128, i10);
    }

    public static j0 getExplicitContextBaseTagged(j0 j0Var) {
        return getExplicitBaseTagged(j0Var, 128);
    }

    public static j0 getImplicitBaseTagged(j0 j0Var, int i10, int i11, int i12, int i13) {
        return b(j0Var, i10, i11).getImplicitBaseTagged(i12, i13);
    }

    public static j0 getImplicitContextBaseTagged(j0 j0Var, int i10, int i11, int i12) {
        return getImplicitBaseTagged(j0Var, 128, i10, i11, i12);
    }

    public static String getTagClassText(int i10) {
        return i10 != 64 ? i10 != 128 ? i10 != 192 ? "UNIVERSAL" : "PRIVATE" : "CONTEXT" : "APPLICATION";
    }

    public static String getTagText(int i10, int i11) {
        StringBuilder sb2;
        String str;
        if (i10 == 64) {
            sb2 = new StringBuilder();
            str = "[APPLICATION ";
        } else if (i10 == 128) {
            sb2 = new StringBuilder();
            str = "[CONTEXT ";
        } else if (i10 != 192) {
            sb2 = new StringBuilder();
            str = "[UNIVERSAL ";
        } else {
            sb2 = new StringBuilder();
            str = "[PRIVATE ";
        }
        sb2.append(str);
        sb2.append(i11);
        sb2.append("]");
        return sb2.toString();
    }

    public static f parseBaseUniversal(k0 k0Var, int i10, int i11, boolean z10, int i12) throws IOException {
        return c(k0Var, i10, i11).parseBaseUniversal(z10, i12);
    }

    public static f parseContextBaseUniversal(k0 k0Var, int i10, boolean z10, int i11) throws IOException {
        return parseBaseUniversal(k0Var, 128, i10, z10, i11);
    }

    public static f parseExplicitBaseObject(k0 k0Var, int i10, int i11) throws IOException {
        return c(k0Var, i10, i11).parseExplicitBaseObject();
    }

    public static k0 parseExplicitBaseTagged(k0 k0Var, int i10) throws IOException {
        return e(k0Var, i10).parseExplicitBaseTagged();
    }

    public static f parseExplicitContextBaseObject(k0 k0Var, int i10) throws IOException {
        return parseExplicitBaseObject(k0Var, 128, i10);
    }

    public static k0 parseExplicitContextBaseTagged(k0 k0Var) throws IOException {
        return parseExplicitBaseTagged(k0Var, 128);
    }

    public static k0 parseImplicitBaseTagged(k0 k0Var, int i10, int i11, int i12, int i13) throws IOException {
        return c(k0Var, i10, i11).parseImplicitBaseTagged(i12, i13);
    }

    public static k0 parseImplicitContextBaseTagged(k0 k0Var, int i10, int i11, int i12) throws IOException {
        return parseImplicitBaseTagged(k0Var, 128, i10, i11, i12);
    }

    public static y tryGetBaseUniversal(j0 j0Var, int i10, int i11, boolean z10, int i12) {
        if (j0Var.hasTag(i10, i11)) {
            return j0Var.getBaseUniversal(z10, i12);
        }
        return null;
    }

    public static y tryGetContextBaseUniversal(j0 j0Var, int i10, boolean z10, int i11) {
        return tryGetBaseUniversal(j0Var, 128, i10, z10, i11);
    }

    public static s tryGetExplicitBaseObject(j0 j0Var, int i10, int i11) {
        if (j0Var.hasTag(i10, i11)) {
            return j0Var.getExplicitBaseObject();
        }
        return null;
    }

    public static j0 tryGetExplicitBaseTagged(j0 j0Var, int i10) {
        if (j0Var.hasTagClass(i10)) {
            return j0Var.getExplicitBaseTagged();
        }
        return null;
    }

    public static s tryGetExplicitContextBaseObject(j0 j0Var, int i10) {
        return tryGetExplicitBaseObject(j0Var, 128, i10);
    }

    public static j0 tryGetExplicitContextBaseTagged(j0 j0Var) {
        return tryGetExplicitBaseTagged(j0Var, 128);
    }

    public static j0 tryGetImplicitBaseTagged(j0 j0Var, int i10, int i11, int i12, int i13) {
        if (j0Var.hasTag(i10, i11)) {
            return j0Var.getImplicitBaseTagged(i12, i13);
        }
        return null;
    }

    public static j0 tryGetImplicitContextBaseTagged(j0 j0Var, int i10, int i11, int i12) {
        return tryGetImplicitBaseTagged(j0Var, 128, i10, i11, i12);
    }

    public static f tryParseBaseUniversal(k0 k0Var, int i10, int i11, boolean z10, int i12) throws IOException {
        if (k0Var.hasTag(i10, i11)) {
            return k0Var.parseBaseUniversal(z10, i12);
        }
        return null;
    }

    public static f tryParseContextBaseUniversal(k0 k0Var, int i10, boolean z10, int i11) throws IOException {
        return tryParseBaseUniversal(k0Var, 128, i10, z10, i11);
    }

    public static f tryParseExplicitBaseObject(k0 k0Var, int i10, int i11) throws IOException {
        if (k0Var.hasTag(i10, i11)) {
            return k0Var.parseExplicitBaseObject();
        }
        return null;
    }

    public static k0 tryParseExplicitBaseTagged(k0 k0Var, int i10) throws IOException {
        if (k0Var.hasTagClass(i10)) {
            return k0Var.parseExplicitBaseTagged();
        }
        return null;
    }

    public static f tryParseExplicitContextBaseObject(k0 k0Var, int i10) throws IOException {
        return tryParseExplicitBaseObject(k0Var, 128, i10);
    }

    public static k0 tryParseExplicitContextBaseTagged(k0 k0Var) throws IOException {
        return tryParseExplicitBaseTagged(k0Var, 128);
    }

    public static k0 tryParseImplicitBaseTagged(k0 k0Var, int i10, int i11, int i12, int i13) throws IOException {
        if (k0Var.hasTag(i10, i11)) {
            return k0Var.parseImplicitBaseTagged(i12, i13);
        }
        return null;
    }

    public static k0 tryParseImplicitContextBaseTagged(k0 k0Var, int i10, int i11, int i12) throws IOException {
        return tryParseImplicitBaseTagged(k0Var, 128, i10, i11, i12);
    }

    public static j0 getExplicitBaseTagged(j0 j0Var, int i10, int i11) {
        return b(j0Var, i10, i11).getExplicitBaseTagged();
    }

    public static j0 getExplicitContextBaseTagged(j0 j0Var, int i10) {
        return getExplicitBaseTagged(j0Var, 128, i10);
    }

    public static String getTagClassText(j0 j0Var) {
        return getTagClassText(j0Var.getTagClass());
    }

    public static String getTagText(j0 j0Var) {
        return getTagText(j0Var.getTagClass(), j0Var.getTagNo());
    }

    public static k0 parseExplicitBaseTagged(k0 k0Var, int i10, int i11) throws IOException {
        return c(k0Var, i10, i11).parseExplicitBaseTagged();
    }

    public static k0 parseExplicitContextBaseTagged(k0 k0Var, int i10) throws IOException {
        return parseExplicitBaseTagged(k0Var, 128, i10);
    }

    public static j0 tryGetExplicitBaseTagged(j0 j0Var, int i10, int i11) {
        if (j0Var.hasTag(i10, i11)) {
            return j0Var.getExplicitBaseTagged();
        }
        return null;
    }

    public static j0 tryGetExplicitContextBaseTagged(j0 j0Var, int i10) {
        return tryGetExplicitBaseTagged(j0Var, 128, i10);
    }

    public static k0 tryParseExplicitBaseTagged(k0 k0Var, int i10, int i11) throws IOException {
        if (k0Var.hasTag(i10, i11)) {
            return k0Var.parseExplicitBaseTagged();
        }
        return null;
    }

    public static k0 tryParseExplicitContextBaseTagged(k0 k0Var, int i10) throws IOException {
        return tryParseExplicitBaseTagged(k0Var, 128, i10);
    }

    public static String getTagClassText(k0 k0Var) {
        return getTagClassText(k0Var.getTagClass());
    }

    public static String getTagText(k0 k0Var) {
        return getTagText(k0Var.getTagClass(), k0Var.getTagNo());
    }
}
