package p۰۷۹x;

import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.l;
import p۰۵۵q.m;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۱۱۹۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۱۹۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۱۹۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۱۹۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f۱۱۹۲۸l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(InterfaceC۰۱۸۲d0 r3, long j3, l lVar, d dVar) {
        super(2, dVar);
        this.f۱۱۹۲۶j = r3;
        this.f۱۱۹۲۷k = j3;
        this.f۱۱۹۲۸l = lVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new d0(this.f۱۱۹۲۶j, this.f۱۱۹۲۷k, this.f۱۱۹۲۸l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        p۰۵۵q.n nVar;
        p۰۵۵q.n nVar2;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۹۲۵i;
        l lVar = this.f۱۱۹۲۸l;
        InterfaceC۰۱۸۲d0 r5 = this.f۱۱۹۲۶j;
        if (i3 != 0) {
            if (i3 == 1) {
                r3 = (InterfaceC۰۱۸۲d0) this.f۱۱۹۲۴h;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nVar2 = (p۰۵۵q.n) this.f۱۱۹۲۴h;
                Y0.d.T(obj);
            }
            nVar = nVar2;
            r5.setValue(nVar);
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        p۰۵۵q.n nVar3 = (p۰۵۵q.n) r5.getValue();
        if (nVar3 != null) {
            m mVar = new m(nVar3);
            if (lVar != null) {
                this.f۱۱۹۲۴h = r5;
                this.f۱۱۹۲۵i = 1;
                if (lVar.b(mVar, this) == aVar) {
                    return aVar;
                }
            }
            r3 = r5;
        } else {
            nVar = new p۰۵۵q.n(this.f۱۱۹۲۷k);
            if (lVar != null) {
                this.f۱۱۹۲۴h = nVar;
                this.f۱۱۹۲۵i = 2;
                if (lVar.b(nVar, this) == aVar) {
                    return aVar;
                }
                nVar2 = nVar;
                nVar = nVar2;
            }
        }
        r5.setValue(nVar);
        return n.f۶۷۷۲a;
        r3.setValue(null);
        nVar = new p۰۵۵q.n(this.f۱۱۹۲۷k);
        if (lVar != null) {
            this.f۱۱۹۲۴h = nVar;
            this.f۱۱۹۲۵i = 2;
            if (lVar.b(nVar, this) == aVar) {
                return aVar;
            }
            nVar2 = nVar;
            nVar = nVar2;
        }
        r5.setValue(nVar);
        return n.f۶۷۷۲a;
    }
}
