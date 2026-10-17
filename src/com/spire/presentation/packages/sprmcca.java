package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprmcca {
   public sprixba spr_u201C_;
   public sprkyba spr_u2018_;
   public sprovba spr_u2020_;
   public static String spr_u2026_ = "dispUnits";
   public sprngca spr_u203C_;
   public sprhfr spr_u201D_;
   public sprecz spr_u2031_ = null;

   public sprmcca() {
      this.spr_u2020_ = null;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprkyba.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprkyba();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprngca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprngca();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprixba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprixba();
         this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }
   }
}
