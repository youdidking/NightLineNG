package S2;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f۶۴۱۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f۶۴۱۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f۶۴۱۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f۶۴۲۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f۶۴۲۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f۶۴۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f۶۴۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f۶۴۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f۶۴۲۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f۶۴۲۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f۶۴۲۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f۶۴۲۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f۶۴۲۹o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f۶۴۳۰p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashSet f۶۴۳۱q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i f۶۴۳۲r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HashMap f۶۴۳۳s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۶۴۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۴۳۵b;

    static {
        i iVar = new i("tag:yaml.org,2002:yaml");
        f۶۴۱۷c = iVar;
        i iVar2 = new i("tag:yaml.org,2002:merge");
        f۶۴۱۸d = iVar2;
        i iVar3 = new i("tag:yaml.org,2002:set");
        f۶۴۱۹e = iVar3;
        i iVar4 = new i("tag:yaml.org,2002:pairs");
        f۶۴۲۰f = iVar4;
        i iVar5 = new i("tag:yaml.org,2002:omap");
        f۶۴۲۱g = iVar5;
        i iVar6 = new i("tag:yaml.org,2002:binary");
        f۶۴۲۲h = iVar6;
        i iVar7 = new i("tag:yaml.org,2002:int");
        f۶۴۲۳i = iVar7;
        i iVar8 = new i("tag:yaml.org,2002:float");
        f۶۴۲۴j = iVar8;
        i iVar9 = new i("tag:yaml.org,2002:timestamp");
        f۶۴۲۵k = iVar9;
        i iVar10 = new i("tag:yaml.org,2002:bool");
        f۶۴۲۶l = iVar10;
        i iVar11 = new i("tag:yaml.org,2002:null");
        f۶۴۲۷m = iVar11;
        i iVar12 = new i("tag:yaml.org,2002:str");
        f۶۴۲۸n = iVar12;
        i iVar13 = new i("tag:yaml.org,2002:seq");
        f۶۴۲۹o = iVar13;
        i iVar14 = new i("tag:yaml.org,2002:map");
        f۶۴۳۰p = iVar14;
        HashSet hashSet = new HashSet(15);
        f۶۴۳۱q = hashSet;
        hashSet.add(iVar);
        hashSet.add(iVar2);
        hashSet.add(iVar3);
        hashSet.add(iVar4);
        hashSet.add(iVar5);
        hashSet.add(iVar6);
        hashSet.add(iVar7);
        hashSet.add(iVar8);
        hashSet.add(iVar9);
        hashSet.add(iVar10);
        hashSet.add(iVar11);
        hashSet.add(iVar12);
        hashSet.add(iVar13);
        hashSet.add(iVar14);
        f۶۴۳۲r = new i("tag:yaml.org,2002:comment");
        HashMap map = new HashMap();
        f۶۴۳۳s = map;
        HashSet hashSet2 = new HashSet();
        hashSet2.add(Double.class);
        hashSet2.add(Float.class);
        hashSet2.add(BigDecimal.class);
        map.put(iVar8, hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add(Integer.class);
        hashSet3.add(Long.class);
        hashSet3.add(BigInteger.class);
        map.put(iVar7, hashSet3);
        HashSet hashSet4 = new HashSet();
        hashSet4.add(Date.class);
        try {
            hashSet4.add(Class.forName("java.sql.Date"));
            hashSet4.add(Class.forName("java.sql.Timestamp"));
        } catch (ClassNotFoundException unused) {
        }
        f۶۴۳۳s.put(f۶۴۲۵k, hashSet4);
    }

    public i(String str) {
        this.f۶۴۳۵b = false;
        if (str == null) {
            throw new NullPointerException("Tag must be provided.");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("Tag must not be empty.");
        }
        if (str.trim().length() != str.length()) {
            throw new IllegalArgumentException("Tag must not contain leading or trailing spaces.");
        }
        this.f۶۴۳۴a = Z2.a.a(str);
        this.f۶۴۳۵b = !str.startsWith("tag:yaml.org,2002:");
    }

    public final boolean a() {
        return (this.f۶۴۳۵b || f۶۴۳۱q.contains(this)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f۶۴۳۴a.equals(((i) obj).f۶۴۳۴a);
    }

    public final int hashCode() {
        return this.f۶۴۳۴a.hashCode();
    }

    public final String toString() {
        return this.f۶۴۳۴a;
    }
}
