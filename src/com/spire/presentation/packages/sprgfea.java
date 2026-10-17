package com.spire.presentation.packages;

public class sprgfea extends sprtmea {
   private byte spr_u201D_;
   public static final String spr_u2031_ = "sTER";

   public void spr_u2591__u2013__uFEFF__u2014_/* $VF was: spr░–﻿— */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2031_;
   }

   public byte spr_u253A__uFE34_/* $VF was: spr┺︴ */() {
      return this.spr_u201D_;
   }

   public sprgfea(sprndea sprndea) {
      super("sTER", sprndea);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 1) {
         throw new sprseea(new StringBuilder().insert(0, sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":}<<;t-r3<4y6{,tx")).append(sprpfea).toString());
      }

      this.spr_u201D_ = sprpfea.spr_u2031_[0];
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(1, true);
      sprpfea.spr_u2031_[0] = this.spr_u201D_;
      return sprpfea;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprgfea sprgfea = (sprgfea)sprwkea;
      this.spr_u201D_ = sprgfea.spr_u201D_;
   }
}
