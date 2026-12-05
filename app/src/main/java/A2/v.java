package A2;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p۰۱۵e2.c implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC۰۹۱۷f f۱۵۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c2.i f۱۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۱۵۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c2.i f۱۵۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c2.d f۱۵۴l;

    public v(InterfaceC۰۹۱۷f r3, c2.i iVar) {
        super(s.f۱۴۷h, c2.j.f۷۹۱۸h);
        this.f۱۵۰h = r3;
        this.f۱۵۱i = iVar;
        this.f۱۵۲j = ((Number) iVar.G(0, u.f۱۴۹i)).intValue();
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, c2.d dVar) {
        try {
            Object objJ = j(dVar, obj);
            return objJ == p۰۱۱d2.a.f۸۰۵۰h ? objJ : Y1.n.f۶۷۷۲a;
        } catch (Throwable th) {
            this.f۱۵۳k = new q(dVar.getContext(), th);
            throw th;
        }
    }

    @Override // p۰۱۵e2.a, p۰۱۵e2.d
    public final p۰۱۵e2.d getCallerFrame() {
        c2.d dVar = this.f۱۵۴l;
        if (dVar instanceof p۰۱۵e2.d) {
            return (p۰۱۵e2.d) dVar;
        }
        return null;
    }

    @Override // p۰۱۵e2.c, c2.d
    public final c2.i getContext() {
        c2.i iVar = this.f۱۵۳k;
        return iVar == null ? c2.j.f۷۹۱۸h : iVar;
    }

    @Override // p۰۱۵e2.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = Y1.j.a(obj);
        if (thA != null) {
            this.f۱۵۳k = new q(getContext(), thA);
        }
        c2.d dVar = this.f۱۵۴l;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    public final Object j(c2.d dVar, Object obj) {
        c2.i context = dVar.getContext();
        AbstractC۰۸۸۳z.g(context);
        c2.i iVar = this.f۱۵۳k;
        if (iVar != context) {
            if (iVar instanceof q) {
                throw new IllegalStateException(p۰۷۱u2.h.n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((q) iVar).f۱۴۵h + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.G(0, new y(0, this))).intValue() != this.f۱۵۲j) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f۱۵۱i + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f۱۵۳k = context;
        }
        this.f۱۵۴l = dVar;
        p۰۴۱l2.f fVar = x.f۱۵۶a;
        InterfaceC۰۹۱۷f r3 = this.f۱۵۰h;
        p۰۴۵m2.j.d(r3, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objF = fVar.f(r3, obj, this);
        if (!p۰۴۵m2.j.a(objF, p۰۱۱d2.a.f۸۰۵۰h)) {
            this.f۱۵۴l = null;
        }
        return objF;
    }
}
