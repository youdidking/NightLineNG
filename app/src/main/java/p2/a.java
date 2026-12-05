package p2;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends d {
    @Override // p2.d
    public final int a(int i3) {
        return ((-i3) >> 31) & (d().nextInt() >>> (32 - i3));
    }

    @Override // p2.d
    public final int b() {
        return d().nextInt();
    }

    public abstract Random d();
}
