package com.spire.presentation.packages;

public class sprzuea implements sprpsa {
   private final byte[] spr_u2031_;

   public sprzuea(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public sprhtfa spr_u2326__u2019_/* $VF was: spr⌦’ */() {
      sprhtfa sprhtfa = new sprhtfa();

      try {
         sprhtfa.spr_u203C_ = this.spr_u2031_.length;
         sprhtfa.spr_u2026_ = this.spr_u2031_;
         sprhtfa.spr_u2031_ = 0;
         return sprhtfa;
      } catch (RuntimeException runtimeexception) {
         sprhtfa.spr_u201D_ = runtimeexception.toString();
         sprhtfa.spr_u2031_ = 2;
         return sprhtfa;
      }
   }
}
