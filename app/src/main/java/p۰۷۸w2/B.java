package p۰۷۸w2;

import B2.p;
import B2.y;
import p۰۸۲x2.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f۱۱۶۷۳a;

    static {
        String property;
        d dVar;
        int i3 = y.f۶۴۰a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            D2.d dVar2 = F.f۱۱۶۷۶a;
            d dVar3 = p.f۶۲۸a;
            d dVar4 = dVar3.f۱۲۱۵۸m;
            dVar = !(dVar3 instanceof C) ? A.f۱۱۶۷۱q : dVar3;
        } else {
            dVar = A.f۱۱۶۷۱q;
        }
        f۱۱۶۷۳a = dVar;
    }
}
