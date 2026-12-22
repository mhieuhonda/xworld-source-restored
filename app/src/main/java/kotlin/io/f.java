package kotlin.io;

import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001f\u001b\u001dBm\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\b\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\u0017J!\u0010\n\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u0017J'\u0010\r\u001a\u00020\u00002\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\r\u0010\u0018J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lkotlin/io/f;", "Lkotlin/sequences/Sequence;", "Ljava/io/File;", TJAdUnitConstants.String.VIDEO_START, "Lkotlin/io/FileWalkDirection;", "direction", "Lkotlin/Function1;", "", "onEnter", "", "onLeave", "Lkotlin/Function2;", "Ljava/io/IOException;", "onFail", "", "maxDepth", "<init>", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)V", "", "iterator", "()Ljava/util/Iterator;", "function", "(Lkotlin/jvm/functions/Function1;)Lkotlin/io/f;", "(Lkotlin/jvm/functions/Function2;)Lkotlin/io/f;", "depth", "(I)Lkotlin/io/f;", "a", "Ljava/io/File;", "b", "Lkotlin/io/FileWalkDirection;", "c", "Lkotlin/jvm/functions/Function1;", "d", "e", "Lkotlin/jvm/functions/Function2;", "f", "I", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements Sequence<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final File start;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final FileWalkDirection direction;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Function1 onEnter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Function1 onLeave;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Function2 onFail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final int maxDepth;

    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull File rootDir) {
            super(rootDir);
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    public final class b extends kotlin.collections.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque f30408c;

        public final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f30410b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f30411c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f30412d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f30413e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ b f30414f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f30414f = bVar;
            }

            @Override // kotlin.io.f.c
            public File step() {
                if (!this.f30413e && this.f30411c == null) {
                    Function1 function1 = f.this.onEnter;
                    if (function1 != null && !((Boolean) function1.invoke(getRoot())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = getRoot().listFiles();
                    this.f30411c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = f.this.onFail;
                        if (function2 != null) {
                            function2.invoke(getRoot(), new AccessDeniedException(getRoot(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f30413e = true;
                    }
                }
                File[] fileArr = this.f30411c;
                if (fileArr != null) {
                    int i10 = this.f30412d;
                    Intrinsics.checkNotNull(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f30411c;
                        Intrinsics.checkNotNull(fileArr2);
                        int i11 = this.f30412d;
                        this.f30412d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f30410b) {
                    this.f30410b = true;
                    return getRoot();
                }
                Function1 function12 = f.this.onLeave;
                if (function12 != null) {
                    function12.invoke(getRoot());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: kotlin.io.f$b$b, reason: collision with other inner class name */
        public final class C0415b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f30415b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ b f30416c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0415b(@NotNull b bVar, File rootFile) {
                super(rootFile);
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                this.f30416c = bVar;
            }

            @Override // kotlin.io.f.c
            public File step() {
                if (this.f30415b) {
                    return null;
                }
                this.f30415b = true;
                return getRoot();
            }
        }

        public final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f30417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f30418c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f30419d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f30420e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f30420e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // kotlin.io.f.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File step() {
                /*
                    r9 = this;
                    boolean r0 = r9.f30417b
                    r1 = 0
                    if (r0 != 0) goto L28
                    kotlin.io.f$b r0 = r9.f30420e
                    kotlin.io.f r0 = kotlin.io.f.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.f.access$getOnEnter$p(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.getRoot()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f30417b = r0
                    java.io.File r0 = r9.getRoot()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f30418c
                    if (r0 == 0) goto L47
                    int r2 = r9.f30419d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    kotlin.io.f$b r0 = r9.f30420e
                    kotlin.io.f r0 = kotlin.io.f.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.f.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.getRoot()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f30418c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.getRoot()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f30418c = r0
                    if (r0 != 0) goto L76
                    kotlin.io.f$b r0 = r9.f30420e
                    kotlin.io.f r0 = kotlin.io.f.this
                    kotlin.jvm.functions.Function2 r0 = kotlin.io.f.access$getOnFail$p(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.getRoot()
                    kotlin.io.AccessDeniedException r3 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r9.getRoot()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f30418c
                    if (r0 == 0) goto L80
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    kotlin.io.f$b r0 = r9.f30420e
                    kotlin.io.f r0 = kotlin.io.f.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.f.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.getRoot()
                    r0.invoke(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f30418c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r1 = r9.f30419d
                    int r2 = r1 + 1
                    r9.f30419d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.f.b.c.step():java.io.File");
            }
        }

        public static final /* synthetic */ class d {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f30408c = arrayDeque;
            if (f.this.start.isDirectory()) {
                arrayDeque.push(b(f.this.start));
            } else if (f.this.start.isFile()) {
                arrayDeque.push(new C0415b(this, f.this.start));
            } else {
                done();
            }
        }

        public final a b(File file) {
            int i10 = d.$EnumSwitchMapping$0[f.this.direction.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        public final File c() {
            File fileStep;
            while (true) {
                c cVar = (c) this.f30408c.peek();
                if (cVar == null) {
                    return null;
                }
                fileStep = cVar.step();
                if (fileStep == null) {
                    this.f30408c.pop();
                } else {
                    if (Intrinsics.areEqual(fileStep, cVar.getRoot()) || !fileStep.isDirectory() || this.f30408c.size() >= f.this.maxDepth) {
                        break;
                    }
                    this.f30408c.push(b(fileStep));
                }
            }
            return fileStep;
        }

        @Override // kotlin.collections.c
        public void computeNext() {
            File fileC = c();
            if (fileC != null) {
                setNext(fileC);
            } else {
                done();
            }
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f30421a;

        public c(@NotNull File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.f30421a = root;
        }

        @NotNull
        public final File getRoot() {
            return this.f30421a;
        }

        public abstract File step();
    }

    public f(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function12, Function2 function2, int i10) {
        this.start = file;
        this.direction = fileWalkDirection;
        this.onEnter = function1;
        this.onLeave = function12;
        this.onFail = function2;
        this.maxDepth = i10;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<File> iterator() {
        return new b();
    }

    @NotNull
    public final f maxDepth(int depth) {
        if (depth > 0) {
            return new f(this.start, this.direction, this.onEnter, this.onLeave, this.onFail, depth);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + depth + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public final f onEnter(@NotNull Function1<? super File, Boolean> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new f(this.start, this.direction, function, this.onLeave, this.onFail, this.maxDepth);
    }

    @NotNull
    public final f onFail(@NotNull Function2<? super File, ? super IOException, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new f(this.start, this.direction, this.onEnter, this.onLeave, function, this.maxDepth);
    }

    @NotNull
    public final f onLeave(@NotNull Function1<? super File, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new f(this.start, this.direction, this.onEnter, function, this.onFail, this.maxDepth);
    }

    public /* synthetic */ f(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function12, Function2 function2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, function1, function12, function2, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull File start, @NotNull FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
    }

    public /* synthetic */ f(File file, FileWalkDirection fileWalkDirection, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i10 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection);
    }
}
