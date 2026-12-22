package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CLParser {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f11207d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11209b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11210c;

    public enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11211a;

        static {
            int[] iArr = new int[TYPE.values().length];
            f11211a = iArr;
            try {
                iArr[TYPE.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11211a[TYPE.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11211a[TYPE.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11211a[TYPE.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11211a[TYPE.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11211a[TYPE.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public CLParser(String str) {
        this.f11208a = str;
    }

    public static f parse(String str) throws CLParsingException {
        return new CLParser(str).parse();
    }

    public final c a(c cVar, int i10, TYPE type, boolean z10, char[] cArr) {
        c cVarAllocate;
        if (f11207d) {
            System.out.println("CREATE " + type + " at " + cArr[i10]);
        }
        switch (a.f11211a[type.ordinal()]) {
            case 1:
                cVarAllocate = f.allocate(cArr);
                i10++;
                break;
            case 2:
                cVarAllocate = androidx.constraintlayout.core.parser.a.allocate(cArr);
                i10++;
                break;
            case 3:
                cVarAllocate = g.allocate(cArr);
                break;
            case 4:
                cVarAllocate = e.allocate(cArr);
                break;
            case 5:
                cVarAllocate = d.allocate(cArr);
                break;
            case 6:
                cVarAllocate = CLToken.allocate(cArr);
                break;
            default:
                cVarAllocate = null;
                break;
        }
        if (cVarAllocate == null) {
            return null;
        }
        cVarAllocate.setLine(this.f11210c);
        if (z10) {
            cVarAllocate.setStart(i10);
        }
        if (cVar instanceof b) {
            cVarAllocate.setContainer((b) cVar);
        }
        return cVarAllocate;
    }

    public final c b(int i10, char c10, c cVar, char[] cArr) throws CLParsingException {
        if (c10 != '\t' && c10 != '\n' && c10 != '\r' && c10 != ' ') {
            if (c10 == '\"' || c10 == '\'') {
                return cVar instanceof f ? a(cVar, i10, TYPE.KEY, true, cArr) : a(cVar, i10, TYPE.STRING, true, cArr);
            }
            if (c10 == '[') {
                return a(cVar, i10, TYPE.ARRAY, true, cArr);
            }
            if (c10 != ']') {
                if (c10 == '{') {
                    return a(cVar, i10, TYPE.OBJECT, true, cArr);
                }
                if (c10 != '}') {
                    switch (c10) {
                        case '+':
                        case '-':
                        case '.':
                        case '0':
                        case ConstraintLayout.b.a.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        case '2':
                        case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG /* 51 */:
                        case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                        case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                        case ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE /* 54 */:
                        case ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                        case '8':
                        case '9':
                            return a(cVar, i10, TYPE.NUMBER, true, cArr);
                        case ',':
                        case ':':
                            break;
                        case '/':
                            int i11 = i10 + 1;
                            if (i11 >= cArr.length || cArr[i11] != '/') {
                                return cVar;
                            }
                            this.f11209b = true;
                            return cVar;
                        default:
                            if (!(cVar instanceof b) || (cVar instanceof f)) {
                                return a(cVar, i10, TYPE.KEY, true, cArr);
                            }
                            c cVarA = a(cVar, i10, TYPE.TOKEN, true, cArr);
                            CLToken cLToken = (CLToken) cVarA;
                            if (cLToken.validate(c10, i10)) {
                                return cVarA;
                            }
                            throw new CLParsingException("incorrect token <" + c10 + "> at line " + this.f11210c, cLToken);
                    }
                }
            }
            cVar.setEnd(i10 - 1);
            c container = cVar.getContainer();
            container.setEnd(i10);
            return container;
        }
        return cVar;
    }

    public f parse() throws CLParsingException {
        int i10;
        char[] charArray = this.f11208a.toCharArray();
        int length = charArray.length;
        int i11 = 1;
        this.f11210c = 1;
        boolean z10 = false;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i12 = -1;
                break;
            }
            char c10 = charArray[i12];
            if (c10 == '{') {
                break;
            }
            if (c10 == '\n') {
                this.f11210c++;
            }
            i12++;
        }
        if (i12 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        f fVarAllocate = f.allocate(charArray);
        fVarAllocate.setLine(this.f11210c);
        fVarAllocate.setStart(i12);
        int i13 = i12 + 1;
        c container = fVarAllocate;
        while (i13 < length) {
            char c11 = charArray[i13];
            if (c11 == '\n') {
                this.f11210c += i11;
            }
            if (this.f11209b) {
                if (c11 == '\n') {
                    this.f11209b = z10;
                } else {
                    i10 = i11;
                    i13++;
                    i11 = i10;
                    z10 = false;
                }
            }
            if (container == null) {
                break;
            }
            if (container.isDone()) {
                container = b(i13, c11, container, charArray);
            } else if (container instanceof f) {
                if (c11 == '}') {
                    container.setEnd(i13 - 1);
                } else {
                    container = b(i13, c11, container, charArray);
                }
            } else if (!(container instanceof androidx.constraintlayout.core.parser.a)) {
                boolean z11 = container instanceof g;
                if (z11) {
                    long j10 = container.start;
                    if (charArray[(int) j10] == c11) {
                        container.setStart(j10 + 1);
                        container.setEnd(i13 - 1);
                    }
                } else {
                    if (container instanceof CLToken) {
                        CLToken cLToken = (CLToken) container;
                        i10 = i11;
                        if (!cLToken.validate(c11, i13)) {
                            throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.f11210c, cLToken);
                        }
                    } else {
                        i10 = i11;
                    }
                    if ((container instanceof d) || z11) {
                        long j11 = container.start;
                        char c12 = charArray[(int) j11];
                        if ((c12 == '\'' || c12 == '\"') && c12 == c11) {
                            container.setStart(j11 + 1);
                            container.setEnd(i13 - 1);
                        }
                    }
                    if (!container.isDone() && (c11 == '}' || c11 == ']' || c11 == ',' || c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\n' || c11 == ':')) {
                        long j12 = i13 - 1;
                        container.setEnd(j12);
                        if (c11 == '}' || c11 == ']') {
                            container = container.getContainer();
                            container.setEnd(j12);
                            if (container instanceof d) {
                                container = container.getContainer();
                                container.setEnd(j12);
                            }
                        }
                    }
                    if (!container.isDone() && (!(container instanceof d) || ((d) container).f11218c.size() > 0)) {
                        container = container.getContainer();
                    }
                    i13++;
                    i11 = i10;
                    z10 = false;
                }
            } else if (c11 == ']') {
                container.setEnd(i13 - 1);
            } else {
                container = b(i13, c11, container, charArray);
            }
            i10 = i11;
            if (!container.isDone()) {
            }
            i13++;
            i11 = i10;
            z10 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof g) {
                container.setStart(((int) container.start) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (f11207d) {
            System.out.println("Root: " + fVarAllocate.toJSON());
        }
        return fVarAllocate;
    }
}
