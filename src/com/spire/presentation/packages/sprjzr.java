package com.spire.presentation.packages;


import com.spire.presentation.packages.sprczr;
import com.spire.presentation.packages.sprdxr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprixr;
import com.spire.presentation.packages.sprpur;
import com.spire.presentation.packages.spryxr;
import com.spire.presentation.packages.sprzbs;
import com.spire.presentation.packages.sprztr;
public class sprjzr extends sprztr {
   private double spr_u201C_;
   private double spr_u2018_;
   private double spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private sprixr spr_u201D_;
   private double spr_u2031_;

   public void spr_u2326__u2545_(com.spire.presentation.packages.sprixr arg0) {
      this.spr_u2120__u2544_();
      this.spr_u25A6__u2544_((com.spire.presentation.packages.sprixr)(arg0));
      return;
   }

   public double spr_u215C__u2544_/* $VF was: spr⅜╄ */() {
      return this.spr_u201C_;
   }

   public double spr_u2595__u2544_/* $VF was: spr▕╄ */() {
      return this.spr_u2026_;
   }

   public void spr_u252D__u2545_(com.spire.presentation.packages.sprczr arg0) {
      ((com.spire.presentation.packages.sprczr)(arg0)).spr_u2535__u2013_();
      ((com.spire.presentation.packages.sprjzr)(this)).spr_u2525__u2544_((com.spire.presentation.packages.sprzbs)(arg0));
      com.spire.presentation.packages.spryxr recoveredValue4 = new com.spire.presentation.packages.spryxr((double)((this.spr_u2020_)), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprczr)(arg0)).spr_u25A8__u21A0_()))).spr_u3181_())));
      ((com.spire.presentation.packages.sprczr)(arg0)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue4));
      double recoveredValue5 = this.spr_u2020_;
      com.spire.presentation.packages.sprdxr recoveredValue6 = ((com.spire.presentation.packages.sprczr)(arg0)).spr_u215A__u2543_();
      double recoveredValue7 = ((com.spire.presentation.packages.sprdxr)(recoveredValue6)).spr_u2018__u2544_();
      double recoveredValue8 = (recoveredValue5 + recoveredValue7);
      this.spr_u2020_ = recoveredValue8;
      this.spr_u25A0__u2545_();
      this.spr_u2525__u2545_();
      return;
   }

   public double spr_u2556__u2545_/* $VF was: spr╖╅ */() {
      return this.spr_u2018_;
   }

   public sprjzr(double d0, double d1, double d2) {
      this.spr_u2026_ = d0;
      this.spr_u201C_ = d1;
      this.spr_u2018_ = d2;
      this.spr_u203C_ = 0.0;
      this.spr_u2031_ = 0.0;
      this.spr_u2020_ = this.spr_u201C_ + this.spr_u2026_;
   }

   public sprixr spr_u232C__u2545_/* $VF was: spr⌬╅ */() {
      return this.spr_u201D_;
   }

   public sprczr spr_u252E__u2545_/* $VF was: spr┮╅ */() {
      sprzbs a = this.spr_u250D__u2545_/* $VF was: spr┍╅ */();
      this.spr_u25A0__u2545_/* $VF was: spr■╅ */();
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprczr.class);
   }

   @Override
   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      return new sprdxr(this.spr_u201C_ + this.spr_u2026_ + this.spr_u2020_ + this.spr_u2018_, this.spr_u203C_);
   }

   private void spr_u25A0__u2545_() {
      ((com.spire.presentation.packages.sprjzr)(this)).spr_u203C_ = 0.0D;
      ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_ = 0.0D;
      com.spire.presentation.packages.sprzbs[] recoveredValue0 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2327__u2545_();
      com.spire.presentation.packages.sprzbs[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return;
         } else {
            com.spire.presentation.packages.sprzbs recoveredValue8 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sprczr recoveredValue9 = (com.spire.presentation.packages.sprczr)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprczr recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprdxr recoveredValue11 = ((com.spire.presentation.packages.sprczr)(recoveredValue9)).spr_u215A__u2543_();
            double recoveredValue12 = ((com.spire.presentation.packages.sprdxr)(recoveredValue11)).spr_u2242__u2543_();
            double recoveredValue13 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u203C_;
            int recoveredValue14 = (recoveredValue12 > recoveredValue13 ? 1 : recoveredValue12 == recoveredValue13 ? 0 : -1);
            if (recoveredValue14 <= 0) {
               com.spire.presentation.packages.spriyr recoveredValue15 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A5__u251F_();
               double recoveredValue16 = ((com.spire.presentation.packages.spriyr)(recoveredValue15)).spr_u3004__u2013_();
               double recoveredValue17 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_;
               int recoveredValue18 = (recoveredValue16 > recoveredValue17 ? 1 : recoveredValue16 == recoveredValue17 ? 0 : -1);
               if (recoveredValue18 <= 0) {
                  int recoveredValue19 = recoveredValue5 + (1);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue5 = recoveredValue20;
                  recoveredValue6 = recoveredValue21;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.spriyr recoveredValue22 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A5__u251F_();
                  double recoveredValue23 = ((com.spire.presentation.packages.spriyr)(recoveredValue22)).spr_u3004__u2013_();
                  ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_ = recoveredValue23;
                  int recoveredValue24 = recoveredValue5 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue5 = recoveredValue25;
                  recoveredValue6 = recoveredValue26;
                  continue looprecoveredValue7;
               }
            } else {
               com.spire.presentation.packages.sprdxr recoveredValue27 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u215A__u2543_();
               double recoveredValue28 = ((com.spire.presentation.packages.sprdxr)(recoveredValue27)).spr_u2242__u2543_();
               ((com.spire.presentation.packages.sprjzr)(this)).spr_u203C_ = recoveredValue28;
               com.spire.presentation.packages.spriyr recoveredValue29 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A5__u251F_();
               double recoveredValue30 = ((com.spire.presentation.packages.spriyr)(recoveredValue29)).spr_u3004__u2013_();
               double recoveredValue31 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_;
               int recoveredValue32 = (recoveredValue30 > recoveredValue31 ? 1 : recoveredValue30 == recoveredValue31 ? 0 : -1);
               if (recoveredValue32 <= 0) {
                  int recoveredValue33 = recoveredValue5 + (1);
                  int recoveredValue34 = (int)(recoveredValue33);
                  int recoveredValue35 = (int)(recoveredValue33);
                  recoveredValue5 = recoveredValue34;
                  recoveredValue6 = recoveredValue35;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.spriyr recoveredValue36 = ((com.spire.presentation.packages.sprczr)(recoveredValue10)).spr_u25A5__u251F_();
                  double recoveredValue37 = ((com.spire.presentation.packages.spriyr)(recoveredValue36)).spr_u3004__u2013_();
                  ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_ = recoveredValue37;
                  int recoveredValue38 = recoveredValue5 + (1);
                  int recoveredValue39 = (int)(recoveredValue38);
                  int recoveredValue40 = (int)(recoveredValue38);
                  recoveredValue5 = recoveredValue39;
                  recoveredValue6 = recoveredValue40;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private void spr_u25A6__u2544_(com.spire.presentation.packages.sprixr arg0) {
      com.spire.presentation.packages.sprzbs[] recoveredValue0 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2327__u2545_();
      com.spire.presentation.packages.sprzbs[] recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_ = arg0;
      com.spire.presentation.packages.sprixr recoveredValue2 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
      if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue2))) {
         double recoveredValue3 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201C_;
         double recoveredValue4 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2026_;
         double recoveredValue5 = (recoveredValue3 + recoveredValue4);
         ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue5;
         com.spire.presentation.packages.sprixr recoveredValue6 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
         com.spire.presentation.packages.spryxr recoveredValue12 = new com.spire.presentation.packages.spryxr((double)((((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_)), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprixr)((((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_))).spr_u25A8__u21A0_()))).spr_u3181_())));
         ((com.spire.presentation.packages.sprixr)(recoveredValue6)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue12));
         com.spire.presentation.packages.sprixr recoveredValue13 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
         boolean recoveredValue14 = (recoveredValue13 instanceof com.spire.presentation.packages.sprpur);
         if ((recoveredValue14 ? 1 : 0) == 0) {
            double recoveredValue15 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_;
            com.spire.presentation.packages.sprixr recoveredValue16 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdxr recoveredValue17 = ((com.spire.presentation.packages.sprixr)(recoveredValue16)).spr_u215A__u2543_();
            double recoveredValue18 = ((com.spire.presentation.packages.sprdxr)(recoveredValue17)).spr_u2018__u2544_();
            double recoveredValue19 = (recoveredValue15 + recoveredValue18);
            ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue19;
            com.spire.presentation.packages.sprzbs[] recoveredValue20 = recoveredValue1;
            int recoveredValue21 = recoveredValue20.length;
            int recoveredValue22 = recoveredValue21;
            int recoveredValue23 = 0;
            int recoveredValue24 = (int)(recoveredValue23);
            int recoveredValue25 = (int)(0);
            looprecoveredValue26: while (true) {
               if (recoveredValue25 >= recoveredValue22) {
                  this.spr_u2525__u2545_();
                  return;
               } else {
                  com.spire.presentation.packages.sprzbs recoveredValue27 = recoveredValue20[recoveredValue24];
                  com.spire.presentation.packages.sprzbs recoveredValue28 = recoveredValue27;
                  com.spire.presentation.packages.spryxr recoveredValue33 = new com.spire.presentation.packages.spryxr((double)((((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_)), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprzbs)(recoveredValue28)).spr_u25A8__u21A0_()))).spr_u3181_())));
                  ((com.spire.presentation.packages.sprzbs)(recoveredValue28)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue33));
                  double recoveredValue34 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprdxr recoveredValue35 = ((com.spire.presentation.packages.sprzbs)(recoveredValue28)).spr_u215A__u2543_();
                  int recoveredValue36 = recoveredValue24 + (1);
                  double recoveredValue37 = ((com.spire.presentation.packages.sprdxr)(recoveredValue35)).spr_u2018__u2544_();
                  double recoveredValue38 = (recoveredValue34 + recoveredValue37);
                  ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue38;
                  int recoveredValue39 = (int)(recoveredValue36);
                  int recoveredValue40 = (int)(recoveredValue36);
                  recoveredValue24 = recoveredValue39;
                  recoveredValue25 = recoveredValue40;
                  continue looprecoveredValue26;
               }
            }
         } else {
            double recoveredValue41 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue41;
            com.spire.presentation.packages.sprzbs[] recoveredValue42 = recoveredValue1;
            int recoveredValue43 = recoveredValue42.length;
            int recoveredValue44 = recoveredValue43;
            int recoveredValue45 = 0;
            int recoveredValue46 = (int)(recoveredValue45);
            int recoveredValue47 = (int)(0);
            looprecoveredValue48: while (true) {
               if (recoveredValue47 >= recoveredValue44) {
                  this.spr_u2525__u2545_();
                  return;
               } else {
                  com.spire.presentation.packages.sprzbs recoveredValue49 = recoveredValue42[recoveredValue46];
                  com.spire.presentation.packages.sprzbs recoveredValue50 = recoveredValue49;
                  com.spire.presentation.packages.spryxr recoveredValue55 = new com.spire.presentation.packages.spryxr((double)((((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_)), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprzbs)(recoveredValue50)).spr_u25A8__u21A0_()))).spr_u3181_())));
                  ((com.spire.presentation.packages.sprzbs)(recoveredValue50)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue55));
                  double recoveredValue56 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprdxr recoveredValue57 = ((com.spire.presentation.packages.sprzbs)(recoveredValue50)).spr_u215A__u2543_();
                  int recoveredValue58 = recoveredValue46 + (1);
                  double recoveredValue59 = ((com.spire.presentation.packages.sprdxr)(recoveredValue57)).spr_u2018__u2544_();
                  double recoveredValue60 = (recoveredValue56 + recoveredValue59);
                  ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue60;
                  int recoveredValue61 = (int)(recoveredValue58);
                  int recoveredValue62 = (int)(recoveredValue58);
                  recoveredValue46 = recoveredValue61;
                  recoveredValue47 = recoveredValue62;
                  continue looprecoveredValue48;
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2120__u2544_() {
      com.spire.presentation.packages.sprzbs[] recoveredValue0 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2327__u2545_();
      com.spire.presentation.packages.sprzbs[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprixr recoveredValue2 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
      if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue2))) {
         return;
      } else {
         double recoveredValue3 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201C_;
         double recoveredValue4 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2026_;
         double recoveredValue5 = (recoveredValue3 + recoveredValue4);
         ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue5;
         com.spire.presentation.packages.sprzbs[] recoveredValue6 = recoveredValue1;
         int recoveredValue7 = recoveredValue1.length;
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            if (recoveredValue11 >= recoveredValue8) {
               return;
            } else {
               com.spire.presentation.packages.sprzbs recoveredValue13 = recoveredValue6[recoveredValue10];
               com.spire.presentation.packages.sprzbs recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.spryxr recoveredValue19 = new com.spire.presentation.packages.spryxr((double)((((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_)), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprzbs)(recoveredValue14)).spr_u25A8__u21A0_()))).spr_u3181_())));
               ((com.spire.presentation.packages.sprzbs)(recoveredValue14)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue19));
               com.spire.presentation.packages.sprdxr recoveredValue20 = ((com.spire.presentation.packages.sprzbs)(recoveredValue14)).spr_u215A__u2543_();
               com.spire.presentation.packages.sprdxr recoveredValue21 = recoveredValue20;
               double recoveredValue22 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_;
               int recoveredValue23 = recoveredValue10 + (1);
               double recoveredValue24 = ((com.spire.presentation.packages.sprdxr)(recoveredValue21)).spr_u2018__u2544_();
               double recoveredValue25 = (recoveredValue22 + recoveredValue24);
               ((com.spire.presentation.packages.sprjzr)(this)).spr_u2020_ = recoveredValue25;
               int recoveredValue26 = (int)(recoveredValue23);
               int recoveredValue27 = (int)(recoveredValue23);
               recoveredValue10 = recoveredValue26;
               recoveredValue11 = recoveredValue27;
               continue looprecoveredValue12;
            }
         }
      }
   }

   private void spr_u2525__u2545_() {
      double recoveredValue0 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2031_;
      double recoveredValue1 = com.spire.presentation.packages.sprjzr.spr_u2013__u2545_();
      double recoveredValue2 = (recoveredValue0 * recoveredValue1);
      double recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprzbs[] recoveredValue4 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u2327__u2545_();
      com.spire.presentation.packages.sprzbs[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue4.length;
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue7) {
            com.spire.presentation.packages.sprixr recoveredValue12 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue12))) {
               return;
            } else {
               com.spire.presentation.packages.sprixr recoveredValue13 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_;
               com.spire.presentation.packages.spryxr recoveredValue19 = new com.spire.presentation.packages.spryxr((double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprixr)((((com.spire.presentation.packages.sprjzr)(this)).spr_u201D_))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprjzr)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.sprixr)(recoveredValue13)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue19));
               return;
            }
         } else {
            com.spire.presentation.packages.sprzbs recoveredValue20 = recoveredValue5[recoveredValue9];
            com.spire.presentation.packages.sprzbs recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.spryxr recoveredValue23;
            double recoveredValue24;
            int recoveredValue25;
            double recoveredValue26;
            com.spire.presentation.packages.spryxr recoveredValue27 = new com.spire.presentation.packages.spryxr((switch (0) { default -> {
               recoveredValue23 = ((com.spire.presentation.packages.sprzbs)(recoveredValue21)).spr_u25A8__u21A0_();
               recoveredValue24 = ((com.spire.presentation.packages.spryxr)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
               recoveredValue25 = recoveredValue9 + (1);
               recoveredValue26 = ((com.spire.presentation.packages.sprjzr)(this)).spr_u203C_;
               yield (double)(recoveredValue24);
            } }), (double)(recoveredValue26));
            ((com.spire.presentation.packages.sprzbs)(recoveredValue21)).spr_u2556__u2544_((com.spire.presentation.packages.spryxr)(recoveredValue27));
            int recoveredValue28 = (int)(recoveredValue25);
            int recoveredValue29 = (int)(recoveredValue25);
            recoveredValue9 = recoveredValue28;
            recoveredValue10 = recoveredValue29;
            continue looprecoveredValue11;
         }
      }
   }
}
