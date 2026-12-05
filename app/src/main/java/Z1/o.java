package Z1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends X.d {
    public static ArrayList Q(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new k(objArr, true));
    }

    public static int R(List list) {
        p۰۴۵m2.j.f(list, "<this>");
        return list.size() - 1;
    }

    public static List S(Object... objArr) {
        return objArr.length > 0 ? m.V(objArr) : w.f۶۸۷۷h;
    }

    public static ArrayList T(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new k(objArr, true));
    }

    public static final List U(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : X.d.F(list.get(0));
        }
        return w.f۶۸۷۷h;
    }

    public static void V() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
