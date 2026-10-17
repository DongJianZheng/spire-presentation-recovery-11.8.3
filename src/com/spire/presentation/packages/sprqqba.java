package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprqqba extends spreoba {
   public sprzfca spr_u00B6_;
   public sprrzba spr_u201C_;
   public static final String spr_u2018_ = "lineChart";
   public sprhfr spr_u2020_;
   public sprpyba spr_u2026_;
   public sprevba spr_u203C_;
   public sprhpba spr_u201D_;
   public sprtsba spr_u2031_;

   @Override
   public void spr_u2510__u00B6_/* $VF was: spr┐¶ */(boolean i) {
      if (super.spr_u2020_ == null) {
         super.spr_u2020_ = new sprooba();
      }

      super.spr_u2020_.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u253D__u3020_/* $VF was: spr┽〠 */(ChartType charttype, sprgpba sprgpba) {
      this.spr_u201C_ = new sprrzba();
      this.spr_u2031_ = new sprtsba();
      if (charttype == ChartType.LINE) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2031_;
         this.spr_u2031_.spr_u2031_ = true;
         Iterator a;
         Iterator iterator5 = a = super.spr_u201D_.iterator();

         while (iterator5.hasNext()) {
            sprbwba ax = (sprbwba)a.next();
            iterator5 = a;
            ax.spr_u00AE_ = new sprxrba();
            ax.spr_u00AE_.spr_u201D_ = new sprqpba();
            ax.spr_u00AE_.spr_u201D_.spr_u201D_ = ChartMarkerType.NONE;
         }
      }

      if (charttype == ChartType.LINE_STACKED) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2026_;
         this.spr_u2031_.spr_u2031_ = true;
         Iterator iterator1;
         Iterator iterator3 = iterator1 = super.spr_u201D_.iterator();

         while (iterator3.hasNext()) {
            sprbwba sprbwbax = (sprbwba)iterator1.next();
            iterator3 = iterator1;
            sprbwbax.spr_u00AE_ = new sprxrba();
            sprbwbax.spr_u00AE_.spr_u201D_ = new sprqpba();
            sprbwbax.spr_u00AE_.spr_u201D_.spr_u201D_ = ChartMarkerType.NONE;
         }
      }

      if (charttype == ChartType.LINE_100_PERCENT_STACKED) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2018_;
         this.spr_u2031_.spr_u2031_ = true;
         Iterator iterator2;
         Iterator iterator4 = iterator2 = super.spr_u201D_.iterator();

         while (iterator4.hasNext()) {
            sprbwba sprbwba = (sprbwba)iterator2.next();
            iterator4 = iterator2;
            sprbwba.spr_u00AE_ = new sprxrba();
            sprbwba.spr_u00AE_.spr_u201D_ = new sprqpba();
            sprbwba.spr_u00AE_.spr_u201D_.spr_u201D_ = ChartMarkerType.NONE;
         }
      }

      if (charttype == ChartType.LINE_MARKERS) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2031_;
         this.spr_u2031_.spr_u2031_ = true;
      }

      if (charttype == ChartType.LINE_MARKERS_STACKED) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2026_;
         this.spr_u2031_.spr_u2031_ = true;
      }

      if (charttype == ChartType.LINE_MARKERS_100_PERCENT_STACKED) {
         this.spr_u201C_.spr_u203C_ = sprxwba.spr_u2018_;
         this.spr_u2031_.spr_u2031_ = true;
      }
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u201C_ == null) {
         return ChartType.LINE;
      }

      int i = 0;
      Iterator iterator = super.spr_u201D_.iterator();

      sprqqba sprqqba;
      while (true) {
         if (iterator.hasNext()) {
            sprbwba a;
            if ((a = (sprbwba)iterator.next()).spr_u00AE_ == null) {
               i = 1;
               sprqqba = this;
               break;
            }

            if (a.spr_u00AE_ == null) {
               continue;
            }

            if (a.spr_u00AE_.spr_u201D_ != null) {
               if (a.spr_u00AE_.spr_u201D_.spr_u201D_ == ChartMarkerType.NONE) {
                  continue;
               }

               i = 1;
               sprqqba = this;
               break;
            }

            i = 1;
            sprqqba = this;
            break;
         }

         sprqqba = this;
         break;
      }

      if (sprqqba.spr_u201C_.spr_u203C_ == sprxwba.spr_u2031_) {
         return i != 0 ? ChartType.LINE_MARKERS : ChartType.LINE;
      } else if (this.spr_u201C_.spr_u203C_ == sprxwba.spr_u2026_) {
         return i != 0 ? ChartType.LINE_MARKERS_STACKED : ChartType.LINE_STACKED;
      } else if (this.spr_u201C_.spr_u203C_ == sprxwba.spr_u2018_) {
         return i != 0 ? ChartType.LINE_MARKERS_100_PERCENT_STACKED : ChartType.LINE_100_PERCENT_STACKED;
      } else {
         return ChartType.LINE;
      }
   }

   @Override
   public boolean spr_u257F__u00B6_/* $VF was: spr╿¶ */() {
      return super.spr_u2020_ == null ? false : super.spr_u2020_.spr_u201D_;
   }

   @Override
   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) throws DocumentEditException, InstantiationException, IllegalAccessException, InvocationTargetException {
      super.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr);
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprzfca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00B6_ = new sprzfca();
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2020_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrzba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprrzba();
         this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprpyba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprpyba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprtsba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprtsba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      super.spr_u201D_.clear();
      sprhfr[] a;
      int i = (a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprbwba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprhfr sprhfrx = a[ax];
         sprbwba axx;
         sprbwba sprbwbax = axx = new sprbwba();
         axx.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         ((sprjtba)sprbwbax).spr_u203C_ = this;
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, axx);
      }

      if (this.spr_u2020_ != null) {
         String s1 = spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KBA_HYHOV\u001bPxHYDN^");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010B2N");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         sprebca.spr_u21A1__u3027_/* $VF was: spr↡〧 */(this.spr_u2020_, s, this, super.spr_u201D_);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprhpba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprhpba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprooba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         super.spr_u2020_ = new sprooba();
         super.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprevba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprevba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         Iterator iterator;
         Iterator iterator1 = iterator = super.spr_u201D_.iterator();

         while (iterator1.hasNext()) {
            sprbwba sprbwbax = (sprbwba)iterator.next();
            iterator1 = iterator;
            sprbwbax.spr_uFE34__u3020_/* $VF was: spr︴〠 */(this.spr_u203C_);
         }
      }
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("lineChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (super.spr_u2020_ != null) {
         super.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprbwba ax = (sprbwba)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }

      Iterator iterator2 = super.spr_u201D_.iterator();
      while (iterator2.hasNext()) {
         sprbwba sprbwba = (sprbwba)iterator2.next();
         String s1 = spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KBA_HYHOV\u001bPxHYDN^");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010B2N");
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         if (!sprbwba.spr_u00B6_) {
            sprebca.spr_u2584__u3020_/* $VF was: spr▄〠 */(sprbwba, sprhfr, s);
         }
      }
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprbwba sprbwba = new sprbwba();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((spreoba)this).spr_u201D_, sprbwba);
      return sprbwba;
   }
}
