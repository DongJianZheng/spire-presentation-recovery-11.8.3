package com.spire.presentation.packages;

public class spruck implements sprwq {
   private final char[] spr_u201D_;
   private final boolean spr_u2031_;

   public spruck(char[] achar) {
      this(achar, false);
   }

   @Override
   public String getAlgorithm() {
      return sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("[BHZ:;");
   }

   @Override
   public String getFormat() {
      return sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("$w7oE\u000e");
   }

   public spruck(char[] achar, boolean i) {
      if (achar == null) {
         char[] achar1 = new char[0];
         boolean flag = true;
         achar = achar1;
      }

      char[] achar2 = new char[achar.length];
      boolean flag1 = true;
      this.spr_u201D_ = achar2;
      this.spr_u2031_ = (boolean)i;
      System.arraycopy(achar, 0, this.spr_u201D_, 0, achar.length);
   }

   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ && this.spr_u201D_.length == 0) {
         byte[] abyte = new byte[2];
         boolean flag = true;
         return abyte;
      } else {
         return sprkuh.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u201D_);
      }
   }
}
