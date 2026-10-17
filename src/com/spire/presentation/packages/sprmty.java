package com.spire.presentation.packages;

public class sprmty extends sprtwr {
   private long spr_u00A9_;
   public static final int spr_u2019_ = 61735;
   private long spr_u00B6_;
   private long spr_u201C_;
   private long spr_u2018_;
   private int spr_u2020_;
   private long spr_u203C_;
   private int spr_u201D_;
   private long spr_u2031_;

   public void spr_u25A8__u2584_/* $VF was: spr▨▄ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 16;
      } else {
         this.spr_u201D_ &= -17;
      }
   }

   public void spr_u201D__u2585_/* $VF was: spr”▅ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u2553__u2584_/* $VF was: spr╓▄ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
      }
   }

   public sprmty() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 61735;
   }

   public void spr_u233E__u2585_/* $VF was: spr⌾▅ */(int i) {
      this.spr_u2020_ = i;
   }

   public long spr_u2582__u2512_/* $VF was: spr▂┒ */() {
      return this.spr_u203C_;
   }

   public int spr_u25A2__u232B_/* $VF was: spr▢⌫ */() {
      return this.spr_u2020_;
   }

   public void spr_u21A1__u2550_/* $VF was: spr↡═ */(long i) {
      this.spr_u2031_ = i;
   }

   public boolean spr_u2327__u2585_/* $VF was: spr⌧▅ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61735;
   }

   public void spr_u2528__u2584_/* $VF was: spr┨▄ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2018_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u00A9_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
      this.spr_u201C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 16);
      this.spr_u00B6_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 20);
      this.spr_u2020_ = (int)sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 24);
      this.spr_u201D_ = (int)sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 28);
   }

   public sprznx spr_u257B__u2584_/* $VF was: spr╻▄ */() {
      return sprznx.spr_u253B__u2585_/* $VF was: spr┻▅ */((int)(this.spr_u00A9_ & 4294967295L));
   }

   public void spr_u233B__u2584_/* $VF was: spr⌻▄ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2018_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 8, this.spr_u00A9_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u203C_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 16, this.spr_u201C_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 20, this.spr_u00B6_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 24, this.spr_u2020_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 28, this.spr_u201D_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public boolean spr_u250D__u2585_/* $VF was: spr┍▅ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   public void spr_u2521__u2585_/* $VF was: spr┡▅ */(int i) {
      this.spr_u00A9_ = i;
   }

   public boolean spr_u2157__u2584_/* $VF was: spr⅗▄ */() {
      return (this.spr_u201D_ & 16) == 16;
   }

   public sprmty(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long spr_u2122__u2554_/* $VF was: spr™╔ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 32;
   }

   public boolean spr_u2544__u2584_/* $VF was: spr╄▄ */() {
      return (this.spr_u201D_ & 1) == 1;
   }
}
