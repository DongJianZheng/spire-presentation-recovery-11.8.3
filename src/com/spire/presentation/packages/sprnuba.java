package com.spire.presentation.packages;

import com.spire.presentation.TextLineFormat;
import com.spire.presentation.charts.entity.ChartSeriesDataFormat;
import com.spire.presentation.drawing.FillFormat;

public class sprnuba {
   private TextLineFormat spr_u203C_;
   private FillFormat spr_u201D_;
   private ChartSeriesDataFormat spr_u2031_;

   public void spr_u2553__u3020_/* $VF was: spr╓〠 */(TextLineFormat textlineformat) {
      this.spr_u203C_ = textlineformat;
   }

   

   

   

   public FillFormat spr_u2594__u2026_/* $VF was: spr▔… */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 4 << 1;
      int l1 = 4 << 3 ^ 2;
      int i2 = 4 << 4;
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

   public TextLineFormat spr_u2153__u3020_/* $VF was: spr⅓〠 */() {
      return this.spr_u203C_;
   }

   public void spr_u2513__u3027_/* $VF was: spr┓〧 */(FillFormat fillformat) {
      this.spr_u201D_ = fillformat;
   }

   private void spr_u00AE__u3027_(com.spire.presentation.packages.sprecz arg0) {
      com.spire.presentation.TextLineFormat recoveredValue4 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.packages.sprnuba)(this)).spr_u2031_))).spr_u244A_))).spr_u203B_)));
      ((com.spire.presentation.packages.sprnuba)(this)).spr_u203C_ = recoveredValue4;
      com.spire.presentation.TextLineFormat recoveredValue5 = ((com.spire.presentation.packages.sprnuba)(this)).spr_u203C_;
      ((com.spire.presentation.TextLineFormat)(recoveredValue5)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
      com.spire.presentation.drawing.FillFormat recoveredValue10 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.packages.sprnuba)(this)).spr_u2031_))).spr_u244A_))).spr_u203B_)));
      ((com.spire.presentation.packages.sprnuba)(this)).spr_u201D_ = recoveredValue10;
      com.spire.presentation.drawing.FillFormat recoveredValue11 = ((com.spire.presentation.packages.sprnuba)(this)).spr_u201D_;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue11)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
      return;
   }


   public sprnuba(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.TextLineFormat recoveredValue4 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.packages.sprnuba)(this)).spr_u2031_))).spr_u244A_))).spr_u203B_)));
      this.spr_u203C_ = recoveredValue4;
      com.spire.presentation.drawing.FillFormat recoveredValue9 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.packages.sprnuba)(this)).spr_u2031_))).spr_u244A_))).spr_u203B_)));
      this.spr_u201D_ = recoveredValue9;
      return;
   }

   public sprnuba(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0, com.spire.presentation.packages.sprlxba arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.sprecz recoveredValue0 = ((com.spire.presentation.packages.sprlxba)(arg1)).spr_u2031_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprecz recoveredValue1 = ((com.spire.presentation.packages.sprlxba)(arg1)).spr_u2031_;
         this.spr_u00AE__u3027_((com.spire.presentation.packages.sprecz)(recoveredValue1));
         return;
      }
   }

   public sprnuba(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0, com.spire.presentation.packages.sprgrba arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.sprecz recoveredValue0 = ((com.spire.presentation.packages.sprgrba)(arg1)).spr_u201D_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprecz recoveredValue1 = ((com.spire.presentation.packages.sprgrba)(arg1)).spr_u201D_;
         this.spr_u00AE__u3027_((com.spire.presentation.packages.sprecz)(recoveredValue1));
         return;
      }
   }
}
