package p۰۶۶t1;

import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.r;
import java.util.List;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class l implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۴۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f۱۱۴۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f۱۱۴۷۵j;

    public l(R.r rVar, h hVar, boolean z3) {
        this.f۱۱۴۷۳h = z3;
        this.f۱۱۴۷۴i = rVar;
        this.f۱۱۴۷۵j = hVar;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        boolean z3 = this.f۱۱۴۷۳h;
        h hVar = this.f۱۱۴۷۵j;
        List list = this.f۱۱۴۷۴i;
        if (z3 && !list.contains(hVar)) {
            list.add(hVar);
        }
        if (r4 == EnumC۰۵۰۱n.ON_START && !list.contains(hVar)) {
            list.add(hVar);
        }
        if (r4 == EnumC۰۵۰۱n.ON_STOP) {
            list.remove(hVar);
        }
    }
}
