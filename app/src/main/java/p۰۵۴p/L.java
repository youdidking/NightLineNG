package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.u;
import p۰۸۶y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class L extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u f۹۷۱۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۷۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۱۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f۹۷۱۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N f۹۷۱۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(u uVar, N n3, d dVar) {
        super(2, dVar);
        this.f۹۷۱۵k = uVar;
        this.f۹۷۱۶l = n3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        L l3 = new L(this.f۹۷۱۵k, this.f۹۷۱۶l, dVar);
        l3.f۹۷۱۴j = obj;
        return l3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((L) create((c) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c cVar;
        u uVar;
        Object obj2;
        AbstractC۰۷۰۶v r5;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۱۳i;
        if (i3 == 0) {
            Y0.d.T(obj);
            cVar = (c) this.f۹۷۱۴j;
            uVar = this.f۹۷۱۵k;
            obj2 = uVar.f۹۳۱۲h;
            if (!(obj2 instanceof C۰۷۰۴u) || (obj2 instanceof r)) {
                return n.f۶۷۷۲a;
            }
            r5 = null;
            C۰۷۰۰s r7 = obj2 instanceof C۰۷۰۰s ? (C۰۷۰۰s) obj2 : null;
            if (r7 != null) {
                cVar.i(r7);
            }
            f fVar = this.f۹۷۱۶l.f۹۷۲۸A;
            if (fVar != null) {
                this.f۹۷۱۴j = cVar;
                this.f۹۷۱۲h = uVar;
                this.f۹۷۱۳i = 1;
                obj = fVar.o(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            uVar.f۹۳۱۲h = r5;
            uVar = this.f۹۷۱۵k;
            obj2 = uVar.f۹۳۱۲h;
            if (obj2 instanceof C۰۷۰۴u) {
            }
            return n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uVar = this.f۹۷۱۲h;
        cVar = (c) this.f۹۷۱۴j;
        Y0.d.T(obj);
        r5 = (AbstractC۰۷۰۶v) obj;
        uVar.f۹۳۱۲h = r5;
        uVar = this.f۹۷۱۵k;
        obj2 = uVar.f۹۳۱۲h;
        if (obj2 instanceof C۰۷۰۴u) {
        }
        return n.f۶۷۷۲a;
    }
}
