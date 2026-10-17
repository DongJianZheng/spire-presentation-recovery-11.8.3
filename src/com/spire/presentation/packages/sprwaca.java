package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.QuartileCalculation;
import com.spire.presentation.charts.TreeMapLabelOption;
import java.lang.reflect.InvocationTargetException;

public class sprwaca {
   public sprwvn spr_u201C_;
   public sprjdca spr_u2018_;
   public static final char[] spr_u2020_;
   public sprdzba spr_u2026_;
   public TreeMapLabelOption spr_u203C_ = TreeMapLabelOption.overlapping;
   public sprpcca spr_u201D_;
   private boolean spr_u2031_ = true;

   public boolean spr_u2508__u2109_/* $VF was: spr┈℉ */() {
      return this.spr_u2018_.spr_u2508__u2109_/* $VF was: spr┈℉ */();
   }

   public void spr_u215D__u3020_/* $VF was: spr⅝〠 */(boolean i) {
      this.spr_u2018_.spr_u215D__u3020_/* $VF was: spr⅝〠 */((boolean)i);
   }

   public sprpcca spr_u2023__u3027_/* $VF was: spr‣〧 */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprpcca();
      }

      return this.spr_u201D_;
   }

   public boolean spr_u2524__u2109_/* $VF was: spr┤℉ */() {
      return this.spr_u2018_.spr_u2524__u2109_/* $VF was: spr┤℉ */();
   }

   public double spr_u21A0__u3027_/* $VF was: spr↠〧 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u21A0__u3027_/* $VF was: spr↠〧 */();
   }

   public boolean spr_u2122__u3004_/* $VF was: spr™〄 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2122__u3004_/* $VF was: spr™〄 */();
   }

   public static String spr_u2243__u3020_/* $VF was: spr≃〠 */(String s) {
      int a;
      for (int j = a = 0; j < spr_u2020_.length; j = a) {
         String s1 = String.valueOf(spr_u2020_[a]);
         a++;
         s = s.replaceAll(s1, "");
      }

      return s;
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("layoutPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("parentLabelLayout", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null
         && sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("val") != null) {
         this.spr_u203C_ = TreeMapLabelOption.valueOf(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("val"));
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("visibility", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("connectorLines") != null) {
            this.spr_u233A__u3020_/* $VF was: spr⌺〠 */(spr_u250E__u3020_/* $VF was: spr┎〠 */(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("connectorLines")));
         }

         if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("meanLine") != null) {
            this.spr_u2517__u3027_/* $VF was: spr┗〧 */(spr_u250E__u3020_/* $VF was: spr┎〠 */(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("meanLine")));
         }

         if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("meanMarker") != null) {
            this.spr_u215D__u3020_/* $VF was: spr⅝〠 */(spr_u250E__u3020_/* $VF was: spr┎〠 */(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("meanMarker")));
         }

         if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("outliers") != null) {
            this.spr_u2530__u3020_/* $VF was: spr┰〠 */(spr_u250E__u3020_/* $VF was: spr┎〠 */(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("outliers")));
         }

         if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("nonoutliers") != null) {
            this.spr_u222F__u3027_/* $VF was: spr∯〧 */(spr_u250E__u3020_/* $VF was: spr┎〠 */(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("nonoutliers")));
         }
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("aggregation", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2525__u3020_/* $VF was: spr┥〠 */(true);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("binning", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_u2533__u3020_/* $VF was: spr┳〠 */(sprhfrx, this);
      }

      sprhfr sprhfrxx;
      label67: {
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("statistics", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null
            && sprhfrx.spr_u3027__u2122_/* $VF was: spr〧™ */("quartileMethod")) {
            if (sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("quartileMethod").equals("inclusive")) {
               sprhfrxx = sprhfr;
               this.spr_u224C__u3020_/* $VF was: spr≌〠 */(QuartileCalculation.InclusiveMedian);
               break label67;
            }

            this.spr_u224C__u3020_/* $VF was: spr≌〠 */(QuartileCalculation.ExclusiveMedian);
         }

         sprhfrxx = sprhfr;
      }

      if ((sprhfrx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("subtotals", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr[] asprhfr = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("idx", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());

         int ax;
         for (int j = ax = 0; j < asprhfr.length; j = ++ax) {
            if (asprhfr[ax].spr_u3027__u2122_/* $VF was: spr〧™ */("val")) {
               this.spr_u201C_.add(Integer.parseInt(asprhfr[ax].spr_u251B__u253B_/* $VF was: spr┛┻ */("val")));
            }
         }
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdzba.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprdzba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public boolean spr_u2503__u3020_/* $VF was: spr┃〠 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2503__u3020_/* $VF was: spr┃〠 */();
   }

   public void spr_u253E__u3020_/* $VF was: spr┾〠 */(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u253E__u3020_/* $VF was: spr┾〠 */(d0);
   }

   static {
      char[] achar = new char[4];
      boolean flag = true;
      achar[0] = ' ';
      achar[1] = '\t';
      achar[2] = '\n';
      achar[3] = '\r';
      spr_u2020_ = achar;
   }

   public void spr_u2530__u3020_/* $VF was: spr┰〠 */(boolean i) {
      this.spr_u2018_.spr_u2530__u3020_/* $VF was: spr┰〠 */((boolean)i);
   }

   public void spr_u250C__u3027_/* $VF was: spr┌〧 */(int i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u250C__u3027_/* $VF was: spr┌〧 */(i);
   }

   public boolean spr_u2585__u2103_/* $VF was: spr▅℃ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2522__u3020_/* $VF was: spr┢〠 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2522__u3020_/* $VF was: spr┢〠 */();
   }

   public double spr_u2589__u3020_/* $VF was: spr▉〠 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2589__u3020_/* $VF was: spr▉〠 */();
   }

   public void spr_u222F__u3020_/* $VF was: spr∯〠 */(boolean i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u222F__u3020_/* $VF was: spr∯〠 */((boolean)i);
   }

   public int spr_u258A__u3020_/* $VF was: spr▊〠 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u258A__u3020_/* $VF was: spr▊〠 */();
   }

   public void spr_u250D__u3027_/* $VF was: spr┍〧 */(sprpcca sprpcca) {
      this.spr_u201D_ = sprpcca;
   }

   public static Double spr_u2120__u2530_/* $VF was: spr℠┰ */(String s) {
      s = spr_u2243__u3020_/* $VF was: spr≃〠 */(s);
      if (spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003\u0015\f").equals(s)) {
         return Double.NEGATIVE_INFINITY;
      }

      if (sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("B;M").equals(s)) {
         return Double.POSITIVE_INFINITY;
      }

      double a;
      return (a = Double.parseDouble(s)) == 0.0 && s.charAt(0) == '-' ? -0.0 : a;
   }

   public QuartileCalculation spr_u2547__u3020_/* $VF was: spr╇〠 */() {
      return this.spr_u2018_.spr_u2547__u3020_/* $VF was: spr╇〠 */();
   }

   public sprwaca() {
      this.spr_u2018_ = new sprjdca();
      this.spr_u201C_ = new sprwvn();
   }

   public boolean spr_u2527__u2103_/* $VF was: spr┧℃ */() {
      return this.spr_u2018_.spr_u2527__u2103_/* $VF was: spr┧℃ */();
   }

   public void spr_u224C__u3020_/* $VF was: spr≌〠 */(QuartileCalculation quartilecalculation) {
      this.spr_u2018_.spr_u224C__u3020_/* $VF was: spr≌〠 */(quartilecalculation);
   }

   public boolean spr_u2545__u2109_/* $VF was: spr╅℉ */() {
      return this.spr_u2018_.spr_u2545__u2109_/* $VF was: spr╅℉ */();
   }

   public void spr_u233A__u3020_/* $VF was: spr⌺〠 */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u253B__u3020_/* $VF was: spr┻〠 */(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u253B__u3020_/* $VF was: spr┻〠 */(d0);
   }

   public void spr_u2440__u3027_/* $VF was: spr⑀〧 */(sprhfr sprhfr, spreoba spreoba) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("layoutPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      ChartType a;
      int i = (a = spreoba.spr_u2583_/* $VF was: spr▃ */()) != ChartType.HISTOGRAM && a != ChartType.PARETO ? 0 : 1;
      if (a == ChartType.TREE_MAP) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("parentLabelLayout", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
            .spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", this.spr_u203C_.toString().toLowerCase());
      }

      int j;
      label92: {
         if (a == ChartType.BOX_AND_WHISKER || a == ChartType.WATER_FALL) {
            sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("visibility", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            if (a == ChartType.WATER_FALL) {
               sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("connectorLines", this.spr_u2585__u2103_/* $VF was: spr▅℃ */() ? "1" : "0");
               j = i;
               break label92;
            }

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("meanLine", this.spr_u2524__u2109_/* $VF was: spr┤℉ */() ? "1" : "0");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("meanMarker", this.spr_u2508__u2109_/* $VF was: spr┈℉ */() ? "1" : "0");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("outliers", this.spr_u2545__u2109_/* $VF was: spr╅℉ */() ? "1" : "0");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("nonoutliers", this.spr_u2527__u2103_/* $VF was: spr┧℃ */() ? "1" : "0");
         }

         j = i;
      }

      if (j != 0) {
         this.spr_u2523__u3020_/* $VF was: spr┣〠 */(sprhfr);
      }

      if (a == ChartType.BOX_AND_WHISKER) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("statistics", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
            .spr_uFE3C__u253B_/* $VF was: spr︼┻ */("quartileMethod", this.spr_u2547__u3020_/* $VF was: spr╇〠 */() == QuartileCalculation.InclusiveMedian ? "inclusive" : "exclusive");
      }

      if (a == ChartType.WATER_FALL) {
         this.spr_u2500__u3027_/* $VF was: spr─〧 */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }
   }

   public void spr_u2517__u3027_/* $VF was: spr┗〧 */(boolean i) {
      this.spr_u2018_.spr_u2517__u3027_/* $VF was: spr┗〧 */((boolean)i);
   }

   public void spr_uFE3C__u3027_/* $VF was: spr︼〧 */(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_uFE3C__u3027_/* $VF was: spr︼〧 */(d0);
   }

   public void spr_u222F__u3027_/* $VF was: spr∯〧 */(boolean i) {
      this.spr_u2018_.spr_u222F__u3027_/* $VF was: spr∯〧 */((boolean)i);
   }

   public double spr_u2502__u3027_/* $VF was: spr│〧 */() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2502__u3027_/* $VF was: spr│〧 */();
   }

   public void spr_u322D__u20DF__u3020_/* $VF was: spr㈭⃟〠 */(boolean i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u322D__u20DF__u3020_/* $VF was: spr㈭⃟〠 */((boolean)i);
   }

   public static Boolean spr_u250E__u3020_/* $VF was: spr┎〠 */(String s) {
      if ((s = spr_u2243__u3020_/* $VF was: spr≃〠 */(s)).equals("1") || s.equals("true")) {
         return true;
      } else {
         return !s.equals("0") && !s.equals("false") ? true : false;
      }
   }

   public void spr_u2525__u3020_/* $VF was: spr┥〠 */(boolean i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2525__u3020_/* $VF was: spr┥〠 */((boolean)i);
   }

   private void spr_u2500__u3027_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprwaca)(this)).spr_u201C_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).spr_u2500__u222B_();
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprwaca)(this)).spr_u201C_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
      if (recoveredValue2 <= 0) {
         return;
      } else {
         java.lang.String recoveredValue3 = "subtotals";
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         com.spire.presentation.packages.sprhfr recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.packages.sprwaca)(this)).spr_u201C_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
            if (recoveredValue9 >= recoveredValue12) {
               return;
            } else {
               java.lang.String recoveredValue13 = "idx";
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprhfr)(recoveredValue6)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprhfr recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(recoveredValue6)).spr_u25A1__u253B_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
               java.lang.String recoveredValue16 = "val";
               com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.sprwaca)(this)).spr_u201C_;
               int recoveredValue18 = recoveredValue8 + (1);
               java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).get((int)(recoveredValue8));
               java.lang.String recoveredValue20 = ((java.lang.Object)(recoveredValue19)).toString();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue15)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue16), (java.lang.String)(recoveredValue20));
               int recoveredValue21 = (int)(recoveredValue18);
               int recoveredValue22 = (int)(recoveredValue18);
               recoveredValue8 = recoveredValue21;
               recoveredValue9 = recoveredValue22;
               continue looprecoveredValue10;
            }
         }
      }
   }

   private void spr_u2523__u3020_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.sprpcca recoveredValue0 = ((com.spire.presentation.packages.sprwaca)(this)).spr_u2023__u3027_();
      com.spire.presentation.packages.sprpcca recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprpcca)(recoveredValue0)).spr_u2122__u3004_();
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue3 = "aggregation";
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         return;
      }
      java.lang.String recoveredValue6 = "binning";
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue7));
      com.spire.presentation.packages.sprhfr recoveredValue9 = recoveredValue8;
      java.lang.String recoveredValue10 = "intervalClosed";
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2522__u3020_();
      if ((recoveredValue11 ? 1 : 0) == 0) {
         java.lang.String recoveredValue12 = "r";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue12));
         byte recoveredValue13 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
         int recoveredValue14 = (recoveredValue13 & 32);
         if (recoveredValue14 != 32) {
            byte recoveredValue15 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
            int recoveredValue16 = (recoveredValue15 & 16);
            if (recoveredValue16 != 16) {
               boolean recoveredValue17 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
               if ((recoveredValue17 ? 1 : 0) != 0) {
                  return;
               } else {
                  byte recoveredValue18 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                  int recoveredValue19 = (recoveredValue18 & 8);
                  if (!(recoveredValue19 != 8)) {
                     java.lang.String recoveredValue20 = "binCount";
                     java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21));
                     com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue22;
                     java.lang.String recoveredValue24 = "val";
                     int recoveredValue25 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                     java.lang.String recoveredValue26 = java.lang.String.valueOf((int)(recoveredValue25));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue22)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue26));
                     return;
                  }
                  byte recoveredValue27 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                  int recoveredValue28 = (recoveredValue27 & 4);
                  if (recoveredValue28 != 4) {
                     return;
                  } else {
                     java.lang.String recoveredValue29 = "binSize";
                     java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue31 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue30));
                     com.spire.presentation.packages.sprhfr recoveredValue32 = recoveredValue31;
                     java.lang.String recoveredValue33 = "val";
                     double recoveredValue34 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                     java.lang.String recoveredValue35 = java.lang.Double.toString((double)(recoveredValue34));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue31)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue35));
                     return;
                  }
               }
            } else {
               boolean recoveredValue36 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
               if ((recoveredValue36 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue37 = "overflow";
                  double recoveredValue38 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                  java.lang.String recoveredValue39 = java.lang.Double.toString((double)(recoveredValue38));
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue39));
                  boolean recoveredValue40 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue40 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue41 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue42 = (recoveredValue41 & 8);
                     if (!(recoveredValue42 != 8)) {
                        java.lang.String recoveredValue43 = "binCount";
                        java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue45 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue43), (java.lang.String)(recoveredValue44));
                        com.spire.presentation.packages.sprhfr recoveredValue46 = recoveredValue45;
                        java.lang.String recoveredValue47 = "val";
                        int recoveredValue48 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue49 = java.lang.String.valueOf((int)(recoveredValue48));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue45)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue47), (java.lang.String)(recoveredValue49));
                        return;
                     }
                     byte recoveredValue50 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue51 = (recoveredValue50 & 4);
                     if (recoveredValue51 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue52 = "binSize";
                        java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue54 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue53));
                        com.spire.presentation.packages.sprhfr recoveredValue55 = recoveredValue54;
                        java.lang.String recoveredValue56 = "val";
                        double recoveredValue57 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue58 = java.lang.Double.toString((double)(recoveredValue57));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue54)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue58));
                        return;
                     }
                  }
               } else {
                  java.lang.String recoveredValue59 = "overflow";
                  java.lang.String recoveredValue60 = "auto";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue59), (java.lang.String)(recoveredValue60));
                  boolean recoveredValue61 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue61 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue62 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue63 = (recoveredValue62 & 8);
                     if (!(recoveredValue63 != 8)) {
                        java.lang.String recoveredValue64 = "binCount";
                        java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue65));
                        com.spire.presentation.packages.sprhfr recoveredValue67 = recoveredValue66;
                        java.lang.String recoveredValue68 = "val";
                        int recoveredValue69 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue70 = java.lang.String.valueOf((int)(recoveredValue69));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue66)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue70));
                        return;
                     }
                     byte recoveredValue71 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue72 = (recoveredValue71 & 4);
                     if (recoveredValue72 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue73 = "binSize";
                        java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue75 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue73), (java.lang.String)(recoveredValue74));
                        com.spire.presentation.packages.sprhfr recoveredValue76 = recoveredValue75;
                        java.lang.String recoveredValue77 = "val";
                        double recoveredValue78 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue79 = java.lang.Double.toString((double)(recoveredValue78));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue75)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue77), (java.lang.String)(recoveredValue79));
                        return;
                     }
                  }
               }
            }
         } else {
            boolean recoveredValue80 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u222B__u3020_();
            if ((recoveredValue80 ? 1 : 0) != 0) {
               java.lang.String recoveredValue81 = "underflow";
               double recoveredValue82 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2589__u3020_();
               java.lang.String recoveredValue83 = java.lang.Double.toString((double)(recoveredValue82));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue83));
               byte recoveredValue84 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
               int recoveredValue85 = (recoveredValue84 & 16);
               if (recoveredValue85 != 16) {
                  boolean recoveredValue86 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue86 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue87 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue88 = (recoveredValue87 & 8);
                     if (!(recoveredValue88 != 8)) {
                        java.lang.String recoveredValue89 = "binCount";
                        java.lang.String recoveredValue90 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue91 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue89), (java.lang.String)(recoveredValue90));
                        com.spire.presentation.packages.sprhfr recoveredValue92 = recoveredValue91;
                        java.lang.String recoveredValue93 = "val";
                        int recoveredValue94 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue95 = java.lang.String.valueOf((int)(recoveredValue94));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue91)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue93), (java.lang.String)(recoveredValue95));
                        return;
                     }
                     byte recoveredValue96 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue97 = (recoveredValue96 & 4);
                     if (recoveredValue97 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue98 = "binSize";
                        java.lang.String recoveredValue99 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue100 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue98), (java.lang.String)(recoveredValue99));
                        com.spire.presentation.packages.sprhfr recoveredValue101 = recoveredValue100;
                        java.lang.String recoveredValue102 = "val";
                        double recoveredValue103 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue104 = java.lang.Double.toString((double)(recoveredValue103));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue100)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue102), (java.lang.String)(recoveredValue104));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue105 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
                  if ((recoveredValue105 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue106 = "overflow";
                     double recoveredValue107 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                     java.lang.String recoveredValue108 = java.lang.Double.toString((double)(recoveredValue107));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue108));
                     boolean recoveredValue109 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue109 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue110 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue111 = (recoveredValue110 & 8);
                        if (!(recoveredValue111 != 8)) {
                           java.lang.String recoveredValue112 = "binCount";
                           java.lang.String recoveredValue113 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue114 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue112), (java.lang.String)(recoveredValue113));
                           com.spire.presentation.packages.sprhfr recoveredValue115 = recoveredValue114;
                           java.lang.String recoveredValue116 = "val";
                           int recoveredValue117 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue118 = java.lang.String.valueOf((int)(recoveredValue117));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue114)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue116), (java.lang.String)(recoveredValue118));
                           return;
                        }
                        byte recoveredValue119 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue120 = (recoveredValue119 & 4);
                        if (recoveredValue120 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue121 = "binSize";
                           java.lang.String recoveredValue122 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue123 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue121), (java.lang.String)(recoveredValue122));
                           com.spire.presentation.packages.sprhfr recoveredValue124 = recoveredValue123;
                           java.lang.String recoveredValue125 = "val";
                           double recoveredValue126 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue127 = java.lang.Double.toString((double)(recoveredValue126));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue123)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue125), (java.lang.String)(recoveredValue127));
                           return;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue128 = "overflow";
                     java.lang.String recoveredValue129 = "auto";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue128), (java.lang.String)(recoveredValue129));
                     boolean recoveredValue130 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue130 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue131 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue132 = (recoveredValue131 & 8);
                        if (!(recoveredValue132 != 8)) {
                           java.lang.String recoveredValue133 = "binCount";
                           java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue135 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue133), (java.lang.String)(recoveredValue134));
                           com.spire.presentation.packages.sprhfr recoveredValue136 = recoveredValue135;
                           java.lang.String recoveredValue137 = "val";
                           int recoveredValue138 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue139 = java.lang.String.valueOf((int)(recoveredValue138));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue135)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue139));
                           return;
                        }
                        byte recoveredValue140 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue141 = (recoveredValue140 & 4);
                        if (recoveredValue141 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue142 = "binSize";
                           java.lang.String recoveredValue143 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue144 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue142), (java.lang.String)(recoveredValue143));
                           com.spire.presentation.packages.sprhfr recoveredValue145 = recoveredValue144;
                           java.lang.String recoveredValue146 = "val";
                           double recoveredValue147 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue148 = java.lang.Double.toString((double)(recoveredValue147));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue144)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue146), (java.lang.String)(recoveredValue148));
                           return;
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue149 = "underflow";
               java.lang.String recoveredValue150 = "auto";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue149), (java.lang.String)(recoveredValue150));
               byte recoveredValue151 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
               int recoveredValue152 = (recoveredValue151 & 16);
               if (recoveredValue152 != 16) {
                  boolean recoveredValue153 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue153 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue154 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue155 = (recoveredValue154 & 8);
                     if (!(recoveredValue155 != 8)) {
                        java.lang.String recoveredValue156 = "binCount";
                        java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue158 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue156), (java.lang.String)(recoveredValue157));
                        com.spire.presentation.packages.sprhfr recoveredValue159 = recoveredValue158;
                        java.lang.String recoveredValue160 = "val";
                        int recoveredValue161 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue162 = java.lang.String.valueOf((int)(recoveredValue161));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue158)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue160), (java.lang.String)(recoveredValue162));
                        return;
                     }
                     byte recoveredValue163 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue164 = (recoveredValue163 & 4);
                     if (recoveredValue164 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue165 = "binSize";
                        java.lang.String recoveredValue166 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue167 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue165), (java.lang.String)(recoveredValue166));
                        com.spire.presentation.packages.sprhfr recoveredValue168 = recoveredValue167;
                        java.lang.String recoveredValue169 = "val";
                        double recoveredValue170 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue171 = java.lang.Double.toString((double)(recoveredValue170));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue167)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue169), (java.lang.String)(recoveredValue171));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue172 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
                  if ((recoveredValue172 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue173 = "overflow";
                     double recoveredValue174 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                     java.lang.String recoveredValue175 = java.lang.Double.toString((double)(recoveredValue174));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue173), (java.lang.String)(recoveredValue175));
                     boolean recoveredValue176 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue176 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue177 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue178 = (recoveredValue177 & 8);
                        if (!(recoveredValue178 != 8)) {
                           java.lang.String recoveredValue179 = "binCount";
                           java.lang.String recoveredValue180 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue181 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue179), (java.lang.String)(recoveredValue180));
                           com.spire.presentation.packages.sprhfr recoveredValue182 = recoveredValue181;
                           java.lang.String recoveredValue183 = "val";
                           int recoveredValue184 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue185 = java.lang.String.valueOf((int)(recoveredValue184));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue181)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue183), (java.lang.String)(recoveredValue185));
                           return;
                        }
                        byte recoveredValue186 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue187 = (recoveredValue186 & 4);
                        if (recoveredValue187 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue188 = "binSize";
                           java.lang.String recoveredValue189 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue190 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue188), (java.lang.String)(recoveredValue189));
                           com.spire.presentation.packages.sprhfr recoveredValue191 = recoveredValue190;
                           java.lang.String recoveredValue192 = "val";
                           double recoveredValue193 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue194 = java.lang.Double.toString((double)(recoveredValue193));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue190)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue192), (java.lang.String)(recoveredValue194));
                           return;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue195 = "overflow";
                     java.lang.String recoveredValue196 = "auto";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue195), (java.lang.String)(recoveredValue196));
                     boolean recoveredValue197 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue197 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue198 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue199 = (recoveredValue198 & 8);
                        if (!(recoveredValue199 != 8)) {
                           java.lang.String recoveredValue200 = "binCount";
                           java.lang.String recoveredValue201 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue202 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue200), (java.lang.String)(recoveredValue201));
                           com.spire.presentation.packages.sprhfr recoveredValue203 = recoveredValue202;
                           java.lang.String recoveredValue204 = "val";
                           int recoveredValue205 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue206 = java.lang.String.valueOf((int)(recoveredValue205));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue202)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue204), (java.lang.String)(recoveredValue206));
                           return;
                        }
                        byte recoveredValue207 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue208 = (recoveredValue207 & 4);
                        if (recoveredValue208 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue209 = "binSize";
                           java.lang.String recoveredValue210 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue211 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue209), (java.lang.String)(recoveredValue210));
                           com.spire.presentation.packages.sprhfr recoveredValue212 = recoveredValue211;
                           java.lang.String recoveredValue213 = "val";
                           double recoveredValue214 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue215 = java.lang.Double.toString((double)(recoveredValue214));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue211)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue213), (java.lang.String)(recoveredValue215));
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue216 = "l";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue216));
         byte recoveredValue217 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
         int recoveredValue218 = (recoveredValue217 & 32);
         if (recoveredValue218 != 32) {
            byte recoveredValue219 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
            int recoveredValue220 = (recoveredValue219 & 16);
            if (recoveredValue220 != 16) {
               boolean recoveredValue221 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
               if ((recoveredValue221 ? 1 : 0) != 0) {
                  return;
               } else {
                  byte recoveredValue222 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                  int recoveredValue223 = (recoveredValue222 & 8);
                  if (!(recoveredValue223 != 8)) {
                     java.lang.String recoveredValue224 = "binCount";
                     java.lang.String recoveredValue225 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue226 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue224), (java.lang.String)(recoveredValue225));
                     com.spire.presentation.packages.sprhfr recoveredValue227 = recoveredValue226;
                     java.lang.String recoveredValue228 = "val";
                     int recoveredValue229 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                     java.lang.String recoveredValue230 = java.lang.String.valueOf((int)(recoveredValue229));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue226)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue228), (java.lang.String)(recoveredValue230));
                     return;
                  }
                  byte recoveredValue231 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                  int recoveredValue232 = (recoveredValue231 & 4);
                  if (recoveredValue232 != 4) {
                     return;
                  } else {
                     java.lang.String recoveredValue233 = "binSize";
                     java.lang.String recoveredValue234 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                     com.spire.presentation.packages.sprhfr recoveredValue235 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue233), (java.lang.String)(recoveredValue234));
                     com.spire.presentation.packages.sprhfr recoveredValue236 = recoveredValue235;
                     java.lang.String recoveredValue237 = "val";
                     double recoveredValue238 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                     java.lang.String recoveredValue239 = java.lang.Double.toString((double)(recoveredValue238));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue235)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue237), (java.lang.String)(recoveredValue239));
                     return;
                  }
               }
            } else {
               boolean recoveredValue240 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
               if ((recoveredValue240 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue241 = "overflow";
                  double recoveredValue242 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                  java.lang.String recoveredValue243 = java.lang.Double.toString((double)(recoveredValue242));
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue241), (java.lang.String)(recoveredValue243));
                  boolean recoveredValue244 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue244 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue245 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue246 = (recoveredValue245 & 8);
                     if (!(recoveredValue246 != 8)) {
                        java.lang.String recoveredValue247 = "binCount";
                        java.lang.String recoveredValue248 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue249 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue247), (java.lang.String)(recoveredValue248));
                        com.spire.presentation.packages.sprhfr recoveredValue250 = recoveredValue249;
                        java.lang.String recoveredValue251 = "val";
                        int recoveredValue252 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue253 = java.lang.String.valueOf((int)(recoveredValue252));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue249)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue251), (java.lang.String)(recoveredValue253));
                        return;
                     }
                     byte recoveredValue254 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue255 = (recoveredValue254 & 4);
                     if (recoveredValue255 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue256 = "binSize";
                        java.lang.String recoveredValue257 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue258 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue256), (java.lang.String)(recoveredValue257));
                        com.spire.presentation.packages.sprhfr recoveredValue259 = recoveredValue258;
                        java.lang.String recoveredValue260 = "val";
                        double recoveredValue261 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue262 = java.lang.Double.toString((double)(recoveredValue261));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue258)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue260), (java.lang.String)(recoveredValue262));
                        return;
                     }
                  }
               } else {
                  java.lang.String recoveredValue263 = "overflow";
                  java.lang.String recoveredValue264 = "auto";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue263), (java.lang.String)(recoveredValue264));
                  boolean recoveredValue265 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue265 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue266 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue267 = (recoveredValue266 & 8);
                     if (!(recoveredValue267 != 8)) {
                        java.lang.String recoveredValue268 = "binCount";
                        java.lang.String recoveredValue269 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue270 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue268), (java.lang.String)(recoveredValue269));
                        com.spire.presentation.packages.sprhfr recoveredValue271 = recoveredValue270;
                        java.lang.String recoveredValue272 = "val";
                        int recoveredValue273 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue274 = java.lang.String.valueOf((int)(recoveredValue273));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue270)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue272), (java.lang.String)(recoveredValue274));
                        return;
                     }
                     byte recoveredValue275 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue276 = (recoveredValue275 & 4);
                     if (recoveredValue276 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue277 = "binSize";
                        java.lang.String recoveredValue278 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue279 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue277), (java.lang.String)(recoveredValue278));
                        com.spire.presentation.packages.sprhfr recoveredValue280 = recoveredValue279;
                        java.lang.String recoveredValue281 = "val";
                        double recoveredValue282 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue283 = java.lang.Double.toString((double)(recoveredValue282));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue279)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue281), (java.lang.String)(recoveredValue283));
                        return;
                     }
                  }
               }
            }
         } else {
            boolean recoveredValue284 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u222B__u3020_();
            if ((recoveredValue284 ? 1 : 0) != 0) {
               java.lang.String recoveredValue285 = "underflow";
               double recoveredValue286 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2589__u3020_();
               java.lang.String recoveredValue287 = java.lang.Double.toString((double)(recoveredValue286));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue285), (java.lang.String)(recoveredValue287));
               byte recoveredValue288 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
               int recoveredValue289 = (recoveredValue288 & 16);
               if (recoveredValue289 != 16) {
                  boolean recoveredValue290 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue290 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue291 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue292 = (recoveredValue291 & 8);
                     if (!(recoveredValue292 != 8)) {
                        java.lang.String recoveredValue293 = "binCount";
                        java.lang.String recoveredValue294 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue295 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue293), (java.lang.String)(recoveredValue294));
                        com.spire.presentation.packages.sprhfr recoveredValue296 = recoveredValue295;
                        java.lang.String recoveredValue297 = "val";
                        int recoveredValue298 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue299 = java.lang.String.valueOf((int)(recoveredValue298));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue295)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue297), (java.lang.String)(recoveredValue299));
                        return;
                     }
                     byte recoveredValue300 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue301 = (recoveredValue300 & 4);
                     if (recoveredValue301 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue302 = "binSize";
                        java.lang.String recoveredValue303 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue304 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue302), (java.lang.String)(recoveredValue303));
                        com.spire.presentation.packages.sprhfr recoveredValue305 = recoveredValue304;
                        java.lang.String recoveredValue306 = "val";
                        double recoveredValue307 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue308 = java.lang.Double.toString((double)(recoveredValue307));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue304)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue306), (java.lang.String)(recoveredValue308));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue309 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
                  if ((recoveredValue309 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue310 = "overflow";
                     double recoveredValue311 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                     java.lang.String recoveredValue312 = java.lang.Double.toString((double)(recoveredValue311));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue310), (java.lang.String)(recoveredValue312));
                     boolean recoveredValue313 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue313 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue314 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue315 = (recoveredValue314 & 8);
                        if (!(recoveredValue315 != 8)) {
                           java.lang.String recoveredValue316 = "binCount";
                           java.lang.String recoveredValue317 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue318 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue316), (java.lang.String)(recoveredValue317));
                           com.spire.presentation.packages.sprhfr recoveredValue319 = recoveredValue318;
                           java.lang.String recoveredValue320 = "val";
                           int recoveredValue321 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue322 = java.lang.String.valueOf((int)(recoveredValue321));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue318)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue320), (java.lang.String)(recoveredValue322));
                           return;
                        }
                        byte recoveredValue323 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue324 = (recoveredValue323 & 4);
                        if (recoveredValue324 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue325 = "binSize";
                           java.lang.String recoveredValue326 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue327 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue325), (java.lang.String)(recoveredValue326));
                           com.spire.presentation.packages.sprhfr recoveredValue328 = recoveredValue327;
                           java.lang.String recoveredValue329 = "val";
                           double recoveredValue330 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue331 = java.lang.Double.toString((double)(recoveredValue330));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue327)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue329), (java.lang.String)(recoveredValue331));
                           return;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue332 = "overflow";
                     java.lang.String recoveredValue333 = "auto";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue332), (java.lang.String)(recoveredValue333));
                     boolean recoveredValue334 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue334 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue335 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue336 = (recoveredValue335 & 8);
                        if (!(recoveredValue336 != 8)) {
                           java.lang.String recoveredValue337 = "binCount";
                           java.lang.String recoveredValue338 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue339 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue337), (java.lang.String)(recoveredValue338));
                           com.spire.presentation.packages.sprhfr recoveredValue340 = recoveredValue339;
                           java.lang.String recoveredValue341 = "val";
                           int recoveredValue342 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue343 = java.lang.String.valueOf((int)(recoveredValue342));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue339)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue341), (java.lang.String)(recoveredValue343));
                           return;
                        }
                        byte recoveredValue344 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue345 = (recoveredValue344 & 4);
                        if (recoveredValue345 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue346 = "binSize";
                           java.lang.String recoveredValue347 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue348 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue346), (java.lang.String)(recoveredValue347));
                           com.spire.presentation.packages.sprhfr recoveredValue349 = recoveredValue348;
                           java.lang.String recoveredValue350 = "val";
                           double recoveredValue351 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue352 = java.lang.Double.toString((double)(recoveredValue351));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue348)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue350), (java.lang.String)(recoveredValue352));
                           return;
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue353 = "underflow";
               java.lang.String recoveredValue354 = "auto";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue353), (java.lang.String)(recoveredValue354));
               byte recoveredValue355 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
               int recoveredValue356 = (recoveredValue355 & 16);
               if (recoveredValue356 != 16) {
                  boolean recoveredValue357 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                  if ((recoveredValue357 ? 1 : 0) != 0) {
                     return;
                  } else {
                     byte recoveredValue358 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue359 = (recoveredValue358 & 8);
                     if (!(recoveredValue359 != 8)) {
                        java.lang.String recoveredValue360 = "binCount";
                        java.lang.String recoveredValue361 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue362 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue360), (java.lang.String)(recoveredValue361));
                        com.spire.presentation.packages.sprhfr recoveredValue363 = recoveredValue362;
                        java.lang.String recoveredValue364 = "val";
                        int recoveredValue365 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                        java.lang.String recoveredValue366 = java.lang.String.valueOf((int)(recoveredValue365));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue362)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue364), (java.lang.String)(recoveredValue366));
                        return;
                     }
                     byte recoveredValue367 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                     int recoveredValue368 = (recoveredValue367 & 4);
                     if (recoveredValue368 != 4) {
                        return;
                     } else {
                        java.lang.String recoveredValue369 = "binSize";
                        java.lang.String recoveredValue370 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue371 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue369), (java.lang.String)(recoveredValue370));
                        com.spire.presentation.packages.sprhfr recoveredValue372 = recoveredValue371;
                        java.lang.String recoveredValue373 = "val";
                        double recoveredValue374 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                        java.lang.String recoveredValue375 = java.lang.Double.toString((double)(recoveredValue374));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue371)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue373), (java.lang.String)(recoveredValue375));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue376 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_uFEFF__u2014__u3027_();
                  if ((recoveredValue376 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue377 = "overflow";
                     double recoveredValue378 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2502__u3027_();
                     java.lang.String recoveredValue379 = java.lang.Double.toString((double)(recoveredValue378));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue377), (java.lang.String)(recoveredValue379));
                     boolean recoveredValue380 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue380 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue381 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue382 = (recoveredValue381 & 8);
                        if (!(recoveredValue382 != 8)) {
                           java.lang.String recoveredValue383 = "binCount";
                           java.lang.String recoveredValue384 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue385 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue383), (java.lang.String)(recoveredValue384));
                           com.spire.presentation.packages.sprhfr recoveredValue386 = recoveredValue385;
                           java.lang.String recoveredValue387 = "val";
                           int recoveredValue388 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue389 = java.lang.String.valueOf((int)(recoveredValue388));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue385)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue387), (java.lang.String)(recoveredValue389));
                           return;
                        }
                        byte recoveredValue390 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue391 = (recoveredValue390 & 4);
                        if (recoveredValue391 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue392 = "binSize";
                           java.lang.String recoveredValue393 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue394 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue392), (java.lang.String)(recoveredValue393));
                           com.spire.presentation.packages.sprhfr recoveredValue395 = recoveredValue394;
                           java.lang.String recoveredValue396 = "val";
                           double recoveredValue397 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue398 = java.lang.Double.toString((double)(recoveredValue397));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue394)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue396), (java.lang.String)(recoveredValue398));
                           return;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue399 = "overflow";
                     java.lang.String recoveredValue400 = "auto";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue399), (java.lang.String)(recoveredValue400));
                     boolean recoveredValue401 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u2503__u3020_();
                     if ((recoveredValue401 ? 1 : 0) != 0) {
                        return;
                     } else {
                        byte recoveredValue402 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue403 = (recoveredValue402 & 8);
                        if (!(recoveredValue403 != 8)) {
                           java.lang.String recoveredValue404 = "binCount";
                           java.lang.String recoveredValue405 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue406 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue404), (java.lang.String)(recoveredValue405));
                           com.spire.presentation.packages.sprhfr recoveredValue407 = recoveredValue406;
                           java.lang.String recoveredValue408 = "val";
                           int recoveredValue409 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u258A__u3020_();
                           java.lang.String recoveredValue410 = java.lang.String.valueOf((int)(recoveredValue409));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue406)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue408), (java.lang.String)(recoveredValue410));
                           return;
                        }
                        byte recoveredValue411 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u233E__u3027_();
                        int recoveredValue412 = (recoveredValue411 & 4);
                        if (recoveredValue412 != 4) {
                           return;
                        } else {
                           java.lang.String recoveredValue413 = "binSize";
                           java.lang.String recoveredValue414 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue415 = ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_u25A1__u253B_((java.lang.String)(recoveredValue413), (java.lang.String)(recoveredValue414));
                           com.spire.presentation.packages.sprhfr recoveredValue416 = recoveredValue415;
                           java.lang.String recoveredValue417 = "val";
                           double recoveredValue418 = ((com.spire.presentation.packages.sprpcca)(recoveredValue1)).spr_u21A0__u3027_();
                           java.lang.String recoveredValue419 = java.lang.Double.toString((double)(recoveredValue418));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue415)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue417), (java.lang.String)(recoveredValue419));
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2533__u3020_(com.spire.presentation.packages.sprhfr arg0, com.spire.presentation.packages.sprwaca arg1) {
      java.lang.String recoveredValue0 = "underflow";
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u3027__u2122_((java.lang.String)(recoveredValue0));
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         
         break joinrecoveredValue2;
      } else {
         java.lang.String recoveredValue4 = "underflow";
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue4));
         java.lang.String recoveredValue6 = recoveredValue5;
         java.lang.String recoveredValue7 = "auto";
         boolean recoveredValue8 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
         if ((recoveredValue8 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprpcca recoveredValue9 = ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u2023__u3027_();
            ((com.spire.presentation.packages.sprpcca)(recoveredValue9)).spr_u203B__u3027_((boolean)(((0 & 1) != 0)));
            
            break joinrecoveredValue2;
         } else {
            java.lang.Double recoveredValue11 = com.spire.presentation.packages.sprwaca.spr_u2120__u2530_((java.lang.String)(recoveredValue6));
            double recoveredValue12 = ((java.lang.Double)(recoveredValue11)).doubleValue();
            ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u253E__u3020_((double)(recoveredValue12));
            
            break joinrecoveredValue2;
         }
      }
      }
      java.lang.String recoveredValue14 = "overflow";
      boolean recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u3027__u2122_((java.lang.String)(recoveredValue14));
      joinrecoveredValue16: {
if ((recoveredValue15 ? 1 : 0) == 0) {
         
         break joinrecoveredValue16;
      } else {
         java.lang.String recoveredValue18 = "overflow";
         java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue18));
         java.lang.String recoveredValue20 = recoveredValue19;
         java.lang.String recoveredValue21 = "auto";
         boolean recoveredValue22 = ((java.lang.String)(recoveredValue19)).equals((java.lang.Object)(recoveredValue21));
         if ((recoveredValue22 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprpcca recoveredValue23 = ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u2023__u3027_();
            ((com.spire.presentation.packages.sprpcca)(recoveredValue23)).spr_u2555__u3020_((boolean)(((0 & 1) != 0)));
            
            break joinrecoveredValue16;
         } else {
            java.lang.Double recoveredValue25 = com.spire.presentation.packages.sprwaca.spr_u2120__u2530_((java.lang.String)(recoveredValue20));
            double recoveredValue26 = ((java.lang.Double)(recoveredValue25)).doubleValue();
            ((com.spire.presentation.packages.sprwaca)(arg1)).spr_uFE3C__u3027_((double)(recoveredValue26));
            
            break joinrecoveredValue16;
         }
      }
      }
      java.lang.String recoveredValue28 = "intervalClosed";
      boolean recoveredValue29 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u3027__u2122_((java.lang.String)(recoveredValue28));
      joinrecoveredValue30: {
if ((recoveredValue29 ? 1 : 0) == 0) {
         
         break joinrecoveredValue30;
      } else {
         java.lang.String recoveredValue32 = "1";
         java.lang.String recoveredValue33 = "intervalClosed";
         java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue33));
         boolean recoveredValue35 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue34));
         if ((recoveredValue35 ? 1 : 0) == 0) {
            
            break joinrecoveredValue30;
         } else {
            ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u222F__u3020_((boolean)(((1 & 1) != 0)));
            
            break joinrecoveredValue30;
         }
      }
      }
      java.lang.String recoveredValue38 = "binSize";
      java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue40 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue38), (java.lang.String)(recoveredValue39));
      joinrecoveredValue41: {
if (recoveredValue40 == null) {
         
         break joinrecoveredValue41;
      } else {
         java.lang.String recoveredValue43 = "val";
         boolean recoveredValue44 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u3027__u2122_((java.lang.String)(recoveredValue43));
         if ((recoveredValue44 ? 1 : 0) == 0) {
            
            break joinrecoveredValue41;
         } else {
            java.lang.String recoveredValue46 = "val";
            java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue46));
            java.lang.Double recoveredValue48 = com.spire.presentation.packages.sprwaca.spr_u2120__u2530_((java.lang.String)(recoveredValue47));
            double recoveredValue49 = ((java.lang.Double)(recoveredValue48)).doubleValue();
            ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u253B__u3020_((double)(recoveredValue49));
            
            break joinrecoveredValue41;
         }
      }
      }
      java.lang.String recoveredValue51 = "binCount";
      java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue53 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue51), (java.lang.String)(recoveredValue52));
      joinrecoveredValue54: {
if (recoveredValue53 == null) {
         
         break joinrecoveredValue54;
      } else {
         java.lang.String recoveredValue56 = "val";
         boolean recoveredValue57 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u3027__u2122_((java.lang.String)(recoveredValue56));
         if ((recoveredValue57 ? 1 : 0) == 0) {
            
            break joinrecoveredValue54;
         } else {
            java.lang.String recoveredValue59 = "val";
            java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue59));
            int recoveredValue61 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue60));
            ((com.spire.presentation.packages.sprwaca)(arg1)).spr_u250C__u3027_((int)(recoveredValue61));
            
            break joinrecoveredValue54;
         }
      }
      }
      return;
   }
}
