package p۰۹۰z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J f۱۲۵۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final J f۱۲۵۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final J f۱۲۵۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ J[] f۱۲۵۰۶k;

    static {
        J j3 = new J("START", 0);
        f۱۲۵۰۳h = j3;
        J j4 = new J("STOP", 1);
        f۱۲۵۰۴i = j4;
        J j5 = new J("STOP_AND_RESET_REPLAY_CACHE", 2);
        f۱۲۵۰۵j = j5;
        f۱۲۵۰۶k = new J[]{j3, j4, j5};
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f۱۲۵۰۶k.clone();
    }
}
