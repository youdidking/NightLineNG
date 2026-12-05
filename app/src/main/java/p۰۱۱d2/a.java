package p۰۱۱d2;

import Y0.d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f۸۰۵۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f۸۰۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f۸۰۵۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ a[] f۸۰۵۳k;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f۸۰۵۰h = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f۸۰۵۱i = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f۸۰۵۲j = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f۸۰۵۳k = aVarArr;
        d.v(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f۸۰۵۳k.clone();
    }
}
