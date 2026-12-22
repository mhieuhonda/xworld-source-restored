package com.alphawallet.app.web3.entity;

import com.alphawallet.app.util.Utils;
import java.math.BigInteger;
import org.web3j.protocol.core.e;

/* JADX INFO: loaded from: classes3.dex */
public class Web3Call {
    public final e blockParam;
    public final BigInteger gasLimit;
    public final long leafPosition;
    public final String payload;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    public final Address f17650to;
    public final BigInteger value;

    public Web3Call(Address address, e eVar, String str, String str2, String str3, long j10) {
        this.f17650to = address;
        this.blockParam = eVar;
        this.payload = str;
        this.value = str2 != null ? Utils.stringToBigInteger(str2) : null;
        this.gasLimit = str3 != null ? Utils.stringToBigInteger(str3) : null;
        this.leafPosition = j10;
    }
}
