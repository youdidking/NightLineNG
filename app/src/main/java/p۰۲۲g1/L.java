package p۰۲۲g1;

import Y1.n;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.C۰۸۷۴p;

/* JADX INFO: loaded from: classes.dex */
public final class L extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final L f۸۳۳۱i = new L(2);

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        S s3 = (S) obj;
        Throwable cancellationException = (Throwable) obj2;
        j.f(s3, "msg");
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        C۰۸۷۲n r3 = (C۰۸۷۲n) s3.f۸۳۵۹b;
        r3.getClass();
        r3.U(new C۰۸۷۴p(cancellationException, false));
        return n.f۶۷۷۲a;
    }
}
