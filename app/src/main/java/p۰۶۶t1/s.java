package p۰۶۶t1;

import H.C۰۱۹۸l0;
import H.Y0;
import Y1.n;
import c2.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.g0;
import p۰۴۵m2.j;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class s extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f۱۱۴۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f۱۱۴۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۱۴۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f۱۱۴۹۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(g0 g0Var, Map map, Y0 y3, i iVar, d dVar) {
        super(2, dVar);
        this.f۱۱۴۸۷h = g0Var;
        this.f۱۱۴۸۸i = map;
        this.f۱۱۴۸۹j = y3;
        this.f۱۱۴۹۰k = iVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new s(this.f۱۱۴۸۷h, this.f۱۱۴۸۸i, this.f۱۱۴۸۹j, this.f۱۱۴۹۰k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s sVar = (s) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        sVar.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        g0 g0Var = this.f۱۱۴۸۷h;
        Object objC = g0Var.c();
        C۰۱۹۸l0 r7 = g0Var.f۹۱۱۵d;
        if (j.a(objC, r7.getValue())) {
            Iterator it = ((List) this.f۱۱۴۸۹j.getValue()).iterator();
            while (it.hasNext()) {
                this.f۱۱۴۹۰k.b().b((h) it.next());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = this.f۱۱۴۸۸i;
            for (Map.Entry entry : map.entrySet()) {
                if (!j.a(entry.getKey(), ((h) r7.getValue()).f۱۰۷۹۰m)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                map.remove(((Map.Entry) it2.next()).getKey());
            }
        }
        return n.f۶۷۷۲a;
    }
}
