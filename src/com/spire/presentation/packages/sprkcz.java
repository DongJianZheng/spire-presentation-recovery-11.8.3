package com.spire.presentation.packages;

public class sprkcz extends sprtwr {
   private long spr_u2018_;
   public static final int spr_u2020_ = 11011;
   private long spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;

   public sprkcz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2018_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 11011;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   public void spr_u251A__u258F_/* $VF was: spr┚▏ */(int i) {
      this.spr_u201D_ = i;
   }

   public sprkcz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 11011;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2018_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u203C_ & 4294967295L);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u201D_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u2026_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public int spr_u2120__u253E_/* $VF was: spr℠┾ */() {
      return this.spr_u201D_;
   }
}
