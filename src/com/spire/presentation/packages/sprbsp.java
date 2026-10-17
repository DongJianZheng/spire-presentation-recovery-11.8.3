package com.spire.presentation.packages;

import java.io.IOException;

public final class sprbsp implements sprrca {
   public int spr_u2018_;
   public short spr_u2020_;
   private final sprsia spr_u2026_;
   public byte spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2026_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   @Override
   public void close() throws IOException {
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      sprbsp sprbsp = this;

      while (sprbsp.spr_u2018_ == 0) {
         this.spr_u2026_.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(this.spr_u2020_);
         this.spr_u2020_ = 0;
         if ((this.spr_u203C_ & 4) != 0) {
            return -1L;
         }

         sprbsp = this;
         this.spr_u2591__u2535_/* $VF was: spr░┵ */();
      }

      long j;
      if ((j = this.spr_u2026_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, Math.min(i, this.spr_u2018_))) == -1L) {
         return -1L;
      }

      this.spr_u2018_ = (int)(this.spr_u2018_ - j);
      return j;
   }

   public sprbsp(sprsia sprsia) {
      this.spr_u2026_ = sprsia;
   }

   private void spr_u2591__u2535_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprsia recoveredValue2 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2026_;
      int recoveredValue3 = com.spire.presentation.packages.spriup.spr_u2500__u2535_((com.spire.presentation.packages.sprsia)(recoveredValue2));
      ((com.spire.presentation.packages.sprbsp)(this)).spr_u2018_ = recoveredValue3;
      ((com.spire.presentation.packages.sprbsp)(this)).spr_u2031_ = recoveredValue3;
      com.spire.presentation.packages.sprsia recoveredValue4 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2026_;
      byte recoveredValue5 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u2501__u00A9_();
      int recoveredValue6 = (recoveredValue5 & 255);
      byte recoveredValue7 = (byte)(recoveredValue6);
      byte recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprsia recoveredValue9 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2026_;
      byte recoveredValue10 = ((com.spire.presentation.packages.sprsia)(recoveredValue9)).spr_u2501__u00A9_();
      int recoveredValue11 = (recoveredValue10 & 255);
      byte recoveredValue12 = (byte)(recoveredValue11);
      ((com.spire.presentation.packages.sprbsp)(this)).spr_u203C_ = recoveredValue12;
      java.util.logging.Logger recoveredValue13 = com.spire.presentation.packages.spriup.spr_u2587__uFE3B_();
      java.util.logging.Level recoveredValue14 = java.util.logging.Level.FINE;
      boolean recoveredValue15 = ((java.util.logging.Logger)(recoveredValue13)).isLoggable((java.util.logging.Level)(recoveredValue14));
      if ((recoveredValue15 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprsia recoveredValue16 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2026_;
         int recoveredValue17 = ((com.spire.presentation.packages.sprsia)(recoveredValue16)).spr_u2519__u00AC_();
         int recoveredValue18 = (recoveredValue17 & 2147483647);
         ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_ = recoveredValue18;
         if (!(recoveredValue8 == 9)) {
            java.lang.String recoveredValue19 = "6l3>.?GFCZL\\\\QGV]JRKZP]";
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprbeq.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
            java.lang.Object[] recoveredValue21 = new java.lang.Object[1];
            java.lang.Byte recoveredValue22 = java.lang.Byte.valueOf((byte)(recoveredValue8));
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue22;
            java.io.IOException recoveredValue23 = com.spire.presentation.packages.spriup.spr_u2513__u2535_((java.lang.String)(recoveredValue20), (java.lang.Object[])(recoveredValue21));
            throw recoveredValue23;
         }
         int recoveredValue24 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_;
         if (!(recoveredValue24 == recoveredValue1)) {
            java.lang.String recoveredValue25 = "HZLFC@SMHJRV]WULR#ownf}nUg<`tbrdyg";
            java.lang.String recoveredValue26 = com.spire.presentation.packages.sprolha.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
            java.lang.Object[] recoveredValue27 = new java.lang.Object[0];
            java.io.IOException recoveredValue28 = com.spire.presentation.packages.spriup.spr_u2513__u2535_((java.lang.String)(recoveredValue26), (java.lang.Object[])(recoveredValue27));
            throw recoveredValue28;
         }
         return;
      } else {
         java.util.logging.Logger recoveredValue29 = com.spire.presentation.packages.spriup.spr_u2587__uFE3B_();
         int recoveredValue30 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_;
         int recoveredValue31 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2031_;
         byte recoveredValue32 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u203C_;
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprmxp.spr_u222C__u2535_((boolean)(((1 & 1) != 0)), (int)(recoveredValue30), (int)(recoveredValue31), (byte)(recoveredValue8), (byte)(recoveredValue32));
         ((java.util.logging.Logger)(recoveredValue29)).fine((java.lang.String)(recoveredValue33));
         com.spire.presentation.packages.sprsia recoveredValue34 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u2026_;
         int recoveredValue35 = ((com.spire.presentation.packages.sprsia)(recoveredValue34)).spr_u2519__u00AC_();
         int recoveredValue36 = (recoveredValue35 & 2147483647);
         ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_ = recoveredValue36;
         if (!(recoveredValue8 == 9)) {
            java.lang.String recoveredValue37 = "6l3>.?GFCZL\\\\QGV]JRKZP]";
            java.lang.String recoveredValue38 = com.spire.presentation.packages.sprbeq.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
            java.lang.Object[] recoveredValue39 = new java.lang.Object[1];
            java.lang.Byte recoveredValue40 = java.lang.Byte.valueOf((byte)(recoveredValue8));
            ((java.lang.Object[])(recoveredValue39))[0] = recoveredValue40;
            java.io.IOException recoveredValue41 = com.spire.presentation.packages.spriup.spr_u2513__u2535_((java.lang.String)(recoveredValue38), (java.lang.Object[])(recoveredValue39));
            throw recoveredValue41;
         }
         int recoveredValue42 = ((com.spire.presentation.packages.sprbsp)(this)).spr_u201D_;
         if (!(recoveredValue42 == recoveredValue1)) {
            java.lang.String recoveredValue43 = "HZLFC@SMHJRV]WULR#ownf}nUg<`tbrdyg";
            java.lang.String recoveredValue44 = com.spire.presentation.packages.sprolha.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
            java.lang.Object[] recoveredValue45 = new java.lang.Object[0];
            java.io.IOException recoveredValue46 = com.spire.presentation.packages.spriup.spr_u2513__u2535_((java.lang.String)(recoveredValue44), (java.lang.Object[])(recoveredValue45));
            throw recoveredValue46;
         }
         return;
      }
   }
}
