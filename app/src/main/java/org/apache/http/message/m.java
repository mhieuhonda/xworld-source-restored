package org.apache.http.message;

import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface m {
    CharArrayBuffer formatElements(CharArrayBuffer charArrayBuffer, org.apache.http.e[] eVarArr, boolean z10);

    CharArrayBuffer formatHeaderElement(CharArrayBuffer charArrayBuffer, org.apache.http.e eVar, boolean z10);

    CharArrayBuffer formatNameValuePair(CharArrayBuffer charArrayBuffer, t tVar, boolean z10);

    CharArrayBuffer formatParameters(CharArrayBuffer charArrayBuffer, t[] tVarArr, boolean z10);
}
