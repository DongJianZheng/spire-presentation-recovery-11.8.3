package com.spire.presentation.packages;

public class spraqr {
   private sprklr spr_u203C_;
   private sprdsp spr_u201D_ = new sprdsp();
   private sprdsp spr_u2031_ = new sprdsp();

   public sprklr spr_u2157__u2515_/* $VF was: spr⅗┕ */() {
      return this.spr_u203C_;
   }

   public spraqr(sprklr sprklr, boolean i) {
      this.spr_u203C_ = sprklr;
      if (!sprklr.spr_u222B__u2510_/* $VF was: spr∫┐ */() && !i) {
         this.spr_u3020__u2540_/* $VF was: spr〠╀ */('\uffff');
      } else {
         this.spr_uFEFF__u2014__u251D_/* $VF was: spr﻿—┝ */();
      }
   }

   public void spr_u2514__u2540_/* $VF was: spr└╀ */(spreen spreen, boolean i, boolean j) throws Exception {
      sprzpr sprzpr = new sprzpr(false);

      try {
         sprzpr.spr_u2581__u2540_/* $VF was: spr▁╀ */(this.spr_u203C_, this.spr_u201D_, this.spr_u2031_, spreen, (boolean)i, (boolean)j);
      } catch (Exception exception) {
         sprzpr.spr_u2581__u2540_/* $VF was: spr▁╀ */(this.spr_u203C_, this.spr_u201D_, this.spr_u2031_, spreen, (boolean)i, true);
      }
   }

   public int spr_u3020__u2540_/* $VF was: spr〠╀ */(char i) {
      Object a;
      if ((a = this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(i)) != null) {
         return (Integer)a;
      } else {
         sprnir ax;
         if ((ax = this.spr_u203C_.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2019__u2541_/* $VF was: spr’╁ */((char)i)).spr_u257C__u2524_/* $VF was: spr╼┤ */() == 0) {
            return -1;
         } else if ((a = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(ax.spr_u2520__u2507_/* $VF was: spr┠┇ */())) != null) {
            int k = (Integer)a;
            this.spr_u201D_.spr_u222B__u2514_/* $VF was: spr∫└ */(i, k);
            return k;
         } else {
            int axx = this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
            this.spr_u2031_.spr_u222B__u2514_/* $VF was: spr∫└ */(ax.spr_u2520__u2507_/* $VF was: spr┠┇ */(), axx);
            this.spr_u201D_.spr_u222B__u2514_/* $VF was: spr∫└ */(i, axx);
            return axx;
         }
      }
   }

   public void spr_u232E__u2541_/* $VF was: spr⌮╁ */(spreen spreen, boolean i) throws Exception {
      this.spr_u2514__u2540_/* $VF was: spr└╀ */(spreen, (boolean)i, false);
   }

   public spralq spr_u2446__u2540_/* $VF was: spr⑆╀ */() throws Exception {
      return new sprzpr(false).spr_u252A__u2540_/* $VF was: spr┪╀ */(this.spr_u203C_, this.spr_u2031_, this.spr_u203C_.spr_u224C__u2524_/* $VF was: spr≌┤ */());
   }

   public sprdsp spr_u00B6__u2541_/* $VF was: spr¶╁ */() {
      return this.spr_u201D_;
   }

   private void spr_uFEFF__u2014__u251D_() {
      com.spire.presentation.packages.sprklr recoveredValue0 = ((com.spire.presentation.packages.spraqr)(this)).spr_u203C_;
      com.spire.presentation.packages.sprpnr recoveredValue1 = ((com.spire.presentation.packages.sprklr)(recoveredValue0)).spr_u2526__u251C_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprpnr)(recoveredValue1)).spr_uFE3C_;
      int recoveredValue3 = (recoveredValue2 / 2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.sprklr recoveredValue9 = ((com.spire.presentation.packages.spraqr)(this)).spr_u203C_;
            com.spire.presentation.packages.sprpnr recoveredValue10 = ((com.spire.presentation.packages.sprklr)(recoveredValue9)).spr_u2526__u251C_();
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprpnr)(recoveredValue10)).spr_u00AC_;
            int recoveredValue12 = recoveredValue11[recoveredValue6];
            int recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprklr recoveredValue14 = ((com.spire.presentation.packages.spraqr)(this)).spr_u203C_;
            com.spire.presentation.packages.sprpnr recoveredValue15 = ((com.spire.presentation.packages.sprklr)(recoveredValue14)).spr_u2526__u251C_();
            int[] recoveredValue16 = ((com.spire.presentation.packages.sprpnr)(recoveredValue15)).spr_u00B6_;
            int recoveredValue17 = recoveredValue16[recoveredValue6];
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = recoveredValue13;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue13);
            looprecoveredValue22: while (true) {
               if (recoveredValue21 > recoveredValue18) {
                  int recoveredValue23 = recoveredValue6 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue6 = recoveredValue24;
                  recoveredValue7 = recoveredValue25;
                  continue looprecoveredValue8;
               } else {
                  char recoveredValue26 = (char)(recoveredValue20);
                  char recoveredValue27 = recoveredValue26;
                  com.spire.presentation.packages.sprklr recoveredValue28 = ((com.spire.presentation.packages.spraqr)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprcrr recoveredValue29 = ((com.spire.presentation.packages.sprklr)(recoveredValue28)).spr_u2440__u2506_();
                  com.spire.presentation.packages.sprnir recoveredValue30 = ((com.spire.presentation.packages.sprcrr)(recoveredValue29)).spr_u2019__u2541_((char)(recoveredValue27));
                  com.spire.presentation.packages.sprnir recoveredValue31 = recoveredValue30;
                  com.spire.presentation.packages.sprdsp recoveredValue32 = ((com.spire.presentation.packages.spraqr)(this)).spr_u201D_;
                  int recoveredValue33 = recoveredValue20 + (1);
                  int recoveredValue34 = ((com.spire.presentation.packages.sprnir)(recoveredValue31)).spr_u2520__u2507_();
                  java.lang.Integer recoveredValue35 = java.lang.Integer.valueOf((int)(recoveredValue34));
                  ((com.spire.presentation.packages.sprdsp)(recoveredValue32)).spr_u222B__u2514_((int)(recoveredValue27), (java.lang.Object)(recoveredValue35));
                  int recoveredValue36 = (int)(recoveredValue33);
                  int recoveredValue37 = (int)(recoveredValue33);
                  recoveredValue20 = recoveredValue36;
                  recoveredValue21 = recoveredValue37;
                  continue looprecoveredValue22;
               }
            }
         }
      }
   }
}
