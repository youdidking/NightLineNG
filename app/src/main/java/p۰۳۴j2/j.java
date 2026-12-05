package p۰۳۴j2;

import Y0.d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f۸۶۹۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ j[] f۸۶۹۲i;

    /* JADX INFO: Fake field, exist only in values array */
    j EF0;

    static {
        j jVar = new j("TOP_DOWN", 0);
        j jVar2 = new j("BOTTOM_UP", 1);
        f۸۶۹۱h = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f۸۶۹۲i = jVarArr;
        d.v(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f۸۶۹۲i.clone();
    }
}
