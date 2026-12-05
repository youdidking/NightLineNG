package O1;

import H.InterfaceC۰۱۸۲d0;
import io.nekohasekai.libbox.Libbox;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۲۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۲۱i;

    public /* synthetic */ N0(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۵۰۲۰h = i3;
        this.f۵۰۲۱i = r3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۱۸۲d0 r3 = this.f۵۰۲۱i;
        switch (this.f۵۰۲۰h) {
            case 0:
                r3.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                break;
            case 1:
                r3.setValue(Boolean.FALSE);
                break;
            case 2:
                List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
                r3.setValue(Boolean.FALSE);
                break;
            case 3:
                List list2 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r3.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                break;
            case 4:
                r3.setValue(Boolean.TRUE);
                break;
            case 5:
                r3.setValue(Boolean.FALSE);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۳۶k0.c.q(r3, true);
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۳۶k0.c.q(r3, true);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                p۰۳۶k0.c.q(r3, false);
                break;
            case 9:
                r3.setValue(Boolean.FALSE);
                break;
            case 10:
                r3.setValue(null);
                break;
            case 11:
                p۰۳۶k0.c.q(r3, true);
                break;
            case 12:
                r3.setValue(Boolean.FALSE);
                break;
            case 13:
                r3.setValue(null);
                break;
            case 14:
                r3.setValue(Boolean.FALSE);
                break;
            case 15:
                r3.setValue(Boolean.TRUE);
                break;
            case 16:
                r3.setValue(Boolean.FALSE);
                break;
            case 17:
                r3.setValue(Boolean.FALSE);
                break;
            case 18:
                r3.setValue(null);
                break;
            case 19:
                r3.setValue(Boolean.FALSE);
                break;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                r3.setValue(null);
                break;
            case 21:
                r3.setValue(Boolean.FALSE);
                break;
            case 22:
                r3.setValue(Boolean.FALSE);
                break;
            case 23:
                List list3 = S2.f۵۱۸۵a;
                r3.setValue(Boolean.FALSE);
                break;
            case 24:
                List list4 = S2.f۵۱۸۵a;
                r3.setValue(Boolean.TRUE);
                break;
            default:
                List list5 = S2.f۵۱۸۵a;
                r3.setValue(Boolean.FALSE);
                break;
        }
        return nVar;
    }
}
