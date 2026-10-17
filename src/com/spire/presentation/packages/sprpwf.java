package com.spire.presentation.packages;

public class sprpwf extends sprizf {
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[] abyte1 = new byte[this.spr_u25D1_/* $VF was: spr◑ */().spr_u250E__u2046_/* $VF was: spr┎⁆ */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u201D_, 0, abyte, 0, this.spr_u201D_.length);
      System.arraycopy(this.spr_u2031_, 0, abyte, this.spr_u201D_.length, this.spr_u2031_.length);
      return abyte;
   }

   public sprpwf(sprhvf sprhvf, byte[] abyte, byte[] abyte1) {
      super(false, sprhvf);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }

   public byte[] spr_u2326__u224B_/* $VF was: spr⌦≋ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u201D_;
   }

   public sprpwf(sprhvf sprhvf, byte[] abyte) {
      super(false, sprhvf);
      this.spr_u201D_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, 32);
      this.spr_u2031_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, this.spr_u201D_.length, abyte.length);
   }
}
