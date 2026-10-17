package com.spire.presentation.packages;

@sprtea
public abstract class spraay extends sprppx {
   private byte spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 61762;
   private byte[] spr_u2031_;

   @sprtea
   public spraay() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61762);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)0);
   }

   public void spr_u25A6__u2543_/* $VF was: spr▦╃ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public abstract void spr_u252F__u251E_/* $VF was: spr┯┞ */();

   public int spr_u25A7__u2543_/* $VF was: spr▧╃ */() {
      return this.spr_u203C_ & 0xFF;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 1 + this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u203C_);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2506__u2544_/* $VF was: spr┆╄ */());
   }

   public void spr_u253B__u2584_/* $VF was: spr┻▄ */(int i) {
      this.spr_u203C_ = (byte)i;
   }

   public byte[] spr_u2506__u2544_/* $VF was: spr┆╄ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u203C_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 1));
   }
}
