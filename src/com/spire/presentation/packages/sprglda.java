package com.spire.presentation.packages;

public class sprglda extends sprplda {
   private sprehda spr_u2031_;

   public sprglda() {
      this.spr_u203C_ = "2.5.29.17";
      this.spr_u2031_ = new sprehda();
   }

   public sprglda(String[] astring, String[] astring1, String[] astring2, String[] astring3) {
      this.spr_u2031_ = new sprehda(astring, astring1, astring2, astring3);
      this.spr_u201D_ = new sprosda((byte)4, this.spr_u2031_.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      this.spr_u203C_ = "2.5.29.17";
   }

   public String[] spr_u252E__u215D_/* $VF was: spr┮⅝ */() {
      return this.spr_u2031_.spr_u252E__u215D_/* $VF was: spr┮⅝ */();
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }

   public String[] spr_u2159__u215C_/* $VF was: spr⅙⅜ */() {
      return this.spr_u2031_.spr_u2159__u215C_/* $VF was: spr⅙⅜ */();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "Subject Alternative Name";
   }

   public sprglda(sprplda sprplda) {
      super(sprplda);
   }

   @Override
   public void spr_u258C__u215D_/* $VF was: spr▌⅝ */() {
      sprosda sprosda;
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((sprosda = new sprosda(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */())).spr_u232E__u00AC_/* $VF was: spr⌮¬ */(), 6) != 48) {
         throw new sprquha(sprhwia.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gmxbbjj#]vlik`zBbw@bcf.fvwkm}jam"));
      }

      this.spr_u2031_ = new sprehda(sprosda);
   }

   public sprglda(sprosda sprosda) {
      super(sprosda);
   }

   public String[] spr_u215D__u215C_/* $VF was: spr⅝⅜ */() {
      return this.spr_u2031_.spr_u215D__u215C_/* $VF was: spr⅝⅜ */();
   }

   public String[] spr_u25A1__u215D_/* $VF was: spr□⅝ */() {
      return this.spr_u2031_.spr_u25A1__u215D_/* $VF was: spr□⅝ */();
   }
}
