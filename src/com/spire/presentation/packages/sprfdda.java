package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprfdda implements sprsja {
   private static final sprmada spr_u2020_ = sprmada.spr_u2031_;
   private String spr_u2026_;
   private sprkne spr_u203C_;
   private sprije spr_u201D_;
   private sprnld spr_u2031_;

   @Override
   public sprnue spr_u2519__u2018_/* $VF was: spr┙‘ */(sprnld sprnld, SecureRandom securerandom) {
      byte[] abyte = sprnld.spr_u2447_/* $VF was: spr⑇ */();
      spryn sprynx;
      spryn sprynx__local16_13 = sprynx = spr_u2020_.spr_u2120__u2159_/* $VF was: spr℠⅙ */(this.spr_u201D_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      boolean flag = true;
      sprynx__local16_13.spr_u2510_/* $VF was: spr┐ */(true, new spraed(this.spr_u2031_, securerandom));
      sprlqe sprlqe = new sprlqe(sprynx__local16_13.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length));
      return new sprnue(new sprxne(this.spr_u203C_, this.spr_u201D_, sprlqe));
   }

   public void spr_u322D__u20DF__u215A_/* $VF was: spr㈭⃟⅚ */(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u00A7__u215A_/* $VF was: spr§⅚ */(sprkne sprkne) {
      this.spr_u203C_ = sprkne;
   }

   public void spr_u25CD__u215A_/* $VF was: spr◍⅚ */(sprnld sprnld) {
      this.spr_u2031_ = sprnld;
      this.spr_u201D_ = spr_u2243__u215B_/* $VF was: spr≃⅛ */(this.spr_u2026_, this.spr_u2031_);
   }


    private static  sprije spr_u2243__u215B_(String arg0, sprnld arg1) {
        if (sprraia.spr_u2521__u21C6__uFEFF__u2014_(arg0, "DES")) {
            return new sprije(sprm.spr_u2444_, sprume.spr_u201D_);
        }
        if (sprraia.spr_u2521__u21C6__uFEFF__u2014_(arg0, "RC2")) {
            return new sprije(sprm.spr_u2515_, new sprwre(58L));
        }
        if (sprraia.spr_u2521__u21C6__uFEFF__u2014_(arg0, sprtrda.spr_u2156__u201C_("\u001b\u000b\t"))) {
            sprtzd sprtzd2;
            int n = arg1.spr_u2447_().length * 8;
            if (n == 128) {
                sprtzd2 = sprdg.spr_u224B_;
            } else if (n == 192) {
                sprtzd2 = sprdg.spr_u201D_;
            } else if (n == 256) {
                sprtzd2 = sprdg.spr_u2018_;
            } else {
                throw new sprquha(sprsjo.spr_u2156__u201C_("%a h+l -'h5~%w)-%clL\t^"));
            }
            return new sprije(sprtzd2);
        }
        if (sprraia.spr_u2521__u21C6__uFEFF__u2014_(arg0, sprtrda.spr_u2156__u201C_("\u001d\u001f\u000b\u001e"))) {
            return new sprije(sprdn.spr_u2026_);
        }
        if (sprraia.spr_u2521__u21C6__uFEFF__u2014_(arg0, sprsjo.spr_u2156__u201C_("\u000fL\u0001H\u0000A\u0005L"))) {
            sprtzd sprtzd3;
            int n = arg1.spr_u2447_().length * 8;
            if (n == 128) {
                sprtzd3 = sprae.spr_u2031_;
            } else if (n == 192) {
                sprtzd3 = sprae.spr_u2020_;
            } else if (n == 256) {
                sprtzd3 = sprae.spr_u2018_;
            } else {
                throw new sprquha(sprtrda.spr_u2156__u201C_("3\"6+=/6n1+#=34?n3 z\r;#?\"6';"));
            }
            return new sprije(sprtzd3);
        }
        throw new sprquha(sprsjo.spr_u2156__u201C_("x\"f\"b;cll j#\u007f%y$`"));
    }
}
