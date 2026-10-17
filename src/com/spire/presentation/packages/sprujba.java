package com.spire.presentation.packages;

public class sprujba extends sprdaba {
   private int spr_u2026_;
   private int spr_u2031_ = 0;

   public void spr_u25A7__u322C__u20DD_(int arg0, com.spire.presentation.packages.sprqaba arg1, com.spire.presentation.packages.sprpea arg2) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprqaba)(arg1)).spr_uFEFF__u2014__u322F__u20E0_((int)(arg0));
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue1.length;
      com.spire.presentation.packages.sprxiba recoveredValue3 = ((com.spire.presentation.packages.sprpea)(arg2)).spr_u250B__u2122_((int)(0));
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprxiba)(recoveredValue3)).spr_u2534__u00AE_();
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = (recoveredValue2 * recoveredValue5);
      int[] recoveredValue7 = new int[recoveredValue6];
      ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_ = recoveredValue7;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue1.length;
         if (recoveredValue10 >= recoveredValue12) {
            return;
         } else {
            int recoveredValue13 = recoveredValue1[recoveredValue9];
            com.spire.presentation.packages.sprxiba recoveredValue14 = ((com.spire.presentation.packages.sprpea)(arg2)).spr_u250B__u2122_((int)(recoveredValue13));
            com.spire.presentation.packages.sprxiba recoveredValue15 = recoveredValue14;
            int recoveredValue16 = recoveredValue9 + (1);
            byte[] recoveredValue17 = ((com.spire.presentation.packages.sprxiba)(recoveredValue15)).spr_u2534__u00AE_();
            int recoveredValue18 = recoveredValue17.length;
            ((com.spire.presentation.packages.sprujba)(this)).spr_u233A__u322C__u20DD_((com.spire.presentation.packages.sprxiba)(recoveredValue15), (int)(recoveredValue18));
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue16);
            recoveredValue9 = recoveredValue19;
            recoveredValue10 = recoveredValue20;
            continue looprecoveredValue11;
         }
      }
   }

   public sprujba(int i) {
      this.spr_u2026_ = 0;
      this.spr_u2026_ = i;
   }

   public int spr_u2529__u322C__u20DD_/* $VF was: spr┩㈬⃝ */(int i) {
      int a;
      int k = a = this.spr_u00B6__u322F__u20E0_/* $VF was: spr¶㈯⃠ */(-5);

      int ax;
      for (int i1 = ax = 1; i1 < i; i1 = ax) {
         ax++;
         a = this.spr_u00B6__u322F__u20E0_/* $VF was: spr¶㈯⃠ */(a);
      }

      return k;
   }

   public int spr_u00B6__u322F__u20E0_/* $VF was: spr¶㈯⃠ */(int i) {
      int[] aint = null;
      sprujba sprujba;
      if (i >= 0) {
         sprujba = this;
         aint = this.spr_uFEFF__u2014__u322F__u20E0_/* $VF was: spr﻿—㈯⃠ */(i);
      } else {
         int[] aint1 = new int[0];
         boolean flag = true;
         aint = aint1;
         sprujba = this;
      }

      int j = sprujba.spr_u2593__u322C__u20DD_/* $VF was: spr▓㈬⃝ */();
      if (aint.length != 0) {
         ((sprdaba)this).spr_u2031_[aint[aint.length - 1]] = j;
      }

      ((sprdaba)this).spr_u2031_[j] = sprljba.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      return j;
   }

   private int spr_u2593__u322C__u20DD_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
      int recoveredValue3 = recoveredValue2.length;
      int recoveredValue4 = (recoveredValue3 - 1);
      if (recoveredValue1 <= recoveredValue4) {
         com.spire.presentation.packages.sprujba recoveredValue5 = (com.spire.presentation.packages.sprujba)(this);
         looprecoveredValue6: while (true) {
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprdaba)(recoveredValue5)).spr_u2031_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
            int recoveredValue9 = recoveredValue7[recoveredValue8];
            com.spire.presentation.packages.sprljba recoveredValue10 = com.spire.presentation.packages.sprljba.spr_u2026_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprljba)(recoveredValue10)).spr_u2540_();
            if (recoveredValue9 == recoveredValue11) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
               return (int)(recoveredValue12);
            } else {
               int recoveredValue13 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
               int recoveredValue14 = (recoveredValue13 + 1);
               ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_ = recoveredValue14;
               com.spire.presentation.packages.sprujba recoveredValue15 = (com.spire.presentation.packages.sprujba)(this);
               recoveredValue5 = recoveredValue15;
               continue looprecoveredValue6;
            }
         }
      } else {
         ((com.spire.presentation.packages.sprujba)(this)).spr_uFE3B__u322C__u20DD_();
         com.spire.presentation.packages.sprujba recoveredValue16 = (com.spire.presentation.packages.sprujba)(this);
         looprecoveredValue17: while (true) {
            int[] recoveredValue18 = ((com.spire.presentation.packages.sprdaba)(recoveredValue16)).spr_u2031_;
            int recoveredValue19 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
            int recoveredValue20 = recoveredValue18[recoveredValue19];
            com.spire.presentation.packages.sprljba recoveredValue21 = com.spire.presentation.packages.sprljba.spr_u2026_;
            int recoveredValue22 = ((com.spire.presentation.packages.sprljba)(recoveredValue21)).spr_u2540_();
            if (recoveredValue20 == recoveredValue22) {
               int recoveredValue23 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
               return (int)(recoveredValue23);
            } else {
               int recoveredValue24 = ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_;
               int recoveredValue25 = (recoveredValue24 + 1);
               ((com.spire.presentation.packages.sprujba)(this)).spr_u2031_ = recoveredValue25;
               com.spire.presentation.packages.sprujba recoveredValue26 = (com.spire.presentation.packages.sprujba)(this);
               recoveredValue16 = recoveredValue26;
               continue looprecoveredValue17;
            }
         }
      }
   }
}
