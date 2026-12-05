package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۴۹d1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۵۳۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۳۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ L1.f f۵۳۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۹۹l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۴۹d1(String str, L1.f fVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۵۳۹۶i = str;
        this.f۵۳۹۷j = fVar;
        this.f۵۳۹۸k = r3;
        this.f۵۳۹۹l = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۴۹d1 r6 = new C۰۳۴۹d1(this.f۵۳۹۶i, this.f۵۳۹۷j, this.f۵۳۹۸k, this.f۵۳۹۹l, dVar);
        r6.f۵۳۹۵h = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۴۹d1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [O1.c1] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        String str = this.f۵۳۹۶i;
        L1.f fVar = this.f۵۳۹۷j;
        final InterfaceC۰۱۸۲d0 r3 = this.f۵۳۹۸k;
        final InterfaceC۰۱۸۲d0 r4 = this.f۵۳۹۹l;
        try {
            objS = new p۰۸۷z.s(str, (C۰۳۴۵c1) new p۰۴۱l2.f() { // from class: O1.c1
                @Override // p۰۴۱l2.f
                public final Object f(Object obj2, Object obj3, Object obj4) {
                    EnumC۰۴۰۹s2 r5;
                    Map mapSingletonMap;
                    String str2 = (String) obj2;
                    String str3 = (String) obj3;
                    Integer num = (Integer) obj4;
                    num.intValue();
                    List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
                    InterfaceC۰۱۸۲d0 r6 = r3;
                    Map map = (Map) r6.getValue();
                    if (p۰۴۵m2.j.a(str3, "running")) {
                        r5 = EnumC۰۴۰۹s2.f۵۸۵۲i;
                    } else {
                        r5 = p۰۴۵m2.j.a(str3, "done") ? EnumC۰۴۰۹s2.f۵۸۵۳j : EnumC۰۴۰۹s2.f۵۸۵۴k;
                    }
                    p۰۴۵m2.j.f(map, "<this>");
                    if (map.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap(str2, r5);
                        p۰۴۵m2.j.e(mapSingletonMap, "singletonMap(...)");
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put(str2, r5);
                        mapSingletonMap = linkedHashMap;
                    }
                    r6.setValue(mapSingletonMap);
                    r4.setValue(num);
                    return Y1.n.f۶۷۷۲a;
                }
            }).C(fVar);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return new Y1.j(objS);
    }
}
