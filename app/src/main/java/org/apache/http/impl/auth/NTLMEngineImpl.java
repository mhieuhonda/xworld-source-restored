package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public final class NTLMEngineImpl implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f34526a = Charset.forName("UnicodeLittleUnmarked");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f34527b = org.apache.http.b.ASCII;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SecureRandom f34528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f34529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f34530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f34531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f34532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f34533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f34534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f34535j;

    public enum Mode {
        CLIENT,
        SERVER
    }

    public static class a {
        protected final byte[] challenge;
        protected byte[] clientChallenge;
        protected byte[] clientChallenge2;
        protected final long currentTime;
        protected final String domain;
        protected byte[] lanManagerSessionKey;
        protected byte[] lm2SessionResponse;
        protected byte[] lmHash;
        protected byte[] lmResponse;
        protected byte[] lmUserSessionKey;
        protected byte[] lmv2Hash;
        protected byte[] lmv2Response;
        protected byte[] ntlm2SessionResponse;
        protected byte[] ntlm2SessionResponseUserSessionKey;
        protected byte[] ntlmHash;
        protected byte[] ntlmResponse;
        protected byte[] ntlmUserSessionKey;
        protected byte[] ntlmv2Blob;
        protected byte[] ntlmv2Hash;
        protected byte[] ntlmv2Response;
        protected byte[] ntlmv2UserSessionKey;
        protected final String password;
        protected final Random random;
        protected byte[] secondaryKey;
        protected final String target;
        protected final byte[] targetInformation;
        protected byte[] timestamp;
        protected final String user;

        @Deprecated
        public a(String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            this(NTLMEngineImpl.f34528c, System.currentTimeMillis(), str, str2, str3, bArr, str4, bArr2, bArr3, bArr4, bArr5, bArr6);
        }

        public byte[] getClientChallenge() throws NTLMEngineException {
            if (this.clientChallenge == null) {
                this.clientChallenge = NTLMEngineImpl.M(this.random);
            }
            return this.clientChallenge;
        }

        public byte[] getClientChallenge2() throws NTLMEngineException {
            if (this.clientChallenge2 == null) {
                this.clientChallenge2 = NTLMEngineImpl.M(this.random);
            }
            return this.clientChallenge2;
        }

        public byte[] getLM2SessionResponse() throws NTLMEngineException {
            if (this.lm2SessionResponse == null) {
                byte[] clientChallenge = getClientChallenge();
                byte[] bArr = new byte[24];
                this.lm2SessionResponse = bArr;
                System.arraycopy(clientChallenge, 0, bArr, 0, clientChallenge.length);
                byte[] bArr2 = this.lm2SessionResponse;
                Arrays.fill(bArr2, clientChallenge.length, bArr2.length, (byte) 0);
            }
            return this.lm2SessionResponse;
        }

        public byte[] getLMHash() throws NTLMEngineException {
            if (this.lmHash == null) {
                this.lmHash = NTLMEngineImpl.I(this.password);
            }
            return this.lmHash;
        }

        public byte[] getLMResponse() throws NTLMEngineException {
            if (this.lmResponse == null) {
                this.lmResponse = NTLMEngineImpl.J(getLMHash(), this.challenge);
            }
            return this.lmResponse;
        }

        public byte[] getLMUserSessionKey() throws NTLMEngineException {
            if (this.lmUserSessionKey == null) {
                this.lmUserSessionKey = new byte[16];
                System.arraycopy(getLMHash(), 0, this.lmUserSessionKey, 0, 8);
                Arrays.fill(this.lmUserSessionKey, 8, 16, (byte) 0);
            }
            return this.lmUserSessionKey;
        }

        public byte[] getLMv2Hash() throws NTLMEngineException {
            if (this.lmv2Hash == null) {
                this.lmv2Hash = NTLMEngineImpl.K(this.domain, this.user, getNTLMHash());
            }
            return this.lmv2Hash;
        }

        public byte[] getLMv2Response() throws NTLMEngineException {
            if (this.lmv2Response == null) {
                this.lmv2Response = NTLMEngineImpl.L(getLMv2Hash(), this.challenge, getClientChallenge());
            }
            return this.lmv2Response;
        }

        public byte[] getLanManagerSessionKey() throws NTLMEngineException {
            if (this.lanManagerSessionKey == null) {
                try {
                    byte[] bArr = new byte[14];
                    System.arraycopy(getLMHash(), 0, bArr, 0, 8);
                    Arrays.fill(bArr, 8, 14, (byte) -67);
                    Key keyB = NTLMEngineImpl.B(bArr, 0);
                    Key keyB2 = NTLMEngineImpl.B(bArr, 7);
                    byte[] bArr2 = new byte[8];
                    System.arraycopy(getLMResponse(), 0, bArr2, 0, 8);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, keyB);
                    byte[] bArrDoFinal = cipher.doFinal(bArr2);
                    Cipher cipher2 = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher2.init(1, keyB2);
                    byte[] bArrDoFinal2 = cipher2.doFinal(bArr2);
                    byte[] bArr3 = new byte[16];
                    this.lanManagerSessionKey = bArr3;
                    System.arraycopy(bArrDoFinal, 0, bArr3, 0, bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal2, 0, this.lanManagerSessionKey, bArrDoFinal.length, bArrDoFinal2.length);
                } catch (Exception e10) {
                    throw new NTLMEngineException(e10.getMessage(), e10);
                }
            }
            return this.lanManagerSessionKey;
        }

        public byte[] getNTLM2SessionResponse() throws NTLMEngineException {
            if (this.ntlm2SessionResponse == null) {
                this.ntlm2SessionResponse = NTLMEngineImpl.O(getNTLMHash(), this.challenge, getClientChallenge());
            }
            return this.ntlm2SessionResponse;
        }

        public byte[] getNTLM2SessionResponseUserSessionKey() throws NTLMEngineException {
            if (this.ntlm2SessionResponseUserSessionKey == null) {
                byte[] lM2SessionResponse = getLM2SessionResponse();
                byte[] bArr = this.challenge;
                byte[] bArr2 = new byte[bArr.length + lM2SessionResponse.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(lM2SessionResponse, 0, bArr2, this.challenge.length, lM2SessionResponse.length);
                this.ntlm2SessionResponseUserSessionKey = NTLMEngineImpl.H(bArr2, getNTLMUserSessionKey());
            }
            return this.ntlm2SessionResponseUserSessionKey;
        }

        public byte[] getNTLMHash() throws NTLMEngineException {
            if (this.ntlmHash == null) {
                this.ntlmHash = NTLMEngineImpl.P(this.password);
            }
            return this.ntlmHash;
        }

        public byte[] getNTLMResponse() throws NTLMEngineException {
            if (this.ntlmResponse == null) {
                this.ntlmResponse = NTLMEngineImpl.J(getNTLMHash(), this.challenge);
            }
            return this.ntlmResponse;
        }

        public byte[] getNTLMUserSessionKey() throws NTLMEngineException {
            if (this.ntlmUserSessionKey == null) {
                c cVar = new c();
                cVar.b(getNTLMHash());
                this.ntlmUserSessionKey = cVar.a();
            }
            return this.ntlmUserSessionKey;
        }

        public byte[] getNTLMv2Blob() throws NTLMEngineException {
            if (this.ntlmv2Blob == null) {
                this.ntlmv2Blob = NTLMEngineImpl.A(getClientChallenge2(), this.targetInformation, getTimestamp());
            }
            return this.ntlmv2Blob;
        }

        public byte[] getNTLMv2Hash() throws NTLMEngineException {
            if (this.ntlmv2Hash == null) {
                this.ntlmv2Hash = NTLMEngineImpl.Q(this.domain, this.user, getNTLMHash());
            }
            return this.ntlmv2Hash;
        }

        public byte[] getNTLMv2Response() throws NTLMEngineException {
            if (this.ntlmv2Response == null) {
                this.ntlmv2Response = NTLMEngineImpl.L(getNTLMv2Hash(), this.challenge, getNTLMv2Blob());
            }
            return this.ntlmv2Response;
        }

        public byte[] getNTLMv2UserSessionKey() throws NTLMEngineException {
            if (this.ntlmv2UserSessionKey == null) {
                byte[] nTLMv2Hash = getNTLMv2Hash();
                byte[] bArr = new byte[16];
                System.arraycopy(getNTLMv2Response(), 0, bArr, 0, 16);
                this.ntlmv2UserSessionKey = NTLMEngineImpl.H(bArr, nTLMv2Hash);
            }
            return this.ntlmv2UserSessionKey;
        }

        public byte[] getSecondaryKey() throws NTLMEngineException {
            if (this.secondaryKey == null) {
                this.secondaryKey = NTLMEngineImpl.N(this.random);
            }
            return this.secondaryKey;
        }

        public byte[] getTimestamp() {
            if (this.timestamp == null) {
                long j10 = (this.currentTime + 11644473600000L) * 10000;
                this.timestamp = new byte[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    this.timestamp[i10] = (byte) j10;
                    j10 >>>= 8;
                }
            }
            return this.timestamp;
        }

        public a(Random random, long j10, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            this.lmHash = null;
            this.lmResponse = null;
            this.ntlmHash = null;
            this.ntlmResponse = null;
            this.ntlmv2Hash = null;
            this.lmv2Hash = null;
            this.lmv2Response = null;
            this.ntlmv2Blob = null;
            this.ntlmv2Response = null;
            this.ntlm2SessionResponse = null;
            this.lm2SessionResponse = null;
            this.lmUserSessionKey = null;
            this.ntlmUserSessionKey = null;
            this.ntlmv2UserSessionKey = null;
            this.ntlm2SessionResponseUserSessionKey = null;
            this.lanManagerSessionKey = null;
            this.random = random;
            this.currentTime = j10;
            this.domain = str;
            this.target = str4;
            this.user = str2;
            this.password = str3;
            this.challenge = bArr;
            this.targetInformation = bArr2;
            this.clientChallenge = bArr3;
            this.clientChallenge2 = bArr4;
            this.secondaryKey = bArr5;
            this.timestamp = bArr6;
        }

        @Deprecated
        public a(String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2) {
            this(NTLMEngineImpl.f34528c, System.currentTimeMillis(), str, str2, str3, bArr, str4, bArr2);
        }

        public a(Random random, long j10, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2) {
            this(random, j10, str, str2, str3, bArr, str4, bArr2, null, null, null, null);
        }
    }

    public static class b {
        protected final byte[] ipad;
        protected final MessageDigest md5;
        protected final byte[] opad;

        public b(byte[] bArr) {
            MessageDigest messageDigestD = NTLMEngineImpl.D();
            this.md5 = messageDigestD;
            this.ipad = new byte[64];
            this.opad = new byte[64];
            int length = bArr.length;
            if (length > 64) {
                messageDigestD.update(bArr);
                bArr = messageDigestD.digest();
                length = bArr.length;
            }
            int i10 = 0;
            while (i10 < length) {
                this.ipad[i10] = (byte) (54 ^ bArr[i10]);
                this.opad[i10] = (byte) (92 ^ bArr[i10]);
                i10++;
            }
            while (i10 < 64) {
                this.ipad[i10] = 54;
                this.opad[i10] = 92;
                i10++;
            }
            this.md5.reset();
            this.md5.update(this.ipad);
        }

        public byte[] a() {
            byte[] bArrDigest = this.md5.digest();
            this.md5.update(this.opad);
            return this.md5.digest(bArrDigest);
        }

        public void b(byte[] bArr) {
            this.md5.update(bArr);
        }
    }

    public static class c {
        protected int A = 1732584193;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        protected int f34536B = -271733879;
        protected int C = -1732584194;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        protected int f34537D = 271733878;
        protected long count = 0;
        protected final byte[] dataBuffer = new byte[64];

        public byte[] a() {
            int i10 = (int) (this.count & 63);
            int i11 = i10 < 56 ? 56 - i10 : 120 - i10;
            byte[] bArr = new byte[i11 + 8];
            bArr[0] = -128;
            for (int i12 = 0; i12 < 8; i12++) {
                bArr[i11 + i12] = (byte) ((this.count * 8) >>> (i12 * 8));
            }
            b(bArr);
            byte[] bArr2 = new byte[16];
            NTLMEngineImpl.X(bArr2, this.A, 0);
            NTLMEngineImpl.X(bArr2, this.f34536B, 4);
            NTLMEngineImpl.X(bArr2, this.C, 8);
            NTLMEngineImpl.X(bArr2, this.f34537D, 12);
            return bArr2;
        }

        public void b(byte[] bArr) {
            byte[] bArr2;
            int i10 = (int) (this.count & 63);
            int i11 = 0;
            while (true) {
                int length = (bArr.length - i11) + i10;
                bArr2 = this.dataBuffer;
                if (length < bArr2.length) {
                    break;
                }
                int length2 = bArr2.length - i10;
                System.arraycopy(bArr, i11, bArr2, i10, length2);
                this.count += (long) length2;
                i11 += length2;
                processBuffer();
                i10 = 0;
            }
            if (i11 < bArr.length) {
                int length3 = bArr.length - i11;
                System.arraycopy(bArr, i11, bArr2, i10, length3);
                this.count += (long) length3;
            }
        }

        public void processBuffer() {
            int[] iArr = new int[16];
            for (int i10 = 0; i10 < 16; i10++) {
                byte[] bArr = this.dataBuffer;
                int i11 = i10 * 4;
                iArr[i10] = (bArr[i11] & 255) + ((bArr[i11 + 1] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + ((bArr[i11 + 3] & 255) << 24);
            }
            int i12 = this.A;
            int i13 = this.f34536B;
            int i14 = this.C;
            int i15 = this.f34537D;
            round1(iArr);
            round2(iArr);
            round3(iArr);
            this.A += i12;
            this.f34536B += i13;
            this.C += i14;
            this.f34537D += i15;
        }

        public void round1(int[] iArr) {
            int iV = NTLMEngineImpl.V(this.A + NTLMEngineImpl.a(this.f34536B, this.C, this.f34537D) + iArr[0], 3);
            this.A = iV;
            int iV2 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.a(iV, this.f34536B, this.C) + iArr[1], 7);
            this.f34537D = iV2;
            int iV3 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.a(iV2, this.A, this.f34536B) + iArr[2], 11);
            this.C = iV3;
            int iV4 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.a(iV3, this.f34537D, this.A) + iArr[3], 19);
            this.f34536B = iV4;
            int iV5 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.a(iV4, this.C, this.f34537D) + iArr[4], 3);
            this.A = iV5;
            int iV6 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.a(iV5, this.f34536B, this.C) + iArr[5], 7);
            this.f34537D = iV6;
            int iV7 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.a(iV6, this.A, this.f34536B) + iArr[6], 11);
            this.C = iV7;
            int iV8 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.a(iV7, this.f34537D, this.A) + iArr[7], 19);
            this.f34536B = iV8;
            int iV9 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.a(iV8, this.C, this.f34537D) + iArr[8], 3);
            this.A = iV9;
            int iV10 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.a(iV9, this.f34536B, this.C) + iArr[9], 7);
            this.f34537D = iV10;
            int iV11 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.a(iV10, this.A, this.f34536B) + iArr[10], 11);
            this.C = iV11;
            int iV12 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.a(iV11, this.f34537D, this.A) + iArr[11], 19);
            this.f34536B = iV12;
            int iV13 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.a(iV12, this.C, this.f34537D) + iArr[12], 3);
            this.A = iV13;
            int iV14 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.a(iV13, this.f34536B, this.C) + iArr[13], 7);
            this.f34537D = iV14;
            int iV15 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.a(iV14, this.A, this.f34536B) + iArr[14], 11);
            this.C = iV15;
            this.f34536B = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.a(iV15, this.f34537D, this.A) + iArr[15], 19);
        }

        public void round2(int[] iArr) {
            int iV = NTLMEngineImpl.V(this.A + NTLMEngineImpl.b(this.f34536B, this.C, this.f34537D) + iArr[0] + 1518500249, 3);
            this.A = iV;
            int iV2 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.b(iV, this.f34536B, this.C) + iArr[4] + 1518500249, 5);
            this.f34537D = iV2;
            int iV3 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.b(iV2, this.A, this.f34536B) + iArr[8] + 1518500249, 9);
            this.C = iV3;
            int iV4 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.b(iV3, this.f34537D, this.A) + iArr[12] + 1518500249, 13);
            this.f34536B = iV4;
            int iV5 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.b(iV4, this.C, this.f34537D) + iArr[1] + 1518500249, 3);
            this.A = iV5;
            int iV6 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.b(iV5, this.f34536B, this.C) + iArr[5] + 1518500249, 5);
            this.f34537D = iV6;
            int iV7 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.b(iV6, this.A, this.f34536B) + iArr[9] + 1518500249, 9);
            this.C = iV7;
            int iV8 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.b(iV7, this.f34537D, this.A) + iArr[13] + 1518500249, 13);
            this.f34536B = iV8;
            int iV9 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.b(iV8, this.C, this.f34537D) + iArr[2] + 1518500249, 3);
            this.A = iV9;
            int iV10 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.b(iV9, this.f34536B, this.C) + iArr[6] + 1518500249, 5);
            this.f34537D = iV10;
            int iV11 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.b(iV10, this.A, this.f34536B) + iArr[10] + 1518500249, 9);
            this.C = iV11;
            int iV12 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.b(iV11, this.f34537D, this.A) + iArr[14] + 1518500249, 13);
            this.f34536B = iV12;
            int iV13 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.b(iV12, this.C, this.f34537D) + iArr[3] + 1518500249, 3);
            this.A = iV13;
            int iV14 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.b(iV13, this.f34536B, this.C) + iArr[7] + 1518500249, 5);
            this.f34537D = iV14;
            int iV15 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.b(iV14, this.A, this.f34536B) + iArr[11] + 1518500249, 9);
            this.C = iV15;
            this.f34536B = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.b(iV15, this.f34537D, this.A) + iArr[15] + 1518500249, 13);
        }

        public void round3(int[] iArr) {
            int iV = NTLMEngineImpl.V(this.A + NTLMEngineImpl.c(this.f34536B, this.C, this.f34537D) + iArr[0] + 1859775393, 3);
            this.A = iV;
            int iV2 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.c(iV, this.f34536B, this.C) + iArr[8] + 1859775393, 9);
            this.f34537D = iV2;
            int iV3 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.c(iV2, this.A, this.f34536B) + iArr[4] + 1859775393, 11);
            this.C = iV3;
            int iV4 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.c(iV3, this.f34537D, this.A) + iArr[12] + 1859775393, 15);
            this.f34536B = iV4;
            int iV5 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.c(iV4, this.C, this.f34537D) + iArr[2] + 1859775393, 3);
            this.A = iV5;
            int iV6 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.c(iV5, this.f34536B, this.C) + iArr[10] + 1859775393, 9);
            this.f34537D = iV6;
            int iV7 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.c(iV6, this.A, this.f34536B) + iArr[6] + 1859775393, 11);
            this.C = iV7;
            int iV8 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.c(iV7, this.f34537D, this.A) + iArr[14] + 1859775393, 15);
            this.f34536B = iV8;
            int iV9 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.c(iV8, this.C, this.f34537D) + iArr[1] + 1859775393, 3);
            this.A = iV9;
            int iV10 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.c(iV9, this.f34536B, this.C) + iArr[9] + 1859775393, 9);
            this.f34537D = iV10;
            int iV11 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.c(iV10, this.A, this.f34536B) + iArr[5] + 1859775393, 11);
            this.C = iV11;
            int iV12 = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.c(iV11, this.f34537D, this.A) + iArr[13] + 1859775393, 15);
            this.f34536B = iV12;
            int iV13 = NTLMEngineImpl.V(this.A + NTLMEngineImpl.c(iV12, this.C, this.f34537D) + iArr[3] + 1859775393, 3);
            this.A = iV13;
            int iV14 = NTLMEngineImpl.V(this.f34537D + NTLMEngineImpl.c(iV13, this.f34536B, this.C) + iArr[11] + 1859775393, 9);
            this.f34537D = iV14;
            int iV15 = NTLMEngineImpl.V(this.C + NTLMEngineImpl.c(iV14, this.A, this.f34536B) + iArr[7] + 1859775393, 11);
            this.C = iV15;
            this.f34536B = NTLMEngineImpl.V(this.f34536B + NTLMEngineImpl.c(iV15, this.f34537D, this.A) + iArr[15] + 1859775393, 15);
        }
    }

    public static class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f34538a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f34539b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34540c = a();

        public final int a() {
            return -1576500735;
        }

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.d
        public void buildMessage() {
            byte[] bArr = this.f34539b;
            int length = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.f34538a;
            int length2 = bArr2 != null ? bArr2.length : 0;
            prepareResponse(length2 + 40 + length, 1);
            addULong(this.f34540c);
            addUShort(length);
            addUShort(length);
            addULong(length2 + 40);
            addUShort(length2);
            addUShort(length2);
            addULong(40);
            addUShort(261);
            addULong(2600);
            addUShort(3840);
            byte[] bArr3 = this.f34538a;
            if (bArr3 != null) {
                addBytes(bArr3);
            }
            byte[] bArr4 = this.f34539b;
            if (bArr4 != null) {
                addBytes(bArr4);
            }
        }
    }

    public static class f extends d {
        protected final byte[] challenge;
        protected final int flags;
        protected String target;
        protected byte[] targetInfo;

        public f(String str) {
            this(org.apache.commons.codec.binary.a.decodeBase64(str.getBytes(NTLMEngineImpl.f34527b)));
        }

        public byte[] a() {
            return this.challenge;
        }

        public int b() {
            return this.flags;
        }

        public String c() {
            return this.target;
        }

        public byte[] d() {
            return this.targetInfo;
        }

        public f(byte[] bArr) throws NTLMEngineException {
            super(bArr, 2);
            byte[] bArr2 = new byte[8];
            this.challenge = bArr2;
            readBytes(bArr2, 24);
            int uLong = readULong(20);
            this.flags = uLong;
            this.target = null;
            if (getMessageLength() >= 20) {
                byte[] securityBuffer = readSecurityBuffer(12);
                if (securityBuffer.length != 0) {
                    this.target = new String(securityBuffer, NTLMEngineImpl.C(uLong));
                }
            }
            this.targetInfo = null;
            if (getMessageLength() >= 48) {
                byte[] securityBuffer2 = readSecurityBuffer(40);
                if (securityBuffer2.length != 0) {
                    this.targetInfo = securityBuffer2;
                }
            }
        }
    }

    public static class g extends d {
        protected final boolean computeMic;
        protected final byte[] domainBytes;
        protected final byte[] exportedSessionKey;
        protected final byte[] hostBytes;
        protected byte[] lmResp;
        protected byte[] ntResp;
        protected final byte[] sessionKey;
        protected final byte[] type1Message;
        protected final int type2Flags;
        protected final byte[] type2Message;
        protected final byte[] userBytes;

        public g(String str, String str2, String str3, String str4, byte[] bArr, int i10, String str5, byte[] bArr2) {
            this(str, str2, str3, str4, bArr, i10, str5, bArr2, null, null, null);
        }

        public final byte[] a(byte[] bArr, Certificate certificate) throws NTLMEngineException {
            byte[] bArr2 = new byte[bArr.length + 28];
            int length = bArr.length;
            int i10 = length - 4;
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            NTLMEngineImpl.Y(bArr2, 6, i10);
            NTLMEngineImpl.Y(bArr2, 4, length - 2);
            NTLMEngineImpl.X(bArr2, 2, length);
            NTLMEngineImpl.Y(bArr2, 10, length + 4);
            NTLMEngineImpl.Y(bArr2, 16, length + 6);
            try {
                byte[] bArrDigest = MessageDigest.getInstance(n.SHA_256).digest(certificate.getEncoded());
                byte[] bArr3 = new byte[NTLMEngineImpl.f34534i.length + 20 + bArrDigest.length];
                NTLMEngineImpl.X(bArr3, 53, 16);
                System.arraycopy(NTLMEngineImpl.f34534i, 0, bArr3, 20, NTLMEngineImpl.f34534i.length);
                System.arraycopy(bArrDigest, 0, bArr3, NTLMEngineImpl.f34534i.length + 20, bArrDigest.length);
                System.arraycopy(NTLMEngineImpl.D().digest(bArr3), 0, bArr2, length + 8, 16);
                return bArr2;
            } catch (NoSuchAlgorithmException e10) {
                throw new NTLMEngineException(e10.getMessage(), e10);
            } catch (CertificateEncodingException e11) {
                throw new NTLMEngineException(e11.getMessage(), e11);
            }
        }

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.d
        public void buildMessage() {
            int i10;
            int length = this.ntResp.length;
            int length2 = this.lmResp.length;
            byte[] bArr = this.domainBytes;
            int length3 = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.hostBytes;
            int length4 = bArr2 != null ? bArr2.length : 0;
            int length5 = this.userBytes.length;
            byte[] bArr3 = this.sessionKey;
            int length6 = bArr3 != null ? bArr3.length : 0;
            int i11 = (this.computeMic ? 16 : 0) + 72;
            int i12 = i11 + length2;
            int i13 = i12 + length;
            int i14 = i13 + length3;
            int i15 = i14 + length5;
            int i16 = i15 + length4;
            prepareResponse(i16 + length6, 3);
            addUShort(length2);
            addUShort(length2);
            addULong(i11);
            addUShort(length);
            addUShort(length);
            addULong(i12);
            addUShort(length3);
            addUShort(length3);
            addULong(i13);
            addUShort(length5);
            addUShort(length5);
            addULong(i14);
            addUShort(length4);
            addUShort(length4);
            addULong(i15);
            addUShort(length6);
            addUShort(length6);
            addULong(i16);
            addULong(this.type2Flags);
            addUShort(261);
            addULong(2600);
            addUShort(3840);
            if (this.computeMic) {
                i10 = this.currentOutputPosition;
                this.currentOutputPosition = i10 + 16;
            } else {
                i10 = -1;
            }
            addBytes(this.lmResp);
            addBytes(this.ntResp);
            addBytes(this.domainBytes);
            addBytes(this.userBytes);
            addBytes(this.hostBytes);
            byte[] bArr4 = this.sessionKey;
            if (bArr4 != null) {
                addBytes(bArr4);
            }
            if (this.computeMic) {
                b bVar = new b(this.exportedSessionKey);
                bVar.b(this.type1Message);
                bVar.b(this.type2Message);
                bVar.b(this.messageContents);
                byte[] bArrA = bVar.a();
                System.arraycopy(bArrA, 0, this.messageContents, i10, bArrA.length);
            }
        }

        public byte[] getEncryptedRandomSessionKey() {
            return this.sessionKey;
        }

        public byte[] getExportedSessionKey() {
            return this.exportedSessionKey;
        }

        public g(String str, String str2, String str3, String str4, byte[] bArr, int i10, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) {
            this(NTLMEngineImpl.f34528c, System.currentTimeMillis(), str, str2, str3, str4, bArr, i10, str5, bArr2, certificate, bArr3, bArr4);
        }

        public g(Random random, long j10, String str, String str2, String str3, String str4, byte[] bArr, int i10, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) throws NTLMEngineException {
            byte[] bArr5;
            byte[] lMUserSessionKey;
            if (random != null) {
                this.type2Flags = i10;
                this.type1Message = bArr3;
                this.type2Message = bArr4;
                String strZ = NTLMEngineImpl.z(str2);
                String strY = NTLMEngineImpl.y(str);
                if (certificate != null) {
                    byte[] bArrA = a(bArr2, certificate);
                    this.computeMic = true;
                    bArr5 = bArrA;
                } else {
                    this.computeMic = false;
                    bArr5 = bArr2;
                }
                a aVar = new a(random, j10, strY, str3, str4, bArr, str5, bArr5);
                try {
                    if ((8388608 & i10) != 0 && bArr2 != null && str5 != null) {
                        this.ntResp = aVar.getNTLMv2Response();
                        this.lmResp = aVar.getLMv2Response();
                        if ((i10 & 128) != 0) {
                            lMUserSessionKey = aVar.getLanManagerSessionKey();
                        } else {
                            lMUserSessionKey = aVar.getNTLMv2UserSessionKey();
                        }
                    } else if ((524288 & i10) != 0) {
                        this.ntResp = aVar.getNTLM2SessionResponse();
                        this.lmResp = aVar.getLM2SessionResponse();
                        if ((i10 & 128) != 0) {
                            lMUserSessionKey = aVar.getLanManagerSessionKey();
                        } else {
                            lMUserSessionKey = aVar.getNTLM2SessionResponseUserSessionKey();
                        }
                    } else {
                        this.ntResp = aVar.getNTLMResponse();
                        this.lmResp = aVar.getLMResponse();
                        if ((i10 & 128) != 0) {
                            lMUserSessionKey = aVar.getLanManagerSessionKey();
                        } else {
                            lMUserSessionKey = aVar.getNTLMUserSessionKey();
                        }
                    }
                } catch (NTLMEngineException unused) {
                    this.ntResp = new byte[0];
                    this.lmResp = aVar.getLMResponse();
                    if ((i10 & 128) != 0) {
                        lMUserSessionKey = aVar.getLanManagerSessionKey();
                    } else {
                        lMUserSessionKey = aVar.getLMUserSessionKey();
                    }
                }
                if ((i10 & 16) != 0) {
                    if ((1073741824 & i10) != 0) {
                        byte[] secondaryKey = aVar.getSecondaryKey();
                        this.exportedSessionKey = secondaryKey;
                        this.sessionKey = NTLMEngineImpl.d(secondaryKey, lMUserSessionKey);
                    } else {
                        this.sessionKey = lMUserSessionKey;
                        this.exportedSessionKey = lMUserSessionKey;
                    }
                } else if (!this.computeMic) {
                    this.sessionKey = null;
                    this.exportedSessionKey = null;
                } else {
                    throw new NTLMEngineException("Cannot sign/seal: no exported session key");
                }
                Charset charsetC = NTLMEngineImpl.C(i10);
                this.hostBytes = strZ != null ? strZ.getBytes(charsetC) : null;
                this.domainBytes = strY != null ? strY.toUpperCase(Locale.ROOT).getBytes(charsetC) : null;
                this.userBytes = str3.getBytes(charsetC);
                return;
            }
            throw new NTLMEngineException("Random generator not available");
        }
    }

    static {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception unused) {
            secureRandom = null;
        }
        f34528c = secureRandom;
        f34529d = E("NTLMSSP");
        f34530e = E("session key to server-to-client signing key magic constant");
        f34531f = E("session key to client-to-server signing key magic constant");
        f34532g = E("session key to server-to-client sealing key magic constant");
        f34533h = E("session key to client-to-server sealing key magic constant");
        f34534i = "tls-server-end-point:".getBytes(org.apache.http.b.ASCII);
        f34535j = new e().getResponse();
    }

    public static byte[] A(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr3.length + 20 + bArr2.length + 4];
        System.arraycopy(new byte[]{1, 1, 0, 0}, 0, bArr4, 0, 4);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, 4, 4);
        System.arraycopy(bArr3, 0, bArr4, 8, bArr3.length);
        int length = bArr3.length;
        System.arraycopy(bArr, 0, bArr4, 8 + length, 8);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, length + 16, 4);
        int i10 = length + 20;
        System.arraycopy(bArr2, 0, bArr4, i10, bArr2.length);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, i10 + bArr2.length, 4);
        return bArr4;
    }

    public static Key B(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, i10, bArr2, 0, 7);
        byte b10 = bArr2[0];
        byte b11 = bArr2[1];
        byte b12 = bArr2[2];
        byte b13 = bArr2[3];
        byte b14 = bArr2[4];
        byte b15 = bArr2[5];
        byte b16 = bArr2[6];
        byte[] bArr3 = {b10, (byte) ((b10 << 7) | ((b11 & 255) >>> 1)), (byte) ((b11 << 6) | ((b12 & 255) >>> 2)), (byte) ((b12 << 5) | ((b13 & 255) >>> 3)), (byte) ((b13 << 4) | ((b14 & 255) >>> 4)), (byte) (((b15 & 255) >>> 5) | (b14 << 3)), (byte) ((b15 << 2) | ((b16 & 255) >>> 6)), (byte) (b16 << 1)};
        R(bArr3);
        return new SecretKeySpec(bArr3, "DES");
    }

    public static Charset C(int i10) throws NTLMEngineException {
        if ((i10 & 1) == 0) {
            return f34527b;
        }
        Charset charset = f34526a;
        if (charset != null) {
            return charset;
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    public static MessageDigest D() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("MD5 message digest doesn't seem to exist - fatal error: " + e10.getMessage(), e10);
        }
    }

    public static byte[] E(String str) {
        byte[] bytes = str.getBytes(org.apache.http.b.ASCII);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }

    public static String F(String str, String str2) {
        return f34535j;
    }

    public static String G(String str, String str2, String str3, String str4, byte[] bArr, int i10, String str5, byte[] bArr2) {
        return new g(str4, str3, str, str2, bArr, i10, str5, bArr2).getResponse();
    }

    public static byte[] H(byte[] bArr, byte[] bArr2) {
        b bVar = new b(bArr2);
        bVar.b(bArr);
        return bVar.a();
    }

    public static byte[] I(String str) throws NTLMEngineException {
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            Charset charset = org.apache.http.b.ASCII;
            byte[] bytes = upperCase.getBytes(charset);
            byte[] bArr = new byte[14];
            System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 14));
            Key keyB = B(bArr, 0);
            Key keyB2 = B(bArr, 7);
            byte[] bytes2 = "KGS!@#$%".getBytes(charset);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyB);
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            cipher.init(1, keyB2);
            byte[] bArrDoFinal2 = cipher.doFinal(bytes2);
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArrDoFinal, 0, bArr2, 0, 8);
            System.arraycopy(bArrDoFinal2, 0, bArr2, 8, 8);
            return bArr2;
        } catch (Exception e10) {
            throw new NTLMEngineException(e10.getMessage(), e10);
        }
    }

    public static byte[] J(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            byte[] bArr3 = new byte[21];
            System.arraycopy(bArr, 0, bArr3, 0, 16);
            Key keyB = B(bArr3, 0);
            Key keyB2 = B(bArr3, 7);
            Key keyB3 = B(bArr3, 14);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyB);
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            cipher.init(1, keyB2);
            byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
            cipher.init(1, keyB3);
            byte[] bArrDoFinal3 = cipher.doFinal(bArr2);
            byte[] bArr4 = new byte[24];
            System.arraycopy(bArrDoFinal, 0, bArr4, 0, 8);
            System.arraycopy(bArrDoFinal2, 0, bArr4, 8, 8);
            System.arraycopy(bArrDoFinal3, 0, bArr4, 16, 8);
            return bArr4;
        } catch (Exception e10) {
            throw new NTLMEngineException(e10.getMessage(), e10);
        }
    }

    public static byte[] K(String str, String str2, byte[] bArr) throws NTLMEngineException {
        Charset charset = f34526a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        b bVar = new b(bArr);
        Locale locale = Locale.ROOT;
        bVar.b(str2.toUpperCase(locale).getBytes(charset));
        if (str != null) {
            bVar.b(str.toUpperCase(locale).getBytes(charset));
        }
        return bVar.a();
    }

    public static byte[] L(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        b bVar = new b(bArr);
        bVar.b(bArr2);
        bVar.b(bArr3);
        byte[] bArrA = bVar.a();
        byte[] bArr4 = new byte[bArrA.length + bArr3.length];
        System.arraycopy(bArrA, 0, bArr4, 0, bArrA.length);
        System.arraycopy(bArr3, 0, bArr4, bArrA.length, bArr3.length);
        return bArr4;
    }

    public static byte[] M(Random random) {
        byte[] bArr = new byte[8];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    public static byte[] N(Random random) {
        byte[] bArr = new byte[16];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    public static byte[] O(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NTLMEngineException {
        try {
            MessageDigest messageDigestD = D();
            messageDigestD.update(bArr2);
            messageDigestD.update(bArr3);
            byte[] bArrDigest = messageDigestD.digest();
            byte[] bArr4 = new byte[8];
            System.arraycopy(bArrDigest, 0, bArr4, 0, 8);
            return J(bArr, bArr4);
        } catch (Exception e10) {
            if (e10 instanceof NTLMEngineException) {
                throw ((NTLMEngineException) e10);
            }
            throw new NTLMEngineException(e10.getMessage(), e10);
        }
    }

    public static byte[] P(String str) throws NTLMEngineException {
        Charset charset = f34526a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        byte[] bytes = str.getBytes(charset);
        c cVar = new c();
        cVar.b(bytes);
        return cVar.a();
    }

    public static byte[] Q(String str, String str2, byte[] bArr) throws NTLMEngineException {
        Charset charset = f34526a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        b bVar = new b(bArr);
        bVar.b(str2.toUpperCase(Locale.ROOT).getBytes(charset));
        if (str != null) {
            bVar.b(str.getBytes(charset));
        }
        return bVar.a();
    }

    public static void R(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (((((((((b10 >>> 7) ^ (b10 >>> 6)) ^ (b10 >>> 5)) ^ (b10 >>> 4)) ^ (b10 >>> 3)) ^ (b10 >>> 2)) ^ (b10 >>> 1)) & 1) == 0) {
                bArr[i10] = (byte) (b10 | 1);
            } else {
                bArr[i10] = (byte) (b10 & (-2));
            }
        }
    }

    public static byte[] S(byte[] bArr, int i10) {
        int iU = U(bArr, i10);
        int iT = T(bArr, i10 + 4);
        if (bArr.length < iT + iU) {
            return new byte[iU];
        }
        byte[] bArr2 = new byte[iU];
        System.arraycopy(bArr, iT, bArr2, 0, iU);
        return bArr2;
    }

    public static int T(byte[] bArr, int i10) {
        if (bArr.length < i10 + 4) {
            return 0;
        }
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int U(byte[] bArr, int i10) {
        if (bArr.length < i10 + 2) {
            return 0;
        }
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    public static int V(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public static String W(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(46);
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    public static void X(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 & 255);
        bArr[i11 + 1] = (byte) ((i10 >> 8) & 255);
        bArr[i11 + 2] = (byte) ((i10 >> 16) & 255);
        bArr[i11 + 3] = (byte) ((i10 >> 24) & 255);
    }

    public static void Y(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 & 255);
        bArr[i11 + 1] = (byte) ((i10 >> 8) & 255);
    }

    public static int a(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public static int b(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    public static int c(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(bArr2, "RC4"));
            return cipher.doFinal(bArr);
        } catch (Exception e10) {
            throw new NTLMEngineException(e10.getMessage(), e10);
        }
    }

    public static String y(String str) {
        return W(str);
    }

    public static String z(String str) {
        return W(str);
    }

    @Override // org.apache.http.impl.auth.h
    public String generateType1Msg(String str, String str2) throws NTLMEngineException {
        return F(str2, str);
    }

    @Override // org.apache.http.impl.auth.h
    public String generateType3Msg(String str, String str2, String str3, String str4, String str5) throws NTLMEngineException {
        f fVar = new f(str5);
        return G(str, str2, str4, str3, fVar.a(), fVar.b(), fVar.c(), fVar.d());
    }

    public static class d {
        protected int currentOutputPosition;
        protected byte[] messageContents;

        public d() {
            this.messageContents = null;
            this.currentOutputPosition = 0;
        }

        public void addByte(byte b10) {
            byte[] bArr = this.messageContents;
            int i10 = this.currentOutputPosition;
            bArr[i10] = b10;
            this.currentOutputPosition = i10 + 1;
        }

        public void addBytes(byte[] bArr) {
            if (bArr == null) {
                return;
            }
            for (byte b10 : bArr) {
                byte[] bArr2 = this.messageContents;
                int i10 = this.currentOutputPosition;
                bArr2[i10] = b10;
                this.currentOutputPosition = i10 + 1;
            }
        }

        public void addULong(int i10) {
            addByte((byte) (i10 & 255));
            addByte((byte) ((i10 >> 8) & 255));
            addByte((byte) ((i10 >> 16) & 255));
            addByte((byte) ((i10 >> 24) & 255));
        }

        public void addUShort(int i10) {
            addByte((byte) (i10 & 255));
            addByte((byte) ((i10 >> 8) & 255));
        }

        public void buildMessage() {
            throw new RuntimeException("Message builder not implemented for " + getClass().getName());
        }

        public byte[] getBytes() {
            if (this.messageContents == null) {
                buildMessage();
            }
            byte[] bArr = this.messageContents;
            int length = bArr.length;
            int i10 = this.currentOutputPosition;
            if (length > i10) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, i10);
                this.messageContents = bArr2;
            }
            return this.messageContents;
        }

        public int getMessageLength() {
            return this.currentOutputPosition;
        }

        public int getPreambleLength() {
            return NTLMEngineImpl.f34529d.length + 4;
        }

        public String getResponse() {
            return new String(org.apache.commons.codec.binary.a.encodeBase64(getBytes()), org.apache.http.b.ASCII);
        }

        public void prepareResponse(int i10, int i11) {
            this.messageContents = new byte[i10];
            this.currentOutputPosition = 0;
            addBytes(NTLMEngineImpl.f34529d);
            addULong(i11);
        }

        public byte readByte(int i10) throws NTLMEngineException {
            byte[] bArr = this.messageContents;
            if (bArr.length >= i10 + 1) {
                return bArr[i10];
            }
            throw new NTLMEngineException("NTLM: Message too short");
        }

        public void readBytes(byte[] bArr, int i10) throws NTLMEngineException {
            byte[] bArr2 = this.messageContents;
            if (bArr2.length < bArr.length + i10) {
                throw new NTLMEngineException("NTLM: Message too short");
            }
            System.arraycopy(bArr2, i10, bArr, 0, bArr.length);
        }

        public byte[] readSecurityBuffer(int i10) throws NTLMEngineException {
            return NTLMEngineImpl.S(this.messageContents, i10);
        }

        public int readULong(int i10) throws NTLMEngineException {
            return NTLMEngineImpl.T(this.messageContents, i10);
        }

        public int readUShort(int i10) throws NTLMEngineException {
            return NTLMEngineImpl.U(this.messageContents, i10);
        }

        public d(byte[] bArr, int i10) throws NTLMEngineException {
            this.currentOutputPosition = 0;
            this.messageContents = bArr;
            if (bArr.length >= NTLMEngineImpl.f34529d.length) {
                for (int i11 = 0; i11 < NTLMEngineImpl.f34529d.length; i11++) {
                    if (this.messageContents[i11] != NTLMEngineImpl.f34529d[i11]) {
                        throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
                    }
                }
                int uLong = readULong(NTLMEngineImpl.f34529d.length);
                if (uLong == i10) {
                    this.currentOutputPosition = this.messageContents.length;
                    return;
                }
                throw new NTLMEngineException("NTLM type " + Integer.toString(i10) + " message expected - instead got type " + Integer.toString(uLong));
            }
            throw new NTLMEngineException("NTLM message decoding error - packet too short");
        }
    }
}
