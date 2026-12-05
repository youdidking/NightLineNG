package H0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C f۲۹۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C f۲۹۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C f۲۹۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C f۲۹۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ C[] f۲۹۲۸l;

    static {
        C c3 = new C("StartInput", 0);
        f۲۹۲۴h = c3;
        C c4 = new C("StopInput", 1);
        f۲۹۲۵i = c4;
        C c5 = new C("ShowKeyboard", 2);
        f۲۹۲۶j = c5;
        C c6 = new C("HideKeyboard", 3);
        f۲۹۲۷k = c6;
        f۲۹۲۸l = new C[]{c3, c4, c5, c6};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f۲۹۲۸l.clone();
    }
}
