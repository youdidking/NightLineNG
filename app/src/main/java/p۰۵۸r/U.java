package p۰۵۸r;

import T.q;
import X.k;
import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f۱۰۱۷۲a = new U();

    public final q a(q qVar, boolean z3) {
        if (1.0f > 0.0d) {
            return qVar.j(new LayoutWeightElement(k.p(1.0f, Float.MAX_VALUE), z3));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
