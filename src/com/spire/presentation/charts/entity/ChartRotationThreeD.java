package com.spire.presentation.charts.entity;

import com.spire.presentation.packages.sprcpba;
import com.spire.presentation.packages.spresba;
import com.spire.presentation.packages.sprfyba;
import com.spire.presentation.packages.sprktba;
import com.spire.presentation.packages.sprmtba;

public class ChartRotationThreeD {
   public spresba spr_u2020_;
   public spresba spr_u2026_;
   private int spr_u203C_ = 30;
   private boolean spr_u201D_ = false;
   private int spr_u2031_ = 100;

   public void spr_u2525__u2026_/* $VF was: spr┥… */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_uFE3B__u3027_/* $VF was: spr︻〧 */(sprktba sprktba) {
      if (this.spr_u2020_ != null) {
         sprktba.spr_u2031_ = this.spr_u2020_;
      }

      if (this.spr_u2026_ != null) {
         sprktba.spr_u00B6_ = this.spr_u2026_;
      }

      sprktba.spr_u201C_ = new sprmtba();
      sprktba.spr_u201C_.spr_u2031_ = this.spr_u203C_;
      sprktba.spr_u2020_ = new sprcpba();
      sprktba.spr_u2020_.spr_u201D_ = this.spr_u201D_;
      if (this.spr_u2031_ != 100) {
         sprktba.spr_u201D_ = new sprfyba();
         sprktba.spr_u201D_.spr_u201D_ = this.spr_u2031_;
      }
   }

   public int isPerspective() {
      return this.spr_u203C_;
   }

   public void setDepth(int i) {
      if (i >= 20 && i <= 2000) {
         this.spr_u2031_ = i;
      }
   }

   public ChartRotationThreeD(sprktba sprktba) {
      if (sprktba != null) {
         this.spr_u2020_ = sprktba.spr_u2031_;
         this.spr_u2026_ = sprktba.spr_u00B6_;
         if (sprktba.spr_u201C_ != null) {
            this.spr_u203C_ = sprktba.spr_u201C_.spr_u2031_;
         }

         if (sprktba.spr_u201D_ != null) {
            this.spr_u2031_ = sprktba.spr_u201D_.spr_u201D_;
         }

         if (sprktba.spr_u2020_ != null) {
            this.spr_u201D_ = sprktba.spr_u2020_.spr_u201D_;
         }
      }
   }

   public void setXDegree(int i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new spresba(true);
      }

      this.spr_u2020_.spr_u201D_ = i;
   }

   public int getXDegree() {
      return this.spr_u2020_ != null ? this.spr_u2020_.spr_u201D_ : 0;
   }

   public int getYDegree() {
      return this.spr_u2026_ != null ? this.spr_u2026_.spr_u201D_ : 0;
   }

   public void setYDegree(int i) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new spresba(false);
      }

      this.spr_u2026_.spr_u201D_ = i;
   }

   public int getDepth() {
      return this.spr_u2031_;
   }

   public boolean spr_u322D__u20DF__u00B6_/* $VF was: spr㈭⃟¶ */() {
      return this.spr_u201D_;
   }

   public void isPerspective(int i) {
      this.spr_u203C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 4;
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 2 ^ 5;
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
