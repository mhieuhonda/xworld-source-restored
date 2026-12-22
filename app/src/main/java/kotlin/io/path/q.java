package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.l1;
import kotlin.collections.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    @NotNull
    public static final q INSTANCE = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkOption[] f30455a = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkOption[] f30456b = new LinkOption[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f30457c = m1.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f30458d = l1.setOf(FileVisitOption.FOLLOW_LINKS);

    @NotNull
    public final LinkOption[] toLinkOptions(boolean z10) {
        return z10 ? f30456b : f30455a;
    }

    @NotNull
    public final Set<FileVisitOption> toVisitOptions(boolean z10) {
        return z10 ? f30458d : f30457c;
    }
}
