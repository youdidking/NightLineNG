package E1;

import H1.H;
import H1.x;
import I1.C۰۲۹۰m1;
import I1.E;
import I1.L;
import I1.X;
import java.util.ArrayList;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۱۸۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۸۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۸۷۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ x f۱۸۷۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۸۷۶k = xVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        v vVar = new v(this.f۱۸۷۶k, dVar);
        vVar.f۱۸۷۵j = obj;
        return vVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011e A[Catch: all -> 0x001a, TryCatch #2 {all -> 0x001a, blocks: (B:7:0x0015, B:50:0x0118, B:52:0x011e, B:53:0x0138, B:54:0x0155, B:49:0x0113, B:19:0x003f, B:25:0x005c, B:26:0x0070, B:28:0x0076, B:38:0x00f5, B:31:0x0088, B:34:0x008d, B:37:0x0094, B:39:0x00fa, B:22:0x004f), top: B:67:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0176  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x011e, please report this as an issue */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Throwable thA;
        Object objA;
        x xVar;
        p۰۴۵m2.s sVar;
        List list;
        List list2;
        String str;
        String strD;
        Object objS2;
        List list3;
        H h3;
        List list4;
        Throwable thA2;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۸۷۴i;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    x xVar2 = (x) this.f۱۸۷۵j;
                    Y0.d.T(obj);
                    xVar = xVar2;
                    objA = obj;
                } else if (i3 == 2) {
                    list = (List) this.f۱۸۷۳h;
                    sVar = (p۰۴۵m2.s) this.f۱۸۷۵j;
                    try {
                        Y0.d.T(obj);
                        list2 = list;
                        objS2 = nVar;
                        list4 = list2;
                    } catch (Throwable th) {
                        th = th;
                        objS2 = Y0.d.s(th);
                        list4 = list;
                    }
                    list3 = list4;
                    thA2 = Y1.j.a(objS2);
                    if (thA2 != null) {
                        L.f۳۵۲۶a.b("APP", "MASQUE key heal save failed: " + thA2.getMessage());
                    }
                    L.f۳۵۲۶a.b("APP", "Re-encoded " + sVar.f۹۳۱۰h + " stored MASQUE key(s) (curve id restored)");
                    p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                    E.i(list3);
                    h3 = H.f۳۰۵۰a;
                    this.f۱۸۷۵j = null;
                    this.f۱۸۷۳h = null;
                    this.f۱۸۷۴i = 3;
                    if (h3.g(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj);
                }
                objS = nVar;
                thA = Y1.j.a(objS);
                if (thA != null) {
                    A.k.q("Startup load failed: ", thA.getMessage(), L.f۳۵۲۶a, "APP");
                }
                return nVar;
            }
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r3 = (InterfaceC۰۸۸۲y) this.f۱۸۷۵j;
            x xVar3 = this.f۱۸۷۶k;
            this.f۱۸۷۵j = xVar3;
            this.f۱۸۷۳h = r3;
            this.f۱۸۷۴i = 1;
            objA = xVar3.a(this);
            xVar = xVar3;
            if (objA == aVar) {
                return aVar;
            }
            List<C۰۲۹۰m1> list5 = (List) objA;
            p۰۴۵m2.s sVar2 = new p۰۴۵m2.s();
            ArrayList arrayList = new ArrayList(Z1.p.W(list5));
            for (C۰۲۹۰m1 r12 : list5) {
                if (p۰۴۵m2.j.a(r12.f۳۷۹۳c, "MASQUE") && (str = r12.f۳۷۶۴A) != null && (strD = X.d(str)) != null) {
                    sVar2.f۹۳۱۰h++;
                    r12 = C۰۲۹۰m1.a(r12, null, null, null, 0, null, null, null, null, null, null, strD, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -67108865, -1, 4095);
                }
                arrayList.add(r12);
            }
            list3 = arrayList;
            if (sVar2.f۹۳۱۰h > 0) {
                try {
                    this.f۱۸۷۵j = sVar2;
                    this.f۱۸۷۳h = arrayList;
                    this.f۱۸۷۴i = 2;
                    if (xVar.b(arrayList, this) == aVar) {
                        return aVar;
                    }
                    sVar = sVar2;
                    list2 = arrayList;
                    objS2 = nVar;
                    list4 = list2;
                    list3 = list4;
                    thA2 = Y1.j.a(objS2);
                    if (thA2 != null) {
                        L.f۳۵۲۶a.b("APP", "MASQUE key heal save failed: " + thA2.getMessage());
                    }
                    L.f۳۵۲۶a.b("APP", "Re-encoded " + sVar.f۹۳۱۰h + " stored MASQUE key(s) (curve id restored)");
                } catch (Throwable th2) {
                    th = th2;
                    sVar = sVar2;
                    list = arrayList;
                    objS2 = Y0.d.s(th);
                    list4 = list;
                }
            }
            p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
            E.i(list3);
            h3 = H.f۳۰۵۰a;
            this.f۱۸۷۵j = null;
            this.f۱۸۷۳h = null;
            this.f۱۸۷۴i = 3;
            if (h3.g(this) == aVar) {
                return aVar;
            }
            objS = nVar;
        } catch (Throwable th3) {
            objS = Y0.d.s(th3);
        }
        thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Startup load failed: ", thA.getMessage(), L.f۳۵۲۶a, "APP");
        }
        return nVar;
    }
}
