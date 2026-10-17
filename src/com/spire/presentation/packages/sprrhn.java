package com.spire.presentation.packages;

@sprtea
public class sprrhn {
   private short[] spr_u2020_;
   private int[] spr_u2026_;
   private int[] spr_u203C_;
   private short[] spr_u201D_;
   private short[] spr_u2031_;

   @sprtea
   public short[] spr_u2501__u2507_/* $VF was: spr━┇ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public int[] spr_u25A4__u2506_/* $VF was: spr▤┆ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public int[] spr_u2440__u2506_/* $VF was: spr⑀┆ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 3 ^ 3;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag1 = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      boolean flag = true;
      int l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public sprrhn(int[] aint, short[] ashort, int[] aint1, short[] ashort1, short[] ashort2) {
      this.spr_u203C_ = aint;
      this.spr_u201D_ = ashort;
      this.spr_u2026_ = aint1;
      this.spr_u2020_ = ashort2;
      this.spr_u2031_ = ashort1;
   }

   @sprtea
   public short[] spr_u233A__u2506_/* $VF was: spr⌺┆ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public short[] spr_u2508__u2507_/* $VF was: spr┈┇ */() {
      return this.spr_u201D_;
   }
}
