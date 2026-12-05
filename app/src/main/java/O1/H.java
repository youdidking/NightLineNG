package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f۴۸۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۹۴j;

    public /* synthetic */ H(p۰۰۲a2.b bVar, InterfaceC۰۱۸۲d0 r3, int i3) {
        this.f۴۸۹۲h = i3;
        this.f۴۸۹۳i = bVar;
        this.f۴۸۹۴j = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        String str;
        String str2;
        switch (this.f۴۸۹۲h) {
            case 0:
                Y1.g gVar = (Y1.g) Z1.n.g0(((Integer) obj).intValue(), this.f۴۸۹۳i);
                if (gVar == null || (str = (String) gVar.f۶۷۶۱h) == null) {
                    str = "";
                }
                this.f۴۸۹۴j.setValue(str);
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                InterfaceC۰۱۸۲d0 r3 = this.f۴۸۹۴j;
                J1.p pVar = (J1.p) r3.getValue();
                Y1.g gVar2 = (Y1.g) Z1.n.g0(iIntValue, this.f۴۸۹۳i);
                if (gVar2 == null || (str2 = (String) gVar2.f۶۷۶۱h) == null) {
                    str2 = "";
                }
                r3.setValue(J1.p.a(pVar, null, null, null, null, false, null, null, false, null, null, null, str2, null, 6143));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
