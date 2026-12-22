package org.kethereum.crypto;

import hk.d;
import hk.e;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.Provider;
import java.security.SecureRandomSpi;
import java.security.Security;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lorg/kethereum/crypto/LinuxSecureRandom;", "Ljava/security/SecureRandomSpi;", "<init>", "()V", "", "bytes", "", "engineSetSeed", "([B)V", "engineNextBytes", "", "i", "engineGenerateSeed", "(I)[B", "Ljava/io/DataInputStream;", "dis", "Ljava/io/DataInputStream;", "Companion", "a", "LinuxSecureRandomProvider", "crypto"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinuxSecureRandom extends SecureRandomSpi {
    private static final d log;

    @NotNull
    private static final FileInputStream urandom;

    @NotNull
    private final DataInputStream dis = new DataInputStream(urandom);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lorg/kethereum/crypto/LinuxSecureRandom$LinuxSecureRandomProvider;", "Ljava/security/Provider;", "()V", "crypto"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LinuxSecureRandomProvider extends Provider {
        public LinuxSecureRandomProvider() {
            super("LinuxSecureRandom", 1.0d, "A Linux specific random number provider that uses /dev/urandom");
            put("SecureRandom.LinuxSecureRandom", LinuxSecureRandom.class.getName());
        }

        @Override // java.security.Provider, java.util.Hashtable, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Object> getValues() {
            return super.values();
        }

        @Override // java.security.Provider, java.util.Hashtable, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.security.Provider, java.util.Hashtable, java.util.Map
        public final /* bridge */ Collection<Object> values() {
            return getValues();
        }
    }

    static {
        d logger = e.getLogger((Class<?>) LinuxSecureRandom.class);
        log = logger;
        try {
            File file = new File("/dev/urandom");
            FileInputStream fileInputStream = new FileInputStream(file);
            urandom = fileInputStream;
            if (fileInputStream.read() == -1) {
                throw new RuntimeException("/dev/urandom not readable?");
            }
            if (Security.insertProviderAt(new LinuxSecureRandomProvider(), 1) != -1) {
                logger.info("Secure randomness will be read from {} only.", file);
            } else {
                logger.info("Randomness is already secure.");
            }
        } catch (FileNotFoundException e10) {
            log.error("/dev/urandom does not appear to exist or is not openable");
            throw new RuntimeException(e10);
        } catch (IOException e11) {
            log.error("/dev/urandom does not appear to be readable");
            throw new RuntimeException(e11);
        }
    }

    @Override // java.security.SecureRandomSpi
    @NotNull
    public byte[] engineGenerateSeed(int i10) {
        byte[] bArr = new byte[i10];
        engineNextBytes(bArr);
        return bArr;
    }

    @Override // java.security.SecureRandomSpi
    public void engineNextBytes(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            this.dis.readFully(bytes);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.security.SecureRandomSpi
    public void engineSetSeed(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
    }
}
