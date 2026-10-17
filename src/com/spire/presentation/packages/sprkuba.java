package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprkuba extends spreoba {
   public sprhfr spr_u201D_;
   public static final String spr_u2031_ = "pie3DChart";

   @Override
   public void spr_u2510__u00B6_/* $VF was: spr┐¶ */(boolean i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprooba();
      }

      this.spr_u2020_.spr_u201D_ = (boolean)i;
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      spryoba spryoba = new spryoba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, spryoba);
      return spryoba;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pie3DChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((spryoba)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      if (charttype == ChartType.PIE_3_D_EXPLODED) {
         Iterator a;
         Iterator iterator1 = a = this.spr_u201D_.iterator();

         while (iterator1.hasNext()) {
            spryoba ax = (spryoba)a.next();
            iterator1 = a;
            ax.spr_u203C_ = new sprxdca();
            ax.spr_u203C_.spr_u2031_ = 25;
         }
      }

      this.spr_u2020_ = new sprooba();
      this.spr_u2020_.spr_u201D_ = true;
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "extLst";
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprkuba)(this)).spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprwvn recoveredValue3 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).clear();
      java.lang.String recoveredValue4 = com.spire.presentation.packages.spryoba.spr_u2026_;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr[] recoveredValue6 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue5));
      com.spire.presentation.packages.sprhfr[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue6.length;
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 >= recoveredValue9) {
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprooba.spr_u2031_;
            java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue16 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15));
            if (recoveredValue16 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprooba recoveredValue18 = new com.spire.presentation.packages.sprooba();
               ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue18;
               com.spire.presentation.packages.sprooba recoveredValue19 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprooba)(recoveredValue19)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
               return;
            }
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue20 = recoveredValue7[recoveredValue11];
            com.spire.presentation.packages.sprhfr recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.spryoba recoveredValue23 = new com.spire.presentation.packages.spryoba();
            com.spire.presentation.packages.spryoba recoveredValue24 = recoveredValue23;
            ((com.spire.presentation.packages.spryoba)(recoveredValue24)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue21));
            ((com.spire.presentation.packages.sprjtba)(recoveredValue23)).spr_u203C_ = this;
            int recoveredValue25 = recoveredValue11 + (1);
            com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            int recoveredValue27 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue26), (java.lang.Object)(recoveredValue24));
            int recoveredValue28 = (int)(recoveredValue25);
            int recoveredValue29 = (int)(recoveredValue25);
            recoveredValue11 = recoveredValue28;
            recoveredValue12 = recoveredValue29;
            continue looprecoveredValue13;
         }
      }
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         if (((spryoba)iterator.next()).spr_u203C_ != null) {
            return ChartType.PIE_3_D_EXPLODED;
         }
      }

      return ChartType.PIE_3_D;
   }

   @Override
   public boolean spr_u258D__u3020_/* $VF was: spr▍〠 */() {
      return true;
   }

   @Override
   public boolean spr_u257F__u00B6_/* $VF was: spr╿¶ */() {
      return this.spr_u2020_ == null ? false : this.spr_u2020_.spr_u201D_;
   }
}
