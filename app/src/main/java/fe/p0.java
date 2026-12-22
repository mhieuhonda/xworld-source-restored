package fe;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.jvm.functions.Function1;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p0 {
    @NotNull
    public static final b1 appendingSink(@NotNull File file) throws FileNotFoundException {
        return q0.appendingSink(file);
    }

    @NotNull
    public static final okio.b asResourceFileSystem(@NotNull ClassLoader classLoader) {
        return q0.asResourceFileSystem(classLoader);
    }

    @NotNull
    public static final b1 blackhole() {
        return r0.blackhole();
    }

    @NotNull
    public static final e buffer(@NotNull b1 b1Var) {
        return r0.buffer(b1Var);
    }

    @NotNull
    public static final g cipherSink(@NotNull b1 b1Var, @NotNull Cipher cipher) {
        return q0.cipherSink(b1Var, cipher);
    }

    @NotNull
    public static final h cipherSource(@NotNull Source source, @NotNull Cipher cipher) {
        return q0.cipherSource(source, cipher);
    }

    @NotNull
    public static final s hashingSink(@NotNull b1 b1Var, @NotNull MessageDigest messageDigest) {
        return q0.hashingSink(b1Var, messageDigest);
    }

    @NotNull
    public static final t hashingSource(@NotNull Source source, @NotNull MessageDigest messageDigest) {
        return q0.hashingSource(source, messageDigest);
    }

    @NotNull
    public static final c1[] inMemorySocketPair(long j10) {
        return q0.inMemorySocketPair(j10);
    }

    @NotNull
    public static final okio.b openZip(@NotNull okio.b bVar, @NotNull okio.f fVar) throws IOException {
        return s0.openZip(bVar, fVar);
    }

    @NotNull
    public static final b1 sink(@NotNull File file) throws FileNotFoundException {
        return q0.sink(file);
    }

    @NotNull
    public static final c1 socket(@NotNull Socket socket) {
        return q0.socket(socket);
    }

    @NotNull
    public static final Source source(@NotNull File file) throws FileNotFoundException {
        return q0.source(file);
    }

    public static final <T extends Closeable, R> R use(T t10, @NotNull Function1<? super T, ? extends R> function1) {
        return (R) r0.use(t10, function1);
    }

    @NotNull
    public static final f buffer(@NotNull Source source) {
        return r0.buffer(source);
    }

    @NotNull
    public static final s hashingSink(@NotNull b1 b1Var, @NotNull Mac mac) {
        return q0.hashingSink(b1Var, mac);
    }

    @NotNull
    public static final t hashingSource(@NotNull Source source, @NotNull Mac mac) {
        return q0.hashingSource(source, mac);
    }

    @NotNull
    public static final b1 sink(@NotNull File file, boolean z10) throws FileNotFoundException {
        return q0.sink(file, z10);
    }

    @NotNull
    public static final Source source(@NotNull InputStream inputStream) {
        return q0.source(inputStream);
    }

    @NotNull
    public static final b1 sink(@NotNull OutputStream outputStream) {
        return q0.sink(outputStream);
    }

    @NotNull
    public static final Source source(@NotNull Socket socket) throws IOException {
        return q0.source(socket);
    }

    @NotNull
    public static final b1 sink(@NotNull Socket socket) throws IOException {
        return q0.sink(socket);
    }

    @NotNull
    public static final Source source(@NotNull Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return q0.source(path, openOptionArr);
    }

    @NotNull
    public static final b1 sink(@NotNull Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return q0.sink(path, openOptionArr);
    }
}
