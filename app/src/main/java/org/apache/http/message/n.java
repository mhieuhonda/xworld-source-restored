package org.apache.http.message;

import org.apache.http.ParseException;
import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface n {
    org.apache.http.e[] parseElements(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;

    org.apache.http.e parseHeaderElement(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;

    t parseNameValuePair(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;

    t[] parseParameters(CharArrayBuffer charArrayBuffer, q qVar) throws ParseException;
}
