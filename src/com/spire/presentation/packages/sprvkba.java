package com.spire.presentation.packages;

public class sprvkba {
   private final sprwvn spr_u203C_;
   private boolean spr_u201D_ = false;
   private final sprwvn spr_u2031_;

   public sprvkba() {
      this.spr_u203C_ = new sprwvn();
      this.spr_u2031_ = new sprwvn();
   }

   public sprsuja[] spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      Object[] a;
      sprsuja[] asprsuja1 = new sprsuja[(a = this.spr_u203C_.toArray()).length];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int ax;
      for (int j = ax = 0; j < a.length; j = ax) {
         int k = ax;
         sprsuja sprsuja = (sprsuja)a[ax];
         ax++;
         asprsuja[k] = sprsuja;
      }

      return asprsuja;
   }

   public boolean spr_u257D__u322D__u20DF_/* $VF was: spr╽㈭⃟ */() {
      return this.spr_u201D_;
   }

   public void spr_u232E__u322D__u20DF_/* $VF was: spr⌮㈭⃟ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public int[] spr_u215F__u253A_/* $VF was: spr⅟┺ */() {
      int[] aint1 = new int[this.spr_u2031_.size()];
      int l = 1;
      int[] aint = aint1;

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         int k = a;
         l = (Integer)this.spr_u2031_.get(a);
         a++;
         aint[k] = l;
      }

      return aint;
   }

   public void spr_u2339__u322D__u20DF_/* $VF was: spr⌹㈭⃟ */(sprsuja sprsuja, int i) {
      this.spr_u203C_.add(sprsuja);
      this.spr_u2031_.add(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = 1 << 3 ^ 2;
      int l1 = (3 ^ 5) << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
