package com.spire.presentation.packages;

@sprtea
public class sprwxx extends spraay {
   private String spr_u2031_;

   public sprwxx(String s) {
      this();
      byte[] abyte = new byte[s.length() * 2 + 2];
      boolean flag = true;
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(abyte);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 2] = 0;
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 1] = 0;
      int i = this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 2;
      if (s.toCharArray().length < i) {
         i = s.toCharArray().length;
      }

      System.arraycopy(s.getBytes(), 0, this.spr_u2506__u2544_/* $VF was: spr┆╄ */(), 0, i);
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u252F__u251E_/* $VF was: spr┯┞ */();
      }

      return this.spr_u2031_;
   }

   @Override
   public void spr_u252F__u251E_/* $VF was: spr┯┞ */() {
      char[] a;
      if ((a = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(this.spr_u2506__u2544_/* $VF was: spr┆╄ */())) != null) {
         this.spr_u2031_ = new String(a).replace(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("J"), "");
      }
   }

   public sprwxx() {
      this.spr_u253B__u2584_/* $VF was: spr┻▄ */(3);
   }
}
