package com.spire.presentation.packages;

public class sprxez extends sprtwr {
   public static final int spr_u201D_ = 4026;
   private String spr_u2031_;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      String s = this.spr_u2031_ != null ? this.spr_u2031_ : "";
      return s.length() * 2;
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = "";
      char[] a;
      if ((a = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, i, j)) != null) {
         this.spr_u2031_ = new String(a);
      }
   }

   public sprxez(int i, int j, int k, byte[] abyte) throws Exception {
      super(null, i, j, k, abyte);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprfkha sprfkha = new sprfkha();
      String s = this.spr_u2031_ != null ? this.spr_u2031_ : "";
      byte[] a;
      System.arraycopy(a = sprfkha.spr_u2544__u215C_/* $VF was: spr╄⅜ */(s.toCharArray()), 0, abyte, i, a.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4026;
   }

   public sprxez(String s, short i) {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4026;
      this.spr_u2031_ = s;
      this.spr_u00A9_ = (short)i;
   }

   public sprxez() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4026;
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u2031_ = s;
   }
}
