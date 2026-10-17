package com.spire.presentation.packages;

public class sprdza implements sprna {
   public final char[] spr_u203C_;
   public final byte[] spr_u201D_;
   public final sprldb spr_u2031_;

   @Override
   public String spr_u250F_/* $VF was: spr┏ */() {
      return sprldb.spr_u2528__u2042_/* $VF was: spr┨⁂ */(this.spr_u2031_);
   }

   public sprdza(sprldb sprldb, byte[] abyte, char[] achar) {
      this.spr_u2031_ = sprldb;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = achar;
   }

   @Override
   public byte[] spr_u2520_/* $VF was: spr┠ */(byte[] abyte) throws sprkza {
      return sprgza.spr_u2157__u2042_/* $VF was: spr⅗⁂ */(
         true, sprldb.spr_u257C__u2042_/* $VF was: spr╼⁂ */(this.spr_u2031_), abyte, this.spr_u203C_, sprldb.spr_u2528__u2042_/* $VF was: spr┨⁂ */(this.spr_u2031_), this.spr_u201D_
      );
   }

   @Override
   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_;
   }
}
