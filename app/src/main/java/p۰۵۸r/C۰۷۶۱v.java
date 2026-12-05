package p۰۵۸r;

import T.q;
import X.k;
import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: r.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۱v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۷۶۱v f۱۰۲۷۶a = new C۰۷۶۱v();

    public static q a() {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(k.p(1.0f, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
