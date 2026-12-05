package s1;

import androidx.lifecycle.O;
import androidx.lifecycle.U;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o extends O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f۱۰۸۱۵c = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۱۶b = new LinkedHashMap();

    @Override // androidx.lifecycle.O
    public final void c() {
        LinkedHashMap linkedHashMap = this.f۱۰۸۱۶b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((U) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it = this.f۱۰۸۱۶b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "sb.toString()");
        return string;
    }
}
