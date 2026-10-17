package com.spire.presentation.packages;

@sprtea
public class sprpsn {
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public byte[] spr_u2520_/* $VF was: spr┠ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja();

      try {
         this.spr_u2578__u2510_/* $VF was: spr╸┐ */(sprpdja).spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public sprpsn(byte[] abyte, int i) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = i;
   }

   @sprtea
   public sprxtn spr_u2578__u2510_/* $VF was: spr╸┐ */(spreen spreen) {
      return new sprxtn(spreen, this.spr_u201D_, 0, this.spr_u2031_);
   }
}
