package p۰۲۲g1;

import Y1.n;
import c2.d;
import c2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e0 f۸۳۹۷h = new e0();

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object a(List list, C۰۵۷۲l r7, d dVar) throws Throwable {
        C۰۵۶۵e r3;
        List list2;
        u uVar;
        Iterator it;
        Throwable th;
        c cVar;
        if (dVar instanceof C۰۵۶۵e) {
            r3 = (C۰۵۶۵e) dVar;
            int i3 = r3.f۸۳۹۶k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۸۳۹۶k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۶۵e(dVar);
            }
        } else {
            r3 = new C۰۵۶۵e(dVar);
        }
        Object obj = r3.f۸۳۹۵j;
        Object obj2 = a.f۸۰۵۰h;
        int i4 = r3.f۸۳۹۶k;
        if (i4 != 0) {
            if (i4 == 1) {
                list2 = (List) r3.f۸۳۹۳h;
                Y0.d.T(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = r3.f۸۳۹۴i;
                uVar = (u) r3.f۸۳۹۳h;
                try {
                    Y0.d.T(obj);
                } catch (Throwable th2) {
                    Object obj3 = uVar.f۹۳۱۲h;
                    if (obj3 == null) {
                        uVar.f۹۳۱۲h = th2;
                    } else {
                        X.d.k((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                cVar = (c) it.next();
                r3.f۸۳۹۳h = uVar;
                r3.f۸۳۹۴i = it;
                r3.f۸۳۹۶k = 2;
                if (cVar.i(r3) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) uVar.f۹۳۱۲h;
            if (th == null) {
                return n.f۶۷۷۲a;
            }
            throw th;
        }
        Y0.d.T(obj);
        ArrayList arrayList = new ArrayList();
        C۰۵۶۷g r4 = new C۰۵۶۷g(list, arrayList, null);
        r3.f۸۳۹۳h = arrayList;
        r3.f۸۳۹۶k = 1;
        if (r7.a(r4, r3) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        uVar = new u();
        it = list2.iterator();
        while (it.hasNext()) {
            cVar = (c) it.next();
            r3.f۸۳۹۳h = uVar;
            r3.f۸۳۹۴i = it;
            r3.f۸۳۹۶k = 2;
            if (cVar.i(r3) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) uVar.f۹۳۱۲h;
        if (th == null) {
            return n.f۶۷۷۲a;
        }
        throw th;
    }
}
