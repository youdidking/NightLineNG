package B2;

import java.util.Arrays;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۵۹۹a;

    static {
        try {
            f۵۹۹a = p۰۶۷t2.h.p(p۰۶۷t2.h.k(Arrays.asList(new p۰۸۲x2.b()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
