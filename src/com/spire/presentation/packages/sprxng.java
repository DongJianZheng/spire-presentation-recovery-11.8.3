package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprxng implements sprgm {
   private sprpig spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprxfg spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            this.spr_u2031_ = (sprxfg)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u201D_ = ((sprbgk)sprbj).spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         } else {
            this.spr_u2031_ = (sprxfg)sprbj;
            this.spr_u201D_ = null;
         }
      } else {
         this.spr_u203C_ = (sprpig)sprbj;
      }
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      return this.spr_u2031_
         .spr_u25D1_/* $VF was: spr◑ */()
         .spr_u257A__u2247_/* $VF was: spr╺≇ */(this.spr_u201D_)
         .spr_u2509__u2328_/* $VF was: spr┉⌨ */(abyte, abyte.length, this.spr_u2031_.spr_u201C_, this.spr_u2031_.spr_u2026_, this.spr_u2031_.spr_u203C_, this.spr_u2031_.spr_u2020_, this.spr_u2031_.spr_u2031_, this.spr_u2031_.spr_u2018_);
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      return this.spr_u203C_
         .spr_u25D1_/* $VF was: spr◑ */()
         .spr_u257A__u2247_/* $VF was: spr╺≇ */(this.spr_u201D_)
         .spr_u2590__u2247_/* $VF was: spr▐≇ */(abyte, abyte1, abyte1.length, this.spr_u203C_.spr_u2031_, this.spr_u203C_.spr_u201D_);
   }
}
