package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprgke extends sprvae {
   private int spr_u2018_ = 0;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private static int spr_u203C_ = 1;
   private static int spr_u201D_ = 2;
   private sprtzd spr_u2031_;

   @Override
   public sprtzd spr_u2511__u21C6_/* $VF was: spr┑⇆ */() {
      return this.spr_u2031_;
   }

   public sprgke(sprbne sprbne) {
      Enumeration enumeration;
      this.spr_u2031_ = sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */((enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement());

      while (enumeration.hasMoreElements()) {
         sprcce sprcce;
         switch ((sprcce = com.spire.presentation.packages.sprcce.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement())).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 1:

               this.spr_u250E__u21C6_/* $VF was: spr┎⇆ */(sprcce);
               break;
            case 2:
               this.spr_u2579__u21C7_/* $VF was: spr╹⇇ */(sprcce);
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{[E[AB@\u0015jp|aORIPJzL_KVZ\u0015\u0014"))
                     .append(sprcce.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                     .append(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("~xs(<2s'=f\u001a5<qkwe\u0014\u0000\u0007\u000331*:%\u0018#*\u0015'4&%'3!#"))
                     .toString()
               );
         }
      }

      if (this.spr_u2018_ != 3) {
         throw new IllegalArgumentException(
            sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\\]FG[I\u0015OGI@CP@A\u000e\u0018\u0010\u0015@ZZ\u0015O[\u000e|]Z\u0019\r\u001f\u0003|foe[WB\\M~KL}A\\@MA[GK")
         );
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local54_14 = sprlrex = new sprlre();
      sprlrex__local54_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local54_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprcce(1, this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprlrex__local54_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprcce(2, this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprpse(sprlrex__local54_14);
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u2020_;
   }

   public sprgke(sprtzd sprtzd, BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u2031_ = sprtzd;
      this.spr_u2020_ = biginteger;
      this.spr_u2026_ = biginteger1;
   }

   private void spr_u250E__u21C6_(com.spire.presentation.packages.sprcce arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_;
      int recoveredValue1 = com.spire.presentation.packages.sprgke.spr_u203C_;
      int recoveredValue2 = (recoveredValue0 & recoveredValue1);
      if (!(recoveredValue2 != 0)) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_;
         int recoveredValue4 = com.spire.presentation.packages.sprgke.spr_u203C_;
         int recoveredValue5 = (recoveredValue3 | recoveredValue4);
         ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_ = recoveredValue5;
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprcce)(arg0)).spr_u2540_();
         ((com.spire.presentation.packages.sprgke)(this)).spr_u2020_ = recoveredValue6;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbqy.spr_u2156__u201C_((java.lang.String)(("\u000b<\"&*&5s'?46'7?s562"))))));
      throw recoveredValue10;
   }

   private void spr_u2579__u21C7_(com.spire.presentation.packages.sprcce arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_;
      int recoveredValue1 = com.spire.presentation.packages.sprgke.spr_u201D_;
      int recoveredValue2 = (recoveredValue0 & recoveredValue1);
      if (!(recoveredValue2 != 0)) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_;
         int recoveredValue4 = com.spire.presentation.packages.sprgke.spr_u201D_;
         int recoveredValue5 = (recoveredValue3 | recoveredValue4);
         ((com.spire.presentation.packages.sprgke)(this)).spr_u2018_ = recoveredValue5;
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprcce)(arg0)).spr_u2540_();
         ((com.spire.presentation.packages.sprgke)(this)).spr_u2026_ = recoveredValue6;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfjo.spr_u2156__u201C_((java.lang.String)(("pVEA[K[Z\u0015OY\\POQW\u0015]PZ"))))));
      throw recoveredValue10;
   }
}
