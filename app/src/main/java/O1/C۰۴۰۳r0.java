package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۵۵b;
import I1.C۰۲۶۱d;
import java.util.Arrays;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۰۳r0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۸۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۱۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۱۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۱۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۲۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۲۱n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۰۳r0(String str, String str2, String str3, String str4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۱۶i = str;
        this.f۵۸۱۷j = str2;
        this.f۵۸۱۸k = str3;
        this.f۵۸۱۹l = str4;
        this.f۵۸۲۰m = r5;
        this.f۵۸۲۱n = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۰۳r0(this.f۵۸۱۶i, this.f۵۸۱۷j, this.f۵۸۱۸k, this.f۵۸۱۹l, this.f۵۸۲۰m, this.f۵۸۲۱n, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۰۳r0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۸۱۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۵۸۱۵h = 1;
            obj = AbstractC۰۸۸۳z.z(p۰۷۸w2.F.f۱۱۶۷۷b, new C۰۲۶۱d(this.f۵۸۱۶i, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        C۰۲۵۵b r6 = (C۰۲۵۵b) obj;
        int iOrdinal = r6.f۳۶۶۹a.ordinal();
        if (iOrdinal == 0) {
            str = this.f۵۸۱۸k;
        } else if (iOrdinal == 1) {
            String str2 = r6.f۳۶۷۰b;
            if (str2 == null) {
                str2 = "";
            }
            str = String.format(this.f۵۸۱۷j, Arrays.copyOf(new Object[]{str2}, 1));
        } else {
            if (iOrdinal != 2) {
                throw new B1.c();
            }
            str = this.f۵۸۱۹l;
        }
        this.f۵۸۲۰m.setValue(str);
        this.f۵۸۲۱n.setValue(Boolean.FALSE);
        return Y1.n.f۶۷۷۲a;
    }
}
