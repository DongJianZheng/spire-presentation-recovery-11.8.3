package com.spire.presentation.packages;

public class spryxy extends sprtwr {
   public static final int spr_u201D_ = 1042;
   public long[] spr_u2031_;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1042;
   }

   public spryxy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      int i1 = 0;
      long[] along1 = new long[j / 4];
      boolean flag = true;
      this.spr_u2031_ = along1;

      for (int a = 0; i1 < this.spr_u2031_.length; i1 = ++a) {
         long[] along = this.spr_u2031_;
         long l = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
         i += 4;
         along[a] = l;
      }
   }

   public spryxy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1042;
      this.spr_u232C__u2544_/* $VF was: spr⌬╄ */((short)0);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2031_.length * 4;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.length; k = ++a) {
         int l = i;
         long i1 = this.spr_u2031_[a];
         i += 4;
         sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, l, i1 & 4294967295L);
      }

      return this.spr_u2031_.length * 4;
   }
}
