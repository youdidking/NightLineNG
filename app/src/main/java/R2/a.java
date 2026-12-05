package R2;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f۶۳۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۶۳۹۲b;

    public a() {
        new HashMap();
        this.f۶۳۹۱a = new HashMap();
        this.f۶۳۹۲b = false;
        String property = System.getProperty("java.runtime.name");
        if (property != null) {
            property.startsWith("Android Runtime");
        }
    }
}
