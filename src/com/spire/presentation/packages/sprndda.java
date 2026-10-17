package com.spire.presentation.packages;

@sprrsa
public abstract class sprndda {
   private sprgoha spr_u201D_;
   private sprukha spr_u2031_ = new sprzaia();

   private void spr_u252F__u215C_(byte[] value, int offset, int length) {
      if (value == null) throw new sprkyja();
      if (offset < 0 || offset >= value.length) throw new sprawja();
      if (length < 0 || offset + length > value.length) throw new sprawja();
   }

   private void spr_u2555__u215B_(char[] value, int offset) {
      if (value == null) throw new sprkyja();
      if (offset < 0 || offset >= value.length) throw new sprawja();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   public abstract int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 2 ^ 5;
      int i2 = 4 << 3 ^ 2;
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

   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (k) {
         this.spr_u2504_/* $VF was: spr┄ */();
      }

      return this.spr_u2509__u2019_/* $VF was: spr┉’ */(abyte, i, j);
   }

   public sprukha spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u2031_;
   }

   public void spr_u253C__u215B_/* $VF was: spr┼⅛ */(sprukha sprukha) {
      if (sprukha == null) {
         throw new sprkyja();
      }

      this.spr_u2031_ = sprukha;
      this.spr_u201D_ = null;
   }

   public sprgoha spr_u2339__u215C_/* $VF was: spr⌹⅜ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = this.spr_u2031_.spr_u2018__u2519_/* $VF was: spr‘┙ */();
      }

      return this.spr_u201D_;
   }

   public void spr_u2536__u215C_/* $VF was: spr┶⅜ */(byte[] abyte, int i, int j, char[] achar, int k, int l, boolean i1, int[] aint, int[] aint1, boolean[] aboolean) {
      this.spr_u252F__u215C_/* $VF was: spr┯⅜ */(abyte, i, j);
      this.spr_u2555__u215B_/* $VF was: spr╕⅛ */(achar, k);
      if (l >= 0 && achar.length >= k + l) {
         aint[0] = j;
         int[] aint2 = aint1;

         while (true) {
            aint2[0] = this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, aint[0], (boolean)i1);
            if (aint1[0] <= l) {
               aboolean[0] = aint[0] == j;
               this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, aint[0], achar, k, (boolean)i1);
               return;
            }

            i1 = false;
            aint2 = aint1;
            aint[0] >>= 1;
         }
      } else {
         throw new sprawja(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\rG\u0017e\nS\u000bR"));
      }
   }

   public abstract int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k);

   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      this.spr_u252F__u215C_/* $VF was: spr┯⅜ */(abyte, i, j);
      this.spr_u2555__u215B_/* $VF was: spr╕⅛ */(achar, k);
      if (l) {
         this.spr_u2504_/* $VF was: spr┄ */();
      }

      return this.spr_u2157__u215B_/* $VF was: spr⅗⅛ */(abyte, i, j, achar, k);
   }
}
