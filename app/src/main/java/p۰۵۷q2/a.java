package p۰۵۷q2;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p2.a {
    @Override // p2.d
    public final int c(int i3, int i4) {
        return ThreadLocalRandom.current().nextInt(i3, i4);
    }

    @Override // p2.a
    public final Random d() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        j.e(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
