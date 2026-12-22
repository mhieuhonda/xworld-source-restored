package org.web3j.protocol;

import io.reactivex.Flowable;
import java.math.BigInteger;
import java.util.List;
import org.web3j.protocol.core.l;
import sm.r;

/* JADX INFO: loaded from: classes7.dex */
public interface f extends org.web3j.protocol.core.g, r, org.web3j.protocol.core.c {
    @Override // org.web3j.protocol.core.g
    /* synthetic */ l adminAddPeer(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l adminDataDir();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l adminNodeInfo();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l adminPeers();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l adminRemovePeer(String str);

    /* synthetic */ Flowable blockFlowable(boolean z10);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l dbGetHex(String str, String str2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l dbGetString(String str, String str2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l dbPutHex(String str, String str2, String str3);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l dbPutString(String str, String str2, String str3);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethAccounts();

    /* synthetic */ Flowable ethBlockHashFlowable();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethBlockNumber();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethCall(om.e eVar, org.web3j.protocol.core.e eVar2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethChainId();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethCoinbase();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethCompileLLL(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethCompileSerpent(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethCompileSolidity(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethEstimateGas(om.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGasPrice();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetBalance(String str, org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetBlockByHash(String str, boolean z10);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetBlockByNumber(org.web3j.protocol.core.e eVar, boolean z10);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetBlockTransactionCountByHash(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetBlockTransactionCountByNumber(org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetCode(String str, org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetCompilers();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetFilterChanges(BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetFilterLogs(BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetLogs(om.a aVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetStorageAt(String str, BigInteger bigInteger, org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetTransactionByBlockHashAndIndex(String str, BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetTransactionByBlockNumberAndIndex(org.web3j.protocol.core.e eVar, BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetTransactionByHash(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetTransactionCount(String str, org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetTransactionReceipt(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetUncleByBlockHashAndIndex(String str, BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetUncleByBlockNumberAndIndex(org.web3j.protocol.core.e eVar, BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetUncleCountByBlockHash(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetUncleCountByBlockNumber(org.web3j.protocol.core.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethGetWork();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethHashrate();

    /* synthetic */ Flowable ethLogFlowable(om.a aVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethMining();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethNewBlockFilter();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethNewFilter(om.a aVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethNewPendingTransactionFilter();

    /* synthetic */ Flowable ethPendingTransactionHashFlowable();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethProtocolVersion();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSendRawTransaction(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSendTransaction(om.e eVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSign(String str, String str2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSubmitHashrate(String str, String str2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSubmitWork(String str, String str2, String str3);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethSyncing();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l ethUninstallFilter(BigInteger bigInteger);

    /* synthetic */ Flowable logsNotifications(List list, List list2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l netListening();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l netPeerCount();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l netVersion();

    /* synthetic */ org.web3j.protocol.core.a newBatch();

    /* synthetic */ Flowable newHeadsNotifications();

    /* synthetic */ Flowable pendingTransactionFlowable();

    /* synthetic */ Flowable replayPastAndFutureBlocksFlowable(org.web3j.protocol.core.e eVar, boolean z10);

    /* synthetic */ Flowable replayPastAndFutureTransactionsFlowable(org.web3j.protocol.core.e eVar);

    /* synthetic */ Flowable replayPastBlocksFlowable(org.web3j.protocol.core.e eVar, org.web3j.protocol.core.e eVar2, boolean z10);

    /* synthetic */ Flowable replayPastBlocksFlowable(org.web3j.protocol.core.e eVar, org.web3j.protocol.core.e eVar2, boolean z10, boolean z11);

    /* synthetic */ Flowable replayPastBlocksFlowable(org.web3j.protocol.core.e eVar, boolean z10);

    /* synthetic */ Flowable replayPastBlocksFlowable(org.web3j.protocol.core.e eVar, boolean z10, Flowable flowable);

    /* synthetic */ Flowable replayPastTransactionsFlowable(org.web3j.protocol.core.e eVar);

    /* synthetic */ Flowable replayPastTransactionsFlowable(org.web3j.protocol.core.e eVar, org.web3j.protocol.core.e eVar2);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhAddToGroup(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhGetFilterChanges(BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhGetMessages(BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhHasIdentity(String str);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhNewFilter(om.c cVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhNewGroup();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhNewIdentity();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhPost(om.d dVar);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhUninstallFilter(BigInteger bigInteger);

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l shhVersion();

    void shutdown();

    /* synthetic */ Flowable transactionFlowable();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l txPoolStatus();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l web3ClientVersion();

    @Override // org.web3j.protocol.core.g
    /* synthetic */ l web3Sha3(String str);
}
