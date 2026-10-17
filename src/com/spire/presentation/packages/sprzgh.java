package com.spire.presentation.packages;

import java.util.Iterator;

public class sprzgh extends sprqqe {
   private final sprmjh spr_u201D_;
   private final sprbvg spr_u2031_;

   public static spriih spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new spriih();
   }

   public sprzgh(sprbvg sprbvg, sprmjh sprmjh) {
      this.spr_u2031_ = sprbvg;
      this.spr_u201D_ = sprmjh;
   }

   public static sprzgh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprzgh) {
         return (sprzgh)object;
      } else {
         return object != null ? new sprzgh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprmjh spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u201D_;
   }

   public sprbvg spr_u2541__u2339_/* $VF was: spr╁⌹ */() {
      return this.spr_u2031_;
   }

   public sprzgh(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\\\u0017A\u0004P\u0002@GW\u0002U\u0012A\tG\u0002\u0004\u0014M\u001dAGK\u0001\u0004U")
         );
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm).iterator();
      this.spr_u2031_ = sprbvg.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      this.spr_u201D_ = sprmjh.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator1.next());
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }
}
