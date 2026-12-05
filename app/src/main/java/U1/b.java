package U1;

import B.X;
import E1.g;
import E1.i;
import android.app.Activity;
import android.app.Application;
import p۰۰۳b.l;
import p۰۴۵m2.v;

/* JADX INFO: loaded from: classes.dex */
public final class b implements W1.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۲۶h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۵۲۷i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Activity f۶۵۲۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۶۵۲۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile W1.a f۶۵۳۰l;

    public b(Activity activity) {
        this.f۶۵۲۸j = activity;
        this.f۶۵۲۹k = new b((l) activity);
    }

    public E1.e a() {
        String str;
        Activity activity = this.f۶۵۲۸j;
        if (activity.getApplication() instanceof W1.b) {
            g gVar = (g) ((a) p۰۰۰a.a.W((b) this.f۶۵۲۹k, a.class));
            g gVar2 = gVar.f۱۸۴۶b;
            i iVar = gVar.f۱۸۴۵a;
            return new E1.e();
        }
        StringBuilder sb = new StringBuilder("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(activity.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + activity.getApplication().getClass();
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    @Override // W1.b
    public final Object generatedComponent() {
        switch (this.f۶۵۲۶h) {
            case 0:
                if (((E1.e) this.f۶۵۳۰l) == null) {
                    synchronized (this.f۶۵۲۷i) {
                        try {
                            if (((E1.e) this.f۶۵۳۰l) == null) {
                                this.f۶۵۳۰l = a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return (E1.e) this.f۶۵۳۰l;
            default:
                if (((g) this.f۶۵۳۰l) == null) {
                    synchronized (this.f۶۵۲۷i) {
                        try {
                            if (((g) this.f۶۵۳۰l) == null) {
                                this.f۶۵۳۰l = ((d) new X((l) this.f۶۵۲۸j, new T1.c(1, (l) this.f۶۵۲۹k)).f(v.a(d.class))).f۶۵۳۱b;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return (g) this.f۶۵۳۰l;
        }
    }

    public b(l lVar) {
        this.f۶۵۲۸j = lVar;
        this.f۶۵۲۹k = lVar;
    }
}
