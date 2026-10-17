package com.spire.presentation.packages;

public class sprevea implements sprwfa {
   private final sprbyea spr_u201C_;
   private final double spr_u2018_;
   private int spr_u2020_;
   private sprpdja spr_u2026_;
   private int spr_u203C_;
   private final spruyea spr_u201D_;
   private final int spr_u2031_;

   public void spr_u201C__u00B6__uFEFF__u2014_/* $VF was: spr“¶﻿— */(byte i) {
      this.spr_u2026_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   @Override
   public void spr_u2527__u2018_(com.spire.presentation.packages.sprcrfa arg0, byte[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2020_ = 0;
      this.spr_u203C_ = 0;
      com.spire.presentation.packages.sprbyea recoveredValue2 = this.spr_u201C_;
      com.spire.presentation.packages.sprcrfa recoveredValue10 = new com.spire.presentation.packages.sprcrfa((int)((((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2546__uFEFF__u2014_())), (int)((((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u3181_())), (int)((((com.spire.presentation.packages.spruyea)((this.spr_u201D_))).spr_u252E__u00A7__uFEFF__u2014_((int)((((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_()))))), (int)((((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_())));
      com.spire.presentation.packages.sprcrfa recoveredValue11 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
      byte[] recoveredValue12 = this.spr_u25A2__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue11), (byte[])(arg1));
      com.spire.presentation.packages.sprkrfa recoveredValue13 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkrfa recoveredValue14 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
      ((com.spire.presentation.packages.sprbyea)(recoveredValue2)).spr_u2527__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue10), (byte[])(recoveredValue12), (com.spire.presentation.packages.sprkrfa)(recoveredValue13), (com.spire.presentation.packages.sprkrfa)(recoveredValue14));
      return;
   }

   public sprevea(spruyea spruyea, sprbyea sprbyea) {
      this.spr_u201D_ = spruyea;
      this.spr_u201C_ = sprbyea;
      this.spr_u2020_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = (1 << (spruyea.spr_u233C__u00AE__uFEFF__u2014_/* $VF was: spr⌼®﻿— */() & 255)) - 1;
      if (this.spr_u201D_.spr_u2021__u25A4_/* $VF was: spr‡▤ */() == 3) {
         this.spr_u2031_ = this.spr_u201D_.spr_u2579__u2512_/* $VF was: spr╹┒ */().spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() - 1;
      } else {
         this.spr_u2031_ = 255;
      }
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   private byte[] spr_u25A2__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprcrfa arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
         if (recoveredValue2 >= recoveredValue4) {
            com.spire.presentation.packages.sprpdja recoveredValue5 = ((com.spire.presentation.packages.sprevea)(this)).spr_u2026_;
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u2584__u222B_();
            return (byte[])(recoveredValue6);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
            int recoveredValue8 = (recoveredValue1 * recoveredValue7);
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = 0;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(0);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
               if (recoveredValue12 >= recoveredValue14) {
                  int recoveredValue15 = recoveredValue1 + (1);
                  this.spr_u222D__u00AE_();
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue1 = recoveredValue16;
                  recoveredValue2 = recoveredValue17;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue18 = (recoveredValue9 + recoveredValue11);
                  byte recoveredValue19 = arg1[recoveredValue18];
                  int recoveredValue20 = (recoveredValue19 & 255);
                  int recoveredValue21 = this.spr_u257D__u222B_((int)(recoveredValue20));
                  com.spire.presentation.packages.spruyea recoveredValue22 = ((com.spire.presentation.packages.sprevea)(this)).spr_u201D_;
                  byte recoveredValue23 = ((com.spire.presentation.packages.spruyea)(recoveredValue22)).spr_u233C__u00AE__uFEFF__u2014_();
                  int recoveredValue24 = recoveredValue11 + (1);
                  int recoveredValue25 = (recoveredValue23 & 255);
                  this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue21), (int)(recoveredValue25));
                  int recoveredValue26 = (int)(recoveredValue24);
                  int recoveredValue27 = (int)(recoveredValue24);
                  recoveredValue11 = recoveredValue26;
                  recoveredValue12 = recoveredValue27;
                  continue looprecoveredValue13;
               }
            }
         }
      }
   }

   private int spr_u257D__u222B_(int arg0) {
      double recoveredValue0 = (double)(arg0);
      double recoveredValue1 = ((com.spire.presentation.packages.sprevea)(this)).spr_u2018_;
      double recoveredValue2 = (recoveredValue0 * recoveredValue1);
      int recoveredValue3 = ((com.spire.presentation.packages.sprevea)(this)).spr_u2031_;
      double recoveredValue4 = (double)(recoveredValue3);
      double recoveredValue5 = (recoveredValue2 / recoveredValue4);
      double recoveredValue6 = (recoveredValue5 + 0.5D);
      double recoveredValue7 = com.spire.presentation.packages.sprrgga.spr_u2547__u2042__uFEFF__u2014_((double)(recoveredValue6));
      int recoveredValue8 = (int)(recoveredValue7);
      return (int)(recoveredValue8);
   }

   private void spr_u222D__u00AE_() {
      this.spr_u2507__u00B6__uFEFF__u2014_((int)(0), (int)(7));
      ((com.spire.presentation.packages.sprevea)(this)).spr_u203C_ = 0;
      ((com.spire.presentation.packages.sprevea)(this)).spr_u2020_ = 0;
      return;
   }

   private void spr_u2507__u00B6__uFEFF__u2014_(int arg0, int arg1) {
      if (!(arg1 != 0)) {
         com.spire.presentation.packages.sprcqq recoveredValue3 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("EXpIi\\p\fpC$[vEpI$\u001c$NmXw"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = arg0;
      int recoveredValue5 = ((com.spire.presentation.packages.sprevea)(this)).spr_u2020_;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (1 << arg1);
      int recoveredValue8 = (recoveredValue7 - 1);
      int recoveredValue9 = (recoveredValue4 & recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (recoveredValue6 + arg1);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (24 - recoveredValue12);
      int recoveredValue14 = (recoveredValue10 << recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((com.spire.presentation.packages.sprevea)(this)).spr_u203C_;
      int recoveredValue17 = (recoveredValue14 | recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = (int)(recoveredValue12);
      int recoveredValue21 = (int)(recoveredValue12);
      looprecoveredValue22: while (true) {
         if (recoveredValue21 < 8) {
            ((com.spire.presentation.packages.sprevea)(this)).spr_u203C_ = recoveredValue19;
            ((com.spire.presentation.packages.sprevea)(this)).spr_u2020_ = recoveredValue20;
            return;
         } else {
            int recoveredValue23 = (recoveredValue19 >> 16);
            int recoveredValue24 = (recoveredValue23 & 255);
            int recoveredValue25 = recoveredValue24;
            byte recoveredValue26 = (byte)(recoveredValue25);
            ((com.spire.presentation.packages.sprevea)(this)).spr_u201C__u00B6__uFEFF__u2014_((byte)(recoveredValue26));
            int recoveredValue27 = recoveredValue20 + (-8);
            int recoveredValue28 = (recoveredValue19 << 8);
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue27);
            int recoveredValue32 = (int)(recoveredValue27);
            recoveredValue19 = recoveredValue30;
            recoveredValue20 = recoveredValue31;
            recoveredValue21 = recoveredValue32;
            continue looprecoveredValue22;
         }
      }
   }
}
