package com.spire.presentation.packages;

public class sprjsaa {
   public byte spr_u201C_;
   public long spr_u2018_;
   public long spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public long spr_u201D_;
   public byte spr_u2031_;

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16 + this.spr_u2026_.length() * 2 + 2;
   }

   public boolean spr_u2517__u258D_/* $VF was: spr┗▍ */() {
      return 1 == (this.spr_u2031_ & 255 & 1);
   }

   public void spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 0, (int)(this.spr_u201D_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, (int)(this.spr_u2020_ & 4294967295L));
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 8, (short)(this.spr_u203C_ & 65535));
      abyte[i + 10] = this.spr_u201C_;
      abyte[i + 11] = this.spr_u2031_;
      byte[] a;
      System.arraycopy(a = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u2026_.toCharArray()), 0, abyte, i + 16, a.length);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 16 + a.length, (short)0);
   }

   public static sprjsaa spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      sprjsaa a = new sprjsaa();
      a.spr_u201D_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2020_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u203C_ = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(spreen);
      a.spr_u201C_ = (byte)spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
      a.spr_u2031_ = (byte)spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
      a.spr_u2018_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      char[] ax = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, (a.spr_u201C_ & 255) * 2 + 2), 0, (a.spr_u201C_ & 255) * 2 + 2);
      a.spr_u2026_ = new String(ax, 0, a.spr_u201C_ & 255);
      return a;
   }
}
