package com.spire.presentation.packages;

import java.util.Comparator;

public class spricha implements Comparator {
   public sprwvn spr_u2031_ = new sprwvn();

   @Override
   public int compare(Object object, Object object1) {
      sprsyga sprsygax = (sprsyga)object;
      sprsyga sprsygax__local11_15 = (sprsyga)object1;

      int i;
      for (int k = i = 0; k < this.spr_u2031_.size(); k = ++i) {
         int j;
         if ((j = ((sprqvga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u25A1__u2030__uFEFF__u2014_/* $VF was: spr□‰﻿— */(sprsygax__local11_15.spr_u201D_[i], sprsygax__local11_15.spr_u201D_[i])) != 0) {
            return j;
         }
      }

      switch (sprsygax__local11_15.spr_u2031_.spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(sprsygax__local11_15.spr_u2031_)) {
         case 1:

            return 1;
         case 2:
            return 0;
         default:
            return -1;
      }
   }

   public void spr_u2541__u21A0__uFEFF__u2014_/* $VF was: spr╁↠﻿— */(Object object, Comparator comparator) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprqvga(object, comparator));
   }

   public void spr_u2502__u21A1__uFEFF__u2014_/* $VF was: spr│↡﻿— */(Object object, int i, int j, String s, int k) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprqvga(object, i, j, s, k));
   }

   public void spr_u250E__u21A1__uFEFF__u2014_/* $VF was: spr┎↡﻿— */(sprqvga[] asprqvga) {
      this.spr_u2031_.clear();
      this.spr_u2031_.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprqvga));
   }

   public sprnaha spr_u203C__u21A0__uFEFF__u2014_/* $VF was: spr‼↠﻿— */(sprwvn sprwvn, sprdsa sprdsa) {
      sprwvn.sort(this);
      sprzzga[] asprzzga1 = new sprzzga[sprwvn.size()];
      boolean flag = true;
      sprzzga[] asprzzga = asprzzga1;

      int i;
      for (int j = i = 0; j < sprwvn.size(); j = i) {
         sprsyga sprsyga = (sprsyga)sprwvn.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         asprzzga[i++] = sprsyga.spr_u2031_;
      }

      return new sprmjha(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprzzga), sprdsa);
   }

   public com.spire.presentation.packages.sprnaha spr_u258C__u21A1__uFEFF__u2014_(com.spire.presentation.packages.sprnaha arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u2579__u21A1__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprdsa recoveredValue1 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      com.spire.presentation.packages.sprnaha recoveredValue2 = ((com.spire.presentation.packages.spricha)(this)).spr_u203C__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue0), (com.spire.presentation.packages.sprdsa)(recoveredValue1));
      return (com.spire.presentation.packages.sprnaha)(recoveredValue2);
   }

   private com.spire.presentation.packages.sprwvn spr_u2579__u21A1__uFEFF__u2014_(com.spire.presentation.packages.sprnaha arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = ((com.spire.presentation.packages.spricha)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprnaha recoveredValue6 = (com.spire.presentation.packages.sprnaha)(arg0);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprnaha)(recoveredValue6)).spr_u258A__u00AC_();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprsyga recoveredValue10 = new com.spire.presentation.packages.sprsyga();
            com.spire.presentation.packages.sprsyga recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprzzga recoveredValue12 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2102__u2511_();
            com.spire.presentation.packages.sprzzga recoveredValue13 = ((com.spire.presentation.packages.sprzzga)(recoveredValue12)).spr_u322E__u20DE__u2013_();
            ((com.spire.presentation.packages.sprsyga)(recoveredValue11)).spr_u2031_ = recoveredValue13;
            java.lang.Object[] recoveredValue14 = new java.lang.Object[recoveredValue5];
            ((com.spire.presentation.packages.sprsyga)(recoveredValue11)).spr_u201D_ = recoveredValue14;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               com.spire.presentation.packages.sprwvn recoveredValue19 = ((com.spire.presentation.packages.spricha)(this)).spr_u2031_;
               int recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(recoveredValue19)).size();
               if (recoveredValue17 >= recoveredValue20) {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue11));
                  com.spire.presentation.packages.sprnaha recoveredValue22 = (com.spire.presentation.packages.sprnaha)(arg0);
                  recoveredValue6 = recoveredValue22;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue23 = ((com.spire.presentation.packages.spricha)(this)).spr_u2031_;
                  java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.sprwvn)(recoveredValue23)).spr_u232C__u00A9_((int)(recoveredValue16));
                  com.spire.presentation.packages.sprqvga recoveredValue25 = (com.spire.presentation.packages.sprqvga)(recoveredValue24);
                  com.spire.presentation.packages.sprqvga recoveredValue26 = recoveredValue25;
                  java.lang.Object[] recoveredValue27 = ((com.spire.presentation.packages.sprsyga)(recoveredValue11)).spr_u201D_;
                  java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprqvga)(recoveredValue26)).spr_u251D__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg0));
                  int recoveredValue29 = recoveredValue16 + (1);
                  ((java.lang.Object[])(recoveredValue27))[recoveredValue16] = recoveredValue28;
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue16 = recoveredValue30;
                  recoveredValue17 = recoveredValue31;
                  continue looprecoveredValue18;
               }
            }
         }
      }
   }
}
