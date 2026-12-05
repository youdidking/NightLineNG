package p۰۵۴p;

import O1.A1;
import O1.B1;
import O1.C1;
import O1.D1;
import Y1.n;
import c2.d;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۱۵e2.h;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.i;
import p۰۴۳m0.p;
import p۰۴۳m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class C extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۶۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۹۶۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۴۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۴۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(A1 a1, B1 b3, C1 c3, D1 d3, d dVar) {
        super(dVar);
        this.f۹۶۴۶k = a1;
        this.f۹۶۴۷l = b3;
        this.f۹۶۴۸m = c3;
        this.f۹۶۴۹n = d3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C c3 = new C((A1) this.f۹۶۴۶k, (B1) this.f۹۶۴۷l, (C1) this.f۹۶۴۸m, (D1) this.f۹۶۴۹n, dVar);
        c3.f۹۶۴۵j = obj;
        return c3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0028, B:27:0x0056, B:29:0x005a, B:18:0x0030, B:24:0x0047, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0028, B:27:0x0056, B:29:0x005a, B:18:0x0030, B:24:0x0047, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0028, B:27:0x0056, B:29:0x005a, B:18:0x0030, B:24:0x0047, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0028, B:27:0x0056, B:29:0x005a, B:18:0x0030, B:24:0x0047, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0028, B:27:0x0056, B:29:0x005a, B:18:0x0030, B:24:0x0047, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 A[SYNTHETIC] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        A a3;
        r rVar;
        A a4;
        List list;
        int size;
        int i3;
        r rVar2;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = this.f۹۶۴۴i;
        a aVar2 = this.f۹۶۴۸m;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    a3 = (A) this.f۹۶۴۵j;
                    Y0.d.T(obj);
                } else {
                    if (i4 == 2) {
                        a3 = (A) this.f۹۶۴۵j;
                        Y0.d.T(obj);
                        rVar = (r) obj;
                        if (rVar != null) {
                            this.f۹۶۴۶k.i(new Z.c(rVar.f۹۲۵۳c));
                            long j3 = rVar.f۹۲۵۱a;
                            B b3 = new B((D1) this.f۹۶۴۹n, 0);
                            this.f۹۶۴۵j = a3;
                            this.f۹۶۴۴i = 3;
                            obj = E.c(a3, j3, b3, this);
                            if (obj == aVar) {
                                return aVar;
                            }
                            a4 = a3;
                        }
                        return n.f۶۷۷۲a;
                    }
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    a4 = (A) this.f۹۶۴۵j;
                    Y0.d.T(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    list = a4.f۹۲۰۲l.f۹۲۱۳z.f۹۲۳۵a;
                    size = list.size();
                    for (i3 = 0; i3 < size; i3++) {
                        rVar2 = (r) list.get(i3);
                        if (p.b(rVar2)) {
                            rVar2.a();
                        }
                    }
                    this.f۹۶۴۷l.invoke();
                } else {
                    aVar2.invoke();
                }
                return n.f۶۷۷۲a;
            }
            Y0.d.T(obj);
            a3 = (A) this.f۹۶۴۵j;
            this.f۹۶۴۵j = a3;
            this.f۹۶۴۴i = 1;
            obj = Z0.b(a3, (3 & 1) != 0, i.f۹۲۳۹i, this);
            if (obj == aVar) {
                return aVar;
            }
            long j4 = ((r) obj).f۹۲۵۱a;
            this.f۹۶۴۵j = a3;
            this.f۹۶۴۴i = 2;
            obj = E.b(j4, this, a3);
            if (obj == aVar) {
                return aVar;
            }
            rVar = (r) obj;
            if (rVar != null) {
                this.f۹۶۴۶k.i(new Z.c(rVar.f۹۲۵۳c));
                long j5 = rVar.f۹۲۵۱a;
                B b4 = new B((D1) this.f۹۶۴۹n, 0);
                this.f۹۶۴۵j = a3;
                this.f۹۶۴۴i = 3;
                obj = E.c(a3, j5, b4, this);
                if (obj == aVar) {
                    return aVar;
                }
                a4 = a3;
                if (((Boolean) obj).booleanValue()) {
                    list = a4.f۹۲۰۲l.f۹۲۱۳z.f۹۲۳۵a;
                    size = list.size();
                    while (i3 < size) {
                        rVar2 = (r) list.get(i3);
                        if (p.b(rVar2)) {
                            rVar2.a();
                        }
                    }
                    this.f۹۶۴۷l.invoke();
                } else {
                    aVar2.invoke();
                }
            }
            return n.f۶۷۷۲a;
        } catch (CancellationException e3) {
            aVar2.invoke();
            throw e3;
        }
    }
}
