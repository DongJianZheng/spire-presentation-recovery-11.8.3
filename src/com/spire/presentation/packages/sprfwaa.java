package com.spire.presentation.packages;

public class sprfwaa {
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public short spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_ = 0;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public short spr_u2031_;

   public sprfwaa(byte[] abyte, int i) {
      this.spr_u00AE_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u2018_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u00AE_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u2019_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u2031_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 12);
      this.spr_u00B6_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 14);
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
      this.spr_u00A9_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 20);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 24);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 28);
      this.spr_u2026_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 32);
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 36);
   }
}
