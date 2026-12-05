package K;

import Z1.AbstractC۰۴۳۵a;
import Z1.AbstractC۰۴۴۰f;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC۰۴۴۰f implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f۴۲۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۲۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۴۲۶۳j;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b bVar, int i3, int i4) {
        this.f۴۲۶۱h = bVar;
        this.f۴۲۶۲i = i3;
        p۰۳۶k0.c.M(i3, i4, ((AbstractC۰۴۳۵a) bVar).b());
        this.f۴۲۶۳j = i4 - i3;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۴۲۶۳j;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        p۰۳۶k0.c.J(i3, this.f۴۲۶۳j);
        return this.f۴۲۶۱h.get(this.f۴۲۶۲i + i3);
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final List subList(int i3, int i4) {
        p۰۳۶k0.c.M(i3, i4, this.f۴۲۶۳j);
        int i5 = this.f۴۲۶۲i;
        return new a(this.f۴۲۶۱h, i3 + i5, i5 + i4);
    }
}
