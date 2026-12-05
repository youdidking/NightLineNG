package H1;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: renamed from: H1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۳۶a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۱a = new p۰۳۷k1.d("kind");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۳b = new p۰۳۷k1.d("apiAddress");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۵c = new p۰۳۷k1.d("apiSni");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۷d = new p۰۳۷k1.d("apiHost");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۹e = new p۰۳۷k1.d("fragment");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۱f = new p۰۳۷k1.d("fragmentSize");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۳g = new p۰۳۷k1.d("fragmentDelay");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۵h = new p۰۳۷k1.d("ech");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۷i = new p۰۳۷k1.d("echDns");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۹j = new p۰۳۷k1.d("echDomain");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۱k = new p۰۳۷k1.d("fingerprint");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۳l = new p۰۳۷k1.d("exitNodeName");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۵m = new p۰۳۷k1.d("commandOverride");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۷n = new p۰۳۷k1.d("dark_edition");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۹o = new p۰۳۷k1.d("language_fa");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۱p = new p۰۳۷k1.d("dateline_city");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۲q = new p۰۳۷k1.d("dateline_country");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۴r = new p۰۳۷k1.d("dateline_isp");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۶s = new p۰۳۷k1.d("dateline_ip");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۸t = new p۰۳۷k1.d("dateline_epoch_day");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۰u = new p۰۳۷k1.d("language_set");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۲v = new p۰۳۷k1.d("connection_mode");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۴w = new p۰۳۷k1.d("auto_reg_route");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۶x = new p۰۳۷k1.d("auto_last_action_kind");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۸y = new p۰۳۷k1.d("auto_last_action_detail");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۵۰z = new p۰۳۷k1.d("auto_last_action_name");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۵۵A = new p۰۳۷k1.d("auto_last_action_at_ms");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۵۷B = new p۰۳۷k1.d("auto_operator");
    public static final p۰۳۷k1.d C = new p۰۳۷k1.d("auto_operator_fa");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۰D = new p۰۳۷k1.d("auto_country_code");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۲E = new p۰۳۷k1.d("auto_iran_isp");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۴F = new p۰۳۷k1.d("auto_network_kind");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۶G = new p۰۳۷k1.d("auto_sensed_at_ms");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۸H = new p۰۳۷k1.d("engine_pref");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۰I = new p۰۳۷k1.d("panel_profile");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۲J = new p۰۳۷k1.d("proxy_only");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۴K = new p۰۳۷k1.d("iran_mode");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۶L = new p۰۳۷k1.d("custom_direct");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۸M = new p۰۳۷k1.d("custom_proxy");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۰N = new p۰۳۷k1.d("custom_block");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۲O = new p۰۳۷k1.d("lan_bypass");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۴P = new p۰۳۷k1.d("mtu");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۵Q = new p۰۳۷k1.d("auto_reconnect");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۷R = new p۰۳۷k1.d("net_change");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۹S = new p۰۳۷k1.d("per_app_mode");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۱T = new p۰۳۷k1.d("per_app_packages");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۳U = new p۰۳۷k1.d("remote_dns");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۵V = new p۰۳۷k1.d("direct_dns");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۷W = new p۰۳۷k1.d("private_doh");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۸X = new p۰۳۷k1.d("block_ads");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۹Y = new p۰۳۷k1.d("block_quic");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۰Z = new p۰۳۷k1.d("socks_port");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۲a0 = new p۰۳۷k1.d("http_port");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۴b0 = new p۰۳۷k1.d("allow_lan");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۶c0 = new p۰۳۷k1.d("xray_default_transport");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۰۸d0 = new p۰۳۷k1.d("xray_default_security");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۰e0 = new p۰۳۷k1.d("xray_default_sni");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۲f0 = new p۰۳۷k1.d("xray_mux");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۴g0 = new p۰۳۷k1.d("xray_sniffing");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۶h0 = new p۰۳۷k1.d("xray_fake_dns");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۱۸i0 = new p۰۳۷k1.d("xray_stats");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۰j0 = new p۰۳۷k1.d("log_level");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۲k0 = new p۰۳۷k1.d("sb_tun_stack");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۴l0 = new p۰۳۷k1.d("sb_auto_route");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۶m0 = new p۰۳۷k1.d("sb_strict_route");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۲۸n0 = new p۰۳۷k1.d("sb_urltest");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۰o0 = new p۰۳۷k1.d("sort_mode");
    public static final p۰۳۷k1.d p0 = new p۰۳۷k1.d("masque_transport");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۳q0 = new p۰۳۷k1.d("masque_endpoint_set");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۵r0 = new p۰۳۷k1.d("masque_port");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۷s0 = new p۰۳۷k1.d("masque_sni");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۳۹t0 = new p۰۳۷k1.d("masque_dns_preset");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۱u0 = new p۰۳۷k1.d("masque_tunnel_ipv6");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۳v0 = new p۰۳۷k1.d("masque_mtu");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۵w0 = new p۰۳۷k1.d("masque_keepalive");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۷x0 = new p۰۳۷k1.d("masque_node_count");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۴۹y0 = new p۰۳۷k1.d("confirm_remove");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۱۵۱z0 = new p۰۳۷k1.d("start_on_boot");

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۵۶A0 = new p۰۳۷k1.d("append_http_proxy");

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۵۸B0 = new p۰۳۷k1.d("ipv6_enabled");

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۵۹C0 = new p۰۳۷k1.d("socks_username");

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۱D0 = new p۰۳۷k1.d("socks_password");

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۳E0 = new p۰۳۷k1.d("xray_mux_concurrency");

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۵F0 = new p۰۳۷k1.d("xray_mux_xudp_concurrency");

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۷G0 = new p۰۳۷k1.d("xray_mux_xudp_quic_reject");

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۶۹H0 = new p۰۳۷k1.d("xray_route_only");

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۱I0 = new p۰۳۷k1.d("xray_domain_strategy");

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۳J0 = new p۰۳۷k1.d("xray_dns_hosts");

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۵K0 = new p۰۳۷k1.d("xray_dns_serve_stale");

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۷L0 = new p۰۳۷k1.d("xray_dns_parallel_query");

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۷۹M0 = new p۰۳۷k1.d("hev_log_level");

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۱N0 = new p۰۳۷k1.d("hev_tcp_timeout_sec");

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۳O0 = new p۰۳۷k1.d("hev_udp_timeout_sec");
    public static final p۰۳۷k1.d P0 = new p۰۳۷k1.d("sb_dns_strategy");

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۶Q0 = new p۰۳۷k1.d("sb_fake_dns");

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۸۸R0 = new p۰۳۷k1.d("sb_sniffing");

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۰S0 = new p۰۳۷k1.d("alan_enabled");

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۲T0 = new p۰۳۷k1.d("alan_default_method");

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۴U0 = new p۰۳۷k1.d("alan_memory_guard_minutes");

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final p۰۳۷k1.d f۳۰۹۶V0 = new p۰۳۷k1.d("aether_listen_port");

    public static String a(String str) {
        p۰۴۵m2.j.f(str, "encoded");
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode.length <= 12) {
                return null;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, b(), new GCMParameterSpec(128, bArrDecode, 0, 12));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
            p۰۴۵m2.j.e(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, p۰۷۱u2.a.f۱۱۶۰۰a);
        } catch (Exception unused) {
            return null;
        }
    }

    public static SecretKey b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKeyGenerateKey;
        String str;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("nightline_sub_url_key", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            secretKeyGenerateKey = secretKeyEntry.getSecretKey();
            str = "getSecretKey(...)";
        } else {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder("nightline_sub_url_key", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            secretKeyGenerateKey = keyGenerator.generateKey();
            str = "generateKey(...)";
        }
        p۰۴۵m2.j.e(secretKeyGenerateKey, str);
        return secretKeyGenerateKey;
    }
}
