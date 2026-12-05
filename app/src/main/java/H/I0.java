package H;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class I0 implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H0 f۲۶۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۲۶۳۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۲۶۳۵j;

    public I0(H0 h1, int i3, int i4) {
        this.f۲۶۳۳h = h1;
        this.f۲۶۳۴i = i3;
        this.f۲۶۳۵j = i4;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i3;
        ArrayList arrayList;
        int iU;
        H0 h1 = this.f۲۶۳۳h;
        if (h1.f۲۶۲۷n != this.f۲۶۳۵j) {
            throw new ConcurrentModificationException();
        }
        HashMap map = h1.f۲۶۲۹p;
        C۰۱۷۹c r3 = null;
        int i4 = this.f۲۶۳۴i;
        if (map != null) {
            if (!(!h1.f۲۶۲۶m)) {
                C۰۱۸۱d.y("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i4 >= 0 && i4 < (i3 = h1.f۲۶۲۲i) && (iU = C۰۱۸۱d.U((arrayList = h1.f۲۶۲۸o), i4, i3)) >= 0) {
                r3 = (C۰۱۷۹c) arrayList.get(iU);
            }
            if (r3 != null) {
            }
        }
        return new N(h1, i4 + 1, C۰۱۸۱d.j(h1.f۲۶۲۱h, i4) + i4);
    }
}
