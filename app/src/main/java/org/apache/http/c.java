package org.apache.http;

import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends d {
    CharArrayBuffer getBuffer();

    @Override // org.apache.http.d
    /* synthetic */ e[] getElements() throws ParseException;

    @Override // org.apache.http.d, org.apache.http.t
    /* synthetic */ String getName();

    @Override // org.apache.http.d, org.apache.http.t
    /* synthetic */ String getValue();

    int getValuePos();
}
