package p۰۲۲g1;

import E2.a;
import H2.e;
import Y1.n;
import c2.d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۵m2.q;
import p۰۴۵m2.u;

/* JADX INFO: renamed from: g1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۳m extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۸۴۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Serializable f۸۴۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۸۴۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۸۴۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Iterator f۸۴۲۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۸۴۲۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۸۴۳۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۳۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f۸۴۳۲p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۷۳m(P p3, e eVar, d dVar) {
        super(1, dVar);
        this.f۸۴۳۱o = p3;
        this.f۸۴۳۲p = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new C۰۵۷۳m(this.f۸۴۳۱o, this.f۸۴۳۲p, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۵۷۳m) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x009f->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVarA;
        q qVar;
        u uVar;
        u uVar2;
        Iterator it;
        a aVar;
        q qVar2;
        u uVar3;
        C۰۵۷۲l r9;
        E2.d dVar;
        u uVar4;
        q qVar3;
        p۰۴۱l2.e eVar;
        a aVar2;
        Object obj2;
        int iHashCode;
        Integer numA;
        int i3;
        p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = this.f۸۴۳۰n;
        e eVar2 = this.f۸۴۳۲p;
        P p3 = this.f۸۴۳۱o;
        if (i4 != 0) {
            if (i4 == 1) {
                uVar = (u) this.f۸۴۲۷k;
                uVar2 = (u) this.f۸۴۲۶j;
                qVar = (q) this.f۸۴۲۵i;
                aVarA = (a) this.f۸۴۲۴h;
                Y0.d.T(obj);
            } else if (i4 == 2) {
                it = this.f۸۴۲۸l;
                r9 = (C۰۵۷۲l) this.f۸۴۲۷k;
                uVar3 = (u) this.f۸۴۲۶j;
                qVar2 = (q) this.f۸۴۲۵i;
                aVar = (a) this.f۸۴۲۴h;
                Y0.d.T(obj);
                while (it.hasNext()) {
                    eVar = (p۰۴۱l2.e) it.next();
                    this.f۸۴۲۴h = aVar;
                    this.f۸۴۲۵i = qVar2;
                    this.f۸۴۲۶j = uVar3;
                    this.f۸۴۲۷k = r9;
                    this.f۸۴۲۸l = it;
                    this.f۸۴۳۰n = 2;
                    if (eVar.invoke(r9, this) == aVar3) {
                        return aVar3;
                    }
                }
                uVar2 = uVar3;
                qVar = qVar2;
                aVarA = aVar;
                eVar2.f۳۳۳۶k = null;
                this.f۸۴۲۴h = qVar;
                this.f۸۴۲۵i = uVar2;
                this.f۸۴۲۶j = aVarA;
                this.f۸۴۲۷k = null;
                this.f۸۴۲۸l = null;
                this.f۸۴۳۰n = 3;
                dVar = (E2.d) aVarA;
                if (dVar.c(this, null) == aVar3) {
                    return aVar3;
                }
                uVar4 = uVar2;
                qVar3 = qVar;
                aVar2 = dVar;
                qVar3.f۹۳۰۸h = true;
                ((E2.d) aVar2).e(null);
                obj2 = uVar4.f۹۳۱۲h;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                Z zF = p3.f();
                this.f۸۴۲۴h = obj2;
                this.f۸۴۲۵i = null;
                this.f۸۴۲۶j = null;
                this.f۸۴۲۹m = iHashCode;
                this.f۸۴۳۰n = 4;
                numA = zF.a();
                if (numA == aVar3) {
                    return aVar3;
                }
                i3 = iHashCode;
                obj = numA;
            } else if (i4 == 3) {
                a aVar4 = (a) this.f۸۴۲۶j;
                uVar4 = (u) this.f۸۴۲۵i;
                qVar3 = (q) this.f۸۴۲۴h;
                Y0.d.T(obj);
                aVar2 = aVar4;
                try {
                    qVar3.f۹۳۰۸h = true;
                    ((E2.d) aVar2).e(null);
                    obj2 = uVar4.f۹۳۱۲h;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    Z zF2 = p3.f();
                    this.f۸۴۲۴h = obj2;
                    this.f۸۴۲۵i = null;
                    this.f۸۴۲۶j = null;
                    this.f۸۴۲۹m = iHashCode;
                    this.f۸۴۳۰n = 4;
                    numA = zF2.a();
                    if (numA == aVar3) {
                        return aVar3;
                    }
                    i3 = iHashCode;
                    obj = numA;
                } catch (Throwable th) {
                    ((E2.d) aVar2).e(null);
                    throw th;
                }
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.f۸۴۲۹m;
                obj2 = this.f۸۴۲۴h;
                Y0.d.T(obj);
            }
            return new C۰۵۶۳c(i3, ((Number) obj).intValue(), obj2);
        }
        Y0.d.T(obj);
        aVarA = E2.e.a();
        qVar = new q();
        uVar = new u();
        this.f۸۴۲۴h = aVarA;
        this.f۸۴۲۵i = qVar;
        this.f۸۴۲۶j = uVar;
        this.f۸۴۲۷k = uVar;
        this.f۸۴۳۰n = 1;
        obj = P.e(p3, true, this);
        if (obj == aVar3) {
            return aVar3;
        }
        uVar2 = uVar;
        uVar.f۹۳۱۲h = ((C۰۵۶۳c) obj).f۸۳۸۵b;
        C۰۵۷۲l r14 = new C۰۵۷۲l(aVarA, qVar, uVar2, p3);
        List list = (List) eVar2.f۳۳۳۶k;
        if (list != null) {
            it = list.iterator();
            aVar = aVarA;
            qVar2 = qVar;
            uVar3 = uVar2;
            r9 = r14;
            while (it.hasNext()) {
                eVar = (p۰۴۱l2.e) it.next();
                this.f۸۴۲۴h = aVar;
                this.f۸۴۲۵i = qVar2;
                this.f۸۴۲۶j = uVar3;
                this.f۸۴۲۷k = r9;
                this.f۸۴۲۸l = it;
                this.f۸۴۳۰n = 2;
                if (eVar.invoke(r9, this) == aVar3) {
                    return aVar3;
                }
            }
            uVar2 = uVar3;
            qVar = qVar2;
            aVarA = aVar;
        }
        eVar2.f۳۳۳۶k = null;
        this.f۸۴۲۴h = qVar;
        this.f۸۴۲۵i = uVar2;
        this.f۸۴۲۶j = aVarA;
        this.f۸۴۲۷k = null;
        this.f۸۴۲۸l = null;
        this.f۸۴۳۰n = 3;
        dVar = (E2.d) aVarA;
        if (dVar.c(this, null) == aVar3) {
            return aVar3;
        }
        uVar4 = uVar2;
        qVar3 = qVar;
        aVar2 = dVar;
        qVar3.f۹۳۰۸h = true;
        ((E2.d) aVar2).e(null);
        obj2 = uVar4.f۹۳۱۲h;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        Z zF3 = p3.f();
        this.f۸۴۲۴h = obj2;
        this.f۸۴۲۵i = null;
        this.f۸۴۲۶j = null;
        this.f۸۴۲۹m = iHashCode;
        this.f۸۴۳۰n = 4;
        numA = zF3.a();
        if (numA == aVar3) {
            return aVar3;
        }
        i3 = iHashCode;
        obj = numA;
        return new C۰۵۶۳c(i3, ((Number) obj).intValue(), obj2);
    }
}
