package com.spire.presentation.packages;

public class sprfar {
   private byte spr_u2018_;
   private long spr_u2020_;
   private long spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u2157__u2538_/* $VF was: spr⅗┸ */(int i, int[] aint, int[] aint1) {
      int a;
      int k = a = i + 1;

      while (k < this.spr_u2120__u250D_/* $VF was: spr℠┍ */() && this.spr_u2121__u251E_/* $VF was: spr℡┞ */()[a] == 0) {
         k = ++a;
      }

      if (this.spr_u2121__u251E_/* $VF was: spr℡┞ */().length >= a) {
         aint1[0] = this.spr_u2121__u251E_/* $VF was: spr℡┞ */()[a] - this.spr_u2121__u251E_/* $VF was: spr℡┞ */()[i];
         aint[0] = this.spr_u2121__u251E_/* $VF was: spr℡┞ */()[i] - 1;
      }
   }

   public byte[] spr_u2121__u2538_/* $VF was: spr℡┸ */() {
      return this.spr_u2031_;
   }

   public void spr_u2588__u2538_/* $VF was: spr█┸ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2508__u2538_/* $VF was: spr┈┸ */(int[] aint) {
      this.spr_u203C_ = aint;
   }

   public int[] spr_u2121__u251E_/* $VF was: spr℡┞ */() {
      return this.spr_u203C_;
   }

   public void spr_u2326__u2538_/* $VF was: spr⌦┸ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public void spr_u2328__u2538_/* $VF was: spr⌨┸ */(long i) {
      this.spr_u2020_ = i;
   }

   public int spr_u2120__u250D_/* $VF was: spr℠┍ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 3;
      int i2 = 5 << 3 ^ 3 ^ 5;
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

   public long spr_u2532__u2538_/* $VF was: spr┲┸ */() {
      return this.spr_u2026_;
   }

   public void spr_u2446__u2538_/* $VF was: spr⑆┸ */(long i) {
      this.spr_u2026_ = i;
   }

   public byte spr_u2520__u2538_/* $VF was: spr┠┸ */() {
      return this.spr_u2018_;
   }

   public long spr_u233A__u2538_/* $VF was: spr⌺┸ */() {
      return this.spr_u2020_;
   }

   public void spr_u25CF__u2538_/* $VF was: spr●┸ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }
}
