package com.spire.presentation.packages;

public class sprdrs extends sprtwr {
   private long spr_u2020_;
   private long spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 61761;
   private long spr_u2031_;

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
   }

   public void spr_u25A0__u2556_/* $VF was: spr■╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   public void spr_u2156__u2556_/* $VF was: spr⅖╖ */(long i) {
      this.spr_u2020_ = i;
   }

   public long spr_u2026__u2556_/* $VF was: spr…╖ */() {
      return this.spr_u2026_;
   }

   public sprdrs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public void spr_u2520__u2556_/* $VF was: spr┠╖ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2592__u2556_/* $VF was: spr▒╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   public void spr_u2557__u2557_/* $VF was: spr╗╗ */(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2026_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 8, this.spr_u2020_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, 0L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 16, this.spr_u203C_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public long spr_u2534__u2556_/* $VF was: spr┴╖ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u25A4__u2557_/* $VF was: spr▤╗ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   public long spr_u2555__u2556_/* $VF was: spr╕╖ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61761;
   }

   public void spr_u322C__u20DD__u2557_/* $VF was: spr㈬⃝╗ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public boolean spr_u2021__u2556_/* $VF was: spr‡╖ */() {
      return (this.spr_u203C_ & 2) == 2;
   }

   public boolean spr_u2120__u2556_/* $VF was: spr℠╖ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   public sprdrs() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61761);
      this.spr_u2026_ = 61761;
   }
}
