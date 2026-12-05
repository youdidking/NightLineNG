package U2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends L2.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۶۵۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۵۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۶۵۳۸j;

    public a(int i3, int i4, String str) {
        super("special characters are not allowed");
        this.f۶۵۳۶h = str;
        this.f۶۵۳۷i = i4;
        this.f۶۵۳۸j = i3;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i3 = this.f۶۵۳۷i;
        return "unacceptable code point '" + new String(Character.toChars(i3)) + "' (0x" + Integer.toHexString(i3).toUpperCase() + ") " + getMessage() + "\nin \"" + this.f۶۵۳۶h + "\", position " + this.f۶۵۳۸j;
    }
}
