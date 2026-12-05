package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface Q {
    default O a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default O b(Class cls, p1.c cVar) {
        return a(cls);
    }

    default O c(p۰۴۵m2.d dVar, p1.c cVar) {
        return b(Y0.d.D(dVar), cVar);
    }
}
