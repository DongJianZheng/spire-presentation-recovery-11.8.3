package com.spire.presentation.packages;

public class sprqzy extends sprtwr {
   private int spr_u00A9_;
   public static final int spr_u2019_ = 4035;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2020_;
   private int spr_u203C_;
   private int spr_u201D_;

   public sprqzy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2588__u258F_/* $VF was: spr█▏ */() {
      return this.spr_u203C_;
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u258C__u2588_/* $VF was: spr▌█ */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u2553__u2588_/* $VF was: spr╓█ */() {
      return this.spr_u201D_;
   }

   public sprqzy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4035;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
      this.spr_u201D_ = 1;
      this.spr_u201C_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 4;
      this.spr_u203C_ = 0;
      this.spr_u00A9_ = 3840;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4035;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 24;
   }

   public void spr_u222B__u2590_/* $VF was: spr∫▐ */(int i) {
      this.spr_u00A9_ = i;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return (byte)this.spr_u201C_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 0, this.spr_u201D_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, this.spr_u201C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u00B6_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 12, this.spr_u2020_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 16, this.spr_u203C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 20, this.spr_u00A9_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public int spr_u2530__u2590_/* $VF was: spr┰▐ */() {
      return this.spr_u00B6_;
   }

   public int spr_u2518__u258F_/* $VF was: spr┘▏ */() {
      return this.spr_u00A9_;
   }

   public int spr_u2102__u2588_/* $VF was: sprℂ█ */() {
      return this.spr_u2020_;
   }

   public void spr_u250B__u2590_/* $VF was: spr┋▐ */(int i) {
      this.spr_u00B6_ = i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
      this.spr_u00A9_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 20);
   }

   public void spr_u2526__u2590_/* $VF was: spr┦▐ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u222E__u2589_/* $VF was: spr∮▉ */(int i) {
      this.spr_u2020_ = i;
   }
}
