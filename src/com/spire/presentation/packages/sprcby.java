package com.spire.presentation.packages;

public class sprcby extends sprppx {
   public static final int spr_u201D_ = 4026;
   private String spr_u2031_;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u25A2__u2530_/* $VF was: spr▢┰ */("");
      char[] a;
      if ((a = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */()))) != null
         )
       {
         this.spr_u25A2__u2530_/* $VF was: spr▢┰ */(new String(a));
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      byte[] abyte = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u2327_/* $VF was: spr⌧ */().toCharArray());
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
   }

   public sprcby(String s, short i) {
      if (s == null) {
         throw new NullPointerException();
      }

      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4026);
      this.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)i);
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u2031_ = s;
   }

   public sprcby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4026);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2327_/* $VF was: spr⌧ */().length() * 2;
   }
}
