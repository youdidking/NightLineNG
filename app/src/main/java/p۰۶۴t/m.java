package p۰۶۴t;

import T.p;
import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p implements InterfaceC۰۷۸۱p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f۱۰۹۶۵u;

    @Override // T.p
    public final void A0() {
        this.f۱۰۹۶۵u.getClass();
    }

    @Override // T.p
    public final void B0() {
        this.f۱۰۹۶۵u.d();
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        ArrayList arrayList = this.f۱۰۹۶۵u.f۷۱۴۲h;
        if (arrayList.size() <= 0) {
            g3.a();
        } else {
            H.h(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && j.a(this.f۱۰۹۶۵u, ((m) obj).f۱۰۹۶۵u);
    }

    public final int hashCode() {
        return this.f۱۰۹۶۵u.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f۱۰۹۶۵u + ')';
    }
}
