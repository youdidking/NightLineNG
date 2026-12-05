package M1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import I1.H;
import O1.AbstractC۰۳۵۷f1;
import O1.C۰۳۶۳h;
import O1.Q2;
import O1.S2;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۵۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۵۳۴j;

    public /* synthetic */ k(Object obj, int i3, Object obj2) {
        this.f۴۵۳۲h = i3;
        this.f۴۵۳۳i = obj;
        this.f۴۵۳۴j = obj2;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj = this.f۴۵۳۳i;
        Object obj2 = this.f۴۵۳۴j;
        switch (this.f۴۵۳۲h) {
            case 0:
                s.c((z) obj2, ((t) obj).f۴۵۵۳a);
                break;
            case 1:
                ((p۰۴۱l2.c) obj).i((K1.f) obj2);
                break;
            case 2:
                InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) obj2;
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, false, null, null, null, null, p۰۵۳o2.a.E((J1.p) r5.getValue(), (J1.n) obj), 4095));
                break;
            case 3:
                p۰۰۰a.a.K(new C۰۳۶۳h((String) obj, 3));
                ((InterfaceC۰۱۸۲d0) obj2).setValue(Boolean.FALSE);
                break;
            case 4:
                List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
                AbstractC۰۳۵۷f1.c((Context) obj2, ((Number) ((InterfaceC۰۱۸۲d0) obj).getValue()).intValue() == 1 ? "https://dash.cloudflare.com/?to=/:account/api-tokens/create&name=NightLine%20Pages%20Installer&accountId=*&zoneId=all&nameReadOnly=false&scopes=%5B%5D&accountPermissionGroups=%5B%7B%22key%22%3A%22pages%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22workers_kv_storage%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22account_settings%22%2C%22type%22%3A%22read%22%7D%5D&zonePermissionGroups=%5B%5D&userPermissionGroups=%5B%5D&ttl=%7B%22unit%22%3A%22days%22%2C%22count%22%3A7%7D" : "https://dash.cloudflare.com/?to=/:account/api-tokens/create&name=NightLine%20Installer&accountId=*&zoneId=all&nameReadOnly=false&scopes=%5B%5D&accountPermissionGroups=%5B%7B%22key%22%3A%22workers_scripts%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22workers_kv_storage%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22account_settings%22%2C%22type%22%3A%22read%22%7D%5D&zonePermissionGroups=%5B%5D&userPermissionGroups=%5B%5D&ttl=%7B%22unit%22%3A%22days%22%2C%22count%22%3A7%7D");
                break;
            case 5:
                AbstractC۰۳۵۷f1.c((Context) obj2, ((L1.e) obj).f۴۴۱۸b);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۳۶k0.c.t((C۰۲۹۰m1) obj);
                ((InterfaceC۰۱۸۲d0) obj2).setValue(null);
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                List list2 = S2.f۵۱۸۵a;
                ((InterfaceC۰۱۸۲d0) obj).setValue("");
                ((InterfaceC۰۱۸۲d0) obj2).setValue(Boolean.TRUE);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                Context context = (Context) obj;
                H h3 = (H) obj2;
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", h3.f۳۴۸۵b);
                    context.startActivity(Intent.createChooser(intent, null));
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
                break;
            default:
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj, null, 0, new Q2((Context) obj2, null), 3);
                break;
        }
        return nVar;
        return nVar;
    }
}
