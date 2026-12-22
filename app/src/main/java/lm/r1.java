package lm;

import java.math.BigInteger;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class r1 extends org.web3j.abi.datatypes.u {
    public static final r1 DEFAULT = new r1(BigInteger.ZERO);

    public r1(BigInteger bigInteger) {
        super(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public r1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
