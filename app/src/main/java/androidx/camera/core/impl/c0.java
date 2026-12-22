package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.y;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f2679a = new a();

    public static final class a implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a2 f2680a = a2.create(new Object());

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar) {
            return h3.a(this, aVar);
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar) {
            h3.b(this, str, bVar);
        }

        @Override // androidx.camera.core.impl.y
        public a2 getCompatibilityId() {
            return this.f2680a;
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
        public Config getConfig() {
            return a3.emptyBundle();
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar) {
            return h3.c(this, aVar);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ y.a getPostviewFormatSelector() {
            return x.d(this);
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar) {
            return h3.d(this, aVar);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ m3 getSessionProcessor() {
            x.f(this);
            return null;
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ int getUseCaseCombinationRequiredRule() {
            return x.h(this);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ UseCaseConfigFactory getUseCaseConfigFactory() {
            return x.i(this);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ boolean isCaptureProcessProgressSupported() {
            return x.j(this);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ boolean isPostviewSupported() {
            return x.k(this);
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Set listOptions() {
            return h3.e(this);
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar) {
            return h3.f(this, aVar);
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority) {
            return h3.h(this, aVar, optionPriority);
        }

        @Override // androidx.camera.core.impl.y
        public /* bridge */ /* synthetic */ m3 getSessionProcessor(m3 m3Var) {
            x.g(this, m3Var);
            return null;
        }

        @Override // androidx.camera.core.impl.y, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
        public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj) {
            return h3.g(this, aVar, obj);
        }
    }

    public static y defaultConfig() {
        return f2679a;
    }
}
