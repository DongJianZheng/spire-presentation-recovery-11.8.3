package com.spire.presentation.packages;

public class sprnye {
   private int[] spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   public int[] spr_u250F__u2042_/* $VF was: spr┏⁂ */() {
      return sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2026_);
   }

   public int[] spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201D_);
   }

   public sprnye(int i, int[] aint, int[] aint1, int[] aint2) throws IllegalArgumentException {
      this.spr_u250C__u2042_/* $VF was: spr┌⁂ */(i, aint, aint1, aint2);
   }

   public int spr_u2020__u2042_/* $VF was: spr†⁂ */() {
      return this.spr_u203C_;
   }

   public sprnye(int i) throws IllegalArgumentException {
      if (i <= 10) {
         int[] aint10 = new int[1];
         boolean flag1 = true;
         aint10[0] = 10;
         int[] aint4 = aint10;
         aint10 = new int[1];
         flag1 = true;
         aint10[0] = 3;
         int[] aint6 = aint10;
         aint10 = new int[1];
         flag1 = true;
         aint10[0] = 2;
         int[] aint8 = aint10;
         this.spr_u250C__u2042_/* $VF was: spr┌⁂ */(aint4.length, aint4, aint6, aint8);
      } else if (i <= 20) {
         int[] aint9 = new int[2];
         boolean flag = true;
         aint9[0] = 10;
         aint9[1] = 10;
         int[] aint3 = aint9;
         aint9 = new int[2];
         flag = true;
         aint9[0] = 5;
         aint9[1] = 4;
         int[] aint5 = aint9;
         aint9 = new int[2];
         flag = true;
         aint9[0] = 2;
         aint9[1] = 2;
         int[] aint7 = aint9;
         this.spr_u250C__u2042_/* $VF was: spr┌⁂ */(aint3.length, aint3, aint5, aint7);
      } else {
         int[] aint11 = new int[4];
         boolean flag2 = true;
         aint11[0] = 10;
         aint11[1] = 10;
         aint11[2] = 10;
         aint11[3] = 10;
         int[] aint = aint11;
         aint11 = new int[4];
         flag2 = true;
         aint11[0] = 9;
         aint11[1] = 9;
         aint11[2] = 9;
         aint11[3] = 3;
         int[] aint1 = aint11;
         aint11 = new int[4];
         flag2 = true;
         aint11[0] = 2;
         aint11[1] = 2;
         aint11[2] = 2;
         aint11[3] = 2;
         int[] aint2 = aint11;
         this.spr_u250C__u2042_/* $VF was: spr┌⁂ */(aint.length, aint, aint1, aint2);
      }
   }

   public int[] spr_u3027__u2042_/* $VF was: spr〧⁂ */() {
      return sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);
   }

   private void spr_u250C__u2042_(int arg0, int[] arg1, int[] arg2, int[] arg3) throws IllegalArgumentException {
      boolean var5 = true;
      String var6 = "";
      this.spr_u203C_ = arg0;
      if (this.spr_u203C_ != arg2.length || this.spr_u203C_ != arg1.length || this.spr_u203C_ != arg3.length) {
         var5 = false;
         var6 = sprpaz.spr_u2156__u201C_("\u0014J$\\1A\"P$@aT V I$P$V2A5\u0004'K3I P");
      }

      int var7;
      for(int var10000 = var7 = 0; var10000 < this.spr_u203C_; var10000 = var7) {
         if (arg3[var7] < 2 || (arg1[var7] - arg3[var7]) % 2 != 0) {
            var5 = false;
            var6 = sprmye.spr_u2156__u201C_("\u0007=?!7o .\".=*$*\"o\u001box\u0004pqmobo1!4o\u0018b\u001bo595!p=5>%&\"*4fq");
         }

         if (arg1[var7] < 4 || arg2[var7] < 2) {
            var5 = false;
            var6 = sprpaz.spr_u2156__u201C_("\u0016V.J&\u00041E3E,A5A3\u0004\t\u0004.VaSa\f\t\u0004\u007f\u0004r\u0004 J%\u00046\u0004\u007f\u0004p\u00043A0Q(V$@h\u0005");
         }

         ++var7;
      }

      if (var5) {
         this.spr_u2026_ = sproze.spr_u2247__u2021_(arg1);
         this.spr_u2031_ = sproze.spr_u2247__u2021_(arg2);
         this.spr_u201D_ = sproze.spr_u2247__u2021_(arg3);
      } else {
         throw new IllegalArgumentException(var6);
      }
   }
}
