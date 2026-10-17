package com.spire.presentation.packages;

import com.spire.presentation.TextLineFormat;
import java.lang.reflect.InvocationTargetException;

public class sprczba {
   public static String spr_u203C_ = "leaderLines";
   public sprecz spr_u201D_;
   public TextLineFormat spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr sprhfrx;
         if ((sprhfrx = this.spr_u201D_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", s)) != null) {
            this.spr_u2031_ = new TextLineFormat(null);
            this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
            this.spr_u201D_.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
         }
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }

      if (this.spr_u2031_ != null) {
         sprczba sprczba;
         if (this.spr_u201D_ == null) {
            sprczba = this;
            this.spr_u201D_ = new sprecz("c", "spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprhfr.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
            sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
         } else {
            sprhfr sprhfrx;
            if ((sprhfrx = this.spr_u201D_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
               this.spr_u201D_.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
            }

            sprczba = this;
         }

         sprczba.spr_u2031_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(this.spr_u201D_, "ln");
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr sprhfrx = this.spr_u201D_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", s);
         this.spr_u201D_.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
         this.spr_u201D_.spr_u2551__u253A_/* $VF was: spr║┺ */(sprhfrx);
      }
   }
}
