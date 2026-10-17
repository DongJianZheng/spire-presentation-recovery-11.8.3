package com.spire.presentation.packages;

import java.util.Iterator;

@sprrsa
public class sprmtia implements sprww, sproq {
   public static sprssia spr_u201D_ = new sprssia();
   private sprvrx<spripia> spr_u2031_ = new sprvrx<>();

   public spripia spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      for (spripia spripia : this.spr_u2031_) {
         if (0 == sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(spripia.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())) {
            return spripia;
         }
      }

      return null;
   }

   public void spr_u2556__u2328__uFEFF__u2014_/* $VF was: spr╖⌨﻿— */(sprmtia sprmtia) {
      if (sprmtia == null) {
         throw new sprkyja(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t&\u0005\"\u0003,\u0019"));
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprmtia.iterator();

      while (iterator1.hasNext()) {
         spripia spripia = (spripia)iterator.next();
         iterator1 = iterator;
         this.spr_u00A7__u2327__uFEFF__u2014_/* $VF was: spr§⌧﻿— */(spripia);
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public spripia spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if (i >= 0 && i < this.spr_u2031_.size()) {
         return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u00A7__u2327__uFEFF__u2014_(com.spire.presentation.packages.spripia arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprvdaa.spr_u2156__u201C_((java.lang.String)((":X6\\0R"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = this.spr_u2590__u2327__uFEFF__u2014_((com.spire.presentation.packages.spripia)(arg0));
      int recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 != -1)) {
         com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.sprmtia)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).spr_u3028__u00AC_((java.lang.Object)(arg0));
         return;
      }
      com.spire.presentation.packages.sprvrx recoveredValue7 = ((com.spire.presentation.packages.sprmtia)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue7)).spr_u2500__u00AC_((int)(recoveredValue5), (java.lang.Object)(arg0));
      return;
   }

   public void spr_u25A7__u2327__uFEFF__u2014_/* $VF was: spr▧⌧﻿— */(spripia[] aspripia, int i) {
      this.spr_u2031_.spr_u2521__u00AC_/* $VF was: spr┡¬ */(aspripia, i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      if (this.spr_u2031_.size() > 0) {
         this.spr_u2031_.sort(spr_u201D_);
      }
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_, sprvz.class).copyTo(sprvvja, i);
   }

   public sprdz<spripia> spr_u232D__u2506_/* $VF was: spr⌭┆ */() {
      return this.spr_u2031_;
   }

   private int spr_u2590__u2327__uFEFF__u2014_(com.spire.presentation.packages.spripia arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spripia)(arg0)).spr_u232D__uFEFF__u2014_();
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.spripia)(arg0)).spr_u2580__u250A_();
      java.lang.String recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.spripia)(arg0)).spr_u233C__u224B_();
      java.lang.String recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.sprmtia)(this)).spr_u2031_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).size();
      int recoveredValue8 = (recoveredValue7 - 1);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(recoveredValue8);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 < 0) {
            return (int)(-1);
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue13 = ((com.spire.presentation.packages.sprmtia)(this)).spr_u2031_;
            java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(recoveredValue13)).spr_u232C__u00A9_((int)(recoveredValue10));
            com.spire.presentation.packages.spripia recoveredValue15 = (com.spire.presentation.packages.spripia)(recoveredValue14);
            com.spire.presentation.packages.spripia recoveredValue16 = recoveredValue15;
            int recoveredValue17 = ((com.spire.presentation.packages.spripia)(recoveredValue15)).spr_u201D_();
            int recoveredValue18 = ((com.spire.presentation.packages.spripia)(arg0)).spr_u201D_();
            if (recoveredValue17 == recoveredValue18) {
               java.lang.String recoveredValue19 = ((com.spire.presentation.packages.spripia)(recoveredValue16)).spr_u2580__u250A_();
               com.spire.presentation.packages.sprvfja recoveredValue20 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
               int recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue19), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvfja)(recoveredValue20));
               if (0 == recoveredValue21) {
                  java.lang.String recoveredValue22 = ((com.spire.presentation.packages.spripia)(recoveredValue16)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprvfja recoveredValue23 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                  int recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue22), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvfja)(recoveredValue23));
                  if (0 == recoveredValue24) {
                     java.lang.String recoveredValue25 = ((com.spire.presentation.packages.spripia)(recoveredValue16)).spr_u233C__u224B_();
                     com.spire.presentation.packages.sprvfja recoveredValue26 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     int recoveredValue27 = com.spire.presentation.packages.sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue25), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvfja)(recoveredValue26));
                     if (0 == recoveredValue27) {
                        return (int)(recoveredValue10);
                     } else {
                        int recoveredValue28 = recoveredValue10 + (-1);
                        int recoveredValue29 = (int)(recoveredValue28);
                        int recoveredValue30 = (int)(recoveredValue28);
                        recoveredValue10 = recoveredValue29;
                        recoveredValue11 = recoveredValue30;
                        continue looprecoveredValue12;
                     }
                  } else {
                     int recoveredValue31 = recoveredValue10 + (-1);
                     int recoveredValue32 = (int)(recoveredValue31);
                     int recoveredValue33 = (int)(recoveredValue31);
                     recoveredValue10 = recoveredValue32;
                     recoveredValue11 = recoveredValue33;
                     continue looprecoveredValue12;
                  }
               } else {
                  int recoveredValue34 = recoveredValue10 + (-1);
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue34);
                  recoveredValue10 = recoveredValue35;
                  recoveredValue11 = recoveredValue36;
                  continue looprecoveredValue12;
               }
            } else {
               int recoveredValue37 = recoveredValue10 + (-1);
               int recoveredValue38 = (int)(recoveredValue37);
               int recoveredValue39 = (int)(recoveredValue37);
               recoveredValue10 = recoveredValue38;
               recoveredValue11 = recoveredValue39;
               continue looprecoveredValue12;
            }
         }
      }
   }
}
