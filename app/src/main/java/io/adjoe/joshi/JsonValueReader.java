package io.adjoe.joshi;

import com.reown.android.push.notifications.PushMessagingService;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.joshi.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001>B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\t\u0010\u0010\u001a\u00020\u0011H\u0096\u0002J,\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0082\b¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0015\u0010!\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u0013H\u0016¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020 H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0001H\u0016J\b\u0010)\u001a\u00020\u000bH\u0016J\u0012\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010,\u001a\u00020\u000bH\u0002J\u001e\u0010-\u001a\u0002H\u0013\"\u0006\b\u0000\u0010\u0013\u0018\u00012\u0006\u0010.\u001a\u00020'H\u0082\b¢\u0006\u0002\u0010/J+\u0010-\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u0002H\u0013012\u0006\u0010.\u001a\u00020'H\u0002¢\u0006\u0002\u00102J\n\u00103\u001a\u0004\u0018\u000104H\u0002J\u0010\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0016J\b\u00109\u001a\u00020\u000bH\u0016J\b\u0010:\u001a\u00020\u000bH\u0016J\u0018\u0010;\u001a\u00020 2\u000e\u0010<\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030=H\u0002R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006?"}, d2 = {"Lio/adjoe/joshi/JsonValueReader;", "Lio/adjoe/joshi/JsonReader;", "root", "", "(Ljava/lang/Object;)V", "copyFrom", "(Lio/adjoe/joshi/JsonValueReader;)V", "stack", "", "[Ljava/lang/Object;", "beginArray", "", "beginObject", TJAdUnitConstants.String.CLOSE, "endArray", "endObject", "hasNext", "", "ifNotClosed", o5.a.GPS_DIRECTION_TRUE, "peeked", PushMessagingService.KEY_BODY, "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "nextBoolean", "nextDouble", "", "nextInt", "", "nextLong", "", "nextName", "", "nextNull", "()Ljava/lang/Object;", "nextSource", "Ljava/io/Reader;", "nextString", "peek", "Lio/adjoe/joshi/JsonReader$Token;", "peekJson", "promoteNameToValue", "push", "newTop", "remove", "require", "expected", "(Lio/adjoe/joshi/JsonReader$Token;)Ljava/lang/Object;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;Lio/adjoe/joshi/JsonReader$Token;)Ljava/lang/Object;", "requireNull", "Ljava/lang/Void;", "selectName", "options", "Lio/adjoe/joshi/JsonReader$Options;", "selectString", "skipName", "skipValue", "stringKey", "entry", "", "JsonIterator", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonValueReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonValueReader.kt\nio/adjoe/joshi/JsonValueReader\n+ 2 Util.kt\nio/adjoe/joshi/internal/Util\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n338#1:403\n338#1:416\n338#1:427\n338#1:440\n366#1:451\n367#1:453\n338#1:454\n338#1:465\n338#1:476\n366#1:487\n367#1:489\n366#1:490\n367#1:492\n338#1:493\n338#1:504\n338#1:515\n338#1:526\n366#1:548\n367#1:550\n484#2:404\n477#2,9:405\n484#2:417\n477#2,9:418\n484#2:428\n477#2,9:429\n484#2:441\n477#2,9:442\n484#2:455\n477#2,9:456\n484#2:466\n477#2,9:467\n484#2:477\n477#2,9:478\n484#2:494\n477#2,9:495\n484#2:505\n477#2,9:506\n484#2:516\n477#2,9:517\n484#2:527\n477#2,9:528\n484#2:538\n477#2,9:539\n37#3,2:414\n37#3,2:438\n1#4:452\n1#4:488\n1#4:491\n1#4:537\n1#4:549\n1#4:551\n*S KotlinDebug\n*F\n+ 1 JsonValueReader.kt\nio/adjoe/joshi/JsonValueReader\n*L\n65#1:403\n78#1:416\n86#1:427\n98#1:440\n125#1:451\n125#1:453\n132#1:454\n142#1:465\n162#1:476\n181#1:487\n181#1:489\n190#1:490\n190#1:492\n204#1:493\n216#1:504\n238#1:515\n257#1:526\n354#1:548\n354#1:550\n65#1:404\n65#1:405,9\n78#1:417\n78#1:418,9\n86#1:428\n86#1:429,9\n98#1:441\n98#1:442,9\n132#1:455\n132#1:456,9\n142#1:466\n142#1:467,9\n162#1:477\n162#1:478,9\n204#1:494\n204#1:495,9\n216#1:505\n216#1:506,9\n238#1:516\n238#1:517,9\n257#1:527\n257#1:528,9\n338#1:538\n338#1:539,9\n66#1:414,2\n87#1:438,2\n125#1:452\n181#1:488\n190#1:491\n354#1:549\n*E\n"})
public final class JsonValueReader extends JsonReader {

