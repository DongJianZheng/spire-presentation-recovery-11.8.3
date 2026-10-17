package com.spire.presentation.packages;

public class sprwef implements spryi {
   private final sprlye spr_u201D_;
   private sprbcf spr_u2031_;

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("(M<J2J<\u00040A\"\u00045K{H4J<A)\u0004.W:F7A"));
      }

      byte[] abyte1 = this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      this.spr_u2031_ = this.spr_u2031_.spr_u2527__u203B_/* $VF was: spr┧※ */();
      return abyte1;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprwef sprwef;
      label15: {
         if (i) {
            if (sprbj instanceof sprbgk) {
               sprbgk sprbgk = (sprbgk)sprbj;
               this.spr_u2031_ = (sprbcf)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
               sprwef = this;
               break label15;
            }

            this.spr_u2031_ = (sprbcf)sprbj;
         }

         sprwef = this;
      }

      sprwef.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      return this.spr_u201D_.spr_u2506_/* $VF was: spr┆ */(abyte, abyte1);
   }

   @Override
   public spryye spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */() {
      sprbcf sprbcf = this.spr_u2031_;
      this.spr_u2031_ = null;
      return sprbcf;
   }

   public sprwef(sprgf sprgf) {
      if (!(sprgf instanceof sprhx)) {
         throw new IllegalArgumentException(sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(".@-L9]jD?Z>\t#D:E/D/G>\t\u0007L'F+K&L"));
      }

      sprhx sprhx = ((sprhx)sprgf).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      this.spr_u201D_ = new sprlye(new sprzff(this, sprhx));
   }
}
