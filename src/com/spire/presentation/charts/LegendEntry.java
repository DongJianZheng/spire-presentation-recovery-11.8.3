package com.spire.presentation.charts;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.packages.sprdfca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjyba;
import com.spire.presentation.packages.sprqeca;
import com.spire.presentation.packages.sprxbca;
import java.lang.reflect.InvocationTargetException;

public class LegendEntry {
   public sprqeca spr_u2018_;
   public static String spr_u2020_ = "legendEntry";
   public sprjyba spr_u2026_;
   public sprdfca spr_u203C_;
   public sprhfr spr_u201D_;
   public sprxbca spr_u2031_;

   public int getID() {
      return this.spr_u203C_.spr_u201D_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      if (!sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */().equals(spr_u2020_)) {
         sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqeca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprqeca();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprjyba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprjyba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdfca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprdfca();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprxbca(null);
         this.spr_u2031_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }
   }

   public ITextFrameProperties getTextProperties() {
      return this.spr_u2031_;
   }
}
