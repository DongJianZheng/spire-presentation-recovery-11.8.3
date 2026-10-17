package com.spire.presentation.packages;

public class sprbdz extends sprtwr {
   private int spr_u203C_;
   public static final int spr_u201D_ = 4049;
   private long spr_u2031_;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4049;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      System.arraycopy(this.spr_u201C_, 0, abyte, i, this.spr_u201C_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u222C__u2589_/* $VF was: spr∬▉ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u3028__u2587_/* $VF was: spr〨▇ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprbdz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2529__u2588_/* $VF was: spr┩█ */() {
      return this.spr_u203C_;
   }

   public long spr_u203C__u2588_/* $VF was: spr‼█ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201C_.length;
   }

   public sprbdz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4049;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      byte[] abyte = new byte[12];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 0;
      abyte[3] = 0;
      abyte[4] = 1;
      abyte[5] = 0;
      abyte[6] = 0;
      abyte[7] = 0;
      abyte[8] = 0;
      abyte[9] = 0;
      abyte[10] = 0;
      abyte[11] = 0;
      this.spr_u201C_ = abyte;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201C_, 0, j);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
   }
}
