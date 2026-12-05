package p۰۴۳m0;

import M2.f;
import Z.c;
import Z1.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۲۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۹۲۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۹۲۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۹۲۵۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۹۲۵۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۹۲۵۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۹۲۵۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۹۲۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۹۲۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۹۲۶۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f۹۲۶۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f۹۲۶۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f۹۲۶۳m;

    public r(long j3, long j4, long j5, boolean z3, float f3, long j6, long j7, boolean z4, int i3, ArrayList arrayList, long j8, long j9) {
        this(j3, j4, j5, z3, f3, j6, j7, z4, false, i3, j8);
        this.f۹۲۶۱k = arrayList;
        this.f۹۲۶۲l = j9;
    }

    public final void a() {
        f fVar = this.f۹۲۶۳m;
        fVar.f۴۵۷۴c = true;
        fVar.f۴۵۷۳b = true;
    }

    public final boolean b() {
        f fVar = this.f۹۲۶۳m;
        return fVar.f۴۵۷۴c || fVar.f۴۵۷۳b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) q.b(this.f۹۲۵۱a));
        sb.append(", uptimeMillis=");
        sb.append(this.f۹۲۵۲b);
        sb.append(", position=");
        sb.append((Object) c.j(this.f۹۲۵۳c));
        sb.append(", pressed=");
        sb.append(this.f۹۲۵۴d);
        sb.append(", pressure=");
        sb.append(this.f۹۲۵۵e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f۹۲۵۶f);
        sb.append(", previousPosition=");
        sb.append((Object) c.j(this.f۹۲۵۷g));
        sb.append(", previousPressed=");
        sb.append(this.f۹۲۵۸h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i3 = this.f۹۲۵۹i;
        if (i3 == 1) {
            str = "Touch";
        } else if (i3 == 2) {
            str = "Mouse";
        } else if (i3 != 3) {
            str = i3 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", historical=");
        Object obj = this.f۹۲۶۱k;
        if (obj == null) {
            obj = w.f۶۸۷۷h;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) c.j(this.f۹۲۶۰j));
        sb.append(')');
        return sb.toString();
    }

    public r(long j3, long j4, long j5, boolean z3, float f3, long j6, long j7, boolean z4, boolean z5, int i3, long j8) {
        this.f۹۲۵۱a = j3;
        this.f۹۲۵۲b = j4;
        this.f۹۲۵۳c = j5;
        this.f۹۲۵۴d = z3;
        this.f۹۲۵۵e = f3;
        this.f۹۲۵۶f = j6;
        this.f۹۲۵۷g = j7;
        this.f۹۲۵۸h = z4;
        this.f۹۲۵۹i = i3;
        this.f۹۲۶۰j = j8;
        this.f۹۲۶۲l = 0L;
        f fVar = new f();
        fVar.f۴۵۷۳b = z5;
        fVar.f۴۵۷۴c = z5;
        this.f۹۲۶۳m = fVar;
    }
}
