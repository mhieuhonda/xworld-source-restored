package com.appsflyer.internal;

import androidx.constraintlayout.core.motion.utils.x;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AFc1jSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static byte[] onAttributionFailure;
    private static Object onAttributionFailureNative;
    private static int onConversionDataFail;
    private static Object onConversionDataSuccess;
    private static int onDeepLinking;
    private static byte[] onDeepLinkingNative;
    public static final Map<Integer, Object> onInstallConversionDataLoadedNative;
    private static long onResponse;
    private static byte[] onResponseErrorNative;
    private static final Map<String, Object> onResponseNative;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:16:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(int r7, short r8, short r9) {
        /*
            int r0 = com.appsflyer.internal.AFc1jSDK.$11
            r1 = r0 | 45
            int r1 = r1 << 1
            r2 = r0 ^ 45
            int r1 = r1 - r2
            int r1 = r1 % 128
            com.appsflyer.internal.AFc1jSDK.$10 = r1
            int r9 = 119 - r9
            r1 = r8 | 1
            int r1 = r1 << 1
            r8 = r8 ^ 1
            int r1 = r1 - r8
            int r7 = -r7
            r8 = r7 & 1008(0x3f0, float:1.413E-42)
            r7 = r7 | 1008(0x3f0, float:1.413E-42)
            int r8 = r8 + r7
            byte[] r7 = com.appsflyer.internal.AFc1jSDK.$$a
            byte[] r2 = new byte[r1]
            r3 = 0
            if (r7 != 0) goto L38
            r4 = r0 | 63
            int r4 = r4 << 1
            r0 = r0 ^ 63
            int r4 = r4 - r0
            int r0 = r4 % 128
            com.appsflyer.internal.AFc1jSDK.$10 = r0
            int r4 = r4 % 2
            if (r4 == 0) goto L35
            r0 = 87
            int r0 = r0 / r3
        L35:
            r0 = r1
            r5 = r3
            goto L5c
        L38:
            r0 = r3
        L39:
            int r8 = r8 + 1
            byte r4 = (byte) r9
            int r5 = r0 + 1
            r2[r0] = r4
            if (r5 != r1) goto L57
            java.lang.String r7 = new java.lang.String
            r7.<init>(r2, r3)
            int r8 = com.appsflyer.internal.AFc1jSDK.$10
            int r8 = r8 + 17
            int r9 = r8 % 128
            com.appsflyer.internal.AFc1jSDK.$11 = r9
            int r8 = r8 % 2
            if (r8 != 0) goto L56
            r8 = 92
            int r8 = r8 / r3
        L56:
            return r7
        L57:
            r0 = r7[r8]
            r6 = r0
            r0 = r9
            r9 = r6
        L5c:
            int r9 = -r9
            int r0 = r0 + r9
            r9 = r0 ^ (-2)
            r0 = r0 & (-2)
            int r0 = r0 << 1
            int r9 = r9 + r0
            int r0 = com.appsflyer.internal.AFc1jSDK.$11
            r4 = r0 ^ 115(0x73, float:1.61E-43)
            r0 = r0 & 115(0x73, float:1.61E-43)
            int r0 = r0 << 1
            int r4 = r4 + r0
            int r4 = r4 % 128
            com.appsflyer.internal.AFc1jSDK.$10 = r4
            r0 = r5
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1jSDK.$$c(int, short, short):java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(37:0|2|796|3|(1:5)(1:7)|8|848|9|10|(5:891|11|12|844|13)|(1:15)(6:19|897|20|21|857|22)|23|(9:25|820|26|27|824|28|29|822|30)(2:34|33)|(8:910|36|37|928|38|39|924|40)(2:44|43)|(2:938|46)(1:48)|49|(2:51|(3:54|837|55))(1:(1:59)(28:60|61|899|62|(1:64)(7:65|66|67|895|68|886|69)|70|(5:73|(2:75|76)(1:78)|77|882|80)|87|88|874|89|90|878|91|92|(1:94)(1:95)|96|(1:101)(1:102)|958|103|104|(1:106)(1:107)|108|(1:110)(1:111)|112|116|(5:120|(21:122|907|123|124|(10:(25:127|956|128|129|954|130|131|946|132|133|943|134|(0)|164|165|151|723|(2:725|(2:988|727)(1:729))|982|730|(2:732|733)(1:735)|734|846|737|738)(1:153)|872|154|155|156|157|865|158|159|976)(1:169)|136|(11:967|171|172|788|173|174|175|176|(11:(1:179)(1:(2:181|(1:183)(1:184))(2:185|(1:187)(1:188)))|189|190|(2:(7:193|871|194|(1:196)(1:197)|198|199|997)(4:200|852|201|996)|202)|995|209|(7:211|918|212|213|916|214|215)(17:228|(6:230|828|231|232|994|257)(1:(4:239|876|240|241)(18:247|952|248|249|890|250|861|251|252|859|253|254|850|255|256|217|993|257))|225|226|205|206|207|208|723|(0)|982|730|(0)(0)|734|846|737|738)|216|217|993|257)|992|294)(1:301)|295|856|302|303|893|304|305|880|306|307|869|308|309|(14:310|311|312|863|313|314|(8:316|(1:318)(1:320)|319|802|321|322|787|323)(17:332|841|333|334|854|335|336|337|338|832|339|340|814|341|342|806|343)|324|345|785|346|(52:348|(1:350)(1:351)|(1:353)(1:355)|354|966|818|356|357|816|358|359|812|360|361|810|362|(3:365|798|366)|367|783|368|369|(1:(7:371|(1:373)(2:377|378)|374|948|379|380|(6:382|(1:384)(1:386)|385|926|387|388)(1:987))(2:986|401))|402|790|403|404|779|405|406|970|407|408|409|410|964|411|412|950|413|414|415|416|936|417|418|922|419|420|909|421|(3:914|423|424)|432)(36:512|513|972|514|515|960|516|517|518|519|(7:520|941|521|522|934|523|(5:525|839|526|527|(10:529|834|530|531|830|532|533|826|534|535)(1:990))(1:989))|548|920|551|884|552|559|932|560|912|567|568|569|905|570|571|572|573|962|574|(1:576)|991|579|580|(1:582)|583)|(8:836|585|903|586|587|588|(1:590)|591)(5:597|598|599|808|600)|(11:778|609|610|804|611|612|794|613|781|614|615)(3:985|631|983)))(1:744)|728|984|745)|998))|53|(0)(0)|70|(5:73|(0)(0)|77|882|80)|87|88|874|89|90|878|91|92|(0)(0)|96|(0)(9:99|101|958|103|104|(0)(0)|108|(0)(0)|112)|116|(6:118|120|(0)(0)|728|984|745)|974|746|(2:(0)|(1:847))) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0395, code lost:
    
        r1 = r16 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0398, code lost:
    
        r36 = 4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0417 A[Catch: all -> 0x0418, TryCatch #103 {all -> 0x0418, blocks: (B:145:0x0411, B:147:0x0417, B:152:0x042b), top: B:969:0x0411 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x042b A[Catch: all -> 0x0418, TRY_LEAVE, TryCatch #103 {all -> 0x0418, blocks: (B:145:0x0411, B:147:0x0417, B:152:0x042b), top: B:969:0x0411 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0f61 A[Catch: all -> 0x0d02, Exception -> 0x0f3f, TryCatch #101 {Exception -> 0x0f3f, blocks: (B:470:0x0f38, B:472:0x0f3e, B:475:0x0f41, B:485:0x0f5b, B:487:0x0f61, B:488:0x0f62), top: B:966:0x0b84, outer: #87 }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0f62 A[Catch: all -> 0x0d02, Exception -> 0x0f3f, TRY_LEAVE, TryCatch #101 {Exception -> 0x0f3f, blocks: (B:470:0x0f38, B:472:0x0f3e, B:475:0x0f41, B:485:0x0f5b, B:487:0x0f61, B:488:0x0f62), top: B:966:0x0b84, outer: #87 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x16f6 A[Catch: Exception -> 0x17de, TRY_ENTER, TryCatch #10 {Exception -> 0x17de, blocks: (B:3:0x0031, B:5:0x0046, B:76:0x025e, B:77:0x0267, B:83:0x02bd, B:85:0x02c3, B:86:0x02c4, B:78:0x026f, B:87:0x02c5, B:89:0x0325, B:91:0x032a, B:103:0x036c, B:108:0x0388, B:112:0x0392, B:120:0x03a4, B:725:0x16f6, B:727:0x16fa, B:745:0x179b, B:733:0x171e, B:740:0x1777, B:742:0x177d, B:743:0x177e, B:735:0x1731, B:66:0x01df, B:748:0x17c4, B:750:0x17ca, B:751:0x17cb, B:753:0x17cd, B:755:0x17d3, B:756:0x17d4, B:55:0x016c, B:60:0x0173, B:758:0x17d6, B:760:0x17dc, B:761:0x17dd, B:737:0x1743, B:738:0x1775, B:80:0x027c, B:69:0x0227, B:68:0x01ea, B:62:0x01a2), top: B:796:0x0031, inners: #37, #56, #58, #63, #65 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:732:0x171b  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x1731 A[Catch: Exception -> 0x17de, TRY_LEAVE, TryCatch #10 {Exception -> 0x17de, blocks: (B:3:0x0031, B:5:0x0046, B:76:0x025e, B:77:0x0267, B:83:0x02bd, B:85:0x02c3, B:86:0x02c4, B:78:0x026f, B:87:0x02c5, B:89:0x0325, B:91:0x032a, B:103:0x036c, B:108:0x0388, B:112:0x0392, B:120:0x03a4, B:725:0x16f6, B:727:0x16fa, B:745:0x179b, B:733:0x171e, B:740:0x1777, B:742:0x177d, B:743:0x177e, B:735:0x1731, B:66:0x01df, B:748:0x17c4, B:750:0x17ca, B:751:0x17cb, B:753:0x17cd, B:755:0x17d3, B:756:0x17d4, B:55:0x016c, B:60:0x0173, B:758:0x17d6, B:760:0x17dc, B:761:0x17dd, B:737:0x1743, B:738:0x1775, B:80:0x027c, B:69:0x0227, B:68:0x01ea, B:62:0x01a2), top: B:796:0x0031, inners: #37, #56, #58, #63, #65 }] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x177f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026f A[Catch: Exception -> 0x17de, TRY_LEAVE, TryCatch #10 {Exception -> 0x17de, blocks: (B:3:0x0031, B:5:0x0046, B:76:0x025e, B:77:0x0267, B:83:0x02bd, B:85:0x02c3, B:86:0x02c4, B:78:0x026f, B:87:0x02c5, B:89:0x0325, B:91:0x032a, B:103:0x036c, B:108:0x0388, B:112:0x0392, B:120:0x03a4, B:725:0x16f6, B:727:0x16fa, B:745:0x179b, B:733:0x171e, B:740:0x1777, B:742:0x177d, B:743:0x177e, B:735:0x1731, B:66:0x01df, B:748:0x17c4, B:750:0x17ca, B:751:0x17cb, B:753:0x17cd, B:755:0x17d3, B:756:0x17d4, B:55:0x016c, B:60:0x0173, B:758:0x17d6, B:760:0x17dc, B:761:0x17dd, B:737:0x1743, B:738:0x1775, B:80:0x027c, B:69:0x0227, B:68:0x01ea, B:62:0x01a2), top: B:796:0x0031, inners: #37, #56, #58, #63, #65 }] */
    /* JADX WARN: Removed duplicated region for block: B:910:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:938:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x035c  */
    /* JADX WARN: Type inference failed for: r0v102, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v114, types: [java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v148, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v170, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v191, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v204, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v278, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r10v102 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r1v102, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r1v139, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v157, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r1v70, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r2v150, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r4v115, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r4v143, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v83, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r54v10 */
    /* JADX WARN: Type inference failed for: r54v11 */
    /* JADX WARN: Type inference failed for: r54v12 */
    /* JADX WARN: Type inference failed for: r54v13 */
    /* JADX WARN: Type inference failed for: r54v14 */
    /* JADX WARN: Type inference failed for: r54v15 */
    /* JADX WARN: Type inference failed for: r54v16 */
    /* JADX WARN: Type inference failed for: r54v17 */
    /* JADX WARN: Type inference failed for: r54v18 */
    /* JADX WARN: Type inference failed for: r54v19 */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r54v21 */
    /* JADX WARN: Type inference failed for: r54v22 */
    /* JADX WARN: Type inference failed for: r54v23 */
    /* JADX WARN: Type inference failed for: r54v24 */
    /* JADX WARN: Type inference failed for: r54v25 */
    /* JADX WARN: Type inference failed for: r54v26 */
    /* JADX WARN: Type inference failed for: r54v27 */
    /* JADX WARN: Type inference failed for: r54v28 */
    /* JADX WARN: Type inference failed for: r54v29 */
    /* JADX WARN: Type inference failed for: r54v5 */
    /* JADX WARN: Type inference failed for: r54v6 */
    /* JADX WARN: Type inference failed for: r54v8 */
    /* JADX WARN: Type inference failed for: r56v1 */
    /* JADX WARN: Type inference failed for: r56v13 */
    /* JADX WARN: Type inference failed for: r56v14 */
    /* JADX WARN: Type inference failed for: r56v15 */
    /* JADX WARN: Type inference failed for: r56v16 */
    /* JADX WARN: Type inference failed for: r56v17 */
    /* JADX WARN: Type inference failed for: r56v18 */
    /* JADX WARN: Type inference failed for: r56v19 */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r56v20 */
    /* JADX WARN: Type inference failed for: r56v21 */
    /* JADX WARN: Type inference failed for: r56v22 */
    /* JADX WARN: Type inference failed for: r56v23 */
    /* JADX WARN: Type inference failed for: r56v24 */
    /* JADX WARN: Type inference failed for: r56v25 */
    /* JADX WARN: Type inference failed for: r56v26 */
    /* JADX WARN: Type inference failed for: r56v27 */
    /* JADX WARN: Type inference failed for: r56v28 */
    /* JADX WARN: Type inference failed for: r56v29 */
    /* JADX WARN: Type inference failed for: r56v3 */
    /* JADX WARN: Type inference failed for: r56v30 */
    /* JADX WARN: Type inference failed for: r56v31 */
    /* JADX WARN: Type inference failed for: r56v33 */
    /* JADX WARN: Type inference failed for: r56v34 */
    /* JADX WARN: Type inference failed for: r56v35 */
    /* JADX WARN: Type inference failed for: r56v36 */
    /* JADX WARN: Type inference failed for: r56v37 */
    /* JADX WARN: Type inference failed for: r56v38 */
    /* JADX WARN: Type inference failed for: r56v39 */
    /* JADX WARN: Type inference failed for: r56v40 */
    /* JADX WARN: Type inference failed for: r56v41 */
    /* JADX WARN: Type inference failed for: r56v42 */
    /* JADX WARN: Type inference failed for: r56v43 */
    /* JADX WARN: Type inference failed for: r56v44 */
    /* JADX WARN: Type inference failed for: r56v6 */
    /* JADX WARN: Type inference failed for: r56v7 */
    /* JADX WARN: Type inference failed for: r56v8 */
    /* JADX WARN: Type inference failed for: r56v9 */
    /* JADX WARN: Type inference failed for: r57v1 */
    /* JADX WARN: Type inference failed for: r57v10 */
    /* JADX WARN: Type inference failed for: r57v11 */
    /* JADX WARN: Type inference failed for: r57v12 */
    /* JADX WARN: Type inference failed for: r57v13 */
    /* JADX WARN: Type inference failed for: r57v14 */
    /* JADX WARN: Type inference failed for: r57v15 */
    /* JADX WARN: Type inference failed for: r57v16 */
    /* JADX WARN: Type inference failed for: r57v17 */
    /* JADX WARN: Type inference failed for: r57v18 */
    /* JADX WARN: Type inference failed for: r57v19 */
    /* JADX WARN: Type inference failed for: r57v2 */
    /* JADX WARN: Type inference failed for: r57v20 */
    /* JADX WARN: Type inference failed for: r57v21 */
    /* JADX WARN: Type inference failed for: r57v22 */
    /* JADX WARN: Type inference failed for: r57v23 */
    /* JADX WARN: Type inference failed for: r57v24 */
    /* JADX WARN: Type inference failed for: r57v25 */
    /* JADX WARN: Type inference failed for: r57v26 */
    /* JADX WARN: Type inference failed for: r57v27 */
    /* JADX WARN: Type inference failed for: r57v28 */
    /* JADX WARN: Type inference failed for: r57v29 */
    /* JADX WARN: Type inference failed for: r57v3 */
    /* JADX WARN: Type inference failed for: r57v30 */
    /* JADX WARN: Type inference failed for: r57v32 */
    /* JADX WARN: Type inference failed for: r57v33 */
    /* JADX WARN: Type inference failed for: r57v34 */
    /* JADX WARN: Type inference failed for: r57v35 */
    /* JADX WARN: Type inference failed for: r57v36 */
    /* JADX WARN: Type inference failed for: r57v37 */
    /* JADX WARN: Type inference failed for: r57v38 */
    /* JADX WARN: Type inference failed for: r57v39 */
    /* JADX WARN: Type inference failed for: r57v4 */
    /* JADX WARN: Type inference failed for: r57v40 */
    /* JADX WARN: Type inference failed for: r57v41 */
    /* JADX WARN: Type inference failed for: r57v42 */
    /* JADX WARN: Type inference failed for: r57v43 */
    /* JADX WARN: Type inference failed for: r57v44 */
    /* JADX WARN: Type inference failed for: r57v5 */
    /* JADX WARN: Type inference failed for: r57v6 */
    /* JADX WARN: Type inference failed for: r57v7 */
    /* JADX WARN: Type inference failed for: r57v8 */
    /* JADX WARN: Type inference failed for: r57v9 */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v35, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v116, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v207, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v208, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r7v42, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v47, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v53, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v68, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v139, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v82, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v99, types: [java.lang.Class] */
    static {
        /*
            Method dump skipped, instruction units count: 6134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1jSDK.<clinit>():void");
    }

    private AFc1jSDK() {
    }

    public static Object AFInAppEventType(int i10, char c10, int i11) throws Throwable {
        int i12 = $11;
        Object obj = onConversionDataSuccess;
        $10 = ((i12 ^ 55) + ((i12 & 55) << 1)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i10), Character.valueOf(c10), Integer.valueOf(i11)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c((short) 362, bArr[346], bArr[396]), true, (ClassLoader) onAttributionFailureNative);
            String str$$c = $$c((short) x.c.TYPE_EASING, (byte) (-bArr[293]), (byte) (-bArr[4]));
            Class<?> cls2 = Integer.TYPE;
            return cls.getMethod(str$$c, cls2, Character.TYPE, cls2).invoke(obj, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static void init$0() {
        int i10 = $11;
        $10 = ((i10 & 21) + (i10 | 21)) % 128;
        byte[] bArr = new byte[1027];
        System.arraycopy("\u0016ä1üÊò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;É5\u0007é\u00131Ãø?êË\rþÿñ\u000bÿ\u0019Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0007é\u00131À\tñ\u00057ÙØ\u0004ý\röì\u0001þ\u000bõø1Ïþ\u0002\u0001\u0004\u0000ë\tøÿñ\bð\u0001\u0004\u00034½úCÜÜ\u0001\nüðþ\u0007é\u00131¾\u0003ø?êÇ\u0003\r!Ë\rþÿññ\bð\u0001\u0004\u00034½úCêË\nû\u0006>Ì\u000fñý\bøÿ\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ.Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0001óô\u000bü;¹ø\u0004ý\rö=ãÙ\u001fæöüû÷3Ýë3Õ\tìþ%Û\fûýñ\u000b\u0002û\u001cÏ\u0007þñ\u0000ï,Ûû\u0005ð-Ùõù\býë'ç\u0003\u0007ó\rò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0Å\u0015\r÷%¯\u0000ï/àüù\u0001\u001fÙõ\u000b\u0002û\u0001óô\u000bü;¹ø\u0004ý\rö=èÝë0Ûû\u0005ò\tý\u0004ú\u0000üù\u0001\u0001óô\u000bü;¹ø\u0004ý\rö=êßì\f\u001fÝë3Õ\tìþ%Û\fûýñ\u0000ï/Ò\tý àüù\u0001\u001fÙõø\t\tùûÙ+Ïþ)Í\u000fõø\u001eÙ\u0007\t\u0013÷\u0015ö¸ýM¸\u0003óþ\bÿüööQ²\u0005ýðI\u0013ø\u0014ö\u0013ú\u0012ö\u0013ö\u0016öùûÙ+Ïþ)Í\u000fõø\"íí\u000fò\u0006ï\rñ\"ëò\u0006\u0007é\u00131À\tñ\u00057éÕ\tìþ%Û\fûýññ\bð\u0001\u0004\u00034Ëïþ@ëÏþ'Ùû\u000bÿó÷\fï ë\u0002û\u0013ß\u0000ñ\u0007é\u00131Ãø?èáë\u0011\u0016Ùüùÿ\u001fÝ\u0000\u000b\u0002òû\fû\u001eÝë\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ(Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002òò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0¿\u001b\r÷%þ\u0000ï-×\tïû\fÿ\u001fÑù\u001féú\u0006ñ\bð\u0001\u0004\u00034½úCÙØ\u0004ý\rö(Õû\nö\u0006\u0000÷\u0000ï/Õ\tìþ%Û\fûýñÉ\u0001ë\u00110É\u0001ë\u00110ý÷\u0005ï\r\u0000ï,\u0000\r÷ê\u0014ùøò\u0000=Ëïþû\u000bøñ\u0012ñBÃùø\rñ\u0002\u000bó<ëùá0¿\u001b\r÷%þ\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷'íë\n!×\u0005ö\u0006õøÿõûú\fÊò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;Ê4\u0007é\u00131Ãø?¸\u0005û\nùõ\u0003ú\tú\u0006\u0016âûþ\u0001ô\u0000ï\"Ü\u0001ý\tñüù\u0000ï1Ýí\u0002\u0001õÿ\r\u0013íë\nñ\bð\u0001\u0004\u00034Ëïþ@ëÜí\tñ\u000bóù#êô\u000b\u0002û\u0007é\u00131Ãø?æÛû\u0005\u0014Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002ò\u0000ñ\u0015ã\u0007ó\r\u0007é\u00131Ãø?ãø\bË\u0013üóú\tøÿñ\bð\u0001\u0004\u00034¸\rë\u0002DØíë\u0002\u001dß\tû÷\rë\n\u001aáôý\u0000ï)Ù\u0003ó\t\u0006ó)Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131Ãø?æÛû\u0005\u0013û\u0011öì\u0001þ\u000bõø\u001eéú\u0006\u0016âûþ\u0001ô\u0007é\u00131Ãø?æÛû\u0005\u001fÝð\u000eï\u0007÷ú\u0003û\u0003+Ç\u0003\r\"Íþ\u000fæû\fû\u001fÕ\tìþò\u0000=Ëïþû\u000bøñ\u0012ñ\u0003\u000fï\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷3Ùõ\u000b\u0000í\u0003û\u0007\u0002ð\u0007é\u00131Ãø?ãÙüùÿ\u001fÝ\u0000\u000b\u0002ò".getBytes("ISO-8859-1"), 0, bArr, 0, 1027);
        $$a = bArr;
        $$b = 255;
        int i11 = $10;
        int i12 = ((i11 | 23) << 1) - (i11 ^ 23);
        $11 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    public static int valueOf(int i10) throws Throwable {
        int i11 = $10;
        Object obj = onConversionDataSuccess;
        int i12 = (((i11 | 73) << 1) - (i11 ^ 73)) % 128;
        $11 = i12;
        $10 = ((i12 & 89) + (i12 | 89)) % 128;
        try {
            return ((Integer) Class.forName($$c((short) 362, r4[346], r4[396]), true, (ClassLoader) onAttributionFailureNative).getMethod($$c((short) 652, r4[139], (byte) (-$$a[4])), Integer.TYPE).invoke(obj, Integer.valueOf(i10))).intValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static int valueOf(Object obj) throws Throwable {
        int i10 = $11;
        Object obj2 = onConversionDataSuccess;
        $10 = (i10 + 47) % 128;
        try {
            int iIntValue = ((Integer) Class.forName($$c((short) 362, r4[346], r4[396]), true, (ClassLoader) onAttributionFailureNative).getMethod($$c((short) 652, r4[139], (byte) (-$$a[4])), Object.class).invoke(obj2, obj)).intValue();
            int i11 = $10;
            $11 = (((i11 | 57) << 1) - (i11 ^ 57)) % 128;
            return iIntValue;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
