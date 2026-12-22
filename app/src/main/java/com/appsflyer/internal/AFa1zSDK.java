package com.appsflyer.internal;

import java.util.Map;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes3.dex */
public class AFa1zSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    public static final Map<Integer, Object> init;
    private static byte[] onAttributionFailureNative;
    private static long onConversionDataFail;
    private static final Map<String, Object> onConversionDataSuccess;
    private static Object onDeepLinkingNative;
    private static int onResponse;
    private static byte[] onResponseErrorNative;
    private static Object onResponseNative;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045 A[PHI: r1 r2 r7 r8 r9
      0x0045: PHI (r1v8 int) = (r1v7 int), (r1v18 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r2v1 byte[]) = (r2v0 byte[]), (r2v15 byte[]) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r7v5 int) = (r7v4 int), (r7v20 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r8v5 byte[]) = (r8v4 byte[]), (r8v21 byte[]) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r9v5 int) = (r9v4 int), (r9v18 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[PHI: r1 r2 r7 r8 r9
      0x0025: PHI (r1v15 int) = (r1v7 int), (r1v18 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r2v14 byte[]) = (r2v0 byte[]), (r2v15 byte[]) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r7v19 int) = (r7v4 int), (r7v20 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r8v19 byte[]) = (r8v4 byte[]), (r8v21 byte[]) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r9v16 int) = (r9v4 int), (r9v18 int) binds: [B:9:0x0043, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(int r7, byte r8, byte r9) {
        /*
            int r0 = com.appsflyer.internal.AFa1zSDK.$11
            r1 = r0 | 109(0x6d, float:1.53E-43)
            int r1 = r1 << 1
            r0 = r0 ^ 109(0x6d, float:1.53E-43)
            int r1 = r1 - r0
            int r0 = r1 % 128
            com.appsflyer.internal.AFa1zSDK.$10 = r0
            int r1 = r1 % 2
            r0 = 0
            if (r1 == 0) goto L27
            r1 = 22207(0x56bf, float:3.1119E-41)
            int r7 = r1 >>> r7
            r1 = 97
            int r1 = r1 / r9
            r9 = r8 & 107(0x6b, float:1.5E-43)
            r8 = r8 | 107(0x6b, float:1.5E-43)
            int r9 = r9 + r8
            byte[] r8 = com.appsflyer.internal.AFa1zSDK.$$a
            byte[] r2 = new byte[r9]
            if (r8 != 0) goto L25
            goto L45
        L25:
            r3 = r0
            goto L4c
        L27:
            int r7 = -r7
            r1 = r7 ^ 976(0x3d0, float:1.368E-42)
            r7 = r7 & 976(0x3d0, float:1.368E-42)
            int r7 = r7 << 1
            int r7 = r7 + r1
            int r9 = -r9
            r1 = r9 | 119(0x77, float:1.67E-43)
            int r1 = r1 << 1
            r9 = r9 ^ 119(0x77, float:1.67E-43)
            int r1 = r1 - r9
            int r8 = -r8
            r9 = r8 ^ 36
            r8 = r8 & 36
            int r8 = r8 << 1
            int r9 = r9 + r8
            byte[] r8 = com.appsflyer.internal.AFa1zSDK.$$a
            byte[] r2 = new byte[r9]
            if (r8 != 0) goto L25
        L45:
            r4 = r0
            r3 = r2
            r2 = r1
            r1 = r9
            r9 = r8
            r8 = r7
            goto L75
        L4c:
            int r4 = r3 + 1
            byte r5 = (byte) r1
            r2[r3] = r5
            if (r4 != r9) goto L6c
            java.lang.String r7 = new java.lang.String
            r7.<init>(r2, r0)
            int r8 = com.appsflyer.internal.AFa1zSDK.$11
            r9 = r8 | 47
            int r9 = r9 << 1
            r8 = r8 ^ 47
            int r9 = r9 - r8
            int r8 = r9 % 128
            com.appsflyer.internal.AFa1zSDK.$10 = r8
            int r9 = r9 % 2
            if (r9 != 0) goto L6a
            return r7
        L6a:
            r7 = 0
            throw r7
        L6c:
            r3 = r8[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r2
            r2 = r1
            r1 = r9
            r9 = r6
        L75:
            r5 = r2 ^ r7
            r7 = r7 & r2
            int r7 = r7 << 1
            int r7 = r7 + r5
            r2 = r8 | 1
            int r2 = r2 << 1
            r8 = r8 ^ 1
            int r8 = r2 - r8
            r2 = r1
            r1 = r7
            r7 = r8
            r8 = r9
            r9 = r2
            r2 = r3
            r3 = r4
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1zSDK.$$c(int, byte, byte):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:360:0x0c06, code lost:
    
        r0 = com.appsflyer.internal.AFa1zSDK.$$b;
        r6 = com.appsflyer.internal.AFa1zSDK.$$a;
        r5 = java.lang.Class.forName($$c((short) ((r0 ^ 260) | (r0 & 260)), r6[r39], r6[r25]));
        r7 = $$c((short) ((r0 ^ androidx.constraintlayout.core.motion.utils.x.b.TYPE_WAVE_PERIOD) | (r0 & androidx.constraintlayout.core.motion.utils.x.b.TYPE_WAVE_PERIOD)), r6[285(0x11d, float:4.0E-43)], r6[0]);
        r5 = r5.getMethod(r7, null).invoke(r3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0c37, code lost:
    
        r7 = (short) ((r0 ^ 101) | (r0 & 101));
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0c3d, code lost:
    
        r7 = java.lang.Class.forName($$c(r7, r6[r23], r6[r25])).getMethod($$c((short) 660, (byte) (-r6[478(0x1de, float:6.7E-43)]), r6[108(0x6c, float:1.51E-43)]), null);
        r7.invoke(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0c63, code lost:
    
        r5 = com.appsflyer.internal.AFa1zSDK.$10;
        r7 = ((r5 ^ 51) + ((r5 & 51) << 1)) % 128;
        com.appsflyer.internal.AFa1zSDK.$11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0c75, code lost:
    
        r5 = java.lang.Class.forName($$c((short) (r0 | 260), r6[r39], r6[r25]));
        r7 = $$c((short) ((r0 ^ 389) | (r0 & 389)), r6[285(0x11d, float:4.0E-43)], r6[r19]);
        r5.getMethod(r7, null).invoke(r3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0c9e, code lost:
    
        r3 = java.lang.Class.forName($$c((short) (r0 | 726), r6[r21], r6[r37])).getDeclaredMethod($$c((short) androidx.constraintlayout.core.motion.utils.x.d.TYPE_TRANSITION_EASING, r6[461(0x1cd, float:6.46E-43)], r6[r59]), r49, r49, java.lang.Integer.TYPE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0cce, code lost:
    
        r5 = com.appsflyer.internal.AFa1zSDK.$10;
        r7 = (((r5 | 15) << 1) - (r5 ^ 15)) % 128;
        com.appsflyer.internal.AFa1zSDK.$11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0cde, code lost:
    
        r5 = java.lang.Class.forName($$c((short) (r0 | 164), r6[r24], r6[r25]));
        r7 = $$c((short) ((r0 ^ 305) | (r0 & 305)), r6[r22], r6[0]);
        r5 = r5.getMethod(r7, null).invoke(r2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0d05, code lost:
    
        r7 = (short) (r0 | 164);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0d08, code lost:
    
        r7 = java.lang.Class.forName($$c(r7, r6[r24], r6[r25])).getMethod($$c((short) ((r0 ^ 305) | (r0 & 305)), r6[r22], r6[0]), null).invoke(r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0d30, code lost:
    
        r3 = r3.invoke(null, new java.lang.Object[]{r5, r7, r43});
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0d40, code lost:
    
        r7 = r0 & 164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0d46, code lost:
    
        r7 = (short) 436;
        ((java.lang.Boolean) java.lang.Class.forName($$c((short) ((r0 ^ 164) | r7), r6[r24], r6[r25])).getMethod($$c(r7, r6[232(0xe8, float:3.25E-43)], r6[r37]), null).invoke(r2, null)).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0d77, code lost:
    
        ((java.lang.Boolean) java.lang.Class.forName($$c((short) ((r0 ^ 164) | (r0 & 164)), r6[r24], r6[r25])).getMethod($$c(r7, r6[232(0xe8, float:3.25E-43)], r6[r37]), null).invoke(r1, null)).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0da1, code lost:
    
        if (com.appsflyer.internal.AFa1zSDK.onResponseNative != null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0dba, code lost:
    
        r7 = r54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0dc0, code lost:
    
        com.appsflyer.internal.AFa1zSDK.onResponseNative = java.lang.Class.class.getMethod($$c((short) ((r0 & 451) | (r0 ^ 451)), r6[r26], r6[0]), null).invoke(r7, null);
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0dc3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0dc5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0dc8, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0dcc, code lost:
    
        if (r1 != null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0dce, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0dcf, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0dd0, code lost:
    
        r7 = r54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0dd2, code lost:
    
        r57 = r11;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0dd6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0dd7, code lost:
    
        r7 = r54;
        r61 = r61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0ddb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0ddc, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0de2, code lost:
    
        if (r1 != null) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0de4, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0de5, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0de6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0de7, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0ded, code lost:
    
        if (r1 != null) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0def, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0df0, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0df1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0df4, code lost:
    
        r3 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0df8, code lost:
    
        if (r3 != null) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0dfa, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0dfb, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0dfc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0dfd, code lost:
    
        r3 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0e03, code lost:
    
        if (r3 != null) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0e05, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x0e06, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0e07, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0e08, code lost:
    
        r3 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0e0e, code lost:
    
        if (r3 != null) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0e10, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0e11, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0e12, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0e13, code lost:
    
        r3 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0e19, code lost:
    
        if (r3 != null) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0e1b, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0e1c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0e1d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0e1e, code lost:
    
        r3 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0e24, code lost:
    
        if (r3 != null) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0e26, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0e27, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0172 A[PHI: r4
      0x0172: PHI (r4v112 java.lang.Object) = (r4v15 java.lang.Object), (r4v25 java.lang.Object) binds: [B:56:0x0170, B:59:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x1600 A[Catch: all -> 0x105a, TryCatch #24 {all -> 0x105a, blocks: (B:534:0x124d, B:537:0x12b0, B:539:0x12be, B:554:0x1325, B:561:0x1427, B:563:0x143c, B:565:0x1442, B:566:0x1443, B:568:0x1445, B:570:0x144b, B:571:0x144c, B:573:0x144e, B:575:0x1454, B:576:0x1455, B:577:0x1456, B:581:0x147a, B:542:0x12d9, B:544:0x12df, B:545:0x12e0, B:546:0x12e1, B:547:0x130e, B:550:0x131b, B:551:0x1321, B:490:0x1053, B:492:0x1059, B:495:0x105d, B:518:0x111e, B:521:0x118b, B:523:0x119c, B:525:0x121c, B:528:0x123b, B:529:0x1243, B:531:0x1247, B:583:0x14a1, B:588:0x1503, B:590:0x1509, B:591:0x150a, B:593:0x150c, B:595:0x1512, B:596:0x1513, B:598:0x1515, B:600:0x151b, B:601:0x151c, B:512:0x10f1, B:514:0x10f7, B:515:0x10f8, B:505:0x10b7, B:507:0x10bd, B:508:0x10be, B:603:0x151e, B:605:0x1524, B:606:0x1525, B:611:0x152b, B:613:0x1531, B:614:0x1532, B:616:0x1534, B:618:0x153c, B:619:0x153d, B:621:0x153f, B:623:0x1547, B:624:0x1548, B:626:0x154a, B:628:0x1552, B:629:0x1553, B:631:0x1555, B:633:0x155d, B:634:0x155e, B:636:0x1560, B:638:0x1568, B:639:0x1569, B:641:0x156b, B:643:0x1573, B:644:0x1574, B:646:0x1576, B:648:0x1583, B:649:0x1584, B:651:0x1586, B:653:0x1593, B:654:0x1594, B:656:0x1596, B:658:0x15a3, B:659:0x15a4, B:661:0x15a6, B:663:0x15b3, B:664:0x15b4, B:680:0x160b, B:685:0x1676, B:687:0x167c, B:688:0x167d, B:675:0x15fa, B:677:0x1600, B:678:0x1601, B:463:0x0f63, B:560:0x1406, B:461:0x0f23, B:558:0x13c1, B:299:0x0a33, B:556:0x1381, B:297:0x09c1, B:295:0x0977, B:293:0x0920, B:682:0x1650, B:683:0x1674, B:279:0x086b, B:274:0x081b, B:272:0x07e0, B:270:0x0799, B:535:0x1294, B:585:0x14d5, B:586:0x1501, B:519:0x115a, B:516:0x10f9, B:500:0x1067), top: B:790:0x124d, inners: #6, #10, #11, #12, #13, #17, #22, #26, #30, #35, #36, #42, #44, #49, #64, #71, #82, #87, #95, #99 }] */
    /* JADX WARN: Removed duplicated region for block: B:678:0x1601 A[Catch: all -> 0x105a, TryCatch #24 {all -> 0x105a, blocks: (B:534:0x124d, B:537:0x12b0, B:539:0x12be, B:554:0x1325, B:561:0x1427, B:563:0x143c, B:565:0x1442, B:566:0x1443, B:568:0x1445, B:570:0x144b, B:571:0x144c, B:573:0x144e, B:575:0x1454, B:576:0x1455, B:577:0x1456, B:581:0x147a, B:542:0x12d9, B:544:0x12df, B:545:0x12e0, B:546:0x12e1, B:547:0x130e, B:550:0x131b, B:551:0x1321, B:490:0x1053, B:492:0x1059, B:495:0x105d, B:518:0x111e, B:521:0x118b, B:523:0x119c, B:525:0x121c, B:528:0x123b, B:529:0x1243, B:531:0x1247, B:583:0x14a1, B:588:0x1503, B:590:0x1509, B:591:0x150a, B:593:0x150c, B:595:0x1512, B:596:0x1513, B:598:0x1515, B:600:0x151b, B:601:0x151c, B:512:0x10f1, B:514:0x10f7, B:515:0x10f8, B:505:0x10b7, B:507:0x10bd, B:508:0x10be, B:603:0x151e, B:605:0x1524, B:606:0x1525, B:611:0x152b, B:613:0x1531, B:614:0x1532, B:616:0x1534, B:618:0x153c, B:619:0x153d, B:621:0x153f, B:623:0x1547, B:624:0x1548, B:626:0x154a, B:628:0x1552, B:629:0x1553, B:631:0x1555, B:633:0x155d, B:634:0x155e, B:636:0x1560, B:638:0x1568, B:639:0x1569, B:641:0x156b, B:643:0x1573, B:644:0x1574, B:646:0x1576, B:648:0x1583, B:649:0x1584, B:651:0x1586, B:653:0x1593, B:654:0x1594, B:656:0x1596, B:658:0x15a3, B:659:0x15a4, B:661:0x15a6, B:663:0x15b3, B:664:0x15b4, B:680:0x160b, B:685:0x1676, B:687:0x167c, B:688:0x167d, B:675:0x15fa, B:677:0x1600, B:678:0x1601, B:463:0x0f63, B:560:0x1406, B:461:0x0f23, B:558:0x13c1, B:299:0x0a33, B:556:0x1381, B:297:0x09c1, B:295:0x0977, B:293:0x0920, B:682:0x1650, B:683:0x1674, B:279:0x086b, B:274:0x081b, B:272:0x07e0, B:270:0x0799, B:535:0x1294, B:585:0x14d5, B:586:0x1501, B:519:0x115a, B:516:0x10f9, B:500:0x1067), top: B:790:0x124d, inners: #6, #10, #11, #12, #13, #17, #22, #26, #30, #35, #36, #42, #44, #49, #64, #71, #82, #87, #95, #99 }] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x16a5 A[Catch: Exception -> 0x1777, TRY_ENTER, TRY_LEAVE, TryCatch #51 {Exception -> 0x1777, blocks: (B:3:0x0026, B:9:0x004e, B:65:0x01d3, B:713:0x175d, B:715:0x1763, B:716:0x1764, B:718:0x1766, B:720:0x176c, B:721:0x176d, B:70:0x0239, B:75:0x028d, B:77:0x0293, B:78:0x0294, B:79:0x0295, B:81:0x02eb, B:83:0x02f0, B:94:0x0342, B:98:0x034d, B:103:0x0360, B:111:0x0372, B:693:0x16a5, B:696:0x16b3, B:710:0x1733, B:698:0x16ba, B:699:0x16cb, B:704:0x170e, B:706:0x1714, B:707:0x1715, B:60:0x017d, B:723:0x176f, B:725:0x1775, B:726:0x1776, B:10:0x0060, B:67:0x020f, B:66:0x01df, B:61:0x01a9, B:72:0x024e, B:701:0x16db, B:702:0x170c), top: B:840:0x0026, inners: #25, #29, #34, #43, #89 }] */
    /* JADX WARN: Removed duplicated region for block: B:708:0x1716  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:838:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x034b  */
    /* JADX WARN: Type inference failed for: r0v106, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.lang.reflect.Constructor] */
    /* JADX WARN: Type inference failed for: r0v136, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r0v238, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r10v110, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v155, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v191, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r3v131, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v176, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v92, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r54v3 */
    /* JADX WARN: Type inference failed for: r54v4 */
    /* JADX WARN: Type inference failed for: r54v5 */
    /* JADX WARN: Type inference failed for: r54v6 */
    /* JADX WARN: Type inference failed for: r54v7 */
    /* JADX WARN: Type inference failed for: r54v9 */
    /* JADX WARN: Type inference failed for: r6v171, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v217, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v223, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v82, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v105, types: [int] */
    /* JADX WARN: Type inference failed for: r7v106 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v112, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v114, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v115 */
    /* JADX WARN: Type inference failed for: r7v119, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v120 */
    /* JADX WARN: Type inference failed for: r7v121 */
    /* JADX WARN: Type inference failed for: r7v125, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v126 */
    /* JADX WARN: Type inference failed for: r7v127 */
    /* JADX WARN: Type inference failed for: r7v128 */
    /* JADX WARN: Type inference failed for: r7v129, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v130 */
    /* JADX WARN: Type inference failed for: r7v131 */
    /* JADX WARN: Type inference failed for: r7v132 */
    /* JADX WARN: Type inference failed for: r7v138 */
    /* JADX WARN: Type inference failed for: r7v140 */
    /* JADX WARN: Type inference failed for: r7v145 */
    /* JADX WARN: Type inference failed for: r7v146 */
    /* JADX WARN: Type inference failed for: r7v147 */
    /* JADX WARN: Type inference failed for: r7v148 */
    /* JADX WARN: Type inference failed for: r7v149 */
    /* JADX WARN: Type inference failed for: r7v150 */
    /* JADX WARN: Type inference failed for: r7v151 */
    /* JADX WARN: Type inference failed for: r7v152 */
    /* JADX WARN: Type inference failed for: r7v153 */
    /* JADX WARN: Type inference failed for: r7v154 */
    /* JADX WARN: Type inference failed for: r7v155 */
    /* JADX WARN: Type inference failed for: r7v156 */
    /* JADX WARN: Type inference failed for: r7v157 */
    /* JADX WARN: Type inference failed for: r7v158 */
    /* JADX WARN: Type inference failed for: r7v159 */
    /* JADX WARN: Type inference failed for: r7v160 */
    /* JADX WARN: Type inference failed for: r7v161 */
    /* JADX WARN: Type inference failed for: r7v162 */
    /* JADX WARN: Type inference failed for: r7v163 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v61, types: [int] */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v67, types: [java.lang.Class, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v78, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v81, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v85, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r7v88, types: [int] */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r7v95, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v146, types: [java.lang.Class] */
    static {
        /*
            Method dump skipped, instruction units count: 6042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1zSDK.<clinit>():void");
    }

    private AFa1zSDK() {
    }

    public static Object AFKeystoreWrapper(char c10, int i10, int i11) throws Throwable {
        int i12 = $10;
        int i13 = (((i12 | 125) << 1) - (i12 ^ 125)) % 128;
        $11 = i13;
        Object obj = onDeepLinkingNative;
        $10 = ((i13 & 41) + (i13 | 41)) % 128;
        try {
            Object[] objArr = {Character.valueOf(c10), Integer.valueOf(i10), Integer.valueOf(i11)};
            int i14 = $$b;
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c((short) ((i14 & 149) | (i14 ^ 149)), bArr[113], bArr[11]), true, (ClassLoader) onResponseNative);
            String str$$c = $$c((short) 467, bArr[232], bArr[42]);
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, Character.TYPE, cls2, cls2).invoke(obj, objArr);
            int i15 = $11;
            int i16 = (i15 ^ 93) + ((i15 & 93) << 1);
            $10 = i16 % 128;
            if (i16 % 2 == 0) {
                return objInvoke;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static void init$0() {
        int i10;
        int i11 = $11 + 101;
        $10 = i11 % 128;
        if (i11 % 2 != 0) {
            byte[] bArr = new byte[994];
            System.arraycopy("\u0010ºg\u009f÷\u0015ëÍ;\u0006¿\u00143ñ\u0000ÿ\róÿå%\u0002\u0005ÿß!þóü\f÷\u0015ëÍ>õ\rùÇ%&ú\u0001ñ\b\u0012ý\u0000ó\t\u0006Í/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ@û\u0006¿\u00147ûñÝ3ñ\u0000ÿ\r\fþõ\u0007\u0005÷è\u0018ü\u0012\u0002ýóÿï!í\u0013ñ\u000e\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿ÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ð%\u0002\u0005ÿß!þóü\fý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u001b%ß\u0018\b\u0002\u0003\u0007Ë!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\róü\u0003â/÷\u0000\r\rö\u000eýúûÊHóü\u0012·(\u0013ü\u0012þ\u000fÒ#\u0003ù\u000eÑ%\t\u0005ö\u0001\u0013×\u0017û÷\u000bñþ\u000fÏ\u001e\u0002\u0005ýß%\tóü\u0003ý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0016!\u0013Î#\u0003ù\fõ\u0001ú\u0004þ\u0002\u0005ýý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0014\u001f\u0012òß!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\rþ\u000fÏ,õ\u0001Þ\u001e\u0002\u0005ýß%\t\u0006õõë\u0007é\bF\u0001±Fû\u000b\u0000öÿ\u0002\b\b\u00adLù\u0001\u000eµë\u0006ê\bë\u0004ì\bë\bè\b\u0005\u0003%Ó/\u0000Õ1ï\t\u0006Ü\u0011\u0011ï\fø\u000fñ\rÜ\u0013\fø÷\u0015ëÍ>õ\rùÇ\u0015)õ\u0012\u0000Ù#ò\u0003\u0001\r\rö\u000eýúûÊ3\u000f\u0000¾\u0013/\u0000×%\u0003óÿ\u000b\u0007ò\u000fÞ\u0013ü\u0003ë\u001fþ\r4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ3Ë÷\u0015ëÍ;\u0006¿\u0016\u001d\u0013íè%\u0002\u0005ÿß!þóü\f\u0003ò\u0003à!\u0013÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ö&ÿü\u0005ÿß!þóü\fë\u000b\tð\u000eøþ\u0007þ\u000fÏ)õ\u0012\u0000Ù#ò\u0003\u0001\r5ý\u0013íÎ5ý\u0013íÎ\u0001\u0007ù\u000fñþ\u000fÒþñ\u0007\u0014ê\u0005\u0006ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007×\u0011\u0013ôÝ'ù\bø\t\u0006ÿ\t\u0003\u0004ò\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐIÙñ\u0007ÙS4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ2Ì÷\u0015ëÍ;\u0006¿Fù\u0003ô\u0005\tþ\u000fÜ\"ý\u0001õ\r\u0002\u0005þ\u000fÍ!\u0011üý\tÿñë\u0011\u0013ô\rö\u000eýúûÊ3\u000f\u0000¾\u0013\"\u0011õ\ró\u000b\u0005Û\u0014\nóü\u0003ë\u000b\tðê\u0017÷\u0015ëÍ;\u0006¿\u0018#\u0003ùê&ÿü\u0005ÿß!þóü\fþ\ré\u001b÷\u000bñ÷\u0015ëÍ;\u0006¿\u001b\u0006ö3ë\u0002\u000b\u0004õ\u0006ÿ\rö\u000eýúûÊFñ\u0013üº&\u0011\u0013üá\u001fõ\u0003\u0007ñ\u0013ôä\u001d\n\u0001þ\u000fÕ%û\u000bõø\u000bÕ/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ;\u0006¿\u0018#\u0003ùë\u0003í\b\fþÁ3\u000f\u0000\u0003ó\u0006\rì\r¼;\u0005\u0006ñ\rüó\u000bÂ\u0013\u0005\u001bÐEÝñ\u0007Ù\u0000\u0012ý\u0000ó\t\u0006à\u0015\u0004øè\u001c\u0003\u0000ý\n÷\u0015ëÍ;\u0006¿\u0018#\u0003ùß!\u000eð\u000f÷\u0007\u0004û\u0003ûÓ7ûñÜ1\u0000ï\u0018\u0003ò\u0003ß)õ\u0012\u0000\fþÁ3\u000f\u0000\u0003ó\u0006\rì\rûï\u000f\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐEÝñ\u0007Ù\u0000ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007Ë%\tóþ\u0011û\u0003÷ü\u000e÷\u0015ëÍ;\u0006¿\u001b%\u0002\u0005ÿß!þóü\f".getBytes("ISO-8859-1"), 0, bArr, 0, 994);
            $$a = bArr;
            i10 = 99;
        } else {
            byte[] bArr2 = new byte[994];
            System.arraycopy("\u0010ºg\u009f÷\u0015ëÍ;\u0006¿\u00143ñ\u0000ÿ\róÿå%\u0002\u0005ÿß!þóü\f÷\u0015ëÍ>õ\rùÇ%&ú\u0001ñ\b\u0012ý\u0000ó\t\u0006Í/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ@û\u0006¿\u00147ûñÝ3ñ\u0000ÿ\r\fþõ\u0007\u0005÷è\u0018ü\u0012\u0002ýóÿï!í\u0013ñ\u000e\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿ÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ð%\u0002\u0005ÿß!þóü\fý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u001b%ß\u0018\b\u0002\u0003\u0007Ë!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\róü\u0003â/÷\u0000\r\rö\u000eýúûÊHóü\u0012·(\u0013ü\u0012þ\u000fÒ#\u0003ù\u000eÑ%\t\u0005ö\u0001\u0013×\u0017û÷\u000bñþ\u000fÏ\u001e\u0002\u0005ýß%\tóü\u0003ý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0016!\u0013Î#\u0003ù\fõ\u0001ú\u0004þ\u0002\u0005ýý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0014\u001f\u0012òß!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\rþ\u000fÏ,õ\u0001Þ\u001e\u0002\u0005ýß%\t\u0006õõë\u0007é\bF\u0001±Fû\u000b\u0000öÿ\u0002\b\b\u00adLù\u0001\u000eµë\u0006ê\bë\u0004ì\bë\bè\b\u0005\u0003%Ó/\u0000Õ1ï\t\u0006Ü\u0011\u0011ï\fø\u000fñ\rÜ\u0013\fø÷\u0015ëÍ>õ\rùÇ\u0015)õ\u0012\u0000Ù#ò\u0003\u0001\r\rö\u000eýúûÊ3\u000f\u0000¾\u0013/\u0000×%\u0003óÿ\u000b\u0007ò\u000fÞ\u0013ü\u0003ë\u001fþ\r4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ3Ë÷\u0015ëÍ;\u0006¿\u0016\u001d\u0013íè%\u0002\u0005ÿß!þóü\f\u0003ò\u0003à!\u0013÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ö&ÿü\u0005ÿß!þóü\fë\u000b\tð\u000eøþ\u0007þ\u000fÏ)õ\u0012\u0000Ù#ò\u0003\u0001\r5ý\u0013íÎ5ý\u0013íÎ\u0001\u0007ù\u000fñþ\u000fÒþñ\u0007\u0014ê\u0005\u0006ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007×\u0011\u0013ôÝ'ù\bø\t\u0006ÿ\t\u0003\u0004ò\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐIÙñ\u0007ÙS4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ2Ì÷\u0015ëÍ;\u0006¿Fù\u0003ô\u0005\tþ\u000fÜ\"ý\u0001õ\r\u0002\u0005þ\u000fÍ!\u0011üý\tÿñë\u0011\u0013ô\rö\u000eýúûÊ3\u000f\u0000¾\u0013\"\u0011õ\ró\u000b\u0005Û\u0014\nóü\u0003ë\u000b\tðê\u0017÷\u0015ëÍ;\u0006¿\u0018#\u0003ùê&ÿü\u0005ÿß!þóü\fþ\ré\u001b÷\u000bñ÷\u0015ëÍ;\u0006¿\u001b\u0006ö3ë\u0002\u000b\u0004õ\u0006ÿ\rö\u000eýúûÊFñ\u0013üº&\u0011\u0013üá\u001fõ\u0003\u0007ñ\u0013ôä\u001d\n\u0001þ\u000fÕ%û\u000bõø\u000bÕ/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ;\u0006¿\u0018#\u0003ùë\u0003í\b\fþÁ3\u000f\u0000\u0003ó\u0006\rì\r¼;\u0005\u0006ñ\rüó\u000bÂ\u0013\u0005\u001bÐEÝñ\u0007Ù\u0000\u0012ý\u0000ó\t\u0006à\u0015\u0004øè\u001c\u0003\u0000ý\n÷\u0015ëÍ;\u0006¿\u0018#\u0003ùß!\u000eð\u000f÷\u0007\u0004û\u0003ûÓ7ûñÜ1\u0000ï\u0018\u0003ò\u0003ß)õ\u0012\u0000\fþÁ3\u000f\u0000\u0003ó\u0006\rì\rûï\u000f\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐEÝñ\u0007Ù\u0000ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007Ë%\tóþ\u0011û\u0003÷ü\u000e÷\u0015ëÍ;\u0006¿\u001b%\u0002\u0005ÿß!þóü\f".getBytes("ISO-8859-1"), 0, bArr2, 0, 994);
            $$a = bArr2;
            i10 = 8;
        }
        $$b = i10;
    }

    public static int valueOf(int i10) throws Throwable {
        int i11 = $10;
        int i12 = ((i11 ^ HttpStatusCodesKt.HTTP_EARLY_HINTS) + ((i11 & HttpStatusCodesKt.HTTP_EARLY_HINTS) << 1)) % 128;
        $11 = i12;
        Object obj = onDeepLinkingNative;
        int i13 = (((i12 | 55) << 1) - (i12 ^ 55)) % 128;
        $10 = i13;
        $11 = (((i13 | 59) << 1) - (i13 ^ 59)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i10)};
            short s10 = (short) ($$b | 149);
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c(s10, bArr[113], bArr[11]), true, (ClassLoader) onResponseNative).getMethod($$c((short) 274, bArr[461], bArr[42]), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i14 = $11 + 83;
            $10 = i14 % 128;
            if (i14 % 2 == 0) {
                return iIntValue;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static int valueOf(Object obj) throws Throwable {
        Object obj2;
        int i10 = $10;
        int i11 = i10 + 47;
        $11 = i11 % 128;
        if (i11 % 2 == 0) {
            obj2 = onDeepLinkingNative;
            int i12 = 79 / 0;
        } else {
            obj2 = onDeepLinkingNative;
        }
        $11 = (((i10 | 97) << 1) - (i10 ^ 97)) % 128;
        try {
            Object[] objArr = {obj};
            int i13 = $$b;
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c((short) ((i13 & 149) | (i13 ^ 149)), bArr[113], bArr[11]), true, (ClassLoader) onResponseNative).getMethod($$c((short) 467, bArr[232], bArr[42]), Object.class).invoke(obj2, objArr)).intValue();
            int i14 = $11 + 37;
            $10 = i14 % 128;
            if (i14 % 2 == 0) {
                return iIntValue;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
