package io.adjoe.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/ShakeDetector;", "Landroid/hardware/SensorEventListener;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onShake", "onStop", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", TJAdUnitConstants.String.VIDEO_START, "()V", "stop", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "Companion", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShakeDetector implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f28023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f28024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SensorManager f28025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Sensor f28026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28027e;

    public ShakeDetector(@NotNull Context context, @NotNull Function0<Unit> onShake, @NotNull Function0<Unit> onStop) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onShake, "onShake");
        Intrinsics.checkNotNullParameter(onStop, "onStop");
        this.f28023a = onShake;
        this.f28024b = onStop;
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.f28025c = sensorManager;
        this.f28026d = sensorManager.getDefaultSensor(1);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (event == null) {
            return;
        }
        float[] fArr = event.values;
        float f10 = fArr[0] / 9.80665f;
        float f11 = fArr[1] / 9.80665f;
        if (((float) Math.sqrt((f11 * f11) + (f10 * f10))) > 1.7f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f28027e + ((long) 500) > jCurrentTimeMillis) {
                return;
            }
            this.f28027e = jCurrentTimeMillis;
            this.f28023a.invoke();
        }
    }

    public final void start() {
        this.f28025c.registerListener(this, this.f28026d, 2);
    }

    public final void stop() {
        this.f28025c.unregisterListener(this);
        this.f28024b.invoke();
    }

    public /* synthetic */ ShakeDetector(Context context, Function0 function0, Function0 function02, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, (i10 & 4) != 0 ? new Function0<Unit>() { // from class: io.adjoe.utils.ShakeDetector.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        } : function02);
    }
}
