package T;

/* JADX INFO: loaded from: classes.dex */
public interface o extends q {
    @Override // T.q
    default boolean a(p۰۴۱l2.c cVar) {
        return ((Boolean) cVar.i(this)).booleanValue();
    }

    @Override // T.q
    default Object b(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }
}
