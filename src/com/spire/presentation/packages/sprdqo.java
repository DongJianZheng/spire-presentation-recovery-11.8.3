package com.spire.presentation.packages;

@sprtea
public class sprdqo implements sprpq {
   private double spr_u00B6_;
   private sprssp spr_u201C_;
   private sprssp spr_u2018_;
   private double spr_u2020_;
   private sprgro spr_u2026_ = new sprgro();
   private double spr_u203C_;
   private double spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2520__u00A9_/* $VF was: spr┠© */(int i, double d0, double d1) {
      this.spr_u233A__u00A9_/* $VF was: spr⌺© */(d0);
      double d2 = d1 - d0;
      double d3 = this.spr_u00B6_ + this.spr_u2020_;
      switch (i) {
         case 0:

            this.spr_u2584__u2515_/* $VF was: spr▄┕ */(0.0);
            return;
         case 1:
            this.spr_u2584__u2515_/* $VF was: spr▄┕ */((d2 - d3) / 2.0);
            return;
         case 2:
            this.spr_u2584__u2515_/* $VF was: spr▄┕ */(d2 - d3);
            return;
         case 3:
            this.spr_u25A4__u2519_/* $VF was: spr▤┙ */(d2);
            return;
         default:
            throw new IllegalArgumentException(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0000q\u0000n\u0004w\u0004qAm\u0000n\u00049Ab\rj\u0006m\ff\u000fw"));
      }
   }

   @Override
   public String toString() {
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(this.spr_u201C_.spr_u2339__u224C_/* $VF was: spr⌹≌ */().toArray());
   }

   @Override
   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u251B__u00A9_/* $VF was: spr┛© */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u201D_ = d0;
   }

   @Override
   public sprvjn spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      sprmrn sprmrn = new sprmrn();

