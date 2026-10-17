package com.spire.presentation.packages;

import com.spire.presentation.ShapeType;
import java.util.Iterator;

public class sprvpr extends spryqr {
   private sprvar spr_u2031_;

   public sprvpr(sprvar sprvar) {
      this.spr_u2031_ = sprvar;
   }

   public java.lang.Iterable spr_u2555__u253C_() {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         com.spire.presentation.packages.sprvar recoveredValue7 = ((com.spire.presentation.packages.sprvpr)(this)).spr_u2031_;
         com.spire.presentation.packages.sprpjr recoveredValue8 = ((com.spire.presentation.packages.sprbgr)(recoveredValue7)).spr_u203C_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprpjr)(recoveredValue8)).spr_u2593__u00AC_();
         if (recoveredValue5 >= recoveredValue9) {
            return (java.lang.Iterable)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprvar recoveredValue10 = ((com.spire.presentation.packages.sprvpr)(this)).spr_u2031_;
            com.spire.presentation.packages.sprpjr recoveredValue11 = ((com.spire.presentation.packages.sprbgr)(recoveredValue10)).spr_u203C_;
            com.spire.presentation.packages.sprbgr recoveredValue12 = ((com.spire.presentation.packages.sprpjr)(recoveredValue11)).spr_u2534_((int)(recoveredValue4));
            boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.sprpwq);
            if ((recoveredValue13 ? 1 : 0) == 0) {
               return (java.lang.Iterable)(recoveredValue2);
            } else {
               com.spire.presentation.packages.sprvar recoveredValue14 = ((com.spire.presentation.packages.sprvpr)(this)).spr_u2031_;
               com.spire.presentation.packages.sprpjr recoveredValue15 = ((com.spire.presentation.packages.sprbgr)(recoveredValue14)).spr_u203C_;
               com.spire.presentation.packages.sprbgr recoveredValue16 = ((com.spire.presentation.packages.sprpjr)(recoveredValue15)).spr_u2534_((int)(recoveredValue4));
               com.spire.presentation.packages.sprpwq recoveredValue17 = (com.spire.presentation.packages.sprpwq)((java.lang.Object)(recoveredValue16));
               java.util.Iterator recoveredValue18 = ((java.lang.Iterable)(recoveredValue17)).iterator();
               java.util.Iterator recoveredValue19 = recoveredValue18;
               java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue18);
               looprecoveredValue21: while (true) {
                  boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue20)).hasNext();
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     int recoveredValue23 = recoveredValue4 + (1);
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue23);
                     recoveredValue4 = recoveredValue24;
                     recoveredValue5 = recoveredValue25;
                     continue looprecoveredValue6;
                  } else {
                     java.lang.Object recoveredValue26 = ((java.util.Iterator)(recoveredValue19)).next();
                     com.spire.presentation.packages.sprmcr recoveredValue27 = (com.spire.presentation.packages.sprmcr)((java.lang.Object)(recoveredValue26));
                     com.spire.presentation.packages.sprmcr recoveredValue28 = recoveredValue27;
                     boolean recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue28));
                     java.util.Iterator recoveredValue30 = (java.util.Iterator)(recoveredValue19);
                     recoveredValue20 = recoveredValue30;
                     continue looprecoveredValue21;
                  }
               }
            }
         }
      }
   }

   public ShapeType spr_u201D__u253C_/* $VF was: spr”┼ */() {
      return this.spr_u2031_.spr_u203C_;
   }

   public boolean spr_u253F__u2516_/* $VF was: spr┿┖ */() {
      return this.spr_u2031_.spr_u2018_;
   }

   public boolean spr_u2589__u253C_/* $VF was: spr▉┼ */() {
      return this.spr_u2031_.spr_u00B6_;
   }

   public int spr_u2502__u253C_/* $VF was: spr│┼ */() {
      return this.spr_u2031_.spr_u00A9_;
   }

   public float spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u2031_.spr_u2026_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "";
   }
}
