package F;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p۰۴۶n.Z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E2.a f۲۰۷۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۲۰۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A f۲۰۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۰۷۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۸۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Z f۲۰۸۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ A f۲۰۸۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۲۰۸۳o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Z z3, A a3, p۰۴۱l2.c cVar, c2.d dVar) {
        super(2, dVar);
        this.f۲۰۸۱m = z3;
        this.f۲۰۸۲n = a3;
        this.f۲۰۸۳o = cVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        z zVar = new z(this.f۲۰۸۱m, this.f۲۰۸۲n, this.f۲۰۸۳o, dVar);
        zVar.f۲۰۸۰l = obj;
        return zVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        A a3;
        p۰۴۱l2.c cVar;
        y yVar;
        E2.a aVar;
        E2.a aVar2;
        y yVar2;
        A a4;
        Throwable th;
        AtomicReference atomicReference;
        E2.a aVar3;
        AtomicReference atomicReference2;
        p۰۱۱d2.a aVar4 = p۰۱۱d2.a.f۸۰۵۰h;
        ?? r3 = this.f۲۰۷۹k;
        try {
            try {
                if (r3 == 0) {
                    Y0.d.T(obj);
                    c2.g gVarO = ((InterfaceC۰۸۸۲y) this.f۲۰۸۰l).l().O(C۰۸۷۹v.f۱۱۷۶۲i);
                    p۰۴۵m2.j.c(gVarO);
                    y yVar3 = new y(this.f۲۰۸۱m, (p۰۷۸w2.X) gVarO);
                    loop2: while (true) {
                        a3 = this.f۲۰۸۲n;
                        AtomicReference atomicReference3 = a3.f۱۹۰۱a;
                        y yVar4 = (y) atomicReference3.get();
                        if (yVar4 != null && yVar3.f۲۰۷۴a.compareTo(yVar4.f۲۰۷۴a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(yVar4, yVar3)) {
                                if (yVar4 != null) {
                                    yVar4.f۲۰۷۵b.b(null);
                                }
                                this.f۲۰۸۰l = yVar3;
                                E2.d dVar = a3.f۱۹۰۲b;
                                this.f۲۰۷۶h = dVar;
                                p۰۴۱l2.c cVar2 = this.f۲۰۸۳o;
                                this.f۲۰۷۷i = cVar2;
                                this.f۲۰۷۸j = a3;
                                this.f۲۰۷۹k = 1;
                                if (dVar.c(this, null) != aVar4) {
                                    cVar = cVar2;
                                    yVar = yVar3;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar4;
                            }
                        } while (atomicReference3.get() == yVar4);
                    }
                } else {
                    if (r3 != 1) {
                        if (r3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a4 = (A) this.f۲۰۷۷i;
                        E2.a aVar5 = this.f۲۰۷۶h;
                        yVar2 = (y) this.f۲۰۸۰l;
                        try {
                            Y0.d.T(obj);
                            aVar3 = aVar5;
                            atomicReference2 = a4.f۱۹۰۱a;
                            while (!atomicReference2.compareAndSet(yVar2, null) && atomicReference2.get() == yVar2) {
                            }
                            ((E2.d) aVar3).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = a4.f۱۹۰۱a;
                            while (!atomicReference.compareAndSet(yVar2, null)) {
                            }
                            throw th;
                        }
                    }
                    A a5 = this.f۲۰۷۸j;
                    cVar = (p۰۴۱l2.c) this.f۲۰۷۷i;
                    E2.a aVar6 = this.f۲۰۷۶h;
                    yVar = (y) this.f۲۰۸۰l;
                    Y0.d.T(obj);
                    a3 = a5;
                    aVar = aVar6;
                }
                this.f۲۰۸۰l = yVar;
                this.f۲۰۷۶h = aVar2;
                this.f۲۰۷۷i = a3;
                this.f۲۰۷۸j = null;
                this.f۲۰۷۹k = 2;
                Object objI = cVar.i(this);
                if (objI == aVar4) {
                    return aVar4;
                }
                a4 = a3;
                obj = objI;
                yVar2 = yVar;
                aVar3 = aVar2;
                atomicReference2 = a4.f۱۹۰۱a;
                while (!atomicReference2.compareAndSet(yVar2, null)) {
                }
                ((E2.d) aVar3).e(null);
                return obj;
            } catch (Throwable th3) {
                yVar2 = yVar;
                a4 = a3;
                th = th3;
                atomicReference = a4.f۱۹۰۱a;
                while (!atomicReference.compareAndSet(yVar2, null) && atomicReference.get() == yVar2) {
                }
                throw th;
            }
            aVar2 = aVar;
        } catch (Throwable th4) {
            ((E2.d) r3).e(null);
            throw th4;
        }
    }
}
