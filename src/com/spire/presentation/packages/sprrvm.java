package com.spire.presentation.packages;

public class sprrvm {
   private sprco[] spr_u2020_;
   private boolean spr_u2026_;
   public static final sprco[] spr_u203C_;
   private static final int spr_u201D_ = 10;
   private int spr_u2031_;

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_;
   }

   public void spr_u2153__u2502_/* $VF was: spr⅓│ */(sprco sprco) {
      if (null == sprco) {
         throw new NullPointerException(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000egEgDgGv\u000e\"JcGlFv\t`L\"GwEn"));
      }

      int i = this.spr_u2020_.length;
      int j;
      boolean flag;
      sprrvm sprrvm;
      if ((j = this.spr_u2031_ + 1) > i) {
         flag = true;
         sprrvm = this;
      } else {
         flag = false;
         sprrvm = this;
      }

      if (flag | sprrvm.spr_u2026_) {
         this.spr_u06E9__u2502_/* $VF was: spr۩│ */(j);
      }

      this.spr_u2020_[this.spr_u2031_] = sprco;
      this.spr_u2031_ = j;
   }

   public sprrvm() {
      this(10);
   }

   public void spr_u3028__u2501_/* $VF was: spr〨━ */(sprco[] asprco) {
      if (null == asprco) {
         throw new NullPointerException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cx0\u007f!e70dt%y*x07&rdy1{("));
      }

      this.spr_uFE3C__u2503_/* $VF was: spr︼┃ */(asprco, sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000em]jLpZ%\tgEgDgGvZ\"JcGlFv\t`L\"GwEn"));
   }

   public sprco[] spr_u2102__u2502_/* $VF was: sprℂ│ */() {
      if (0 == this.spr_u2031_) {
         return spr_u203C_;
      }

      sprco[] asprco1 = new sprco[this.spr_u2031_];
      boolean flag = true;
      sprco[] asprco = asprco1;
      System.arraycopy(this.spr_u2020_, 0, asprco, 0, this.spr_u2031_);
      return asprco;
   }

   public sprrvm(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0-y-c-v(T%g%t-c=0dz1d07*x07&rdy!p%c-a!"));
      }

      sprco[] asprco;
      if (i == 0) {
         asprco = spr_u203C_;
      } else {
         asprco = new sprco[i];
         boolean flag = true;
      }

      this.spr_u2020_ = asprco;
      this.spr_u2031_ = 0;
      this.spr_u2026_ = false;
   }

   public void spr_uFE3B__u2502_/* $VF was: spr︻│ */(sprrvm sprrvm) {
      if (null == sprrvm) {
         throw new NullPointerException(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000em]jLp\u000e\"JcGlFv\t`L\"GwEn"));
      }

      this.spr_uFE3C__u2503_/* $VF was: spr︼┃ */(sprrvm.spr_u2020_, spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cx0\u007f!ec7!{!z!y0ddt%y*x07&rdy1{("));
   }

   public sprco spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= this.spr_u2031_) {
         throw new ArrayIndexOutOfBoundsException(i + sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t<\u0014\"") + this.spr_u2031_);
      } else {
         return this.spr_u2020_[i];
      }
   }

   static {
      sprco[] asprco = new sprco[0];
      boolean flag = true;
      spr_u203C_ = asprco;
   }

   public static sprco[] spr_u2586__u2502_/* $VF was: spr▆│ */(sprco[] asprco) {
      return asprco.length < 1 ? spr_u203C_ : (sprco[])asprco.clone();
   }

   public sprco[] spr_u2122__u2503_/* $VF was: spr™┃ */() {
      if (0 == this.spr_u2031_) {
         return spr_u203C_;
      } else if (this.spr_u2020_.length == this.spr_u2031_) {
         this.spr_u2026_ = true;
         return this.spr_u2020_;
      } else {
         sprco[] asprco1 = new sprco[this.spr_u2031_];
         boolean flag = true;
         sprco[] asprco = asprco1;
         System.arraycopy(this.spr_u2020_, 0, asprco, 0, this.spr_u2031_);
         return asprco;
      }
   }

   private void spr_uFE3C__u2503_(sprco[] arg0, String arg1) {
      int var3;
      if ((var3 = arg0.length) >= 1) {
         int var4 = this.spr_u2020_.length;
         int var5;
         boolean var10000;
         sprrvm var10001;
         if ((var5 = this.spr_u2031_ + var3) > var4) {
            var10000 = true;
            var10001 = this;
         } else {
            var10000 = false;
            var10001 = this;
         }

         if (var10000 | var10001.spr_u2026_) {
            this.spr_u06E9__u2502_(var5);
         }

         int var6 = 0;

         do {
            sprco var7 = arg0[var6];
            if (null == var7) {
               throw new NullPointerException(arg1);
            }

            int var8 = this.spr_u2031_ + var6;
            ++var6;
            this.spr_u2020_[var8] = var7;
         } while(var6 < var3);

         this.spr_u2031_ = var5;
      }
   }

   private void spr_u06E9__u2502_(int arg0) {
      sprco[] var10000 = new sprco[Math.max(this.spr_u2020_.length, arg0 + (arg0 >> 1))];
      boolean var10002 = true;
      sprco[] var4 = var10000;
      System.arraycopy(this.spr_u2020_, 0, var4, 0, this.spr_u2031_);
      this.spr_u2020_ = var4;
      this.spr_u2026_ = false;
   }
}
