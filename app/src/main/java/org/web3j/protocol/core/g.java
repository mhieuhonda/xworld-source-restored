package org.web3j.protocol.core;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface g {
    l adminAddPeer(String str);

    l adminDataDir();

    l adminNodeInfo();

    l adminPeers();

    l adminRemovePeer(String str);

    l dbGetHex(String str, String str2);

    l dbGetString(String str, String str2);

    l dbPutHex(String str, String str2, String str3);

    l dbPutString(String str, String str2, String str3);

    l ethAccounts();

    l ethBlockNumber();

    l ethCall(om.e eVar, e eVar2);

    l ethChainId();

    l ethCoinbase();

    l ethCompileLLL(String str);

    l ethCompileSerpent(String str);

    l ethCompileSolidity(String str);

    l ethEstimateGas(om.e eVar);

    l ethGasPrice();

    l ethGetBalance(String str, e eVar);

    l ethGetBlockByHash(String str, boolean z10);

    l ethGetBlockByNumber(e eVar, boolean z10);

    l ethGetBlockTransactionCountByHash(String str);

    l ethGetBlockTransactionCountByNumber(e eVar);

    l ethGetCode(String str, e eVar);

    l ethGetCompilers();

    l ethGetFilterChanges(BigInteger bigInteger);

    l ethGetFilterLogs(BigInteger bigInteger);

    l ethGetLogs(om.a aVar);

    l ethGetStorageAt(String str, BigInteger bigInteger, e eVar);

    l ethGetTransactionByBlockHashAndIndex(String str, BigInteger bigInteger);

    l ethGetTransactionByBlockNumberAndIndex(e eVar, BigInteger bigInteger);

    l ethGetTransactionByHash(String str);

    l ethGetTransactionCount(String str, e eVar);

    l ethGetTransactionReceipt(String str);

    l ethGetUncleByBlockHashAndIndex(String str, BigInteger bigInteger);

    l ethGetUncleByBlockNumberAndIndex(e eVar, BigInteger bigInteger);

    l ethGetUncleCountByBlockHash(String str);

    l ethGetUncleCountByBlockNumber(e eVar);

    l ethGetWork();

    l ethHashrate();

    l ethMining();

    l ethNewBlockFilter();

    l ethNewFilter(om.a aVar);

    l ethNewPendingTransactionFilter();

    l ethProtocolVersion();

    l ethSendRawTransaction(String str);

    l ethSendTransaction(om.e eVar);

    l ethSign(String str, String str2);

    l ethSubmitHashrate(String str, String str2);

    l ethSubmitWork(String str, String str2, String str3);

    l ethSyncing();

    l ethUninstallFilter(BigInteger bigInteger);

    l netListening();

    l netPeerCount();

    l netVersion();

    l shhAddToGroup(String str);

    l shhGetFilterChanges(BigInteger bigInteger);

    l shhGetMessages(BigInteger bigInteger);

    l shhHasIdentity(String str);

    l shhNewFilter(om.c cVar);

    l shhNewGroup();

    l shhNewIdentity();

    l shhPost(om.d dVar);

    l shhUninstallFilter(BigInteger bigInteger);

    l shhVersion();

    l txPoolStatus();

    l web3ClientVersion();

    l web3Sha3(String str);
}
