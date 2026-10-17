package com.spire.presentation.packages;

public class sprkeg extends sprrcg {
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public sprkeg(sprwuf sprwuf, byte[] abyte) {
      super(false, sprwuf);
      this.spr_u2031_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, abyte.length - 32);
      this.spr_u201D_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, abyte.length - 32, abyte.length);
   }

   public byte[] spr_u215F__u224B_/* $VF was: spr⅟≋ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return spr_u2582__u2328_/* $VF was: spr▂⌨ */(this.spr_u2031_, this.spr_u201D_);
   }

   public byte[] spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   /** @deprecated */
   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2018_/* $VF was: spr‘ */();
   }

   public static byte[] spr_u2582__u2328_/* $VF was: spr▂⌨ */(byte[] abyte, byte[] abyte1) {
      return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
   }

   public sprkeg(sprwuf sprwuf, byte[] abyte, byte[] abyte1) {
      super(false, sprwuf);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }
}
