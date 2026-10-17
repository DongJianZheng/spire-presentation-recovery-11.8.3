package com.spire.presentation.packages;

public class sprxjz {
   private sprilz spr_u2026_;
   private String spr_u203C_ = ".odp";
   private static final String spr_u201D_ = ".odp";
   private sprcjz spr_u2031_;

   public void spr_u2511__u2593_/* $VF was: spr┑▓ */(sprcjz sprcjz) {
      this.spr_u2031_ = sprcjz;
      this.spr_u2026_ = sprcjz.spr_u203C_;
   }

   public void spr_u00AE__u2593_/* $VF was: spr®▓ */(String s) {
      String s1 = ".";
      if (s.startsWith(s1)) {
         this.spr_u203C_ = s;
      } else {
         this.spr_u203C_ = new StringBuilder().insert(0, s1).append(s).toString();
      }
   }

   public void spr_u201D__u2019_/* $VF was: spr”’ */(spreen spreen) throws Exception {
      this.spr_u222E__u2592_/* $VF was: spr∮▒ */(spreen);
      sprhdn sprhdn = new sprhdn(((sprgfja)spreen).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());

      try {
         this.spr_u2521__u2592_/* $VF was: spr┡▒ */(new sprdqz(sprhdn));
         sprhdn.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen);
      } finally {
         if (sprhdn != null) {
            sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   public void spr_u2159__u2592_/* $VF was: spr⅙▒ */(String s, spryyz spryyz) throws Exception {
      sprgfja sprgfja = new sprgfja(s, 2, 2);

      try {
         this.spr_u251F__u2592_/* $VF was: spr┟▒ */(sprgfja, spryyz, null);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u251F__u2592_/* $VF was: spr┟▒ */(spreen spreen, spryyz spryyz, sprkrz sprkrz) throws Exception {
      switch (sprdhz.spr_u2031_[spryyz.ordinal()]) {
         case 1:

            this.spr_u201D__u2019_/* $VF was: spr”’ */(spreen);
            return;
         default:
            throw new sprpjz(
               sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "^\u000ec\u0015*\u0003r\u0016e\u0014~Fl\tx\u000bk\u0012*\u000fyFd\t~Fc\u000bz\no\u000bo\b~\u0003nFl\txFE\"ZFs\u0003~H"
               )
            );
      }
   }

   public void spr_u2156__u2592_/* $VF was: spr⅖▒ */(spreen spreen, spryyz spryyz) throws Exception {
      this.spr_u251F__u2592_/* $VF was: spr┟▒ */(spreen, spryyz, null);
   }

   public sprxjz(String s) throws Exception {
      spreen spreen = null;

      try {
         spreen = new sprgfja(s, 3, 1, 1);
         this.spr_u2511__u2593_/* $VF was: spr┑▓ */(new sprcjz(spreen));
      } finally {
         if (spreen != null) {
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u2521__u2592_/* $VF was: spr┡▒ */(sprdqz sprdqz) {
      sprdqz.spr_u203C_ = true;
   }

   public sprxjz(spreen spreen) throws Exception {
      this.spr_u2031_ = new sprcjz(spreen);
   }

   public void spr_u251E__u2592_/* $VF was: spr┞▒ */(String s, spryyz spryyz, sprkrz sprkrz) throws Exception {
      sprgfja sprgfja = new sprgfja(s, 2, 2);

      try {
         this.spr_u251F__u2592_/* $VF was: spr┟▒ */(sprgfja, spryyz, sprkrz);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public String spr_u25CD__u2515_/* $VF was: spr◍┕ */() {
      return this.spr_u203C_;
   }

   private void spr_u222E__u2592_(com.spire.presentation.packages.spreen arg0) throws java.lang.Exception {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgfja);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return;
      } else {
         com.spire.presentation.packages.sprgfja recoveredValue1 = (com.spire.presentation.packages.sprgfja)(arg0);
         com.spire.presentation.packages.sprgfja recoveredValue2 = recoveredValue1;
         java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprgfja)(recoveredValue2)).spr_u232D__uFEFF__u2014_();
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprazia.spr_u2541__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue3));
         java.lang.String recoveredValue5 = ((java.lang.String)(recoveredValue4)).toLowerCase();
         ((com.spire.presentation.packages.sprxjz)(this)).spr_u00AE__u2593_((java.lang.String)(recoveredValue5));
         return;
      }
   }
}
