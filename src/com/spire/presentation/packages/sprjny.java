package com.spire.presentation.packages;

public class sprjny extends sprtwr {
   public static final int spr_u201C_ = 1024;
   private int spr_u2020_;
   private int spr_u203C_;
   private int spr_u201D_ = 0;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 12;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
   }

   public sprjny() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 2;
      this.spr_u2026_ = 1024;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u201D_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u203C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 8 + i, this.spr_u2020_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u253F__u258E_/* $VF was: spr┿▎ */(boolean i) {
      this.spr_u203C_ = i ? 1 : 0;
   }

   public sprjny(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 2;
   }

   public void spr_u2023__u258E_/* $VF was: spr‣▎ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1024;
   }

   public int spr_u252A__u2584_/* $VF was: spr┪▄ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2532__u258E_/* $VF was: spr┲▎ */() {
      return this.spr_u203C_ == 1;
   }
}
