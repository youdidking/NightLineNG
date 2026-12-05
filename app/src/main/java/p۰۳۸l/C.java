package p۰۳۸l;

import N0.h;
import p۰۴۱l2.c;
import p۰۴۲m.InterfaceC۰۶۳۶z;
import p۰۴۲m.P;
import p۰۴۲m.b0;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class C extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۸۷۳۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(D d3, int i3) {
        super(1);
        this.f۸۷۳۸i = i3;
        this.f۸۷۳۹j = d3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        P p3;
        N n3;
        InterfaceC۰۶۳۶z r5;
        InterfaceC۰۶۳۶z r6;
        switch (this.f۸۷۳۸i) {
            case 0:
                D d3 = this.f۸۷۳۹j;
                if (d3.f۸۷۴۲D != null) {
                    d3.I0();
                }
                return new h(0L);
            case 1:
                b0 b0Var = (b0) obj;
                v vVar = v.f۸۸۳۰h;
                v vVar2 = v.f۸۸۳۱i;
                boolean zA = b0Var.a(vVar, vVar2);
                P p4 = null;
                D d4 = this.f۸۷۳۹j;
                if (!zA) {
                    if (b0Var.a(vVar2, v.f۸۸۳۲j)) {
                        p3 = d4.f۸۷۵۰z.f۸۷۵۵a;
                    } else {
                        p4 = z.f۸۸۴۷d;
                    }
                    if (p4 == null) {
                        return z.f۸۸۴۷d;
                    }
                    return p4;
                }
                p3 = d4.f۸۷۴۹y.f۸۷۵۲a;
                p3.getClass();
                if (p4 == null) {
                    return z.f۸۸۴۷d;
                }
                return p4;
            default:
                b0 b0Var2 = (b0) obj;
                v vVar3 = v.f۸۸۳۰h;
                v vVar4 = v.f۸۸۳۱i;
                boolean zA2 = b0Var2.a(vVar3, vVar4);
                D d5 = this.f۸۷۳۹j;
                if (zA2) {
                    N n4 = d5.f۸۷۴۹y.f۸۷۵۲a.f۸۷۷۰b;
                    if (n4 != null && (r6 = n4.f۸۷۶۷b) != null) {
                        return r6;
                    }
                } else if (b0Var2.a(vVar4, v.f۸۸۳۲j) && (n3 = d5.f۸۷۵۰z.f۸۷۵۵a.f۸۷۷۰b) != null && (r5 = n3.f۸۷۶۷b) != null) {
                    return r5;
                }
                return z.f۸۸۴۶c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d3, long j3) {
        super(1);
        this.f۸۷۳۸i = 0;
        this.f۸۷۳۹j = d3;
    }
}
