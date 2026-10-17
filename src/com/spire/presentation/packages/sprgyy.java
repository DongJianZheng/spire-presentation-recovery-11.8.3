package com.spire.presentation.packages;

public class sprgyy extends sprrys {
   public static final int spr_u201D_ = 2005;

   public sprqdz spr_u251A__u2588_/* $VF was: spr┚█ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         if (this.spr_u2031_.get(a) instanceof sprqdz && ((sprqdz)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == i) {
            return (sprqdz)this.spr_u2031_.get(a);
         }
      }

      return null;
   }

   public int spr_u250C__u2590_/* $VF was: spr┌▐ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         if (this.spr_u2031_.get(a) instanceof sprqdz) {
            i = Math.max(i, ((sprqdz)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */());
         }
      }

      return i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 2005;
   }

   public sprgyy() {
      this.spr_u2026_ = 2005;
   }

   public sprgyy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }
}
