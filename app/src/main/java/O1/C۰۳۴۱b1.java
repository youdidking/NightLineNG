package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۴۱b1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۳۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ L1.e f۵۳۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۵۳۵۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۳۶۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۶۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۴۱b1(L1.e eVar, Context context, p۰۴۱l2.a aVar, InterfaceC۰۱۸۲d0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۵۳۵۸i = eVar;
        this.f۵۳۵۹j = context;
        this.f۵۳۶۰k = aVar;
        this.f۵۳۶۱l = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۴۱b1(this.f۵۳۵۸i, this.f۵۳۵۹j, this.f۵۳۶۰k, this.f۵۳۶۱l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۴۱b1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۳۵۷h;
        L1.e eVar = this.f۵۳۵۸i;
        Context context = this.f۵۳۵۹j;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else if (i3 == 2) {
                Y0.d.T(obj);
                I1.x1 x1Var = I1.x1.f۳۹۷۰a;
                this.f۵۳۵۷h = 3;
                objD = x1Var.d((H1.z) obj, this);
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
                objD = ((Y1.j) obj).f۶۷۶۴h;
            }
            if (Y1.j.a(objD) == null) {
                int iIntValue = ((Number) objD).intValue();
                p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
                String string = context.getString(R.string.install_sub_loaded, new Integer(iIntValue));
                p۰۴۵m2.j.e(string, "getString(...)");
                M1.w.d(string);
            } else {
                p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
                String string2 = context.getString(R.string.install_sub_failed);
                p۰۴۵m2.j.e(string2, "getString(...)");
                M1.w.c(string2);
            }
            List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
            this.f۵۳۶۱l.setValue(Boolean.FALSE);
            this.f۵۳۶۰k.invoke();
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        H1.H h3 = H1.H.f۳۰۵۰a;
        String str = eVar.f۴۴۲۶j;
        this.f۵۳۵۷h = 1;
        obj = h3.d(str, this);
        if (obj == aVar) {
            return aVar;
        }
        if (((Boolean) obj).booleanValue()) {
            p۰۹۰z2.G g5 = M1.w.f۴۵۶۲a;
            String string3 = context.getString(R.string.install_sub_exists);
            p۰۴۵m2.j.e(string3, "getString(...)");
            M1.w.b(string3);
        } else {
            H1.H h4 = H1.H.f۳۰۵۰a;
            String string4 = context.getString(R.string.install_sub_name);
            p۰۴۵m2.j.e(string4, "getString(...)");
            String str2 = eVar.f۴۴۲۶j;
            this.f۵۳۵۷h = 2;
            obj = h4.a(string4, str2, this);
            if (obj == aVar) {
                return aVar;
            }
            I1.x1 x1Var2 = I1.x1.f۳۹۷۰a;
            this.f۵۳۵۷h = 3;
            objD = x1Var2.d((H1.z) obj, this);
            if (objD == aVar) {
                return aVar;
            }
            if (Y1.j.a(objD) == null) {
                int iIntValue2 = ((Number) objD).intValue();
                p۰۹۰z2.G g6 = M1.w.f۴۵۶۲a;
                String string5 = context.getString(R.string.install_sub_loaded, new Integer(iIntValue2));
                p۰۴۵m2.j.e(string5, "getString(...)");
                M1.w.d(string5);
            } else {
                p۰۹۰z2.G g7 = M1.w.f۴۵۶۲a;
                String string6 = context.getString(R.string.install_sub_failed);
                p۰۴۵m2.j.e(string6, "getString(...)");
                M1.w.c(string6);
            }
        }
        List list2 = AbstractC۰۳۵۷f1.f۵۴۳۵a;
        this.f۵۳۶۱l.setValue(Boolean.FALSE);
        this.f۵۳۶۰k.invoke();
        return Y1.n.f۶۷۷۲a;
    }
}
