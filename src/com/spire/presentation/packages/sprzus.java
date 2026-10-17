package com.spire.presentation.packages;

public class sprzus extends sprtwr {
   private long spr_u203C_;
   public static final int spr_u201D_ = 61737;
   private long spr_u2031_;

   public sprzus() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61737);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61737;
   }

   public long spr_u222F__u2556_/* $VF was: spr∯╖ */() {
      return this.spr_u2031_;
   }

   public sprzus(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public void spr_u215F__u2557_/* $VF was: spr⅟╗ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u203C_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u253D__u2556_/* $VF was: spr┽╖ */(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
   }
}
