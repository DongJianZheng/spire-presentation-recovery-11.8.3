package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprwlba {
   public static String spr_u00B6_ = "scaling";
   public sprzdca spr_u201C_;
   public sprecz spr_u2018_;
   public sprhfr spr_u2020_ = null;
   public sprmuba spr_u2026_;
   public sprvlba spr_u203C_;
   public Float spr_u201D_;
   public sprnsba spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u00B6_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2018_);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }
   }

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) {
      if (this.spr_u201D_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("gapWidth", String.valueOf(this.spr_u201D_));
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("max", String.valueOf(this.spr_u2026_.spr_u201D_));
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("min", String.valueOf(this.spr_u203C_.spr_u201D_));
      }
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      if (sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("gapWidth") != null && !sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("gapWidth").equals("")) {
         this.spr_u201D_ = Float.parseFloat(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("gapWidth"));
      }

      if (sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("min") != null && !sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("min").equals("")) {
         double a = Double.parseDouble(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("min"));
         this.spr_u203C_ = new sprvlba();
         this.spr_u203C_.spr_u201D_ = a;
      }

      if (sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("max") != null && !sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("max").equals("")) {
         double d1 = Double.parseDouble(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("max"));
         this.spr_u2026_ = new sprmuba();
         this.spr_u2026_.spr_u201D_ = d1;
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u00B6_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprnsba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprnsba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprmuba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprmuba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprvlba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprvlba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprzdca.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprzdca();
         this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2018_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }
}
