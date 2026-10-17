package com.spire.presentation.packages;

import com.spire.presentation.MetaCharacterType;

public class sprsfba {
   private MetaCharacterType spr_u00B6_;
   private static sprsfba spr_u201C_ = new sprsfba(MetaCharacterType.SLIDE_NUMER);
   private String spr_u2018_;
   private static sprsfba spr_u2020_ = new sprsfba(MetaCharacterType.FOOTER);
   private static sprsfba spr_u2026_ = new sprsfba(MetaCharacterType.GENERIC_DATE_TIME);
   private static sprsfba spr_u203C_ = new sprsfba(MetaCharacterType.HEADER);
   private int spr_u201D_ = 0;
   private static sprsfba[] spr_u2031_;

   public sprsfba(MetaCharacterType type) { this.spr_u00B6_ = type; }
   public sprsfba(MetaCharacterType type, int value) { this.spr_u00B6_ = type; this.spr_u201D_ = value; }

   public static sprsfba spr_u2591__u322D__u20DF_/* $VF was: spr░㈭⃟ */() {
      return spr_u2031_[0];
   }

   public static sprsfba spr_u2023__u322C__u20DD_/* $VF was: spr‣㈬⃝ */() {
      return spr_u2031_[3];
   }

   public static sprsfba spr_u2155__u322D__u20DF_/* $VF was: spr⅕㈭⃟ */() {
      return spr_u2031_[6];
   }

   static {
      sprsfba[] asprsfba = new sprsfba[13];
      boolean flag = true;
      boolean flag1 = false;
      asprsfba[0] = new sprsfba(MetaCharacterType.DATE_TIME, 0);
      asprsfba[1] = new sprsfba(MetaCharacterType.DATE_TIME, 1);
      asprsfba[2] = new sprsfba(MetaCharacterType.DATE_TIME, 2);
      asprsfba[3] = new sprsfba(MetaCharacterType.DATE_TIME, 3);
      asprsfba[4] = new sprsfba(MetaCharacterType.DATE_TIME, 4);
      asprsfba[5] = new sprsfba(MetaCharacterType.DATE_TIME, 5);
      asprsfba[6] = new sprsfba(MetaCharacterType.DATE_TIME, 6);
      asprsfba[7] = new sprsfba(MetaCharacterType.DATE_TIME, 7);
      asprsfba[8] = new sprsfba(MetaCharacterType.DATE_TIME, 8);
      asprsfba[9] = new sprsfba(MetaCharacterType.DATE_TIME, 9);
      asprsfba[10] = new sprsfba(MetaCharacterType.DATE_TIME, 10);
      asprsfba[11] = new sprsfba(MetaCharacterType.DATE_TIME, 11);
      asprsfba[12] = new sprsfba(MetaCharacterType.DATE_TIME, 12);
      spr_u2031_ = asprsfba;
   }

   public static sprsfba spr_u2042__u322C__u20DD_/* $VF was: spr⁂㈬⃝ */(int i) {
      return i >= 0 && i < spr_u2031_.length ? spr_u2031_[i] : new sprsfba(MetaCharacterType.DATE_TIME, i);
   }

   public int spr_u2529__u322D__u20DF_/* $VF was: spr┩㈭⃟ */() {
      return this.spr_u00B6_ == MetaCharacterType.DATE_TIME ? this.spr_u201D_ + 1 : 0;
   }

   public static sprsfba spr_u215E__u322D__u20DF_/* $VF was: spr⅞㈭⃟ */() {
      return spr_u2031_[2];
   }

   public static sprsfba spr_u2102__u322E__u20DE_/* $VF was: sprℂ㈮⃞ */() {
      return spr_u2031_[4];
   }

