package B0;

import java.util.List;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۴۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f۴۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f۴۱۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۴۱۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۴۲۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۴۲۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N0.b f۴۲۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N0.k f۴۲۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G0.o f۴۲۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۴۲۵j;

    public F(C۰۰۳۴f r3, J j3, List list, int i3, boolean z3, int i4, N0.b bVar, N0.k kVar, G0.o oVar, long j4) {
        this.f۴۱۶a = r3;
        this.f۴۱۷b = j3;
        this.f۴۱۸c = list;
        this.f۴۱۹d = i3;
        this.f۴۲۰e = z3;
        this.f۴۲۱f = i4;
        this.f۴۲۲g = bVar;
        this.f۴۲۳h = kVar;
        this.f۴۲۴i = oVar;
        this.f۴۲۵j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f3 = (F) obj;
        return p۰۴۵m2.j.a(this.f۴۱۶a, f3.f۴۱۶a) && p۰۴۵m2.j.a(this.f۴۱۷b, f3.f۴۱۷b) && p۰۴۵m2.j.a(this.f۴۱۸c, f3.f۴۱۸c) && this.f۴۱۹d == f3.f۴۱۹d && this.f۴۲۰e == f3.f۴۲۰e && p۰۵۳o2.a.Q(this.f۴۲۱f, f3.f۴۲۱f) && p۰۴۵m2.j.a(this.f۴۲۲g, f3.f۴۲۲g) && this.f۴۲۳h == f3.f۴۲۳h && p۰۴۵m2.j.a(this.f۴۲۴i, f3.f۴۲۴i) && N0.a.b(this.f۴۲۵j, f3.f۴۲۵j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۲۵j) + ((this.f۴۲۴i.hashCode() + ((this.f۴۲۳h.hashCode() + ((this.f۴۲۲g.hashCode() + AbstractC۰۶۲۱j.a(this.f۴۲۱f, p۰۳۸l.H.c((((this.f۴۱۸c.hashCode() + ((this.f۴۱۷b.hashCode() + (this.f۴۱۶a.hashCode() * 31)) * 31)) * 31) + this.f۴۱۹d) * 31, 31, this.f۴۲۰e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f۴۱۶a);
        sb.append(", style=");
        sb.append(this.f۴۱۷b);
        sb.append(", placeholders=");
        sb.append(this.f۴۱۸c);
        sb.append(", maxLines=");
        sb.append(this.f۴۱۹d);
        sb.append(", softWrap=");
        sb.append(this.f۴۲۰e);
        sb.append(", overflow=");
        int i3 = this.f۴۲۱f;
        if (p۰۵۳o2.a.Q(i3, 1)) {
            str = "Clip";
        } else if (p۰۵۳o2.a.Q(i3, 2)) {
            str = "Ellipsis";
        } else {
            str = p۰۵۳o2.a.Q(i3, 3) ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f۴۲۲g);
        sb.append(", layoutDirection=");
        sb.append(this.f۴۲۳h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f۴۲۴i);
        sb.append(", constraints=");
        sb.append((Object) N0.a.k(this.f۴۲۵j));
        sb.append(')');
        return sb.toString();
    }
}
