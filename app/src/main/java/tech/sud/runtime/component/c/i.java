package tech.sud.runtime.component.c;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private tech.sud.runtime.core.b f46229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SensorManager f46230b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f46231c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f46232d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f46233e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f46234f = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Sensor f46235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SensorEventListener f46236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f46237c;

        /* JADX INFO: Access modifiers changed from: private */
        public void a(SensorManager sensorManager) {
            sensorManager.registerListener(this.f46236b, this.f46235a, this.f46237c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(SensorManager sensorManager) {
            sensorManager.unregisterListener(this.f46236b, this.f46235a);
        }

        private a(tech.sud.runtime.core.b bVar, SensorManager sensorManager, int i10, int i11) {
            this.f46235a = sensorManager.getDefaultSensor(i10);
            this.f46236b = new b(bVar);
            this.f46237c = i11;
        }

        private a(tech.sud.runtime.core.b bVar, SensorManager sensorManager, int i10, int i11, int i12) {
            this.f46235a = sensorManager.getDefaultSensor(i10);
            this.f46236b = new b(bVar, i12);
            this.f46237c = i11;
        }
    }

    public i(tech.sud.runtime.core.b bVar) {
        this.f46229a = bVar;
    }

    private static int b(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 3;
            }
        }
        return i11;
    }

    public void a() {
        this.f46229a = null;
        a aVar = this.f46231c;
        if (aVar != null) {
            aVar.b(this.f46230b);
            this.f46231c = null;
        }
        a aVar2 = this.f46232d;
        if (aVar2 != null) {
            aVar2.b(this.f46230b);
            this.f46232d = null;
        }
        a aVar3 = this.f46233e;
        if (aVar3 != null) {
            aVar3.b(this.f46230b);
            this.f46233e = null;
        }
        a aVar4 = this.f46234f;
        if (aVar4 != null) {
            aVar4.b(this.f46230b);
            this.f46234f = null;
        }
        this.f46230b = null;
    }

    public void c() {
        SensorManager sensorManager = this.f46230b;
        if (sensorManager != null) {
            a aVar = this.f46231c;
            if (aVar != null) {
                aVar.a(sensorManager);
            }
            a aVar2 = this.f46232d;
            if (aVar2 != null) {
                aVar2.a(this.f46230b);
            }
            a aVar3 = this.f46233e;
            if (aVar3 != null) {
                aVar3.a(this.f46230b);
            }
            a aVar4 = this.f46234f;
            if (aVar4 != null) {
                aVar4.a(this.f46230b);
            }
        }
    }

    public void b() {
        SensorManager sensorManager = this.f46230b;
        if (sensorManager != null) {
            a aVar = this.f46231c;
            if (aVar != null) {
                aVar.b(sensorManager);
            }
            a aVar2 = this.f46232d;
            if (aVar2 != null) {
                aVar2.b(this.f46230b);
            }
            a aVar3 = this.f46233e;
            if (aVar3 != null) {
                aVar3.b(this.f46230b);
            }
            a aVar4 = this.f46234f;
            if (aVar4 != null) {
                aVar4.b(this.f46230b);
            }
        }
    }

    public static class b implements SensorEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private tech.sud.runtime.core.b f46238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f46240c = "low";

        public b(tech.sud.runtime.core.b bVar) {
            this.f46238a = bVar;
        }

        private void a(String str, JSONObject jSONObject) {
            tech.sud.runtime.core.b bVar = this.f46238a;
            if (bVar == null) {
                return;
            }
            bVar.a(str, jSONObject);
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
            if (sensor.getType() == 3) {
                if (i10 == 2) {
                    this.f46240c = "medium";
                } else if (i10 != 3) {
                    this.f46240c = "low";
                } else {
                    this.f46240c = "high";
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("x", ((double) sensorEvent.values[0]) * (-0.1d));
                    jSONObject.put("y", ((double) sensorEvent.values[1]) * (-0.1d));
                    jSONObject.put("z", ((double) sensorEvent.values[2]) * (-0.1d));
                } catch (JSONException unused) {
                }
                a("AccelerometerChange", jSONObject);
                return;
            }
            if (type != 3) {
                if (type != 4) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("x", sensorEvent.values[0]);
                    jSONObject2.put("y", sensorEvent.values[1]);
                    jSONObject2.put("z", sensorEvent.values[2]);
                } catch (JSONException unused2) {
                }
                a("GyroscopeChange", jSONObject2);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (this.f46239b != 3) {
                try {
                    jSONObject3.put("direction", sensorEvent.values[0]);
                    jSONObject3.put("accuracy", this.f46240c);
                } catch (JSONException unused3) {
                }
                a("CompassChange", jSONObject3);
            } else {
                try {
                    jSONObject3.put("alpha", sensorEvent.values[0]);
                    jSONObject3.put("beta", sensorEvent.values[1]);
                    jSONObject3.put("gamma", sensorEvent.values[2]);
                } catch (JSONException unused4) {
                }
                a("DeviceMotionChange", jSONObject3);
            }
        }

        public b(tech.sud.runtime.core.b bVar, int i10) {
            this.f46238a = bVar;
            this.f46239b = i10;
        }
    }

    public void a(int i10, int i11) {
        Context contextD;
        tech.sud.runtime.core.b bVar = this.f46229a;
        if (bVar == null || (contextD = bVar.d()) == null) {
            return;
        }
        if (this.f46230b == null) {
            this.f46230b = (SensorManager) contextD.getSystemService("sensor");
        }
        int iB = b(i11);
        if (i10 == 1) {
            if (this.f46231c == null) {
                a aVar = new a(bVar, this.f46230b, 1, iB);
                this.f46231c = aVar;
                aVar.a(this.f46230b);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (this.f46232d == null) {
                a aVar2 = new a(bVar, this.f46230b, 3, 3);
                this.f46232d = aVar2;
                aVar2.a(this.f46230b);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && this.f46233e == null) {
                a aVar3 = new a(bVar, this.f46230b, 4, iB);
                this.f46233e = aVar3;
                aVar3.a(this.f46230b);
                return;
            }
            return;
        }
        if (this.f46234f == null) {
            a aVar4 = new a(bVar, this.f46230b, 3, iB, 3);
            this.f46234f = aVar4;
            aVar4.a(this.f46230b);
        }
    }

    public void a(int i10) {
        a aVar;
        if (i10 == 1) {
            a aVar2 = this.f46231c;
            if (aVar2 != null) {
                aVar2.b(this.f46230b);
                this.f46231c = null;
                return;
            }
            return;
        }
        if (i10 == 2) {
            a aVar3 = this.f46232d;
            if (aVar3 != null) {
                aVar3.b(this.f46230b);
                this.f46232d = null;
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (aVar = this.f46233e) != null) {
                aVar.b(this.f46230b);
                this.f46233e = null;
                return;
            }
            return;
        }
        a aVar4 = this.f46234f;
        if (aVar4 != null) {
            aVar4.b(this.f46230b);
            this.f46234f = null;
        }
    }
}
