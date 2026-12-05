package p۰۴۶n;

import N0.j;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f۹۳۲۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۹۳۲۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f۹۳۲۵c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f۹۳۲۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f۹۳۲۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f۹۳۲۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f۹۳۲۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f۹۳۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f۹۳۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f۹۳۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f۹۳۳۳k;

    public D(Context context, int i3) {
        this.f۹۳۲۳a = context;
        this.f۹۳۲۴b = i3;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C۰۶۵۳n.f۹۴۵۹a.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a() {
        int i3 = Build.VERSION.SDK_INT;
        Context context = this.f۹۳۲۳a;
        EdgeEffect edgeEffectA = i3 >= 31 ? C۰۶۵۳n.f۹۴۵۹a.a(context, null) : new N(context);
        edgeEffectA.setColor(this.f۹۳۲۴b);
        if (!j.a(this.f۹۳۲۵c, 0L)) {
            long j3 = this.f۹۳۲۵c;
            edgeEffectA.setSize((int) (j3 >> 32), (int) (j3 & 4294967295L));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f۹۳۲۷e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f۹۳۲۷e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f۹۳۲۸f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f۹۳۲۸f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f۹۳۲۹g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f۹۳۲۹g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f۹۳۲۶d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f۹۳۲۶d = edgeEffectA;
        return edgeEffectA;
    }
}
