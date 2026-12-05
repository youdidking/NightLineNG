package H2;

/* JADX INFO: loaded from: classes.dex */
public enum c {
    V1_0(new Integer[]{1, 0}),
    V1_1(new Integer[]{1, 1});


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer[] f۳۳۲۸h;

    c(Integer[] numArr) {
        this.f۳۳۲۸h = numArr;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("Version: ");
        StringBuilder sb2 = new StringBuilder();
        Integer[] numArr = this.f۳۳۲۸h;
        sb2.append(numArr[0]);
        sb2.append(".");
        sb2.append(numArr[1]);
        sb.append(sb2.toString());
        return sb.toString();
    }
}
