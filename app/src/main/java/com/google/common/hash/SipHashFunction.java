package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18988d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f18989k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f18990k1;

    public static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f18991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18993d;
        private long finalM;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private long f18994v0;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        private long f18995v1;

        /* JADX INFO: renamed from: v2, reason: collision with root package name */
        private long f18996v2;

        /* JADX INFO: renamed from: v3, reason: collision with root package name */
        private long f18997v3;

        public SipHasher(int i10, int i11, long j10, long j11) {
            super(8);
            this.f18991b = 0L;
            this.finalM = 0L;
            this.f18992c = i10;
            this.f18993d = i11;
            this.f18994v0 = 8317987319222330741L ^ j10;
            this.f18995v1 = 7237128888997146477L ^ j11;
            this.f18996v2 = 7816392313619706465L ^ j10;
            this.f18997v3 = 8387220255154660723L ^ j11;
        }

        private void processM(long j10) {
            this.f18997v3 ^= j10;
            sipRound(this.f18992c);
            this.f18994v0 = j10 ^ this.f18994v0;
        }

        private void sipRound(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = this.f18994v0;
                long j11 = this.f18995v1;
                this.f18994v0 = j10 + j11;
                this.f18996v2 += this.f18997v3;
                this.f18995v1 = Long.rotateLeft(j11, 13);
                long jRotateLeft = Long.rotateLeft(this.f18997v3, 16);
                long j12 = this.f18995v1;
                long j13 = this.f18994v0;
                this.f18995v1 = j12 ^ j13;
                this.f18997v3 = jRotateLeft ^ this.f18996v2;
                long jRotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.f18996v2;
                long j15 = this.f18995v1;
                this.f18996v2 = j14 + j15;
                this.f18994v0 = jRotateLeft2 + this.f18997v3;
                this.f18995v1 = Long.rotateLeft(j15, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f18997v3, 21);
                long j16 = this.f18995v1;
                long j17 = this.f18996v2;
                this.f18995v1 = j16 ^ j17;
                this.f18997v3 = jRotateLeft3 ^ this.f18994v0;
                this.f18996v2 = Long.rotateLeft(j17, 32);
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode makeHash() {
            long j10 = this.finalM ^ (this.f18991b << 56);
            this.finalM = j10;
            processM(j10);
            this.f18996v2 ^= 255;
            sipRound(this.f18993d);
            return HashCode.fromLong(((this.f18994v0 ^ this.f18995v1) ^ this.f18996v2) ^ this.f18997v3);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void process(ByteBuffer byteBuffer) {
            this.f18991b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void processRemaining(ByteBuffer byteBuffer) {
            this.f18991b += (long) byteBuffer.remaining();
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i10;
                i10 += 8;
            }
        }
    }

    public SipHashFunction(int i10, int i11, long j10, long j11) {
        Preconditions.checkArgument(i10 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i10);
        Preconditions.checkArgument(i11 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i11);
        this.f18987c = i10;
        this.f18988d = i11;
        this.f18989k0 = j10;
        this.f18990k1 = j11;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            if (this.f18987c == sipHashFunction.f18987c && this.f18988d == sipHashFunction.f18988d && this.f18989k0 == sipHashFunction.f18989k0 && this.f18990k1 == sipHashFunction.f18990k1) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f18987c) ^ this.f18988d)) ^ this.f18989k0) ^ this.f18990k1);
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f18987c, this.f18988d, this.f18989k0, this.f18990k1);
    }

    public String toString() {
        int i10 = this.f18987c;
        int i11 = this.f18988d;
        long j10 = this.f18989k0;
        long j11 = this.f18990k1;
        StringBuilder sb2 = new StringBuilder(81);
        sb2.append("Hashing.sipHash");
        sb2.append(i10);
        sb2.append(i11);
        sb2.append("(");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(")");
        return sb2.toString();
    }
}
