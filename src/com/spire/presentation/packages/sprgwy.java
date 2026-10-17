package com.spire.presentation.packages;

public class sprgwy extends sprtwr {
   private long spr_u203C_;
   public static final int spr_u201D_ = 12005;
   private long spr_u2031_;

   public long spr_u2527__u2588_/* $VF was: spr┧█ */() {
      return this.spr_u2031_;
   }

   public long spr_u2584__u2588_/* $VF was: spr▄█ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u203C_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u201C__u2590_/* $VF was: spr“▐ */(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 12005;
   }

   public sprgwy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, 4 + i);
   }

   public sprgwy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 12005;
   }

   public void spr_u3027__u258F_/* $VF was: spr〧▏ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }
}
