package com.spire.presentation.packages;

public class sprbts extends sprtwr {
   private long spr_u201C_;
   private long spr_u2018_;
   public static final int spr_u2020_ = 61760;
   private int spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public void spr_u21A1__u2556_/* $VF was: spr↡╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public boolean spr_u2580__u2557_/* $VF was: spr▀╗ */() {
      return (this.spr_u203C_ & 8) == 8;
   }

   public void spr_u2476__u2556_/* $VF was: spr⑶╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   public sprbts() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61760);
   }

   public void spr_u258A__u2556_/* $VF was: spr▊╖ */(long i) {
      this.spr_u2018_ = i;
   }

   public boolean spr_u2505__u2556_/* $VF was: spr┅╖ */() {
      return (this.spr_u203C_ & 2) == 2;
   }

   public boolean spr_u2588__u2557_/* $VF was: spr█╗ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   public void spr_u215E__u2556_/* $VF was: spr⅞╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public void spr_u25CF__u2556_/* $VF was: spr●╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 8;
      } else {
         this.spr_u203C_ &= -9;
      }
   }

   public void spr_u2590__u2557_/* $VF was: spr▐╗ */(long i) {
      this.spr_u201C_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return this.spr_u2026_;
   }

   public void spr_u2589__u2556_/* $VF was: spr▉╖ */(long i) {
      this.spr_u2031_ = i;
   }

   public void spr_u2109__u2556_/* $VF was: spr℉╖ */(long i) {
      this.spr_u201D_ = i;
   }

   public long spr_u2102__u2557_/* $VF was: sprℂ╗ */() {
      return this.spr_u2018_;
   }

   public sprbts(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public boolean spr_u215C__u2556_/* $VF was: spr⅜╖ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   public long spr_u2586__u2557_/* $VF was: spr▆╗ */() {
      return this.spr_u201D_;
   }

   public long spr_u253B__u2542_/* $VF was: spr┻╂ */() {
      return this.spr_u201C_;
   }

   public long spr_u222B__u2556_/* $VF was: spr∫╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2018_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u201C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u201D_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2018_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u201C_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 8, this.spr_u201D_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 16, this.spr_u203C_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
