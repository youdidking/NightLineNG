package T;

import java.util.concurrent.atomic.AtomicReference;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۴۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۶۴۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۶۴۸۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f۶۴۸۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۶۴۹۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p۰۴۱l2.c cVar, AtomicReference atomicReference, p۰۴۱l2.e eVar, c2.d dVar) {
        super(2, dVar);
        this.f۶۴۸۸j = cVar;
        this.f۶۴۸۹k = atomicReference;
        this.f۶۴۹۰l = eVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        t tVar = new t(this.f۶۴۸۸j, this.f۶۴۸۹k, this.f۶۴۹۰l, dVar);
        tVar.f۶۴۸۷i = obj;
        return tVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        s sVar;
        X x3;
        s sVar2;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۶۴۸۶h;
        AtomicReference atomicReference = this.f۶۴۸۹k;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                InterfaceC۰۸۸۲y r9 = (InterfaceC۰۸۸۲y) this.f۶۴۸۷i;
                sVar = new s(AbstractC۰۸۸۳z.k(r9.l()), this.f۶۴۸۸j.i(r9));
                s sVar3 = (s) atomicReference.getAndSet(sVar);
                if (sVar3 != null && (x3 = sVar3.f۶۴۸۴a) != null) {
                    this.f۶۴۸۷i = sVar;
                    this.f۶۴۸۶h = 1;
                    if (AbstractC۰۸۸۳z.d(x3, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sVar2 = (s) this.f۶۴۸۷i;
                    try {
                        Y0.d.T(obj);
                        while (!atomicReference.compareAndSet(sVar2, null) && atomicReference.get() == sVar2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(sVar2, null) && atomicReference.get() == sVar2) {
                        }
                        throw th;
                    }
                }
                sVar = (s) this.f۶۴۸۷i;
                Y0.d.T(obj);
            }
            p۰۴۱l2.e eVar = this.f۶۴۹۰l;
            Object obj2 = sVar.f۶۴۸۵b;
            this.f۶۴۸۷i = sVar;
            this.f۶۴۸۶h = 2;
            obj = eVar.invoke(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
            sVar2 = sVar;
            while (!atomicReference.compareAndSet(sVar2, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            sVar2 = sVar;
            while (!atomicReference.compareAndSet(sVar2, null)) {
            }
            throw th;
        }
    }
}
