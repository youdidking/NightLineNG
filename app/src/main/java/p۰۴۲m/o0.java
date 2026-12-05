package p۰۴۲m;

/* JADX INFO: loaded from: classes.dex */
public interface o0 {
    boolean a();

    r e(long j3, r rVar, r rVar2, r rVar3);

    r g(long j3, r rVar, r rVar2, r rVar3);

    long i(r rVar, r rVar2, r rVar3);

    default r j(r rVar, r rVar2, r rVar3) {
        return e(i(rVar, rVar2, rVar3), rVar, rVar2, rVar3);
    }
}
