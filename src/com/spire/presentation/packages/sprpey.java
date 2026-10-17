package com.spire.presentation.packages;

@sprtea
public class sprpey extends sprccy {
   @sprtea
   public static final int spr_u201D_ = 4008;
   @sprtea
   public byte[] spr_u2031_;

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      if (this.spr_u2031_.length <= 0) {
         return "";
      }

      char[] achar1 = new char[this.spr_u2031_.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int a;
      for (int j = a = 0; j < this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */(); j = a) {
         int k = a;
         c0 = (char)(this.spr_u2031_[a] & 0xFF);
         a++;
         achar[k] = c0;
      }

      return new String(achar);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   public byte[] spr_u2578__u2585_/* $VF was: spr╸▅ */() {
      return this.spr_u2031_;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      if (s != null) {
         int j = 0;
         byte[] abyte1 = new byte[s.length()];
         boolean flag = true;
         this.spr_u2031_ = abyte1;

         for (int a = 0; j < this.spr_u2031_.length; j = a) {
            byte[] abyte = this.spr_u2031_;
            int k = a;
            byte b0 = (byte)(s.charAt(a) & 0xFF);
            a++;
            abyte[k] = b0;
         }
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2031_.length;
   }

   @sprtea
   public sprpey(sprfgy sprfgy) {
      super(sprfgy);
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4008);
   }
}
