package T;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f۶۴۶۴i = new j(2);

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        o oVar = (o) obj2;
        if (str.length() == 0) {
            return oVar.toString();
        }
        return str + ", " + oVar;
    }
}
