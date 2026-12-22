package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: classes7.dex */
enum SparkleEngine$State {
    Uninitialized,
    EncInit,
    EncAad,
    EncData,
    EncFinal,
    DecInit,
    DecAad,
    DecData,
    DecFinal
}
