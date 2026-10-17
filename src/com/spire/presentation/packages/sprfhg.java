package com.spire.presentation.packages;

public class sprfhg extends sprdgg {
   private final byte[] spr_u2031_;

   public byte[] spr_u2542__u224B_/* $VF was: spr╂≋ */() {
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, 0, 32);
   }

   public byte[] spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprfhg(sprcqg sprcqg, byte[] abyte) {
      super(true, sprcqg);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public byte[] spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, 32, 40);
   }

   public byte[] spr_u2440__u2327_/* $VF was: spr⑀⌧ */() {
      sprblg sprblg = this.spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */();
      byte[] abyte1 = new byte[sprblg.spr_u2508__u2242_/* $VF was: spr┈≂ */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprblg.spr_u2536__u2327_/* $VF was: spr┶⌧ */(this.spr_u2031_);
      return abyte;
   }

   public byte[] spr_u2030__u2328_/* $VF was: spr‰⌨ */() {
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, this.spr_u2031_.length - 32, this.spr_u2031_.length);
   }

   public byte[] spr_u2022__u2327_/* $VF was: spr•⌧ */() {
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, 40 + this.spr_u25D1_/* $VF was: spr◑ */().spr_u2449__u2046_/* $VF was: spr⑉⁆ */() * 2, this.spr_u2031_.length - 32);
   }

   public sprfhg(sprcqg sprcqg, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3, byte[] abyte4) {
      super(true, sprcqg);
      int i = abyte.length + abyte1.length + abyte2.length + abyte3.length + abyte4.length;
      byte[] abyte5 = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte5;
      int j = 0;
      System.arraycopy(abyte, 0, this.spr_u2031_, j, abyte.length);
      j += abyte.length;
      System.arraycopy(abyte1, 0, this.spr_u2031_, j, abyte1.length);
      j += abyte1.length;
      System.arraycopy(abyte2, 0, this.spr_u2031_, j, abyte2.length);
      j += abyte2.length;
      System.arraycopy(abyte3, 0, this.spr_u2031_, j, abyte3.length);
      j += abyte3.length;
      System.arraycopy(abyte4, 0, this.spr_u2031_, j, abyte4.length);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public byte[] spr_u2584__u2020_/* $VF was: spr▄† */() {
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, 40, 40 + this.spr_u25D1_/* $VF was: spr◑ */().spr_u2449__u2046_/* $VF was: spr⑉⁆ */() * 2);
   }
}
