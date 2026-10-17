package com.spire.presentation.packages;

public class sprpkg extends sprlpg {
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u258A__u2327_/* $VF was: spr▊⌧ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u00AE__u2327_/* $VF was: spr®⌧ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u2031_, this.spr_u201D_, this.spr_u203C_);
   }

   public byte[] spr_u250A__u2327_/* $VF was: spr┊⌧ */() {
      return this.spr_u2031_;
   }

   public sprpkg(sprjgg sprjgg, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      super(true, sprjgg);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
   }
}
