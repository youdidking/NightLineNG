package B2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p۰۸۲x2.d f۶۲۸a;

    static {
        String property;
        int i3 = y.f۶۴۰a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            List listP = p۰۶۷t2.h.p(p۰۶۷t2.h.k(Arrays.asList(new p۰۸۲x2.a()).iterator()));
            Iterator it = listP.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iB = ((p۰۸۲x2.a) next).b();
                    do {
                        Object next2 = it.next();
                        int iB2 = ((p۰۸۲x2.a) next2).b();
                        if (iB < iB2) {
                            next = next2;
                            iB = iB2;
                        }
                    } while (it.hasNext());
                }
            }
            p۰۸۲x2.a aVar = (p۰۸۲x2.a) next;
            if (aVar != null) {
                try {
                    p۰۸۲x2.d dVarA = aVar.a(listP);
                    if (dVarA != null) {
                        f۶۲۸a = dVarA;
                        return;
                    }
                } catch (Throwable th) {
                    aVar.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
