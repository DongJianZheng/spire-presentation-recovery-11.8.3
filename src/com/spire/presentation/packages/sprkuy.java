package com.spire.presentation.packages;

public class sprkuy extends sprtwr {
   private int spr_u2020_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 4115;

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u203C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, this.spr_u2020_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4115;
   }

   public sprkuy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4115;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)17);
   }

   public sprkuy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2551__u2586_/* $VF was: spr║▆ */() {
      return this.spr_u203C_;
   }

   public void spr_u2557__u2588_/* $VF was: spr╗█ */(int i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2506__u2590_/* $VF was: spr┆▐ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
   }

   public int spr_u2518__u2588_/* $VF was: spr┘█ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }
}
