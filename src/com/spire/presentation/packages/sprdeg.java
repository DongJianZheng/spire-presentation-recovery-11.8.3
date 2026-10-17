package com.spire.presentation.packages;

import java.io.IOException;

public class sprdeg implements sprgm {
   private sprceg spr_u201D_;
   private sprldg spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         this.spr_u201D_ = (sprceg)sprbj;
      } else {
         this.spr_u2031_ = (sprldg)sprbj;
      }
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      try {
         return sprytf.spr_u2553__u224B_/* $VF was: spr╓≋ */(this.spr_u201D_, abyte).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000e+\u0002&\u0005j\u0014%@/\u000e)\u000f.\u0005j\u0013#\u0007$\u0001>\u00158\u0005p@"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      try {
         return sprytf.spr_u258F__u224B_/* $VF was: spr▏≋ */(this.spr_u2031_, sprkwf.spr_u233E__u224B_/* $VF was: spr⌾≋ */(abyte1, this.spr_u2031_.spr_u2535__uFE3C_/* $VF was: spr┵︼ */()), abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("&;27?0s!<u700:70s&:2=4' !0iu")).append(ioexception.getMessage()).toString()
         );
      }
   }
}
