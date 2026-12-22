package org.apache.http.message;

import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.v;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class i implements o {

    @Deprecated
    public static final i DEFAULT = new i();
    public static final i INSTANCE = new i();

    public static String formatHeader(org.apache.http.d dVar, o oVar) {
        if (oVar == null) {
            oVar = INSTANCE;
        }
        return oVar.formatHeader(null, dVar).toString();
    }

    public static String formatProtocolVersion(ProtocolVersion protocolVersion, o oVar) {
        if (oVar == null) {
            oVar = INSTANCE;
        }
        return oVar.appendProtocolVersion(null, protocolVersion).toString();
    }

    public static String formatRequestLine(v vVar, o oVar) {
        if (oVar == null) {
            oVar = INSTANCE;
        }
        return oVar.formatRequestLine(null, vVar).toString();
    }

    public static String formatStatusLine(w wVar, o oVar) {
        if (oVar == null) {
            oVar = INSTANCE;
        }
        return oVar.formatStatusLine(null, wVar).toString();
    }

    @Override // org.apache.http.message.o
    public CharArrayBuffer appendProtocolVersion(CharArrayBuffer charArrayBuffer, ProtocolVersion protocolVersion) {
        jf.a.notNull(protocolVersion, "Protocol version");
        int iEstimateProtocolVersionLen = estimateProtocolVersionLen(protocolVersion);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(iEstimateProtocolVersionLen);
        } else {
            charArrayBuffer.ensureCapacity(iEstimateProtocolVersionLen);
        }
        charArrayBuffer.append(protocolVersion.getProtocol());
        charArrayBuffer.append('/');
        charArrayBuffer.append(Integer.toString(protocolVersion.getMajor()));
        charArrayBuffer.append(he.e.EXTENSION_SEPARATOR);
        charArrayBuffer.append(Integer.toString(protocolVersion.getMinor()));
        return charArrayBuffer;
    }

    public void doFormatHeader(CharArrayBuffer charArrayBuffer, org.apache.http.d dVar) {
        String name = dVar.getName();
        String value = dVar.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        charArrayBuffer.ensureCapacity(length);
        charArrayBuffer.append(name);
        charArrayBuffer.append(": ");
        if (value != null) {
            charArrayBuffer.ensureCapacity(charArrayBuffer.length() + value.length());
            for (int i10 = 0; i10 < value.length(); i10++) {
                char cCharAt = value.charAt(i10);
                if (cCharAt == '\r' || cCharAt == '\n' || cCharAt == '\f' || cCharAt == 11) {
                    cCharAt = r.SP;
                }
                charArrayBuffer.append(cCharAt);
            }
        }
    }

    public void doFormatRequestLine(CharArrayBuffer charArrayBuffer, v vVar) {
        String method = vVar.getMethod();
        String uri = vVar.getUri();
        charArrayBuffer.ensureCapacity(method.length() + 1 + uri.length() + 1 + estimateProtocolVersionLen(vVar.getProtocolVersion()));
        charArrayBuffer.append(method);
        charArrayBuffer.append(r.SP);
        charArrayBuffer.append(uri);
        charArrayBuffer.append(r.SP);
        appendProtocolVersion(charArrayBuffer, vVar.getProtocolVersion());
    }

    public void doFormatStatusLine(CharArrayBuffer charArrayBuffer, w wVar) {
        int iEstimateProtocolVersionLen = estimateProtocolVersionLen(wVar.getProtocolVersion()) + 5;
        String reasonPhrase = wVar.getReasonPhrase();
        if (reasonPhrase != null) {
            iEstimateProtocolVersionLen += reasonPhrase.length();
        }
        charArrayBuffer.ensureCapacity(iEstimateProtocolVersionLen);
        appendProtocolVersion(charArrayBuffer, wVar.getProtocolVersion());
        charArrayBuffer.append(r.SP);
        charArrayBuffer.append(Integer.toString(wVar.getStatusCode()));
        charArrayBuffer.append(r.SP);
        if (reasonPhrase != null) {
            charArrayBuffer.append(reasonPhrase);
        }
    }

    public int estimateProtocolVersionLen(ProtocolVersion protocolVersion) {
        return protocolVersion.getProtocol().length() + 4;
    }

    public CharArrayBuffer initBuffer(CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            return new CharArrayBuffer(64);
        }
        charArrayBuffer.clear();
        return charArrayBuffer;
    }

    @Override // org.apache.http.message.o
    public CharArrayBuffer formatHeader(CharArrayBuffer charArrayBuffer, org.apache.http.d dVar) {
        jf.a.notNull(dVar, "Header");
        if (dVar instanceof org.apache.http.c) {
            return ((org.apache.http.c) dVar).getBuffer();
        }
        CharArrayBuffer charArrayBufferInitBuffer = initBuffer(charArrayBuffer);
        doFormatHeader(charArrayBufferInitBuffer, dVar);
        return charArrayBufferInitBuffer;
    }

    @Override // org.apache.http.message.o
    public CharArrayBuffer formatRequestLine(CharArrayBuffer charArrayBuffer, v vVar) {
        jf.a.notNull(vVar, "Request line");
        CharArrayBuffer charArrayBufferInitBuffer = initBuffer(charArrayBuffer);
        doFormatRequestLine(charArrayBufferInitBuffer, vVar);
        return charArrayBufferInitBuffer;
    }

    @Override // org.apache.http.message.o
    public CharArrayBuffer formatStatusLine(CharArrayBuffer charArrayBuffer, w wVar) {
        jf.a.notNull(wVar, "Status line");
        CharArrayBuffer charArrayBufferInitBuffer = initBuffer(charArrayBuffer);
        doFormatStatusLine(charArrayBufferInitBuffer, wVar);
        return charArrayBufferInitBuffer;
    }
}
