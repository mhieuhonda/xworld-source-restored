package io.adjoe.joshi;

import com.facebook.share.internal.ShareConstants;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.joshi.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.e0;
import org.apache.http.message.r;
import org.jetbrains.annotations.NotNull;
import org.web3j.abi.datatypes.v;

/* JADX INFO: renamed from: io.adjoe.joshi.JsonUtf8Reader, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 R2\u00020\u0001:\u0001RB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u001c\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u0014\u0010\u001b\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\bH\u0002J\u001a\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'H\u0002J\t\u0010*\u001a\u00020\"H\u0096\u0002J\u0010\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\bH\u0002J\b\u0010-\u001a\u00020\"H\u0016J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\bH\u0016J\b\u00101\u001a\u00020\u000bH\u0016J\b\u00102\u001a\u00020\u000eH\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\"H\u0002J\u0015\u00105\u001a\u0004\u0018\u0001H6\"\u0004\b\u0000\u00106H\u0016¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u00109\u001a\u00020\u0003H\u0016J\b\u0010:\u001a\u00020\u000eH\u0016J\b\u0010;\u001a\u00020\u000eH\u0002J\b\u0010<\u001a\u00020=H\u0016J\t\u0010>\u001a\u00020\bH\u0082\bJ\b\u0010?\u001a\u00020\u0001H\u0016J\b\u0010@\u001a\u00020\bH\u0002J\b\u0010A\u001a\u00020\bH\u0002J\b\u0010B\u001a\u00020\u0011H\u0016J\b\u0010C\u001a\u00020\u0015H\u0002J\b\u0010D\u001a\u00020\u0015H\u0002J\u0010\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\bH\u0002J\u0010\u0010G\u001a\u00020\b2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010&\u001a\u00020'H\u0016J\u0011\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0082\bJ\b\u0010K\u001a\u00020\u0011H\u0016J\u0010\u0010L\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u0010M\u001a\u00020\"H\u0002J\b\u0010N\u001a\u00020\u0011H\u0002J\b\u0010O\u001a\u00020\u0011H\u0002J\b\u0010P\u001a\u00020\u0011H\u0016J\b\u0010Q\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Reader;", "Lio/adjoe/joshi/JsonReader;", "source", "Ljava/io/Reader;", "(Ljava/io/Reader;)V", "buffer", "", "limit", "", "peeked", "peekedLong", "", "peekedNumberLength", "peekedString", "", "pos", "beginArray", "", "beginObject", "captureCompositeRaw", "open", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "captureQuotedRaw", ShareConstants.WEB_DIALOG_PARAM_QUOTE, "captureUnquotedRaw", "checkLenient", TJAdUnitConstants.String.CLOSE, "doPeek", "endArray", "endObject", "fillBuffer", "", "min", "findName", "name", "options", "Lio/adjoe/joshi/JsonReader$Options;", "findString", v.TYPE_NAME, "hasNext", "isLiteral", "c", "nextBoolean", "nextDouble", "", "nextInt", "nextLong", "nextName", "nextNonWhitespace", "throwOnEof", "nextNull", o5.a.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "nextQuotedValue", "nextSource", "nextString", "nextUnquotedValue", "peek", "Lio/adjoe/joshi/JsonReader$Token;", "peekIfNone", "peekJson", "peekKeyword", "peekNumber", "promoteNameToValue", "readChar", "readEscapeCharacter", "readFromBuffer", "length", "selectName", "selectString", "setPeeked", "peekedType", "skipName", "skipQuotedValue", "skipToEndOfBlockComment", "skipToEndOfLine", "skipUnquotedValue", "skipValue", "toString", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonUtf8Reader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonUtf8Reader.kt\nio/adjoe/joshi/JsonUtf8Reader\n+ 2 JsonReader.kt\nio/adjoe/joshi/JsonReader\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 Util.kt\nio/adjoe/joshi/internal/Util\n*L\n1#1,905:1\n862#1,2:906\n862#1,2:908\n862#1,2:910\n862#1,2:912\n862#1,2:914\n862#1,2:916\n868#1,2:920\n868#1,2:923\n868#1,2:929\n868#1,2:932\n868#1,2:934\n868#1,2:937\n868#1,2:940\n868#1,2:942\n868#1,2:944\n868#1,2:946\n868#1,2:949\n868#1,2:951\n868#1,2:953\n868#1,2:955\n862#1,2:957\n862#1,2:959\n862#1,2:961\n862#1,2:969\n862#1,2:971\n862#1,2:979\n862#1,2:981\n862#1,2:983\n862#1,2:995\n862#1,2:998\n862#1,2:1002\n862#1,2:1014\n269#2:918\n269#2:919\n269#2:922\n269#2:925\n269#2:926\n269#2:927\n269#2:928\n269#2:936\n269#2:939\n269#2:948\n269#2:997\n269#2:1000\n269#2:1001\n269#2:1016\n269#2:1017\n269#2:1018\n269#2:1019\n269#2:1020\n269#2:1021\n269#2:1022\n1#3:931\n1627#4,6:963\n1627#4,6:973\n484#5:985\n477#5,9:986\n484#5:1004\n477#5,9:1005\n*S KotlinDebug\n*F\n+ 1 JsonUtf8Reader.kt\nio/adjoe/joshi/JsonUtf8Reader\n*L\n52#1:906,2\n63#1:908,2\n74#1:910,2\n84#1:912,2\n96#1:914,2\n101#1:916,2\n160#1:920,2\n172#1:923,2\n208#1:929,2\n219#1:932,2\n220#1:934,2\n225#1:937,2\n228#1:940,2\n229#1:942,2\n230#1:944,2\n231#1:946,2\n240#1:949,2\n262#1:951,2\n320#1:953,2\n324#1:955,2\n341#1:957,2\n359#1:959,2\n380#1:961,2\n401#1:969,2\n420#1:971,2\n443#1:979,2\n451#1:981,2\n462#1:983,2\n490#1:995,2\n613#1:998,2\n691#1:1002,2\n745#1:1014,2\n140#1:918\n148#1:919\n163#1:922\n175#1:925\n182#1:926\n186#1:927\n202#1:928\n221#1:936\n226#1:939\n238#1:948\n539#1:997\n649#1:1000\n674#1:1001\n765#1:1016\n777#1:1017\n799#1:1018\n824#1:1019\n829#1:1020\n835#1:1021\n847#1:1022\n392#1:963,6\n434#1:973,6\n473#1:985\n473#1:986,9\n715#1:1004\n715#1:1005,9\n*E\n"})
public final class JsonReader extends io.adjoe.joshi.JsonReader {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_BUFFERED_NAME = 15;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 18;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 16;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 17;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;

    @NotNull
    private static final String UNQUOTED_STRING_TERMINALS = "{}[]:, \n\t\r\f/\\;#=";

    @NotNull
    private char[] buffer;
    private int limit;
    private int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int pos;

    @NotNull
    private final Reader source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonReader(@NotNull Reader source) {
        super((DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(source, "source");
        this.buffer = new char[1024];
        this.source = source;
        pushScope(6);
    }

    private final void captureCompositeRaw(char open, StringBuilder out) throws JsonEncodingException {
        out.append(open);
        int i10 = 1;
        while (i10 > 0) {
            char c10 = readChar();
            out.append(c10);
            if (c10 == '\"' || c10 == '\'') {
                captureQuotedRaw(c10, out);
            }
            if (c10 != '\"' && c10 != '\'') {
                if (c10 == '[' || c10 == '{') {
                    i10++;
                } else if (c10 == ']') {
                    if (open == '[') {
                        i10--;
                    }
                } else if (c10 == '}') {
                    if (open == '{') {
                        i10--;
                    }
                } else if (c10 == '/' && getLenient()) {
                    if (fillBuffer(1)) {
                        char c11 = readChar();
                        out.append(c11);
                        if (c11 == '/') {
                            while (fillBuffer(1)) {
                                char c12 = readChar();
                                out.append(c12);
                                if (c12 == '\n' || c12 == '\r') {
                                    break;
                                }
                            }
                            return;
                        }
                        if (c11 == '*') {
                            while (fillBuffer(1)) {
                                char c13 = readChar();
                                out.append(c13);
                                char c14 = (c14 == '*' && c13 == '/') ? (char) 0 : c13;
                            }
                            return;
                        }
                        continue;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private final void captureQuotedRaw(char quote, StringBuilder out) throws JsonEncodingException {
        out.append(quote);
        while (true) {
            char c10 = readChar();
            out.append(c10);
            if (c10 == quote) {
                return;
            }
            if (c10 != '\\') {
                if (c10 == '\n' || c10 == '\r') {
                    break;
                }
            } else {
                char c11 = readChar();
                out.append(c11);
                if (c11 == 'u') {
                    for (int i10 = 0; i10 < 4; i10++) {
                        out.append(readChar());
                    }
                }
            }
        }
        throw new JsonEncodingException("Unterminated string at path " + getPath());
    }

    private final void captureUnquotedRaw(StringBuilder out) {
        while (fillBuffer(1)) {
            char c10 = this.buffer[this.pos];
            if (e0.indexOf$default((CharSequence) UNQUOTED_STRING_TERMINALS, c10, 0, false, 6, (Object) null) != -1) {
                return;
            }
            out.append(c10);
            this.pos++;
        }
    }

    private final void checkLenient() throws JsonEncodingException {
        if (getLenient()) {
            return;
        }
        throw new JsonEncodingException("Use JsonReader.setLenient(true) to accept malformed JSON at path " + getPath());
    }

    private final int doPeek() throws JsonEncodingException {
        int[] iArr = this.scopes;
        int i10 = this.stackSize;
        int i11 = iArr[i10 - 1];
        int i12 = 2;
        switch (i11) {
            case 1:
                iArr[i10 - 1] = 2;
                break;
            case 2:
                char cNextNonWhitespace = (char) nextNonWhitespace(true);
                this.pos++;
                if (cNextNonWhitespace == ']') {
                    this.peeked = 4;
                    return 4;
                }
                if (cNextNonWhitespace == ';') {
                    checkLenient();
                } else if (cNextNonWhitespace != ',') {
                    throw new JsonEncodingException("Unterminated array at path " + getPath());
                }
                break;
                break;
            case 3:
            case 5:
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    char cNextNonWhitespace2 = (char) nextNonWhitespace(true);
                    this.pos++;
                    if (cNextNonWhitespace2 == '}') {
                        this.peeked = 2;
                        return 2;
                    }
                    if (cNextNonWhitespace2 != ',') {
                        if (cNextNonWhitespace2 != ';') {
                            throw new JsonEncodingException("Unterminated object at path " + getPath());
                        }
                        checkLenient();
                    }
                }
                char cNextNonWhitespace3 = (char) nextNonWhitespace(true);
                if (cNextNonWhitespace3 == '\"') {
                    this.pos++;
                    i12 = 13;
                } else if (cNextNonWhitespace3 == '\'') {
                    this.pos++;
                    checkLenient();
                    i12 = 12;
                } else if (cNextNonWhitespace3 != '}') {
                    checkLenient();
                    if (!isLiteral(cNextNonWhitespace3)) {
                        throw new JsonEncodingException("Expected name at path " + getPath());
                    }
                    i12 = 14;
                } else {
                    if (i11 == 5) {
                        throw new JsonEncodingException("Expected name at path " + getPath());
                    }
                    this.pos++;
                }
                this.peeked = i12;
                return i12;
            case 4:
                iArr[i10 - 1] = 5;
                char cNextNonWhitespace4 = (char) nextNonWhitespace(true);
                this.pos++;
                if (cNextNonWhitespace4 != ':') {
                    if (cNextNonWhitespace4 != '=') {
                        throw new JsonEncodingException("Expected ':' at path " + getPath());
                    }
                    checkLenient();
                    if (fillBuffer(1)) {
                        char[] cArr = this.buffer;
                        int i13 = this.pos;
                        if (cArr[i13] == '>') {
                            this.pos = i13 + 1;
                        }
                    }
                }
                break;
            case 6:
                iArr[i10 - 1] = 7;
                break;
            case 7:
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 18;
                    return 18;
                }
                checkLenient();
                break;
            default:
                if (i11 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                break;
        }
        char cNextNonWhitespace5 = (char) nextNonWhitespace(true);
        if (cNextNonWhitespace5 == ']') {
            if (i11 == 1) {
                this.pos++;
                this.peeked = 4;
                return 4;
            }
            if (i11 == 2) {
                checkLenient();
                this.peeked = 7;
                return 7;
            }
            throw new JsonEncodingException("Unexpected value at path " + getPath());
        }
        if (cNextNonWhitespace5 == ';' || cNextNonWhitespace5 == ',') {
            if (i11 == 1 || i11 == 2) {
                checkLenient();
                this.peeked = 7;
                return 7;
            }
            throw new JsonEncodingException("Unexpected value at path " + getPath());
        }
        if (cNextNonWhitespace5 == '\'') {
            checkLenient();
            this.pos++;
            this.peeked = 8;
            return 8;
        }
        if (cNextNonWhitespace5 == '\"') {
            this.pos++;
            this.peeked = 9;
            return 9;
        }
        if (cNextNonWhitespace5 == '[') {
            this.pos++;
            this.peeked = 3;
            return 3;
        }
        if (cNextNonWhitespace5 == '{') {
            this.pos++;
            this.peeked = 1;
            return 1;
        }
        int iPeekKeyword = peekKeyword();
        if (iPeekKeyword != 0) {
            return iPeekKeyword;
        }
        int iPeekNumber = peekNumber();
        if (iPeekNumber != 0) {
            return iPeekNumber;
        }
        if (isLiteral(this.buffer[this.pos])) {
            checkLenient();
            this.peeked = 10;
            return 10;
        }
        throw new JsonEncodingException("Expected value at path " + getPath());
    }

    private final boolean fillBuffer(int min) throws IOException {
        int i10 = this.limit;
        int i11 = this.pos;
        int i12 = i10 - i11;
        if (i12 > 0) {
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i11, cArr, 0, i12);
        }
        this.limit = i12;
        this.pos = 0;
        while (true) {
            int i13 = this.limit;
            if (i13 >= min) {
                return true;
            }
            Reader reader = this.source;
            char[] cArr2 = this.buffer;
            int i14 = reader.read(cArr2, i13, cArr2.length - i13);
            if (i14 == -1) {
                return this.limit >= min;
            }
            this.limit += i14;
        }
    }

    private final int findName(String name, JsonReader.Options options) {
        String[] strings = options.getStrings();
        int length = strings.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(strings[i10], name)) {
                break;
            }
            i10++;
        }
        if (i10 <= -1) {
            return -1;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = name;
        return i10;
    }

    private final int findString(String string, JsonReader.Options options) {
        String[] strings = options.getStrings();
        int length = strings.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(strings[i10], string)) {
                break;
            }
            i10++;
        }
        if (i10 <= -1) {
            return -1;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i11 = this.stackSize - 1;
        iArr[i11] = iArr[i11] + 1;
        return i10;
    }

    private final boolean isLiteral(int c10) throws IOException {
        char c11 = (char) c10;
        if (c11 != '/' && c11 != '\\' && c11 != ';' && c11 != '#' && c11 != '=') {
            return (c11 == '{' || c11 == '}' || c11 == '[' || c11 == ']' || c11 == ':' || c11 == ',' || c11 == ' ' || c11 == '\t' || c11 == '\f' || c11 == '\r' || c11 == '\n') ? false : true;
        }
        checkLenient();
        return false;
    }

    private final int nextNonWhitespace(boolean throwOnEof) throws JsonEncodingException {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            char c10 = cArr[i10];
            if (c10 == '\n' || c10 == ' ' || c10 == '\r' || c10 == '\t') {
                this.pos = i10 + 1;
            } else if (c10 == '/') {
                checkLenient();
                if (!fillBuffer(2)) {
                    return 47;
                }
                char[] cArr2 = this.buffer;
                int i11 = this.pos;
                char c11 = cArr2[i11 + 1];
                if (c11 == '*') {
                    this.pos = i11 + 2;
                    if (!skipToEndOfBlockComment()) {
                        throw new JsonEncodingException("Unterminated comment at path " + getPath());
                    }
                } else {
                    if (c11 != '/') {
                        return 47;
                    }
                    this.pos = i11 + 2;
                    skipToEndOfLine();
                }
            } else {
                if (c10 != '#') {
                    return c10;
                }
                checkLenient();
                this.pos++;
                skipToEndOfLine();
            }
        }
        if (!throwOnEof) {
            return -1;
        }
        throw new JsonEncodingException("End of input at path " + getPath());
    }

    private final String nextQuotedValue(char quote) throws JsonEncodingException {
        StringBuilder sb2 = new StringBuilder();
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            this.pos = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == quote) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            if (c10 == '\\') {
                sb2.append(readEscapeCharacter());
            } else {
                sb2.append(c10);
            }
        }
        throw new JsonEncodingException("Unterminated string at path " + getPath());
    }

    private final String nextUnquotedValue() {
        StringBuilder sb2 = new StringBuilder();
        while (fillBuffer(1)) {
            char c10 = this.buffer[this.pos];
            if (e0.indexOf$default((CharSequence) UNQUOTED_STRING_TERMINALS, c10, 0, false, 6, (Object) null) != -1) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            this.pos++;
            sb2.append(c10);
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private final int peekIfNone() {
        int i10 = this.peeked;
        return i10 == 0 ? doPeek() : i10;
    }

    private final int peekKeyword() {
        String str;
        String str2;
        int i10;
        char c10 = this.buffer[this.pos];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = TJAdUnitConstants.String.FALSE;
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = kotlinx.serialization.json.internal.b.NULL;
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        if (!fillBuffer(length)) {
            return 0;
        }
        for (int i11 = 1; i11 < length; i11++) {
            char c11 = this.buffer[this.pos + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if (fillBuffer(length + 1) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i10;
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x009c, code lost:
    
        if (isLiteral(r1) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a3, code lost:
    
        if (r6 != 2) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a5, code lost:
    
        if (r10 == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ab, code lost:
    
        if (r7 != Long.MIN_VALUE) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ad, code lost:
    
        if (r9 == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b1, code lost:
    
        if (r7 != r16) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b3, code lost:
    
        if (r9 != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b5, code lost:
    
        if (r9 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00b8, code lost:
    
        r7 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b9, code lost:
    
        r19.peekedLong = r7;
        r19.pos += r5;
        r19.peeked = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c4, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c5, code lost:
    
        if (r6 == 2) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c7, code lost:
    
        if (r6 == 4) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ca, code lost:
    
        if (r6 != 7) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00cd, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00ce, code lost:
    
        r19.peekedNumberLength = r5;
        r19.peeked = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d4, code lost:
    
        return 17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int peekNumber() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.joshi.JsonReader.peekNumber():int");
    }

    private final char readChar() throws JsonEncodingException {
        if (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            this.pos = i10 + 1;
            return cArr[i10];
        }
        throw new JsonEncodingException("Unexpected end of input at path " + getPath());
    }

    private final char readEscapeCharacter() throws JsonEncodingException {
        int i10;
        if (!fillBuffer(1)) {
            throw new JsonEncodingException("Unterminated escape sequence at path " + getPath());
        }
        char[] cArr = this.buffer;
        int i11 = this.pos;
        this.pos = i11 + 1;
        char c10 = cArr[i11];
        if (c10 != 'u') {
            if (c10 == 't') {
                return '\t';
            }
            if (c10 == 'b') {
                return '\b';
            }
            if (c10 == 'n') {
                return '\n';
            }
            if (c10 == 'r') {
                return r.CR;
            }
            if (c10 == 'f') {
                return '\f';
            }
            if (c10 == '\n' || c10 == '\'' || c10 == '\"' || c10 == '\\' || c10 == '/' || getLenient()) {
                return c10;
            }
            throw new JsonEncodingException(("Invalid escape sequence: " + c10) + " at path " + getPath());
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            if (!fillBuffer(1)) {
                throw new JsonEncodingException("Unterminated escape sequence at path " + getPath());
            }
            char[] cArr2 = this.buffer;
            int i14 = this.pos;
            this.pos = i14 + 1;
            char c11 = cArr2[i14];
            int i15 = i12 << 4;
            if ('0' <= c11 && c11 < ':') {
                i10 = c11 - '0';
            } else if ('a' <= c11 && c11 < 'g') {
                i10 = c11 - 'W';
            } else {
                if ('A' > c11 || c11 >= 'G') {
                    throw new JsonEncodingException(("\\u" + c11) + " at path " + getPath());
                }
                i10 = c11 - '7';
            }
            i12 = i15 | i10;
        }
        return (char) i12;
    }

    private final String readFromBuffer(int length) throws JsonEncodingException {
        if (fillBuffer(length)) {
            String str = new String(this.buffer, this.pos, length);
            this.pos += length;
            return str;
        }
        throw new JsonEncodingException("Unexpected end of input at path " + getPath());
    }

    private final int setPeeked(int peekedType) {
        this.peeked = peekedType;
        return peekedType;
    }

    private final void skipQuotedValue(char quote) throws JsonEncodingException {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            this.pos = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == quote) {
                return;
            }
            if (c10 == '\\') {
                readEscapeCharacter();
            }
        }
        throw new JsonEncodingException("Unterminated string at path " + getPath());
    }

    private final boolean skipToEndOfBlockComment() {
        while (fillBuffer(2)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            if (cArr[i10] == '*' && cArr[i10 + 1] == '/') {
                this.pos = i10 + 2;
                return true;
            }
            this.pos = i10 + 1;
        }
        return false;
    }

    private final void skipToEndOfLine() {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i10 = this.pos;
            this.pos = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n' || c10 == '\r') {
                return;
            }
        }
    }

    private final void skipUnquotedValue() {
        while (fillBuffer(1) && e0.indexOf$default((CharSequence) UNQUOTED_STRING_TERMINALS, this.buffer[this.pos], 0, false, 6, (Object) null) == -1) {
            this.pos++;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public void beginArray() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            pushScope(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + peek() + " at path " + getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public void beginObject() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            pushScope(3);
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + peek() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.scopes[0] = 8;
        this.stackSize = 1;
        this.source.close();
    }

    @Override // io.adjoe.joshi.JsonReader
    public void endArray() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + peek() + " at path " + getPath());
        }
        int i10 = this.stackSize;
        this.stackSize = i10 - 1;
        int[] iArr = this.pathIndices;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.peeked = 0;
    }

    @Override // io.adjoe.joshi.JsonReader
    public void endObject() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + peek() + " at path " + getPath());
        }
        int i10 = this.stackSize;
        int i11 = i10 - 1;
        this.stackSize = i11;
        this.pathNames[i11] = null;
        int[] iArr = this.pathIndices;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.peeked = 0;
    }

    @Override // io.adjoe.joshi.JsonReader
    public boolean hasNext() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 18) ? false : true;
    }

    @Override // io.adjoe.joshi.JsonReader
    public boolean nextBoolean() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iDoPeek == 6) {
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i11 = this.stackSize - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + peek() + " at path " + getPath());
    }

    @Override // io.adjoe.joshi.JsonReader
    public double nextDouble() throws JsonEncodingException {
        String fromBuffer;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.peekedLong;
        }
        if (iDoPeek != 17) {
            switch (iDoPeek) {
                case 8:
                    fromBuffer = nextQuotedValue('\'');
                    this.peekedString = fromBuffer;
                    break;
                case 9:
                    fromBuffer = nextQuotedValue('\"');
                    this.peekedString = fromBuffer;
                    break;
                case 10:
                    fromBuffer = nextUnquotedValue();
                    this.peekedString = fromBuffer;
                    break;
                case 11:
                    fromBuffer = this.peekedString;
                    break;
                default:
                    throw new JsonDataException("Expected a double but was " + peek() + " at path " + getPath());
            }
        } else {
            fromBuffer = readFromBuffer(this.peekedNumberLength);
            this.peekedString = fromBuffer;
        }
        this.peeked = 11;
        try {
            double d10 = Double.parseDouble(fromBuffer);
            if (getLenient() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i11 = this.stackSize - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + fromBuffer + " at path " + getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public int nextInt() throws JsonEncodingException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            long j10 = this.peekedLong;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i11 = this.stackSize - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedLong + " at path " + getPath());
        }
        if (iDoPeek == 8 || iDoPeek == 9) {
            strNextQuotedValue = nextQuotedValue(iDoPeek == 9 ? '\"' : '\'');
            this.peekedString = strNextQuotedValue;
            try {
                int i12 = Integer.parseInt(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i13 = this.stackSize - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek == 11) {
            strNextQuotedValue = this.peekedString;
        } else {
            if (iDoPeek != 17) {
                throw new JsonDataException("Expected an int but was " + peek() + " at path " + getPath());
            }
            strNextQuotedValue = readFromBuffer(this.peekedNumberLength);
            this.peekedString = strNextQuotedValue;
        }
        this.peeked = 11;
        try {
            double d10 = Double.parseDouble(strNextQuotedValue);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr3 = this.pathIndices;
                int i15 = this.stackSize - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new JsonDataException("Expected an int but was " + strNextQuotedValue + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + strNextQuotedValue + " at path " + getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public long nextLong() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 17) {
            this.peekedString = readFromBuffer(this.peekedNumberLength);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            String strNextQuotedValue = nextQuotedValue(iDoPeek == 9 ? '\"' : '\'');
            this.peekedString = strNextQuotedValue;
            try {
                Intrinsics.checkNotNull(strNextQuotedValue);
                long j10 = Long.parseLong(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i11 = this.stackSize - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            throw new JsonDataException("Expected a long but was " + peek() + " at path " + getPath());
        }
        this.peeked = 11;
        try {
            long jLongValueExact = new BigDecimal(this.peekedString).longValueExact();
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i12 = this.stackSize - 1;
            iArr3[i12] = iArr3[i12] + 1;
            return jLongValueExact;
        } catch (ArithmeticException unused2) {
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + getPath());
        } catch (NumberFormatException unused3) {
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 12:
                strNextQuotedValue = nextQuotedValue('\'');
                break;
            case 13:
                strNextQuotedValue = nextQuotedValue('\"');
                break;
            case 14:
                strNextQuotedValue = nextUnquotedValue();
                break;
            case 15:
                strNextQuotedValue = this.peekedString;
                Intrinsics.checkNotNull(strNextQuotedValue);
                this.peekedString = null;
                break;
            default:
                throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    @Override // io.adjoe.joshi.JsonReader
    public <T> T nextNull() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 7) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return null;
        }
        throw new JsonDataException("Expected null but was " + peek() + " at path " + getPath());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // io.adjoe.joshi.JsonReader
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.Reader nextSource() throws io.adjoe.joshi.JsonEncodingException {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.joshi.JsonReader.nextSource():java.io.Reader");
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public String nextString() throws JsonEncodingException {
        String strValueOf;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            strValueOf = String.valueOf(this.peekedLong);
        } else if (iDoPeek != 17) {
            switch (iDoPeek) {
                case 8:
                    strValueOf = nextQuotedValue('\'');
                    break;
                case 9:
                    strValueOf = nextQuotedValue('\"');
                    break;
                case 10:
                    strValueOf = nextUnquotedValue();
                    break;
                case 11:
                    strValueOf = this.peekedString;
                    Intrinsics.checkNotNull(strValueOf);
                    this.peekedString = null;
                    break;
                default:
                    throw new JsonDataException("Expected a string but was " + peek() + " at path " + getPath());
            }
        } else {
            strValueOf = readFromBuffer(this.peekedNumberLength);
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return strValueOf;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public JsonReader.Token peek() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public io.adjoe.joshi.JsonReader peekJson() {
        throw new UnsupportedOperationException("peekJson() is not supported by this JsonUtf8Reader");
    }

    @Override // io.adjoe.joshi.JsonReader
    public void promoteNameToValue() {
        if (hasNext()) {
            this.peekedString = nextName();
            this.peeked = 11;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public int selectName(@NotNull JsonReader.Options options) throws IOException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 12 || iDoPeek > 15) {
            return -1;
        }
        if (iDoPeek == 15) {
            return findName(this.peekedString, options);
        }
        String str = this.pathNames[this.stackSize - 1];
        String strNextName = nextName();
        int iFindName = findName(strNextName, options);
        if (iFindName == -1) {
            this.peeked = 15;
            this.peekedString = strNextName;
            this.pathNames[this.stackSize - 1] = str;
        }
        return iFindName;
    }

    @Override // io.adjoe.joshi.JsonReader
    public int selectString(@NotNull JsonReader.Options options) throws JsonEncodingException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 8 || iDoPeek > 11) {
            return -1;
        }
        if (iDoPeek == 11) {
            return findString(this.peekedString, options);
        }
        String strNextString = nextString();
        int iFindString = findString(strNextString, options);
        if (iFindString == -1) {
            this.peeked = 11;
            this.peekedString = strNextString;
            this.pathIndices[this.stackSize - 1] = r0[r1] - 1;
        }
        return iFindString;
    }

    @Override // io.adjoe.joshi.JsonReader
    public void skipName() throws IOException {
        if (getFailOnUnknown()) {
            JsonReader.Token tokenPeek = peek();
            nextName();
            throw new JsonDataException("Cannot skip unexpected " + tokenPeek + " at " + getPath());
        }
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            skipUnquotedValue();
        } else if (iDoPeek == 13) {
            skipQuotedValue('\"');
        } else if (iDoPeek == 12) {
            skipQuotedValue('\'');
        } else if (iDoPeek != 15) {
            throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = kotlinx.serialization.json.internal.b.NULL;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.adjoe.joshi.JsonReader
    public void skipValue() throws JsonEncodingException {
        if (getFailOnUnknown()) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            switch (iDoPeek) {
                case 1:
                    pushScope(3);
                    i10++;
                    this.peeked = 0;
                    break;
                case 2:
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.stackSize--;
                    this.peeked = 0;
                    break;
                    break;
                case 3:
                    pushScope(1);
                    i10++;
                    this.peeked = 0;
                    break;
                case 4:
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.stackSize--;
                    this.peeked = 0;
                    break;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                case 16:
                default:
                    this.peeked = 0;
                    break;
                case 8:
                case 12:
                    skipQuotedValue('\'');
                    this.peeked = 0;
                    break;
                case 9:
                case 13:
                    skipQuotedValue('\"');
                    this.peeked = 0;
                    break;
                case 10:
                case 14:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 17:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 18:
                    throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
            }
        } while (i10 != 0);
        int[] iArr = this.pathIndices;
        int i11 = this.stackSize;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.pathNames[i11 - 1] = kotlinx.serialization.json.internal.b.NULL;
    }

    @NotNull
    public String toString() {
        return "JsonReader(" + this.source + ')';
    }
}
