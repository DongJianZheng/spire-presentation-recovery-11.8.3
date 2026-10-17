package com.spire.presentation.packages;

public class sprzqs extends sprcat {
   public static final int spr_u00B6_ = 11003;
   public long spr_u201C_;
   public long spr_u2018_;
   public int spr_u2020_;
   public int spr_u203C_;
   public int spr_u201D_;

   public sprqmy spr_u250C__u2556_/* $VF was: spr┌╖ */() {
      return sprqmy.spr_u25A0__u258E_/* $VF was: spr■▎ */((int)(this.spr_u201C_ & 4294967295L));
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u201C_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2018_ & 4294967295L);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u203C_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u201D_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 16, this.spr_u2020_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u322F__u20E0__u2557_/* $VF was: spr㈯⃠╗ */(sprgry sprgry) {
      this.spr_u2018_ = sprgry.spr_u2540_/* $VF was: spr╀ */();
   }

   public void spr_u253F__u2556_/* $VF was: spr┿╖ */(int i) {
      this.spr_u203C_ = i;
   }

   public sprzqs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2018_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
   }

   public sprzqs() {
      this.spr_u2026_ = 11003;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 11003;
   }

   public int spr_u2535__u2512_/* $VF was: spr┵┒ */() {
      return this.spr_u203C_;
   }

   public sprgry spr_u2526__u2556_/* $VF was: spr┦╖ */() {
      return sprgry.spr_u2120__u258D_/* $VF was: spr℠▍ */(this.spr_u2018_ & 4294967295L);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public void spr_u2582__u2557_/* $VF was: spr▂╗ */(sprqmy sprqmy) {
      this.spr_u201C_ = sprqmy.spr_u2540_/* $VF was: spr╀ */();
   }
}
