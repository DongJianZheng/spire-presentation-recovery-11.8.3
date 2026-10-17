package com.spire.presentation.packages;

public class spraky extends sprtwr {
   private long spr_u2019_;
   public static final int spr_u00B6_ = 1011;
   private int spr_u201C_;
   private int spr_u2020_;
   private int spr_u203C_;
   private int spr_u201D_;

   public void spr_u322D__u20DF__u258F_/* $VF was: spr㈭⃟▏ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u06E9__u2587_/* $VF was: spr۩▇ */(boolean i) {
      if (i) {
         this.spr_u201C_ |= 2;
      } else {
         this.spr_u201C_ &= -3;
      }
   }

   public long spr_u25A1__u2541_/* $VF was: spr□╁ */() {
      return this.spr_u2019_;
   }

   public int spr_u21AE__u2590_/* $VF was: spr↮▐ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public boolean spr_u2585__u2587_/* $VF was: spr▅▇ */() {
      return (this.spr_u201C_ & 2) == 2;
   }

   public void spr_u3180__u2542_/* $VF was: sprㆀ╂ */(long i) {
      this.spr_u2019_ = i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u2020_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u201C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 8 + i, this.spr_u203C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 12 + i, (int)(this.spr_u2019_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 16 + i, this.spr_u201D_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1011;
   }

   public spraky(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u250D__u2590_/* $VF was: spr┍▐ */(int i) {
      this.spr_u2020_ = i;
   }

   public int spr_u2505__u2590_/* $VF was: spr┅▐ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u257F__u258F_/* $VF was: spr╿▏ */() {
      return (this.spr_u201C_ & 4) == 4;
   }

   public spraky() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1011;
   }

   public void spr_u2579__u258F_/* $VF was: spr╹▏ */(boolean i) {
      this.spr_u201C_ = i ? 4 : 0;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u2019_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
   }
}
