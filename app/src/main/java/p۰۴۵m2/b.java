package p۰۴۵m2;

import java.io.Serializable;
import p۰۶۳s2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements a, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f۹۲۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۹۲۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class f۹۲۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۹۲۹۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f۹۲۹۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f۹۲۹۷m;

    public b(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f۹۲۹۳i = obj;
        this.f۹۲۹۴j = cls;
        this.f۹۲۹۵k = str;
        this.f۹۲۹۶l = str2;
        this.f۹۲۹۷m = z3;
    }

    public abstract a a();

    public final c b() {
        Class cls = this.f۹۲۹۴j;
        if (cls == null) {
            return null;
        }
        if (!this.f۹۲۹۷m) {
            return v.a(cls);
        }
        v.f۹۳۱۳a.getClass();
        return new n(cls);
    }
}
