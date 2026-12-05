package p۰۶۴t;

import H.C۰۱۹۲i0;
import p۰۴۱l2.a;
import p۰۴۵m2.k;
import p۰۵۴p.X;
import p۰۵۶q0.I;
import p۰۶۱s.n;
import p۰۶۱s.v;

/* JADX INFO: loaded from: classes.dex */
public final class A extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۸۹۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(D d3, int i3) {
        super(0);
        this.f۱۰۸۹۸i = i3;
        this.f۱۰۸۹۹j = d3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        long jM;
        switch (this.f۱۰۸۹۸i) {
            case 0:
                D d3 = this.f۱۰۸۹۹j;
                v vVar = d3.f۱۰۹۰۸v.f۱۰۳۲۶a;
                X x3 = vVar.g().f۱۰۳۹۹n;
                X x4 = X.f۹۷۹۵h;
                n nVarG = vVar.g();
                if (x3 == x4) {
                    I i3 = nVarG.f۱۰۴۰۲q;
                    jM = p۰۰۰a.a.m(i3.f(), i3.h()) & 4294967295L;
                } else {
                    I i4 = nVarG.f۱۰۴۰۲q;
                    jM = p۰۰۰a.a.m(i4.f(), i4.h()) >> 32;
                }
                int i5 = (int) jM;
                v vVar2 = d3.f۱۰۹۰۸v.f۱۰۳۲۶a;
                return Float.valueOf(i5 - ((-vVar2.g().f۱۰۳۹۶k) + vVar2.g().f۱۰۴۰۰o));
            case 1:
                v vVar3 = this.f۱۰۸۹۹j.f۱۰۹۰۸v.f۱۰۳۲۶a;
                return Float.valueOf((((C۰۱۹۲i0) vVar3.f۱۰۴۴۰d.f۷۲۸b).h() * 500) + ((C۰۱۹۲i0) vVar3.f۱۰۴۴۰d.f۷۲۹c).h());
            default:
                v vVar4 = this.f۱۰۸۹۹j.f۱۰۹۰۸v.f۱۰۳۲۶a;
                int iH = ((C۰۱۹۲i0) vVar4.f۱۰۴۴۰d.f۷۲۸b).h();
                int iH2 = ((C۰۱۹۲i0) vVar4.f۱۰۴۴۰d.f۷۲۹c).h();
                return Float.valueOf(vVar4.a() ? (iH * 500) + iH2 + 100 : (iH * 500) + iH2);
        }
    }
}