   public static sprsfba spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return spr_u203C_;
   }

   public static sprsfba spr_u244A__u322D__u20DF_/* $VF was: spr⑊㈭⃟ */() {
      return spr_u2020_;
   }

      public static boolean spr_u2103__u322D__u20DF_(com.spire.presentation.packages.sprsfba arg0, com.spire.presentation.packages.sprsfba arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(null));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
         return recoveredValue1;
      }
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.MetaCharacterType recoveredValue3 = ((com.spire.presentation.packages.sprsfba)(arg0)).spr_u00B6_;
      com.spire.presentation.MetaCharacterType recoveredValue4 = ((com.spire.presentation.packages.sprsfba)(arg1)).spr_u00B6_;
      if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(recoveredValue4))) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue5 = ((com.spire.presentation.packages.sprsfba)(arg0)).spr_u201D_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprsfba)(arg1)).spr_u201D_;
         if (recoveredValue5 != recoveredValue6) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprsfba)(arg0)).spr_u2018_;
            java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprsfba)(arg1)).spr_u2018_;
            boolean recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue8));
            if (!((recoveredValue9 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   @Override
   public int hashCode() {
      int a = this.spr_u00B6_.getValue() << 16 ^ this.spr_u201D_;
      if (this.spr_u2018_ != null) {
         a ^= this.spr_u2018_.hashCode();
      }

      return a;
   }

   public static sprsfba spr_u2523__u322D__u20DF_/* $VF was: spr┣㈭⃟ */(String s) {
      sprsfba sprsfba = new sprsfba(MetaCharacterType.RTF_FORMAT_DATE_TIME);
      sprsfba.spr_u2018_ = s;
      return sprsfba;
   }

   public static sprsfba spr_u2109__u322D__u20DF_/* $VF was: spr℉㈭⃟ */() {
      return spr_u2031_[12];
   }

   public static sprsfba spr_u251D__u322D__u20DF_/* $VF was: spr┝㈭⃟ */() {
      return spr_u2031_[10];
   }

   public static sprsfba spr_u2517__u322D__u20DF_/* $VF was: spr┗㈭⃟ */() {
      return spr_u2031_[11];
   }

   public static sprsfba spr_u2013__u322C__u20DD_/* $VF was: spr–㈬⃝ */() {
      return spr_u2031_[9];
   }

   public static sprsfba spr_u2500__u2540_/* $VF was: spr─╀ */() {
      return spr_u201C_;
   }

   public String spr_u201D__u322C__u20DD_/* $VF was: spr”㈬⃝ */() {
      return this.spr_u00B6_ == MetaCharacterType.RTF_FORMAT_DATE_TIME ? this.spr_u2018_ : null;
   }

   public MetaCharacterType spr_u222D__u250C_/* $VF was: spr∭┌ */() {
      return this.spr_u00B6_;
   }

   @Override
   public boolean equals(Object object) {
      sprsfba a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprsfba.class)) == null
         ? false
         : this.spr_u00B6_ == a.spr_u222D__u250C_/* $VF was: spr∭┌ */() && this.spr_u201D_ == a.spr_u201D_ && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2018_, a.spr_u2018_);
   }

   public static sprsfba spr_u252C__u322D__u20DF_/* $VF was: spr┬㈭⃟ */() {
      return spr_u2031_[8];
   }

   public static sprsfba spr_u258D__u322E__u20DE_/* $VF was: spr▍㈮⃞ */() {
      return spr_u2031_[5];
   }

   public static sprsfba spr_u253B__u322D__u20DF_/* $VF was: spr┻㈭⃟ */() {
      return spr_u2031_[1];
   }

   public static sprsfba spr_u2532__u322D__u20DF_/* $VF was: spr┲㈭⃟ */() {
      return spr_u2031_[7];
   }

      public static boolean spr_u2022__u322D__u20DF_(com.spire.presentation.packages.sprsfba arg0, com.spire.presentation.packages.sprsfba arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprsfba)(arg0)).equals((java.lang.Object)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprsfba spr_u2553__u322D__u20DF_/* $VF was: spr╓㈭⃟ */() {
      return spr_u2026_;
   }
}
