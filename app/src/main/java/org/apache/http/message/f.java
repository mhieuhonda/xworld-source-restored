package org.apache.http.message;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.ParseException;
import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class f implements n {

    @Deprecated
    public static final f DEFAULT = new f();
    public static final f INSTANCE = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f34926b = r.INIT_BITSET(61, 59, 44);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BitSet f34927c = r.INIT_BITSET(59, 44);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34928a = r.INSTANCE;

    public static org.apache.http.e[] parseElements(String str, n nVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (nVar == null) {
            nVar = INSTANCE;
        }
        return nVar.parseElements(charArrayBuffer, qVar);
    }

    public static org.apache.http.e parseHeaderElement(String str, n nVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (nVar == null) {
            nVar = INSTANCE;
        }
        return nVar.parseHeaderElement(charArrayBuffer, qVar);
    }

    public static t parseNameValuePair(String str, n nVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (nVar == null) {
            nVar = INSTANCE;
        }
        return nVar.parseNameValuePair(charArrayBuffer, qVar);
    }

    public static t[] parseParameters(String str, n nVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (nVar == null) {
            nVar = INSTANCE;
        }
        return nVar.parseParameters(charArrayBuffer, qVar);
    }

    public org.apache.http.e createHeaderElement(String str, String str2, t[] tVarArr) {
        return new b(str, str2, tVarArr);
    }

    public t createNameValuePair(String str, String str2) {
        return new BasicNameValuePair(str, str2);
    }

    @Override // org.apache.http.message.n
    public org.apache.http.e[] parseElements(CharArrayBuffer charArrayBuffer, q qVar) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        ArrayList arrayList = new ArrayList();
        while (!qVar.atEnd()) {
            org.apache.http.e headerElement = parseHeaderElement(charArrayBuffer, qVar);
            if (!headerElement.getName().isEmpty() || headerElement.getValue() != null) {
                arrayList.add(headerElement);
            }
        }
        return (org.apache.http.e[]) arrayList.toArray(new org.apache.http.e[arrayList.size()]);
    }

    @Override // org.apache.http.message.n
    public org.apache.http.e parseHeaderElement(CharArrayBuffer charArrayBuffer, q qVar) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        t nameValuePair = parseNameValuePair(charArrayBuffer, qVar);
        return createHeaderElement(nameValuePair.getName(), nameValuePair.getValue(), (qVar.atEnd() || charArrayBuffer.charAt(qVar.getPos() + (-1)) == ',') ? null : parseParameters(charArrayBuffer, qVar));
    }

    @Override // org.apache.http.message.n
    public t parseNameValuePair(CharArrayBuffer charArrayBuffer, q qVar) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        String token = this.f34928a.parseToken(charArrayBuffer, qVar, f34926b);
        if (qVar.atEnd()) {
            return new BasicNameValuePair(token, null);
        }
        char cCharAt = charArrayBuffer.charAt(qVar.getPos());
        qVar.updatePos(qVar.getPos() + 1);
        if (cCharAt != '=') {
            return createNameValuePair(token, null);
        }
        String value = this.f34928a.parseValue(charArrayBuffer, qVar, f34927c);
        if (!qVar.atEnd()) {
            qVar.updatePos(qVar.getPos() + 1);
        }
        return createNameValuePair(token, value);
    }

    @Override // org.apache.http.message.n
    public t[] parseParameters(CharArrayBuffer charArrayBuffer, q qVar) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        this.f34928a.skipWhiteSpace(charArrayBuffer, qVar);
        ArrayList arrayList = new ArrayList();
        while (!qVar.atEnd()) {
            arrayList.add(parseNameValuePair(charArrayBuffer, qVar));
            if (charArrayBuffer.charAt(qVar.getPos() - 1) == ',') {
                break;
            }
        }
        return (t[]) arrayList.toArray(new t[arrayList.size()]);
    }

    @Deprecated
    public t parseNameValuePair(CharArrayBuffer charArrayBuffer, q qVar, char[] cArr) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        BitSet bitSet = new BitSet();
        if (cArr != null) {
            for (char c10 : cArr) {
                bitSet.set(c10);
            }
        }
        bitSet.set(61);
        String token = this.f34928a.parseToken(charArrayBuffer, qVar, bitSet);
        if (qVar.atEnd()) {
            return new BasicNameValuePair(token, null);
        }
        char cCharAt = charArrayBuffer.charAt(qVar.getPos());
        qVar.updatePos(qVar.getPos() + 1);
        if (cCharAt != '=') {
            return createNameValuePair(token, null);
        }
        bitSet.clear(61);
        String value = this.f34928a.parseValue(charArrayBuffer, qVar, bitSet);
        if (!qVar.atEnd()) {
            qVar.updatePos(qVar.getPos() + 1);
        }
        return createNameValuePair(token, value);
    }
}
