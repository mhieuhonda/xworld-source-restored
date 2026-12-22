package org.apache.http.message;

import org.apache.http.HttpVersion;
import org.apache.http.ParseException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.v;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class j implements p {

    @Deprecated
    public static final j DEFAULT = new j();
    public static final j INSTANCE = new j();
    protected final ProtocolVersion protocol;

    public j(ProtocolVersion protocolVersion) {
        this.protocol = protocolVersion == null ? HttpVersion.HTTP_1_1 : protocolVersion;
    }

    public static org.apache.http.d parseHeader(String str, p pVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        if (pVar == null) {
            pVar = INSTANCE;
        }
        return pVar.parseHeader(charArrayBuffer);
    }

    public static ProtocolVersion parseProtocolVersion(String str, p pVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (pVar == null) {
            pVar = INSTANCE;
        }
        return pVar.parseProtocolVersion(charArrayBuffer, qVar);
    }

    public static v parseRequestLine(String str, p pVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (pVar == null) {
            pVar = INSTANCE;
        }
        return pVar.parseRequestLine(charArrayBuffer, qVar);
    }

    public static w parseStatusLine(String str, p pVar) throws ParseException {
        jf.a.notNull(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        q qVar = new q(0, str.length());
        if (pVar == null) {
            pVar = INSTANCE;
        }
        return pVar.parseStatusLine(charArrayBuffer, qVar);
    }

    public ProtocolVersion createProtocolVersion(int i10, int i11) {
        return this.protocol.forVersion(i10, i11);
    }

    public v createRequestLine(String str, String str2, ProtocolVersion protocolVersion) {
        return new BasicRequestLine(str, str2, protocolVersion);
    }

    public w createStatusLine(ProtocolVersion protocolVersion, int i10, String str) {
        return new BasicStatusLine(protocolVersion, i10, str);
    }

    @Override // org.apache.http.message.p
    public boolean hasProtocolVersion(CharArrayBuffer charArrayBuffer, q qVar) {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        int pos = qVar.getPos();
        String protocol = this.protocol.getProtocol();
        int length = protocol.length();
        if (charArrayBuffer.length() < length + 4) {
            return false;
        }
        if (pos < 0) {
            pos = (charArrayBuffer.length() - 4) - length;
        } else if (pos == 0) {
            while (pos < charArrayBuffer.length() && org.apache.http.protocol.e.isWhitespace(charArrayBuffer.charAt(pos))) {
                pos++;
            }
        }
        int i10 = pos + length;
        if (i10 + 4 > charArrayBuffer.length()) {
            return false;
        }
        boolean z10 = true;
        for (int i11 = 0; z10 && i11 < length; i11++) {
            z10 = charArrayBuffer.charAt(pos + i11) == protocol.charAt(i11);
        }
        return z10 ? charArrayBuffer.charAt(i10) == '/' : z10;
    }

    public void skipWhitespace(CharArrayBuffer charArrayBuffer, q qVar) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        while (pos < upperBound && org.apache.http.protocol.e.isWhitespace(charArrayBuffer.charAt(pos))) {
            pos++;
        }
        qVar.updatePos(pos);
    }

    public j() {
        this(null);
    }

    @Override // org.apache.http.message.p
    public org.apache.http.d parseHeader(CharArrayBuffer charArrayBuffer) throws ParseException {
        return new BufferedHeader(charArrayBuffer);
    }

    @Override // org.apache.http.message.p
    public ProtocolVersion parseProtocolVersion(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        String protocol = this.protocol.getProtocol();
        int length = protocol.length();
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        skipWhitespace(charArrayBuffer, qVar);
        int pos2 = qVar.getPos();
        int i10 = pos2 + length;
        if (i10 + 4 > upperBound) {
            throw new ParseException("Not a valid protocol version: " + charArrayBuffer.substring(pos, upperBound));
        }
        boolean z10 = true;
        for (int i11 = 0; z10 && i11 < length; i11++) {
            z10 = charArrayBuffer.charAt(pos2 + i11) == protocol.charAt(i11);
        }
        if (z10) {
            z10 = charArrayBuffer.charAt(i10) == '/';
        }
        if (!z10) {
            throw new ParseException("Not a valid protocol version: " + charArrayBuffer.substring(pos, upperBound));
        }
        int i12 = pos2 + length + 1;
        int iIndexOf = charArrayBuffer.indexOf(46, i12, upperBound);
        if (iIndexOf != -1) {
            try {
                int i13 = Integer.parseInt(charArrayBuffer.substringTrimmed(i12, iIndexOf));
                int i14 = iIndexOf + 1;
                int iIndexOf2 = charArrayBuffer.indexOf(32, i14, upperBound);
                if (iIndexOf2 == -1) {
                    iIndexOf2 = upperBound;
                }
                try {
                    int i15 = Integer.parseInt(charArrayBuffer.substringTrimmed(i14, iIndexOf2));
                    qVar.updatePos(iIndexOf2);
                    return createProtocolVersion(i13, i15);
                } catch (NumberFormatException unused) {
                    throw new ParseException("Invalid protocol minor version number: " + charArrayBuffer.substring(pos, upperBound));
                }
            } catch (NumberFormatException unused2) {
                throw new ParseException("Invalid protocol major version number: " + charArrayBuffer.substring(pos, upperBound));
            }
        }
        throw new ParseException("Invalid protocol version number: " + charArrayBuffer.substring(pos, upperBound));
    }

    @Override // org.apache.http.message.p
    public v parseRequestLine(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        try {
            skipWhitespace(charArrayBuffer, qVar);
            int pos2 = qVar.getPos();
            int iIndexOf = charArrayBuffer.indexOf(32, pos2, upperBound);
            if (iIndexOf < 0) {
                throw new ParseException("Invalid request line: " + charArrayBuffer.substring(pos, upperBound));
            }
            String strSubstringTrimmed = charArrayBuffer.substringTrimmed(pos2, iIndexOf);
            qVar.updatePos(iIndexOf);
            skipWhitespace(charArrayBuffer, qVar);
            int pos3 = qVar.getPos();
            int iIndexOf2 = charArrayBuffer.indexOf(32, pos3, upperBound);
            if (iIndexOf2 < 0) {
                throw new ParseException("Invalid request line: " + charArrayBuffer.substring(pos, upperBound));
            }
            String strSubstringTrimmed2 = charArrayBuffer.substringTrimmed(pos3, iIndexOf2);
            qVar.updatePos(iIndexOf2);
            ProtocolVersion protocolVersion = parseProtocolVersion(charArrayBuffer, qVar);
            skipWhitespace(charArrayBuffer, qVar);
            if (!qVar.atEnd()) {
                throw new ParseException("Invalid request line: " + charArrayBuffer.substring(pos, upperBound));
            }
            return createRequestLine(strSubstringTrimmed, strSubstringTrimmed2, protocolVersion);
        } catch (IndexOutOfBoundsException unused) {
            throw new ParseException("Invalid request line: " + charArrayBuffer.substring(pos, upperBound));
        }
    }

    @Override // org.apache.http.message.p
    public w parseStatusLine(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException {
        String strSubstringTrimmed;
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        jf.a.notNull(qVar, "Parser cursor");
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        try {
            ProtocolVersion protocolVersion = parseProtocolVersion(charArrayBuffer, qVar);
            skipWhitespace(charArrayBuffer, qVar);
            int pos2 = qVar.getPos();
            int iIndexOf = charArrayBuffer.indexOf(32, pos2, upperBound);
            if (iIndexOf < 0) {
                iIndexOf = upperBound;
            }
            String strSubstringTrimmed2 = charArrayBuffer.substringTrimmed(pos2, iIndexOf);
            for (int i10 = 0; i10 < strSubstringTrimmed2.length(); i10++) {
                if (!Character.isDigit(strSubstringTrimmed2.charAt(i10))) {
                    throw new ParseException("Status line contains invalid status code: " + charArrayBuffer.substring(pos, upperBound));
                }
            }
            try {
                int i11 = Integer.parseInt(strSubstringTrimmed2);
                if (iIndexOf < upperBound) {
                    strSubstringTrimmed = charArrayBuffer.substringTrimmed(iIndexOf, upperBound);
                } else {
                    strSubstringTrimmed = "";
                }
                return createStatusLine(protocolVersion, i11, strSubstringTrimmed);
            } catch (NumberFormatException unused) {
                throw new ParseException("Status line contains invalid status code: " + charArrayBuffer.substring(pos, upperBound));
            }
        } catch (IndexOutOfBoundsException unused2) {
            throw new ParseException("Invalid status line: " + charArrayBuffer.substring(pos, upperBound));
        }
    }
}
