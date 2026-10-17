package com.spire.presentation.packages;

public class sprmiea extends sprclea {
   private byte[] spr_u2031_;

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprmiea sprmiea = (sprmiea)sprwkea;
      this.spr_u2031_ = sprmiea.spr_u2031_;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public sprmiea(String s, sprndea sprndea) {
      super(s, sprndea);
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2020_;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      this.spr_u2031_ = sprpfea.spr_u2031_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(this.spr_u2031_.length, false);
      sprpfea.spr_u2031_ = this.spr_u2031_;
      return sprpfea;
   }
}
