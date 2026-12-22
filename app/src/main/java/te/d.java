package te;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.http.e;
import org.apache.http.entity.ContentType;
import org.apache.http.k;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.q;
import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static final String CONTENT_TYPE = "application/x-www-form-urlencoded";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BitSet f46069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f46070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BitSet f46071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BitSet f46072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BitSet f46073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BitSet f46074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BitSet f46075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BitSet f46076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BitSet f46077i;

    static {
        BitSet bitSet = new BitSet(256);
        f46069a = bitSet;
        bitSet.set(47);
        f46070b = new BitSet(256);
        f46071c = new BitSet(256);
        f46072d = new BitSet(256);
        f46073e = new BitSet(256);
        f46074f = new BitSet(256);
        f46075g = new BitSet(256);
        f46076h = new BitSet(256);
        f46077i = new BitSet(256);
        for (int i10 = 97; i10 <= 122; i10++) {
            f46070b.set(i10);
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            f46070b.set(i11);
        }
        for (int i12 = 48; i12 <= 57; i12++) {
            f46070b.set(i12);
        }
        BitSet bitSet2 = f46070b;
        bitSet2.set(95);
        bitSet2.set(45);
        bitSet2.set(46);
        bitSet2.set(42);
        f46076h.or(bitSet2);
        bitSet2.set(33);
        bitSet2.set(WebSocketProtocol.PAYLOAD_SHORT);
        bitSet2.set(39);
        bitSet2.set(40);
        bitSet2.set(41);
        BitSet bitSet3 = f46071c;
        bitSet3.set(44);
        bitSet3.set(59);
        bitSet3.set(58);
        bitSet3.set(36);
        bitSet3.set(38);
        bitSet3.set(43);
        bitSet3.set(61);
        BitSet bitSet4 = f46072d;
        bitSet4.or(bitSet2);
        bitSet4.or(bitSet3);
        BitSet bitSet5 = f46073e;
        bitSet5.or(bitSet2);
        bitSet5.set(59);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        BitSet bitSet6 = f46077i;
        bitSet6.or(bitSet5);
        bitSet6.set(47);
        BitSet bitSet7 = f46075g;
        bitSet7.set(59);
        bitSet7.set(47);
        bitSet7.set(63);
        bitSet7.set(58);
        bitSet7.set(64);
        bitSet7.set(38);
        bitSet7.set(61);
        bitSet7.set(43);
        bitSet7.set(36);
        bitSet7.set(44);
        bitSet7.set(91);
        bitSet7.set(93);
        BitSet bitSet8 = f46074f;
        bitSet8.or(bitSet7);
        bitSet8.or(bitSet2);
    }

    public static List a() {
        return new ArrayList(0);
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return null;
        }
        return j(str, str2 != null ? Charset.forName(str2) : org.apache.http.b.UTF_8, true);
    }

    public static String c(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return j(str, charset, true);
    }

    public static String d(String str, Charset charset) {
        return k(str, charset, f46074f, false);
    }

    public static String e(String str, Charset charset) {
        return k(str, charset, f46072d, false);
    }

    public static String f(String str, String str2) {
        if (str == null) {
            return null;
        }
        return k(str, str2 != null ? Charset.forName(str2) : org.apache.http.b.UTF_8, f46076h, true);
    }

    public static String format(List<? extends t> list, String str) {
        return format(list, '&', str);
    }

    public static String formatSegments(Iterable<String> iterable, Charset charset) {
        jf.a.notNull(iterable, "Segments");
        StringBuilder sb2 = new StringBuilder();
        for (String str : iterable) {
            sb2.append('/');
            sb2.append(k(str, charset, f46073e, false));
        }
        return sb2.toString();
    }

    public static String g(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return k(str, charset, f46076h, true);
    }

    public static List h(CharSequence charSequence) {
        return i(charSequence, f46069a);
    }

    public static List i(CharSequence charSequence, BitSet bitSet) {
        q qVar = new q(0, charSequence.length());
        if (qVar.atEnd()) {
            return Collections.EMPTY_LIST;
        }
        if (bitSet.get(charSequence.charAt(qVar.getPos()))) {
            qVar.updatePos(qVar.getPos() + 1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        while (!qVar.atEnd()) {
            char cCharAt = charSequence.charAt(qVar.getPos());
            if (bitSet.get(cCharAt)) {
                arrayList.add(sb2.toString());
                sb2.setLength(0);
            } else {
                sb2.append(cCharAt);
            }
            qVar.updatePos(qVar.getPos() + 1);
        }
        arrayList.add(sb2.toString());
        return arrayList;
    }

    public static boolean isEncoded(k kVar) {
        jf.a.notNull(kVar, "HTTP entity");
        org.apache.http.d contentType = kVar.getContentType();
        if (contentType != null) {
            e[] elements = contentType.getElements();
            if (elements.length > 0) {
                return elements[0].getName().equalsIgnoreCase("application/x-www-form-urlencoded");
            }
        }
        return false;
    }

    public static String j(String str, Charset charset, boolean z10) {
        if (str == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        while (charBufferWrap.hasRemaining()) {
            char c10 = charBufferWrap.get();
            if (c10 == '%' && charBufferWrap.remaining() >= 2) {
                char c11 = charBufferWrap.get();
                char c12 = charBufferWrap.get();
                int iDigit = Character.digit(c11, 16);
                int iDigit2 = Character.digit(c12, 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    byteBufferAllocate.put((byte) 37);
                    byteBufferAllocate.put((byte) c11);
                    byteBufferAllocate.put((byte) c12);
                } else {
                    byteBufferAllocate.put((byte) ((iDigit << 4) + iDigit2));
                }
            } else if (z10 && c10 == '+') {
                byteBufferAllocate.put((byte) 32);
            } else {
                byteBufferAllocate.put((byte) c10);
            }
        }
        byteBufferAllocate.flip();
        return charset.decode(byteBufferAllocate).toString();
    }

    public static String k(String str, Charset charset, BitSet bitSet, boolean z10) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ByteBuffer byteBufferEncode = charset.encode(str);
        while (byteBufferEncode.hasRemaining()) {
            byte b10 = byteBufferEncode.get();
            int i10 = b10 & 255;
            if (bitSet.get(i10)) {
                sb2.append((char) i10);
            } else if (z10 && i10 == 32) {
                sb2.append('+');
            } else {
                sb2.append("%");
                char upperCase = Character.toUpperCase(Character.forDigit((i10 >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(b10 & Ascii.SI, 16));
                sb2.append(upperCase);
                sb2.append(upperCase2);
            }
        }
        return sb2.toString();
    }

    @Deprecated
    public static List<t> parse(URI uri, String str) {
        return parse(uri, str != null ? Charset.forName(str) : null);
    }

    public static List<String> parsePathSegments(CharSequence charSequence, Charset charset) {
        jf.a.notNull(charSequence, "Char sequence");
        List<String> listH = h(charSequence);
        for (int i10 = 0; i10 < listH.size(); i10++) {
            listH.set(i10, j(listH.get(i10), charset != null ? charset : org.apache.http.b.UTF_8, false));
        }
        return listH;
    }

    public static String format(List<? extends t> list, char c10, String str) {
        StringBuilder sb2 = new StringBuilder();
        for (t tVar : list) {
            String strF = f(tVar.getName(), str);
            String strF2 = f(tVar.getValue(), str);
            if (sb2.length() > 0) {
                sb2.append(c10);
            }
            sb2.append(strF);
            if (strF2 != null) {
                sb2.append("=");
                sb2.append(strF2);
            }
        }
        return sb2.toString();
    }

    public static List<t> parse(URI uri, Charset charset) {
        jf.a.notNull(uri, "URI");
        String rawQuery = uri.getRawQuery();
        return (rawQuery == null || rawQuery.isEmpty()) ? a() : parse(rawQuery, charset);
    }

    public static List<String> parsePathSegments(CharSequence charSequence) {
        return parsePathSegments(charSequence, org.apache.http.b.UTF_8);
    }

    public static String formatSegments(String... strArr) {
        return formatSegments(Arrays.asList(strArr), org.apache.http.b.UTF_8);
    }

    public static List<t> parse(k kVar) throws IOException {
        jf.a.notNull(kVar, "HTTP entity");
        ContentType contentType = ContentType.get(kVar);
        if (contentType != null && contentType.getMimeType().equalsIgnoreCase("application/x-www-form-urlencoded")) {
            long contentLength = kVar.getContentLength();
            jf.a.check(contentLength <= 2147483647L, "HTTP entity is too large");
            Charset charset = contentType.getCharset() != null ? contentType.getCharset() : org.apache.http.protocol.e.DEF_CONTENT_CHARSET;
            InputStream content = kVar.getContent();
            if (content == null) {
                return a();
            }
            try {
                CharArrayBuffer charArrayBuffer = new CharArrayBuffer(contentLength > 0 ? (int) contentLength : 1024);
                InputStreamReader inputStreamReader = new InputStreamReader(content, charset);
                char[] cArr = new char[1024];
                while (true) {
                    int i10 = inputStreamReader.read(cArr);
                    if (i10 == -1) {
                        break;
                    }
                    charArrayBuffer.append(cArr, 0, i10);
                }
                content.close();
                return charArrayBuffer.isEmpty() ? a() : parse(charArrayBuffer, charset, '&');
            } catch (Throwable th2) {
                content.close();
                throw th2;
            }
        }
        return a();
    }

    public static String format(Iterable<? extends t> iterable, Charset charset) {
        return format(iterable, '&', charset);
    }

    public static String format(Iterable<? extends t> iterable, char c10, Charset charset) {
        jf.a.notNull(iterable, "Parameters");
        StringBuilder sb2 = new StringBuilder();
        for (t tVar : iterable) {
            String strG = g(tVar.getName(), charset);
            String strG2 = g(tVar.getValue(), charset);
            if (sb2.length() > 0) {
                sb2.append(c10);
            }
            sb2.append(strG);
            if (strG2 != null) {
                sb2.append("=");
                sb2.append(strG2);
            }
        }
        return sb2.toString();
    }

    @Deprecated
    public static void parse(List<t> list, Scanner scanner, String str) {
        parse(list, scanner, "[&;]", str);
    }

    @Deprecated
    public static void parse(List<t> list, Scanner scanner, String str, String str2) {
        String strB;
        String strB2;
        scanner.useDelimiter(str);
        while (scanner.hasNext()) {
            String next = scanner.next();
            int iIndexOf = next.indexOf("=");
            if (iIndexOf != -1) {
                strB = b(next.substring(0, iIndexOf).trim(), str2);
                strB2 = b(next.substring(iIndexOf + 1).trim(), str2);
            } else {
                strB = b(next.trim(), str2);
                strB2 = null;
            }
            list.add(new BasicNameValuePair(strB, strB2));
        }
    }

    public static List<t> parse(String str, Charset charset) {
        if (str == null) {
            return a();
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        return parse(charArrayBuffer, charset, '&', ';');
    }

    public static List<t> parse(String str, Charset charset, char... cArr) {
        if (str == null) {
            return a();
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        return parse(charArrayBuffer, charset, cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<org.apache.http.t> parse(org.apache.http.util.CharArrayBuffer r7, java.nio.charset.Charset r8, char... r9) {
        /*
            java.lang.String r0 = "Char array buffer"
            jf.a.notNull(r7, r0)
            org.apache.http.message.r r0 = org.apache.http.message.r.INSTANCE
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>()
            int r2 = r9.length
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r2) goto L19
            char r5 = r9[r4]
            r1.set(r5)
            int r4 = r4 + 1
            goto Lf
        L19:
            org.apache.http.message.q r9 = new org.apache.http.message.q
            int r2 = r7.length()
            r9.<init>(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L27:
            boolean r3 = r9.atEnd()
            if (r3 != 0) goto L7e
            r3 = 61
            r1.set(r3)
            java.lang.String r4 = r0.parseToken(r7, r9, r1)
            boolean r5 = r9.atEnd()
            if (r5 != 0) goto L66
            int r5 = r9.getPos()
            char r5 = r7.charAt(r5)
            int r6 = r9.getPos()
            int r6 = r6 + 1
            r9.updatePos(r6)
            if (r5 != r3) goto L66
            r1.clear(r3)
            java.lang.String r3 = r0.parseToken(r7, r9, r1)
            boolean r5 = r9.atEnd()
            if (r5 != 0) goto L67
            int r5 = r9.getPos()
            int r5 = r5 + 1
            r9.updatePos(r5)
            goto L67
        L66:
            r3 = 0
        L67:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L27
            org.apache.http.message.BasicNameValuePair r5 = new org.apache.http.message.BasicNameValuePair
            java.lang.String r4 = c(r4, r8)
            java.lang.String r3 = c(r3, r8)
            r5.<init>(r4, r3)
            r2.add(r5)
            goto L27
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: te.d.parse(org.apache.http.util.CharArrayBuffer, java.nio.charset.Charset, char[]):java.util.List");
    }
}