    @NotNull
    private Object[] stack;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0000H\u0016J\t\u0010\u0015\u001a\u00020\u0016H\u0096\u0002J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u001b\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lio/adjoe/joshi/JsonValueReader$JsonIterator;", "", "", "", "endToken", "Lio/adjoe/joshi/JsonReader$Token;", "array", "", "next", "", "(Lio/adjoe/joshi/JsonReader$Token;[Ljava/lang/Object;I)V", "getArray", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getEndToken", "()Lio/adjoe/joshi/JsonReader$Token;", "getNext", "()I", "setNext", "(I)V", "clone", "hasNext", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsonIterator implements Iterator<Object>, Cloneable, KMappedMarker {

        @NotNull
        private final Object[] array;

        @NotNull
        private final JsonReader.Token endToken;
        private int next;

        public JsonIterator(@NotNull JsonReader.Token endToken, @NotNull Object[] array, int i10) {
            Intrinsics.checkNotNullParameter(endToken, "endToken");
            Intrinsics.checkNotNullParameter(array, "array");
            this.endToken = endToken;
            this.array = array;
            this.next = i10;
        }

        @NotNull
        public final Object[] getArray() {
            return this.array;
        }

        @NotNull
        public final JsonReader.Token getEndToken() {
            return this.endToken;
        }

        public final int getNext() {
            return this.next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next < this.array.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object[] objArr = this.array;
            int i10 = this.next;
            this.next = i10 + 1;
            return objArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNext(int i10) {
            this.next = i10;
        }

        @NotNull
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public JsonIterator m4884clone() {
            return new JsonIterator(this.endToken, this.array, this.next);
        }
    }

    public JsonValueReader(Object obj) {
        super((DefaultConstructorMarker) null);
        int[] iArr = this.scopes;
        int i10 = this.stackSize;
        iArr[i10] = 7;
        Object[] objArr = new Object[32];
        this.stack = objArr;
        this.stackSize = i10 + 1;
        objArr[i10] = obj;
    }

    private final <T> T ifNotClosed(Object peeked, Function0<? extends T> body) {
        if (peeked != JsonValueReaderKt.JSON_READER_CLOSED) {
            return body.invoke();
        }
        throw new IllegalStateException("JsonReader is closed");
    }

    private final void push(Object newTop) {
        int i10 = this.stackSize;
        if (i10 == this.stack.length) {
            if (i10 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            int[] iArr = this.scopes;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.scopes = iArrCopyOf;
            String[] strArr = this.pathNames;
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.pathNames = (String[]) objArrCopyOf;
            int[] iArr2 = this.pathIndices;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
            this.pathIndices = iArrCopyOf2;
            Object[] objArr = this.stack;
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
            this.stack = objArrCopyOf2;
        }
        Object[] objArr2 = this.stack;
        int i11 = this.stackSize;
        this.stackSize = i11 + 1;
        objArr2[i11] = newTop;
    }

    private final void remove() {
        int i10 = this.stackSize;
        int i11 = i10 - 1;
        this.stackSize = i11;
        Object[] objArr = this.stack;
        objArr[i11] = null;
        this.scopes[i11] = 0;
        if (i11 > 0) {
            int[] iArr = this.pathIndices;
            int i12 = i10 - 2;
            iArr[i12] = iArr[i12] + 1;
            Object obj = objArr[i10 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    push(it.next());
                }
            }
        }
    }

    private final /* synthetic */ <T> T require(JsonReader.Token expected) {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) require(Object.class, expected);
    }

    private final Void requireNull() {
        return (Void) require(Void.class, JsonReader.Token.NULL);
    }

    private final String stringKey(Map.Entry<?, ?> entry) {
        Object key = entry.getKey();
        if (key instanceof String) {
            return (String) key;
        }
        throw typeMismatch(key, JsonReader.Token.NAME);
    }

    @Override // io.adjoe.joshi.JsonReader
    public void beginArray() {
        JsonIterator jsonIterator = new JsonIterator(JsonReader.Token.END_ARRAY, ((List) require(List.class, JsonReader.Token.BEGIN_ARRAY)).toArray(new Object[0]), 0);
        Object[] objArr = this.stack;
        int i10 = this.stackSize;
        objArr[i10 - 1] = jsonIterator;
        this.scopes[i10 - 1] = 1;
        this.pathIndices[i10 - 1] = 0;
        if (jsonIterator.hasNext()) {
            push(jsonIterator.next());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public void beginObject() {
        JsonIterator jsonIterator = new JsonIterator(JsonReader.Token.END_OBJECT, ((Map) require(Map.class, JsonReader.Token.BEGIN_OBJECT)).entrySet().toArray(new Object[0]), 0);
        Object[] objArr = this.stack;
        int i10 = this.stackSize;
        objArr[i10 - 1] = jsonIterator;
        this.scopes[i10 - 1] = 3;
        if (jsonIterator.hasNext()) {
            push(jsonIterator.next());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p.fill(this.stack, (Object) null, 0, this.stackSize);
        this.stack[0] = JsonValueReaderKt.JSON_READER_CLOSED;
        this.scopes[0] = 8;
        this.stackSize = 1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public void endArray() {
        JsonReader.Token token = JsonReader.Token.END_ARRAY;
        JsonIterator jsonIterator = (JsonIterator) require(JsonIterator.class, token);
        if (jsonIterator.getEndToken() != token || jsonIterator.hasNext()) {
            throw typeMismatch(jsonIterator, token);
        }
        remove();
    }

    @Override // io.adjoe.joshi.JsonReader
    public void endObject() {
        JsonReader.Token token = JsonReader.Token.END_OBJECT;
        JsonIterator jsonIterator = (JsonIterator) require(JsonIterator.class, token);
        if (jsonIterator.getEndToken() != token || jsonIterator.hasNext()) {
            throw typeMismatch(jsonIterator, token);
        }
        this.pathNames[this.stackSize - 1] = null;
        remove();
    }

    @Override // io.adjoe.joshi.JsonReader
    public boolean hasNext() {
        int i10 = this.stackSize;
        if (i10 == 0) {
            return false;
        }
        Object obj = this.stack[i10 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // io.adjoe.joshi.JsonReader
    public boolean nextBoolean() {
        boolean zBooleanValue = ((Boolean) require(Boolean.class, JsonReader.Token.BOOLEAN)).booleanValue();
        remove();
        return zBooleanValue;
    }

    @Override // io.adjoe.joshi.JsonReader
    public double nextDouble() throws JsonEncodingException {
        double dDoubleValue;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            dDoubleValue = ((Number) objRequire).doubleValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objRequire);
            } catch (NumberFormatException unused) {
                throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
            }
        }
        if (getLenient() || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            remove();
            return dDoubleValue;
        }
        throw new JsonEncodingException("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + getPath());
    }

    @Override // io.adjoe.joshi.JsonReader
    public int nextInt() {
        int iIntValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            iIntValueExact = ((Number) objRequire).intValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objRequire);
                } catch (NumberFormatException unused) {
                    throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objRequire).intValueExact();
            }
        }
        remove();
        return iIntValueExact;
    }

    @Override // io.adjoe.joshi.JsonReader
    public long nextLong() {
        long jLongValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            jLongValueExact = ((Number) objRequire).longValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objRequire);
                } catch (NumberFormatException unused) {
                    throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objRequire).longValueExact();
            }
        }
        remove();
        return jLongValueExact;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public String nextName() {
        Map.Entry<?, ?> entry = (Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME);
        String strStringKey = stringKey(entry);
        this.stack[this.stackSize - 1] = entry.getValue();
        this.pathNames[this.stackSize - 2] = strStringKey;
        return strStringKey;
    }

    @Override // io.adjoe.joshi.JsonReader
    public <T> T nextNull() {
        requireNull();
        remove();
        return null;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public Reader nextSource() throws IllegalAccessException, IOException, InvocationTargetException {
        Object jsonValue = readJsonValue();
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriterOf = JsonWriter.INSTANCE.of(stringWriter);
        try {
            jsonWriterOf.jsonValue(jsonValue);
            kotlin.io.b.closeFinally(jsonWriterOf, null);
            return new StringReader(stringWriter.toString());
        } finally {
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public String nextString() {
        int i10 = this.stackSize;
        Object obj = i10 != 0 ? this.stack[i10 - 1] : null;
        if (obj instanceof String) {
            remove();
            return (String) obj;
        }
        if (obj instanceof Number) {
            remove();
            return ((Number) obj).toString();
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, JsonReader.Token.STRING);
        }
        throw new IllegalStateException("JsonReader is closed");
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public JsonReader.Token peek() {
        int i10 = this.stackSize;
        if (i10 == 0) {
            return JsonReader.Token.END_DOCUMENT;
        }
        Object obj = this.stack[i10 - 1];
        if (obj instanceof JsonIterator) {
            return ((JsonIterator) obj).getEndToken();
        }
        if (obj instanceof List) {
            return JsonReader.Token.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return JsonReader.Token.BEGIN_OBJECT;
        }
        if (obj instanceof Map.Entry) {
            return JsonReader.Token.NAME;
        }
        if (obj instanceof String) {
            return JsonReader.Token.STRING;
        }
        if (obj instanceof Boolean) {
            return JsonReader.Token.BOOLEAN;
        }
        if (obj instanceof Number) {
            return JsonReader.Token.NUMBER;
        }
        if (obj == null) {
            return JsonReader.Token.NULL;
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, "a JSON value");
        }
        throw new IllegalStateException("JsonReader is closed");
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public JsonReader peekJson() {
        return new JsonValueReader(this);
    }

    @Override // io.adjoe.joshi.JsonReader
    public void promoteNameToValue() {
        if (hasNext()) {
            push(nextName());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public int selectName(@NotNull JsonReader.Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        Map.Entry<?, ?> entry = (Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME);
        String strStringKey = stringKey(entry);
        int length = options.getStrings().length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Intrinsics.areEqual(options.getStrings()[i10], strStringKey)) {
                this.stack[this.stackSize - 1] = entry.getValue();
                this.pathNames[this.stackSize - 2] = strStringKey;
                return i10;
            }
        }
        return -1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public int selectString(@NotNull JsonReader.Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        int i10 = this.stackSize;
        Object obj = i10 != 0 ? this.stack[i10 - 1] : null;
        if (!(obj instanceof String) && obj == JsonValueReaderKt.JSON_READER_CLOSED) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int length = options.getStrings().length;
        for (int i11 = 0; i11 < length; i11++) {
            if (Intrinsics.areEqual(options.getStrings()[i11], obj)) {
                remove();
                return i11;
            }
        }
        return -1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public void skipName() {
        if (!getFailOnUnknown()) {
            Object value = ((Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME)).getValue();
            Object[] objArr = this.stack;
            int i10 = this.stackSize;
            objArr[i10 - 1] = value;
            this.pathNames[i10 - 2] = kotlinx.serialization.json.internal.b.NULL;
            return;
        }
        JsonReader.Token tokenPeek = peek();
        nextName();
        throw new JsonDataException("Cannot skip unexpected " + tokenPeek + " at " + getPath());
    }

    @Override // io.adjoe.joshi.JsonReader
    public void skipValue() {
        if (getFailOnUnknown()) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i10 = this.stackSize;
        if (i10 > 1) {
            this.pathNames[i10 - 2] = kotlinx.serialization.json.internal.b.NULL;
        }
        Object obj = i10 != 0 ? this.stack[i10 - 1] : null;
        if (obj instanceof JsonIterator) {
            throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
        }
        if (obj instanceof Map.Entry) {
            Object obj2 = this.stack[i10 - 1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
            this.stack[this.stackSize - 1] = ((Map.Entry) obj2).getValue();
        } else {
            if (i10 > 0) {
                remove();
                return;
            }
            throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
        }
    }

    private final <T> T require(Class<T> type, JsonReader.Token expected) {
        int i10 = this.stackSize;
        Object obj = i10 != 0 ? this.stack[i10 - 1] : null;
        if (type.isInstance(obj)) {
            return type.cast(obj);
        }
        if (obj == null && expected == JsonReader.Token.NULL) {
            return null;
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, expected);
        }
        throw new IllegalStateException("JsonReader is closed");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonValueReader(@NotNull JsonValueReader copyFrom) {
        super(copyFrom, null);
        Intrinsics.checkNotNullParameter(copyFrom, "copyFrom");
        this.stack = (Object[]) copyFrom.stack.clone();
        int i10 = this.stackSize;
        for (int i11 = 0; i11 < i10; i11++) {
            Object[] objArr = this.stack;
            Object obj = objArr[i11];
            if (obj instanceof JsonIterator) {
                objArr[i11] = ((JsonIterator) obj).m4884clone();
            }
        }
    }
}
