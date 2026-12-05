package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۴۶n.b0;
import p۰۴۶n.c0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: p.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۳o extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۹۷q f۹۹۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f۹۹۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۹۹۱۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۹۳o(C۰۶۹۷q r3, Z z3, e eVar, d dVar) {
        super(2, dVar);
        this.f۹۹۱۷i = r3;
        this.f۹۹۱۸j = z3;
        this.f۹۹۱۹k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۹۳o(this.f۹۹۱۷i, this.f۹۹۱۸j, this.f۹۹۱۹k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۹۳o) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۱۶h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۹۷q r10 = this.f۹۹۱۷i;
            c0 c0Var = r10.f۹۹۲۸c;
            C۰۶۹۱n r6 = new C۰۶۹۱n(r10, this.f۹۹۱۹k, null);
            this.f۹۹۱۶h = 1;
            c0Var.getClass();
            if (AbstractC۰۸۸۳z.e(new b0(this.f۹۹۱۸j, c0Var, r6, r10.f۹۹۲۷b, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
