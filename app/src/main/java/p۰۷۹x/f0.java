package p۰۷۹x;

import B2.e;
import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.f;
import p۰۵۴p.C۰۶۶۶a0;
import p۰۵۵q.l;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۹۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ C۰۶۶۶a0 f۱۱۹۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ long f۱۱۹۶۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۱۹۶۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۱۹۶۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l f۱۱۹۷۰m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(e eVar, InterfaceC۰۱۸۲d0 r3, l lVar, d dVar) {
        super(3, dVar);
        this.f۱۱۹۶۸k = eVar;
        this.f۱۱۹۶۹l = r3;
        this.f۱۱۹۷۰m = lVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j3 = ((c) obj2).f۶۷۹۴a;
        InterfaceC۰۱۸۲d0 r3 = this.f۱۱۹۶۹l;
        f0 f0Var = new f0((e) this.f۱۱۹۶۸k, r3, this.f۱۱۹۷۰m, (d) obj3);
        f0Var.f۱۱۹۶۶i = (C۰۶۶۶a0) obj;
        f0Var.f۱۱۹۶۷j = j3;
        return f0Var.invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۹۶۵h;
        InterfaceC۰۸۸۲y r3 = this.f۱۱۹۶۸k;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۶۶a0 r14 = this.f۱۱۹۶۶i;
            AbstractC۰۸۸۳z.r(r3, null, 0, new d0(this.f۱۱۹۶۹l, this.f۱۱۹۶۷j, this.f۱۱۹۷۰m, null), 3);
            this.f۱۱۹۶۵h = 1;
            obj = r14.c(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        AbstractC۰۸۸۳z.r(r3, null, 0, new e0(this.f۱۱۹۶۹l, ((Boolean) obj).booleanValue(), this.f۱۱۹۷۰m, null), 3);
        return n.f۶۷۷۲a;
    }
}
