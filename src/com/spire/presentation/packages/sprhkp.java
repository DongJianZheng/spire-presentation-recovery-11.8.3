package com.spire.presentation.packages;

@sprtea
public class sprhkp extends spriep {
   private byte[] spr_u2031_;

   @Override
   public boolean spr_u2449__u251F_/* $VF was: spr⑉┟ */() {
      return this.spr_u2534__u00AE_/* $VF was: spr┴® */() != null;
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return !this.spr_u2449__u251F_/* $VF was: spr⑉┟ */() ? 0 : this.spr_u2534__u00AE_/* $VF was: spr┴® */().length;
   }

   public sprhkp(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   @Override
   public spreen spr_u21C7__u251F_/* $VF was: spr⇇┟ */() {
      return new sprpdja(this.spr_u2534__u00AE_/* $VF was: spr┴® */());
   }
}
