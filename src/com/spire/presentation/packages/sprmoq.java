package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmoq {
   private double spr_u203C_;
   private sprqxq spr_u201D_;
   private int spr_u2031_;

   public void spr_u25CF__u252C_(com.spire.presentation.packages.sprurq arg0, double arg1, int arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10) {
      double recoveredValue0 = arg3;
      double recoveredValue1 = arg4;
      double recoveredValue2 = 0.0D;
      double recoveredValue3 = 0.0D;
      double recoveredValue4 = (arg5 - recoveredValue0);
      double recoveredValue5 = (3.0D * recoveredValue4);
      double recoveredValue6 = recoveredValue5;
      double recoveredValue7 = (arg6 - recoveredValue1);
      double recoveredValue8 = (3.0D * recoveredValue7);
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = (arg7 - arg5);
      double recoveredValue11 = (3.0D * recoveredValue10);
      double recoveredValue12 = (recoveredValue11 - recoveredValue6);
      double recoveredValue13 = recoveredValue12;
      double recoveredValue14 = (arg8 - arg6);
      double recoveredValue15 = (3.0D * recoveredValue14);
      double recoveredValue16 = (recoveredValue15 - recoveredValue9);
      double recoveredValue17 = recoveredValue16;
      double recoveredValue18 = (arg9 - recoveredValue0);
      double recoveredValue19 = (recoveredValue18 - recoveredValue6);
      double recoveredValue20 = (recoveredValue19 - recoveredValue13);
      double recoveredValue21 = recoveredValue20;
      double recoveredValue22 = (arg10 - recoveredValue1);
      double recoveredValue23 = (recoveredValue22 - recoveredValue9);
      double recoveredValue24 = (recoveredValue23 - recoveredValue17);
      double recoveredValue25 = recoveredValue24;
      com.spire.presentation.packages.sprwrq recoveredValue26 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
      double recoveredValue27 = ((com.spire.presentation.packages.sprwrq)(recoveredValue26)).spr_u2155__u252D_();
      int recoveredValue28 = (int)(recoveredValue27);
      int recoveredValue29 = recoveredValue28;
      double recoveredValue30 = (double)(recoveredValue28);
      double recoveredValue31 = (recoveredValue30 - 1.0D);
      double recoveredValue32 = (1.0D / recoveredValue31);
      double recoveredValue33 = recoveredValue32;
      int recoveredValue34 = 0;
      double recoveredValue35 = (double)(recoveredValue2);
      double recoveredValue36 = (double)(recoveredValue3);
      int recoveredValue37 = (int)(recoveredValue34);
      int recoveredValue38 = (int)(0);
      looprecoveredValue39: while (true) {
         if (recoveredValue38 >= recoveredValue29) {
            return;
         } else {
            double recoveredValue40 = (double)(recoveredValue37);
            double recoveredValue41 = (recoveredValue40 * recoveredValue33);
            double recoveredValue42 = recoveredValue41;
            double recoveredValue43 = java.lang.Math.pow((double)(recoveredValue42), (double)(3.0D));
            double recoveredValue44 = (recoveredValue21 * recoveredValue43);
            double recoveredValue45 = java.lang.Math.pow((double)(recoveredValue42), (double)(2.0D));
            double recoveredValue46 = (recoveredValue13 * recoveredValue45);
            double recoveredValue47 = (recoveredValue44 + recoveredValue46);
            double recoveredValue48 = (recoveredValue6 * recoveredValue42);
            double recoveredValue49 = (recoveredValue47 + recoveredValue48);
            double recoveredValue50 = (recoveredValue49 + recoveredValue0);
            double recoveredValue51 = recoveredValue50;
            double recoveredValue52 = java.lang.Math.pow((double)(recoveredValue42), (double)(3.0D));
            double recoveredValue53 = (recoveredValue25 * recoveredValue52);
            double recoveredValue54 = java.lang.Math.pow((double)(recoveredValue42), (double)(2.0D));
            double recoveredValue55 = (recoveredValue17 * recoveredValue54);
            double recoveredValue56 = (recoveredValue53 + recoveredValue55);
            double recoveredValue57 = (recoveredValue9 * recoveredValue42);
            double recoveredValue58 = (recoveredValue56 + recoveredValue57);
            double recoveredValue59 = (recoveredValue58 + recoveredValue1);
            double recoveredValue60 = recoveredValue59;
            if (recoveredValue37 <= 1) {
               int recoveredValue61 = recoveredValue37 + (1);
               double recoveredValue62 = recoveredValue51;
               double recoveredValue63 = recoveredValue60;
               double recoveredValue64 = (double)(recoveredValue62);
               double recoveredValue65 = (double)(recoveredValue63);
               int recoveredValue66 = (int)(recoveredValue61);
               int recoveredValue67 = (int)(recoveredValue61);
               recoveredValue35 = recoveredValue64;
               recoveredValue36 = recoveredValue65;
               recoveredValue37 = recoveredValue66;
               recoveredValue38 = recoveredValue67;
               continue looprecoveredValue39;
            } else {
               int recoveredValue68 = (recoveredValue51 > recoveredValue35 ? 1 : recoveredValue51 == recoveredValue35 ? 0 : -1);
               if (recoveredValue68 <= 0) {
                  int recoveredValue69 = (recoveredValue60 > recoveredValue36 ? 1 : recoveredValue60 == recoveredValue36 ? 0 : -1);
                  if (recoveredValue69 <= 0) {
                     this.spr_u21A0__u252C_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue51), (double)(recoveredValue60), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue70 = recoveredValue37 + (1);
                     double recoveredValue71 = recoveredValue51;
                     double recoveredValue72 = recoveredValue60;
                     double recoveredValue73 = (double)(recoveredValue71);
                     double recoveredValue74 = (double)(recoveredValue72);
                     int recoveredValue75 = (int)(recoveredValue70);
                     int recoveredValue76 = (int)(recoveredValue70);
                     recoveredValue35 = recoveredValue73;
                     recoveredValue36 = recoveredValue74;
                     recoveredValue37 = recoveredValue75;
                     recoveredValue38 = recoveredValue76;
                     continue looprecoveredValue39;
                  } else {
                     this.spr_u21A0__u252C_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue51), (double)(recoveredValue60), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue77 = recoveredValue37 + (1);
                     double recoveredValue78 = recoveredValue51;
                     double recoveredValue79 = recoveredValue60;
                     double recoveredValue80 = (double)(recoveredValue78);
                     double recoveredValue81 = (double)(recoveredValue79);
                     int recoveredValue82 = (int)(recoveredValue77);
                     int recoveredValue83 = (int)(recoveredValue77);
                     recoveredValue35 = recoveredValue80;
                     recoveredValue36 = recoveredValue81;
                     recoveredValue37 = recoveredValue82;
                     recoveredValue38 = recoveredValue83;
                     continue looprecoveredValue39;
                  }
               } else {
                  int recoveredValue84 = (recoveredValue60 > recoveredValue36 ? 1 : recoveredValue60 == recoveredValue36 ? 0 : -1);
                  if (recoveredValue84 <= 0) {
                     this.spr_u21A0__u252C_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue51), (double)(recoveredValue60), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue85 = recoveredValue37 + (1);
                     double recoveredValue86 = recoveredValue51;
                     double recoveredValue87 = recoveredValue60;
                     double recoveredValue88 = (double)(recoveredValue86);
                     double recoveredValue89 = (double)(recoveredValue87);
                     int recoveredValue90 = (int)(recoveredValue85);
                     int recoveredValue91 = (int)(recoveredValue85);
                     recoveredValue35 = recoveredValue88;
                     recoveredValue36 = recoveredValue89;
                     recoveredValue37 = recoveredValue90;
                     recoveredValue38 = recoveredValue91;
                     continue looprecoveredValue39;
                  } else {
                     this.spr_u21A0__u252C_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue51), (double)(recoveredValue60), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue92 = recoveredValue37 + (1);
                     double recoveredValue93 = recoveredValue51;
                     double recoveredValue94 = recoveredValue60;
                     double recoveredValue95 = (double)(recoveredValue93);
                     double recoveredValue96 = (double)(recoveredValue94);
                     int recoveredValue97 = (int)(recoveredValue92);
                     int recoveredValue98 = (int)(recoveredValue92);
                     recoveredValue35 = recoveredValue95;
                     recoveredValue36 = recoveredValue96;
                     recoveredValue37 = recoveredValue97;
                     recoveredValue38 = recoveredValue98;
                     continue looprecoveredValue39;
                  }
               }
            }
         }
      }
   }

   public com.spire.presentation.packages.sprurq spr_u21C7__u252C_() {
      com.spire.presentation.packages.sprurq recoveredValue3 = new com.spire.presentation.packages.sprurq((int)((((com.spire.presentation.packages.sprmoq)(this)).spr_u2031_)), (double)((((com.spire.presentation.packages.sprmoq)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprurq recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprqxq recoveredValue5 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprqxq)(recoveredValue5)).spr_u250A__u2538_();
      int recoveredValue7 = recoveredValue6;
      double recoveredValue8 = ((com.spire.presentation.packages.sprurq)(recoveredValue4)).spr_u258A__u252D_();
      double recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprqxq recoveredValue10 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
      double recoveredValue11 = ((com.spire.presentation.packages.sprqxq)(recoveredValue10)).spr_u2156__u2538_();
      double recoveredValue12 = (recoveredValue11 * recoveredValue9);
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (recoveredValue13 / recoveredValue7);
      ((com.spire.presentation.packages.sprurq)(recoveredValue4)).spr_u2042__u252C_((int)(recoveredValue14));
      com.spire.presentation.packages.sprqxq recoveredValue15 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
      double recoveredValue16 = ((com.spire.presentation.packages.sprqxq)(recoveredValue15)).spr_u2550__u2538_();
      double recoveredValue17 = (recoveredValue16 * recoveredValue9);
      int recoveredValue18 = (int)(recoveredValue17);
      int recoveredValue19 = (recoveredValue18 / recoveredValue7);
      ((com.spire.presentation.packages.sprurq)(recoveredValue4)).spr_u2521__u252C_((int)(recoveredValue19));
      com.spire.presentation.packages.sprqxq recoveredValue20 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
      double recoveredValue21 = ((com.spire.presentation.packages.sprqxq)(recoveredValue20)).spr_u2557__u2538_();
      double recoveredValue22 = (recoveredValue21 * recoveredValue9);
      int recoveredValue23 = (int)(recoveredValue22);
      int recoveredValue24 = (recoveredValue23 / recoveredValue7);
      ((com.spire.presentation.packages.sprurq)(recoveredValue4)).spr_u2504__u00A7_((int)(recoveredValue24));
      com.spire.presentation.packages.sprwrq recoveredValue25 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
      boolean recoveredValue26 = ((com.spire.presentation.packages.sprwrq)(recoveredValue25)).spr_u258E__u252D_();
      if ((recoveredValue26 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprwrq recoveredValue27 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
         boolean recoveredValue28 = ((com.spire.presentation.packages.sprwrq)(recoveredValue27)).spr_u25A9__u252D_();
         if ((recoveredValue28 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprurq)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprqxq recoveredValue29 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
            com.spire.presentation.packages.sprlqq recoveredValue30 = ((com.spire.presentation.packages.sprqxq)(recoveredValue29)).spr_u233C__u224B_();
            this.spr_u252A__u252D_((com.spire.presentation.packages.sprlqq)(recoveredValue30), (com.spire.presentation.packages.sprurq)(recoveredValue4), (int)(recoveredValue7), (double)(recoveredValue9));
            return (com.spire.presentation.packages.sprurq)(recoveredValue4);
         }
      } else {
         com.spire.presentation.packages.sprqxq recoveredValue31 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
         com.spire.presentation.packages.sprvtq recoveredValue32 = ((com.spire.presentation.packages.sprqxq)(recoveredValue31)).spr_u2555__u2538_();
         int recoveredValue33 = ((com.spire.presentation.packages.sprvtq)(recoveredValue32)).size();
         if (recoveredValue33 <= 0) {
            com.spire.presentation.packages.sprwrq recoveredValue34 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
            boolean recoveredValue35 = ((com.spire.presentation.packages.sprwrq)(recoveredValue34)).spr_u25A9__u252D_();
            if ((recoveredValue35 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprurq)(recoveredValue4);
            } else {
               com.spire.presentation.packages.sprqxq recoveredValue36 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
               com.spire.presentation.packages.sprlqq recoveredValue37 = ((com.spire.presentation.packages.sprqxq)(recoveredValue36)).spr_u233C__u224B_();
               this.spr_u252A__u252D_((com.spire.presentation.packages.sprlqq)(recoveredValue37), (com.spire.presentation.packages.sprurq)(recoveredValue4), (int)(recoveredValue7), (double)(recoveredValue9));
               return (com.spire.presentation.packages.sprurq)(recoveredValue4);
            }
         } else {
            com.spire.presentation.packages.sprqxq recoveredValue38 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
            com.spire.presentation.packages.sprvtq recoveredValue39 = ((com.spire.presentation.packages.sprqxq)(recoveredValue38)).spr_u2555__u2538_();
            java.util.Iterator recoveredValue40 = ((java.lang.Iterable)(recoveredValue39)).iterator();
            java.util.Iterator recoveredValue41 = recoveredValue40;
            java.util.Iterator recoveredValue42 = (java.util.Iterator)(recoveredValue40);
            looprecoveredValue43: while (true) {
               boolean recoveredValue44 = ((java.util.Iterator)(recoveredValue42)).hasNext();
               if ((recoveredValue44 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprqxq recoveredValue45 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlqq recoveredValue46 = ((com.spire.presentation.packages.sprqxq)(recoveredValue45)).spr_u233C__u224B_();
                  com.spire.presentation.packages.sprjqq recoveredValue47 = ((com.spire.presentation.packages.sprlqq)(recoveredValue46)).spr_u251E__u250F_();
                  this.spr_u2328__u252C_((com.spire.presentation.packages.sprjqq)(recoveredValue47));
                  com.spire.presentation.packages.sprwrq recoveredValue48 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                  boolean recoveredValue49 = ((com.spire.presentation.packages.sprwrq)(recoveredValue48)).spr_u25A9__u252D_();
                  if ((recoveredValue49 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprurq)(recoveredValue4);
                  } else {
                     com.spire.presentation.packages.sprqxq recoveredValue50 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprlqq recoveredValue51 = ((com.spire.presentation.packages.sprqxq)(recoveredValue50)).spr_u233C__u224B_();
                     this.spr_u252A__u252D_((com.spire.presentation.packages.sprlqq)(recoveredValue51), (com.spire.presentation.packages.sprurq)(recoveredValue4), (int)(recoveredValue7), (double)(recoveredValue9));
                     return (com.spire.presentation.packages.sprurq)(recoveredValue4);
                  }
               } else {
                  java.lang.Object recoveredValue52 = ((java.util.Iterator)(recoveredValue41)).next();
                  com.spire.presentation.packages.spryuq recoveredValue53 = (com.spire.presentation.packages.spryuq)((java.lang.Object)(recoveredValue52));
                  com.spire.presentation.packages.spryuq recoveredValue54 = recoveredValue53;
                  this.spr_u2544__u252C_((com.spire.presentation.packages.spryuq)(recoveredValue54), (com.spire.presentation.packages.sprurq)(recoveredValue4));
                  java.util.Iterator recoveredValue55 = (java.util.Iterator)(recoveredValue41);
                  recoveredValue42 = recoveredValue55;
                  continue looprecoveredValue43;
               }
            }
         }
      }
   }

   public sprmoq(sprqxq sprqxq, int i, double d0) {
      this.spr_u201D_ = sprqxq;
      this.spr_u2031_ = i;
      this.spr_u203C_ = d0;
   }

   public double spr_u2547__u252C_/* $VF was: spr╇┬ */(double d0) {
      double d1 = this.spr_u203C_ * this.spr_u2031_ / 72.0;
      return (int)(d0 * d1 / this.spr_u201D_.spr_u250A__u2538_/* $VF was: spr┊┸ */());
   }

   private void spr_u2328__u252C_(com.spire.presentation.packages.sprjqq arg0) {
      java.util.Iterator recoveredValue0 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Iterator)(recoveredValue1)).hasNext();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprcla recoveredValue5 = (com.spire.presentation.packages.sprcla)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprcla recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.spryuq recoveredValue7 = ((com.spire.presentation.packages.sprcla)(recoveredValue5)).spr_u2109__u00A9_();
            if (recoveredValue7 == null) {
               continue looprecoveredValue2;
            } else {
               java.lang.Class recoveredValue8 = com.spire.presentation.packages.sprhtq.class;
               java.lang.Object recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue8));
               com.spire.presentation.packages.sprhtq recoveredValue10 = (com.spire.presentation.packages.sprhtq)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprhtq recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  java.lang.Class recoveredValue12 = com.spire.presentation.packages.sprvlq.class;
                  java.lang.Object recoveredValue13 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue12));
                  com.spire.presentation.packages.sprvlq recoveredValue14 = (com.spire.presentation.packages.sprvlq)((java.lang.Object)(recoveredValue13));
                  com.spire.presentation.packages.sprvlq recoveredValue15 = recoveredValue14;
                  if (recoveredValue14 == null) {
                     java.lang.Class recoveredValue16 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue17 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue16));
                     com.spire.presentation.packages.sprdpq recoveredValue18 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue17));
                     com.spire.presentation.packages.sprdpq recoveredValue19 = recoveredValue18;
                     if (recoveredValue18 == null) {
                        java.lang.Class recoveredValue20 = com.spire.presentation.packages.sprgnq.class;
                        java.lang.Object recoveredValue21 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue20));
                        com.spire.presentation.packages.sprgnq recoveredValue22 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue21));
                        com.spire.presentation.packages.sprgnq recoveredValue23 = recoveredValue22;
                        if (recoveredValue22 == null) {
                           continue looprecoveredValue2;
                        } else {
                           double recoveredValue24 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u3181_();
                           double recoveredValue25 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue23), (double)(recoveredValue24));
                           ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u2502__u00A9_((double)(recoveredValue25));
                           double recoveredValue26 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                           double recoveredValue27 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u3181_();
                           com.spire.presentation.packages.sprqxq recoveredValue28 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                           com.spire.presentation.packages.sprlqq recoveredValue29 = ((com.spire.presentation.packages.sprqxq)(recoveredValue28)).spr_u233C__u224B_();
                           com.spire.presentation.packages.sprjqq recoveredValue30 = ((com.spire.presentation.packages.sprlqq)(recoveredValue29)).spr_u251E__u250F_();
                           double recoveredValue31 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue23), (double)(recoveredValue26), (double)(recoveredValue27), (com.spire.presentation.packages.sprjqq)(recoveredValue30));
                           ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u233A__u00A9_((double)(recoveredValue31));
                           continue looprecoveredValue2;
                        }
                     } else {
                        double recoveredValue32 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2528__uFE3C_();
                        double recoveredValue33 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue32));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u232B__u252C_((double)(recoveredValue33));
                        double recoveredValue34 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u25A2__uFE3B_();
                        double recoveredValue35 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2528__uFE3C_();
                        com.spire.presentation.packages.sprqxq recoveredValue36 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprlqq recoveredValue37 = ((com.spire.presentation.packages.sprqxq)(recoveredValue36)).spr_u233C__u224B_();
                        com.spire.presentation.packages.sprjqq recoveredValue38 = ((com.spire.presentation.packages.sprlqq)(recoveredValue37)).spr_u251E__u250F_();
                        double recoveredValue39 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue34), (double)(recoveredValue35), (com.spire.presentation.packages.sprjqq)(recoveredValue38));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2535__u252D_((double)(recoveredValue39));
                        double recoveredValue40 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2584__uFE3B_();
                        double recoveredValue41 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue40));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2550__u252C_((double)(recoveredValue41));
                        double recoveredValue42 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u252B__uFE3C_();
                        double recoveredValue43 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2584__uFE3B_();
                        com.spire.presentation.packages.sprqxq recoveredValue44 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprlqq recoveredValue45 = ((com.spire.presentation.packages.sprqxq)(recoveredValue44)).spr_u233C__u224B_();
                        com.spire.presentation.packages.sprjqq recoveredValue46 = ((com.spire.presentation.packages.sprlqq)(recoveredValue45)).spr_u251E__u250F_();
                        double recoveredValue47 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue42), (double)(recoveredValue43), (com.spire.presentation.packages.sprjqq)(recoveredValue46));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2590__u252C_((double)(recoveredValue47));
                        double recoveredValue48 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u201C__u252C_();
                        double recoveredValue49 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue48));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u253F__u252D_((double)(recoveredValue49));
                        double recoveredValue50 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u2525__u252C_();
                        double recoveredValue51 = ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u201C__u252C_();
                        com.spire.presentation.packages.sprqxq recoveredValue52 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprlqq recoveredValue53 = ((com.spire.presentation.packages.sprqxq)(recoveredValue52)).spr_u233C__u224B_();
                        com.spire.presentation.packages.sprjqq recoveredValue54 = ((com.spire.presentation.packages.sprlqq)(recoveredValue53)).spr_u251E__u250F_();
                        double recoveredValue55 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue19), (double)(recoveredValue50), (double)(recoveredValue51), (com.spire.presentation.packages.sprjqq)(recoveredValue54));
                        ((com.spire.presentation.packages.sprdpq)(recoveredValue19)).spr_u258D__u252D_((double)(recoveredValue55));
                        continue looprecoveredValue2;
                     }
                  } else {
                     double recoveredValue56 = ((com.spire.presentation.packages.sprvlq)(recoveredValue15)).spr_u3181_();
                     double recoveredValue57 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue15), (double)(recoveredValue56));
                     ((com.spire.presentation.packages.sprvlq)(recoveredValue15)).spr_u2502__u00A9_((double)(recoveredValue57));
                     double recoveredValue58 = ((com.spire.presentation.packages.sprvlq)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue59 = ((com.spire.presentation.packages.sprvlq)(recoveredValue15)).spr_u3181_();
                     com.spire.presentation.packages.sprqxq recoveredValue60 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprlqq recoveredValue61 = ((com.spire.presentation.packages.sprqxq)(recoveredValue60)).spr_u233C__u224B_();
                     com.spire.presentation.packages.sprjqq recoveredValue62 = ((com.spire.presentation.packages.sprlqq)(recoveredValue61)).spr_u251E__u250F_();
                     double recoveredValue63 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue15), (double)(recoveredValue58), (double)(recoveredValue59), (com.spire.presentation.packages.sprjqq)(recoveredValue62));
                     ((com.spire.presentation.packages.sprvlq)(recoveredValue15)).spr_u233A__u00A9_((double)(recoveredValue63));
                     continue looprecoveredValue2;
                  }
               } else {
                  double recoveredValue64 = ((com.spire.presentation.packages.sprhtq)(recoveredValue11)).spr_u3181_();
                  double recoveredValue65 = this.spr_u252B__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue11), (double)(recoveredValue64));
                  ((com.spire.presentation.packages.sprhtq)(recoveredValue11)).spr_u2502__u00A9_((double)(recoveredValue65));
                  double recoveredValue66 = ((com.spire.presentation.packages.sprhtq)(recoveredValue11)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue67 = ((com.spire.presentation.packages.sprhtq)(recoveredValue11)).spr_u3181_();
                  com.spire.presentation.packages.sprqxq recoveredValue68 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlqq recoveredValue69 = ((com.spire.presentation.packages.sprqxq)(recoveredValue68)).spr_u233C__u224B_();
                  com.spire.presentation.packages.sprjqq recoveredValue70 = ((com.spire.presentation.packages.sprlqq)(recoveredValue69)).spr_u251E__u250F_();
                  double recoveredValue71 = this.spr_u250E__u252C_((com.spire.presentation.packages.sprcla)(recoveredValue11), (double)(recoveredValue66), (double)(recoveredValue67), (com.spire.presentation.packages.sprjqq)(recoveredValue70));
                  ((com.spire.presentation.packages.sprhtq)(recoveredValue11)).spr_u233A__u00A9_((double)(recoveredValue71));
                  continue looprecoveredValue2;
               }
            }
         }
      }
   }

   private void spr_u252A__u252D_(com.spire.presentation.packages.sprlqq arg0, com.spire.presentation.packages.sprurq arg1, int arg2, double arg3) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = 0.0D;
      com.spire.presentation.packages.sprjqq recoveredValue2 = ((com.spire.presentation.packages.sprlqq)(arg0)).spr_u251E__u250F_();
      java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      double recoveredValue5 = (double)(recoveredValue0);
      double recoveredValue6 = (double)(recoveredValue1);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprcla recoveredValue10 = (com.spire.presentation.packages.sprcla)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprcla recoveredValue11 = recoveredValue10;
            java.lang.Class recoveredValue12 = com.spire.presentation.packages.sprhtq.class;
            java.lang.Object recoveredValue13 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue10), (java.lang.Class)(recoveredValue12));
            com.spire.presentation.packages.sprhtq recoveredValue14 = (com.spire.presentation.packages.sprhtq)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprhtq recoveredValue15 = recoveredValue14;
            if (recoveredValue14 == null) {
               java.lang.Class recoveredValue16 = com.spire.presentation.packages.sprvlq.class;
               java.lang.Object recoveredValue17 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue16));
               com.spire.presentation.packages.sprvlq recoveredValue18 = (com.spire.presentation.packages.sprvlq)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprvlq recoveredValue19 = recoveredValue18;
               if (recoveredValue18 == null) {
                  java.lang.Class recoveredValue20 = com.spire.presentation.packages.sprgnq.class;
                  java.lang.Object recoveredValue21 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue20));
                  com.spire.presentation.packages.sprgnq recoveredValue22 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue21));
                  com.spire.presentation.packages.sprgnq recoveredValue23 = recoveredValue22;
                  if (recoveredValue22 == null) {
                     java.lang.Class recoveredValue24 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue25 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue24));
                     com.spire.presentation.packages.sprdpq recoveredValue26 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue25));
                     com.spire.presentation.packages.sprdpq recoveredValue27 = recoveredValue26;
                     if (recoveredValue26 == null) {
                        double recoveredValue28 = (double)(recoveredValue5);
                        double recoveredValue29 = (double)(recoveredValue6);
                        recoveredValue5 = recoveredValue28;
                        recoveredValue6 = recoveredValue29;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue30 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u25A2__uFE3B_();
                        double recoveredValue31 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u2528__uFE3C_();
                        double recoveredValue32 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u252B__uFE3C_();
                        double recoveredValue33 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u2584__uFE3B_();
                        double recoveredValue34 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u2525__u252C_();
                        double recoveredValue35 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue5), (double)(recoveredValue6), (double)(recoveredValue30), (double)(recoveredValue31), (double)(recoveredValue32), (double)(recoveredValue33), (double)(recoveredValue34), (double)(recoveredValue35));
                        double recoveredValue36 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u2525__u252C_();
                        double recoveredValue37 = recoveredValue36;
                        double recoveredValue38 = ((com.spire.presentation.packages.sprdpq)(recoveredValue27)).spr_u201C__u252C_();
                        double recoveredValue39 = recoveredValue38;
                        double recoveredValue40 = (double)(recoveredValue37);
                        double recoveredValue41 = (double)(recoveredValue39);
                        recoveredValue5 = recoveredValue40;
                        recoveredValue6 = recoveredValue41;
                        continue looprecoveredValue7;
                     }
                  } else {
                     double recoveredValue42 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue43 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u3181_();
                     this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue5), (double)(recoveredValue6), (double)(recoveredValue42), (double)(recoveredValue43));
                     double recoveredValue44 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue45 = recoveredValue44;
                     double recoveredValue46 = ((com.spire.presentation.packages.sprgnq)(recoveredValue23)).spr_u3181_();
                     double recoveredValue47 = recoveredValue46;
                     java.lang.Class recoveredValue48 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue49 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue48));
                     com.spire.presentation.packages.sprdpq recoveredValue50 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue49));
                     com.spire.presentation.packages.sprdpq recoveredValue51 = recoveredValue50;
                     if (recoveredValue50 == null) {
                        double recoveredValue52 = (double)(recoveredValue45);
                        double recoveredValue53 = (double)(recoveredValue47);
                        recoveredValue5 = recoveredValue52;
                        recoveredValue6 = recoveredValue53;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue54 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u25A2__uFE3B_();
                        double recoveredValue55 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u2528__uFE3C_();
                        double recoveredValue56 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u252B__uFE3C_();
                        double recoveredValue57 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u2584__uFE3B_();
                        double recoveredValue58 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u2525__u252C_();
                        double recoveredValue59 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue45), (double)(recoveredValue47), (double)(recoveredValue54), (double)(recoveredValue55), (double)(recoveredValue56), (double)(recoveredValue57), (double)(recoveredValue58), (double)(recoveredValue59));
                        double recoveredValue60 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u2525__u252C_();
                        double recoveredValue61 = recoveredValue60;
                        double recoveredValue62 = ((com.spire.presentation.packages.sprdpq)(recoveredValue51)).spr_u201C__u252C_();
                        double recoveredValue63 = recoveredValue62;
                        double recoveredValue64 = (double)(recoveredValue61);
                        double recoveredValue65 = (double)(recoveredValue63);
                        recoveredValue5 = recoveredValue64;
                        recoveredValue6 = recoveredValue65;
                        continue looprecoveredValue7;
                     }
                  }
               } else {
                  double recoveredValue66 = ((com.spire.presentation.packages.sprvlq)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue67 = ((com.spire.presentation.packages.sprvlq)(recoveredValue19)).spr_u3181_();
                  this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue5), (double)(recoveredValue6), (double)(recoveredValue66), (double)(recoveredValue67));
                  double recoveredValue68 = ((com.spire.presentation.packages.sprvlq)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue69 = recoveredValue68;
                  double recoveredValue70 = ((com.spire.presentation.packages.sprvlq)(recoveredValue19)).spr_u3181_();
                  double recoveredValue71 = recoveredValue70;
                  java.lang.Class recoveredValue72 = com.spire.presentation.packages.sprgnq.class;
                  java.lang.Object recoveredValue73 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue72));
                  com.spire.presentation.packages.sprgnq recoveredValue74 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue73));
                  com.spire.presentation.packages.sprgnq recoveredValue75 = recoveredValue74;
                  if (recoveredValue74 == null) {
                     java.lang.Class recoveredValue76 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue77 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue76));
                     com.spire.presentation.packages.sprdpq recoveredValue78 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue77));
                     com.spire.presentation.packages.sprdpq recoveredValue79 = recoveredValue78;
                     if (recoveredValue78 == null) {
                        double recoveredValue80 = (double)(recoveredValue69);
                        double recoveredValue81 = (double)(recoveredValue71);
                        recoveredValue5 = recoveredValue80;
                        recoveredValue6 = recoveredValue81;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue82 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u25A2__uFE3B_();
                        double recoveredValue83 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u2528__uFE3C_();
                        double recoveredValue84 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u252B__uFE3C_();
                        double recoveredValue85 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u2584__uFE3B_();
                        double recoveredValue86 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u2525__u252C_();
                        double recoveredValue87 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue69), (double)(recoveredValue71), (double)(recoveredValue82), (double)(recoveredValue83), (double)(recoveredValue84), (double)(recoveredValue85), (double)(recoveredValue86), (double)(recoveredValue87));
                        double recoveredValue88 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u2525__u252C_();
                        double recoveredValue89 = recoveredValue88;
                        double recoveredValue90 = ((com.spire.presentation.packages.sprdpq)(recoveredValue79)).spr_u201C__u252C_();
                        double recoveredValue91 = recoveredValue90;
                        double recoveredValue92 = (double)(recoveredValue89);
                        double recoveredValue93 = (double)(recoveredValue91);
                        recoveredValue5 = recoveredValue92;
                        recoveredValue6 = recoveredValue93;
                        continue looprecoveredValue7;
                     }
                  } else {
                     double recoveredValue94 = ((com.spire.presentation.packages.sprgnq)(recoveredValue75)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue95 = ((com.spire.presentation.packages.sprgnq)(recoveredValue75)).spr_u3181_();
                     this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue69), (double)(recoveredValue71), (double)(recoveredValue94), (double)(recoveredValue95));
                     double recoveredValue96 = ((com.spire.presentation.packages.sprgnq)(recoveredValue75)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue97 = recoveredValue96;
                     double recoveredValue98 = ((com.spire.presentation.packages.sprgnq)(recoveredValue75)).spr_u3181_();
                     double recoveredValue99 = recoveredValue98;
                     java.lang.Class recoveredValue100 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue101 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue100));
                     com.spire.presentation.packages.sprdpq recoveredValue102 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue101));
                     com.spire.presentation.packages.sprdpq recoveredValue103 = recoveredValue102;
                     if (recoveredValue102 == null) {
                        double recoveredValue104 = (double)(recoveredValue97);
                        double recoveredValue105 = (double)(recoveredValue99);
                        recoveredValue5 = recoveredValue104;
                        recoveredValue6 = recoveredValue105;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue106 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u25A2__uFE3B_();
                        double recoveredValue107 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u2528__uFE3C_();
                        double recoveredValue108 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u252B__uFE3C_();
                        double recoveredValue109 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u2584__uFE3B_();
                        double recoveredValue110 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u2525__u252C_();
                        double recoveredValue111 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue97), (double)(recoveredValue99), (double)(recoveredValue106), (double)(recoveredValue107), (double)(recoveredValue108), (double)(recoveredValue109), (double)(recoveredValue110), (double)(recoveredValue111));
                        double recoveredValue112 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u2525__u252C_();
                        double recoveredValue113 = recoveredValue112;
                        double recoveredValue114 = ((com.spire.presentation.packages.sprdpq)(recoveredValue103)).spr_u201C__u252C_();
                        double recoveredValue115 = recoveredValue114;
                        double recoveredValue116 = (double)(recoveredValue113);
                        double recoveredValue117 = (double)(recoveredValue115);
                        recoveredValue5 = recoveredValue116;
                        recoveredValue6 = recoveredValue117;
                        continue looprecoveredValue7;
                     }
                  }
               }
            } else {
               double recoveredValue118 = ((com.spire.presentation.packages.sprhtq)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
               double recoveredValue119 = recoveredValue118;
               double recoveredValue120 = ((com.spire.presentation.packages.sprhtq)(recoveredValue15)).spr_u3181_();
               double recoveredValue121 = recoveredValue120;
               java.lang.Class recoveredValue122 = com.spire.presentation.packages.sprvlq.class;
               java.lang.Object recoveredValue123 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue122));
               com.spire.presentation.packages.sprvlq recoveredValue124 = (com.spire.presentation.packages.sprvlq)((java.lang.Object)(recoveredValue123));
               com.spire.presentation.packages.sprvlq recoveredValue125 = recoveredValue124;
               if (recoveredValue124 == null) {
                  java.lang.Class recoveredValue126 = com.spire.presentation.packages.sprgnq.class;
                  java.lang.Object recoveredValue127 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue126));
                  com.spire.presentation.packages.sprgnq recoveredValue128 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue127));
                  com.spire.presentation.packages.sprgnq recoveredValue129 = recoveredValue128;
                  if (recoveredValue128 == null) {
                     java.lang.Class recoveredValue130 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue131 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue130));
                     com.spire.presentation.packages.sprdpq recoveredValue132 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue131));
                     com.spire.presentation.packages.sprdpq recoveredValue133 = recoveredValue132;
                     if (recoveredValue132 == null) {
                        double recoveredValue134 = (double)(recoveredValue119);
                        double recoveredValue135 = (double)(recoveredValue121);
                        recoveredValue5 = recoveredValue134;
                        recoveredValue6 = recoveredValue135;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue136 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u25A2__uFE3B_();
                        double recoveredValue137 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u2528__uFE3C_();
                        double recoveredValue138 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u252B__uFE3C_();
                        double recoveredValue139 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u2584__uFE3B_();
                        double recoveredValue140 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u2525__u252C_();
                        double recoveredValue141 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue119), (double)(recoveredValue121), (double)(recoveredValue136), (double)(recoveredValue137), (double)(recoveredValue138), (double)(recoveredValue139), (double)(recoveredValue140), (double)(recoveredValue141));
                        double recoveredValue142 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u2525__u252C_();
                        double recoveredValue143 = recoveredValue142;
                        double recoveredValue144 = ((com.spire.presentation.packages.sprdpq)(recoveredValue133)).spr_u201C__u252C_();
                        double recoveredValue145 = recoveredValue144;
                        double recoveredValue146 = (double)(recoveredValue143);
                        double recoveredValue147 = (double)(recoveredValue145);
                        recoveredValue5 = recoveredValue146;
                        recoveredValue6 = recoveredValue147;
                        continue looprecoveredValue7;
                     }
                  } else {
                     double recoveredValue148 = ((com.spire.presentation.packages.sprgnq)(recoveredValue129)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue149 = ((com.spire.presentation.packages.sprgnq)(recoveredValue129)).spr_u3181_();
                     this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue119), (double)(recoveredValue121), (double)(recoveredValue148), (double)(recoveredValue149));
                     double recoveredValue150 = ((com.spire.presentation.packages.sprgnq)(recoveredValue129)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue151 = recoveredValue150;
                     double recoveredValue152 = ((com.spire.presentation.packages.sprgnq)(recoveredValue129)).spr_u3181_();
                     double recoveredValue153 = recoveredValue152;
                     java.lang.Class recoveredValue154 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue155 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue154));
                     com.spire.presentation.packages.sprdpq recoveredValue156 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue155));
                     com.spire.presentation.packages.sprdpq recoveredValue157 = recoveredValue156;
                     if (recoveredValue156 == null) {
                        double recoveredValue158 = (double)(recoveredValue151);
                        double recoveredValue159 = (double)(recoveredValue153);
                        recoveredValue5 = recoveredValue158;
                        recoveredValue6 = recoveredValue159;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue160 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u25A2__uFE3B_();
                        double recoveredValue161 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u2528__uFE3C_();
                        double recoveredValue162 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u252B__uFE3C_();
                        double recoveredValue163 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u2584__uFE3B_();
                        double recoveredValue164 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u2525__u252C_();
                        double recoveredValue165 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue151), (double)(recoveredValue153), (double)(recoveredValue160), (double)(recoveredValue161), (double)(recoveredValue162), (double)(recoveredValue163), (double)(recoveredValue164), (double)(recoveredValue165));
                        double recoveredValue166 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u2525__u252C_();
                        double recoveredValue167 = recoveredValue166;
                        double recoveredValue168 = ((com.spire.presentation.packages.sprdpq)(recoveredValue157)).spr_u201C__u252C_();
                        double recoveredValue169 = recoveredValue168;
                        double recoveredValue170 = (double)(recoveredValue167);
                        double recoveredValue171 = (double)(recoveredValue169);
                        recoveredValue5 = recoveredValue170;
                        recoveredValue6 = recoveredValue171;
                        continue looprecoveredValue7;
                     }
                  }
               } else {
                  double recoveredValue172 = ((com.spire.presentation.packages.sprvlq)(recoveredValue125)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue173 = ((com.spire.presentation.packages.sprvlq)(recoveredValue125)).spr_u3181_();
                  this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue119), (double)(recoveredValue121), (double)(recoveredValue172), (double)(recoveredValue173));
                  double recoveredValue174 = ((com.spire.presentation.packages.sprvlq)(recoveredValue125)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue175 = recoveredValue174;
                  double recoveredValue176 = ((com.spire.presentation.packages.sprvlq)(recoveredValue125)).spr_u3181_();
                  double recoveredValue177 = recoveredValue176;
                  java.lang.Class recoveredValue178 = com.spire.presentation.packages.sprgnq.class;
                  java.lang.Object recoveredValue179 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue178));
                  com.spire.presentation.packages.sprgnq recoveredValue180 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue179));
                  com.spire.presentation.packages.sprgnq recoveredValue181 = recoveredValue180;
                  if (recoveredValue180 == null) {
                     java.lang.Class recoveredValue182 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue183 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue182));
                     com.spire.presentation.packages.sprdpq recoveredValue184 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue183));
                     com.spire.presentation.packages.sprdpq recoveredValue185 = recoveredValue184;
                     if (recoveredValue184 == null) {
                        double recoveredValue186 = (double)(recoveredValue175);
                        double recoveredValue187 = (double)(recoveredValue177);
                        recoveredValue5 = recoveredValue186;
                        recoveredValue6 = recoveredValue187;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue188 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u25A2__uFE3B_();
                        double recoveredValue189 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u2528__uFE3C_();
                        double recoveredValue190 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u252B__uFE3C_();
                        double recoveredValue191 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u2584__uFE3B_();
                        double recoveredValue192 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u2525__u252C_();
                        double recoveredValue193 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue175), (double)(recoveredValue177), (double)(recoveredValue188), (double)(recoveredValue189), (double)(recoveredValue190), (double)(recoveredValue191), (double)(recoveredValue192), (double)(recoveredValue193));
                        double recoveredValue194 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u2525__u252C_();
                        double recoveredValue195 = recoveredValue194;
                        double recoveredValue196 = ((com.spire.presentation.packages.sprdpq)(recoveredValue185)).spr_u201C__u252C_();
                        double recoveredValue197 = recoveredValue196;
                        double recoveredValue198 = (double)(recoveredValue195);
                        double recoveredValue199 = (double)(recoveredValue197);
                        recoveredValue5 = recoveredValue198;
                        recoveredValue6 = recoveredValue199;
                        continue looprecoveredValue7;
                     }
                  } else {
                     double recoveredValue200 = ((com.spire.presentation.packages.sprgnq)(recoveredValue181)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue201 = ((com.spire.presentation.packages.sprgnq)(recoveredValue181)).spr_u3181_();
                     this.spr_u2120__u252D_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue175), (double)(recoveredValue177), (double)(recoveredValue200), (double)(recoveredValue201));
                     double recoveredValue202 = ((com.spire.presentation.packages.sprgnq)(recoveredValue181)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue203 = recoveredValue202;
                     double recoveredValue204 = ((com.spire.presentation.packages.sprgnq)(recoveredValue181)).spr_u3181_();
                     double recoveredValue205 = recoveredValue204;
                     java.lang.Class recoveredValue206 = com.spire.presentation.packages.sprdpq.class;
                     java.lang.Object recoveredValue207 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue206));
                     com.spire.presentation.packages.sprdpq recoveredValue208 = (com.spire.presentation.packages.sprdpq)((java.lang.Object)(recoveredValue207));
                     com.spire.presentation.packages.sprdpq recoveredValue209 = recoveredValue208;
                     if (recoveredValue208 == null) {
                        double recoveredValue210 = (double)(recoveredValue203);
                        double recoveredValue211 = (double)(recoveredValue205);
                        recoveredValue5 = recoveredValue210;
                        recoveredValue6 = recoveredValue211;
                        continue looprecoveredValue7;
                     } else {
                        double recoveredValue212 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u25A2__uFE3B_();
                        double recoveredValue213 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u2528__uFE3C_();
                        double recoveredValue214 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u252B__uFE3C_();
                        double recoveredValue215 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u2584__uFE3B_();
                        double recoveredValue216 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u2525__u252C_();
                        double recoveredValue217 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u201C__u252C_();
                        ((com.spire.presentation.packages.sprmoq)(this)).spr_u25CF__u252C_((com.spire.presentation.packages.sprurq)(arg1), (double)(arg3), (int)(arg2), (double)(recoveredValue203), (double)(recoveredValue205), (double)(recoveredValue212), (double)(recoveredValue213), (double)(recoveredValue214), (double)(recoveredValue215), (double)(recoveredValue216), (double)(recoveredValue217));
                        double recoveredValue218 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u2525__u252C_();
                        double recoveredValue219 = recoveredValue218;
                        double recoveredValue220 = ((com.spire.presentation.packages.sprdpq)(recoveredValue209)).spr_u201C__u252C_();
                        double recoveredValue221 = recoveredValue220;
                        double recoveredValue222 = (double)(recoveredValue219);
                        double recoveredValue223 = (double)(recoveredValue221);
                        recoveredValue5 = recoveredValue222;
                        recoveredValue6 = recoveredValue223;
                        continue looprecoveredValue7;
                     }
                  }
               }
            }
         }
      }
   }

   private double spr_u252B__u252D_(com.spire.presentation.packages.sprcla arg0, double arg1) {
      com.spire.presentation.packages.spryuq recoveredValue0 = ((com.spire.presentation.packages.sprcla)(arg0)).spr_u2109__u00A9_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (double)(arg1);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprpga recoveredValue6 = (com.spire.presentation.packages.sprpga)((java.lang.Object)(recoveredValue5));
            java.lang.Class recoveredValue7 = com.spire.presentation.packages.sprmbq.class;
            java.lang.Object recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
            com.spire.presentation.packages.sprmbq recoveredValue9 = (com.spire.presentation.packages.sprmbq)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprmbq recoveredValue10 = recoveredValue9;
            if (recoveredValue9 == null) {
               continue looprecoveredValue3;
            } else {
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprmbq)(recoveredValue10)).spr_u2517__u00AE_((double)(arg1));
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  continue looprecoveredValue3;
               } else {
                  double recoveredValue12 = ((com.spire.presentation.packages.sprmbq)(recoveredValue10)).spr_u25A1__u00AE_((double)(arg1));
                  return (double)(recoveredValue12);
               }
            }
         }
      }
   }

   private void spr_u2120__u252D_(com.spire.presentation.packages.sprurq arg0, double arg1, int arg2, double arg3, double arg4, double arg5, double arg6) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = 0.0D;
      int recoveredValue2 = 0;
      int recoveredValue3 = (arg3 > arg5 ? 1 : arg3 == arg5 ? 0 : -1);
      if (recoveredValue3 == 0) {
         double recoveredValue4 = arg4;
         double recoveredValue5 = (double)(recoveredValue0);
         double recoveredValue6 = (double)(recoveredValue1);
         int recoveredValue7 = (int)(recoveredValue2);
         double recoveredValue8 = (double)(recoveredValue4);
         double recoveredValue9 = (double)(arg6);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = (recoveredValue9 > arg4 ? 1 : recoveredValue9 == arg4 ? 0 : -1);
            if (recoveredValue11 <= 0) {
               int recoveredValue12 = (recoveredValue8 > arg6 ? 1 : recoveredValue8 == arg6 ? 0 : -1);
               if (recoveredValue12 < 0) {
                  return;
               } else {
                  if (recoveredValue7 <= 1) {
                     int recoveredValue13 = recoveredValue7 + (1);
                     double recoveredValue14 = arg3;
                     double recoveredValue15 = recoveredValue8;
                     int recoveredValue16 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                     if (recoveredValue16 <= 0) {
                        com.spire.presentation.packages.sprwrq recoveredValue17 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue18 = ((com.spire.presentation.packages.sprwrq)(recoveredValue17)).spr_u215B__u252D_();
                        double recoveredValue19 = -(recoveredValue18);
                        double recoveredValue20 = (recoveredValue8 + recoveredValue19);
                        double recoveredValue21 = recoveredValue20;
                        double recoveredValue22 = (double)(recoveredValue14);
                        double recoveredValue23 = (double)(recoveredValue15);
                        int recoveredValue24 = (int)(recoveredValue13);
                        double recoveredValue25 = (double)(recoveredValue21);
                        double recoveredValue26 = (double)(arg6);
                        recoveredValue5 = recoveredValue22;
                        recoveredValue6 = recoveredValue23;
                        recoveredValue7 = recoveredValue24;
                        recoveredValue8 = recoveredValue25;
                        recoveredValue9 = recoveredValue26;
                        continue looprecoveredValue10;
                     } else {
                        com.spire.presentation.packages.sprwrq recoveredValue27 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue28 = ((com.spire.presentation.packages.sprwrq)(recoveredValue27)).spr_u215B__u252D_();
                        double recoveredValue29 = (recoveredValue8 + recoveredValue28);
                        double recoveredValue30 = recoveredValue29;
                        double recoveredValue31 = (double)(recoveredValue14);
                        double recoveredValue32 = (double)(recoveredValue15);
                        int recoveredValue33 = (int)(recoveredValue13);
                        double recoveredValue34 = (double)(recoveredValue30);
                        double recoveredValue35 = (double)(arg6);
                        recoveredValue5 = recoveredValue31;
                        recoveredValue6 = recoveredValue32;
                        recoveredValue7 = recoveredValue33;
                        recoveredValue8 = recoveredValue34;
                        recoveredValue9 = recoveredValue35;
                        continue looprecoveredValue10;
                     }
                  } else {
                     int recoveredValue36 = (arg3 > recoveredValue5 ? 1 : arg3 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue36 <= 0) {
                        int recoveredValue37 = (recoveredValue8 > recoveredValue6 ? 1 : recoveredValue8 == recoveredValue6 ? 0 : -1);
                        if (recoveredValue37 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue38 = recoveredValue7 + (1);
                           double recoveredValue39 = arg3;
                           double recoveredValue40 = recoveredValue8;
                           int recoveredValue41 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue41 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue42 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue43 = ((com.spire.presentation.packages.sprwrq)(recoveredValue42)).spr_u215B__u252D_();
                              double recoveredValue44 = -(recoveredValue43);
                              double recoveredValue45 = (recoveredValue8 + recoveredValue44);
                              double recoveredValue46 = recoveredValue45;
                              double recoveredValue47 = (double)(recoveredValue39);
                              double recoveredValue48 = (double)(recoveredValue40);
                              int recoveredValue49 = (int)(recoveredValue38);
                              double recoveredValue50 = (double)(recoveredValue46);
                              double recoveredValue51 = (double)(arg6);
                              recoveredValue5 = recoveredValue47;
                              recoveredValue6 = recoveredValue48;
                              recoveredValue7 = recoveredValue49;
                              recoveredValue8 = recoveredValue50;
                              recoveredValue9 = recoveredValue51;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue52 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue53 = ((com.spire.presentation.packages.sprwrq)(recoveredValue52)).spr_u215B__u252D_();
                              double recoveredValue54 = (recoveredValue8 + recoveredValue53);
                              double recoveredValue55 = recoveredValue54;
                              double recoveredValue56 = (double)(recoveredValue39);
                              double recoveredValue57 = (double)(recoveredValue40);
                              int recoveredValue58 = (int)(recoveredValue38);
                              double recoveredValue59 = (double)(recoveredValue55);
                              double recoveredValue60 = (double)(arg6);
                              recoveredValue5 = recoveredValue56;
                              recoveredValue6 = recoveredValue57;
                              recoveredValue7 = recoveredValue58;
                              recoveredValue8 = recoveredValue59;
                              recoveredValue9 = recoveredValue60;
                              continue looprecoveredValue10;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue61 = recoveredValue7 + (1);
                           double recoveredValue62 = arg3;
                           double recoveredValue63 = recoveredValue8;
                           int recoveredValue64 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue64 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue65 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue66 = ((com.spire.presentation.packages.sprwrq)(recoveredValue65)).spr_u215B__u252D_();
                              double recoveredValue67 = -(recoveredValue66);
                              double recoveredValue68 = (recoveredValue8 + recoveredValue67);
                              double recoveredValue69 = recoveredValue68;
                              double recoveredValue70 = (double)(recoveredValue62);
                              double recoveredValue71 = (double)(recoveredValue63);
                              int recoveredValue72 = (int)(recoveredValue61);
                              double recoveredValue73 = (double)(recoveredValue69);
                              double recoveredValue74 = (double)(arg6);
                              recoveredValue5 = recoveredValue70;
                              recoveredValue6 = recoveredValue71;
                              recoveredValue7 = recoveredValue72;
                              recoveredValue8 = recoveredValue73;
                              recoveredValue9 = recoveredValue74;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue75 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue76 = ((com.spire.presentation.packages.sprwrq)(recoveredValue75)).spr_u215B__u252D_();
                              double recoveredValue77 = (recoveredValue8 + recoveredValue76);
                              double recoveredValue78 = recoveredValue77;
                              double recoveredValue79 = (double)(recoveredValue62);
                              double recoveredValue80 = (double)(recoveredValue63);
                              int recoveredValue81 = (int)(recoveredValue61);
                              double recoveredValue82 = (double)(recoveredValue78);
                              double recoveredValue83 = (double)(arg6);
                              recoveredValue5 = recoveredValue79;
                              recoveredValue6 = recoveredValue80;
                              recoveredValue7 = recoveredValue81;
                              recoveredValue8 = recoveredValue82;
                              recoveredValue9 = recoveredValue83;
                              continue looprecoveredValue10;
                           }
                        }
                     } else {
                        int recoveredValue84 = (recoveredValue8 > recoveredValue6 ? 1 : recoveredValue8 == recoveredValue6 ? 0 : -1);
                        if (recoveredValue84 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue85 = recoveredValue7 + (1);
                           double recoveredValue86 = arg3;
                           double recoveredValue87 = recoveredValue8;
                           int recoveredValue88 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue88 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue89 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue90 = ((com.spire.presentation.packages.sprwrq)(recoveredValue89)).spr_u215B__u252D_();
                              double recoveredValue91 = -(recoveredValue90);
                              double recoveredValue92 = (recoveredValue8 + recoveredValue91);
                              double recoveredValue93 = recoveredValue92;
                              double recoveredValue94 = (double)(recoveredValue86);
                              double recoveredValue95 = (double)(recoveredValue87);
                              int recoveredValue96 = (int)(recoveredValue85);
                              double recoveredValue97 = (double)(recoveredValue93);
                              double recoveredValue98 = (double)(arg6);
                              recoveredValue5 = recoveredValue94;
                              recoveredValue6 = recoveredValue95;
                              recoveredValue7 = recoveredValue96;
                              recoveredValue8 = recoveredValue97;
                              recoveredValue9 = recoveredValue98;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue99 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue100 = ((com.spire.presentation.packages.sprwrq)(recoveredValue99)).spr_u215B__u252D_();
                              double recoveredValue101 = (recoveredValue8 + recoveredValue100);
                              double recoveredValue102 = recoveredValue101;
                              double recoveredValue103 = (double)(recoveredValue86);
                              double recoveredValue104 = (double)(recoveredValue87);
                              int recoveredValue105 = (int)(recoveredValue85);
                              double recoveredValue106 = (double)(recoveredValue102);
                              double recoveredValue107 = (double)(arg6);
                              recoveredValue5 = recoveredValue103;
                              recoveredValue6 = recoveredValue104;
                              recoveredValue7 = recoveredValue105;
                              recoveredValue8 = recoveredValue106;
                              recoveredValue9 = recoveredValue107;
                              continue looprecoveredValue10;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue108 = recoveredValue7 + (1);
                           double recoveredValue109 = arg3;
                           double recoveredValue110 = recoveredValue8;
                           int recoveredValue111 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue111 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue112 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue113 = ((com.spire.presentation.packages.sprwrq)(recoveredValue112)).spr_u215B__u252D_();
                              double recoveredValue114 = -(recoveredValue113);
                              double recoveredValue115 = (recoveredValue8 + recoveredValue114);
                              double recoveredValue116 = recoveredValue115;
                              double recoveredValue117 = (double)(recoveredValue109);
                              double recoveredValue118 = (double)(recoveredValue110);
                              int recoveredValue119 = (int)(recoveredValue108);
                              double recoveredValue120 = (double)(recoveredValue116);
                              double recoveredValue121 = (double)(arg6);
                              recoveredValue5 = recoveredValue117;
                              recoveredValue6 = recoveredValue118;
                              recoveredValue7 = recoveredValue119;
                              recoveredValue8 = recoveredValue120;
                              recoveredValue9 = recoveredValue121;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue122 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue123 = ((com.spire.presentation.packages.sprwrq)(recoveredValue122)).spr_u215B__u252D_();
                              double recoveredValue124 = (recoveredValue8 + recoveredValue123);
                              double recoveredValue125 = recoveredValue124;
                              double recoveredValue126 = (double)(recoveredValue109);
                              double recoveredValue127 = (double)(recoveredValue110);
                              int recoveredValue128 = (int)(recoveredValue108);
                              double recoveredValue129 = (double)(recoveredValue125);
                              double recoveredValue130 = (double)(arg6);
                              recoveredValue5 = recoveredValue126;
                              recoveredValue6 = recoveredValue127;
                              recoveredValue7 = recoveredValue128;
                              recoveredValue8 = recoveredValue129;
                              recoveredValue9 = recoveredValue130;
                              continue looprecoveredValue10;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue131 = (recoveredValue8 < arg6 ? -1 : recoveredValue8 == arg6 ? 0 : 1);
               if (recoveredValue131 > 0) {
                  return;
               } else {
                  if (recoveredValue7 <= 1) {
                     int recoveredValue132 = recoveredValue7 + (1);
                     double recoveredValue133 = arg3;
                     double recoveredValue134 = recoveredValue8;
                     int recoveredValue135 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                     if (recoveredValue135 <= 0) {
                        com.spire.presentation.packages.sprwrq recoveredValue136 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue137 = ((com.spire.presentation.packages.sprwrq)(recoveredValue136)).spr_u215B__u252D_();
                        double recoveredValue138 = -(recoveredValue137);
                        double recoveredValue139 = (recoveredValue8 + recoveredValue138);
                        double recoveredValue140 = recoveredValue139;
                        double recoveredValue141 = (double)(recoveredValue133);
                        double recoveredValue142 = (double)(recoveredValue134);
                        int recoveredValue143 = (int)(recoveredValue132);
                        double recoveredValue144 = (double)(recoveredValue140);
                        double recoveredValue145 = (double)(arg6);
                        recoveredValue5 = recoveredValue141;
                        recoveredValue6 = recoveredValue142;
                        recoveredValue7 = recoveredValue143;
                        recoveredValue8 = recoveredValue144;
                        recoveredValue9 = recoveredValue145;
                        continue looprecoveredValue10;
                     } else {
                        com.spire.presentation.packages.sprwrq recoveredValue146 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue147 = ((com.spire.presentation.packages.sprwrq)(recoveredValue146)).spr_u215B__u252D_();
                        double recoveredValue148 = (recoveredValue8 + recoveredValue147);
                        double recoveredValue149 = recoveredValue148;
                        double recoveredValue150 = (double)(recoveredValue133);
                        double recoveredValue151 = (double)(recoveredValue134);
                        int recoveredValue152 = (int)(recoveredValue132);
                        double recoveredValue153 = (double)(recoveredValue149);
                        double recoveredValue154 = (double)(arg6);
                        recoveredValue5 = recoveredValue150;
                        recoveredValue6 = recoveredValue151;
                        recoveredValue7 = recoveredValue152;
                        recoveredValue8 = recoveredValue153;
                        recoveredValue9 = recoveredValue154;
                        continue looprecoveredValue10;
                     }
                  } else {
                     int recoveredValue155 = (arg3 > recoveredValue5 ? 1 : arg3 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue155 <= 0) {
                        int recoveredValue156 = (recoveredValue8 > recoveredValue6 ? 1 : recoveredValue8 == recoveredValue6 ? 0 : -1);
                        if (recoveredValue156 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue157 = recoveredValue7 + (1);
                           double recoveredValue158 = arg3;
                           double recoveredValue159 = recoveredValue8;
                           int recoveredValue160 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue160 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue161 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue162 = ((com.spire.presentation.packages.sprwrq)(recoveredValue161)).spr_u215B__u252D_();
                              double recoveredValue163 = -(recoveredValue162);
                              double recoveredValue164 = (recoveredValue8 + recoveredValue163);
                              double recoveredValue165 = recoveredValue164;
                              double recoveredValue166 = (double)(recoveredValue158);
                              double recoveredValue167 = (double)(recoveredValue159);
                              int recoveredValue168 = (int)(recoveredValue157);
                              double recoveredValue169 = (double)(recoveredValue165);
                              double recoveredValue170 = (double)(arg6);
                              recoveredValue5 = recoveredValue166;
                              recoveredValue6 = recoveredValue167;
                              recoveredValue7 = recoveredValue168;
                              recoveredValue8 = recoveredValue169;
                              recoveredValue9 = recoveredValue170;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue171 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue172 = ((com.spire.presentation.packages.sprwrq)(recoveredValue171)).spr_u215B__u252D_();
                              double recoveredValue173 = (recoveredValue8 + recoveredValue172);
                              double recoveredValue174 = recoveredValue173;
                              double recoveredValue175 = (double)(recoveredValue158);
                              double recoveredValue176 = (double)(recoveredValue159);
                              int recoveredValue177 = (int)(recoveredValue157);
                              double recoveredValue178 = (double)(recoveredValue174);
                              double recoveredValue179 = (double)(arg6);
                              recoveredValue5 = recoveredValue175;
                              recoveredValue6 = recoveredValue176;
                              recoveredValue7 = recoveredValue177;
                              recoveredValue8 = recoveredValue178;
                              recoveredValue9 = recoveredValue179;
                              continue looprecoveredValue10;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue180 = recoveredValue7 + (1);
                           double recoveredValue181 = arg3;
                           double recoveredValue182 = recoveredValue8;
                           int recoveredValue183 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue183 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue184 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue185 = ((com.spire.presentation.packages.sprwrq)(recoveredValue184)).spr_u215B__u252D_();
                              double recoveredValue186 = -(recoveredValue185);
                              double recoveredValue187 = (recoveredValue8 + recoveredValue186);
                              double recoveredValue188 = recoveredValue187;
                              double recoveredValue189 = (double)(recoveredValue181);
                              double recoveredValue190 = (double)(recoveredValue182);
                              int recoveredValue191 = (int)(recoveredValue180);
                              double recoveredValue192 = (double)(recoveredValue188);
                              double recoveredValue193 = (double)(arg6);
                              recoveredValue5 = recoveredValue189;
                              recoveredValue6 = recoveredValue190;
                              recoveredValue7 = recoveredValue191;
                              recoveredValue8 = recoveredValue192;
                              recoveredValue9 = recoveredValue193;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue194 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue195 = ((com.spire.presentation.packages.sprwrq)(recoveredValue194)).spr_u215B__u252D_();
                              double recoveredValue196 = (recoveredValue8 + recoveredValue195);
                              double recoveredValue197 = recoveredValue196;
                              double recoveredValue198 = (double)(recoveredValue181);
                              double recoveredValue199 = (double)(recoveredValue182);
                              int recoveredValue200 = (int)(recoveredValue180);
                              double recoveredValue201 = (double)(recoveredValue197);
                              double recoveredValue202 = (double)(arg6);
                              recoveredValue5 = recoveredValue198;
                              recoveredValue6 = recoveredValue199;
                              recoveredValue7 = recoveredValue200;
                              recoveredValue8 = recoveredValue201;
                              recoveredValue9 = recoveredValue202;
                              continue looprecoveredValue10;
                           }
                        }
                     } else {
                        int recoveredValue203 = (recoveredValue8 > recoveredValue6 ? 1 : recoveredValue8 == recoveredValue6 ? 0 : -1);
                        if (recoveredValue203 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue204 = recoveredValue7 + (1);
                           double recoveredValue205 = arg3;
                           double recoveredValue206 = recoveredValue8;
                           int recoveredValue207 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue207 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue208 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue209 = ((com.spire.presentation.packages.sprwrq)(recoveredValue208)).spr_u215B__u252D_();
                              double recoveredValue210 = -(recoveredValue209);
                              double recoveredValue211 = (recoveredValue8 + recoveredValue210);
                              double recoveredValue212 = recoveredValue211;
                              double recoveredValue213 = (double)(recoveredValue205);
                              double recoveredValue214 = (double)(recoveredValue206);
                              int recoveredValue215 = (int)(recoveredValue204);
                              double recoveredValue216 = (double)(recoveredValue212);
                              double recoveredValue217 = (double)(arg6);
                              recoveredValue5 = recoveredValue213;
                              recoveredValue6 = recoveredValue214;
                              recoveredValue7 = recoveredValue215;
                              recoveredValue8 = recoveredValue216;
                              recoveredValue9 = recoveredValue217;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue218 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue219 = ((com.spire.presentation.packages.sprwrq)(recoveredValue218)).spr_u215B__u252D_();
                              double recoveredValue220 = (recoveredValue8 + recoveredValue219);
                              double recoveredValue221 = recoveredValue220;
                              double recoveredValue222 = (double)(recoveredValue205);
                              double recoveredValue223 = (double)(recoveredValue206);
                              int recoveredValue224 = (int)(recoveredValue204);
                              double recoveredValue225 = (double)(recoveredValue221);
                              double recoveredValue226 = (double)(arg6);
                              recoveredValue5 = recoveredValue222;
                              recoveredValue6 = recoveredValue223;
                              recoveredValue7 = recoveredValue224;
                              recoveredValue8 = recoveredValue225;
                              recoveredValue9 = recoveredValue226;
                              continue looprecoveredValue10;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue8), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue227 = recoveredValue7 + (1);
                           double recoveredValue228 = arg3;
                           double recoveredValue229 = recoveredValue8;
                           int recoveredValue230 = (arg6 > arg4 ? 1 : arg6 == arg4 ? 0 : -1);
                           if (recoveredValue230 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue231 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue232 = ((com.spire.presentation.packages.sprwrq)(recoveredValue231)).spr_u215B__u252D_();
                              double recoveredValue233 = -(recoveredValue232);
                              double recoveredValue234 = (recoveredValue8 + recoveredValue233);
                              double recoveredValue235 = recoveredValue234;
                              double recoveredValue236 = (double)(recoveredValue228);
                              double recoveredValue237 = (double)(recoveredValue229);
                              int recoveredValue238 = (int)(recoveredValue227);
                              double recoveredValue239 = (double)(recoveredValue235);
                              double recoveredValue240 = (double)(arg6);
                              recoveredValue5 = recoveredValue236;
                              recoveredValue6 = recoveredValue237;
                              recoveredValue7 = recoveredValue238;
                              recoveredValue8 = recoveredValue239;
                              recoveredValue9 = recoveredValue240;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue241 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue242 = ((com.spire.presentation.packages.sprwrq)(recoveredValue241)).spr_u215B__u252D_();
                              double recoveredValue243 = (recoveredValue8 + recoveredValue242);
                              double recoveredValue244 = recoveredValue243;
                              double recoveredValue245 = (double)(recoveredValue228);
                              double recoveredValue246 = (double)(recoveredValue229);
                              int recoveredValue247 = (int)(recoveredValue227);
                              double recoveredValue248 = (double)(recoveredValue244);
                              double recoveredValue249 = (double)(arg6);
                              recoveredValue5 = recoveredValue245;
                              recoveredValue6 = recoveredValue246;
                              recoveredValue7 = recoveredValue247;
                              recoveredValue8 = recoveredValue248;
                              recoveredValue9 = recoveredValue249;
                              continue looprecoveredValue10;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         double recoveredValue250 = arg3;
         double recoveredValue251 = (double)(recoveredValue0);
         double recoveredValue252 = (double)(recoveredValue1);
         int recoveredValue253 = (int)(recoveredValue2);
         double recoveredValue254 = (double)(recoveredValue250);
         double recoveredValue255 = (double)(arg5);
         looprecoveredValue256: while (true) {
            int recoveredValue257 = (recoveredValue255 > arg3 ? 1 : recoveredValue255 == arg3 ? 0 : -1);
            if (recoveredValue257 <= 0) {
               int recoveredValue258 = (recoveredValue254 > arg5 ? 1 : recoveredValue254 == arg5 ? 0 : -1);
               if (recoveredValue258 < 0) {
                  return;
               } else {
                  double recoveredValue259 = (arg6 - arg4);
                  double recoveredValue260 = (recoveredValue254 - arg3);
                  double recoveredValue261 = (arg5 - arg3);
                  double recoveredValue262 = (recoveredValue260 / recoveredValue261);
                  double recoveredValue263 = (recoveredValue259 * recoveredValue262);
                  double recoveredValue264 = (recoveredValue263 + arg4);
                  double recoveredValue265 = recoveredValue264;
                  if (recoveredValue253 <= 1) {
                     int recoveredValue266 = recoveredValue253 + (1);
                     double recoveredValue267 = recoveredValue254;
                     double recoveredValue268 = recoveredValue265;
                     int recoveredValue269 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                     if (recoveredValue269 <= 0) {
                        com.spire.presentation.packages.sprwrq recoveredValue270 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue271 = ((com.spire.presentation.packages.sprwrq)(recoveredValue270)).spr_u215B__u252D_();
                        double recoveredValue272 = -(recoveredValue271);
                        double recoveredValue273 = (recoveredValue254 + recoveredValue272);
                        double recoveredValue274 = recoveredValue273;
                        double recoveredValue275 = (double)(recoveredValue267);
                        double recoveredValue276 = (double)(recoveredValue268);
                        int recoveredValue277 = (int)(recoveredValue266);
                        double recoveredValue278 = (double)(recoveredValue274);
                        double recoveredValue279 = (double)(arg5);
                        recoveredValue251 = recoveredValue275;
                        recoveredValue252 = recoveredValue276;
                        recoveredValue253 = recoveredValue277;
                        recoveredValue254 = recoveredValue278;
                        recoveredValue255 = recoveredValue279;
                        continue looprecoveredValue256;
                     } else {
                        com.spire.presentation.packages.sprwrq recoveredValue280 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue281 = ((com.spire.presentation.packages.sprwrq)(recoveredValue280)).spr_u215B__u252D_();
                        double recoveredValue282 = (recoveredValue254 + recoveredValue281);
                        double recoveredValue283 = recoveredValue282;
                        double recoveredValue284 = (double)(recoveredValue267);
                        double recoveredValue285 = (double)(recoveredValue268);
                        int recoveredValue286 = (int)(recoveredValue266);
                        double recoveredValue287 = (double)(recoveredValue283);
                        double recoveredValue288 = (double)(arg5);
                        recoveredValue251 = recoveredValue284;
                        recoveredValue252 = recoveredValue285;
                        recoveredValue253 = recoveredValue286;
                        recoveredValue254 = recoveredValue287;
                        recoveredValue255 = recoveredValue288;
                        continue looprecoveredValue256;
                     }
                  } else {
                     int recoveredValue289 = (recoveredValue254 > recoveredValue251 ? 1 : recoveredValue254 == recoveredValue251 ? 0 : -1);
                     if (recoveredValue289 <= 0) {
                        int recoveredValue290 = (recoveredValue265 > recoveredValue252 ? 1 : recoveredValue265 == recoveredValue252 ? 0 : -1);
                        if (recoveredValue290 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue265), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue291 = recoveredValue253 + (1);
                           double recoveredValue292 = recoveredValue254;
                           double recoveredValue293 = recoveredValue265;
                           int recoveredValue294 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue294 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue295 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue296 = ((com.spire.presentation.packages.sprwrq)(recoveredValue295)).spr_u215B__u252D_();
                              double recoveredValue297 = -(recoveredValue296);
                              double recoveredValue298 = (recoveredValue254 + recoveredValue297);
                              double recoveredValue299 = recoveredValue298;
                              double recoveredValue300 = (double)(recoveredValue292);
                              double recoveredValue301 = (double)(recoveredValue293);
                              int recoveredValue302 = (int)(recoveredValue291);
                              double recoveredValue303 = (double)(recoveredValue299);
                              double recoveredValue304 = (double)(arg5);
                              recoveredValue251 = recoveredValue300;
                              recoveredValue252 = recoveredValue301;
                              recoveredValue253 = recoveredValue302;
                              recoveredValue254 = recoveredValue303;
                              recoveredValue255 = recoveredValue304;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue305 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue306 = ((com.spire.presentation.packages.sprwrq)(recoveredValue305)).spr_u215B__u252D_();
                              double recoveredValue307 = (recoveredValue254 + recoveredValue306);
                              double recoveredValue308 = recoveredValue307;
                              double recoveredValue309 = (double)(recoveredValue292);
                              double recoveredValue310 = (double)(recoveredValue293);
                              int recoveredValue311 = (int)(recoveredValue291);
                              double recoveredValue312 = (double)(recoveredValue308);
                              double recoveredValue313 = (double)(arg5);
                              recoveredValue251 = recoveredValue309;
                              recoveredValue252 = recoveredValue310;
                              recoveredValue253 = recoveredValue311;
                              recoveredValue254 = recoveredValue312;
                              recoveredValue255 = recoveredValue313;
                              continue looprecoveredValue256;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue265), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue314 = recoveredValue253 + (1);
                           double recoveredValue315 = recoveredValue254;
                           double recoveredValue316 = recoveredValue265;
                           int recoveredValue317 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue317 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue318 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue319 = ((com.spire.presentation.packages.sprwrq)(recoveredValue318)).spr_u215B__u252D_();
                              double recoveredValue320 = -(recoveredValue319);
                              double recoveredValue321 = (recoveredValue254 + recoveredValue320);
                              double recoveredValue322 = recoveredValue321;
                              double recoveredValue323 = (double)(recoveredValue315);
                              double recoveredValue324 = (double)(recoveredValue316);
                              int recoveredValue325 = (int)(recoveredValue314);
                              double recoveredValue326 = (double)(recoveredValue322);
                              double recoveredValue327 = (double)(arg5);
                              recoveredValue251 = recoveredValue323;
                              recoveredValue252 = recoveredValue324;
                              recoveredValue253 = recoveredValue325;
                              recoveredValue254 = recoveredValue326;
                              recoveredValue255 = recoveredValue327;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue328 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue329 = ((com.spire.presentation.packages.sprwrq)(recoveredValue328)).spr_u215B__u252D_();
                              double recoveredValue330 = (recoveredValue254 + recoveredValue329);
                              double recoveredValue331 = recoveredValue330;
                              double recoveredValue332 = (double)(recoveredValue315);
                              double recoveredValue333 = (double)(recoveredValue316);
                              int recoveredValue334 = (int)(recoveredValue314);
                              double recoveredValue335 = (double)(recoveredValue331);
                              double recoveredValue336 = (double)(arg5);
                              recoveredValue251 = recoveredValue332;
                              recoveredValue252 = recoveredValue333;
                              recoveredValue253 = recoveredValue334;
                              recoveredValue254 = recoveredValue335;
                              recoveredValue255 = recoveredValue336;
                              continue looprecoveredValue256;
                           }
                        }
                     } else {
                        int recoveredValue337 = (recoveredValue265 > recoveredValue252 ? 1 : recoveredValue265 == recoveredValue252 ? 0 : -1);
                        if (recoveredValue337 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue265), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue338 = recoveredValue253 + (1);
                           double recoveredValue339 = recoveredValue254;
                           double recoveredValue340 = recoveredValue265;
                           int recoveredValue341 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue341 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue342 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue343 = ((com.spire.presentation.packages.sprwrq)(recoveredValue342)).spr_u215B__u252D_();
                              double recoveredValue344 = -(recoveredValue343);
                              double recoveredValue345 = (recoveredValue254 + recoveredValue344);
                              double recoveredValue346 = recoveredValue345;
                              double recoveredValue347 = (double)(recoveredValue339);
                              double recoveredValue348 = (double)(recoveredValue340);
                              int recoveredValue349 = (int)(recoveredValue338);
                              double recoveredValue350 = (double)(recoveredValue346);
                              double recoveredValue351 = (double)(arg5);
                              recoveredValue251 = recoveredValue347;
                              recoveredValue252 = recoveredValue348;
                              recoveredValue253 = recoveredValue349;
                              recoveredValue254 = recoveredValue350;
                              recoveredValue255 = recoveredValue351;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue352 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue353 = ((com.spire.presentation.packages.sprwrq)(recoveredValue352)).spr_u215B__u252D_();
                              double recoveredValue354 = (recoveredValue254 + recoveredValue353);
                              double recoveredValue355 = recoveredValue354;
                              double recoveredValue356 = (double)(recoveredValue339);
                              double recoveredValue357 = (double)(recoveredValue340);
                              int recoveredValue358 = (int)(recoveredValue338);
                              double recoveredValue359 = (double)(recoveredValue355);
                              double recoveredValue360 = (double)(arg5);
                              recoveredValue251 = recoveredValue356;
                              recoveredValue252 = recoveredValue357;
                              recoveredValue253 = recoveredValue358;
                              recoveredValue254 = recoveredValue359;
                              recoveredValue255 = recoveredValue360;
                              continue looprecoveredValue256;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue265), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue361 = recoveredValue253 + (1);
                           double recoveredValue362 = recoveredValue254;
                           double recoveredValue363 = recoveredValue265;
                           int recoveredValue364 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue364 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue365 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue366 = ((com.spire.presentation.packages.sprwrq)(recoveredValue365)).spr_u215B__u252D_();
                              double recoveredValue367 = -(recoveredValue366);
                              double recoveredValue368 = (recoveredValue254 + recoveredValue367);
                              double recoveredValue369 = recoveredValue368;
                              double recoveredValue370 = (double)(recoveredValue362);
                              double recoveredValue371 = (double)(recoveredValue363);
                              int recoveredValue372 = (int)(recoveredValue361);
                              double recoveredValue373 = (double)(recoveredValue369);
                              double recoveredValue374 = (double)(arg5);
                              recoveredValue251 = recoveredValue370;
                              recoveredValue252 = recoveredValue371;
                              recoveredValue253 = recoveredValue372;
                              recoveredValue254 = recoveredValue373;
                              recoveredValue255 = recoveredValue374;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue375 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue376 = ((com.spire.presentation.packages.sprwrq)(recoveredValue375)).spr_u215B__u252D_();
                              double recoveredValue377 = (recoveredValue254 + recoveredValue376);
                              double recoveredValue378 = recoveredValue377;
                              double recoveredValue379 = (double)(recoveredValue362);
                              double recoveredValue380 = (double)(recoveredValue363);
                              int recoveredValue381 = (int)(recoveredValue361);
                              double recoveredValue382 = (double)(recoveredValue378);
                              double recoveredValue383 = (double)(arg5);
                              recoveredValue251 = recoveredValue379;
                              recoveredValue252 = recoveredValue380;
                              recoveredValue253 = recoveredValue381;
                              recoveredValue254 = recoveredValue382;
                              recoveredValue255 = recoveredValue383;
                              continue looprecoveredValue256;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue384 = (recoveredValue254 < arg5 ? -1 : recoveredValue254 == arg5 ? 0 : 1);
               if (recoveredValue384 > 0) {
                  return;
               } else {
                  double recoveredValue385 = (arg6 - arg4);
                  double recoveredValue386 = (recoveredValue254 - arg3);
                  double recoveredValue387 = (arg5 - arg3);
                  double recoveredValue388 = (recoveredValue386 / recoveredValue387);
                  double recoveredValue389 = (recoveredValue385 * recoveredValue388);
                  double recoveredValue390 = (recoveredValue389 + arg4);
                  double recoveredValue391 = recoveredValue390;
                  if (recoveredValue253 <= 1) {
                     int recoveredValue392 = recoveredValue253 + (1);
                     double recoveredValue393 = recoveredValue254;
                     double recoveredValue394 = recoveredValue391;
                     int recoveredValue395 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                     if (recoveredValue395 <= 0) {
                        com.spire.presentation.packages.sprwrq recoveredValue396 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue397 = ((com.spire.presentation.packages.sprwrq)(recoveredValue396)).spr_u215B__u252D_();
                        double recoveredValue398 = -(recoveredValue397);
                        double recoveredValue399 = (recoveredValue254 + recoveredValue398);
                        double recoveredValue400 = recoveredValue399;
                        double recoveredValue401 = (double)(recoveredValue393);
                        double recoveredValue402 = (double)(recoveredValue394);
                        int recoveredValue403 = (int)(recoveredValue392);
                        double recoveredValue404 = (double)(recoveredValue400);
                        double recoveredValue405 = (double)(arg5);
                        recoveredValue251 = recoveredValue401;
                        recoveredValue252 = recoveredValue402;
                        recoveredValue253 = recoveredValue403;
                        recoveredValue254 = recoveredValue404;
                        recoveredValue255 = recoveredValue405;
                        continue looprecoveredValue256;
                     } else {
                        com.spire.presentation.packages.sprwrq recoveredValue406 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                        double recoveredValue407 = ((com.spire.presentation.packages.sprwrq)(recoveredValue406)).spr_u215B__u252D_();
                        double recoveredValue408 = (recoveredValue254 + recoveredValue407);
                        double recoveredValue409 = recoveredValue408;
                        double recoveredValue410 = (double)(recoveredValue393);
                        double recoveredValue411 = (double)(recoveredValue394);
                        int recoveredValue412 = (int)(recoveredValue392);
                        double recoveredValue413 = (double)(recoveredValue409);
                        double recoveredValue414 = (double)(arg5);
                        recoveredValue251 = recoveredValue410;
                        recoveredValue252 = recoveredValue411;
                        recoveredValue253 = recoveredValue412;
                        recoveredValue254 = recoveredValue413;
                        recoveredValue255 = recoveredValue414;
                        continue looprecoveredValue256;
                     }
                  } else {
                     int recoveredValue415 = (recoveredValue254 > recoveredValue251 ? 1 : recoveredValue254 == recoveredValue251 ? 0 : -1);
                     if (recoveredValue415 <= 0) {
                        int recoveredValue416 = (recoveredValue391 > recoveredValue252 ? 1 : recoveredValue391 == recoveredValue252 ? 0 : -1);
                        if (recoveredValue416 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue391), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue417 = recoveredValue253 + (1);
                           double recoveredValue418 = recoveredValue254;
                           double recoveredValue419 = recoveredValue391;
                           int recoveredValue420 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue420 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue421 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue422 = ((com.spire.presentation.packages.sprwrq)(recoveredValue421)).spr_u215B__u252D_();
                              double recoveredValue423 = -(recoveredValue422);
                              double recoveredValue424 = (recoveredValue254 + recoveredValue423);
                              double recoveredValue425 = recoveredValue424;
                              double recoveredValue426 = (double)(recoveredValue418);
                              double recoveredValue427 = (double)(recoveredValue419);
                              int recoveredValue428 = (int)(recoveredValue417);
                              double recoveredValue429 = (double)(recoveredValue425);
                              double recoveredValue430 = (double)(arg5);
                              recoveredValue251 = recoveredValue426;
                              recoveredValue252 = recoveredValue427;
                              recoveredValue253 = recoveredValue428;
                              recoveredValue254 = recoveredValue429;
                              recoveredValue255 = recoveredValue430;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue431 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue432 = ((com.spire.presentation.packages.sprwrq)(recoveredValue431)).spr_u215B__u252D_();
                              double recoveredValue433 = (recoveredValue254 + recoveredValue432);
                              double recoveredValue434 = recoveredValue433;
                              double recoveredValue435 = (double)(recoveredValue418);
                              double recoveredValue436 = (double)(recoveredValue419);
                              int recoveredValue437 = (int)(recoveredValue417);
                              double recoveredValue438 = (double)(recoveredValue434);
                              double recoveredValue439 = (double)(arg5);
                              recoveredValue251 = recoveredValue435;
                              recoveredValue252 = recoveredValue436;
                              recoveredValue253 = recoveredValue437;
                              recoveredValue254 = recoveredValue438;
                              recoveredValue255 = recoveredValue439;
                              continue looprecoveredValue256;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue391), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue440 = recoveredValue253 + (1);
                           double recoveredValue441 = recoveredValue254;
                           double recoveredValue442 = recoveredValue391;
                           int recoveredValue443 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue443 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue444 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue445 = ((com.spire.presentation.packages.sprwrq)(recoveredValue444)).spr_u215B__u252D_();
                              double recoveredValue446 = -(recoveredValue445);
                              double recoveredValue447 = (recoveredValue254 + recoveredValue446);
                              double recoveredValue448 = recoveredValue447;
                              double recoveredValue449 = (double)(recoveredValue441);
                              double recoveredValue450 = (double)(recoveredValue442);
                              int recoveredValue451 = (int)(recoveredValue440);
                              double recoveredValue452 = (double)(recoveredValue448);
                              double recoveredValue453 = (double)(arg5);
                              recoveredValue251 = recoveredValue449;
                              recoveredValue252 = recoveredValue450;
                              recoveredValue253 = recoveredValue451;
                              recoveredValue254 = recoveredValue452;
                              recoveredValue255 = recoveredValue453;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue454 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue455 = ((com.spire.presentation.packages.sprwrq)(recoveredValue454)).spr_u215B__u252D_();
                              double recoveredValue456 = (recoveredValue254 + recoveredValue455);
                              double recoveredValue457 = recoveredValue456;
                              double recoveredValue458 = (double)(recoveredValue441);
                              double recoveredValue459 = (double)(recoveredValue442);
                              int recoveredValue460 = (int)(recoveredValue440);
                              double recoveredValue461 = (double)(recoveredValue457);
                              double recoveredValue462 = (double)(arg5);
                              recoveredValue251 = recoveredValue458;
                              recoveredValue252 = recoveredValue459;
                              recoveredValue253 = recoveredValue460;
                              recoveredValue254 = recoveredValue461;
                              recoveredValue255 = recoveredValue462;
                              continue looprecoveredValue256;
                           }
                        }
                     } else {
                        int recoveredValue463 = (recoveredValue391 > recoveredValue252 ? 1 : recoveredValue391 == recoveredValue252 ? 0 : -1);
                        if (recoveredValue463 <= 0) {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue391), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           int recoveredValue464 = recoveredValue253 + (1);
                           double recoveredValue465 = recoveredValue254;
                           double recoveredValue466 = recoveredValue391;
                           int recoveredValue467 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue467 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue468 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue469 = ((com.spire.presentation.packages.sprwrq)(recoveredValue468)).spr_u215B__u252D_();
                              double recoveredValue470 = -(recoveredValue469);
                              double recoveredValue471 = (recoveredValue254 + recoveredValue470);
                              double recoveredValue472 = recoveredValue471;
                              double recoveredValue473 = (double)(recoveredValue465);
                              double recoveredValue474 = (double)(recoveredValue466);
                              int recoveredValue475 = (int)(recoveredValue464);
                              double recoveredValue476 = (double)(recoveredValue472);
                              double recoveredValue477 = (double)(arg5);
                              recoveredValue251 = recoveredValue473;
                              recoveredValue252 = recoveredValue474;
                              recoveredValue253 = recoveredValue475;
                              recoveredValue254 = recoveredValue476;
                              recoveredValue255 = recoveredValue477;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue478 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue479 = ((com.spire.presentation.packages.sprwrq)(recoveredValue478)).spr_u215B__u252D_();
                              double recoveredValue480 = (recoveredValue254 + recoveredValue479);
                              double recoveredValue481 = recoveredValue480;
                              double recoveredValue482 = (double)(recoveredValue465);
                              double recoveredValue483 = (double)(recoveredValue466);
                              int recoveredValue484 = (int)(recoveredValue464);
                              double recoveredValue485 = (double)(recoveredValue481);
                              double recoveredValue486 = (double)(arg5);
                              recoveredValue251 = recoveredValue482;
                              recoveredValue252 = recoveredValue483;
                              recoveredValue253 = recoveredValue484;
                              recoveredValue254 = recoveredValue485;
                              recoveredValue255 = recoveredValue486;
                              continue looprecoveredValue256;
                           }
                        } else {
                           this.spr_u2532__u252D_((com.spire.presentation.packages.sprurq)(arg0), (double)(arg1), (int)(arg2), (double)(recoveredValue254), (double)(recoveredValue391), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                           int recoveredValue487 = recoveredValue253 + (1);
                           double recoveredValue488 = recoveredValue254;
                           double recoveredValue489 = recoveredValue391;
                           int recoveredValue490 = (arg5 > arg3 ? 1 : arg5 == arg3 ? 0 : -1);
                           if (recoveredValue490 <= 0) {
                              com.spire.presentation.packages.sprwrq recoveredValue491 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue492 = ((com.spire.presentation.packages.sprwrq)(recoveredValue491)).spr_u215B__u252D_();
                              double recoveredValue493 = -(recoveredValue492);
                              double recoveredValue494 = (recoveredValue254 + recoveredValue493);
                              double recoveredValue495 = recoveredValue494;
                              double recoveredValue496 = (double)(recoveredValue488);
                              double recoveredValue497 = (double)(recoveredValue489);
                              int recoveredValue498 = (int)(recoveredValue487);
                              double recoveredValue499 = (double)(recoveredValue495);
                              double recoveredValue500 = (double)(arg5);
                              recoveredValue251 = recoveredValue496;
                              recoveredValue252 = recoveredValue497;
                              recoveredValue253 = recoveredValue498;
                              recoveredValue254 = recoveredValue499;
                              recoveredValue255 = recoveredValue500;
                              continue looprecoveredValue256;
                           } else {
                              com.spire.presentation.packages.sprwrq recoveredValue501 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue502 = ((com.spire.presentation.packages.sprwrq)(recoveredValue501)).spr_u215B__u252D_();
                              double recoveredValue503 = (recoveredValue254 + recoveredValue502);
                              double recoveredValue504 = recoveredValue503;
                              double recoveredValue505 = (double)(recoveredValue488);
                              double recoveredValue506 = (double)(recoveredValue489);
                              int recoveredValue507 = (int)(recoveredValue487);
                              double recoveredValue508 = (double)(recoveredValue504);
                              double recoveredValue509 = (double)(arg5);
                              recoveredValue251 = recoveredValue505;
                              recoveredValue252 = recoveredValue506;
                              recoveredValue253 = recoveredValue507;
                              recoveredValue254 = recoveredValue508;
                              recoveredValue255 = recoveredValue509;
                              continue looprecoveredValue256;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private double spr_u250E__u252C_(com.spire.presentation.packages.sprcla arg0, double arg1, double arg2, com.spire.presentation.packages.sprjqq arg3) {
      com.spire.presentation.packages.spryuq recoveredValue0 = ((com.spire.presentation.packages.sprcla)(arg0)).spr_u2109__u00A9_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (double)(arg1);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprpga recoveredValue6 = (com.spire.presentation.packages.sprpga)((java.lang.Object)(recoveredValue5));
            java.lang.Class recoveredValue7 = com.spire.presentation.packages.spryaq.class;
            java.lang.Object recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
            com.spire.presentation.packages.spryaq recoveredValue9 = (com.spire.presentation.packages.spryaq)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.spryaq recoveredValue10 = recoveredValue9;
            if (recoveredValue9 == null) {
               continue looprecoveredValue3;
            } else {
               boolean recoveredValue11 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2517__u00AE_((double)(arg1));
               if (!((recoveredValue11 ? 1 : 0) == 0)) {
                  double recoveredValue12 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u25A1__u00AE_((double)(arg1));
                  return (double)(recoveredValue12);
               }
               com.spire.presentation.packages.sprwrq recoveredValue13 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
               boolean recoveredValue14 = ((com.spire.presentation.packages.sprwrq)(recoveredValue13)).spr_u257E__u252D_();
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue15 = 0;
                  int recoveredValue16 = 0;
                  double recoveredValue17 = 0.0D;
                  double recoveredValue18 = 0.0D;
                  double[] recoveredValue19 = new double[1];
                  recoveredValue19[0] = recoveredValue17;
                  double[] recoveredValue20 = recoveredValue19;
                  boolean[] recoveredValue21 = new boolean[1];
                  recoveredValue21[0] = ((recoveredValue15 & 1) != 0);
                  boolean[] recoveredValue22 = recoveredValue21;
                  this.spr_u2554__u252C_((com.spire.presentation.packages.spryaq)(recoveredValue10), (double)(arg1), (double[])(recoveredValue20), (boolean[])(recoveredValue22));
                  double recoveredValue23 = recoveredValue20[0];
                  double recoveredValue24 = recoveredValue23;
                  boolean recoveredValue25 = recoveredValue22[0];
                  boolean recoveredValue26 = recoveredValue25;
                  java.util.Iterator recoveredValue27 = ((java.lang.Iterable)(arg3)).iterator();
                  java.util.Iterator recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = (int)(recoveredValue16);
                  double recoveredValue30 = (double)(recoveredValue18);
                  looprecoveredValue31: while (true) {
                     boolean recoveredValue32 = ((java.util.Iterator)(recoveredValue28)).hasNext();
                     if ((recoveredValue32 ? 1 : 0) == 0) {
                        continue looprecoveredValue3;
                     } else {
                        java.lang.Object recoveredValue33 = ((java.util.Iterator)(recoveredValue28)).next();
                        com.spire.presentation.packages.sprcla recoveredValue34 = (com.spire.presentation.packages.sprcla)((java.lang.Object)(recoveredValue33));
                        com.spire.presentation.packages.sprcla recoveredValue35 = recoveredValue34;
                        if (((java.lang.Object)(recoveredValue34)) == ((java.lang.Object)(arg0))) {
                           int recoveredValue36 = (int)(recoveredValue29);
                           double recoveredValue37 = (double)(recoveredValue30);
                           recoveredValue29 = recoveredValue36;
                           recoveredValue30 = recoveredValue37;
                           continue looprecoveredValue31;
                        } else {
                           java.lang.Class recoveredValue38 = com.spire.presentation.packages.sprhtq.class;
                           java.lang.Object recoveredValue39 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue35), (java.lang.Class)(recoveredValue38));
                           com.spire.presentation.packages.sprhtq recoveredValue40 = (com.spire.presentation.packages.sprhtq)((java.lang.Object)(recoveredValue39));
                           com.spire.presentation.packages.sprhtq recoveredValue41 = recoveredValue40;
                           if (recoveredValue40 == null) {
                              java.lang.Class recoveredValue42 = com.spire.presentation.packages.sprvlq.class;
                              java.lang.Object recoveredValue43 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue35), (java.lang.Class)(recoveredValue42));
                              com.spire.presentation.packages.sprvlq recoveredValue44 = (com.spire.presentation.packages.sprvlq)((java.lang.Object)(recoveredValue43));
                              com.spire.presentation.packages.sprvlq recoveredValue45 = recoveredValue44;
                              if (recoveredValue44 == null) {
                                 java.lang.Class recoveredValue46 = com.spire.presentation.packages.sprgnq.class;
                                 java.lang.Object recoveredValue47 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue35), (java.lang.Class)(recoveredValue46));
                                 com.spire.presentation.packages.sprgnq recoveredValue48 = (com.spire.presentation.packages.sprgnq)((java.lang.Object)(recoveredValue47));
                                 com.spire.presentation.packages.sprgnq recoveredValue49 = recoveredValue48;
                                 if (recoveredValue48 == null) {
                                    int recoveredValue50 = (int)(recoveredValue29);
                                    double recoveredValue51 = (double)(recoveredValue30);
                                    recoveredValue29 = recoveredValue50;
                                    recoveredValue30 = recoveredValue51;
                                    continue looprecoveredValue31;
                                 } else {
                                    double recoveredValue52 = ((com.spire.presentation.packages.sprgnq)(recoveredValue49)).spr_u3181_();
                                    com.spire.presentation.packages.sprwrq recoveredValue53 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                                    double recoveredValue54 = ((com.spire.presentation.packages.sprwrq)(recoveredValue53)).spr_u257B__u252C_();
                                    boolean recoveredValue55 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(arg2), (double)(recoveredValue52), (double)(recoveredValue54));
                                    if ((recoveredValue55 ? 1 : 0) == 0) {
                                       int recoveredValue56 = (int)(recoveredValue29);
                                       double recoveredValue57 = (double)(recoveredValue30);
                                       recoveredValue29 = recoveredValue56;
                                       recoveredValue30 = recoveredValue57;
                                       continue looprecoveredValue31;
                                    } else {
                                       double[] recoveredValue58 = new double[1];
                                       recoveredValue58[0] = recoveredValue30;
                                       double[] recoveredValue59 = recoveredValue58;
                                       boolean[] recoveredValue60 = new boolean[1];
                                       recoveredValue60[0] = ((recoveredValue29 & 1) != 0);
                                       boolean[] recoveredValue61 = recoveredValue60;
                                       double recoveredValue62 = ((com.spire.presentation.packages.sprgnq)(recoveredValue49)).spr_u2546__uFEFF__u2014_();
                                       this.spr_u2554__u252C_((com.spire.presentation.packages.spryaq)(recoveredValue10), (double)(recoveredValue62), (double[])(recoveredValue59), (boolean[])(recoveredValue61));
                                       double recoveredValue63 = recoveredValue59[0];
                                       double recoveredValue64 = recoveredValue63;
                                       boolean recoveredValue65 = recoveredValue60[0];
                                       boolean recoveredValue66 = recoveredValue65;
                                       if ((recoveredValue26 ? 1 : 0) == (recoveredValue66 ? 1 : 0)) {
                                          int recoveredValue67 = (int)((recoveredValue66 ? 1 : 0));
                                          double recoveredValue68 = (double)(recoveredValue64);
                                          recoveredValue29 = recoveredValue67;
                                          recoveredValue30 = recoveredValue68;
                                          continue looprecoveredValue31;
                                       } else {
                                          double recoveredValue69 = java.lang.Math.abs((double)(recoveredValue24));
                                          double recoveredValue70 = java.lang.Math.abs((double)(recoveredValue64));
                                          com.spire.presentation.packages.sprwrq recoveredValue71 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                                          double recoveredValue72 = ((com.spire.presentation.packages.sprwrq)(recoveredValue71)).spr_u257B__u252C_();
                                          boolean recoveredValue73 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(recoveredValue69), (double)(recoveredValue70), (double)(recoveredValue72));
                                          if ((recoveredValue73 ? 1 : 0) == 0) {
                                             int recoveredValue74 = (int)((recoveredValue66 ? 1 : 0));
                                             double recoveredValue75 = (double)(recoveredValue64);
                                             recoveredValue29 = recoveredValue74;
                                             recoveredValue30 = recoveredValue75;
                                             continue looprecoveredValue31;
                                          } else {
                                             double recoveredValue76 = ((com.spire.presentation.packages.sprgnq)(recoveredValue49)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue77 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                             double recoveredValue78 = (recoveredValue76 + recoveredValue77);
                                             ((com.spire.presentation.packages.sprgnq)(recoveredValue49)).spr_u233A__u00A9_((double)(recoveredValue78));
                                             double recoveredValue79 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                             double recoveredValue80 = (arg1 + recoveredValue79);
                                             return (double)(recoveredValue80);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 double recoveredValue81 = ((com.spire.presentation.packages.sprvlq)(recoveredValue45)).spr_u3181_();
                                 com.spire.presentation.packages.sprwrq recoveredValue82 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                                 double recoveredValue83 = ((com.spire.presentation.packages.sprwrq)(recoveredValue82)).spr_u257B__u252C_();
                                 boolean recoveredValue84 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(arg2), (double)(recoveredValue81), (double)(recoveredValue83));
                                 if ((recoveredValue84 ? 1 : 0) == 0) {
                                    int recoveredValue85 = (int)(recoveredValue29);
                                    double recoveredValue86 = (double)(recoveredValue30);
                                    recoveredValue29 = recoveredValue85;
                                    recoveredValue30 = recoveredValue86;
                                    continue looprecoveredValue31;
                                 } else {
                                    double[] recoveredValue87 = new double[1];
                                    recoveredValue87[0] = recoveredValue30;
                                    double[] recoveredValue88 = recoveredValue87;
                                    boolean[] recoveredValue89 = new boolean[1];
                                    recoveredValue89[0] = ((recoveredValue29 & 1) != 0);
                                    boolean[] recoveredValue90 = recoveredValue89;
                                    double recoveredValue91 = ((com.spire.presentation.packages.sprvlq)(recoveredValue45)).spr_u2546__uFEFF__u2014_();
                                    this.spr_u2554__u252C_((com.spire.presentation.packages.spryaq)(recoveredValue10), (double)(recoveredValue91), (double[])(recoveredValue88), (boolean[])(recoveredValue90));
                                    double recoveredValue92 = recoveredValue88[0];
                                    double recoveredValue93 = recoveredValue92;
                                    boolean recoveredValue94 = recoveredValue89[0];
                                    boolean recoveredValue95 = recoveredValue94;
                                    if ((recoveredValue26 ? 1 : 0) == (recoveredValue95 ? 1 : 0)) {
                                       int recoveredValue96 = (int)((recoveredValue95 ? 1 : 0));
                                       double recoveredValue97 = (double)(recoveredValue93);
                                       recoveredValue29 = recoveredValue96;
                                       recoveredValue30 = recoveredValue97;
                                       continue looprecoveredValue31;
                                    } else {
                                       double recoveredValue98 = java.lang.Math.abs((double)(recoveredValue24));
                                       double recoveredValue99 = java.lang.Math.abs((double)(recoveredValue93));
                                       com.spire.presentation.packages.sprwrq recoveredValue100 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                                       double recoveredValue101 = ((com.spire.presentation.packages.sprwrq)(recoveredValue100)).spr_u257B__u252C_();
                                       boolean recoveredValue102 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(recoveredValue98), (double)(recoveredValue99), (double)(recoveredValue101));
                                       if ((recoveredValue102 ? 1 : 0) == 0) {
                                          int recoveredValue103 = (int)((recoveredValue95 ? 1 : 0));
                                          double recoveredValue104 = (double)(recoveredValue93);
                                          recoveredValue29 = recoveredValue103;
                                          recoveredValue30 = recoveredValue104;
                                          continue looprecoveredValue31;
                                       } else {
                                          double recoveredValue105 = ((com.spire.presentation.packages.sprvlq)(recoveredValue45)).spr_u2546__uFEFF__u2014_();
                                          double recoveredValue106 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                          double recoveredValue107 = (recoveredValue105 + recoveredValue106);
                                          ((com.spire.presentation.packages.sprvlq)(recoveredValue45)).spr_u233A__u00A9_((double)(recoveredValue107));
                                          double recoveredValue108 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                          double recoveredValue109 = (arg1 + recoveredValue108);
                                          return (double)(recoveredValue109);
                                       }
                                    }
                                 }
                              }
                           } else {
                              double recoveredValue110 = ((com.spire.presentation.packages.sprhtq)(recoveredValue41)).spr_u3181_();
                              com.spire.presentation.packages.sprwrq recoveredValue111 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue112 = ((com.spire.presentation.packages.sprwrq)(recoveredValue111)).spr_u257B__u252C_();
                              boolean recoveredValue113 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(arg2), (double)(recoveredValue110), (double)(recoveredValue112));
                              if ((recoveredValue113 ? 1 : 0) == 0) {
                                 int recoveredValue114 = (int)(recoveredValue29);
                                 double recoveredValue115 = (double)(recoveredValue30);
                                 recoveredValue29 = recoveredValue114;
                                 recoveredValue30 = recoveredValue115;
                                 continue looprecoveredValue31;
                              } else {
                                 double[] recoveredValue116 = new double[1];
                                 recoveredValue116[0] = recoveredValue30;
                                 double[] recoveredValue117 = recoveredValue116;
                                 boolean[] recoveredValue118 = new boolean[1];
                                 recoveredValue118[0] = ((recoveredValue29 & 1) != 0);
                                 boolean[] recoveredValue119 = recoveredValue118;
                                 double recoveredValue120 = ((com.spire.presentation.packages.sprhtq)(recoveredValue41)).spr_u2546__uFEFF__u2014_();
                                 this.spr_u2554__u252C_((com.spire.presentation.packages.spryaq)(recoveredValue10), (double)(recoveredValue120), (double[])(recoveredValue117), (boolean[])(recoveredValue119));
                                 double recoveredValue121 = recoveredValue117[0];
                                 double recoveredValue122 = recoveredValue121;
                                 boolean recoveredValue123 = recoveredValue118[0];
                                 boolean recoveredValue124 = recoveredValue123;
                                 if ((recoveredValue26 ? 1 : 0) == (recoveredValue124 ? 1 : 0)) {
                                    int recoveredValue125 = (int)((recoveredValue124 ? 1 : 0));
                                    double recoveredValue126 = (double)(recoveredValue122);
                                    recoveredValue29 = recoveredValue125;
                                    recoveredValue30 = recoveredValue126;
                                    continue looprecoveredValue31;
                                 } else {
                                    double recoveredValue127 = java.lang.Math.abs((double)(recoveredValue24));
                                    double recoveredValue128 = java.lang.Math.abs((double)(recoveredValue122));
                                    com.spire.presentation.packages.sprwrq recoveredValue129 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                                    double recoveredValue130 = ((com.spire.presentation.packages.sprwrq)(recoveredValue129)).spr_u257B__u252C_();
                                    boolean recoveredValue131 = com.spire.presentation.packages.sprukq.spr_u00AC__u252C_((double)(recoveredValue127), (double)(recoveredValue128), (double)(recoveredValue130));
                                    if ((recoveredValue131 ? 1 : 0) == 0) {
                                       int recoveredValue132 = (int)((recoveredValue124 ? 1 : 0));
                                       double recoveredValue133 = (double)(recoveredValue122);
                                       recoveredValue29 = recoveredValue132;
                                       recoveredValue30 = recoveredValue133;
                                       continue looprecoveredValue31;
                                    } else {
                                       double recoveredValue134 = ((com.spire.presentation.packages.sprhtq)(recoveredValue41)).spr_u2546__uFEFF__u2014_();
                                       double recoveredValue135 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                       double recoveredValue136 = (recoveredValue134 + recoveredValue135);
                                       ((com.spire.presentation.packages.sprhtq)(recoveredValue41)).spr_u233A__u00A9_((double)(recoveredValue136));
                                       double recoveredValue137 = ((com.spire.presentation.packages.spryaq)(recoveredValue10)).spr_u2543__u252F_();
                                       double recoveredValue138 = (arg1 + recoveredValue137);
                                       return (double)(recoveredValue138);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u21A0__u252C_(com.spire.presentation.packages.sprurq arg0, double arg1, int arg2, double arg3, double arg4, boolean arg5, boolean arg6) {
      com.spire.presentation.packages.sprwrq recoveredValue0 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprwrq)(recoveredValue0)).spr_u224B__u252C_();
      int recoveredValue15;
      int recoveredValue16;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         recoveredValue15 = (int)((arg5 ? 1 : 0));
recoveredValue16 = (int)((arg6 ? 1 : 0));
         break joinrecoveredValue2;
      } else {
         int recoveredValue7;
         joinrecoveredValue4: {
   if ((arg5 ? 1 : 0) != 0) {
            recoveredValue7 = (int)(0);
            break joinrecoveredValue4;
         } else {
            recoveredValue7 = (int)(1);
            break joinrecoveredValue4;
         }
         }
         int recoveredValue8 = recoveredValue7;
         int recoveredValue12;
         joinrecoveredValue9: {
   if ((arg6 ? 1 : 0) != 0) {
            recoveredValue12 = (int)(0);
            break joinrecoveredValue9;
         } else {
            recoveredValue12 = (int)(1);
            break joinrecoveredValue9;
         }
         }
         int recoveredValue13 = recoveredValue12;
         recoveredValue15 = (int)(recoveredValue8);
recoveredValue16 = (int)(recoveredValue13);
         break joinrecoveredValue2;
      }
      }
      double recoveredValue17 = (arg3 * arg1);
      double recoveredValue18 = (double)(arg2);
      double recoveredValue19 = (recoveredValue17 / recoveredValue18);
      double recoveredValue20 = recoveredValue19;
      double recoveredValue21 = (arg4 * arg1);
      double recoveredValue22 = (double)(arg2);
      double recoveredValue23 = (recoveredValue21 / recoveredValue22);
      double recoveredValue24 = recoveredValue23;
      int recoveredValue25 = (int)(recoveredValue20);
      double recoveredValue26 = (double)(recoveredValue25);
      double recoveredValue27 = (recoveredValue20 - recoveredValue26);
      double recoveredValue28 = java.lang.Math.abs((double)(recoveredValue27));
      double recoveredValue29 = recoveredValue28;
      int recoveredValue30 = (int)(recoveredValue24);
      double recoveredValue31 = (double)(recoveredValue30);
      double recoveredValue32 = (recoveredValue24 - recoveredValue31);
      double recoveredValue33 = java.lang.Math.abs((double)(recoveredValue32));
      double recoveredValue34 = recoveredValue33;
      if (recoveredValue16 == 0) {
         if (recoveredValue16 == 0) {
            if (recoveredValue16 != 0) {
               joinrecoveredValue35: {
         if (recoveredValue16 != 0) {
                  
                  break joinrecoveredValue35;
               } else {
                  if (recoveredValue15 != 0) {
                     
                     break joinrecoveredValue35;
                  } else {
                     int recoveredValue38 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                     if (recoveredValue38 >= 0) {
                        
                        break joinrecoveredValue35;
                     } else {
                        int recoveredValue40 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                        if (recoveredValue40 <= 0) {
                           
                           break joinrecoveredValue35;
                        } else {
                           int recoveredValue42 = (int)(recoveredValue20);
                           int recoveredValue43 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue42), (int)(recoveredValue43));
                           
                           break joinrecoveredValue35;
                        }
                     }
                  }
               }
               }
               return;
            } else {
               if (recoveredValue15 == 0) {
                  joinrecoveredValue45: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue45;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue45;
                     } else {
                        int recoveredValue48 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                        if (recoveredValue48 >= 0) {
                           
                           break joinrecoveredValue45;
                        } else {
                           int recoveredValue50 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue50 <= 0) {
                              
                              break joinrecoveredValue45;
                           } else {
                              int recoveredValue52 = (int)(recoveredValue20);
                              int recoveredValue53 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue52), (int)(recoveredValue53));
                              
                              break joinrecoveredValue45;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  int recoveredValue55 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                  if (recoveredValue55 >= 0) {
                     return;
                  } else {
                     int recoveredValue56 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                     if (!(recoveredValue56 >= 0)) {
                        int recoveredValue57 = (int)(recoveredValue20);
                        int recoveredValue58 = (int)(recoveredValue24);
                        ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue57), (int)(recoveredValue58));
                        return;
                     }
                     return;
                  }
               }
            }
         } else {
            if (recoveredValue15 != 0) {
               if (recoveredValue16 != 0) {
                  joinrecoveredValue59: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue59;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue59;
                     } else {
                        int recoveredValue62 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                        if (recoveredValue62 >= 0) {
                           
                           break joinrecoveredValue59;
                        } else {
                           int recoveredValue64 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue64 <= 0) {
                              
                              break joinrecoveredValue59;
                           } else {
                              int recoveredValue66 = (int)(recoveredValue20);
                              int recoveredValue67 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue66), (int)(recoveredValue67));
                              
                              break joinrecoveredValue59;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  if (recoveredValue15 == 0) {
                     joinrecoveredValue69: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue69;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue69;
                        } else {
                           int recoveredValue72 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                           if (recoveredValue72 >= 0) {
                              
                              break joinrecoveredValue69;
                           } else {
                              int recoveredValue74 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue74 <= 0) {
                                 
                                 break joinrecoveredValue69;
                              } else {
                                 int recoveredValue76 = (int)(recoveredValue20);
                                 int recoveredValue77 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue76), (int)(recoveredValue77));
                                 
                                 break joinrecoveredValue69;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     int recoveredValue79 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                     if (recoveredValue79 >= 0) {
                        return;
                     } else {
                        int recoveredValue80 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                        if (!(recoveredValue80 >= 0)) {
                           int recoveredValue81 = (int)(recoveredValue20);
                           int recoveredValue82 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue81), (int)(recoveredValue82));
                           return;
                        }
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue83 = (recoveredValue29 > 0.5D ? 1 : recoveredValue29 == 0.5D ? 0 : -1);
               if (recoveredValue83 <= 0) {
                  return;
               } else {
                  int recoveredValue84 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                  if (!(recoveredValue84 <= 0)) {
                     int recoveredValue85 = (int)(recoveredValue20);
                     int recoveredValue86 = (int)(recoveredValue24);
                     ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue85), (int)(recoveredValue86));
                     return;
                  }
                  return;
               }
            }
         }
      } else {
         if (recoveredValue15 == 0) {
            if (recoveredValue16 == 0) {
               if (recoveredValue16 != 0) {
                  joinrecoveredValue87: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue87;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue87;
                     } else {
                        int recoveredValue90 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                        if (recoveredValue90 >= 0) {
                           
                           break joinrecoveredValue87;
                        } else {
                           int recoveredValue92 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue92 <= 0) {
                              
                              break joinrecoveredValue87;
                           } else {
                              int recoveredValue94 = (int)(recoveredValue20);
                              int recoveredValue95 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue94), (int)(recoveredValue95));
                              
                              break joinrecoveredValue87;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  if (recoveredValue15 == 0) {
                     joinrecoveredValue97: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue97;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue97;
                        } else {
                           int recoveredValue100 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                           if (recoveredValue100 >= 0) {
                              
                              break joinrecoveredValue97;
                           } else {
                              int recoveredValue102 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue102 <= 0) {
                                 
                                 break joinrecoveredValue97;
                              } else {
                                 int recoveredValue104 = (int)(recoveredValue20);
                                 int recoveredValue105 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue104), (int)(recoveredValue105));
                                 
                                 break joinrecoveredValue97;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     int recoveredValue107 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                     if (recoveredValue107 >= 0) {
                        return;
                     } else {
                        int recoveredValue108 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                        if (!(recoveredValue108 >= 0)) {
                           int recoveredValue109 = (int)(recoveredValue20);
                           int recoveredValue110 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue109), (int)(recoveredValue110));
                           return;
                        }
                        return;
                     }
                  }
               }
            } else {
               if (recoveredValue15 != 0) {
                  if (recoveredValue16 != 0) {
                     joinrecoveredValue111: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue111;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue111;
                        } else {
                           int recoveredValue114 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                           if (recoveredValue114 >= 0) {
                              
                              break joinrecoveredValue111;
                           } else {
                              int recoveredValue116 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue116 <= 0) {
                                 
                                 break joinrecoveredValue111;
                              } else {
                                 int recoveredValue118 = (int)(recoveredValue20);
                                 int recoveredValue119 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue118), (int)(recoveredValue119));
                                 
                                 break joinrecoveredValue111;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     if (recoveredValue15 == 0) {
                        joinrecoveredValue121: {
                  if (recoveredValue16 != 0) {
                           
                           break joinrecoveredValue121;
                        } else {
                           if (recoveredValue15 != 0) {
                              
                              break joinrecoveredValue121;
                           } else {
                              int recoveredValue124 = (recoveredValue29 < 0.6D ? -1 : recoveredValue29 == 0.6D ? 0 : 1);
                              if (recoveredValue124 >= 0) {
                                 
                                 break joinrecoveredValue121;
                              } else {
                                 int recoveredValue126 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                                 if (recoveredValue126 <= 0) {
                                    
                                    break joinrecoveredValue121;
                                 } else {
                                    int recoveredValue128 = (int)(recoveredValue20);
                                    int recoveredValue129 = (int)(recoveredValue24);
                                    ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue128), (int)(recoveredValue129));
                                    
                                    break joinrecoveredValue121;
                                 }
                              }
                           }
                        }
                        }
                        return;
                     } else {
                        int recoveredValue131 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                        if (recoveredValue131 >= 0) {
                           return;
                        } else {
                           int recoveredValue132 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                           if (!(recoveredValue132 >= 0)) {
                              int recoveredValue133 = (int)(recoveredValue20);
                              int recoveredValue134 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue133), (int)(recoveredValue134));
                              return;
                           }
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue135 = (recoveredValue29 > 0.5D ? 1 : recoveredValue29 == 0.5D ? 0 : -1);
                  if (recoveredValue135 <= 0) {
                     return;
                  } else {
                     int recoveredValue136 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                     if (!(recoveredValue136 <= 0)) {
                        int recoveredValue137 = (int)(recoveredValue20);
                        int recoveredValue138 = (int)(recoveredValue24);
                        ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue137), (int)(recoveredValue138));
                        return;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue139 = (recoveredValue29 > 0.2D ? 1 : recoveredValue29 == 0.2D ? 0 : -1);
            if (recoveredValue139 <= 0) {
               int recoveredValue140 = (recoveredValue29 > 0.5D ? 1 : recoveredValue29 == 0.5D ? 0 : -1);
               if (recoveredValue140 <= 0) {
                  return;
               } else {
                  int recoveredValue141 = (recoveredValue34 < 0.3D ? -1 : recoveredValue34 == 0.3D ? 0 : 1);
                  if (!(recoveredValue141 >= 0)) {
                     int recoveredValue142 = (int)(recoveredValue20);
                     int recoveredValue143 = (int)(recoveredValue24);
                     int recoveredValue144 = (recoveredValue143 + 1);
                     ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue142), (int)(recoveredValue144));
                     return;
                  }
                  return;
               }
            } else {
               int recoveredValue145 = (recoveredValue34 < 0.3D ? -1 : recoveredValue34 == 0.3D ? 0 : 1);
               if (!(recoveredValue145 >= 0)) {
                  int recoveredValue146 = (int)(recoveredValue20);
                  int recoveredValue147 = (int)(recoveredValue24);
                  ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue146), (int)(recoveredValue147));
                  return;
               }
               int recoveredValue148 = (recoveredValue29 > 0.5D ? 1 : recoveredValue29 == 0.5D ? 0 : -1);
               if (recoveredValue148 <= 0) {
                  return;
               } else {
                  int recoveredValue149 = (recoveredValue34 < 0.3D ? -1 : recoveredValue34 == 0.3D ? 0 : 1);
                  if (!(recoveredValue149 >= 0)) {
                     int recoveredValue150 = (int)(recoveredValue20);
                     int recoveredValue151 = (int)(recoveredValue24);
                     int recoveredValue152 = (recoveredValue151 + 1);
                     ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue150), (int)(recoveredValue152));
                     return;
                  }
                  return;
               }
            }
         }
      }
   }

   private void spr_u2544__u252C_(com.spire.presentation.packages.spryuq arg0, com.spire.presentation.packages.sprurq arg1) {
      com.spire.presentation.packages.sprqxq recoveredValue0 = ((com.spire.presentation.packages.sprmoq)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprqxq)(recoveredValue0)).spr_u250A__u2538_();
      int recoveredValue2 = recoveredValue1;
      double recoveredValue3 = ((com.spire.presentation.packages.sprurq)(arg1)).spr_u258A__u252D_();
      double recoveredValue4 = recoveredValue3;
      double recoveredValue5 = (double)(recoveredValue2);
      double recoveredValue6 = (recoveredValue5 / recoveredValue4);
      double recoveredValue7 = recoveredValue6;
      java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue9 = recoveredValue8;
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue9)).next();
            com.spire.presentation.packages.sprpga recoveredValue13 = (com.spire.presentation.packages.sprpga)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.sprpga recoveredValue14 = recoveredValue13;
            java.lang.Class recoveredValue15 = com.spire.presentation.packages.sprmbq.class;
            java.lang.Object recoveredValue16 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue13), (java.lang.Class)(recoveredValue15));
            com.spire.presentation.packages.sprmbq recoveredValue17 = (com.spire.presentation.packages.sprmbq)((java.lang.Object)(recoveredValue16));
            com.spire.presentation.packages.sprmbq recoveredValue18 = recoveredValue17;
            if (recoveredValue17 == null) {
               java.lang.Class recoveredValue19 = com.spire.presentation.packages.spryaq.class;
               java.lang.Object recoveredValue20 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue14), (java.lang.Class)(recoveredValue19));
               com.spire.presentation.packages.spryaq recoveredValue21 = (com.spire.presentation.packages.spryaq)((java.lang.Object)(recoveredValue20));
               com.spire.presentation.packages.spryaq recoveredValue22 = recoveredValue21;
               if (recoveredValue21 == null) {
                  continue looprecoveredValue10;
               } else {
                  double recoveredValue23 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue24 = (recoveredValue23 * recoveredValue4);
                  double recoveredValue25 = (double)(recoveredValue2);
                  double recoveredValue26 = (recoveredValue24 / recoveredValue25);
                  double recoveredValue27 = recoveredValue26;
                  double recoveredValue28 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue26));
                  double recoveredValue29 = recoveredValue28;
                  double recoveredValue30 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue31 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                  double recoveredValue32 = (recoveredValue30 + recoveredValue31);
                  double recoveredValue33 = (recoveredValue32 * recoveredValue4);
                  double recoveredValue34 = (double)(recoveredValue2);
                  double recoveredValue35 = (recoveredValue33 / recoveredValue34);
                  double recoveredValue36 = recoveredValue35;
                  double recoveredValue37 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue35));
                  double recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprwrq recoveredValue39 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                  double recoveredValue40 = ((com.spire.presentation.packages.sprwrq)(recoveredValue39)).spr_u3028__u252D_();
                  double recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = 0;
                  double recoveredValue43 = (recoveredValue27 - recoveredValue29);
                  double recoveredValue44 = java.lang.Math.abs((double)(recoveredValue43));
                  double recoveredValue45 = (recoveredValue36 - recoveredValue38);
                  double recoveredValue46 = java.lang.Math.abs((double)(recoveredValue45));
                  int recoveredValue47 = (recoveredValue44 < recoveredValue46 ? -1 : recoveredValue44 == recoveredValue46 ? 0 : 1);
                  double recoveredValue85;
                  int recoveredValue86;
                  joinrecoveredValue48: {
            if (recoveredValue47 >= 0) {
                     double recoveredValue49 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                     int recoveredValue50 = (recoveredValue49 > 0.0D ? 1 : recoveredValue49 == 0.0D ? 0 : -1);
                     double recoveredValue56;
                     joinrecoveredValue51: {
               if (recoveredValue50 <= 0) {
                        recoveredValue56 = (double)(recoveredValue41);
                        break joinrecoveredValue51;
                     } else {
                        double recoveredValue53 = -(recoveredValue41);
                        double recoveredValue54 = recoveredValue53;
                        recoveredValue56 = (double)(recoveredValue54);
                        break joinrecoveredValue51;
                     }
                     }
                     double recoveredValue57 = (double)(recoveredValue2);
                     double recoveredValue58 = (recoveredValue57 * recoveredValue38);
                     double recoveredValue59 = (recoveredValue58 / recoveredValue4);
                     double recoveredValue60 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                     double recoveredValue61 = (recoveredValue59 - recoveredValue60);
                     double recoveredValue62 = (recoveredValue61 + recoveredValue56);
                     ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2242__u252F_((double)(recoveredValue62));
                     double recoveredValue63 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u00AE__u252E_();
                     double recoveredValue64 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue65 = (recoveredValue63 - recoveredValue64);
                     ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u252C__u252F_((double)(recoveredValue65));
                     int recoveredValue66 = 0;
                     recoveredValue85 = (double)(recoveredValue56);
            recoveredValue86 = (int)(recoveredValue66);
                     break joinrecoveredValue48;
                  } else {
                     double recoveredValue68 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                     int recoveredValue69 = (recoveredValue68 < 0.0D ? -1 : recoveredValue68 == 0.0D ? 0 : 1);
                     double recoveredValue75;
                     joinrecoveredValue70: {
               if (recoveredValue69 >= 0) {
                        recoveredValue75 = (double)(recoveredValue41);
                        break joinrecoveredValue70;
                     } else {
                        double recoveredValue72 = -(recoveredValue41);
                        double recoveredValue73 = recoveredValue72;
                        recoveredValue75 = (double)(recoveredValue73);
                        break joinrecoveredValue70;
                     }
                     }
                     double recoveredValue76 = (double)(recoveredValue2);
                     double recoveredValue77 = (recoveredValue76 * recoveredValue29);
                     double recoveredValue78 = (recoveredValue77 / recoveredValue4);
                     double recoveredValue79 = (recoveredValue78 + recoveredValue75);
                     ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2242__u252F_((double)(recoveredValue79));
                     double recoveredValue80 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u00AE__u252E_();
                     double recoveredValue81 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue82 = (recoveredValue80 - recoveredValue81);
                     ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u252C__u252F_((double)(recoveredValue82));
                     int recoveredValue83 = 1;
                     recoveredValue85 = (double)(recoveredValue75);
            recoveredValue86 = (int)(recoveredValue83);
                     break joinrecoveredValue48;
                  }
                  }
                  com.spire.presentation.packages.sprwrq recoveredValue87 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                  boolean recoveredValue88 = ((com.spire.presentation.packages.sprwrq)(recoveredValue87)).spr_u251B__u252C_();
                  if ((recoveredValue88 ? 1 : 0) == 0) {
                     continue looprecoveredValue10;
                  } else {
                     double recoveredValue89 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                     double recoveredValue90 = java.lang.Math.abs((double)(recoveredValue89));
                     int recoveredValue91 = (recoveredValue90 > recoveredValue7 ? 1 : recoveredValue90 == recoveredValue7 ? 0 : -1);
                     if (recoveredValue91 <= 0) {
                        continue looprecoveredValue10;
                     } else {
                        double recoveredValue92 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                        double recoveredValue93 = (recoveredValue92 / recoveredValue7);
                        int recoveredValue94 = (int)(recoveredValue93);
                        int recoveredValue95 = recoveredValue94;
                        if (recoveredValue94 <= 0) {
                           continue looprecoveredValue10;
                        } else {
                           double recoveredValue96 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                           double recoveredValue97 = (double)(recoveredValue95);
                           double recoveredValue98 = (recoveredValue97 * recoveredValue7);
                           double recoveredValue99 = (recoveredValue96 - recoveredValue98);
                           double recoveredValue100 = (recoveredValue7 / 2.0D);
                           int recoveredValue101 = (recoveredValue99 < recoveredValue100 ? -1 : recoveredValue99 == recoveredValue100 ? 0 : 1);
                           if (recoveredValue101 >= 0) {
                              continue looprecoveredValue10;
                           } else {
                              double recoveredValue102 = (double)(recoveredValue95);
                              double recoveredValue103 = (recoveredValue102 * recoveredValue7);
                              com.spire.presentation.packages.sprwrq recoveredValue104 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                              double recoveredValue105 = ((com.spire.presentation.packages.sprwrq)(recoveredValue104)).spr_u257B__u252C_();
                              double recoveredValue106 = (recoveredValue103 - recoveredValue105);
                              ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u00A7__u252F_((double)(recoveredValue106));
                              double recoveredValue107 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                              int recoveredValue108 = (recoveredValue107 < 0.0D ? -1 : recoveredValue107 == 0.0D ? 0 : 1);
                              joinrecoveredValue109: {
                        if (recoveredValue108 >= 0) {
                                 
                                 break joinrecoveredValue109;
                              } else {
                                 double recoveredValue111 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                                 double recoveredValue112 = -(recoveredValue111);
                                 ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u00A7__u252F_((double)(recoveredValue112));
                                 
                                 break joinrecoveredValue109;
                              }
                              }
                              if (recoveredValue86 != 0) {
                                 continue looprecoveredValue10;
                              } else {
                                 double recoveredValue114 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                                 double recoveredValue115 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u322E__u20DE__u2530_();
                                 double recoveredValue116 = (recoveredValue114 - recoveredValue115);
                                 double recoveredValue117 = java.lang.Math.abs((double)(recoveredValue116));
                                 double recoveredValue118 = recoveredValue117;
                                 double recoveredValue119 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u00AE__u252E_();
                                 double recoveredValue120 = ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u257A__u252F_();
                                 int recoveredValue121 = (recoveredValue120 > 0.0D ? 1 : recoveredValue120 == 0.0D ? 0 : -1);
                                 double recoveredValue126;
                                 joinrecoveredValue122: {
                           if (recoveredValue121 <= 0) {
                                    double recoveredValue123 = -(recoveredValue118);
                                    recoveredValue126 = (double)(recoveredValue123);
                                    break joinrecoveredValue122;
                                 } else {
                                    recoveredValue126 = (double)(recoveredValue118);
                                    break joinrecoveredValue122;
                                 }
                                 }
                                 double recoveredValue127 = (recoveredValue119 + recoveredValue126);
                                 ((com.spire.presentation.packages.spryaq)(recoveredValue22)).spr_u2242__u252F_((double)(recoveredValue127));
                                 continue looprecoveredValue10;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               double recoveredValue128 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3181_();
               double recoveredValue129 = (recoveredValue128 * recoveredValue4);
               double recoveredValue130 = (double)(recoveredValue2);
               double recoveredValue131 = (recoveredValue129 / recoveredValue130);
               double recoveredValue132 = recoveredValue131;
               double recoveredValue133 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue131));
               double recoveredValue134 = recoveredValue133;
               double recoveredValue135 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3181_();
               double recoveredValue136 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
               double recoveredValue137 = (recoveredValue135 + recoveredValue136);
               double recoveredValue138 = (recoveredValue137 * recoveredValue4);
               double recoveredValue139 = (double)(recoveredValue2);
               double recoveredValue140 = (recoveredValue138 / recoveredValue139);
               double recoveredValue141 = recoveredValue140;
               double recoveredValue142 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue140));
               double recoveredValue143 = recoveredValue142;
               com.spire.presentation.packages.sprwrq recoveredValue144 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
               double recoveredValue145 = ((com.spire.presentation.packages.sprwrq)(recoveredValue144)).spr_u3028__u252D_();
               double recoveredValue146 = recoveredValue145;
               int recoveredValue147 = 0;
               double recoveredValue148 = (recoveredValue132 - recoveredValue134);
               double recoveredValue149 = java.lang.Math.abs((double)(recoveredValue148));
               double recoveredValue150 = (recoveredValue141 - recoveredValue143);
               double recoveredValue151 = java.lang.Math.abs((double)(recoveredValue150));
               int recoveredValue152 = (recoveredValue149 < recoveredValue151 ? -1 : recoveredValue149 == recoveredValue151 ? 0 : 1);
               double recoveredValue190;
               int recoveredValue191;
               joinrecoveredValue153: {
         if (recoveredValue152 >= 0) {
                  double recoveredValue154 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
                  int recoveredValue155 = (recoveredValue154 > 0.0D ? 1 : recoveredValue154 == 0.0D ? 0 : -1);
                  double recoveredValue161;
                  joinrecoveredValue156: {
            if (recoveredValue155 <= 0) {
                     recoveredValue161 = (double)(recoveredValue146);
                     break joinrecoveredValue156;
                  } else {
                     double recoveredValue158 = -(recoveredValue146);
                     double recoveredValue159 = recoveredValue158;
                     recoveredValue161 = (double)(recoveredValue159);
                     break joinrecoveredValue156;
                  }
                  }
                  double recoveredValue162 = (double)(recoveredValue2);
                  double recoveredValue163 = (recoveredValue162 * recoveredValue143);
                  double recoveredValue164 = (recoveredValue163 / recoveredValue4);
                  double recoveredValue165 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
                  double recoveredValue166 = (recoveredValue164 - recoveredValue165);
                  double recoveredValue167 = (recoveredValue166 + recoveredValue161);
                  ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u258E__u252F_((double)(recoveredValue167));
                  double recoveredValue168 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215C__u252F_();
                  double recoveredValue169 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3181_();
                  double recoveredValue170 = (recoveredValue168 - recoveredValue169);
                  ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3028__u2530_((double)(recoveredValue170));
                  int recoveredValue171 = 0;
                  recoveredValue190 = (double)(recoveredValue161);
         recoveredValue191 = (int)(recoveredValue171);
                  break joinrecoveredValue153;
               } else {
                  double recoveredValue173 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
                  int recoveredValue174 = (recoveredValue173 < 0.0D ? -1 : recoveredValue173 == 0.0D ? 0 : 1);
                  double recoveredValue180;
                  joinrecoveredValue175: {
            if (recoveredValue174 >= 0) {
                     recoveredValue180 = (double)(recoveredValue146);
                     break joinrecoveredValue175;
                  } else {
                     double recoveredValue177 = -(recoveredValue146);
                     double recoveredValue178 = recoveredValue177;
                     recoveredValue180 = (double)(recoveredValue178);
                     break joinrecoveredValue175;
                  }
                  }
                  double recoveredValue181 = (double)(recoveredValue2);
                  double recoveredValue182 = (recoveredValue181 * recoveredValue134);
                  double recoveredValue183 = (recoveredValue182 / recoveredValue4);
                  double recoveredValue184 = (recoveredValue183 + recoveredValue180);
                  ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u258E__u252F_((double)(recoveredValue184));
                  double recoveredValue185 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215C__u252F_();
                  double recoveredValue186 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3181_();
                  double recoveredValue187 = (recoveredValue185 - recoveredValue186);
                  ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u3028__u2530_((double)(recoveredValue187));
                  int recoveredValue188 = 1;
                  recoveredValue190 = (double)(recoveredValue180);
         recoveredValue191 = (int)(recoveredValue188);
                  break joinrecoveredValue153;
               }
               }
               com.spire.presentation.packages.sprwrq recoveredValue192 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
               boolean recoveredValue193 = ((com.spire.presentation.packages.sprwrq)(recoveredValue192)).spr_u251B__u252C_();
               if ((recoveredValue193 ? 1 : 0) == 0) {
                  continue looprecoveredValue10;
               } else {
                  double recoveredValue194 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                  double recoveredValue195 = java.lang.Math.abs((double)(recoveredValue194));
                  int recoveredValue196 = (recoveredValue195 > recoveredValue7 ? 1 : recoveredValue195 == recoveredValue7 ? 0 : -1);
                  if (recoveredValue196 <= 0) {
                     continue looprecoveredValue10;
                  } else {
                     double recoveredValue197 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                     double recoveredValue198 = (recoveredValue197 / recoveredValue7);
                     int recoveredValue199 = (int)(recoveredValue198);
                     int recoveredValue200 = recoveredValue199;
                     if (recoveredValue199 <= 0) {
                        continue looprecoveredValue10;
                     } else {
                        double recoveredValue201 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                        double recoveredValue202 = (double)(recoveredValue200);
                        double recoveredValue203 = (recoveredValue202 * recoveredValue7);
                        double recoveredValue204 = (recoveredValue201 - recoveredValue203);
                        double recoveredValue205 = (recoveredValue7 / 2.0D);
                        int recoveredValue206 = (recoveredValue204 < recoveredValue205 ? -1 : recoveredValue204 == recoveredValue205 ? 0 : 1);
                        if (recoveredValue206 >= 0) {
                           continue looprecoveredValue10;
                        } else {
                           double recoveredValue207 = (double)(recoveredValue200);
                           double recoveredValue208 = (recoveredValue207 * recoveredValue7);
                           com.spire.presentation.packages.sprwrq recoveredValue209 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
                           double recoveredValue210 = ((com.spire.presentation.packages.sprwrq)(recoveredValue209)).spr_u257B__u252C_();
                           double recoveredValue211 = (recoveredValue208 - recoveredValue210);
                           ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2154__u252F_((double)(recoveredValue211));
                           double recoveredValue212 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                           int recoveredValue213 = (recoveredValue212 < 0.0D ? -1 : recoveredValue212 == 0.0D ? 0 : 1);
                           joinrecoveredValue214: {
                     if (recoveredValue213 >= 0) {
                              
                              break joinrecoveredValue214;
                           } else {
                              double recoveredValue216 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
                              double recoveredValue217 = -(recoveredValue216);
                              ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2154__u252F_((double)(recoveredValue217));
                              
                              break joinrecoveredValue214;
                           }
                           }
                           if (recoveredValue191 != 0) {
                              continue looprecoveredValue10;
                           } else {
                              double recoveredValue219 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                              double recoveredValue220 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215F__u2530_();
                              double recoveredValue221 = (recoveredValue219 - recoveredValue220);
                              double recoveredValue222 = java.lang.Math.abs((double)(recoveredValue221));
                              double recoveredValue223 = recoveredValue222;
                              double recoveredValue224 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u215C__u252F_();
                              double recoveredValue225 = ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u2528__u252F_();
                              int recoveredValue226 = (recoveredValue225 > 0.0D ? 1 : recoveredValue225 == 0.0D ? 0 : -1);
                              double recoveredValue231;
                              joinrecoveredValue227: {
                        if (recoveredValue226 <= 0) {
                                 double recoveredValue228 = -(recoveredValue223);
                                 recoveredValue231 = (double)(recoveredValue228);
                                 break joinrecoveredValue227;
                              } else {
                                 recoveredValue231 = (double)(recoveredValue223);
                                 break joinrecoveredValue227;
                              }
                              }
                              double recoveredValue232 = (recoveredValue224 + recoveredValue231);
                              ((com.spire.presentation.packages.sprmbq)(recoveredValue18)).spr_u258E__u252F_((double)(recoveredValue232));
                              continue looprecoveredValue10;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2532__u252D_(com.spire.presentation.packages.sprurq arg0, double arg1, int arg2, double arg3, double arg4, boolean arg5, boolean arg6) {
      com.spire.presentation.packages.sprwrq recoveredValue0 = com.spire.presentation.packages.sprwrq.spr_u232C__u2527_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprwrq)(recoveredValue0)).spr_u224B__u252C_();
      int recoveredValue15;
      int recoveredValue16;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         recoveredValue15 = (int)((arg5 ? 1 : 0));
recoveredValue16 = (int)((arg6 ? 1 : 0));
         break joinrecoveredValue2;
      } else {
         int recoveredValue7;
         joinrecoveredValue4: {
   if ((arg5 ? 1 : 0) != 0) {
            recoveredValue7 = (int)(0);
            break joinrecoveredValue4;
         } else {
            recoveredValue7 = (int)(1);
            break joinrecoveredValue4;
         }
         }
         int recoveredValue8 = recoveredValue7;
         int recoveredValue12;
         joinrecoveredValue9: {
   if ((arg6 ? 1 : 0) != 0) {
            recoveredValue12 = (int)(0);
            break joinrecoveredValue9;
         } else {
            recoveredValue12 = (int)(1);
            break joinrecoveredValue9;
         }
         }
         int recoveredValue13 = recoveredValue12;
         recoveredValue15 = (int)(recoveredValue8);
recoveredValue16 = (int)(recoveredValue13);
         break joinrecoveredValue2;
      }
      }
      double recoveredValue17 = (arg3 * arg1);
      double recoveredValue18 = (double)(arg2);
      double recoveredValue19 = (recoveredValue17 / recoveredValue18);
      double recoveredValue20 = recoveredValue19;
      double recoveredValue21 = (arg4 * arg1);
      double recoveredValue22 = (double)(arg2);
      double recoveredValue23 = (recoveredValue21 / recoveredValue22);
      double recoveredValue24 = recoveredValue23;
      int recoveredValue25 = (int)(recoveredValue20);
      double recoveredValue26 = (double)(recoveredValue25);
      double recoveredValue27 = (recoveredValue20 - recoveredValue26);
      double recoveredValue28 = java.lang.Math.abs((double)(recoveredValue27));
      double recoveredValue29 = recoveredValue28;
      int recoveredValue30 = (int)(recoveredValue24);
      double recoveredValue31 = (double)(recoveredValue30);
      double recoveredValue32 = (recoveredValue24 - recoveredValue31);
      double recoveredValue33 = java.lang.Math.abs((double)(recoveredValue32));
      double recoveredValue34 = recoveredValue33;
      if (recoveredValue16 == 0) {
         if (recoveredValue16 == 0) {
            if (recoveredValue16 != 0) {
               joinrecoveredValue35: {
         if (recoveredValue16 != 0) {
                  
                  break joinrecoveredValue35;
               } else {
                  if (recoveredValue15 != 0) {
                     
                     break joinrecoveredValue35;
                  } else {
                     int recoveredValue38 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                     if (recoveredValue38 >= 0) {
                        
                        break joinrecoveredValue35;
                     } else {
                        int recoveredValue40 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                        if (recoveredValue40 <= 0) {
                           
                           break joinrecoveredValue35;
                        } else {
                           int recoveredValue42 = (int)(recoveredValue20);
                           int recoveredValue43 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue42), (int)(recoveredValue43));
                           
                           break joinrecoveredValue35;
                        }
                     }
                  }
               }
               }
               return;
            } else {
               if (recoveredValue15 == 0) {
                  joinrecoveredValue45: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue45;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue45;
                     } else {
                        int recoveredValue48 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                        if (recoveredValue48 >= 0) {
                           
                           break joinrecoveredValue45;
                        } else {
                           int recoveredValue50 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue50 <= 0) {
                              
                              break joinrecoveredValue45;
                           } else {
                              int recoveredValue52 = (int)(recoveredValue20);
                              int recoveredValue53 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue52), (int)(recoveredValue53));
                              
                              break joinrecoveredValue45;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  int recoveredValue55 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                  if (recoveredValue55 >= 0) {
                     return;
                  } else {
                     int recoveredValue56 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                     if (!(recoveredValue56 >= 0)) {
                        int recoveredValue57 = (int)(recoveredValue20);
                        int recoveredValue58 = (int)(recoveredValue24);
                        ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue57), (int)(recoveredValue58));
                        return;
                     }
                     return;
                  }
               }
            }
         } else {
            if (recoveredValue15 != 0) {
               if (recoveredValue16 != 0) {
                  joinrecoveredValue59: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue59;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue59;
                     } else {
                        int recoveredValue62 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                        if (recoveredValue62 >= 0) {
                           
                           break joinrecoveredValue59;
                        } else {
                           int recoveredValue64 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue64 <= 0) {
                              
                              break joinrecoveredValue59;
                           } else {
                              int recoveredValue66 = (int)(recoveredValue20);
                              int recoveredValue67 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue66), (int)(recoveredValue67));
                              
                              break joinrecoveredValue59;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  if (recoveredValue15 == 0) {
                     joinrecoveredValue69: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue69;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue69;
                        } else {
                           int recoveredValue72 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                           if (recoveredValue72 >= 0) {
                              
                              break joinrecoveredValue69;
                           } else {
                              int recoveredValue74 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue74 <= 0) {
                                 
                                 break joinrecoveredValue69;
                              } else {
                                 int recoveredValue76 = (int)(recoveredValue20);
                                 int recoveredValue77 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue76), (int)(recoveredValue77));
                                 
                                 break joinrecoveredValue69;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     int recoveredValue79 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                     if (recoveredValue79 >= 0) {
                        return;
                     } else {
                        int recoveredValue80 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                        if (!(recoveredValue80 >= 0)) {
                           int recoveredValue81 = (int)(recoveredValue20);
                           int recoveredValue82 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue81), (int)(recoveredValue82));
                           return;
                        }
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue83 = (recoveredValue29 > 0.3D ? 1 : recoveredValue29 == 0.3D ? 0 : -1);
               if (recoveredValue83 <= 0) {
                  return;
               } else {
                  int recoveredValue84 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                  if (!(recoveredValue84 <= 0)) {
                     int recoveredValue85 = (int)(recoveredValue20);
                     int recoveredValue86 = (int)(recoveredValue24);
                     ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue85), (int)(recoveredValue86));
                     return;
                  }
                  return;
               }
            }
         }
      } else {
         if (recoveredValue15 == 0) {
            if (recoveredValue16 == 0) {
               if (recoveredValue16 != 0) {
                  joinrecoveredValue87: {
            if (recoveredValue16 != 0) {
                     
                     break joinrecoveredValue87;
                  } else {
                     if (recoveredValue15 != 0) {
                        
                        break joinrecoveredValue87;
                     } else {
                        int recoveredValue90 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                        if (recoveredValue90 >= 0) {
                           
                           break joinrecoveredValue87;
                        } else {
                           int recoveredValue92 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                           if (recoveredValue92 <= 0) {
                              
                              break joinrecoveredValue87;
                           } else {
                              int recoveredValue94 = (int)(recoveredValue20);
                              int recoveredValue95 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue94), (int)(recoveredValue95));
                              
                              break joinrecoveredValue87;
                           }
                        }
                     }
                  }
                  }
                  return;
               } else {
                  if (recoveredValue15 == 0) {
                     joinrecoveredValue97: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue97;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue97;
                        } else {
                           int recoveredValue100 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                           if (recoveredValue100 >= 0) {
                              
                              break joinrecoveredValue97;
                           } else {
                              int recoveredValue102 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue102 <= 0) {
                                 
                                 break joinrecoveredValue97;
                              } else {
                                 int recoveredValue104 = (int)(recoveredValue20);
                                 int recoveredValue105 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue104), (int)(recoveredValue105));
                                 
                                 break joinrecoveredValue97;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     int recoveredValue107 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                     if (recoveredValue107 >= 0) {
                        return;
                     } else {
                        int recoveredValue108 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                        if (!(recoveredValue108 >= 0)) {
                           int recoveredValue109 = (int)(recoveredValue20);
                           int recoveredValue110 = (int)(recoveredValue24);
                           ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue109), (int)(recoveredValue110));
                           return;
                        }
                        return;
                     }
                  }
               }
            } else {
               if (recoveredValue15 != 0) {
                  if (recoveredValue16 != 0) {
                     joinrecoveredValue111: {
               if (recoveredValue16 != 0) {
                        
                        break joinrecoveredValue111;
                     } else {
                        if (recoveredValue15 != 0) {
                           
                           break joinrecoveredValue111;
                        } else {
                           int recoveredValue114 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                           if (recoveredValue114 >= 0) {
                              
                              break joinrecoveredValue111;
                           } else {
                              int recoveredValue116 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                              if (recoveredValue116 <= 0) {
                                 
                                 break joinrecoveredValue111;
                              } else {
                                 int recoveredValue118 = (int)(recoveredValue20);
                                 int recoveredValue119 = (int)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue118), (int)(recoveredValue119));
                                 
                                 break joinrecoveredValue111;
                              }
                           }
                        }
                     }
                     }
                     return;
                  } else {
                     if (recoveredValue15 == 0) {
                        joinrecoveredValue121: {
                  if (recoveredValue16 != 0) {
                           
                           break joinrecoveredValue121;
                        } else {
                           if (recoveredValue15 != 0) {
                              
                              break joinrecoveredValue121;
                           } else {
                              int recoveredValue124 = (recoveredValue29 < 0.9D ? -1 : recoveredValue29 == 0.9D ? 0 : 1);
                              if (recoveredValue124 >= 0) {
                                 
                                 break joinrecoveredValue121;
                              } else {
                                 int recoveredValue126 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                                 if (recoveredValue126 <= 0) {
                                    
                                    break joinrecoveredValue121;
                                 } else {
                                    int recoveredValue128 = (int)(recoveredValue20);
                                    int recoveredValue129 = (int)(recoveredValue24);
                                    ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue128), (int)(recoveredValue129));
                                    
                                    break joinrecoveredValue121;
                                 }
                              }
                           }
                        }
                        }
                        return;
                     } else {
                        int recoveredValue131 = (recoveredValue29 < 0.7D ? -1 : recoveredValue29 == 0.7D ? 0 : 1);
                        if (recoveredValue131 >= 0) {
                           return;
                        } else {
                           int recoveredValue132 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
                           if (!(recoveredValue132 >= 0)) {
                              int recoveredValue133 = (int)(recoveredValue20);
                              int recoveredValue134 = (int)(recoveredValue24);
                              ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue133), (int)(recoveredValue134));
                              return;
                           }
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue135 = (recoveredValue29 > 0.3D ? 1 : recoveredValue29 == 0.3D ? 0 : -1);
                  if (recoveredValue135 <= 0) {
                     return;
                  } else {
                     int recoveredValue136 = (recoveredValue34 > 0.5D ? 1 : recoveredValue34 == 0.5D ? 0 : -1);
                     if (!(recoveredValue136 <= 0)) {
                        int recoveredValue137 = (int)(recoveredValue20);
                        int recoveredValue138 = (int)(recoveredValue24);
                        ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue137), (int)(recoveredValue138));
                        return;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue139 = (recoveredValue29 > 0.2D ? 1 : recoveredValue29 == 0.2D ? 0 : -1);
            if (recoveredValue139 <= 0) {
               return;
            } else {
               int recoveredValue140 = (recoveredValue34 < 0.5D ? -1 : recoveredValue34 == 0.5D ? 0 : 1);
               if (!(recoveredValue140 >= 0)) {
                  int recoveredValue141 = (int)(recoveredValue20);
                  int recoveredValue142 = (int)(recoveredValue24);
                  ((com.spire.presentation.packages.sprurq)(arg0)).spr_u2247__u252C_((int)(recoveredValue141), (int)(recoveredValue142));
                  return;
               }
               return;
            }
         }
      }
   }

   private void spr_u2554__u252C_(com.spire.presentation.packages.spryaq arg0, double arg1, double[] arg2, boolean[] arg3) {
      arg3[0] = ((0 & 1) != 0);
      double recoveredValue0 = ((com.spire.presentation.packages.spryaq)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue1 = (arg1 < recoveredValue0 ? -1 : arg1 == recoveredValue0 ? 0 : 1);
      if (!(recoveredValue1 >= 0)) {
         arg3[0] = ((1 & 1) != 0);
         double recoveredValue2 = ((com.spire.presentation.packages.spryaq)(arg0)).spr_u2546__uFEFF__u2014_();
         double recoveredValue3 = (recoveredValue2 - arg1);
         arg2[0] = recoveredValue3;
         return;
      }
      double recoveredValue4 = ((com.spire.presentation.packages.spryaq)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue5 = ((com.spire.presentation.packages.spryaq)(arg0)).spr_u257A__u252F_();
      double recoveredValue6 = (recoveredValue4 + recoveredValue5);
      double recoveredValue7 = (arg1 - recoveredValue6);
      arg2[0] = recoveredValue7;
      return;
   }
}
