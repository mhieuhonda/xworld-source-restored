package com.sensorsdata.analytics.android.sdk.encrypt.biz;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.core.SAContextManager;
import com.sensorsdata.analytics.android.sdk.encrypt.SAEncryptListener;
import com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SAEventEncryptTools {
    private final SecretKeyManager mSecretKeyManager;
    private SecreteKey mSecreteKey;

    public SAEventEncryptTools(SAContextManager sAContextManager) {
        this.mSecretKeyManager = SecretKeyManager.getInstance(sAContextManager);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0023: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:36), block:B:11:0x0023 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] gzipEventData(java.lang.String r4) throws java.lang.Throwable {
        /*
            r3 = this;
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r1.<init>()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            byte[] r4 = r4.getBytes()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.write(r4)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.finish()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.close()     // Catch: java.lang.Exception -> L1d
            return r4
        L1d:
            r0 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
            return r4
        L22:
            r4 = move-exception
            r0 = r2
            goto L39
        L25:
            r4 = move-exception
            goto L2b
        L27:
            r4 = move-exception
            goto L39
        L29:
            r4 = move-exception
            r2 = r0
        L2b:
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r4)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L38
            r2.close()     // Catch: java.lang.Exception -> L34
            goto L38
        L34:
            r4 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r4)
        L38:
            return r0
        L39:
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.lang.Exception -> L3f
            goto L43
        L3f:
            r0 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.encrypt.biz.SAEventEncryptTools.gzipEventData(java.lang.String):byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:2:0x0000, B:4:0x000a, B:9:0x001d, B:12:0x0028, B:14:0x0034, B:15:0x0040, B:18:0x004b, B:21:0x005e, B:23:0x007a), top: B:28:0x0000 }] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T encryptTrackData(T r5) {
        /*
            r4 = this;
            com.sensorsdata.analytics.android.sdk.encrypt.biz.SecretKeyManager r0 = r4.mSecretKeyManager     // Catch: java.lang.Exception -> L1b
            com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey r1 = r4.mSecreteKey     // Catch: java.lang.Exception -> L1b
            boolean r0 = r0.isSecretKeyNull(r1)     // Catch: java.lang.Exception -> L1b
            if (r0 == 0) goto L1d
            com.sensorsdata.analytics.android.sdk.encrypt.biz.SecretKeyManager r0 = r4.mSecretKeyManager     // Catch: java.lang.Exception -> L1b
            com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey r0 = r0.loadSecretKey()     // Catch: java.lang.Exception -> L1b
            r4.mSecreteKey = r0     // Catch: java.lang.Exception -> L1b
            com.sensorsdata.analytics.android.sdk.encrypt.biz.SecretKeyManager r1 = r4.mSecretKeyManager     // Catch: java.lang.Exception -> L1b
            boolean r0 = r1.isSecretKeyNull(r0)     // Catch: java.lang.Exception -> L1b
            if (r0 == 0) goto L1d
            goto L4a
        L1b:
            r0 = move-exception
            goto L80
        L1d:
            com.sensorsdata.analytics.android.sdk.encrypt.biz.SecretKeyManager r0 = r4.mSecretKeyManager     // Catch: java.lang.Exception -> L1b
            com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey r1 = r4.mSecreteKey     // Catch: java.lang.Exception -> L1b
            com.sensorsdata.analytics.android.sdk.encrypt.SAEncryptListener r0 = r0.getEncryptListener(r1)     // Catch: java.lang.Exception -> L1b
            if (r0 != 0) goto L28
            goto L4a
        L28:
            com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey r1 = r4.mSecreteKey     // Catch: java.lang.Exception -> L1b
            java.lang.String r1 = r1.key     // Catch: java.lang.Exception -> L1b
            java.lang.String r2 = "EC:"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Exception -> L1b
            if (r2 == 0) goto L40
            java.lang.String r2 = ":"
            int r2 = r1.indexOf(r2)     // Catch: java.lang.Exception -> L1b
            int r2 = r2 + 1
            java.lang.String r1 = r1.substring(r2)     // Catch: java.lang.Exception -> L1b
        L40:
            java.lang.String r1 = r0.encryptSymmetricKeyWithPublicKey(r1)     // Catch: java.lang.Exception -> L1b
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L1b
            if (r2 == 0) goto L4b
        L4a:
            return r5
        L4b:
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Exception -> L1b
            byte[] r2 = r4.gzipEventData(r2)     // Catch: java.lang.Exception -> L1b
            java.lang.String r0 = r0.encryptEvent(r2)     // Catch: java.lang.Exception -> L1b
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L1b
            if (r2 == 0) goto L5e
            return r5
        L5e:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1b
            r2.<init>()     // Catch: java.lang.Exception -> L1b
            java.lang.String r3 = "ekey"
            r2.put(r3, r1)     // Catch: java.lang.Exception -> L1b
            java.lang.String r1 = "pkv"
            com.sensorsdata.analytics.android.sdk.encrypt.SecreteKey r3 = r4.mSecreteKey     // Catch: java.lang.Exception -> L1b
            int r3 = r3.version     // Catch: java.lang.Exception -> L1b
            r2.put(r1, r3)     // Catch: java.lang.Exception -> L1b
            java.lang.String r1 = "payloads"
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L1b
            boolean r0 = r5 instanceof java.lang.String     // Catch: java.lang.Exception -> L1b
            if (r0 == 0) goto L7f
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Exception -> L1b
            return r5
        L7f:
            return r2
        L80:
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.encrypt.biz.SAEventEncryptTools.encryptTrackData(java.lang.Object):java.lang.Object");
    }

    public SAEncryptListener getEncryptListener() {
        try {
            if (this.mSecretKeyManager.isSecretKeyNull(this.mSecreteKey)) {
                SecreteKey secreteKeyLoadSecretKey = this.mSecretKeyManager.loadSecretKey();
                this.mSecreteKey = secreteKeyLoadSecretKey;
                if (this.mSecretKeyManager.isSecretKeyNull(secreteKeyLoadSecretKey)) {
                    return null;
                }
            }
            return this.mSecretKeyManager.getEncryptListener(this.mSecreteKey);
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [T, org.json.JSONObject] */
    public <T> T encryptTrackData(T t10, SecreteKey secreteKey) {
        SAEncryptListener encryptListener;
        try {
            if (!this.mSecretKeyManager.isSecretKeyNull(secreteKey) && (encryptListener = this.mSecretKeyManager.getEncryptListener(secreteKey)) != null) {
                String strSubstring = secreteKey.key;
                if (strSubstring.startsWith("EC:")) {
                    strSubstring = strSubstring.substring(strSubstring.indexOf(":") + 1);
                }
                String strEncryptSymmetricKeyWithPublicKey = encryptListener.encryptSymmetricKeyWithPublicKey(strSubstring);
                if (!TextUtils.isEmpty(strEncryptSymmetricKeyWithPublicKey)) {
                    String strEncryptEvent = encryptListener.encryptEvent(gzipEventData(t10.toString()));
                    if (TextUtils.isEmpty(strEncryptEvent)) {
                        return t10;
                    }
                    ?? r22 = (T) new JSONObject();
                    r22.put("ekey", strEncryptSymmetricKeyWithPublicKey);
                    r22.put("pkv", secreteKey.version);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(strEncryptEvent);
                    r22.put("payloads", jSONArray);
                    return t10 instanceof String ? (T) r22.toString() : r22;
                }
            }
            return t10;
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            return t10;
        }
    }
}
