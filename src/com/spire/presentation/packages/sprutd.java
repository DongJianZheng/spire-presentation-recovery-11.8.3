package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

public class sprutd {
   private sprcvd spr_u2020_ = new sprcvd();
   private final sprtzd spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   private SecureRandom spr_u201D_;
   private final int spr_u2031_;

   public sproa spr_u2535__u2013_/* $VF was: spr┵– */() throws sprlqd {
      return new sprgxd(this, this.spr_u2026_, this.spr_u2031_, this.spr_u201D_);
   }

   public sprutd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public sprutd(sprtzd sprtzd, int i) {
      this.spr_u2026_ = sprtzd;
      this.spr_u2031_ = i;
   }

   public sprutd(sprtzd sprtzd) {
      this(sprtzd, spr_u251D_/* $VF was: spr┝ */(sprtzd));
   }

   static {
      spr_u203C_.put(spripd.spr_uFE34_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(spripd.spr_uFE3C_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(spripd.spr_u203B_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u203C_.put(spripd.spr_u00AC_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(spripd.spr_u2013_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(spripd.spr_u2046_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
   }

   public static sprcvd spr_u2521__u21A0_(sprutd arg0) {
      return arg0.spr_u2020_;
   }

   private static int spr_u251D_(com.spire.presentation.packages.sprtzd arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprutd.spr_u203C_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.Integer recoveredValue2 = (java.lang.Integer)(recoveredValue1);
      java.lang.Integer recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         return (int)(-1);
      } else {
         int recoveredValue4 = ((java.lang.Integer)(recoveredValue3)).intValue();
         return (int)(recoveredValue4);
      }
   }
}
