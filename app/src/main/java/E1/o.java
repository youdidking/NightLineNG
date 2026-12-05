package E1;

import I1.C۰۲۶۵e0;
import I1.N;
import I1.O;
import I1.T;
import I1.U;
import android.content.Context;
import android.content.Intent;
import com.youdidking.nightlineng.MainActivity;
import com.youdidking.nightlineng.engine.mihomo.ClashEngine;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۵۸i;

    public /* synthetic */ o(int i3, Object obj) {
        this.f۱۸۵۷h = i3;
        this.f۱۸۵۸i = obj;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws Exception {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj2 = this.f۱۸۵۸i;
        switch (this.f۱۸۵۷h) {
            case 0:
                Intent intent = (Intent) obj;
                Set set = MainActivity.f۷۹۲۱H;
                p۰۴۵m2.j.f(intent, "intent");
                ((MainActivity) obj2).f۷۹۲۲F.r(intent);
                return nVar;
            case 1:
                return (H1.o) obj2;
            case 2:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "line");
                Context context = (Context) obj2;
                Intent intentPutExtra = new Intent("com.youdidking.nightlineng.bridge.LOG").setPackage(context.getPackageName()).putExtra("line", str);
                p۰۴۵m2.j.e(intentPutExtra, "putExtra(...)");
                context.sendBroadcast(intentPutExtra);
                ExecutorService executorService = O.f۳۵۵۲a;
                O.f۳۵۵۲a.execute(new N(context.getApplicationContext(), 0, str));
                return nVar;
            case 3:
                String str2 = (String) obj;
                p۰۴۵m2.j.f(str2, "it");
                return str2 + "=" + ((File) obj2).getAbsolutePath();
            case 4:
                C۰۲۶۵e0 r3 = (C۰۲۶۵e0) obj;
                p۰۴۵m2.j.f(r3, "it");
                return C۰۲۶۵e0.a(r3, null, (U) obj2, 0, null, null, false, 0, 0, 0, 509);
            case 5:
                C۰۲۶۵e0 r4 = (C۰۲۶۵e0) obj;
                p۰۴۵m2.j.f(r4, "it");
                return C۰۲۶۵e0.a(r4, null, null, 0, null, (T) obj2, false, 0, 0, 0, 495);
            default:
                return ClashEngine.installEventListener$lambda$21$lambda$20((ClashEngine) obj2, (String) obj);
        }
    }
}
