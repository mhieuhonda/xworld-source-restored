package lm;

import java.math.BigInteger;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class l0 extends org.web3j.abi.datatypes.l {
    public static final l0 DEFAULT = new l0(BigInteger.ZERO);

    public l0(BigInteger bigInteger) {
        super(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public l0(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
