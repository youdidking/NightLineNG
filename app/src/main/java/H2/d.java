package H2;

import B.X;
import S2.i;
import java.util.Collections;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X f۳۳۲۹d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f۳۳۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f۳۳۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f۳۳۳۲c;

    static {
        String name = d.class.getPackage().getName();
        X x3 = new X();
        x3.f۲۳۱h = Logger.getLogger(name);
        f۳۳۲۹d = x3;
    }

    public d(Class cls, i iVar, Class cls2) {
        Collections.emptyMap();
        Collections.emptySet();
        this.f۳۳۳۰a = cls;
        this.f۳۳۳۲c = iVar;
        this.f۳۳۳۱b = cls2;
    }

    public final String toString() {
        return "TypeDescription for " + this.f۳۳۳۰a + " (tag='" + this.f۳۳۳۲c + "')";
    }
}
