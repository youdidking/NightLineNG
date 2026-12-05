package p۰۴۲m;

import A2.p;
import E2.a;
import Y1.n;
import c2.d;
import c2.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: loaded from: classes.dex */
public final class M extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f۸۹۶۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۸۹۶۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N f۸۹۶۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۸۹۶۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f۸۹۷۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f۸۹۷۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ N f۸۹۷۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f۸۹۷۳o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(int i3, N n3, c cVar, d dVar) {
        super(2, dVar);
        this.f۸۹۷۱m = i3;
        this.f۸۹۷۲n = n3;
        this.f۸۹۷۳o = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        M m3 = new M(this.f۸۹۷۱m, this.f۸۹۷۲n, this.f۸۹۷۳o, dVar);
        m3.f۸۹۷۰l = obj;
        return m3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        N n3;
        c cVar;
        L l3;
        a aVar;
        a aVar2;
        L l4;
        N n4;
        Throwable th;
        AtomicReference atomicReference;
        a aVar3;
        AtomicReference atomicReference2;
        p۰۱۱d2.a aVar4 = p۰۱۱d2.a.f۸۰۵۰h;
        ?? r3 = this.f۸۹۶۹k;
        try {
            try {
                if (r3 == 0) {
                    Y0.d.T(obj);
                    g gVarO = ((InterfaceC۰۸۸۲y) this.f۸۹۷۰l).l().O(C۰۸۷۹v.f۱۱۷۶۲i);
                    j.c(gVarO);
                    L l5 = new L(this.f۸۹۷۱m, (X) gVarO);
                    loop2: while (true) {
                        n3 = this.f۸۹۷۲n;
                        AtomicReference atomicReference3 = n3.f۸۹۷۴a;
                        L l6 = (L) atomicReference3.get();
                        if (l6 != null) {
                            int i3 = l5.f۸۹۶۴a;
                            int i4 = l6.f۸۹۶۴a;
                            if (i3 == 0 || i4 == 0) {
                                throw null;
                            }
                            if (i3 - i4 < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        do {
                            if (atomicReference3.compareAndSet(l6, l5)) {
                                if (l6 != null) {
                                    l6.f۸۹۶۵b.b(new p("Mutation interrupted", 3));
                                }
                                this.f۸۹۷۰l = l5;
                                E2.d dVar = n3.f۸۹۷۵b;
                                this.f۸۹۶۶h = dVar;
                                c cVar2 = this.f۸۹۷۳o;
                                this.f۸۹۶۷i = cVar2;
                                this.f۸۹۶۸j = n3;
                                this.f۸۹۶۹k = 1;
                                if (dVar.c(this, null) != aVar4) {
                                    cVar = cVar2;
                                    l3 = l5;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar4;
                            }
                        } while (atomicReference3.get() == l6);
                    }
                } else {
                    if (r3 != 1) {
                        if (r3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n4 = (N) this.f۸۹۶۷i;
                        a aVar5 = this.f۸۹۶۶h;
                        l4 = (L) this.f۸۹۷۰l;
                        try {
                            Y0.d.T(obj);
                            aVar3 = aVar5;
                            atomicReference2 = n4.f۸۹۷۴a;
                            while (!atomicReference2.compareAndSet(l4, null) && atomicReference2.get() == l4) {
                            }
                            ((E2.d) aVar3).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = n4.f۸۹۷۴a;
                            while (!atomicReference.compareAndSet(l4, null) && atomicReference.get() == l4) {
                            }
                            throw th;
                        }
                    }
                    N n5 = this.f۸۹۶۸j;
                    cVar = (c) this.f۸۹۶۷i;
                    a aVar6 = this.f۸۹۶۶h;
                    l3 = (L) this.f۸۹۷۰l;
                    Y0.d.T(obj);
                    n3 = n5;
                    aVar = aVar6;
                }
                this.f۸۹۷۰l = l3;
                this.f۸۹۶۶h = aVar2;
                this.f۸۹۶۷i = n3;
                this.f۸۹۶۸j = null;
                this.f۸۹۶۹k = 2;
                Object objI = cVar.i(this);
                if (objI == aVar4) {
                    return aVar4;
                }
                n4 = n3;
                obj = objI;
                l4 = l3;
                aVar3 = aVar2;
                atomicReference2 = n4.f۸۹۷۴a;
                while (!atomicReference2.compareAndSet(l4, null)) {
                }
                ((E2.d) aVar3).e(null);
                return obj;
            } catch (Throwable th3) {
                l4 = l3;
                n4 = n3;
                th = th3;
                atomicReference = n4.f۸۹۷۴a;
                while (!atomicReference.compareAndSet(l4, null)) {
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
