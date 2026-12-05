package E1;

import I1.E;
import I1.L;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.VpnService;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۸۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۱۸۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f۱۸۴۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, BroadcastReceiver.PendingResult pendingResult, c2.d dVar) {
        super(2, dVar);
        this.f۱۸۴۱j = context;
        this.f۱۸۴۲k = pendingResult;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new b(this.f۱۸۴۱j, this.f۱۸۴۲k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:20:0x0041, B:13:0x0020, B:17:0x0034, B:21:0x0043, B:24:0x0057, B:26:0x005d, B:27:0x0067), top: B:32:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005d A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:20:0x0041, B:13:0x0020, B:17:0x0034, B:21:0x0043, B:24:0x0057, B:26:0x005d, B:27:0x0067), top: B:32:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:20:0x0041, B:13:0x0020, B:17:0x0034, B:21:0x0043, B:24:0x0057, B:26:0x005d, B:27:0x0067), top: B:32:0x000e }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003e -> B:20:0x0041). Please report as a decompilation issue!!! */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i3;
        M1.e eVar;
        Context applicationContext;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = this.f۱۸۴۰i;
        BroadcastReceiver.PendingResult pendingResult = this.f۱۸۴۲k;
        if (i4 == 0) {
            Y0.d.T(obj);
            i3 = 0;
            p۰۴۱l2.c cVar = E.f۳۴۳۵a;
            if (((List) E.f۳۴۳۷c.getValue()).isEmpty() || i3 >= 20) {
                eVar = M1.e.f۴۵۱۶a;
                applicationContext = this.f۱۸۴۱j.getApplicationContext();
                p۰۴۵m2.j.e(applicationContext, "getApplicationContext(...)");
                if (E.l() != null) {
                    if (VpnService.prepare(applicationContext) != null) {
                        L.f۳۵۲۶a.b("BOOT", "VPN permission not granted; boot start skipped");
                    } else {
                        M1.e.c(eVar, applicationContext, null, false, 6);
                    }
                }
                pendingResult.finish();
                return Y1.n.f۶۷۷۲a;
            }
            this.f۱۸۳۹h = i3;
            this.f۱۸۴۰i = 1;
            if (AbstractC۰۸۸۳z.f(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.f۱۸۳۹h;
            try {
                Y0.d.T(obj);
            } catch (Throwable th) {
                pendingResult.finish();
                throw th;
            }
        }
        i3++;
        p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
        if (((List) E.f۳۴۳۷c.getValue()).isEmpty()) {
        }
        eVar = M1.e.f۴۵۱۶a;
        applicationContext = this.f۱۸۴۱j.getApplicationContext();
        p۰۴۵m2.j.e(applicationContext, "getApplicationContext(...)");
        if (E.l() != null) {
            if (VpnService.prepare(applicationContext) != null) {
                L.f۳۵۲۶a.b("BOOT", "VPN permission not granted; boot start skipped");
            } else {
                M1.e.c(eVar, applicationContext, null, false, 6);
            }
        }
        pendingResult.finish();
        return Y1.n.f۶۷۷۲a;
    }
}
