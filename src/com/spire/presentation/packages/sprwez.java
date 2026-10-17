package com.spire.presentation.packages;

public class sprwez extends sprtwr {
   private byte spr_u2018_;
   public static final int spr_u2020_ = 4045;
   private int spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   public void spr_u258A__u258F_/* $VF was: spr▊▏ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public void spr_u251B__u2590_/* $VF was: spr┛▐ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public sprwez(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u21A0__u2550_/* $VF was: spr↠═ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2535__u2551_/* $VF was: spr┵║ */() {
      return this.spr_u203C_;
   }

   public byte spr_u2507__u258A_/* $VF was: spr┇▊ */() {
      return this.spr_u2018_;
   }

   public void spr_u215C__u258F_/* $VF was: spr⅜▏ */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4045;
   }

   public sprwez() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4045;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2018_ = 0;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u203C_);
      abyte[i + 4] = this.spr_u201D_;
      abyte[i + 5] = this.spr_u2031_;
      abyte[i + 6] = this.spr_u2018_;
      abyte[i + 7] = 0;
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public byte spr_u2512__u2590_/* $VF was: spr┒▐ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u201D_ = abyte[i + 4];
      this.spr_u2031_ = abyte[i + 5];
      this.spr_u2018_ = abyte[i + 6];
   }

   public byte spr_u246B__u2590_/* $VF was: spr⑫▐ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }
}
