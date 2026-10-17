package com.spire.presentation.packages;

import java.util.Iterator;

public class sprgqz extends sprzmz {
   public sprdlz spr_u2026_;
   public spralz spr_u203C_;
   public static String spr_u201D_ = "polygon";
   public sprzjz spr_u2031_;

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u2031_;
   }

   public spralz spr_u06E9__u2593_/* $VF was: spr۩▓ */() {
      return this.spr_u203C_;
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u2026_;
   }

   public void spr_u252D__u2593_/* $VF was: spr┭▓ */(spralz spralz) {
      this.spr_u203C_ = spralz;
   }

   public void spr_u2534__u2592_/* $VF was: spr┴▒ */(sprwvn sprwvn) {
      if (sprwvn.size() > 0) {
         String s = "";

         Iterator a;
         for (Iterator iterator1 = a = this.spr_u2593__u00A7_/* $VF was: spr▓§ */().iterator(); iterator1.hasNext(); iterator1 = a) {
            int[] aint = (int[])a.next();
            s = new StringBuilder().insert(0, s).append(aint[0]).append(",").append(aint[1]).append(" ").toString();
         }

         this.spr_u252E__u253B_/* $VF was: spr┮┻ */("points", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s));
      }
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u2031_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u2026_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u203C_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u2031_ = sprzjz;
   }

   public sprgqz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u2026_ = sprdlz;
   }

   public com.spire.presentation.packages.sprwvn spr_u2593__u00A7_() {
      java.lang.String recoveredValue0 = "points";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprgqz)(this)).spr_u25A0__u250E_();
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprgqz)(this)).spr_u258B__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprwvn recoveredValue5 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue7 = "";
      boolean recoveredValue8 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue3));
      if ((recoveredValue8 ? 1 : 0) != 0) {
         return (com.spire.presentation.packages.sprwvn)(recoveredValue6);
      } else {
         char[] recoveredValue9 = new char[2];
         recoveredValue9[0] = (char)(32);
         recoveredValue9[1] = (char)(44);
         char[] recoveredValue10 = recoveredValue9;
         java.lang.String[] recoveredValue11 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue3), (char[])(recoveredValue10));
         java.lang.String[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = 0;
         int recoveredValue14 = (int)(recoveredValue13);
         int recoveredValue15 = (int)(0);
         looprecoveredValue16: while (true) {
            int recoveredValue17 = recoveredValue12.length;
            if (recoveredValue15 >= recoveredValue17) {
               return (com.spire.presentation.packages.sprwvn)(recoveredValue6);
            } else {
               int[] recoveredValue18 = new int[2];
               int[] recoveredValue19 = recoveredValue18;
               java.lang.String recoveredValue20 = recoveredValue12[recoveredValue14];
               int recoveredValue21 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue20));
               recoveredValue19[0] = recoveredValue21;
               int recoveredValue22 = (recoveredValue14 + 1);
               java.lang.String recoveredValue23 = recoveredValue12[recoveredValue22];
               int recoveredValue24 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue23));
               recoveredValue19[1] = recoveredValue24;
               int recoveredValue25 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue6), (java.lang.Object)(recoveredValue19));
               int recoveredValue26 = (recoveredValue14 + 2);
               int recoveredValue27 = recoveredValue26;
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue14 = recoveredValue28;
               recoveredValue15 = recoveredValue29;
               continue looprecoveredValue16;
            }
         }
      }
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2031_ = new sprzjz(this);
      this.spr_u2026_ = new sprdlz(this);
      this.spr_u203C_ = new spralz(this);
   }
}
