/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnuia
 *  com.spire.presentation.packages.sprrsd
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnuia;
import com.spire.presentation.packages.sprrsd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprduaa
extends recovery.build.EnumBase<sprduaa> {
    public static final /* enum */ sprduaa spr_u00AE_;
    private static final /* synthetic */ sprduaa[] spr_u00A9_;
    public static final /* enum */ sprduaa spr_u2019_;
    public static final /* enum */ sprduaa spr_u00B6_;
    public static final /* enum */ sprduaa spr_u201C_;
    public static final /* enum */ sprduaa spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprduaa spr_u2026_;
    public static final /* enum */ sprduaa spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprduaa spr_u2031_;

    private sprduaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprduaa[] values() {
        return (sprduaa[])spr_u00A9_.clone();
    }

    static {
        spr_u201C_ = new sprduaa(sprrsd.spr_u2156__u201C_("\u001f\"\r:\t"), 0, sprnuia.spr_u2156__u201C_("d\u007fVgR"), 0);
        spr_u2019_ = new sprduaa(sprrsd.spr_u2156__u201C_("\t&\u0000#\u001c9\t"), 1, sprnuia.spr_u2156__u201C_("r{[~GdR"), 1);
        spr_u203C_ = new sprduaa(sprrsd.spr_u2156__u201C_("\u001e/\u000f>\r$\u000b&\t"), 2, sprnuia.spr_u2156__u201C_("erTcVyP{R"), 2);
        spr_u2018_ = new sprduaa(sprrsd.spr_u2156__u201C_("&\u0005$\t"), 3, sprnuia.spr_u2156__u201C_("[^yR"), 3);
        spr_u2026_ = new sprduaa(sprrsd.spr_u2156__u201C_("+\u0019>\u00035\u001f\"\r:\t"), 4, sprnuia.spr_u2156__u201C_("VBcXHd\u007fVgR"), 4);
        spr_u00B6_ = new sprduaa(sprrsd.spr_u2156__u201C_("\u001c#\u000f>\u00198\t5\n8\r'\t"), 5, sprnuia.spr_u2156__u201C_("g~TcBeRHqeVzR"), 5);
        spr_u00AE_ = new sprduaa(sprrsd.spr_u2156__u201C_(":\u0003&\u0015&\u0005$\t"), 6, sprnuia.spr_u2156__u201C_("GX{N{^yR"), 6);
        spr_u2031_ = new sprduaa(sprrsd.spr_u2156__u201C_("(\u0000#\u001c"), 7, sprnuia.spr_u2156__u201C_("U[~G"), 17);
        sprduaa[] sprduaaArray = new sprduaa[8];
        sprduaaArray[0] = spr_u201C_;
        sprduaaArray[1] = spr_u2019_;
        sprduaaArray[2] = spr_u203C_;
        sprduaaArray[3] = spr_u2018_;
        sprduaaArray[4] = spr_u2026_;
        sprduaaArray[5] = spr_u00B6_;
        sprduaaArray[6] = spr_u00AE_;
        sprduaaArray[7] = spr_u2031_;
        spr_u00A9_ = sprduaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprduaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprduaa.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprduaa spr_u2526__u3180_(long value) {
        int a;
        sprduaa[] a2 = sprduaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrsd.spr_u2156__u201C_("$#J$\u000b:\u000fl\u001e$\u0003?J?\u001e>\u0003\"\r\r\u0006%\r\"\u0007)\u00048"));
    }
}

