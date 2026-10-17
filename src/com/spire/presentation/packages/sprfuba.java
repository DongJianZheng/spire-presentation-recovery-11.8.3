package com.spire.presentation.packages;

import com.spire.presentation.TextLineFormat;
import java.lang.reflect.InvocationTargetException;

public class sprfuba {
   private TextLineFormat spr_u2018_;
   public static String spr_u2020_ = "serLines";
   public sprecz spr_u2026_;
   public sprhfr spr_u203C_;
   public sprhfr spr_u201D_;
   private sprzia spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = (sprecz)sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2026_.spr_u00AC__u253B_/* $VF was: spr¬┻ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2026_.spr_u00AC__u253B_/* $VF was: spr¬┻ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2018_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(this.spr_u2026_, "ln");
         if (this.spr_u203C_ != null) {
            this.spr_u2026_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
         }
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }
   }

   public sprfuba() {
   }

   public TextLineFormat spr_u2547__u25A4_/* $VF was: spr╇▤ */() {
      return this.spr_u2018_;
   }

   public sprfuba(sprzia sprzia) {
      this.spr_u2031_ = sprzia;
      this.spr_u2018_ = new TextLineFormat(this.spr_u2031_);
   }

   public void spr_u251E__u3020_/* $VF was: spr┞〠 */(TextLineFormat textlineformat) {
      if (textlineformat == null) {
         this.spr_u2018_ = new TextLineFormat(this.spr_u2031_);
      } else {
         this.spr_u2018_ = textlineformat;
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr = sprhfrx;
      }

      this.spr_u2026_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2026_ != null) {
         this.spr_u203C_ = this.spr_u2026_.spr_u2120__u253A_/* $VF was: spr℠┺ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u201D_ = this.spr_u2026_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main");
         if (this.spr_u201D_ != null) {
            this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u201D_);
         }
      }
   }
}
