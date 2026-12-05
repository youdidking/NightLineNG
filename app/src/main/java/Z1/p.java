package Z1;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends o {
    public static int W(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
