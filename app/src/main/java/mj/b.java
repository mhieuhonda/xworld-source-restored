package mj;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.c1;
import kotlin.collections.e0;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;
import org.koin.core.option.KoinOption;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mj.a f33204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33205b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b init() {
            return new b(null);
        }

        public a() {
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ b printLogger$default(b bVar, Level level, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            level = Level.INFO;
        }
        return bVar.printLogger(level);
    }

    public final void a(List list) {
        this.f33204a.loadModules(list, this.f33205b, false);
    }

    public final void allowOverride(boolean z10) {
        this.f33205b = z10;
    }

    public final void close() {
        this.f33204a.close();
    }

    public final void createEagerInstances() {
        this.f33204a.createEagerInstances();
    }

    @NotNull
    public final mj.a getKoin() {
        return this.f33204a;
    }

    @NotNull
    public final b logger(@NotNull sj.b logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f33204a.setupLogger(logger);
        return this;
    }

    @NotNull
    public final b modules(@NotNull tj.a modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return modules(e0.listOf(modules));
    }

    @NotNull
    public final b options(@NotNull Pair<? extends KoinOption, ? extends Object>... optionValue) {
        Intrinsics.checkNotNullParameter(optionValue, "optionValue");
        this.f33204a.getOptionRegistry().setValues$koin_core(c1.toMap(optionValue));
        return this;
    }

    @NotNull
    public final b printLogger(@NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.f33204a.setupLogger(ck.a.INSTANCE.defaultLogger(level));
        return this;
    }

    @NotNull
    public final b properties(@NotNull Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.f33204a.getPropertyRegistry().saveProperties(values);
        return this;
    }

    public final void unloadModules$koin_core(@NotNull List<tj.a> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.f33204a.unloadModules(modules);
    }

    public b() {
        this.f33204a = new mj.a();
        this.f33205b = true;
    }

    @NotNull
    public final b modules(@NotNull tj.a... modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return modules(z.toList(modules));
    }

    public final void unloadModules$koin_core(@NotNull tj.a module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.f33204a.unloadModules(e0.listOf(module));
    }

    @NotNull
    public final b modules(@NotNull List<tj.a> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        sj.b logger = this.f33204a.getLogger();
        Level level = Level.INFO;
        if (logger.getLevel().compareTo(level) <= 0) {
            long jM5140markNowz9LOYto = u.b.INSTANCE.m5140markNowz9LOYto();
            a(modules);
            long jM5145elapsedNowUwyO8pc = u.b.a.m5145elapsedNowUwyO8pc(jM5140markNowz9LOYto);
            int size = this.f33204a.getInstanceRegistry().size();
            this.f33204a.getLogger().display(level, "Started " + size + " definitions in " + zj.a.m6942getInMsLRDsOJo(jM5145elapsedNowUwyO8pc) + " ms");
            return this;
        }
        a(modules);
        return this;
    }
}
