package com.spire.presentation.packages;

public class spriefa extends sprqffa {
   private int spr_u201C_;
   private final sprpsa spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_ = 8;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprgmfa spr_u258C__u215D_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2500__u2019__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprgmfa recoveredValue4 = new com.spire.presentation.packages.sprgmfa();
      com.spire.presentation.packages.sprgmfa recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprgmfa)(recoveredValue4)).spr_u203C_ = ((1 & 1) != 0);
      com.spire.presentation.packages.spriefa recoveredValue6 = (com.spire.presentation.packages.spriefa)(this);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.spriefa)(recoveredValue6)).spr_u203C_;
         if (recoveredValue8 <= 8) {
            int recoveredValue9 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2020_;
            int recoveredValue10 = ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_;
            int recoveredValue11 = (8 - recoveredValue10);
            int recoveredValue12 = (recoveredValue9 >> recoveredValue11);
            int recoveredValue13 = ((com.spire.presentation.packages.spriefa)(this)).spr_u201D_;
            int recoveredValue14 = (recoveredValue12 & recoveredValue13);
            ((com.spire.presentation.packages.sprgmfa)(recoveredValue5)).spr_u201D_ = recoveredValue14;
            return (com.spire.presentation.packages.sprgmfa)(recoveredValue5);
         } else {
            int recoveredValue15 = ((com.spire.presentation.packages.spriefa)(this)).spr_u201C_;
            int recoveredValue16 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2031_;
            if (recoveredValue15 >= recoveredValue16) {
               com.spire.presentation.packages.sprpsa recoveredValue17 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2018_;
               com.spire.presentation.packages.sprhtfa recoveredValue18 = ((com.spire.presentation.packages.sprpsa)(recoveredValue17)).spr_u2326__u2019_();
               com.spire.presentation.packages.sprhtfa recoveredValue19 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue18)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprhtfa recoveredValue20 = recoveredValue19;
               int recoveredValue21 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue19)).spr_u2031_;
               if (recoveredValue21 == 0) {
                  byte[] recoveredValue22 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue20)).spr_u2026_;
                  ((com.spire.presentation.packages.spriefa)(this)).spr_u2026_ = recoveredValue22;
                  int recoveredValue23 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue20)).spr_u203C_;
                  ((com.spire.presentation.packages.spriefa)(this)).spr_u2031_ = recoveredValue23;
                  ((com.spire.presentation.packages.spriefa)(this)).spr_u201C_ = 0;
                  com.spire.presentation.packages.spriefa recoveredValue24 = (com.spire.presentation.packages.spriefa)(this);
                  recoveredValue6 = recoveredValue24;
                  continue looprecoveredValue7;
               } else {
                  ((com.spire.presentation.packages.sprgmfa)(recoveredValue5)).spr_u203C_ = ((0 & 1) != 0);
                  java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprhtfa)(recoveredValue20)).spr_u201D_;
                  ((com.spire.presentation.packages.sprgmfa)(recoveredValue5)).spr_u2026_ = recoveredValue25;
                  int recoveredValue26 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2020_;
                  int recoveredValue27 = ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_;
                  int recoveredValue28 = (8 - recoveredValue27);
                  int recoveredValue29 = (recoveredValue26 >> recoveredValue28);
                  int recoveredValue30 = ((com.spire.presentation.packages.spriefa)(this)).spr_u201D_;
                  int recoveredValue31 = (recoveredValue29 & recoveredValue30);
                  ((com.spire.presentation.packages.sprgmfa)(recoveredValue5)).spr_u201D_ = recoveredValue31;
                  return (com.spire.presentation.packages.sprgmfa)(recoveredValue5);
               }
            } else {
               int recoveredValue32 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2020_;
               int recoveredValue33 = (recoveredValue32 << 8);
               byte[] recoveredValue34 = ((com.spire.presentation.packages.spriefa)(this)).spr_u2026_;
               int recoveredValue35 = ((com.spire.presentation.packages.spriefa)(this)).spr_u201C_;
               int recoveredValue36 = (recoveredValue35 + 1);
               ((com.spire.presentation.packages.spriefa)(this)).spr_u201C_ = recoveredValue36;
               byte recoveredValue37 = recoveredValue34[recoveredValue35];
               java.lang.Byte recoveredValue38 = java.lang.Byte.valueOf((byte)(recoveredValue37));
               int recoveredValue39 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue38), (int)(6));
               int recoveredValue40 = (recoveredValue33 | recoveredValue39);
               ((com.spire.presentation.packages.spriefa)(this)).spr_u2020_ = recoveredValue40;
               int recoveredValue41 = ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_;
               int recoveredValue42 = (recoveredValue41 - 8);
               ((com.spire.presentation.packages.spriefa)(this)).spr_u203C_ = recoveredValue42;
               com.spire.presentation.packages.spriefa recoveredValue43 = (com.spire.presentation.packages.spriefa)(this);
               recoveredValue6 = recoveredValue43;
               continue looprecoveredValue7;
            }
         }
      }
   }

   @Override
   public int spr_u25A5__u2018__uFEFF__u2014_/* $VF was: spr▥‘﻿— */(int i) {
      return i - 1;
   }

   public spriefa(sprpsa sprpsa, int i) {
      super(i, 2);
      if (sprpsa == null) {
         throw new sprkyja(sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u00027\u00114\u0005\u0003\u00120\u00134\u0005"));
      }

      this.spr_u2018_ = sprpsa;
      this.spr_u201D_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
   }

   @Override
   public void spr_u215A__u2018__uFEFF__u2014_/* $VF was: spr⅚‘﻿— */() {
      this.spr_u201D_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
   }
}
