package kotlin.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f32521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f32522e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f32524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f32525c;

    public static final class a {

        @NotNull
        public static final C0464a Companion = new C0464a(null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f32526j = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f32529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f32530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f32531e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f32532f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f32533g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f32534h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f32535i;

        /* JADX INFO: renamed from: kotlin.text.f$a$a, reason: collision with other inner class name */
        public static final class C0464a {
            public /* synthetic */ C0464a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a getDefault$kotlin_stdlib() {
                return a.f32526j;
            }

            public C0464a() {
            }
        }

        public a(int i10, int i11, @NotNull String groupSeparator, @NotNull String byteSeparator, @NotNull String bytePrefix, @NotNull String byteSuffix) {
            Intrinsics.checkNotNullParameter(groupSeparator, "groupSeparator");
            Intrinsics.checkNotNullParameter(byteSeparator, "byteSeparator");
            Intrinsics.checkNotNullParameter(bytePrefix, "bytePrefix");
            Intrinsics.checkNotNullParameter(byteSuffix, "byteSuffix");
            this.f32527a = i10;
            this.f32528b = i11;
            this.f32529c = groupSeparator;
            this.f32530d = byteSeparator;
            this.f32531e = bytePrefix;
            this.f32532f = byteSuffix;
            this.f32533g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f32534h = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.f32535i = g.a(groupSeparator) || g.a(byteSeparator) || g.a(bytePrefix) || g.a(byteSuffix);
        }

        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull StringBuilder sb2, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f32527a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f32528b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f32529c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f32530d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f32531e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f32532f);
            sb2.append("\"");
            return sb2;
        }

        @NotNull
        public final String getBytePrefix() {
            return this.f32531e;
        }

        @NotNull
        public final String getByteSeparator() {
            return this.f32530d;
        }

        @NotNull
        public final String getByteSuffix() {
            return this.f32532f;
        }

        public final int getBytesPerGroup() {
            return this.f32528b;
        }

        public final int getBytesPerLine() {
            return this.f32527a;
        }

        @NotNull
        public final String getGroupSeparator() {
            return this.f32529c;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.f32535i;
        }

        public final boolean getNoLineAndGroupSeparator$kotlin_stdlib() {
            return this.f32533g;
        }

        public final boolean getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() {
            return this.f32534h;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            appendOptionsTo$kotlin_stdlib(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f getDefault() {
            return f.f32521d;
        }

        @NotNull
        public final f getUpperCase() {
            return f.f32522e;
        }

        public b() {
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f32536h = new c("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f32538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f32541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f32542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f32543g;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c getDefault$kotlin_stdlib() {
                return c.f32536h;
            }

            public a() {
            }
        }

        public c(@NotNull String prefix, @NotNull String suffix, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffix, "suffix");
            this.f32537a = prefix;
            this.f32538b = suffix;
            this.f32539c = z10;
            this.f32540d = i10;
            boolean z11 = prefix.length() == 0 && suffix.length() == 0;
            this.f32541e = z11;
            this.f32542f = z11 && i10 == 1;
            this.f32543g = g.a(prefix) || g.a(suffix);
        }

        public static /* synthetic */ void getMinLength$annotations() {
        }

        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull StringBuilder sb2, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("prefix = \"");
            sb2.append(this.f32537a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("suffix = \"");
            sb2.append(this.f32538b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f32539c);
            sb2.append(kotlinx.serialization.json.internal.b.COMMA);
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("minLength = ");
            sb2.append(this.f32540d);
            return sb2;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.f32543g;
        }

        public final int getMinLength() {
            return this.f32540d;
        }

        @NotNull
        public final String getPrefix() {
            return this.f32537a;
        }

        public final boolean getRemoveLeadingZeros() {
            return this.f32539c;
        }

        @NotNull
        public final String getSuffix() {
            return this.f32538b;
        }

        public final boolean isDigitsOnly$kotlin_stdlib() {
            return this.f32541e;
        }

        public final boolean isDigitsOnlyAndNoPadding$kotlin_stdlib() {
            return this.f32542f;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            appendOptionsTo$kotlin_stdlib(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a.C0464a c0464a = a.Companion;
        a default$kotlin_stdlib = c0464a.getDefault$kotlin_stdlib();
        c.a aVar = c.Companion;
        f32521d = new f(false, default$kotlin_stdlib, aVar.getDefault$kotlin_stdlib());
        f32522e = new f(true, c0464a.getDefault$kotlin_stdlib(), aVar.getDefault$kotlin_stdlib());
    }

    public f(boolean z10, @NotNull a bytes, @NotNull c number) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(number, "number");
        this.f32523a = z10;
        this.f32524b = bytes;
        this.f32525c = number;
    }

    @NotNull
    public final a getBytes() {
        return this.f32524b;
    }

    @NotNull
    public final c getNumber() {
        return this.f32525c;
    }

    public final boolean getUpperCase() {
        return this.f32523a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f32523a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f32524b.appendOptionsTo$kotlin_stdlib(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f32525c.appendOptionsTo$kotlin_stdlib(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
