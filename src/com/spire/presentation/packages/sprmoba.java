package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprmoba extends spreoba {
   public sprsgca spr_u203C_;
   public static final String spr_u201D_ = "pieChart";
   public sprhfr spr_u2031_;

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      Iterator iterator = super.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         if (((spryoba)iterator.next()).spr_u203C_ != null) {
            return ChartType.PIE_EXPLODED;
         }
      }

      return ChartType.PIE;
   }

   @Override
   public void spr_u2510__u00B6_/* $VF was: spr┐¶ */(boolean i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprooba();
      }

      this.spr_u2020_.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pieChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      for (Iterator iterator1 = a = super.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((spryoba)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      spryoba spryoba = new spryoba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, spryoba);
      return spryoba;
   }

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) throws com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "extLst";
      super.spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprmoba)(this)).spr_u2031_ = recoveredValue2;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprsgca.spr_u2031_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
      if (recoveredValue5 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue6)).clear();
         java.lang.String recoveredValue7 = com.spire.presentation.packages.spryoba.spr_u2026_;
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue9 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue8));
         com.spire.presentation.packages.sprhfr[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = recoveredValue9.length;
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = 0;
         int recoveredValue14 = (int)(recoveredValue13);
         int recoveredValue15 = (int)(0);
         looprecoveredValue16: while (true) {
            if (recoveredValue15 >= recoveredValue12) {
               java.lang.String recoveredValue17 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18));
               if (recoveredValue19 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue21 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue21;
                  com.spire.presentation.packages.sprooba recoveredValue22 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue22)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue10[recoveredValue14];
               com.spire.presentation.packages.sprhfr recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.spryoba recoveredValue26 = new com.spire.presentation.packages.spryoba();
               com.spire.presentation.packages.spryoba recoveredValue27 = recoveredValue26;
               ((com.spire.presentation.packages.spryoba)(recoveredValue27)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue24));
               ((com.spire.presentation.packages.sprjtba)(recoveredValue26)).spr_u203C_ = this;
               int recoveredValue28 = recoveredValue14 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue29 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue30 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue29), (java.lang.Object)(recoveredValue27));
               int recoveredValue31 = (int)(recoveredValue28);
               int recoveredValue32 = (int)(recoveredValue28);
               recoveredValue14 = recoveredValue31;
               recoveredValue15 = recoveredValue32;
               continue looprecoveredValue16;
            }
         }
      } else {
         com.spire.presentation.packages.sprsgca recoveredValue34 = new com.spire.presentation.packages.sprsgca();
         ((com.spire.presentation.packages.sprmoba)(this)).spr_u203C_ = recoveredValue34;
         com.spire.presentation.packages.sprsgca recoveredValue35 = ((com.spire.presentation.packages.sprmoba)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprsgca)(recoveredValue35)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         com.spire.presentation.packages.sprwvn recoveredValue36 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue36)).clear();
         java.lang.String recoveredValue37 = com.spire.presentation.packages.spryoba.spr_u2026_;
         java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr[] recoveredValue39 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue38));
         com.spire.presentation.packages.sprhfr[] recoveredValue40 = recoveredValue39;
         int recoveredValue41 = recoveredValue39.length;
         int recoveredValue42 = recoveredValue41;
         int recoveredValue43 = 0;
         int recoveredValue44 = (int)(recoveredValue43);
         int recoveredValue45 = (int)(0);
         looprecoveredValue46: while (true) {
            if (recoveredValue45 >= recoveredValue42) {
               java.lang.String recoveredValue47 = com.spire.presentation.packages.sprooba.spr_u2031_;
               java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue49 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue47), (java.lang.String)(recoveredValue48));
               if (recoveredValue49 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprooba recoveredValue51 = new com.spire.presentation.packages.sprooba();
                  ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_ = recoveredValue51;
                  com.spire.presentation.packages.sprooba recoveredValue52 = ((com.spire.presentation.packages.spreoba)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprooba)(recoveredValue52)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue53 = recoveredValue40[recoveredValue44];
               com.spire.presentation.packages.sprhfr recoveredValue54 = recoveredValue53;
               com.spire.presentation.packages.spryoba recoveredValue56 = new com.spire.presentation.packages.spryoba();
               com.spire.presentation.packages.spryoba recoveredValue57 = recoveredValue56;
               ((com.spire.presentation.packages.spryoba)(recoveredValue57)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue54));
               ((com.spire.presentation.packages.sprjtba)(recoveredValue56)).spr_u203C_ = this;
               int recoveredValue58 = recoveredValue44 + (1);
               com.spire.presentation.packages.sprwvn recoveredValue59 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
               int recoveredValue60 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue59), (java.lang.Object)(recoveredValue57));
               int recoveredValue61 = (int)(recoveredValue58);
               int recoveredValue62 = (int)(recoveredValue58);
               recoveredValue44 = recoveredValue61;
               recoveredValue45 = recoveredValue62;
               continue looprecoveredValue46;
            }
         }
      }
   }

   @Override
   public boolean spr_u257F__u00B6_/* $VF was: spr╿¶ */() {
      return this.spr_u2020_ == null ? false : this.spr_u2020_.spr_u201D_;
   }

   @Override
   public void spr_u2120__u3020_/* $VF was: spr℠〠 */(int i) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprsgca();
      }

      this.spr_u203C_.spr_u201D_ = i;
   }

   @Override
   public int spr_u2585__u3020_/* $VF was: spr▅〠 */() {
      return this.spr_u203C_ == null ? 0 : this.spr_u203C_.spr_u201D_;
   }

   public void spr_u2103__u3020_/* $VF was: spr℃〠 */(int i, sprgpba sprgpba) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprooba();
         this.spr_u2020_.spr_u201D_ = true;
      }
   }
}
