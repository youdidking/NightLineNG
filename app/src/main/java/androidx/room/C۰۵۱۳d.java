package androidx.room;

import java.util.concurrent.Callable;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.H;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: renamed from: androidx.room.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۱۳d extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۵۵۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۵۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۵۵۵j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f۷۵۵۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۷f f۷۵۵۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String[] f۷۵۵۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Callable f۷۵۵۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۱۳d(u uVar, InterfaceC۰۹۱۷f r3, String[] strArr, Callable callable, c2.d dVar) {
        super(2, dVar);
        this.f۷۵۵۶k = uVar;
        this.f۷۵۵۷l = r3;
        this.f۷۵۵۸m = strArr;
        this.f۷۵۵۹n = callable;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۵۱۳d r6 = new C۰۵۱۳d(this.f۷۵۵۶k, this.f۷۵۵۷l, this.f۷۵۵۸m, this.f۷۵۵۹n, dVar);
        r6.f۷۵۵۴i = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۱۳d) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c2.i iVarC;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۵۵۳h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r15 = (InterfaceC۰۸۸۲y) this.f۷۵۵۴i;
            p۰۸۶y2.b bVarA = p۰۸۶y2.i.a(-1, 0, 6);
            p۰۸۷z.s sVar = new p۰۸۷z.s(this.f۷۵۵۸m, bVarA);
            bVarA.j(nVar);
            D d3 = (D) r15.l().O(D.f۷۵۳۵j);
            if (d3 == null || (iVarC = d3.f۷۵۳۶h) == null) {
                boolean z3 = this.f۷۵۵۵j;
                u uVar = this.f۷۵۵۶k;
                iVarC = z3 ? X.d.C(uVar) : X.d.A(uVar);
            }
            p۰۸۶y2.b bVarA2 = p۰۸۶y2.i.a(0, 0, 7);
            AbstractC۰۸۸۳z.r(r15, iVarC, 0, new C۰۵۱۲c(this.f۷۵۵۶k, sVar, bVarA, this.f۷۵۵۹n, bVarA2, null), 2);
            this.f۷۵۵۳h = 1;
            Object objI = H.i(this.f۷۵۵۷l, bVarA2, true, this);
            if (objI != aVar) {
                objI = nVar;
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
