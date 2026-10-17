package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import java.lang.reflect.InvocationTargetException;

public class sprbmba implements sprkba {
   public sprhfr spr_u201C_;
   public sprecz spr_u2018_;
   public sprfwba spr_u2020_;
   public static String spr_u2026_ = "trendlineLbl";
   public sprxbca spr_u203C_;
   public sprqeca spr_u201D_;
   public sprtpba spr_u2031_;

   @Override
   public void spr_u258D__u2026_/* $VF was: spr▍… */(float f) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprqeca();
      }

      if (this.spr_u201D_.spr_u201D_ == null) {
         this.spr_u201D_.spr_u201D_ = new sprptba();
      }

      this.spr_u201D_.spr_u201D_.spr_u201C_.spr_u203C_ = f;
   }

   @Override
   public float spr_u25A7__u00A7_/* $VF was: spr▧§ */() {
      return this.spr_u201D_ != null && this.spr_u201D_.spr_u201D_ != null && this.spr_u201D_.spr_u201D_.spr_u2019_ != null ? this.spr_u201D_.spr_u201D_.spr_u2019_.spr_u203C_ : Float.NaN;
   }

   @Override
   public void spr_u21C6__u2018_/* $VF was: spr⇆‘ */(float f) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprqeca();
      }

      if (this.spr_u201D_.spr_u201D_ == null) {
         this.spr_u201D_.spr_u201D_ = new sprptba();
      }

      this.spr_u201D_.spr_u201D_.spr_u2019_.spr_u203C_ = f;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqeca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprqeca();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprtpba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprtpba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2018_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprfwba.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprfwba();
         this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprxbca(null);
         this.spr_u203C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }
   }

   @Override
   public ITextFrameProperties spr_u2013__u2026_/* $VF was: spr–… */() throws Exception {
      if (this.spr_u2020_ != null) {
         return this.spr_u2020_.spr_u2031_;
      }

      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprxbca(null);
         this.spr_u203C_.spr_u21C6_.spr_u00A9_.add(new ParagraphEx());
      }

      return this.spr_u203C_;
   }

   @Override
   public float spr_u257A__u00B6_/* $VF was: spr╺¶ */() {
      return this.spr_u201D_ != null && this.spr_u201D_.spr_u201D_ != null && this.spr_u201D_.spr_u201D_.spr_u201C_ != null ? this.spr_u201D_.spr_u201D_.spr_u201C_.spr_u203C_ : Float.NaN;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2018_);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }
   }
}
