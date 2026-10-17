package com.spire.presentation.packages;

@sprtea
public class sprqqo {
   private spryr spr_u2026_;
   private sprcx spr_u203C_;
   private sprcp spr_u201D_;
   private sprqto[] spr_u2031_;

   public void spr_u2326__u2519_(com.spire.presentation.packages.sprcp arg0, com.spire.presentation.packages.sprcx arg1) {
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      com.spire.presentation.packages.spryr recoveredValue0 = ((com.spire.presentation.packages.sprcx)(arg1)).spr_u2529__u00AC_();
      this.spr_u2026_ = recoveredValue0;
      com.spire.presentation.packages.sprcp recoveredValue1 = this.spr_u201D_;
      com.spire.presentation.packages.spryr recoveredValue2 = this.spr_u2026_;
      this.spr_u2590__u2519_((com.spire.presentation.packages.sprcp)(recoveredValue1), (com.spire.presentation.packages.spryr)(recoveredValue2));
      com.spire.presentation.packages.spryr recoveredValue3 = this.spr_u2026_;
      this.spr_u258D__u00AC_((com.spire.presentation.packages.spryr)(recoveredValue3));
      com.spire.presentation.packages.spryr recoveredValue4 = this.spr_u2026_;
      com.spire.presentation.packages.sprcp recoveredValue5 = this.spr_u201D_;
      com.spire.presentation.packages.sprxr recoveredValue6 = ((com.spire.presentation.packages.sprcp)(recoveredValue5)).spr_u2510__u00AC_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprxr)(recoveredValue6)).spr_u2556__u00AC_();
      ((com.spire.presentation.packages.spryr)(recoveredValue4)).spr_u25A7__u00AC_((int)(recoveredValue7));
      return;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
      int i2 = 4 << 4 ^ 3 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprmrn spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      sprmrn sprmrn = new sprmrn();
      sprqto[] asprqto = this.spr_u2031_;
      int i = this.spr_u2031_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprqto sprqto = asprqto[j];
         j++;
         sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprqto.spr_u215C__u00AC_/* $VF was: spr⅜¬ */());
      }

      return sprmrn;
   }

   private void spr_u258D__u00AC_(com.spire.presentation.packages.spryr arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprqto[] recoveredValue4 = ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            com.spire.presentation.packages.sprqto[] recoveredValue6 = ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_;
            com.spire.presentation.packages.sprqto recoveredValue7 = recoveredValue6[recoveredValue1];
            com.spire.presentation.packages.sprqto recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.spruq recoveredValue9 = ((com.spire.presentation.packages.sprht)(recoveredValue7)).spr_u2535__u00A9_();
            com.spire.presentation.packages.spruq recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprfw recoveredValue11 = ((com.spire.presentation.packages.spruq)(recoveredValue9)).spr_u2553__u00AC_();
            com.spire.presentation.packages.spreu recoveredValue12 = ((com.spire.presentation.packages.sprfw)(recoveredValue11)).spr_u2508__u00AC_();
            double recoveredValue13 = ((com.spire.presentation.packages.spreu)(recoveredValue12)).spr_u258C__u00AC_((com.spire.presentation.packages.spruq)(recoveredValue10));
            double recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprfw recoveredValue15 = ((com.spire.presentation.packages.spruq)(recoveredValue10)).spr_u2553__u00AC_();
            com.spire.presentation.packages.spreu recoveredValue16 = ((com.spire.presentation.packages.sprfw)(recoveredValue15)).spr_u322F__u20E0__u00AC_();
            double recoveredValue17 = ((com.spire.presentation.packages.spreu)(recoveredValue16)).spr_u258C__u00AC_((com.spire.presentation.packages.spruq)(recoveredValue10));
            double recoveredValue18 = recoveredValue17;
            if (recoveredValue1 == 0) {
               ((com.spire.presentation.packages.sprht)(recoveredValue8)).spr_u258D__u00AC_((com.spire.presentation.packages.spryr)(arg0));
               com.spire.presentation.packages.sprqto[] recoveredValue19 = ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_;
               int recoveredValue20 = recoveredValue19.length;
               int recoveredValue21 = (recoveredValue20 - 1);
               if (recoveredValue1 == recoveredValue21) {
                  int recoveredValue22 = recoveredValue1 + (1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue1 = recoveredValue23;
                  recoveredValue2 = recoveredValue24;
                  continue looprecoveredValue3;
               } else {
                  ((com.spire.presentation.packages.spryr)(arg0)).spr_u250D__u00AC_((double)(recoveredValue18));
                  int recoveredValue25 = recoveredValue1 + (1);
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(recoveredValue25);
                  recoveredValue1 = recoveredValue26;
                  recoveredValue2 = recoveredValue27;
                  continue looprecoveredValue3;
               }
            } else {
               ((com.spire.presentation.packages.spryr)(arg0)).spr_u2327__u00A9_((double)(recoveredValue14));
               ((com.spire.presentation.packages.sprht)(recoveredValue8)).spr_u258D__u00AC_((com.spire.presentation.packages.spryr)(arg0));
               com.spire.presentation.packages.sprqto[] recoveredValue28 = ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_;
               int recoveredValue29 = recoveredValue28.length;
               int recoveredValue30 = (recoveredValue29 - 1);
               if (recoveredValue1 == recoveredValue30) {
                  int recoveredValue31 = recoveredValue1 + (1);
                  int recoveredValue32 = (int)(recoveredValue31);
                  int recoveredValue33 = (int)(recoveredValue31);
                  recoveredValue1 = recoveredValue32;
                  recoveredValue2 = recoveredValue33;
                  continue looprecoveredValue3;
               } else {
                  ((com.spire.presentation.packages.spryr)(arg0)).spr_u250D__u00AC_((double)(recoveredValue18));
                  int recoveredValue34 = recoveredValue1 + (1);
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue34);
                  recoveredValue1 = recoveredValue35;
                  recoveredValue2 = recoveredValue36;
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private void spr_u2590__u2519_(com.spire.presentation.packages.sprcp arg0, com.spire.presentation.packages.spryr arg1) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprcp)(arg0)).spr_u00A7__u00A9_();
      com.spire.presentation.packages.sprwvn recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
      com.spire.presentation.packages.sprqto[] recoveredValue3 = new com.spire.presentation.packages.sprqto[recoveredValue2];
      ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_ = recoveredValue3;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).get((int)(recoveredValue5));
            com.spire.presentation.packages.spruq recoveredValue10 = (com.spire.presentation.packages.spruq)(recoveredValue9);
            com.spire.presentation.packages.spruq recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprqto recoveredValue14 = new com.spire.presentation.packages.sprqto((com.spire.presentation.packages.spruq)(recoveredValue11), (com.spire.presentation.packages.sprcx)((((com.spire.presentation.packages.sprqqo)(this)).spr_u203C_)));
            com.spire.presentation.packages.sprqto recoveredValue15 = recoveredValue14;
            double recoveredValue16 = ((com.spire.presentation.packages.spryr)(arg1)).spr_u2528__u00AC_();
            ((com.spire.presentation.packages.sprqto)(recoveredValue15)).spr_u2516__u00A9_((double)(recoveredValue16));
            com.spire.presentation.packages.sprqto[] recoveredValue17 = ((com.spire.presentation.packages.sprqqo)(this)).spr_u2031_;
            int recoveredValue18 = recoveredValue5 + (1);
            ((java.lang.Object[])(recoveredValue17))[recoveredValue5] = recoveredValue15;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue18);
            recoveredValue5 = recoveredValue19;
            recoveredValue6 = recoveredValue20;
            continue looprecoveredValue7;
         }
      }
   }
}
