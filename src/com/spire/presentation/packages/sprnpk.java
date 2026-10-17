package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgo;
import com.spire.presentation.packages.sprjfk;
import com.spire.presentation.packages.sprjjk;
import com.spire.presentation.packages.sprjok;
import com.spire.presentation.packages.sprlhk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprry;
import com.spire.presentation.packages.spruaz;
import com.spire.presentation.packages.sprufk;
import com.spire.presentation.packages.sprybl;
import java.security.SecureRandom;

public class sprnpk {
   private final SecureRandom spr_u2020_;
   private final sprgo spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_ = 256;

   public sprnpk spr_u251F__uFE34_/* $VF was: spr┟︴ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprlhk spr_u257F__u2444_/* $VF was: spr╿⑄ */(sprgf sprgf, byte[] abyte, boolean i) {
      return new sprlhk(this.spr_u2020_, this.spr_u2026_.spr_u2534_/* $VF was: spr┴ */(this.spr_u203C_), new sprjok(sprgf, abyte, this.spr_u201D_, this.spr_u2031_), (boolean)i);
   }

   public sprnpk() {
      this(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), false);
   }

   public sprnpk spr_u215A__uFE34_/* $VF was: spr⅚︴ */(byte[] abyte) {
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprnpk(SecureRandom securerandom, boolean i) {
      this.spr_u203C_ = 256;
      this.spr_u2020_ = securerandom;
      this.spr_u2026_ = new sprjfk(this.spr_u2020_, (boolean)i);
   }

   public sprnpk spr_u2529__uFE34_/* $VF was: spr┩︴ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public sprnpk(sprgo sprgo) {
      this.spr_u203C_ = 256;
      this.spr_u2020_ = null;
      this.spr_u2026_ = sprgo;
   }

   public sprlhk spr_u2513__u2446_/* $VF was: spr┓⑆ */(spraq spraq, byte[] abyte, boolean i) {
      return new sprlhk(this.spr_u2020_, this.spr_u2026_.spr_u2534_/* $VF was: spr┴ */(this.spr_u203C_), new sprufk(spraq, abyte, this.spr_u201D_, this.spr_u2031_), (boolean)i);
   }

   public sprlhk spr_u244A__u2446_/* $VF was: spr⑊⑆ */(sprmr sprmr, int i, byte[] abyte, boolean j) {
      return new sprlhk(this.spr_u2020_, this.spr_u2026_.spr_u2534_/* $VF was: spr┴ */(this.spr_u203C_), new sprjjk(sprmr, i, abyte, this.spr_u201D_, this.spr_u2031_), (boolean)j);
   }

   public static /* synthetic */ String spr_u2531__u2444_(sprgf arg0) {
        return sprnpk.spr_u2446__u2446_(arg0);
    }

   private static java.lang.String spr_u2446__u2446_(com.spire.presentation.packages.sprgf arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2589_();
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.lang.String)(recoveredValue0)).indexOf((int)(45));
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 <= 0) {
         return (java.lang.String)(recoveredValue1);
      } else {
         java.lang.String recoveredValue4 = "\"g0\u001c";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.spruaz.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue5));
         if (!((recoveredValue6 ? 1 : 0) != 0)) {
            java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder();
            java.lang.String recoveredValue9 = ((java.lang.String)(recoveredValue1)).substring((int)(0), (int)(recoveredValue3));
            java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue8)).insert((int)(0), (java.lang.String)(recoveredValue9));
            int recoveredValue11 = (recoveredValue3 + 1);
            java.lang.String recoveredValue12 = ((java.lang.String)(recoveredValue1)).substring((int)(recoveredValue11));
            java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue10)).append((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).toString();
            return (java.lang.String)(recoveredValue14);
         }
         return (java.lang.String)(recoveredValue1);
      }
   }
}
