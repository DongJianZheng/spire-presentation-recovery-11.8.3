/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpdaa
 *  com.spire.presentation.packages.sprvnj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpdaa;
import com.spire.presentation.packages.sprvnj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkdba
extends recovery.build.EnumBase<sprkdba> {
    public static final /* enum */ sprkdba spr_u00AE_ = new sprkdba(sprpdaa.spr_u2156__u201C_("?\u0001>\u000b:\u00122\u00153\u0004\"q"), 0, sprvnj.spr_u2156__u201C_("JMkGo^gYfHW\u001d"), 0);
    public static final /* enum */ sprkdba spr_u00A9_;
    public static final /* enum */ sprkdba spr_u2019_;
    public static final /* enum */ sprkdba spr_u00B6_;
    public static final /* enum */ sprkdba spr_u201C_;
    public static final /* enum */ sprkdba spr_u2018_;
    public static final /* enum */ sprkdba spr_u2020_;
    private int spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprkdba spr_u201D_;
    private static final /* synthetic */ sprkdba[] spr_u2031_;

    public static sprkdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkdba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    private sprkdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    static {
        spr_u201C_ = new sprkdba(sprpdaa.spr_u2156__u201C_(")\u0005%\u0014\"q"), 1, sprvnj.spr_u2156__u201C_("\\IpXW\u001d"), 1);
        spr_u00A9_ = new sprkdba(sprpdaa.spr_u2156__u201C_("?\u0001>\u000b:\u00122\u00153\u0004\"r"), 2, sprvnj.spr_u2156__u201C_("JMkGo^gYfHW\u001e"), 2);
        spr_u201D_ = new sprkdba(sprpdaa.spr_u2156__u201C_(")\u0005%\u0014\"r"), 3, sprvnj.spr_u2156__u201C_("\\IpXW\u001e"), 3);
        spr_u2020_ = new sprkdba(sprpdaa.spr_u2156__u201C_(";\t1\f"), 4, sprvnj.spr_u2156__u201C_("NEd@"), 4);
        spr_u2018_ = new sprkdba(sprpdaa.spr_u2156__u201C_("<\u0003>\u00053\u0014\"q"), 5, sprvnj.spr_u2156__u201C_("IOkIfXW\u001d"), 5);
        spr_u2019_ = new sprkdba(sprpdaa.spr_u2156__u201C_("<\u0003>\u00053\u0014\"r"), 6, sprvnj.spr_u2156__u201C_("IOkIfXW\u001e"), 6);
        spr_u00B6_ = new sprkdba(sprpdaa.spr_u2156__u201C_("<\u0003>\u00053\u0014\"s"), 7, sprvnj.spr_u2156__u201C_("IOkIfXW\u001f"), 7);
        sprkdba[] sprkdbaArray = new sprkdba[8];
        sprkdbaArray[0] = spr_u00AE_;
        sprkdbaArray[1] = spr_u201C_;
        sprkdbaArray[2] = spr_u00A9_;
        sprkdbaArray[3] = spr_u201D_;
        sprkdbaArray[4] = spr_u2020_;
        sprkdbaArray[5] = spr_u2018_;
        sprkdbaArray[6] = spr_u2019_;
        sprkdbaArray[7] = spr_u00B6_;
        spr_u2031_ = sprkdbaArray;
    }

    public static sprkdba[] values() {
        return (sprkdba[])spr_u2031_.clone();
    }
}

