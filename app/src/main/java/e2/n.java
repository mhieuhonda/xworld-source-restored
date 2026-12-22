package e2;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.a3;
import androidx.camera.core.impl.h3;
import androidx.camera.core.impl.i3;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.v2;
import androidx.camera.core.r0;
import e2.n;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class n implements i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Config f24314a;

    public static final class a implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v2 f24315a = v2.create();

        public static /* synthetic */ boolean a(a aVar, Config config, Config.a aVar2) {
            aVar.getMutableConfig().insertOption(aVar2, config.getOptionPriority(aVar2), config.retrieveOption(aVar2));
            return true;
        }

        public static a from(final Config config) {
            final a aVar = new a();
            config.findOptions(z1.a.CAPTURE_REQUEST_ID_STEM, new Config.b() { // from class: e2.m
                @Override // androidx.camera.core.impl.Config.b
                public final boolean onOptionMatched(Config.a aVar2) {
                    return n.a.a(this.f24312a, config, aVar2);
                }
            });
            return aVar;
        }

        public <ValueT> a clearCaptureRequestOption(CaptureRequest.Key<ValueT> key) {
            this.f24315a.removeOption(z1.a.createCaptureRequestOption(key));
            return this;
        }

        @Override // androidx.camera.core.r0
        public u2 getMutableConfig() {
            return this.f24315a;
        }

        public <ValueT> a setCaptureRequestOption(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f24315a.insertOption(z1.a.createCaptureRequestOption(key), valuet);
            return this;
        }

        @Override // androidx.camera.core.r0
        public n build() {
            return new n(a3.from(this.f24315a));
        }
    }

    public n(Config config) {
        this.f24314a = config;
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar) {
        return h3.a(this, aVar);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar) {
        h3.b(this, str, bVar);
    }

    public <ValueT> ValueT getCaptureRequestOption(CaptureRequest.Key<ValueT> key) {
        return (ValueT) this.f24314a.retrieveOption(z1.a.createCaptureRequestOption(key), null);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    public Config getConfig() {
        return this.f24314a;
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar) {
        return h3.c(this, aVar);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar) {
        return h3.d(this, aVar);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set listOptions() {
        return h3.e(this);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar) {
        return h3.f(this, aVar);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority) {
        return h3.h(this, aVar, optionPriority);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj) {
        return h3.g(this, aVar, obj);
    }

    public <ValueT> ValueT getCaptureRequestOption(CaptureRequest.Key<ValueT> key, ValueT valuet) {
        return (ValueT) this.f24314a.retrieveOption(z1.a.createCaptureRequestOption(key), valuet);
    }
}
