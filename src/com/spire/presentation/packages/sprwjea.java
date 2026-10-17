package com.spire.presentation.packages;

public class sprwjea extends sprtmea {
   public static final String spr_u201D_ = "gAMA";
   private double spr_u2031_;

   public sprwjea(sprndea sprndea) {
      super("gAMA", sprndea);
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(4, true);
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */((int)(this.spr_u2031_ * 100000.0 + 0.5), sprpfea.spr_u2031_, 0);
      return sprpfea;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      this.spr_u2031_ = ((sprwjea)sprwkea).spr_u2031_;
   }

   public void spr_u253B__u2013__uFEFF__u2014_/* $VF was: spr┻–﻿— */(double d0) {
      this.spr_u2031_ = d0;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 4) {
         throw new sprseea(new StringBuilder().insert(0, sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("'0!q&90?.q")).append(sprpfea).toString());
      }

      int i = spriiea.spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(sprpfea.spr_u2031_, 0);
      this.spr_u2031_ = i / 100000.0;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u201D_;
   }

   public double spr_u2547__u2593_/* $VF was: spr╇▓ */() {
      return this.spr_u2031_;
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
