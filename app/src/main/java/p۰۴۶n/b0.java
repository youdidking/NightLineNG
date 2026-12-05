package p۰۴۶n;

import A2.p;
import E2.a;
import Y1.n;
import c2.d;
import c2.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۵۴p.C۰۶۹۱n;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f۹۳۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۹۳۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۹۳۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c0 f۹۳۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۹۴۰۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f۹۴۰۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Z f۹۴۰۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c0 f۹۴۰۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f۹۴۰۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۰۵q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Z z3, c0 c0Var, C۰۶۹۱n r3, Object obj, d dVar) {
        super(2, dVar);
        this.f۹۴۰۲n = z3;
        this.f۹۴۰۳o = c0Var;
        this.f۹۴۰۴p = r3;
        this.f۹۴۰۵q = obj;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        b0 b0Var = new b0(this.f۹۴۰۲n, this.f۹۴۰۳o, (C۰۶۹۱n) this.f۹۴۰۴p, this.f۹۴۰۵q, dVar);
        b0Var.f۹۴۰۱m = obj;
        return b0Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c0 c0Var;
        Object obj2;
        a0 a0Var;
        a aVar;
        e eVar;
        a0 a0Var2;
        c0 c0Var2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
        ?? r3 = this.f۹۴۰۰l;
        try {
            try {
                if (r3 == 0) {
                    Y0.d.T(obj);
                    g gVarO = ((InterfaceC۰۸۸۲y) this.f۹۴۰۱m).l().O(C۰۸۷۹v.f۱۱۷۶۲i);
                    j.c(gVarO);
                    a0 a0Var3 = new a0(this.f۹۴۰۲n, (X) gVarO);
                    loop2: while (true) {
                        c0Var = this.f۹۴۰۳o;
                        AtomicReference atomicReference3 = c0Var.f۹۴۱۱a;
                        a0 a0Var4 = (a0) atomicReference3.get();
                        if (a0Var4 != null && a0Var3.f۹۳۹۱a.compareTo(a0Var4.f۹۳۹۱a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(a0Var4, a0Var3)) {
                                if (a0Var4 != null) {
                                    a0Var4.f۹۳۹۲b.b(new p("Mutation interrupted", 5));
                                }
                                this.f۹۴۰۱m = a0Var3;
                                E2.d dVar = c0Var.f۹۴۱۲b;
                                this.f۹۳۹۶h = dVar;
                                e eVar2 = this.f۹۴۰۴p;
                                this.f۹۳۹۷i = eVar2;
                                Object obj3 = this.f۹۴۰۵q;
                                this.f۹۳۹۸j = obj3;
                                this.f۹۳۹۹k = c0Var;
                                this.f۹۴۰۰l = 1;
                                if (dVar.c(this, null) != aVar2) {
                                    obj2 = obj3;
                                    a0Var = a0Var3;
                                    aVar = dVar;
                                    eVar = eVar2;
                                    break loop2;
                                }
                                return aVar2;
                            }
                        } while (atomicReference3.get() == a0Var4);
                    }
                } else {
                    if (r3 != 1) {
                        if (r3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0Var2 = (c0) this.f۹۳۹۷i;
                        aVar = this.f۹۳۹۶h;
                        a0Var2 = (a0) this.f۹۴۰۱m;
                        try {
                            Y0.d.T(obj);
                            atomicReference2 = c0Var2.f۹۴۱۱a;
                            while (!atomicReference2.compareAndSet(a0Var2, null) && atomicReference2.get() == a0Var2) {
                            }
                            ((E2.d) aVar).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c0Var2.f۹۴۱۱a;
                            while (!atomicReference.compareAndSet(a0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    c0 c0Var3 = this.f۹۳۹۹k;
                    obj2 = this.f۹۳۹۸j;
                    eVar = (e) this.f۹۳۹۷i;
                    a aVar3 = this.f۹۳۹۶h;
                    a0Var = (a0) this.f۹۴۰۱m;
                    Y0.d.T(obj);
                    c0Var = c0Var3;
                    aVar = aVar3;
                }
                this.f۹۴۰۱m = a0Var;
                this.f۹۳۹۶h = aVar;
                this.f۹۳۹۷i = c0Var;
                this.f۹۳۹۸j = null;
                this.f۹۳۹۹k = null;
                this.f۹۴۰۰l = 2;
                Object objInvoke = eVar.invoke(obj2, this);
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                c0Var2 = c0Var;
                obj = objInvoke;
                a0Var2 = a0Var;
                atomicReference2 = c0Var2.f۹۴۱۱a;
                while (!atomicReference2.compareAndSet(a0Var2, null)) {
                }
                ((E2.d) aVar).e(null);
                return obj;
            } catch (Throwable th3) {
                a0Var2 = a0Var;
                c0Var2 = c0Var;
                th = th3;
                atomicReference = c0Var2.f۹۴۱۱a;
                while (!atomicReference.compareAndSet(a0Var2, null) && atomicReference.get() == a0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((E2.d) r3).e(null);
            throw th4;
        }
    }
}
