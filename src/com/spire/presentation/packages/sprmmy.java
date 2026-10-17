package com.spire.presentation.packages;

public class sprmmy extends sprtwr {
   private int spr_u2020_;
   private long spr_u203C_;
   public static final int spr_u201D_ = 1009;

   public long spr_u25A1__u2541_/* $VF was: spr□╁ */() {
      return this.spr_u203C_;
   }

   public void spr_u253F__u2590_/* $VF was: spr┿▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1009;
   }

   public boolean spr_u2547__u258F_/* $VF was: spr╇▏ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   public boolean spr_u233C__u2590_/* $VF was: spr⌼▐ */() {
      return (this.spr_u203C_ & 4294967295L & 2147483648L) != 0L;
   }

   public void spr_u3180__u2542_/* $VF was: sprㆀ╂ */(long i) {
      this.spr_u203C_ = i;
   }

   public boolean spr_u2521__u2590_/* $VF was: spr┡▐ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, (int)(this.spr_u203C_ & 4294967295L));
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i + 4, this.spr_u2020_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 6, (short)12298);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u201D__u2590_/* $VF was: spr”▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }

   public void spr_u2581__u258F_/* $VF was: spr▁▏ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public sprmmy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1009;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2020_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 4) & 65535;
   }

   public sprmmy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public boolean spr_u2554__u258F_/* $VF was: spr╔▏ */() {
      return (this.spr_u2020_ & 2) == 2;
   }
}
