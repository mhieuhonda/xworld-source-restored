package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.m;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements m {
    public static final Version VERSION = com.fasterxml.jackson.core.util.k.parseVersion("2.13.3", "com.fasterxml.jackson.core", "jackson-core");

    @Override // com.fasterxml.jackson.core.m
    public Version version() {
        return VERSION;
    }
}
