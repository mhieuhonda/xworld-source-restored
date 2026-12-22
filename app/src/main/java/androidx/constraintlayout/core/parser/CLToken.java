package androidx.constraintlayout.core.parser;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes3.dex */
public class CLToken extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Type f11213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f11214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char[] f11215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f11216g;

    public enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11217a;

        static {
            int[] iArr = new int[Type.values().length];
            f11217a = iArr;
            try {
                iArr[Type.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11217a[Type.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11217a[Type.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11217a[Type.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public CLToken(char[] cArr) {
        super(cArr);
        this.f11212c = 0;
        this.f11213d = Type.UNKNOWN;
        this.f11214e = "true".toCharArray();
        this.f11215f = TJAdUnitConstants.String.FALSE.toCharArray();
        this.f11216g = kotlinx.serialization.json.internal.b.NULL.toCharArray();
    }

    public static c allocate(char[] cArr) {
        return new CLToken(cArr);
    }

    public boolean getBoolean() throws CLParsingException {
        Type type = this.f11213d;
        if (type == Type.TRUE) {
            return true;
        }
        if (type == Type.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + content() + ">", this);
    }

    public Type getType() {
        return this.f11213d;
    }

    public boolean isNull() throws CLParsingException {
        if (this.f11213d == Type.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + content() + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        addIndent(sb2, i10);
        sb2.append(content());
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        if (!CLParser.f11207d) {
            return content();
        }
        return "<" + content() + ">";
    }

    public boolean validate(char c10, long j10) {
        int i10 = a.f11217a[this.f11213d.ordinal()];
        if (i10 == 1) {
            char[] cArr = this.f11214e;
            int i11 = this.f11212c;
            z = cArr[i11] == c10;
            if (z && i11 + 1 == cArr.length) {
                setEnd(j10);
            }
        } else if (i10 == 2) {
            char[] cArr2 = this.f11215f;
            int i12 = this.f11212c;
            z = cArr2[i12] == c10;
            if (z && i12 + 1 == cArr2.length) {
                setEnd(j10);
            }
        } else if (i10 == 3) {
            char[] cArr3 = this.f11216g;
            int i13 = this.f11212c;
            z = cArr3[i13] == c10;
            if (z && i13 + 1 == cArr3.length) {
                setEnd(j10);
            }
        } else if (i10 == 4) {
            char[] cArr4 = this.f11214e;
            int i14 = this.f11212c;
            if (cArr4[i14] == c10) {
                this.f11213d = Type.TRUE;
            } else if (this.f11215f[i14] == c10) {
                this.f11213d = Type.FALSE;
            } else if (this.f11216g[i14] == c10) {
                this.f11213d = Type.NULL;
            }
            z = true;
        }
        this.f11212c++;
        return z;
    }
}
