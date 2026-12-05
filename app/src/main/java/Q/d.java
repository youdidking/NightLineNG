package Q;

import Z1.D;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f۶۱۴۲j = new d(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f۶۱۴۳k = new d(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۴۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i3, int i4) {
        super(i3);
        this.f۶۱۴۴i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۶۱۴۴i) {
            case 0:
                h hVar = (h) obj2;
                LinkedHashMap linkedHashMapW = D.W(hVar.f۶۱۵۶a);
                for (f fVar : hVar.f۶۱۵۷b.values()) {
                    if (fVar.f۶۱۴۹b) {
                        Map mapE = fVar.f۶۱۵۰c.e();
                        boolean zIsEmpty = mapE.isEmpty();
                        Object obj3 = fVar.f۶۱۴۸a;
                        if (zIsEmpty) {
                            linkedHashMapW.remove(obj3);
                        } else {
                            linkedHashMapW.put(obj3, mapE);
                        }
                    }
                }
                if (linkedHashMapW.isEmpty()) {
                    return null;
                }
                return linkedHashMapW;
            default:
                return obj2;
        }
    }
}
