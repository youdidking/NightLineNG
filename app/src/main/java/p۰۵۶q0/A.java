package p۰۵۶q0;

import N0.a;
import java.util.List;
import p۰۴۱l2.e;
import p۰۶۲s0.C;

/* JADX INFO: loaded from: classes.dex */
public final class A extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۰۱۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f۱۰۰۱۵c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d3, e eVar, String str) {
        super(str);
        this.f۱۰۰۱۴b = d3;
        this.f۱۰۰۱۵c = eVar;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        D d3 = this.f۱۰۰۱۴b;
        d3.f۱۰۰۲۵o.f۱۰۱۱۴h = j3.getLayoutDirection();
        float fB = j3.b();
        C۰۷۳۹y r3 = d3.f۱۰۰۲۵o;
        r3.f۱۰۱۱۵i = fB;
        r3.f۱۰۱۱۶j = j3.r();
        boolean zH = j3.H();
        e eVar = this.f۱۰۰۱۵c;
        if (zH || d3.f۱۰۰۱۸h.f۱۰۴۸۲j == null) {
            d3.f۱۰۰۲۱k = 0;
            I i3 = (I) eVar.invoke(r3, new a(j4));
            return new C۰۷۴۰z(i3, d3, d3.f۱۰۰۲۱k, i3, 1);
        }
        d3.f۱۰۰۲۲l = 0;
        I i4 = (I) eVar.invoke(d3.f۱۰۰۲۶p, new a(j4));
        return new C۰۷۴۰z(i4, d3, d3.f۱۰۰۲۲l, i4, 0);
    }
}
