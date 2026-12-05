package Q;

import G0.C۰۱۷۲l;
import H.C0;
import H.X;
import R.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements C0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f۶۱۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f۶۱۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f۶۱۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۶۱۳۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f۶۱۳۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C۰۱۷۲l f۶۱۴۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.h f۶۱۴۱n = new A.h(13, this);

    public b(m mVar, j jVar, String str, Object obj, Object[] objArr) {
        this.f۶۱۳۵h = mVar;
        this.f۶۱۳۶i = jVar;
        this.f۶۱۳۷j = str;
        this.f۶۱۳۸k = obj;
        this.f۶۱۳۹l = objArr;
    }

    public final void a() throws Throwable {
        String strC0;
        j jVar = this.f۶۱۳۶i;
        if (this.f۶۱۴۰m != null) {
            throw new IllegalArgumentException(("entry(" + this.f۶۱۴۰m + ") is not null").toString());
        }
        if (jVar != null) {
            A.h hVar = this.f۶۱۴۱n;
            Object objInvoke = hVar.invoke();
            if (objInvoke == null || jVar.c(objInvoke)) {
                this.f۶۱۴۰m = jVar.d(this.f۶۱۳۷j, hVar);
                return;
            }
            if (objInvoke instanceof o) {
                o oVar = (o) objInvoke;
                if (oVar.d() == X.f۲۷۲۳j || oVar.d() == X.f۲۷۲۶m || oVar.d() == X.f۲۷۲۴k) {
                    strC0 = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strC0 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strC0 = p۰۳۶k0.c.c0(objInvoke);
            }
            throw new IllegalArgumentException(strC0);
        }
    }

    @Override // H.C0
    public final void b() {
        C۰۱۷۲l r3 = this.f۶۱۴۰m;
        if (r3 != null) {
            r3.B();
        }
    }

    @Override // H.C0
    public final void c() throws Throwable {
        a();
    }

    @Override // H.C0
    public final void d() {
        C۰۱۷۲l r3 = this.f۶۱۴۰m;
        if (r3 != null) {
            r3.B();
        }
    }
}
