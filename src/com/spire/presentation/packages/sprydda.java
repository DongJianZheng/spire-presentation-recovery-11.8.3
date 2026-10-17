package com.spire.presentation.packages;

public class sprydda extends sprndda {
   public sprhdda spr_u2020_;
   public boolean spr_u2026_ = false;
   public byte spr_u203C_;
   public boolean[] spr_u201D_;
   public boolean spr_u2031_ = false;

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = false;
      this.spr_u2031_ = false;
   }

   @Override
   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      this.spr_u254B__u215C_/* $VF was: spr╋⅜ */(abyte, i, j, achar, k);
      int i1 = 0;

      int j1;
      for (int i2 = j1 = i; i2 < i + j; i2 = ++j1) {
         if (this.spr_u2031_) {
            byte b1 = abyte[j1];
            int k1 = this.spr_u2546__u215B_/* $VF was: spr╆⅛ */(this.spr_u203C_, b1);
            int k2 = k++;
            char c2 = (char)this.spr_u2020_.spr_u2042_[k1];
            i1++;
            achar[k2] = c2;
            this.spr_u2031_ = false;
         } else {
            byte b0 = abyte[j1];
            if (this.spr_u201D_[b0 & 0xFF]) {
               this.spr_u2031_ = true;
               this.spr_u203C_ = b0;
            } else {
               int l1 = this.spr_u2546__u215B_/* $VF was: spr╆⅛ */((byte)0, b0);
               int j2 = k++;
               char c0 = (char)this.spr_u2020_.spr_u2042_[l1];
               i1++;
               achar[j2] = c0;
            }
         }
      }

      if (l) {
         if (this.spr_u2031_) {
            char c1 = (char)this.spr_u2020_.spr_u2042_[this.spr_u2546__u215B_/* $VF was: spr╆⅛ */((byte)0, this.spr_u203C_)];
            i1++;
            achar[k] = c1;
         }

         this.spr_u2031_ = this.spr_u2026_ = false;
      }

      return i1;
   }

   public void spr_u254B__u215C_/* $VF was: spr╋⅜ */(byte[] abyte, int i, int j, char[] achar, int k) {
      if (abyte == null) {
         throw new sprkyja(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0003\u0014\u001f\u0013"));
      }

      if (achar == null) {
         throw new sprkyja(sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u000eE\u0014W"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j < 0 || i + j > abyte.length) {
            throw new sprawja(sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001fP\u0003g\tQ\bP"));
         } else if (k < 0 || k > achar.length) {
            throw new sprawja(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0012\u0001\b)\u0014\u0004\u001f\u0018"));
         }
      } else {
         throw new sprawja(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0003\u0014\u001f)\u0014\u0004\u001f\u0018"));
      }
   }

   public sprydda(sprhdda sprhdda, boolean[] aboolean) {
      this.spr_u2020_ = sprhdda;
      this.spr_u201D_ = aboolean;
   }

   public void spr_u233A__u215C_/* $VF was: spr⌺⅜ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001fP\u0003W"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j < 0 || j > abyte.length - i) {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      this.spr_u233A__u215C_/* $VF was: spr⌺⅜ */(abyte, i, j);
      int l = 0;

      int i1;
      for (int j1 = i1 = i; j1 < i + j; j1 = ++i1) {
         if (this.spr_u2026_) {
            l++;
            this.spr_u2026_ = false;
         } else {
            byte b0 = abyte[i1];
            if (this.spr_u201D_[b0 & 0xFF]) {
               this.spr_u2026_ = true;
            } else {
               l++;
            }
         }
      }

      if (k) {
         if (this.spr_u2026_) {
            l++;
         }

         this.spr_u2031_ = this.spr_u2026_ = false;
      }

      return l;
   }

   private int spr_u2546__u215B_(byte arg0, byte arg1) {
      return (arg0 & 255) << 8 | arg1 & 255;
   }
}
