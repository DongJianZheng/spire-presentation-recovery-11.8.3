package com.spire.presentation.packages;

public class sprucz extends sprtwr {
   private long spr_u203C_;
   public static final int spr_u201D_ = 3009;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 4;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, (int)(this.spr_u203C_ & 4294967295L));
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprucz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 3009;
   }

   public sprucz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 3009;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
   }

   public long spr_u2517__u21C6_/* $VF was: spr┗⇆ */() {
      return this.spr_u203C_;
   }

   public void spr_u2542__u2590_/* $VF was: spr╂▐ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      if (sprsaa != null) {
         sprsaa.spr_uFE34__u2122_/* $VF was: spr︴™ */(this.spr_u203C_);
      }
   }
}
