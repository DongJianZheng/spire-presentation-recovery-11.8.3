package com.spire.presentation.packages;

public class sprcyda {
   private int spr_u2018_;
   private String spr_u2020_;
   private sprrxja<Byte> spr_u2026_ = new sprrxja<>();
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static sprcyda spr_u2594__u2122_/* $VF was: spr▔™ */(sprovda sprovda, int i, int[] aint) {
      String s = sprovda.spr_u322C__u20DD__u215F_/* $VF was: spr㈬⃝⅟ */(aint);
      int j = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprovda.spr_u224C__u2122_/* $VF was: spr≌™ */(aint), 8);
      int k = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprovda.spr_u224C__u2122_/* $VF was: spr≌™ */(aint), 8);
      int l = sprovda.spr_uFE34__u2122_/* $VF was: spr︴™ */(aint);
      int i1 = sprovda.spr_u224C__u2122_/* $VF was: spr≌™ */(aint);
      sprcyda sprcyda = new sprcyda();
      sprcyda.spr_u2020_ = s;
      sprcyda.spr_u2031_ = j;
      sprcyda.spr_u203C_ = k;
      sprcyda.spr_u2018_ = l;
      sprcyda.spr_u201D_ = i1;
      sprcyda.spr_u2026_ = new sprrxja<>(sprovda.spr_u25CD__u2122_/* $VF was: spr◍™ */(), aint[0], spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i1, 8));
      aint[0] += spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i1, 8);
      switch (k) {
         case 1:

            switch (j) {
               case 1:
                  return new sprltda(sprcyda);
               case 5:
                  return new sprezda(sprcyda);
               case 12:
                  return new sprxzda(sprcyda);
               case 28:
                  return new spruaea(sprcyda);
            }
         default:
            return sprcyda;
      }
   }

   public int spr_u258B__u215F_/* $VF was: spr▋⅟ */() {
      return this.spr_u2018_;
   }

   public void spr_u258A__u2122_/* $VF was: spr▊™ */(sprcyda sprcyda) {
      this.spr_u2020_ = sprcyda.spr_u2020_;
      this.spr_u2031_ = sprcyda.spr_u2031_;
      this.spr_u203C_ = sprcyda.spr_u203C_;
      this.spr_u2018_ = sprcyda.spr_u2018_;
      this.spr_u201D_ = sprcyda.spr_u201D_;
      sprcyda.spr_u2026_.spr_u2531__u2447__uFEFF__u2014_/* $VF was: spr┱⑇﻿— */(this.spr_u2026_);
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public sprrxja<Byte> spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2026_;
   }

   public int spr_uFE3B__u2122_/* $VF was: spr︻™ */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      String s = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "\u0019\n:\u000emK,[*Gw?.\u001b2Qw\u0010f\u0016{K\u0014\u00076\u0018$Qw\u0010e\u0016{K\u0003\u001f;Qw\u0010d\u0016{K\u0013\n#\nw\u00072\u00050\u001f?Qw\u0010c\u0016"
      );
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = this.spr_u2020_;
      aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
      aobject[2] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_);
      aobject[3] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_);
      aobject[4] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2534__u00AE_/* $VF was: spr┴® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }
}
