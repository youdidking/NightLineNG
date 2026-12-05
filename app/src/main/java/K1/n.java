package K1;

import androidx.room.u;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = o.f۴۳۴۵b;
        Integer num = (Integer) linkedHashMap.get(((f) obj).f۴۲۷۰a);
        int iIntValue = u.MAX_BIND_PARAMETER_CNT;
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 999);
        Integer num2 = (Integer) linkedHashMap.get(((f) obj2).f۴۲۷۰a);
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        return X.k.v(numValueOf, Integer.valueOf(iIntValue));
    }
}
