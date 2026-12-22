package io.adjoe.joshi;

import com.tapjoy.TJAdUnitConstants;
import he.f;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0002\b\u0004\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0001H\u0016J\b\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u0001H\u0016J \u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0018H\u0002J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020!H\u0016J\u0017\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020#H\u0016J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020$H\u0016J\u0012\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Writer;", "Lio/adjoe/joshi/JsonWriter;", "sink", "Ljava/io/Writer;", "(Ljava/io/Writer;)V", "deferredName", "", "value", "indent", "getIndent", "()Ljava/lang/String;", "setIndent", "(Ljava/lang/String;)V", "separator", "beforeName", "", "beforeValue", "beginArray", "beginObject", TJAdUnitConstants.String.CLOSE, "empty", "", "nonempty", "closeBracket", "", "endArray", "endObject", "flush", "name", "newline", "nullValue", "open", "openBracket", "", "(Ljava/lang/Boolean;)Lio/adjoe/joshi/JsonWriter;", "", "", "", "valueSink", "writeDeferredName", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonUtf8Writer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonUtf8Writer.kt\nio/adjoe/joshi/JsonUtf8Writer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
public final class JsonUtf8Writer extends JsonWriter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String[] REPLACEMENT_CHARS = new String[128];
    private String deferredName;

    @NotNull
    private String separator;

    @NotNull
    private final Writer sink;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Writer$Companion;", "", "()V", "REPLACEMENT_CHARS", "", "", "[Ljava/lang/String;", v.TYPE_NAME, "", "sink", "Ljava/io/Writer;", "value", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void string(@NotNull Writer sink, @NotNull String value) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(value, "value");
            String[] strArr = JsonUtf8Writer.REPLACEMENT_CHARS;
            sink.write(34);
            int length = value.length();
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = value.charAt(i11);
                String str = cCharAt < 128 ? strArr[cCharAt] : cCharAt == 8232 ? "\\u2028" : cCharAt == 8233 ? "\\u2029" : null;
                if (str != null) {
                    if (i10 < i11) {
                        sink.write(value, i10, i11 - i10);
                    }
                    sink.write(str);
                    i10 = i11 + 1;
                }
            }
            if (i10 < length) {
                sink.write(value, i10, length - i10);
            }
            sink.write(34);
        }

        private Companion() {
        }
    }

    static {
        for (int i10 = 0; i10 < 32; i10++) {
            String[] strArr = REPLACEMENT_CHARS;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            strArr[i10] = str;
        }
        String[] strArr2 = REPLACEMENT_CHARS;
        strArr2[34] = "\\\"";
        strArr2[92] = "\\\\";
        strArr2[9] = "\\t";
        strArr2[8] = "\\b";
        strArr2[10] = "\\n";
        strArr2[13] = "\\r";
        strArr2[12] = "\\f";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonUtf8Writer(@NotNull Writer sink) {
        super(null);
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        this.separator = ":";
        pushScope(6);
    }

    private final void beforeName() throws IOException {
        int iPeekScope = peekScope();
        if (iPeekScope == 5) {
            this.sink.write(44);
        } else if (iPeekScope != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        newline();
        replaceTop(4);
    }

    private final void beforeValue() throws IOException {
        int iPeekScope = peekScope();
        int i10 = 2;
        if (iPeekScope == 1) {
            newline();
        } else if (iPeekScope == 2) {
            this.sink.write(44);
            newline();
        } else if (iPeekScope == 4) {
            this.sink.write(this.separator);
            i10 = 5;
        } else {
            if (iPeekScope == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i10 = 7;
            if (iPeekScope != 6) {
                if (iPeekScope != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!getIsLenient()) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        replaceTop(i10);
    }

    private final JsonWriter close(int empty, int nonempty, char closeBracket) throws IOException {
        int iPeekScope = peekScope();
        if (iPeekScope != nonempty && iPeekScope != empty) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException(("Dangling name: " + this.deferredName).toString());
        }
        int i10 = this.stackSize;
        int i11 = this.flattenStackSize;
        if (i10 == (~i11)) {
            this.flattenStackSize = ~i11;
            return this;
        }
        int i12 = i10 - 1;
        this.stackSize = i12;
        this.pathNames[i12] = null;
        int[] iArr = this.pathIndices;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        if (iPeekScope == nonempty) {
            newline();
        }
        this.sink.write(closeBracket);
        return this;
    }

    private final void newline() throws IOException {
        if (this._indent == null) {
            return;
        }
        this.sink.write(f.LINE_SEPARATOR_UNIX);
        int i10 = this.stackSize;
        for (int i11 = 1; i11 < i10; i11++) {
            this.sink.write(getIndent());
        }
    }

    private final JsonWriter open(int empty, int nonempty, char openBracket) throws IOException {
        int i10 = this.stackSize;
        int i11 = this.flattenStackSize;
        if (i10 == i11) {
            int[] iArr = this.scopes;
            if (iArr[i10 - 1] == empty || iArr[i10 - 1] == nonempty) {
                this.flattenStackSize = ~i11;
                return this;
            }
        }
        beforeValue();
        checkStack();
        pushScope(empty);
        this.pathIndices[this.stackSize - 1] = 0;
        this.sink.write(openBracket);
        return this;
    }

    public static final void string(@NotNull Writer writer, @NotNull String str) throws IOException {
        INSTANCE.string(writer, str);
    }

    private final void writeDeferredName() throws IOException {
        String str = this.deferredName;
        if (str != null) {
            beforeName();
            INSTANCE.string(this.sink, str);
            this.deferredName = null;
        }
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter beginArray() throws IOException {
        if (!this.promoteValueToName) {
            writeDeferredName();
            return open(1, 2, kotlinx.serialization.json.internal.b.BEGIN_LIST);
        }
        throw new IllegalStateException(("Array cannot be used as a map key in JSON at path " + getPath()).toString());
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter beginObject() throws IOException {
        if (!this.promoteValueToName) {
            writeDeferredName();
            return open(3, 5, kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        }
        throw new IllegalStateException(("Object cannot be used as a map key in JSON at path " + getPath()).toString());
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter endArray() {
        return close(1, 2, kotlinx.serialization.json.internal.b.END_LIST);
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter endObject() {
        this.promoteValueToName = false;
        return close(3, 5, kotlinx.serialization.json.internal.b.END_OBJ);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.sink.flush();
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public String getIndent() {
        return super.getIndent();
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter name(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iPeekScope = peekScope();
        if ((iPeekScope != 3 && iPeekScope != 5) || this.deferredName != null || this.promoteValueToName) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.deferredName = name;
        this.pathNames[this.stackSize - 1] = name;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter nullValue() throws IOException {
        if (this.promoteValueToName) {
            throw new IllegalStateException(("null cannot be used as a map key in JSON at path " + getPath()).toString());
        }
        if (this.deferredName != null) {
            if (!getSerializeNulls()) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue();
        this.sink.write(kotlinx.serialization.json.internal.b.NULL);
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    public void setIndent(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super.setIndent(value);
        this.separator = value.length() > 0 ? ": " : ":";
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(String value) throws IOException {
        if (value == null) {
            return nullValue();
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            return name(value);
        }
        writeDeferredName();
        beforeValue();
        INSTANCE.string(this.sink, value);
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public Writer valueSink() throws IOException {
        if (this.promoteValueToName) {
            throw new IllegalStateException(("valueSink cannot be used as a map key in JSON at path " + getPath()).toString());
        }
        writeDeferredName();
        int iPeekScope = peekScope();
        final int i10 = 2;
        if (iPeekScope == 1) {
            newline();
        } else if (iPeekScope == 2) {
            this.sink.write(44);
            newline();
        } else if (iPeekScope == 4) {
            this.sink.write(this.separator);
            i10 = 5;
        } else {
            if (iPeekScope == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i10 = 7;
            if (iPeekScope != 6) {
                if (iPeekScope != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!getIsLenient()) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        replaceTop(9);
        return new Writer() { // from class: io.adjoe.joshi.JsonUtf8Writer.valueSink.2
            private boolean closed;

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                if (JsonUtf8Writer.this.peekScope() != 9) {
                    throw new IllegalStateException("Sink from valueSink() was not in streaming state");
                }
                JsonUtf8Writer.this.replaceTop(i10);
                JsonUtf8Writer jsonUtf8Writer = JsonUtf8Writer.this;
                int[] iArr = jsonUtf8Writer.pathIndices;
                int i11 = jsonUtf8Writer.stackSize - 1;
                iArr[i11] = iArr[i11] + 1;
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                if (this.closed) {
                    return;
                }
                JsonUtf8Writer.this.sink.flush();
            }

            @Override // java.io.Writer
            public void write(@NotNull char[] cbuf, int off, int len) throws IOException {
                Intrinsics.checkNotNullParameter(cbuf, "cbuf");
                if (this.closed) {
                    throw new IllegalStateException("valueSink() closed");
                }
                JsonUtf8Writer.this.sink.write(cbuf, off, len);
            }

            @Override // java.io.Writer
            public void write(@NotNull String str, int off, int len) throws IOException {
                Intrinsics.checkNotNullParameter(str, "str");
                if (!this.closed) {
                    JsonUtf8Writer.this.sink.write(str, off, len);
                    return;
                }
                throw new IllegalStateException("valueSink() closed");
            }
        };
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(boolean value) throws IOException {
        if (!this.promoteValueToName) {
            writeDeferredName();
            beforeValue();
            this.sink.write(value ? "true" : TJAdUnitConstants.String.FALSE);
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return this;
        }
        throw new IllegalStateException(("Boolean cannot be used as a map key in JSON at path " + getPath()).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.sink.close();
        int i10 = this.stackSize;
        if (i10 <= 1 && (i10 != 1 || this.scopes[0] == 7)) {
            this.stackSize = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(Boolean value) {
        JsonWriter jsonWriterValue;
        return (value == null || (jsonWriterValue = value(value.booleanValue())) == null) ? nullValue() : jsonWriterValue;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(double value) throws IOException {
        if (!getIsLenient() && (Double.isNaN(value) || Double.isInfinite(value))) {
            throw new IllegalArgumentException(("Numeric values must be finite, but was " + value).toString());
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            return name(String.valueOf(value));
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(String.valueOf(value));
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(long value) throws IOException {
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            return name(String.valueOf(value));
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(String.valueOf(value));
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public JsonWriter value(Number value) throws IOException {
        if (value == null) {
            return nullValue();
        }
        String string = value.toString();
        if (!getIsLenient() && (Intrinsics.areEqual(string, "-Infinity") || Intrinsics.areEqual(string, "Infinity") || Intrinsics.areEqual(string, "NaN"))) {
            throw new IllegalArgumentException(("Numeric values must be finite, but was " + value).toString());
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            return name(string);
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(string);
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }
}
