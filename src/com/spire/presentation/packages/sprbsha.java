package com.spire.presentation.packages;

public class sprbsha extends spryxha {
   private sprhaia spr_u203C_;
   private byte[] spr_u201D_;
   private sprrtda spr_u2031_;

   public sprbsha(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   public byte[] spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u25D1_/* $VF was: spr◑ */() {
      return null;
   }

   @Override
   public byte[] spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(byte[] abyte) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprhaia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      }

      if (this.spr_u2031_ == null) {
         String s = sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\";\u001fH\f;&~4;>k(x$}$~)"));
         throw new sprvlia(s);
      } else {
         sprwtha sprwtha = com.spire.presentation.packages.sprwtha.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         return sproaea.spr_u2023__u215E_/* $VF was: spr‣⅞ */(this.spr_u2031_, sprwtha, this.spr_u203C_, abyte);
      }
   }

   @Override
   public byte[] spr_u2589__u222C__uFEFF__u2014_/* $VF was: spr▉∬﻿— */(byte[] abyte, sprvfia sprvfia) {
      return this.spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(abyte);
   }

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      this.spr_u2031_ = (sprrtda)sprcxda;
   }

   public void spr_u251F__u222C__uFEFF__u2014_/* $VF was: spr┟∬﻿— */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public sprbsha() {
      this.spr_u2031_ = null;
   }

   public void spr_u2030__u222C__uFEFF__u2014_/* $VF was: spr‰∬﻿— */(sprhaia sprhaia) {
      this.spr_u203C_ = sprhaia;
   }

   public sprhaia spr_u3028__u215E_/* $VF was: spr〨⅞ */() {
      return this.spr_u203C_;
   }
}
