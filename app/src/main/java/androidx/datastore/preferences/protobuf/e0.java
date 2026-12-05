package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۳۴۳h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۷۳۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f۷۳۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۷۳۴۶k;

    public e0(Z z3) {
        this.f۷۳۴۶k = z3;
    }

    public final Iterator a() {
        if (this.f۷۳۴۵j == null) {
            this.f۷۳۴۵j = this.f۷۳۴۶k.f۷۳۲۷j.entrySet().iterator();
        }
        return this.f۷۳۴۵j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.f۷۳۴۳h + 1;
        Z z3 = this.f۷۳۴۶k;
        if (i3 >= z3.f۷۳۲۶i.size()) {
            return !z3.f۷۳۲۷j.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f۷۳۴۴i = true;
        int i3 = this.f۷۳۴۳h + 1;
        this.f۷۳۴۳h = i3;
        Z z3 = this.f۷۳۴۶k;
        return (Map.Entry) (i3 < z3.f۷۳۲۶i.size() ? z3.f۷۳۲۶i.get(this.f۷۳۴۳h) : a().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f۷۳۴۴i) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f۷۳۴۴i = false;
        int i3 = Z.f۷۳۲۴n;
        Z z3 = this.f۷۳۴۶k;
        z3.b();
        if (this.f۷۳۴۳h >= z3.f۷۳۲۶i.size()) {
            a().remove();
            return;
        }
        int i4 = this.f۷۳۴۳h;
        this.f۷۳۴۳h = i4 - 1;
        z3.g(i4);
    }
}
