package H;

import A2.AbstractC۰۰۰۲c;
import G0.C۰۱۷۲l;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: H.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۲۳y0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E1.n f۲۹۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۲۹۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۲۹۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ B0 f۲۹۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۲۹۰۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y f۲۹۰۸m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۲۳y0(B0 b3, A0 a1, Y y3, c2.d dVar) {
        super(2, dVar);
        this.f۲۹۰۶k = b3;
        this.f۲۹۰۷l = a1;
        this.f۲۹۰۸m = y3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۲۳y0 r3 = new C۰۲۲۳y0(this.f۲۹۰۶k, (A0) this.f۲۹۰۷l, this.f۲۹۰۸m, dVar);
        r3.f۲۹۰۵j = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۲۳y0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0120 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:56:0x011c, B:58:0x0120, B:61:0x0125), top: B:95:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0146 A[Catch: all -> 0x0149, TryCatch #4 {all -> 0x0149, blocks: (B:72:0x0142, B:74:0x0146, B:77:0x014b), top: B:102:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۹۰z2.V v3;
        Object obj2;
        N.b bVar;
        p۰۷۸w2.X x3;
        Throwable th;
        E1.n nVar;
        List listX;
        B0 b3;
        B0 b4;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۹۰۴i;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = this.f۲۹۰۳h;
            x3 = (p۰۷۸w2.X) this.f۲۹۰۵j;
            try {
                Y0.d.T(obj);
                nVar.a();
                b4 = this.f۲۹۰۶k;
                synchronized (b4.f۲۵۶۳b) {
                    try {
                        if (b4.f۲۵۶۴c == x3) {
                            b4.f۲۵۶۴c = null;
                        }
                        b4.u();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                p۰۹۰z2.V v4 = B0.f۲۵۶۰v;
                X.b(this.f۲۹۰۶k.f۲۵۸۲u);
                return Y1.n.f۶۷۷۲a;
            } catch (Throwable th3) {
                th = th3;
                nVar.a();
                b3 = this.f۲۹۰۶k;
                synchronized (b3.f۲۵۶۳b) {
                    try {
                        if (b3.f۲۵۶۴c == x3) {
                            b3.f۲۵۶۴c = null;
                        }
                        b3.u();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                p۰۹۰z2.V v5 = B0.f۲۵۶۰v;
                X.b(this.f۲۹۰۶k.f۲۵۸۲u);
                throw th;
            }
        }
        Y0.d.T(obj);
        p۰۷۸w2.X xK = AbstractC۰۸۸۳z.k(((InterfaceC۰۸۸۲y) this.f۲۹۰۵j).l());
        B0 b5 = this.f۲۹۰۶k;
        synchronized (b5.f۲۵۶۳b) {
            Throwable th5 = b5.f۲۵۶۵d;
            if (th5 != null) {
                throw th5;
            }
            if (((EnumC۰۲۱۷v0) b5.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            }
            if (b5.f۲۵۶۴c != null) {
                throw new IllegalStateException("Recomposer already running".toString());
            }
            b5.f۲۵۶۴c = xK;
            b5.u();
        }
        A2.y yVar = new A2.y(6, this.f۲۹۰۶k);
        C۰۱۷۲l r4 = R.n.f۶۳۱۹a;
        R.n.f(R.m.f۶۳۱۷k);
        synchronized (R.n.f۶۳۲۰b) {
            R.n.f۶۳۲۵g = Z1.n.r0(R.n.f۶۳۲۵g, yVar);
        }
        E1.n nVar2 = new E1.n(yVar);
        p۰۹۰z2.V v6 = B0.f۲۵۶۰v;
        X x4 = this.f۲۹۰۶k.f۲۵۸۲u;
        do {
            v3 = B0.f۲۵۶۰v;
            obj2 = (K.c) v3.getValue();
            bVar = (N.b) obj2;
            M.c cVar = bVar.f۴۵۸۶j;
            if (!cVar.containsKey(x4)) {
                boolean zIsEmpty = bVar.isEmpty();
                O.b bVar2 = O.b.f۴۷۰۷a;
                if (zIsEmpty) {
                    bVar = new N.b(x4, x4, cVar.a(x4, new N.a(bVar2, bVar2)));
                } else {
                    Object obj3 = bVar.f۴۵۸۵i;
                    Object obj4 = cVar.get(obj3);
                    p۰۴۵m2.j.c(obj4);
                    bVar = new N.b(bVar.f۴۵۸۴h, x4, cVar.a(obj3, new N.a(((N.a) obj4).f۴۵۸۱a, x4)).a(x4, new N.a(obj3, bVar2)));
                }
            }
            if (obj2 == bVar) {
                break;
            }
            B2.x xVar = AbstractC۰۰۰۲c.f۱۱۰b;
            if (obj2 == null) {
                obj2 = xVar;
            }
        } while (!v3.l(obj2, bVar));
        try {
            B0 b6 = this.f۲۹۰۶k;
            synchronized (b6.f۲۵۶۳b) {
                listX = b6.x();
            }
            int size = listX.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((C۰۲۱۶v) listX.get(i4)).r();
            }
            C۰۲۲۱x0 r3 = new C۰۲۲۱x0((A0) this.f۲۹۰۷l, this.f۲۹۰۸m, null);
            this.f۲۹۰۵j = xK;
            this.f۲۹۰۳h = nVar2;
            this.f۲۹۰۴i = 1;
            if (AbstractC۰۸۸۳z.e(r3, this) == aVar) {
                return aVar;
            }
            x3 = xK;
            nVar = nVar2;
            nVar.a();
            b4 = this.f۲۹۰۶k;
            synchronized (b4.f۲۵۶۳b) {
                if (b4.f۲۵۶۴c == x3) {
                    b4.f۲۵۶۴c = null;
                }
                b4.u();
                p۰۹۰z2.V v7 = B0.f۲۵۶۰v;
                X.b(this.f۲۹۰۶k.f۲۵۸۲u);
                return Y1.n.f۶۷۷۲a;
            }
        } catch (Throwable th6) {
            x3 = xK;
            th = th6;
            nVar = nVar2;
            nVar.a();
            b3 = this.f۲۹۰۶k;
            synchronized (b3.f۲۵۶۳b) {
                if (b3.f۲۵۶۴c == x3) {
                    b3.f۲۵۶۴c = null;
                }
                b3.u();
                p۰۹۰z2.V v8 = B0.f۲۵۶۰v;
                X.b(this.f۲۹۰۶k.f۲۵۸۲u);
                throw th;
            }
        }
    }
}
