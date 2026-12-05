package J2;

/* JADX INFO: loaded from: classes.dex */
public class b extends L2.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۲۵۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L2.a f۴۲۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۴۲۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final L2.a f۴۲۵۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f۴۲۶۰l;

    public b(String str, L2.a aVar, String str2, L2.a aVar2, Exception exc) {
        super(str + "; " + str2 + "; " + aVar2, exc);
        this.f۴۲۵۶h = str;
        this.f۴۲۵۷i = aVar;
        this.f۴۲۵۸j = str2;
        this.f۴۲۵۹k = aVar2;
        this.f۴۲۶۰l = null;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return toString();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f۴۲۵۶h;
        if (str != null) {
            sb.append(str);
            sb.append("\n");
        }
        String str2 = this.f۴۲۵۸j;
        L2.a aVar = this.f۴۲۵۹k;
        L2.a aVar2 = this.f۴۲۵۷i;
        if (aVar2 != null && (str2 == null || aVar == null || aVar2.f۴۴۳۵h.equals(aVar.f۴۴۳۵h) || aVar2.f۴۴۳۶i != aVar.f۴۴۳۶i || aVar2.f۴۴۳۷j != aVar.f۴۴۳۷j)) {
            sb.append(aVar2);
            sb.append("\n");
        }
        if (str2 != null) {
            sb.append(str2);
            sb.append("\n");
        }
        if (aVar != null) {
            sb.append(aVar);
            sb.append("\n");
        }
        String str3 = this.f۴۲۶۰l;
        if (str3 != null) {
            sb.append(str3);
            sb.append("\n");
        }
        return sb.toString();
    }
}
