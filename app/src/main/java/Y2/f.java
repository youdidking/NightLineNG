package Y2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۶۷۸۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۶۷۸۱d;

    public f(String str, ArrayList arrayList, L2.a aVar, L2.a aVar2) {
        super(aVar, aVar2);
        this.f۶۷۸۰c = str;
        if (arrayList == null || arrayList.size() == 2) {
            this.f۶۷۸۱d = arrayList;
        } else {
            throw new L2.b("Two strings must be provided instead of " + arrayList.size());
        }
    }

    @Override // Y2.k
    public final int a() {
        return 7;
    }
}
