package com.airbnb.lottie.parser.moshi;

import fe.d;
import fe.f;
import fe.t0;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f17417g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17419b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f17420c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f17421d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17423f;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f17424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t0 f17425b;

        public a(String[] strArr, t0 t0Var) {
            this.f17424a = strArr;
            this.f17425b = t0Var;
        }

        public static a of(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                d dVar = new d();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    JsonReader.c(dVar, strArr[i10]);
                    dVar.readByte();
                    byteStringArr[i10] = dVar.readByteString();
                }
                return new a((String[]) strArr.clone(), t0.of(byteStringArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f17417g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f17417g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(fe.e r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.JsonReader.f17417g
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.writeUtf8(r8, r4, r3)
        L2e:
            r7.writeUtf8(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.writeUtf8(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.c(fe.e, java.lang.String):void");
    }

    public static JsonReader of(f fVar) {
        return new b(fVar);
    }

    public final void b(int i10) {
        int i11 = this.f17418a;
        int[] iArr = this.f17419b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f17419b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f17420c;
            this.f17420c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f17421d;
            this.f17421d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f17419b;
        int i12 = this.f17418a;
        this.f17418a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract void beginArray() throws IOException;

    public abstract void beginObject() throws IOException;

    public final JsonEncodingException d(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    public abstract void endArray() throws IOException;

    public abstract void endObject() throws IOException;

    public final String getPath() {
        return com.airbnb.lottie.parser.moshi.a.a(this.f17418a, this.f17419b, this.f17420c, this.f17421d);
    }

    public abstract boolean hasNext() throws IOException;

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract String nextName() throws IOException;

    public abstract String nextString() throws IOException;

    public abstract Token peek() throws IOException;

    public abstract int selectName(a aVar) throws IOException;

    public abstract void skipName() throws IOException;

    public abstract void skipValue() throws IOException;
}
