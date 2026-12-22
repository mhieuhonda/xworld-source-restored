package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.m;
import com.fasterxml.jackson.core.util.k;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements m {
    public static final Version VERSION = k.parseVersion("2.13.3", "com.fasterxml.jackson.core", "jackson-databind");

    @Override // com.fasterxml.jackson.core.m
    public Version version() {
        return VERSION;
    }
}
