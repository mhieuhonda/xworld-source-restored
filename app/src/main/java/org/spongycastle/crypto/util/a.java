package org.spongycastle.crypto.util;

import lh.b;
import org.spongycastle.crypto.digests.e;
import org.spongycastle.crypto.digests.f;
import org.spongycastle.crypto.digests.g;
import org.spongycastle.crypto.digests.h;
import org.spongycastle.crypto.digests.i;
import org.spongycastle.crypto.digests.j;
import org.spongycastle.crypto.digests.k;
import org.spongycastle.crypto.l;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static l createMD5() {
        return new e();
    }

    public static l createSHA1() {
        return new f();
    }

    public static l createSHA224() {
        return new g();
    }

    public static l createSHA256() {
        return new h();
    }

    public static l createSHA384() {
        return new i();
    }

    public static l createSHA3_224() {
        return new j(224);
    }

    public static l createSHA3_256() {
        return new j(256);
    }

    public static l createSHA3_384() {
        return new j(b.KyberPolyBytes);
    }

    public static l createSHA3_512() {
        return new j(512);
    }

    public static l createSHA512() {
        return new k();
    }

    public static l createSHA512_224() {
        return new org.spongycastle.crypto.digests.l(224);
    }

    public static l createSHA512_256() {
        return new org.spongycastle.crypto.digests.l(256);
    }
}
