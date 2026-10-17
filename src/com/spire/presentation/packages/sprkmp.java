package com.spire.presentation.packages;

@sprtea
public class sprkmp {
   private sprkhk spr_u2020_;
   private static final String spr_u2026_ = "Certificate must contain private key.";
   private spritha spr_u203C_;
   private sprpsha spr_u201D_;
   private sprjqj spr_u2031_;

   public static sprkmp spr_u2446__u2528_/* $VF was: spr⑆┨ */(byte[] abyte, String s) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         return sprkgp.spr_u215A__u2520_/* $VF was: spr⅚┠ */(sprpdja, s);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @Deprecated
   public static sprkmp spr_u2121__u2528_/* $VF was: spr℡┨ */(spritha spritha) {
      if (!spritha.spr_u3004__u222B__uFEFF__u2014_/* $VF was: spr〄∫﻿— */()) {
         throw new IllegalStateException("Certificate must contain private key.");
      } else {
         return spr_u2553__u2528_/* $VF was: spr╓┨ */(spritha);
      }
   }

   public static sprkmp spr_u2042__u2528_/* $VF was: spr⁂┨ */(String s, String s1, String s2) {
      sprgfja sprgfja = sprbhja.spr_uFE3B__u232B__uFEFF__u2014_/* $VF was: spr︻⌫﻿— */(s, 3);

      try {
         return sprkgp.spr_u222D__u2528_/* $VF was: spr∭┨ */(sprgfja, s1, s2);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public sprkhk spr_u2018__u2528_/* $VF was: spr‘┨ */() {
      return this.spr_u2020_;
   }

   public static sprkmp spr_u00A9__u2505_/* $VF was: spr©┅ */(String s, String s1) {
      sprgfja sprgfja = sprbhja.spr_uFE3B__u232B__uFEFF__u2014_/* $VF was: spr︻⌫﻿— */(s, 3);

      try {
         return sprkgp.spr_u215A__u2520_/* $VF was: spr⅚┠ */(sprgfja, s1);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public String spr_u224B__u2528_/* $VF was: spr≋┨ */(sprlem sprlem) {
      sprxjm[] asprxjm;
      return (asprxjm = this.spr_u2031_.spr_u232C__u2013_/* $VF was: spr⌬– */().spr_u2583__u2500_/* $VF was: spr▃─ */(sprlem)) != null && asprxjm.length > 0 ? asprxjm[0].toString() : null;
   }

   public sprpsha spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u201D_;
   }

   public spritha spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u203C_;
   }

   public static sprkmp spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return new sprkmp();
   }

   public void spr_u2157__u2520_/* $VF was: spr⅗┠ */(sprkhk sprkhk) {
      this.spr_u2020_ = sprkhk;
   }

   public static sprkmp spr_uFE34__u2528_/* $VF was: spr︴┨ */(byte[] abyte, sprosja sprosja) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         return sprkgp.spr_u215A__u2520_/* $VF was: spr⅚┠ */(sprpdja, sprkgp.spr_u25A0__u2528_/* $VF was: spr■┨ */(sprosja));
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u253B__u2528_/* $VF was: spr┻┨ */(sprpsha sprpsha) {
      this.spr_u201D_ = sprpsha;
   }

   public void spr_u2578__u2528_/* $VF was: spr╸┨ */(sprjqj sprjqj) {
      this.spr_u2031_ = sprjqj;
      this.spr_u232D__u2018_/* $VF was: spr⌭‘ */(sprkgp.spr_u2535__u2528_/* $VF was: spr┵┨ */(this.spr_u2031_));
   }

   public void spr_u232D__u2018_/* $VF was: spr⌭‘ */(spritha spritha) {
      this.spr_u203C_ = spritha;
   }

   public sprjqj spr_u2517__u2528_/* $VF was: spr┗┨ */() {
      return this.spr_u2031_;
   }

   private static com.spire.presentation.packages.sprkmp spr_u2553__u2528_(com.spire.presentation.packages.spritha arg0) {
      com.spire.presentation.packages.sprkmp recoveredValue1 = new com.spire.presentation.packages.sprkmp();
      com.spire.presentation.packages.sprkmp recoveredValue2 = recoveredValue1;
      recoveredValue2.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprcxda recoveredValue3 = ((com.spire.presentation.packages.spritha)(arg0)).spr_u25D1__u2042_();
      com.spire.presentation.packages.sprpsha recoveredValue4 = (com.spire.presentation.packages.sprpsha)(recoveredValue3);
      recoveredValue2.spr_u201D_ = recoveredValue4;
      com.spire.presentation.packages.sprjqj recoveredValue5 = com.spire.presentation.packages.sprkgp.spr_u2122__u2528_((com.spire.presentation.packages.spritha)(arg0));
      recoveredValue2.spr_u2031_ = recoveredValue5;
      com.spire.presentation.packages.sprcxda recoveredValue6 = ((com.spire.presentation.packages.spritha)(arg0)).spr_u25D1__u2042_();
      com.spire.presentation.packages.sprkhk recoveredValue7 = com.spire.presentation.packages.sprkgp.spr_u201C__u2528_((com.spire.presentation.packages.sprcxda)(recoveredValue6));
      recoveredValue2.spr_u2020_ = recoveredValue7;
      return (com.spire.presentation.packages.sprkmp)(recoveredValue2);
   }
}
