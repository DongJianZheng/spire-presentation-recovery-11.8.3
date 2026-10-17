package com.spire.presentation.packages;

@sprtea
public abstract class sprlep {
   private Thread spr_u2031_;

   public void spr_u25D1__u2018_/* $VF was: spr◑‘ */() {
      this.spr_u2031_ = new Thread(new sproqp(this));
      this.spr_u2031_.start();
   }

   public void spr_u2538__u251F_/* $VF was: spr┸┟ */() {
      if (this.spr_u2031_ != null) {
         try {
            this.spr_u2031_.join();
            return;
         } catch (InterruptedException interruptedexception) {
            interruptedexception.printStackTrace();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
      int i2 = 4 << 4 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public abstract void spr_u2122__u251F_/* $VF was: spr™┟ */();

   public boolean spr_u21AE__u251F_/* $VF was: spr↮┟ */() {
      return this.spr_u2031_.isAlive();
   }
}
