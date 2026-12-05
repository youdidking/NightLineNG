package O1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۴۰۰q0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۸۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۰۸i;

    public /* synthetic */ C۰۴۰۰q0(Context context, int i3) {
        this.f۵۸۰۷h = i3;
        this.f۵۸۰۸i = context;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Object objS;
        switch (this.f۵۸۰۷h) {
            case 0:
                try {
                    this.f۵۸۰۸i.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://github.com/youdidking/NightLineNG/releases")));
                    break;
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                M1.e.f۴۵۱۶a.d(this.f۵۸۰۸i);
                return Y1.n.f۶۷۷۲a;
            case 2:
                AbstractC۰۳۵۷f1.c(this.f۵۸۰۸i, "https://github.com/youdidking/NightLine");
                return Y1.n.f۶۷۷۲a;
            case 3:
                M1.e.f۴۵۱۶a.d(this.f۵۸۰۸i);
                return Y1.n.f۶۷۷۲a;
            default:
                Context context = this.f۵۸۰۸i;
                Y1.n nVar = Y1.n.f۶۷۷۲a;
                try {
                    context.startActivity(new Intent("android.settings.VPN_SETTINGS"));
                    objS = nVar;
                } catch (Throwable th2) {
                    objS = Y0.d.s(th2);
                }
                if (Y1.j.a(objS) != null) {
                    try {
                        context.startActivity(new Intent("android.settings.SETTINGS"));
                    } catch (Throwable th3) {
                        Y0.d.s(th3);
                    }
                    break;
                }
                return nVar;
        }
    }

    public /* synthetic */ C۰۴۰۰q0(C۰۷۶۱v r3, Context context, int i3) {
        this.f۵۸۰۷h = i3;
        this.f۵۸۰۸i = context;
    }
}
