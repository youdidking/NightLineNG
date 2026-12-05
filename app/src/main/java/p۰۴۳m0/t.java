package p۰۴۳m0;

import Z.c;
import java.util.ArrayList;
import java.util.List;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۲۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۹۲۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۹۲۶۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۹۲۷۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۹۲۷۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۹۲۷۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۹۲۷۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۹۲۷۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f۹۲۷۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۹۲۷۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f۹۲۷۷k;

    public t(long j3, long j4, long j5, long j6, boolean z3, float f3, int i3, boolean z4, ArrayList arrayList, long j7, long j8) {
        this.f۹۲۶۷a = j3;
        this.f۹۲۶۸b = j4;
        this.f۹۲۶۹c = j5;
        this.f۹۲۷۰d = j6;
        this.f۹۲۷۱e = z3;
        this.f۹۲۷۲f = f3;
        this.f۹۲۷۳g = i3;
        this.f۹۲۷۴h = z4;
        this.f۹۲۷۵i = arrayList;
        this.f۹۲۷۶j = j7;
        this.f۹۲۷۷k = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return q.a(this.f۹۲۶۷a, tVar.f۹۲۶۷a) && this.f۹۲۶۸b == tVar.f۹۲۶۸b && c.b(this.f۹۲۶۹c, tVar.f۹۲۶۹c) && c.b(this.f۹۲۷۰d, tVar.f۹۲۷۰d) && this.f۹۲۷۱e == tVar.f۹۲۷۱e && Float.compare(this.f۹۲۷۲f, tVar.f۹۲۷۲f) == 0 && p.e(this.f۹۲۷۳g, tVar.f۹۲۷۳g) && this.f۹۲۷۴h == tVar.f۹۲۷۴h && j.a(this.f۹۲۷۵i, tVar.f۹۲۷۵i) && c.b(this.f۹۲۷۶j, tVar.f۹۲۷۶j) && c.b(this.f۹۲۷۷k, tVar.f۹۲۷۷k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۹۲۷۷k) + H.b((this.f۹۲۷۵i.hashCode() + H.c(AbstractC۰۶۲۱j.a(this.f۹۲۷۳g, H.a(this.f۹۲۷۲f, H.c(H.b(H.b(H.b(Long.hashCode(this.f۹۲۶۷a) * 31, 31, this.f۹۲۶۸b), 31, this.f۹۲۶۹c), 31, this.f۹۲۷۰d), 31, this.f۹۲۷۱e), 31), 31), 31, this.f۹۲۷۴h)) * 31, 31, this.f۹۲۷۶j);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) q.b(this.f۹۲۶۷a));
        sb.append(", uptime=");
        sb.append(this.f۹۲۶۸b);
        sb.append(", positionOnScreen=");
        sb.append((Object) c.j(this.f۹۲۶۹c));
        sb.append(", position=");
        sb.append((Object) c.j(this.f۹۲۷۰d));
        sb.append(", down=");
        sb.append(this.f۹۲۷۱e);
        sb.append(", pressure=");
        sb.append(this.f۹۲۷۲f);
        sb.append(", type=");
        int i3 = this.f۹۲۷۳g;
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
        sb.append(", activeHover=");
        sb.append(this.f۹۲۷۴h);
        sb.append(", historical=");
        sb.append(this.f۹۲۷۵i);
        sb.append(", scrollDelta=");
        sb.append((Object) c.j(this.f۹۲۷۶j));
        sb.append(", originalEventPosition=");
        sb.append((Object) c.j(this.f۹۲۷۷k));
        sb.append(')');
        return sb.toString();
    }
}
