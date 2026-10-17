package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartType;
import java.lang.reflect.InvocationTargetException;

public class sprobca extends spreoba {
   public static final String spr_u2031_ = "barChart";

   @Override
   public void spr_u2527__u2539_(com.spire.presentation.packages.sprhfr arg0) {
      java.lang.String recoveredValue0 = "series";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr[] recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2122__u253C_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprwvn recoveredValue3 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).clear();
      com.spire.presentation.packages.sprhfr[] recoveredValue4 = recoveredValue2;
      int recoveredValue5 = recoveredValue2.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue11 = recoveredValue4[recoveredValue8];
            com.spire.presentation.packages.sprhfr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprgdca recoveredValue14 = new com.spire.presentation.packages.sprgdca();
            com.spire.presentation.packages.sprgdca recoveredValue15 = recoveredValue14;
            ((com.spire.presentation.packages.sprjtba)(recoveredValue15)).spr_u203C_ = this;
            super.spr_u244A__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue12));
            ((com.spire.presentation.packages.sprgdca)(recoveredValue14)).spr_u233C__u3027_((com.spire.presentation.packages.sprhfr)(recoveredValue12));
            int recoveredValue16 = recoveredValue8 + (1);
            com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.spreoba)(this)).spr_u201D_;
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).add((java.lang.Object)(recoveredValue15));
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue16);
            recoveredValue8 = recoveredValue19;
            recoveredValue9 = recoveredValue20;
            continue looprecoveredValue10;
         }
      }
   }

   @Override
   public ChartType spr_u2583_/* $VF was: spr▃ */() {
      sprgdca sprgdca = (sprgdca)this.spr_u201D_.get(0);
      ChartType charttype = ChartType.SUN_BURST;
      if ("funnel".equals(sprgdca.spr_u2026_)) {
         charttype = ChartType.FUNNEL;
         return ChartType.FUNNEL;
      }

      if (sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\-M:E>X").equals(sprgdca.spr_u2026_)) {
         charttype = ChartType.TREE_MAP;
         return ChartType.TREE_MAP;
      }

      if (sprope.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u0001%\u0007&\u0014,\u0019").equals(sprgdca.spr_u2026_)) {
         charttype = ChartType.WATER_FALL;
         return ChartType.WATER_FALL;
      }

      if (sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */(",]1J*Z,\\").equals(sprgdca.spr_u2026_)) {
         charttype = ChartType.SUN_BURST;
         return ChartType.SUN_BURST;
      }

      if (sprope.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016,\u00003\u0001%\u0007%\u0011\u0003\u001a,\u0000-\u001b").equals(sprgdca.spr_u2026_)) {
         charttype = ChartType.HISTOGRAM;
         if (this.spr_u201D_.size() > 1 && ((sprgdca)this.spr_u201D_.get(1)).spr_u2026_.equals("paretoLine")) {
            charttype = ChartType.PARETO;
            return ChartType.PARETO;
         }
      } else {
         if (sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("=G'\u007f7A,C:Z").equals(sprgdca.spr_u2026_)) {
            charttype = ChartType.BOX_AND_WHISKER;
            return ChartType.BOX_AND_WHISKER;
         }

         if (sprope.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007%\u0012)\u001a.8!\u0005").equals(sprgdca.spr_u2026_)) {
            charttype = ChartType.MAP;
         }
      }

      return charttype;
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("barChart", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      super.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
   }

   @Override
   public sprjtba spr_u203C__u3027_/* $VF was: spr‼〧 */() {
      sprgdca sprgdca = new sprgdca();
      this.spr_u201D_.add(sprgdca);
      return sprgdca;
   }
}
