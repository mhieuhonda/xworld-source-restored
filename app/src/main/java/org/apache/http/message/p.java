package org.apache.http.message;

import org.apache.http.ParseException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.v;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public interface p {
    boolean hasProtocolVersion(CharArrayBuffer charArrayBuffer, q qVar);

    org.apache.http.d parseHeader(CharArrayBuffer charArrayBuffer) throws ParseException;

    ProtocolVersion parseProtocolVersion(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;

    v parseRequestLine(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;

    w parseStatusLine(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;
}
