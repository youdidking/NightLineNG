package p۰۷۹x;

import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.j;
import p۰۵۵q.l;
import p۰۵۵q.m;
import p۰۵۵q.o;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۱۱۹۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۱۹۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۱۹۴۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۹۴۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f۱۱۹۴۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(InterfaceC۰۱۸۲d0 r3, boolean z3, l lVar, d dVar) {
        super(2, dVar);
        this.f۱۱۹۴۳j = r3;
        this.f۱۱۹۴۴k = z3;
        this.f۱۱۹۴۵l = lVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new e0(this.f۱۱۹۴۳j, this.f۱۱۹۴۴k, this.f۱۱۹۴۵l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r5;
        InterfaceC۰۱۸۲d0 r3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۹۴۲i;
        if (i3 == 0) {
            Y0.d.T(obj);
            r5 = this.f۱۱۹۴۳j;
            p۰۵۵q.n nVar = (p۰۵۵q.n) r5.getValue();
            if (nVar != null) {
                j oVar = this.f۱۱۹۴۴k ? new o(nVar) : new m(nVar);
                l lVar = this.f۱۱۹۴۵l;
                if (lVar != null) {
                    this.f۱۱۹۴۱h = r5;
                    this.f۱۱۹۴۲i = 1;
                    if (lVar.b(oVar, this) == aVar) {
                        return aVar;
                    }
                    r3 = r5;
                }
                r5.setValue(null);
            }
            return n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r3 = this.f۱۱۹۴۱h;
        Y0.d.T(obj);
        r5 = r3;
        r5.setValue(null);
        return n.f۶۷۷۲a;
    }
}
