package com.spire.presentation.packages;

public class sprkky extends sprtwr {
   private int spr_u00B6_;
   public static final int spr_u201C_ = 1017;
   private byte spr_u2018_;
   private byte spr_u2020_;
   private short spr_u2026_;
   private int spr_u201D_;
   private byte spr_u2031_;

   public void spr_u2540__u2590_/* $VF was: spr╀▐ */(int i) {
      this.spr_u00B6_ = i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u2018_ = abyte[i + 8];
      this.spr_u2031_ = abyte[i + 9];
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 10);
      this.spr_u2020_ = abyte[i + 12];
   }

   public short spr_u3027__u2585_/* $VF was: spr〧▅ */() {
      return this.spr_u2026_;
   }

   public void spr_u2339__u2590_/* $VF was: spr⌹▐ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public int spr_u2518__u2590_/* $VF was: spr┘▐ */() {
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u201D_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u00B6_);
      abyte[8 + i] = this.spr_u2018_;
      abyte[9 + i] = this.spr_u2031_;
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 10 + i, this.spr_u2026_);
      abyte[12 + i] = this.spr_u2020_;
      abyte[13 + i] = 0;
      abyte[14 + i] = 0;
      abyte[15 + i] = 0;
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprkky() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1017;
      this.spr_u2026_ = 1;
      this.spr_u2018_ = 2;
      this.spr_u201D_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = 0;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1017;
   }

   public void spr_u2556__u2586_/* $VF was: spr╖▆ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   public byte spr_u2523__u2530_/* $VF was: spr┣┰ */() {
      return this.spr_u2020_;
   }

   public byte spr_u25A1__u258F_/* $VF was: spr□▏ */() {
      return this.spr_u2031_;
   }

   public sprkky(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u215A__u2586_/* $VF was: spr⅚▆ */() {
      return this.spr_u201D_;
   }

   public byte spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   public void spr_u257C__u2585_/* $VF was: spr╼▅ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2587__u258F_/* $VF was: spr▇▏ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public void spr_u2019__u2586_/* $VF was: spr’▆ */(short i) {
      this.spr_u2026_ = (short)i;
   }
}
