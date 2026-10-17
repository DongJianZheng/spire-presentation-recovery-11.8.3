package com.spire.presentation.packages;

public class sprjmy extends sprtwr {
   private int spr_u2020_;
   private short spr_u2026_;
   public static final int spr_u203C_ = 3011;
   private byte spr_u201D_;
   private byte spr_u2031_;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 3011;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u2020_);
      abyte[i + 4] = this.spr_u2031_;
      abyte[i + 5] = this.spr_u201D_;
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 6, this.spr_u2026_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public byte spr_u2539__u2590_/* $VF was: spr┹▐ */() {
      return this.spr_u201D_;
   }

   public int spr_u2517__u258F_/* $VF was: spr┗▏ */() {
      return this.spr_u2020_;
   }

   public sprjmy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 3011;
   }

   public sprjmy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2031_ = abyte[i + 4];
      this.spr_u201D_ = abyte[i + 5];
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 6);
   }

   public int spr_u2026__u2587_/* $VF was: spr…▇ */() {
      return this.spr_u2031_ & 0xFF;
   }
}
