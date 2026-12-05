package androidx.room;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class x extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۶۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۶۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۷۶۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۷۶۱۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(u uVar, H1.w wVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۶۱۶j = uVar;
        this.f۷۶۱۷k = wVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        x xVar = new x(this.f۷۶۱۶j, (H1.w) this.f۷۶۱۷k, dVar);
        xVar.f۷۶۱۵i = obj;
        return xVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [d2.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        D d3;
        D d4 = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۶۱۴h;
        u uVar = this.f۷۶۱۶j;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                c2.g gVarO = ((InterfaceC۰۸۸۲y) this.f۷۶۱۵i).l().O(D.f۷۵۳۵j);
                p۰۴۵m2.j.c(gVarO);
                D d5 = (D) gVarO;
                d5.f۷۵۳۷i.incrementAndGet();
                try {
                    uVar.beginTransaction();
                    try {
                        p۰۴۱l2.c cVar = this.f۷۶۱۷k;
                        this.f۷۶۱۵i = d5;
                        this.f۷۶۱۴h = 1;
                        Object objI = cVar.i(this);
                        if (objI == d4) {
                            return d4;
                        }
                        d3 = d5;
                        obj = objI;
                    } catch (Throwable th2) {
                        th = th2;
                        uVar.endTransaction();
                        throw th;
                    }
                } catch (Throwable th3) {
                    d4 = d5;
                    th = th3;
                    if (d4.f۷۵۳۷i.decrementAndGet() >= 0) {
                        throw th;
                    }
                    throw new IllegalStateException("Transaction was never started or was already released.");
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d3 = (D) this.f۷۶۱۵i;
                try {
                    Y0.d.T(obj);
                } catch (Throwable th4) {
                    th = th4;
                    uVar.endTransaction();
                    throw th;
                }
            }
            uVar.setTransactionSuccessful();
            uVar.endTransaction();
            if (d3.f۷۵۳۷i.decrementAndGet() >= 0) {
                return obj;
            }
            throw new IllegalStateException("Transaction was never started or was already released.");
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
