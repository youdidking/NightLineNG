package p۰۲۲g1;

import F2.o;
import java.util.LinkedHashSet;
import p۰۲۹i1.e;
import p۰۲۹i1.f;
import p۰۲۹i1.i;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: g1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۴n extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۴۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۳۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۵۷۴n(P p3, int i3) {
        super(0);
        this.f۸۴۳۳i = i3;
        this.f۸۴۳۴j = p3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۸۴۳۳i) {
            case 0:
                return ((i) this.f۸۴۳۴j.f۸۳۵۴p.getValue()).f۸۵۳۳d;
            default:
                f fVar = (f) this.f۸۴۳۴j.f۸۳۴۶h;
                String strN = ((o) fVar.f۸۵۱۶d.getValue()).f۲۱۳۰h.n();
                synchronized (f.f۸۵۱۲f) {
                    LinkedHashSet linkedHashSet = f.f۸۵۱۱e;
                    if (!(!linkedHashSet.contains(strN))) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strN + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(strN);
                }
                return new i((F2.k) fVar.f۸۵۱۳a, (o) fVar.f۸۵۱۶d.getValue(), (Z) fVar.f۸۵۱۴b.invoke((o) fVar.f۸۵۱۶d.getValue(), fVar.f۸۵۱۳a), new e(fVar, 1));
        }
    }
}
