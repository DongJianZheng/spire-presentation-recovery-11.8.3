package com.spire.presentation.packages;

public class sprhfz extends sprtwr {
   public static final int spr_u203C_ = 4015;
   private long spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
   }

   public int spr_u2589__u2122_/* $VF was: spr▉™ */() {
      return (int)(this.spr_u2031_ & 4294967295L);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int j = i + 4;
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u201D_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, j, this.spr_u2031_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprhfz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4015;
   }

   public void spr_u2158__u258F_/* $VF was: spr⅘▏ */(sprszaa sprszaa) {
      this.spr_u2031_ = sprszaa.spr_u2540_/* $VF was: spr╀ */();
   }

   public long spr_u25A1__u2541_/* $VF was: spr□╁ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u3180__u2542_/* $VF was: sprㆀ╂ */(long i) {
      this.spr_u201D_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4015;
   }

   public sprhfz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }
}
