/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprtea;

@sprtea
public final class sprfto {
    public int spr_u2020_;
    public int spr_u2026_;
    public int spr_u203C_;
    public int spr_u201D_;
    public int spr_u2031_;

    public sprfto() {
    }

    public static String spr_u2156__u201C_(String s) {
        int n = s.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4;
        int cfr_ignored_0 = 5 << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ 1;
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

    public sprfto(int n, int n2, int n3, int n4, int n5) {
        sprfto sprfto2 = this;
        sprfto sprfto3 = this;
        this.spr_u201D_ = n;
        sprfto3.spr_u203C_ = n2;
        sprfto3.spr_u2020_ = n3;
        sprfto2.spr_u2031_ = n4;
        sprfto2.spr_u2026_ = n5;
    }

    public boolean spr_u2522__u251E_() {
        return (this.spr_u2026_ & 0xFFFF & 1) != 0;
    }
}

