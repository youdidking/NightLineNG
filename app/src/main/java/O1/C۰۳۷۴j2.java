package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import java.util.Arrays;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۷۴j2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f۵۵۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f۵۵۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f۵۵۵۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۵۵۵۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۵۵۵۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f۵۵۵۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f۵۵۵۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f۵۵۵۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f۵۵۵۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۵۶۰q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۵۶۱r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۷۴j2(Context context, String str, String str2, String str3, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۵۵۵۶m = context;
        this.f۵۵۵۷n = str;
        this.f۵۵۵۸o = str2;
        this.f۵۵۵۹p = str3;
        this.f۵۵۶۰q = r5;
        this.f۵۵۶۱r = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۷۴j2(this.f۵۵۵۶m, this.f۵۵۵۷n, this.f۵۵۵۸o, this.f۵۵۵۹p, this.f۵۵۶۰q, this.f۵۵۶۱r, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۷۴j2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC;
        String str;
        InterfaceC۰۱۸۲d0 r3;
        String str2;
        String str3;
        String str4;
        Object objH;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۵۵۵l;
        InterfaceC۰۱۸۲d0 r4 = this.f۵۵۶۰q;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
                objC = ((Y1.j) obj).f۶۷۶۴h;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r3 = this.f۵۵۵۴k;
                str2 = this.f۵۵۵۳j;
                str4 = this.f۵۵۵۲i;
                str3 = this.f۵۵۵۱h;
                Y0.d.T(obj);
                objH = ((Y1.j) obj).f۶۷۶۴h;
            }
            if (Y1.j.a(objH) == null) {
                str = String.format(str3, Arrays.copyOf(new Object[]{new Integer(((Number) objH).intValue()), str2}, 2));
            } else {
                str = String.format(str4, Arrays.copyOf(new Object[]{str2}, 1));
            }
            r3.setValue(str);
            this.f۵۵۶۱r.setValue(Boolean.FALSE);
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            String str5 = (String) r4.getValue();
            p۰۴۵m2.j.c(str5);
            M1.w.b(str5);
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        I1.X0 x3 = I1.X0.f۳۶۳۵a;
        this.f۵۵۵۵l = 1;
        objC = x3.c(this);
        if (objC == aVar) {
            return aVar;
        }
        if (Y1.j.a(objC) == null) {
            str2 = (String) objC;
            I1.X0 x4 = I1.X0.f۳۶۳۵a;
            str3 = this.f۵۵۵۷n;
            this.f۵۵۵۱h = str3;
            str4 = this.f۵۵۵۸o;
            this.f۵۵۵۲i = str4;
            this.f۵۵۵۳j = str2;
            this.f۵۵۵۴k = r4;
            this.f۵۵۵۵l = 2;
            objH = x4.h(this.f۵۵۵۶m, this);
            if (objH == aVar) {
                return aVar;
            }
            r3 = r4;
            if (Y1.j.a(objH) == null) {
                str = String.format(str3, Arrays.copyOf(new Object[]{new Integer(((Number) objH).intValue()), str2}, 2));
            } else {
                str = String.format(str4, Arrays.copyOf(new Object[]{str2}, 1));
            }
        } else {
            str = this.f۵۵۵۹p;
            r3 = r4;
        }
        r3.setValue(str);
        this.f۵۵۶۱r.setValue(Boolean.FALSE);
        p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
        String str6 = (String) r4.getValue();
        p۰۴۵m2.j.c(str6);
        M1.w.b(str6);
        return Y1.n.f۶۷۷۲a;
    }
}
