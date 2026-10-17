/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprigi;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.spruaf;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprezh
implements AlgorithmParameterSpec {
    public static final int spr_u2019_ = 20;
    public static final int spr_u00B6_ = 0;
    public static final int spr_u201C_ = 16;
    public static final int spr_u2018_ = 8;
    private Map spr_u2020_;
    public static final int spr_u2026_ = 12;
    public static final int spr_u203C_ = 4;
    public static final int spr_u201D_ = 63;
    public static final int spr_u2031_ = 48;

    public byte[] spr_u2447_() {
        return sproze.spr_u2592__u201D_((byte[])((byte[])this.spr_u2020_.get(spruaf.spr_u2449__u201D_((int)0))));
    }

    public byte[] spr_u2589__u201C_() {
        return sproze.spr_u2592__u201D_((byte[])((byte[])this.spr_u2020_.get(spruaf.spr_u2449__u201D_((int)16))));
    }

    public byte[] spr_u257C__u2031_() {
        return sproze.spr_u2592__u201D_((byte[])((byte[])this.spr_u2020_.get(spruaf.spr_u2449__u201D_((int)8))));
    }

    public static String spr_u2156__u201C_(String s) {
        int n = s.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 2 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(s.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(s.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public byte[] spr_u2157_() {
        return sproze.spr_u2592__u201D_((byte[])((byte[])this.spr_u2020_.get(spruaf.spr_u2449__u201D_((int)12))));
    }

    public sprezh() {
        this(new HashMap());
    }

    private /* synthetic */ sprezh(Map map) {
        this.spr_u2020_ = Collections.unmodifiableMap(map);
    }

    public /* synthetic */ sprezh(Map arg0, sprigi arg1) {
        this(arg0);
    }

    public static /* synthetic */ Map spr_u2595__u233C_(sprezh arg0) {
        return arg0.spr_u2020_;
    }

    public byte[] spr_u2587__u2013_() {
        return sproze.spr_u2592__u201D_((byte[])((byte[])this.spr_u2020_.get(spruaf.spr_u2449__u201D_((int)20))));
    }

    public Map spr_u25D1_() {
        return this.spr_u2020_;
    }
}

