package org.apache.http.message;

import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.v;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public interface o {
    CharArrayBuffer appendProtocolVersion(CharArrayBuffer charArrayBuffer, ProtocolVersion protocolVersion);

    CharArrayBuffer formatHeader(CharArrayBuffer charArrayBuffer, org.apache.http.d dVar);

    CharArrayBuffer formatRequestLine(CharArrayBuffer charArrayBuffer, v vVar);

    CharArrayBuffer formatStatusLine(CharArrayBuffer charArrayBuffer, w wVar);
}
