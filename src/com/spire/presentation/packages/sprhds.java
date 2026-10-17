package com.spire.presentation.packages;

public abstract class sprhds extends sprtwr {
   private byte spr_u203C_;
   public static final int spr_u201D_ = 61762;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61762;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public abstract void spr_u252F__u251E_/* $VF was: spr┯┞ */();

   public sprhzr spr_u25A7__u2543_/* $VF was: spr▧╃ */() {
      return sprhzr.spr_u233B__u2543_/* $VF was: spr⌻╃ */(this.spr_u203C_ & 255);
   }

   public sprhds(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public sprhds() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61762);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2554__u21C7_/* $VF was: spr╔⇇ */(0);
      this.spr_u2026_ = 61762;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = abyte[i];
      byte[] abyte1 = new byte[j - 1];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i + 1, this.spr_u2031_, 0, j - 1);
   }

   public byte[] spr_u2506__u2544_/* $VF was: spr┆╄ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      abyte[i] = this.spr_u203C_;
      System.arraycopy(this.spr_u2031_, 0, abyte, i + 1, this.spr_u2031_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u25A6__u2543_/* $VF was: spr▦╃ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 1 + this.spr_u2031_.length;
   }

   public void spr_u00A9__u2544_/* $VF was: spr©╄ */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   public void spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr sprhzr) {
      this.spr_u203C_ = (byte)sprhzr.spr_u2540_/* $VF was: spr╀ */();
   }
}
