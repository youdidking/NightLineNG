package p۰۶۲s0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q0 f۱۰۷۱۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q0 f۱۰۷۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q0 f۱۰۷۱۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ q0[] f۱۰۷۲۰k;

    static {
        q0 q0Var = new q0("ContinueTraversal", 0);
        f۱۰۷۱۷h = q0Var;
        q0 q0Var2 = new q0("SkipSubtreeAndContinueTraversal", 1);
        f۱۰۷۱۸i = q0Var2;
        q0 q0Var3 = new q0("CancelTraversal", 2);
        f۱۰۷۱۹j = q0Var3;
        f۱۰۷۲۰k = new q0[]{q0Var, q0Var2, q0Var3};
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f۱۰۷۲۰k.clone();
    }
}