      int i;
      for (int j = i = 0; j < this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
         sprkr sprkr = (sprkr)this.spr_u2018_.spr_u2022__u2526_/* $VF was: spr•┦ */(i);
         i++;
         sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprkr.spr_u215C__u00AC_/* $VF was: spr⅜¬ */());
      }

      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(new sprqgp());
      sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u252F__u00A9_/* $VF was: spr┯© */((float)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (float)this.spr_u3181_());
      return sprmrn;
   }

   @Override
   public boolean spr_u2557__u00AC_/* $VF was: spr╗¬ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprssp spr_u2547__u2519_/* $VF was: spr╇┙ */() {
      return this.spr_u201C_;
   }

   public sprdqo(sprssp sprssp) {
      this.spr_u201C_ = sprssp;
      this.spr_u2444__u2519_/* $VF was: spr⑄┙ */();
      this.spr_u258F__u2122_/* $VF was: spr▏™ */();
   }

   public sprssp spr_u2592__u2515_/* $VF was: spr▒┕ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u203C_ = d0;
   }

   @Override
   public double spr_u3181_() {
      return this.spr_u203C_;
   }

   @Override
   public sprrv spr_u00AC__u00A9_/* $VF was: spr¬© */() {
      return this.spr_u2026_;
   }

   private void spr_u2584__u2515_(double arg0) {
      int var3;
      for(int var10000 = var3 = 0; var10000 < this.spr_u2018_.spr_u2593__u00AC_(); var10000 = var3) {
         sprkr var4 = (sprkr)this.spr_u2018_.spr_u2022__u2526_(var3);
         var4.spr_u233A__u00A9_(arg0);
         var4.spr_u201D__u00A9_(var4.spr_u254B__u00AC_());
         ++var3;
         arg0 += var4.spr_uFE34__u00A9_();
      }

   }

   private void spr_u2444__u2519_() {
      com.spire.presentation.packages.sprssp recoveredValue0 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u201C_;
      com.spire.presentation.packages.sprssp recoveredValue1 = ((com.spire.presentation.packages.sprssp)(recoveredValue0)).spr_u322E__u20DE__u2013_();
      ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_ = recoveredValue1;
      com.spire.presentation.packages.sprdqo recoveredValue2 = (com.spire.presentation.packages.sprdqo)(this);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprssp recoveredValue4 = ((com.spire.presentation.packages.sprdqo)(recoveredValue2)).spr_u2592__u2515_();
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprssp)(recoveredValue4)).spr_u224C__u2522_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdqo recoveredValue6 = (com.spire.presentation.packages.sprdqo)(this);
            looprecoveredValue7: while (true) {
               com.spire.presentation.packages.sprssp recoveredValue8 = ((com.spire.presentation.packages.sprdqo)(recoveredValue6)).spr_u2592__u2515_();
               boolean recoveredValue9 = ((com.spire.presentation.packages.sprssp)(recoveredValue8)).spr_u224C__u2522_();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprssp recoveredValue10 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
                  java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprssp)(recoveredValue10)).spr_u2594__u2529_();
                  com.spire.presentation.packages.sprkr recoveredValue12 = (com.spire.presentation.packages.sprkr)(recoveredValue11);
                  com.spire.presentation.packages.sprkr recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = ((com.spire.presentation.packages.sprkr)(recoveredValue12)).spr_u2583_();
                  if (recoveredValue14 != 0) {
                     com.spire.presentation.packages.sprssp recoveredValue15 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.sprssp)(recoveredValue15)).spr_u322B__u20E1__u2529_((int)(1));
                     com.spire.presentation.packages.sprdqo recoveredValue16 = (com.spire.presentation.packages.sprdqo)(this);
                     recoveredValue6 = recoveredValue16;
                     continue looprecoveredValue7;
                  } else {
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprssp recoveredValue17 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
            java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprssp)(recoveredValue17)).spr_u2541__u2529_();
            com.spire.presentation.packages.sprkr recoveredValue19 = (com.spire.presentation.packages.sprkr)(recoveredValue18);
            com.spire.presentation.packages.sprkr recoveredValue20 = recoveredValue19;
            int recoveredValue21 = ((com.spire.presentation.packages.sprkr)(recoveredValue19)).spr_u2583_();
            if (recoveredValue21 != 0) {
               com.spire.presentation.packages.sprssp recoveredValue22 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprssp)(recoveredValue22)).spr_u253E__u2529_((int)(1));
               com.spire.presentation.packages.sprdqo recoveredValue23 = (com.spire.presentation.packages.sprdqo)(this);
               recoveredValue2 = recoveredValue23;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprdqo recoveredValue24 = (com.spire.presentation.packages.sprdqo)(this);
               looprecoveredValue25: while (true) {
                  com.spire.presentation.packages.sprssp recoveredValue26 = ((com.spire.presentation.packages.sprdqo)(recoveredValue24)).spr_u2592__u2515_();
                  boolean recoveredValue27 = ((com.spire.presentation.packages.sprssp)(recoveredValue26)).spr_u224C__u2522_();
                  if ((recoveredValue27 ? 1 : 0) == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprssp recoveredValue28 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
                     java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprssp)(recoveredValue28)).spr_u2594__u2529_();
                     com.spire.presentation.packages.sprkr recoveredValue30 = (com.spire.presentation.packages.sprkr)(recoveredValue29);
                     com.spire.presentation.packages.sprkr recoveredValue31 = recoveredValue30;
                     int recoveredValue32 = ((com.spire.presentation.packages.sprkr)(recoveredValue30)).spr_u2583_();
                     if (recoveredValue32 != 0) {
                        com.spire.presentation.packages.sprssp recoveredValue33 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
                        ((com.spire.presentation.packages.sprssp)(recoveredValue33)).spr_u322B__u20E1__u2529_((int)(1));
                        com.spire.presentation.packages.sprdqo recoveredValue34 = (com.spire.presentation.packages.sprdqo)(this);
                        recoveredValue24 = recoveredValue34;
                        continue looprecoveredValue25;
                     } else {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u25A4__u2519_(double arg0) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2020_;
      double recoveredValue1 = (arg0 - recoveredValue0);
      double recoveredValue2 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u00B6_;
      double recoveredValue3 = (recoveredValue1 / recoveredValue2);
      double recoveredValue4 = recoveredValue3;
      double recoveredValue5 = 0.0D;
      int recoveredValue6 = 0;
      double recoveredValue7 = (double)(recoveredValue5);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         com.spire.presentation.packages.sprssp recoveredValue11 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprssp)(recoveredValue11)).spr_u2593__u00AC_();
         if (recoveredValue9 >= recoveredValue12) {
            return;
         } else {
            com.spire.presentation.packages.sprssp recoveredValue13 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
            java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprssp)(recoveredValue13)).spr_u2022__u2526_((int)(recoveredValue8));
            com.spire.presentation.packages.sprkr recoveredValue15 = (com.spire.presentation.packages.sprkr)(recoveredValue14);
            com.spire.presentation.packages.sprkr recoveredValue16 = recoveredValue15;
            int recoveredValue17 = ((com.spire.presentation.packages.sprkr)(recoveredValue15)).spr_u2583_();
            if (recoveredValue17 != 1) {
               double recoveredValue18 = ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_u254B__u00AC_();
               ((com.spire.presentation.packages.sprkr)(recoveredValue15)).spr_u201D__u00A9_((double)(recoveredValue18));
               ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_u233A__u00A9_((double)(recoveredValue7));
               int recoveredValue19 = recoveredValue8 + (1);
               double recoveredValue20 = ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_uFE34__u00A9_();
               double recoveredValue21 = (recoveredValue7 + recoveredValue20);
               double recoveredValue22 = recoveredValue21;
               double recoveredValue23 = (double)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue19);
               int recoveredValue25 = (int)(recoveredValue19);
               recoveredValue7 = recoveredValue23;
               recoveredValue8 = recoveredValue24;
               recoveredValue9 = recoveredValue25;
               continue looprecoveredValue10;
            } else {
               double recoveredValue26 = ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_u254B__u00AC_();
               double recoveredValue27 = (recoveredValue26 * recoveredValue4);
               ((com.spire.presentation.packages.sprkr)(recoveredValue15)).spr_u201D__u00A9_((double)(recoveredValue27));
               ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_u233A__u00A9_((double)(recoveredValue7));
               int recoveredValue28 = recoveredValue8 + (1);
               double recoveredValue29 = ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_uFE34__u00A9_();
               double recoveredValue30 = (recoveredValue7 + recoveredValue29);
               double recoveredValue31 = recoveredValue30;
               double recoveredValue32 = (double)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue28);
               int recoveredValue34 = (int)(recoveredValue28);
               recoveredValue7 = recoveredValue32;
               recoveredValue8 = recoveredValue33;
               recoveredValue9 = recoveredValue34;
               continue looprecoveredValue10;
            }
         }
      }
   }

   private void spr_u258F__u2122_() {
      ((com.spire.presentation.packages.sprdqo)(this)).spr_u00B6_ = 0.0D;
      ((com.spire.presentation.packages.sprdqo)(this)).spr_u2020_ = 0.0D;
      com.spire.presentation.packages.sprgro recoveredValue0 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2026_;
      ((com.spire.presentation.packages.sprgro)(recoveredValue0)).spr_u2504_();
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         com.spire.presentation.packages.sprssp recoveredValue5 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprssp)(recoveredValue5)).spr_u2593__u00AC_();
         if (recoveredValue3 >= recoveredValue6) {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               com.spire.presentation.packages.sprssp recoveredValue11 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u201C_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprssp)(recoveredValue11)).spr_u2593__u00AC_();
               if (recoveredValue9 >= recoveredValue12) {
                  return;
               } else {
                  com.spire.presentation.packages.sprssp recoveredValue13 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u201C_;
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprssp)(recoveredValue13)).spr_u2022__u2526_((int)(recoveredValue8));
                  com.spire.presentation.packages.sprkr recoveredValue15 = (com.spire.presentation.packages.sprkr)((java.lang.Object)(recoveredValue14));
                  com.spire.presentation.packages.sprkr recoveredValue16 = recoveredValue15;
                  com.spire.presentation.packages.sprgro recoveredValue17 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2026_;
                  int recoveredValue18 = recoveredValue8 + (1);
                  com.spire.presentation.packages.sprrv recoveredValue19 = ((com.spire.presentation.packages.sprkr)(recoveredValue16)).spr_u00AC__u00A9_();
                  ((com.spire.presentation.packages.sprgro)(recoveredValue17)).spr_uFEFF__u2014__u2519_((com.spire.presentation.packages.sprrv)(recoveredValue19));
                  int recoveredValue20 = (int)(recoveredValue18);
                  int recoveredValue21 = (int)(recoveredValue18);
                  recoveredValue8 = recoveredValue20;
                  recoveredValue9 = recoveredValue21;
                  continue looprecoveredValue10;
               }
            }
         } else {
            com.spire.presentation.packages.sprssp recoveredValue22 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u2018_;
            java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprssp)(recoveredValue22)).spr_u2022__u2526_((int)(recoveredValue2));
            com.spire.presentation.packages.sprkr recoveredValue24 = (com.spire.presentation.packages.sprkr)((java.lang.Object)(recoveredValue23));
            com.spire.presentation.packages.sprkr recoveredValue25 = recoveredValue24;
            int recoveredValue26 = ((com.spire.presentation.packages.sprkr)(recoveredValue24)).spr_u2583_();
            switch (recoveredValue26) {
               case 0: {
               com.spire.presentation.packages.sprdqo recoveredValue27 = (com.spire.presentation.packages.sprdqo)(this);
               looprecoveredValue28: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprdqo recoveredValue29 = (com.spire.presentation.packages.sprdqo)(recoveredValue27);
                     recoveredValue27 = recoveredValue29;
                     continue looprecoveredValue28;
                  } else {
                     double recoveredValue30 = ((com.spire.presentation.packages.sprdqo)(recoveredValue27)).spr_u2020_;
                     double recoveredValue31 = ((com.spire.presentation.packages.sprkr)(recoveredValue25)).spr_u254B__u00AC_();
                     double recoveredValue32 = (recoveredValue30 + recoveredValue31);
                     ((com.spire.presentation.packages.sprdqo)(recoveredValue27)).spr_u2020_ = recoveredValue32;
                     int recoveredValue33 = recoveredValue2 + (1);
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue33);
                     recoveredValue2 = recoveredValue34;
                     recoveredValue3 = recoveredValue35;
                     continue looprecoveredValue4;
                  }
               }
               }
               case 1: {
               double recoveredValue36 = ((com.spire.presentation.packages.sprdqo)(this)).spr_u00B6_;
               double recoveredValue37 = ((com.spire.presentation.packages.sprkr)(recoveredValue25)).spr_u254B__u00AC_();
               double recoveredValue38 = (recoveredValue36 + recoveredValue37);
               ((com.spire.presentation.packages.sprdqo)(this)).spr_u00B6_ = recoveredValue38;
               int recoveredValue39 = recoveredValue2 + (1);
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(recoveredValue39);
               recoveredValue2 = recoveredValue40;
               recoveredValue3 = recoveredValue41;
               continue looprecoveredValue4;
               }
               case 2: {
               int recoveredValue42 = recoveredValue2 + (1);
               int recoveredValue43 = (int)(recoveredValue42);
               int recoveredValue44 = (int)(recoveredValue42);
               recoveredValue2 = recoveredValue43;
               recoveredValue3 = recoveredValue44;
               continue looprecoveredValue4;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue46 = new java.lang.IllegalArgumentException();
               throw recoveredValue46;
               }
            }
         }
      }
   }
}
