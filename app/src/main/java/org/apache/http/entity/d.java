package org.apache.http.entity;

import org.apache.http.HttpException;
import org.apache.http.n;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    public static final int CHUNKED = -2;
    public static final int IDENTITY = -1;

    long determineLength(n nVar) throws HttpException;
}
