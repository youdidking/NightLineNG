package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۳۱۳u1;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class O2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۰۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۴۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۵۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۵۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O2(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۵۰۴۸i = r3;
        this.f۵۰۴۹j = r4;
        this.f۵۰۵۰k = r5;
        this.f۵۰۵۱l = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new O2(this.f۵۰۴۸i, this.f۵۰۴۹j, this.f۵۰۵۰k, this.f۵۰۵۱l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objI;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۰۴۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            List list = S2.f۵۱۸۵a;
            String str = (String) this.f۵۰۴۸i.getValue();
            if (str != null) {
                I1.X0 x3 = I1.X0.f۳۶۳۵a;
                this.f۵۰۴۷h = 1;
                objI = x3.l(1048576, str, this);
                if (objI == aVar) {
                    return aVar;
                }
            } else {
                I1.X0 x4 = I1.X0.f۳۶۳۵a;
                this.f۵۰۴۷h = 2;
                objI = x4.i(1048576, this);
                if (objI == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            Y1.j jVar = (Y1.j) obj;
            objI = jVar.f۶۷۶۴h;
        }
        List list2 = S2.f۵۱۸۵a;
        this.f۵۰۴۹j.setValue(Boolean.FALSE);
        Throwable thA = Y1.j.a(objI);
        InterfaceC۰۱۸۲d0 r3 = this.f۵۰۵۰k;
        if (thA == null) {
            r3.setValue((C۰۳۱۳u1) objI);
        } else {
            r3.setValue(null);
            this.f۵۰۵۱l.setValue(Boolean.TRUE);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
