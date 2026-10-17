package com.spire.presentation.packages;

public class sprdyr extends sprhds {
   private String spr_u2031_;

   public sprdyr(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u2031_);
   }

   public sprdyr(String s) {
      byte[] abyte = new byte[s.length() * 16 / 8 + 2];
      boolean flag = true;
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(abyte);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 2] = 0;
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 1] = 0;
      System.arraycopy(s.toCharArray(), 0, this.spr_u2506__u2544_/* $VF was: spr┆╄ */(), 0, this.spr_u2506__u2544_/* $VF was: spr┆╄ */().length - 2);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u2031_);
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
         this.spr_u2031_ = new String(a).replace(sprseaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q"), "");
      }
   }
}
