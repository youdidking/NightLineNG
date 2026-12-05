package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 J1.d[], still in use, count: 1, list:
  (r0v2 J1.d[]) from 0x00c5: INVOKE (r0v2 J1.d[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:198)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: J1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۳۲۸d {
    CHROME("chrome", "ALL:!aPSK:!ECDSA+SHA1:!3DES", true, "X25519MLKEM768:X25519:P-256:P-384", "mldsa44:mldsa65:mldsa87:ecdsa_secp256r1_sha256:rsa_pss_rsae_sha256:rsa_pkcs1_sha256:ecdsa_secp384r1_sha384:rsa_pss_rsae_sha384:rsa_pkcs1_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha512", null, null, true, "brotli", "new", "44947.2.1:44947.2.6:44947.2.13:44947.2.14:44947.2.15:44947.2.18:44947.2.19:44947.2.20:52580.200109.1.7:52580.200109.1.8:52580.200109.1.9:52580.200109.1.10:52580.200109.1.11:52580.200109.1.12:52580.200109.1.13:52580.200109.1.18:52580.200109.1.19:11129.9.1:11129.9.4:11129.9.5:11129.9.6:11129.9.7:11129.9.8:11129.9.10:11129.9.11:11129.9.12:11129.9.13:11129.9.15", 6000, true, 122976),
    /* JADX INFO: Fake field, exist only in values array */
    CHROME_120("chrome-120", "ALL:!aPSK:!ECDSA+SHA1:!3DES", true, "X25519:P-256:P-384", "ecdsa_secp256r1_sha256:rsa_pss_rsae_sha256:rsa_pkcs1_sha256:ecdsa_secp384r1_sha384:rsa_pss_rsae_sha384:rsa_pkcs1_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha512", null, null, false, "brotli", "old", null, null, true, 126176),
    /* JADX INFO: Fake field, exist only in values array */
    FIREFOX("firefox", "ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-RSA-AES128-SHA:ECDHE-RSA-AES256-SHA:AES128-GCM-SHA256:AES256-GCM-SHA384:AES128-SHA:AES256-SHA", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "ecdsa_secp256r1_sha256:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512:rsa_pss_rsae_sha256:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512:ecdsa_sha1:rsa_pkcs1_sha1", "TLS_AES_128_GCM_SHA256:TLS_CHACHA20_POLY1305_SHA256:TLS_AES_256_GCM_SHA384", "X25519MLKEM768:X25519:P-256", false, "zlib:brotli:zstd", null, null, null, true, 28288),
    /* JADX INFO: Fake field, exist only in values array */
    SEMI_PYTHON("semi-python", "ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES256-SHA:ECDHE-RSA-AES256-SHA:ECDHE-ECDSA-AES128-SHA256:ECDHE-RSA-AES128-SHA256", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "mldsa65:mldsa87:mldsa44:ecdsa_secp256r1_sha256:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512:ed25519:rsa_pss_rsae_sha256:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512", "TLS_AES_256_GCM_SHA384:TLS_CHACHA20_POLY1305_SHA256:TLS_AES_128_GCM_SHA256", null, false, null, null, null, null, false, 40896),
    /* JADX INFO: Fake field, exist only in values array */
    GO("go", "ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES128-SHA:ECDHE-RSA-AES128-SHA:ECDHE-ECDSA-AES256-SHA:ECDHE-RSA-AES256-SHA", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "mldsa44:mldsa65:mldsa87:rsa_pss_rsae_sha256:ecdsa_secp256r1_sha256:ed25519:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512", null, null, false, null, null, null, null, false, 32736);


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۱۲۷B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final F2.n f۴۱۲۸y = new F2.n(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۱۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۴۱۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۴۱۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۴۱۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f۴۱۳۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f۴۱۳۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f۴۱۳۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f۴۱۳۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f۴۱۳۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f۴۱۳۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f۴۱۴۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Integer f۴۱۴۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f۴۱۴۲t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f۴۱۴۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f۴۱۴۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f۴۱۴۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f۴۱۴۶x;

    static {
        f۴۱۲۷B = Y0.d.v(new EnumC۰۳۲۸d[]{r12, new EnumC۰۳۲۸d("chrome-120", "ALL:!aPSK:!ECDSA+SHA1:!3DES", true, "X25519:P-256:P-384", "ecdsa_secp256r1_sha256:rsa_pss_rsae_sha256:rsa_pkcs1_sha256:ecdsa_secp384r1_sha384:rsa_pss_rsae_sha384:rsa_pkcs1_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha512", null, null, false, "brotli", "old", null, null, true, 126176), new EnumC۰۳۲۸d("firefox", "ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-RSA-AES128-SHA:ECDHE-RSA-AES256-SHA:AES128-GCM-SHA256:AES256-GCM-SHA384:AES128-SHA:AES256-SHA", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "ecdsa_secp256r1_sha256:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512:rsa_pss_rsae_sha256:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512:ecdsa_sha1:rsa_pkcs1_sha1", "TLS_AES_128_GCM_SHA256:TLS_CHACHA20_POLY1305_SHA256:TLS_AES_256_GCM_SHA384", "X25519MLKEM768:X25519:P-256", false, "zlib:brotli:zstd", null, null, null, true, 28288), new EnumC۰۳۲۸d("semi-python", "ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES256-SHA:ECDHE-RSA-AES256-SHA:ECDHE-ECDSA-AES128-SHA256:ECDHE-RSA-AES128-SHA256", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "mldsa65:mldsa87:mldsa44:ecdsa_secp256r1_sha256:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512:ed25519:rsa_pss_rsae_sha256:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512", "TLS_AES_256_GCM_SHA384:TLS_CHACHA20_POLY1305_SHA256:TLS_AES_128_GCM_SHA256", null, false, null, null, null, null, false, 40896), new EnumC۰۳۲۸d("go", "ECDHE-ECDSA-AES128-GCM-SHA256:ECDHE-RSA-AES128-GCM-SHA256:ECDHE-ECDSA-AES256-GCM-SHA384:ECDHE-RSA-AES256-GCM-SHA384:ECDHE-ECDSA-CHACHA20-POLY1305:ECDHE-RSA-CHACHA20-POLY1305:ECDHE-ECDSA-AES128-SHA:ECDHE-RSA-AES128-SHA:ECDHE-ECDSA-AES256-SHA:ECDHE-RSA-AES256-SHA", false, "X25519MLKEM768:X25519:P-256:P-384:P-521", "mldsa44:mldsa65:mldsa87:rsa_pss_rsae_sha256:ecdsa_secp256r1_sha256:ed25519:rsa_pss_rsae_sha384:rsa_pss_rsae_sha512:rsa_pkcs1_sha256:rsa_pkcs1_sha384:rsa_pkcs1_sha512:ecdsa_secp384r1_sha384:ecdsa_secp521r1_sha512", null, null, false, null, null, null, null, false, 32736)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumC۰۳۲۸d(String str, String str2, boolean z3, String str3, String str4, String str5, String str6, boolean z4, String str7, String str8, String str9, Integer num, boolean z5, int i3) {
        super(str, i);
        String str10 = (i3 & 32) != 0 ? null : str5;
        String str11 = (i3 & 64) != 0 ? null : str6;
        boolean z6 = (i3 & 128) != 0 ? false : z4;
        String str12 = (i3 & 256) != 0 ? null : str7;
        String str13 = (i3 & 512) != 0 ? null : str8;
        String str14 = (i3 & 1024) != 0 ? null : str9;
        Integer num2 = (i3 & 2048) == 0 ? num : null;
        boolean z7 = (i3 & 4096) != 0 ? false : z5;
        boolean z8 = (i3 & 8192) != 0;
        boolean z9 = (i3 & 16384) != 0;
        boolean z10 = (32768 & i3) != 0;
        boolean z11 = (i3 & 65536) != 0;
        this.f۴۱۳۰h = str;
        this.f۴۱۳۱i = str2;
        this.f۴۱۳۲j = z3;
        this.f۴۱۳۳k = str3;
        this.f۴۱۳۴l = str4;
        this.f۴۱۳۵m = str10;
        this.f۴۱۳۶n = str11;
        this.f۴۱۳۷o = z6;
        this.f۴۱۳۸p = str12;
        this.f۴۱۳۹q = str13;
        this.f۴۱۴۰r = str14;
        this.f۴۱۴۱s = num2;
        this.f۴۱۴۲t = z7;
        this.f۴۱۴۳u = z8;
        this.f۴۱۴۴v = z9;
        this.f۴۱۴۵w = z10;
        this.f۴۱۴۶x = z11;
    }

    public static EnumC۰۳۲۸d valueOf(String str) {
        return (EnumC۰۳۲۸d) Enum.valueOf(EnumC۰۳۲۸d.class, str);
    }

    public static EnumC۰۳۲۸d[] values() {
        return (EnumC۰۳۲۸d[]) f۴۱۲۶A.clone();
    }

    public final p۰۰۲a2.b a() {
        p۰۰۲a2.b bVarU = X.d.u();
        bVarU.addAll(Z1.o.S("--tls-ciphers", this.f۴۱۳۱i));
        String str = this.f۴۱۳۵m;
        if (str != null) {
            bVarU.addAll(Z1.o.S("--tls13-ciphers", str));
        }
        bVarU.addAll(Z1.o.S("--tls-groups", this.f۴۱۳۳k));
        String str2 = this.f۴۱۳۶n;
        if (str2 != null) {
            bVarU.addAll(Z1.o.S("--tls-key-shares", str2));
        }
        bVarU.addAll(Z1.o.S("--tls-sigalgs", this.f۴۱۳۴l));
        String str3 = this.f۴۱۳۸p;
        if (str3 != null) {
            bVarU.addAll(Z1.o.S("--tls-cert-compression", str3));
        }
        String str4 = this.f۴۱۳۹q;
        if (str4 != null) {
            bVarU.addAll(Z1.o.S("--tls-alps", str4));
        }
        String str5 = this.f۴۱۴۰r;
        if (str5 != null) {
            bVarU.addAll(Z1.o.S("--tls-trust-anchors", str5));
        }
        Integer num = this.f۴۱۴۱s;
        if (num != null) {
            bVarU.addAll(Z1.o.S("--tls-server-padding", String.valueOf(num.intValue())));
        }
        if (!this.f۴۱۳۲j) {
            bVarU.add("--disable-grease");
        }
        if (this.f۴۱۳۷o) {
            bVarU.add("--enable-grease-sigalgs");
        }
        if (this.f۴۱۴۲t) {
            bVarU.add("--enable-ech-grease");
        }
        if (!this.f۴۱۴۳u) {
            bVarU.add("--disable-ocsp-stapling");
        }
        if (!this.f۴۱۴۴v) {
            bVarU.add("--disable-sct");
        }
        if (!this.f۴۱۴۵w) {
            bVarU.add("--disable-session-ticket");
        }
        if (!this.f۴۱۴۶x) {
            bVarU.add("--disable-extension-permutation");
        }
        return X.d.m(bVarU);
    }
}
