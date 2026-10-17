package com.spire.presentation.packages;

public class sprdly extends sprtwr {
   public static final int spr_u00B6_ = 11017;
   private byte spr_u201C_;
   private byte spr_u2018_;
   private byte spr_u2020_;
   private long spr_u2026_;
   private byte spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public byte spr_u2031__u2587_/* $VF was: spr‱▇ */() {
      return this.spr_u2018_;
   }

   public void spr_u222D__u2587_/* $VF was: spr∭▇ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public long spr_u00A9__u2587_/* $VF was: spr©▇ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2026_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2031_ & 4294967295L);
      abyte[i + 8] = this.spr_u2018_;
      abyte[i + 9] = this.spr_u2020_;
      abyte[i + 10] = this.spr_u201C_;
      abyte[i + 11] = this.spr_u203C_;
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u201D_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprdly(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u232C__u2588_/* $VF was: spr⌬█ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprdly() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 11017;
   }

   public void spr_u2156__u2587_/* $VF was: spr⅖▇ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2534__u2587_/* $VF was: spr┴▇ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   public long spr_u2506__u2588_/* $VF was: spr┆█ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u2018_ = abyte[i + 8];
      this.spr_u2020_ = abyte[i + 9];
      this.spr_u201C_ = abyte[i + 10];
      this.spr_u203C_ = abyte[i + 11];
      this.spr_u201D_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 11017;
   }

   public byte spr_u2579__u2587_/* $VF was: spr╹▇ */() {
      return this.spr_u2020_;
   }
}
