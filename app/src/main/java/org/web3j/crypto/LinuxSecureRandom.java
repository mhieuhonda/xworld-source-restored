package org.web3j.crypto;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.Provider;
import java.security.SecureRandomSpi;
import java.security.Security;

/* JADX INFO: loaded from: classes7.dex */
public class LinuxSecureRandom extends SecureRandomSpi {
    private static final hk.d log;
    private static final FileInputStream urandom;
    private final DataInputStream dis = new DataInputStream(urandom);

    public static class LinuxSecureRandomProvider extends Provider {
        public LinuxSecureRandomProvider() {
            super("LinuxSecureRandom", 1.0d, "A Linux specific random number provider that uses /dev/urandom");
            put("SecureRandom.LinuxSecureRandom", LinuxSecureRandom.class.getName());
        }
    }

    static {
        hk.d logger = hk.e.getLogger((Class<?>) LinuxSecureRandom.class);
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
    public byte[] engineGenerateSeed(int i10) {
        byte[] bArr = new byte[i10];
        engineNextBytes(bArr);
        return bArr;
    }

    @Override // java.security.SecureRandomSpi
    public void engineNextBytes(byte[] bArr) {
        try {
            this.dis.readFully(bArr);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.security.SecureRandomSpi
    public void engineSetSeed(byte[] bArr) {
    }
}
