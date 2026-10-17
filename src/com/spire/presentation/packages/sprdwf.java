package com.spire.presentation.packages;

public class sprdwf extends sprtbg {
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u215D__u224C_/* $VF was: spr⅝≌ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprdwf(sprbbg sprbbg, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      super(true, sprbbg);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte3);
   }

   public byte[] spr_u2584__u2020_/* $VF was: spr▄† */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u2031_, this.spr_u2026_, this.spr_u203C_);
   }

   public byte[] spr_u25A5__u224C_/* $VF was: spr▥≌ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
