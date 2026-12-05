package s1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f۱۰۸۵۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۸۶۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۱۰۸۶۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۶۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f۱۰۸۶۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۶۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f۱۰۸۶۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۱۰۸۶۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۱۰۸۶۷i;

    public x(G g3, String str) {
        p۰۴۵m2.j.f(g3, "provider");
        this.f۱۰۸۵۹a = g3.b(Y0.d.F(y.class));
        this.f۱۰۸۶۰b = -1;
        this.f۱۰۸۶۱c = str;
        this.f۱۰۸۶۲d = new LinkedHashMap();
        this.f۱۰۸۶۳e = new ArrayList();
        this.f۱۰۸۶۴f = new LinkedHashMap();
        this.f۱۰۸۶۷i = new ArrayList();
        this.f۱۰۸۶۵g = g3;
        this.f۱۰۸۶۶h = "home";
    }

    public final u a() {
        u uVarA = this.f۱۰۸۵۹a.a();
        uVarA.f۱۰۸۴۵j = null;
        Iterator it = this.f۱۰۸۶۲d.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            H.h(entry.getValue());
            p۰۴۵m2.j.f(str, "argumentName");
            p۰۴۵m2.j.f(null, "argument");
            throw null;
        }
        Iterator it2 = this.f۱۰۸۶۳e.iterator();
        while (it2.hasNext()) {
            uVarA.b((s) it2.next());
        }
        Iterator it3 = this.f۱۰۸۶۴f.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            ((Number) entry2.getKey()).intValue();
            H.h(entry2.getValue());
            p۰۴۵m2.j.f(null, "action");
            throw null;
        }
        String str2 = this.f۱۰۸۶۱c;
        if (str2 != null) {
            uVarA.j(str2);
        }
        int i3 = this.f۱۰۸۶۰b;
        if (i3 != -1) {
            uVarA.f۱۰۸۴۹n = i3;
        }
        return uVarA;
    }
}
