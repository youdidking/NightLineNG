package p۰۲۲g1;

import E2.a;
import c2.d;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.q;
import p۰۴۵m2.u;

/* JADX INFO: renamed from: g1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۲l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f۸۴۲۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f۸۴۲۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f۸۴۲۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۲۳d;

    public C۰۵۷۲l(a aVar, q qVar, u uVar, P p3) {
        this.f۸۴۲۰a = aVar;
        this.f۸۴۲۱b = qVar;
        this.f۸۴۲۲c = uVar;
        this.f۸۴۲۳d = p3;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00ac, B:37:0x00b4), top: B:53:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C۰۵۶۷g r11, d dVar) throws Throwable {
        C۰۵۷۱k r3;
        q qVar;
        u uVar;
        P p3;
        a aVar;
        e eVar;
        a aVar2;
        a aVar3;
        P p4;
        Object obj;
        u uVar2;
        a aVar4;
        if (dVar instanceof C۰۵۷۱k) {
            r3 = (C۰۵۷۱k) dVar;
            int i3 = r3.f۸۴۱۹o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۸۴۱۹o = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۷۱k(this, dVar);
            }
        } else {
            r3 = new C۰۵۷۱k(this, dVar);
        }
        Object obj2 = r3.f۸۴۱۷m;
        p۰۱۱d2.a aVar5 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۸۴۱۹o;
        try {
            if (i4 == 0) {
                Y0.d.T(obj2);
                r3.f۸۴۱۲h = r11;
                a aVar6 = this.f۸۴۲۰a;
                r3.f۸۴۱۳i = aVar6;
                qVar = this.f۸۴۲۱b;
                r3.f۸۴۱۴j = qVar;
                uVar = this.f۸۴۲۲c;
                r3.f۸۴۱۵k = uVar;
                p3 = this.f۸۴۲۳d;
                r3.f۸۴۱۶l = p3;
                r3.f۸۴۱۹o = 1;
                E2.d dVar2 = (E2.d) aVar6;
                Object objC = dVar2.c(r3, null);
                eVar = r11;
                aVar = dVar2;
                if (objC == aVar5) {
                    return aVar5;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = r3.f۸۴۱۴j;
                        uVar2 = (u) r3.f۸۴۱۳i;
                        aVar2 = (a) r3.f۸۴۱۲h;
                        try {
                            Y0.d.T(obj2);
                            aVar4 = aVar2;
                            uVar2.f۹۳۱۲h = obj;
                            uVar = uVar2;
                            aVar2 = aVar4;
                            Object obj3 = uVar.f۹۳۱۲h;
                            ((E2.d) aVar2).e(null);
                            return obj3;
                        } catch (Throwable th) {
                            th = th;
                            ((E2.d) aVar2).e(null);
                            throw th;
                        }
                    }
                    p4 = (P) r3.f۸۴۱۴j;
                    uVar = (u) r3.f۸۴۱۳i;
                    aVar3 = (a) r3.f۸۴۱۲h;
                    try {
                        Y0.d.T(obj2);
                        aVar3 = aVar3;
                        if (j.a(obj2, uVar.f۹۳۱۲h)) {
                            aVar2 = aVar3;
                        } else {
                            r3.f۸۴۱۲h = aVar3;
                            r3.f۸۴۱۳i = uVar;
                            r3.f۸۴۱۴j = obj2;
                            r3.f۸۴۱۹o = 3;
                            if (p4.i(obj2, false, r3) == aVar5) {
                                return aVar5;
                            }
                            obj = obj2;
                            uVar2 = uVar;
                            aVar4 = aVar3;
                            uVar2.f۹۳۱۲h = obj;
                            uVar = uVar2;
                            aVar2 = aVar4;
                        }
                        Object obj4 = uVar.f۹۳۱۲h;
                        ((E2.d) aVar2).e(null);
                        return obj4;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2 = aVar3;
                        ((E2.d) aVar2).e(null);
                        throw th;
                    }
                }
                P p5 = r3.f۸۴۱۶l;
                uVar = r3.f۸۴۱۵k;
                qVar = (q) r3.f۸۴۱۴j;
                a aVar7 = (a) r3.f۸۴۱۳i;
                e eVar2 = (e) r3.f۸۴۱۲h;
                Y0.d.T(obj2);
                aVar = aVar7;
                p3 = p5;
                eVar = eVar2;
            }
            if (!(true ^ qVar.f۹۳۰۸h)) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.".toString());
            }
            Object obj5 = uVar.f۹۳۱۲h;
            r3.f۸۴۱۲h = aVar;
            r3.f۸۴۱۳i = uVar;
            r3.f۸۴۱۴j = p3;
            r3.f۸۴۱۵k = null;
            r3.f۸۴۱۶l = null;
            r3.f۸۴۱۹o = 2;
            Object objInvoke = eVar.invoke(obj5, r3);
            if (objInvoke == aVar5) {
                return aVar5;
            }
            aVar3 = aVar;
            obj2 = objInvoke;
            p4 = p3;
            if (j.a(obj2, uVar.f۹۳۱۲h)) {
                r3.f۸۴۱۲h = aVar3;
                r3.f۸۴۱۳i = uVar;
                r3.f۸۴۱۴j = obj2;
                r3.f۸۴۱۹o = 3;
                if (p4.i(obj2, false, r3) == aVar5) {
                    return aVar5;
                }
                obj = obj2;
                uVar2 = uVar;
                aVar4 = aVar3;
                uVar2.f۹۳۱۲h = obj;
                uVar = uVar2;
                aVar2 = aVar4;
            } else {
                aVar2 = aVar3;
            }
            Object obj6 = uVar.f۹۳۱۲h;
            ((E2.d) aVar2).e(null);
            return obj6;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            ((E2.d) aVar2).e(null);
            throw th;
        }
    }
}
