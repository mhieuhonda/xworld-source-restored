package sj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Level f45650a;

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void debug(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(Level.DEBUG, msg);
    }

    public abstract void display(@NotNull Level level, @NotNull String str);

    public final void error(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(Level.ERROR, msg);
    }

    @NotNull
    public final Level getLevel() {
        return this.f45650a;
    }

    public final void info(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(Level.INFO, msg);
    }

    public final boolean isAt(@NotNull Level lvl) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        return getLevel().compareTo(lvl) <= 0;
    }

    public final void log(@NotNull Level lvl, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getLevel().compareTo(lvl) <= 0) {
            display(lvl, msg);
        }
    }

    public final void setLevel(@NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "<set-?>");
        this.f45650a = level;
    }

    public final void warn(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(Level.WARNING, msg);
    }

    public b(@NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.f45650a = level;
    }

    public /* synthetic */ b(Level level, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Level.INFO : level);
    }

    public final void log(@NotNull Level lvl, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getLevel().compareTo(lvl) <= 0) {
            display(lvl, msg.invoke());
        }
    }
}
