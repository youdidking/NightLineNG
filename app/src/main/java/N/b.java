package N;

import Z1.j;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements K.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f۴۵۸۳k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۴۵۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۴۵۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M.c f۴۵۸۶j;

    static {
        O.b bVar = O.b.f۴۷۰۷a;
        f۴۵۸۳k = new b(bVar, bVar, M.c.f۴۴۴۴j);
    }

    public b(Object obj, Object obj2, M.c cVar) {
        this.f۴۵۸۴h = obj;
        this.f۴۵۸۵i = obj2;
        this.f۴۵۸۶j = cVar;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        M.c cVar = this.f۴۵۸۶j;
        cVar.getClass();
        return cVar.f۴۴۴۶i;
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f۴۵۸۶j.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.f۴۵۸۴h, this.f۴۵۸۶j);
    }
}
