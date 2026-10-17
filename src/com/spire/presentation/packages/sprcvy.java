package com.spire.presentation.packages;

public class sprcvy extends sprtwr {
   public static final int spr_u201D_ = 11008;
   private long spr_u2031_;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 11008;
   }

   public sprcvy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u2516__u258F_/* $VF was: spr┖▏ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprcvy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 11008;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, (int)(this.spr_u2031_ & 4294967295L));
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public long spr_u2508__u2590_/* $VF was: spr┈▐ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 4;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
   }
}
