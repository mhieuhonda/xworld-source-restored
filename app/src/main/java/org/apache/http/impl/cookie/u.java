package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.ParseException;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class u {
    public static final u DEFAULT = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f34820b = org.apache.http.message.r.INIT_BITSET(61, 59);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BitSet f34821c = org.apache.http.message.r.INIT_BITSET(59);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.message.r f34822a = org.apache.http.message.r.INSTANCE;

    public final org.apache.http.t a(CharArrayBuffer charArrayBuffer, org.apache.http.message.q qVar) {
        String token = this.f34822a.parseToken(charArrayBuffer, qVar, f34820b);
        if (qVar.atEnd()) {
            return new BasicNameValuePair(token, null);
        }
        char cCharAt = charArrayBuffer.charAt(qVar.getPos());
        qVar.updatePos(qVar.getPos() + 1);
        if (cCharAt != '=') {
            return new BasicNameValuePair(token, null);
        }
        String token2 = this.f34822a.parseToken(charArrayBuffer, qVar, f34821c);
        if (!qVar.atEnd()) {
            qVar.updatePos(qVar.getPos() + 1);
        }
        return new BasicNameValuePair(token, token2);
    }

    public org.apache.http.e parseHeader(CharArrayBuffer charArrayBuffer, org.apache.http.message.q qVar) throws ParseException {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        org.apache.http.t tVarA = a(charArrayBuffer, qVar);
        ArrayList arrayList = new ArrayList();
        while (!qVar.atEnd()) {
            arrayList.add(a(charArrayBuffer, qVar));
        }
        return new org.apache.http.message.b(tVarA.getName(), tVarA.getValue(), (org.apache.http.t[]) arrayList.toArray(new org.apache.http.t[arrayList.size()]));
    }
}
