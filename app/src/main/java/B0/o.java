package B0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f۴۹۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i3) {
        super(0);
        this.f۴۹۴i = i3;
        this.f۴۹۵j = pVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Object obj;
        s sVar;
        Object obj2;
        s sVar2;
        switch (this.f۴۹۴i) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f۴۹۵j.f۴۹۷b;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fC = ((r) obj3).f۵۰۹a.c();
                    int iR = Z1.o.R(arrayList);
                    int i3 = 1;
                    if (1 <= iR) {
                        while (true) {
                            Object obj4 = arrayList.get(i3);
                            float fC2 = ((r) obj4).f۵۰۹a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj3 = obj4;
                                fC = fC2;
                            }
                            if (i3 != iR) {
                                i3++;
                            }
                        }
                    }
                    obj = obj3;
                }
                r rVar = (r) obj;
                return Float.valueOf((rVar == null || (sVar = rVar.f۵۰۹a) == null) ? 0.0f : sVar.c());
            default:
                ArrayList arrayList2 = (ArrayList) this.f۴۹۵j.f۴۹۷b;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((r) obj5).f۵۰۹a.a();
                    int iR2 = Z1.o.R(arrayList2);
                    int i4 = 1;
                    if (1 <= iR2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i4);
                            float fA2 = ((r) obj6).f۵۰۹a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i4 != iR2) {
                                i4++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                r rVar2 = (r) obj2;
                return Float.valueOf((rVar2 == null || (sVar2 = rVar2.f۵۰۹a) == null) ? 0.0f : sVar2.a());
        }
    }
}
