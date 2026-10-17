/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdsh
 *  com.spire.presentation.packages.sprmqr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdsh;
import com.spire.presentation.packages.sprmqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrhr
extends recovery.build.EnumBase<sprrhr> {
    public static final /* enum */ sprrhr spr_u2021_;
    public static final /* enum */ sprrhr spr_u2022_;
    public static final /* enum */ sprrhr spr_u00AE_;
    private int spr_u00A9_;
    public static final /* enum */ sprrhr spr_u2019_;
    public static final /* enum */ sprrhr spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprrhr spr_u2018_;
    public static final /* enum */ sprrhr spr_u2020_;
    public static final /* enum */ sprrhr spr_u2026_;
    private static final /* synthetic */ sprrhr[] spr_u203C_;
    public static final /* enum */ sprrhr spr_u201D_;
    public static final /* enum */ sprrhr spr_u2031_;

    private sprrhr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u00A9_ = value;
    }

    public static sprrhr[] values() {
        return (sprrhr[])spr_u203C_.clone();
    }

    public static sprrhr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrhr.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u00A9_;
    }

    static {
        spr_u2031_ = new sprrhr(sprmqr.spr_u2156__u201C_("|\tr\u0016p\u0015v\u0012z"), 0, sprdsh.spr_u2156__u201C_("`.N1L2J5F"), 0);
        spr_u00AE_ = new sprrhr(sprmqr.spr_u2156__u201C_("|\tq\bz\u0005k\tm\u0019~\nx\tm\u000fk\u000er"), 1, sprdsh.spr_u2156__u201C_("`.M/F\"W.Q\u001eb-D.Q(W)N"), 1);
        spr_u2022_ = new sprrhr(sprmqr.spr_u2156__u201C_("|\u001f|\nz\u0019~\nx\tm\u000fk\u000er"), 2, sprdsh.spr_u2156__u201C_("`8@-F\u001eb-D.Q(W)N"), 2);
        spr_u201D_ = new sprrhr(sprmqr.spr_u2156__u201C_("w\u000fz\u0014~\u0014|\u000ef\u0019|\u000ev\n{\u0019~\nx\tm\u000fk\u000er"), 3, sprdsh.spr_u2156__u201C_("k(F3B3@)Z\u001e`)J-G\u001eb-D.Q(W)N"), 3);
        spr_u2019_ = new sprrhr(sprmqr.spr_u2156__u201C_("\u000ev\u0003m\u0007m\u0005w\u001f`\u0014p\tk\u0019~\nx\tm\u000fk\u000er"), 4, sprdsh.spr_u2156__u201C_("\tJ$Q Q\"K8|\u0013L.W\u001eb-D.Q(W)N"), 4);
        spr_u2018_ = new sprrhr(sprmqr.spr_u2156__u201C_("\nv\bz\u0007m\u0019~\nx\tm\u000fk\u000er"), 5, sprdsh.spr_u2156__u201C_("\rJ/F Q\u001eb-D.Q(W)N"), 5);
        spr_u00B6_ = new sprrhr(sprmqr.spr_u2156__u201C_("o\u001fm\u0007r\u000f{\u0019~\nx\tm\u000fk\u000er"), 6, sprdsh.spr_u2156__u201C_("s8Q N(G\u001eb-D.Q(W)N"), 6);
        spr_u2021_ = new sprrhr(sprmqr.spr_u2156__u201C_("l\b~\rz\u0019~\nx\tm\u000fk\u000er"), 7, sprdsh.spr_u2156__u201C_("p/B*F\u001eb-D.Q(W)N"), 7);
        spr_u2026_ = new sprrhr(sprmqr.spr_u2156__u201C_("l\u0016~\u0005z\u0019~\nx\tm\u000fk\u000er"), 8, sprdsh.spr_u2156__u201C_("p1B\"F\u001eb-D.Q(W)N"), 8);
        spr_u2020_ = new sprrhr(sprmqr.spr_u2156__u201C_("\u0012z\u001ek\u0019~\nx\tm\u000fk\u000er"), 9, sprdsh.spr_u2156__u201C_("\u0015F9W\u001eb-D.Q(W)N"), 9);
        sprrhr[] sprrhrArray = new sprrhr[10];
        sprrhrArray[0] = spr_u2031_;
        sprrhrArray[1] = spr_u00AE_;
        sprrhrArray[2] = spr_u2022_;
        sprrhrArray[3] = spr_u201D_;
        sprrhrArray[4] = spr_u2019_;
        sprrhrArray[5] = spr_u2018_;
        sprrhrArray[6] = spr_u00B6_;
        sprrhrArray[7] = spr_u2021_;
        sprrhrArray[8] = spr_u2026_;
        sprrhrArray[9] = spr_u2020_;
        spr_u203C_ = sprrhrArray;
    }
}

