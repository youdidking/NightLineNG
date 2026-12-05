package p۰۵۴p;

import H.C۰۱۸۱d;
import H.InterfaceC۰۲۰۶p0;
import H.Z0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p۰۴۱l2.c;
import p۰۴۳m0.p;
import p۰۴۳m0.r;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: p.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۷۳e extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۶۷۳e f۹۸۴۸j = new C۰۶۷۳e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۶۷۳e f۹۸۴۹k = new C۰۶۷۳e(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۶۷۳e f۹۸۵۰l = new C۰۶۷۳e(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۸۵۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۶۷۳e(int i3, int i4) {
        super(i3);
        this.f۹۸۵۱i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۸۵۱i) {
            case 0:
                InterfaceC۰۲۰۶p0 r3 = (InterfaceC۰۲۰۶p0) obj;
                Z0 z3 = AndroidCompositionLocals_androidKt.f۷۲۴۷b;
                r3.getClass();
                if (((Context) C۰۱۸۱d.P(r3, z3)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC۰۶۷۷g.f۹۸۵۴b;
                }
                InterfaceC۰۶۷۱d.f۹۸۴۱a.getClass();
                return C۰۶۶۹c.f۹۸۳۴c;
            case 1:
                return Boolean.TRUE;
            default:
                return Boolean.valueOf(!p.e(((r) obj).f۹۲۵۹i, 2));
        }
    }
}
