package org.web3j.protocol.exceptions;

import j$.util.Optional;
import pm.c1;

/* JADX INFO: loaded from: classes7.dex */
public class TransactionException extends Exception {
    private Optional<String> transactionHash;
    private Optional<c1> transactionReceipt;

    public TransactionException(String str) {
        super(str);
        this.transactionHash = Optional.empty();
        this.transactionReceipt = Optional.empty();
    }

    public Optional<String> getTransactionHash() {
        return this.transactionHash;
    }

    public Optional<c1> getTransactionReceipt() {
        return this.transactionReceipt;
    }

    public TransactionException(String str, String str2) {
        super(str);
        this.transactionHash = Optional.empty();
        this.transactionReceipt = Optional.empty();
        this.transactionHash = Optional.ofNullable(str2);
    }

    public TransactionException(String str, c1 c1Var) {
        super(str);
        this.transactionHash = Optional.empty();
        this.transactionReceipt = Optional.empty();
        this.transactionReceipt = Optional.ofNullable(c1Var);
    }

    public TransactionException(Throwable th2) {
        super(th2);
        this.transactionHash = Optional.empty();
        this.transactionReceipt = Optional.empty();
    }
}
