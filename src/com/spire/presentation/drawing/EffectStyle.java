package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprhfr;
import java.lang.reflect.InvocationTargetException;

public class EffectStyle {
   private EffectDag spr_u201D_ = new EffectDag(null);
   private FormatThreeD spr_u2031_ = new FormatThreeD(null);

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   public EffectDag getEffectDag() {
      return this.spr_u201D_;
   }

   public FormatThreeD getFormatThreeDFormat() {
      return this.spr_u2031_;
   }

   public void spr_u2527__u2539_(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u201D_.spr_u2504__u2538_(sprhfr);
      this.spr_u2031_.spr_u25A5__u2539_(sprhfr, s);
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u201D_.spr_u2512__u253A_(target, true);
      this.spr_u2031_.spr_u2525__u253A_(target, a, true);
   }
}
