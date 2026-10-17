package com.spire.presentation.packages;

public class sprvcz extends sprtwr {
   private byte spr_u2018_;
   private short spr_u2020_;
   private short spr_u2026_;
   private byte spr_u203C_;
   public static final int spr_u201D_ = 4114;

   public void spr_u2587__u2588_/* $VF was: spr▇█ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2018_ = abyte[i];
      this.spr_u2020_ = (short)((abyte[i + 1] & 255) * 60 + (abyte[i + 2] & 255));
      this.spr_u203C_ = abyte[i + 4];
      this.spr_u2026_ = (short)((abyte[i + 5] & 255) * 60 + (abyte[i + 6] & 255));
   }

   public void spr_u21C6__u2589_/* $VF was: spr⇆▉ */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      abyte[i] = this.spr_u2018_;
      abyte[i + 1] = (byte)(this.spr_u2020_ / 60);
      abyte[i + 2] = (byte)(this.spr_u2020_ % 60);
      abyte[i + 3] = 0;
      abyte[i + 4] = this.spr_u2013__u2589_/* $VF was: spr–▉ */();
      abyte[i + 5] = (byte)(this.spr_u2026_ / 60);
      abyte[i + 6] = (byte)(this.spr_u2026_ % 60);
      abyte[i + 7] = 0;
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2583__u2589_/* $VF was: spr▃▉ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public byte spr_u25A1__u2588_/* $VF was: spr□█ */() {
      return this.spr_u2018_;
   }

   public void spr_u2155__u2588_/* $VF was: spr⅕█ */(short i) {
      this.spr_u2020_ = (short)i;
   }

   public sprvcz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4114;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)17);
   }

   public byte spr_u2013__u2589_/* $VF was: spr–▉ */() {
      return this.spr_u203C_;
   }

   public short spr_u2327__u2532_/* $VF was: spr⌧┲ */() {
      return this.spr_u2020_;
   }

   public sprvcz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public short spr_u2447__u2532_/* $VF was: spr⑇┲ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4114;
   }
}
