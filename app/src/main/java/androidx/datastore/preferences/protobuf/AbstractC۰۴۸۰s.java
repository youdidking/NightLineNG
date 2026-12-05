package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۸۰s implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC۰۴۸۲u f۷۴۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC۰۴۸۲u f۷۴۱۲i;

    public AbstractC۰۴۸۰s(AbstractC۰۴۸۲u r3) {
        this.f۷۴۱۱h = r3;
        if (r3.j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f۷۴۱۲i = r3.l();
    }

    public final AbstractC۰۴۸۲u a() {
        AbstractC۰۴۸۲u r3 = b();
        r3.getClass();
        if (AbstractC۰۴۸۲u.i(r3, true)) {
            return r3;
        }
        throw new g0();
    }

    public final AbstractC۰۴۸۲u b() {
        if (!this.f۷۴۱۲i.j()) {
            return this.f۷۴۱۲i;
        }
        AbstractC۰۴۸۲u r3 = this.f۷۴۱۲i;
        r3.getClass();
        U u3 = U.f۷۳۱۰c;
        u3.getClass();
        u3.a(r3.getClass()).h(r3);
        r3.k();
        return this.f۷۴۱۲i;
    }

    public final void c() {
        if (this.f۷۴۱۲i.j()) {
            return;
        }
        AbstractC۰۴۸۲u r3 = this.f۷۴۱۱h.l();
        AbstractC۰۴۸۲u r4 = this.f۷۴۱۲i;
        U u3 = U.f۷۳۱۰c;
        u3.getClass();
        u3.a(r3.getClass()).c(r3, r4);
        this.f۷۴۱۲i = r3;
    }

    public final Object clone() {
        AbstractC۰۴۸۰s r3 = (AbstractC۰۴۸۰s) this.f۷۴۱۱h.f(5);
        r3.f۷۴۱۲i = b();
        return r3;
    }
}
