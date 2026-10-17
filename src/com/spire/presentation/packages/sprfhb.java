package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class sprfhb {
   private static Set spr_u203C_ = new HashSet();
   private static Map spr_u201D_ = new HashMap();
   private static Set spr_u2031_ = new HashSet();

   static {
      spr_u201D_.put(sprm.spr_u2528_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprm.spr_u2513_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u201D_.put(sprm.spr_u21AE_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u201D_.put(sprm.spr_u251E_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprm.spr_u201C_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprm.spr_u2520_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u2031_.add(sprm.spr_u2528_);
      spr_u2031_.add(sprm.spr_u2513_);
      spr_u203C_.add(sprm.spr_u21AE_);
      spr_u203C_.add(sprm.spr_u21AE_);
   }

   public static int spr_u251D_/* $VF was: spr┝ */(sprtzd sprtzd) {
      return (Integer)spr_u201D_.get(sprtzd);
   }

   public static sprt spr_u21AE__u203B_/* $VF was: spr↮※ */(sprtzd sprtzd, sprko sprko, int i, sprfbe sprfbe, char[] achar) {
      sprbyca sprbyca = new sprbyca(sprko);
      sprbyca.spr_u2508__u2031_/* $VF was: spr┈‱ */(
         sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar), sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue()
      );
      if (spr_u2449__u2042_/* $VF was: spr⑉⁂ */(sprtzd)) {
         return sprbyca.spr_u2122__u2031_/* $VF was: spr™‱ */(spr_u251D_/* $VF was: spr┝ */(sprtzd));
      }

      sprt sprt = sprbyca.spr_u222F__u2030_/* $VF was: spr∯‰ */(spr_u251D_/* $VF was: spr┝ */(sprtzd), i * 8);
      if (spr_u250B__u203B_/* $VF was: spr┋※ */(sprtzd)) {
         sprlhd.spr_u2509__u2030_/* $VF was: spr┉‰ */(((sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */());
      }

      return sprt;
   }

   public static boolean spr_u2449__u2042_/* $VF was: spr⑉⁂ */(sprtzd sprtzd) {
      return spr_u2031_.contains(sprtzd);
   }

   public static boolean spr_u250B__u203B_/* $VF was: spr┋※ */(sprtzd sprtzd) {
      return spr_u203C_.contains(sprtzd);
   }

   public static sprha spr_u25A1__u2042_/* $VF was: spr□⁂ */(sprtzd sprtzd, sprko sprko, sprfbe sprfbe, char[] achar) {
      sprbyca sprbyca = new sprbyca(sprko);
      sprbyca.spr_u2508__u2031_/* $VF was: spr┈‱ */(
         sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar), sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue()
      );
      sprnld sprnld = (sprnld)sprbyca.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprko.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8);
      sprced sprced;
      (sprced = new sprced(sprko)).spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprnld);
      return new sprjeb(sprtzd, sprfbe, sprced, achar);
   }

   public static sprknd spr_u2532__u2042_/* $VF was: spr┲⁂ */(sprtzd sprtzd) {
      sprff sprff;
      if (!sprtzd.equals(sprm.spr_u21AE_) && !sprtzd.equals(sprm.spr_u251E_)) {
         if (!sprtzd.equals(sprm.spr_u201C_) && !sprtzd.equals(sprm.spr_u2520_)) {
            throw new IllegalStateException(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r.\u0013.\u00177\u0016`\u0019,\u001f/\n)\f(\u0015"));
         }

         sprff = new sprsmd();
      } else {
         sprff = new sprrld();
      }

      return new sprknd(new sprgnd(sprff), new sprwfd());
   }
}
