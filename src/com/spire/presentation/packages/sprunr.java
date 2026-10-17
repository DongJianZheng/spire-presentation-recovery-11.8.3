package com.spire.presentation.packages;

import com.spire.presentation.ShapeStyleEx;
import java.lang.reflect.InvocationTargetException;

public class sprunr extends sprbgr {
   public String spr_u203C_ = "";
   public ShapeStyleEx spr_u201D_;
   private sprhfr spr_u2031_;

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("name", "", this.spr_u203C_);
      super.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("style", "http://schemas.openxmlformats.org/drawingml/2006/diagram"));
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u203C_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", "");
      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
      this.spr_u2031_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("style", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      if (this.spr_u2031_ != null) {
         sprunr sprunr;
         label15: {
            try {
               this.spr_u201D_ = new ShapeStyleEx(null);
            } catch (Exception exception) {
               sprunr = this;
               exception.printStackTrace();
               break label15;
            }

            sprunr = this;
         }

         sprunr.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2031_);
      }
   }

   public void spr_u232C__u253F_/* $VF was: spr⌬┿ */(ShapeStyleEx shapestyleex) {
      if (this.spr_u2031_ != null) {
         shapestyleex.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2031_);
      }
   }
}
