package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class L2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۴۹۹۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۹۹۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۹۹۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۹۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L2(boolean z3, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۴۹۹۳j = z3;
        this.f۴۹۹۴k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new L2(this.f۴۹۹۳j, this.f۴۹۹۴k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((L2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        String str;
        InterfaceC۰۱۸۲d0 r4;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۹۹۲i;
        if (i3 == 0) {
            Y0.d.T(obj);
            boolean z3 = this.f۴۹۹۳j;
            r3 = this.f۴۹۹۴k;
            if (z3) {
                I1.X0 x3 = I1.X0.f۳۶۳۵a;
                this.f۴۹۹۱h = r3;
                this.f۴۹۹۲i = 1;
                obj = x3.m(this);
                if (obj == aVar) {
                    return aVar;
                }
                r4 = r3;
            } else {
                str = null;
            }
            List list = S2.f۵۱۸۵a;
            r3.setValue(str);
            return Y1.n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r4 = this.f۴۹۹۱h;
        Y0.d.T(obj);
        str = (String) obj;
        r3 = r4;
        List list2 = S2.f۵۱۸۵a;
        r3.setValue(str);
        return Y1.n.f۶۷۷۲a;
    }
}
