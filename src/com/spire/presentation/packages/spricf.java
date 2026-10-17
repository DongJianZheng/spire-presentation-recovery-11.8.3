package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcxp;
import com.spire.presentation.packages.sprdtq;
import com.spire.presentation.packages.sprexe;
import com.spire.presentation.packages.sprfhf;
import com.spire.presentation.packages.sprnhf;
import com.spire.presentation.packages.sprydf;
import java.security.SecureRandom;

public class spricf {
   public static final char spr_u2026_ = 'I';
   private int spr_u203C_;
   private sprnhf spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public int hashCode() {
      int i = this.spr_u201D_.hashCode();

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = j) {
         i = i * 31 + this.spr_u2031_[j++];
      }

      return i;
   }

   public spricf[] spr_u2586__u222E_/* $VF was: spr▆∮ */(spricf spricf) {
      int i = spricf.spr_u203C_ >> 1;
      int[] aint = spr_u2020__u2020_/* $VF was: spr†† */(spricf.spr_u2031_);
      int[] aint1 = this.spr_u2531__u2020_/* $VF was: spr┱† */(this.spr_u2031_, spricf.spr_u2031_);
      int[] aint7 = new int[1];
      boolean flag = true;
      aint7[0] = 0;
      int[] aint2 = aint7;
      int[] aint3 = new int[]{1};

      for (int[] aint6 = aint1; spr_u322B__u20E1__u2021_/* $VF was: spr㈫⃡‡ */(aint6) > i; aint6 = aint1) {
         int[][] aint4 = this.spr_u203C__u2020_/* $VF was: spr‼† */(aint, aint1);
         aint = aint1;
         aint1 = aint4[1];
         int[] aint5 = this.spr_u2013__u2020_/* $VF was: spr–† */(aint2, this.spr_u2526__u2020_/* $VF was: spr┦† */(aint4[0], aint3, spricf.spr_u2031_));
         aint2 = aint3;
         aint3 = aint5;
      }

      spricf[] aspricf = new spricf[2];
      flag = true;
      boolean flag1 = false;
      aspricf[0] = new spricf(this.spr_u201D_, aint1);
      aspricf[1] = new spricf(this.spr_u201D_, aint3);
      return aspricf;
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'mhQ~ShPn\\k\u001dhKbO'"))
         .append(this.spr_u201D_.toString())
         .append(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bo;"))
         .toString();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         StringBuilder stringbuilder = new StringBuilder()
            .insert(0, s)
            .append(this.spr_u201D_.spr_u215B__u2020_/* $VF was: spr⅛† */(this.spr_u2031_[i]))
            .append(sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("dY"))
            .append(i);
         i++;
         s = stringbuilder.append("+").toString();
      }

      return new StringBuilder().insert(0, s).append(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n")).toString();
   }

   public spricf spr_u2242__u2020_/* $VF was: spr≂† */(int i) {
      int[] aint2 = new int[i + 1];
      boolean flag = true;
      int[] aint = aint2;
      aint[i] = 1;
      int[] aint1 = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u2031_, aint);
      return new spricf(this.spr_u201D_, aint1);
   }

   public spricf(sprnhf sprnhf, int i) {
      this.spr_u201D_ = sprnhf;
      this.spr_u203C_ = i;
      int[] aint = new int[i + 1];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2031_[i] = 1;
   }

   public spricf(sprexe sprexe) {
      this(sprexe.spr_u2580__u2020_/* $VF was: spr▀† */(), sprexe.spr_u2242__u2046_/* $VF was: spr≂⁆ */());
   }

   public spricf spr_u25A9__u222D_/* $VF was: spr▩∭ */(spricf spricf) {
      int[] aint = this.spr_u3004__u2021_/* $VF was: spr〄‡ */(this.spr_u2031_, spricf.spr_u2031_);
      return new spricf(this.spr_u201D_, aint);
   }

   public spricf spr_u2588__u2020_/* $VF was: spr█† */(int i) {
      if (!this.spr_u201D_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(i)) {
         throw new ArithmeticException(
            sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("IRs\u001dfS'XkXjXiI'Ra\u001dsUb\u001daTiTsX'[nXkY'IoTt\u001dwRkDiRjTfQ'Tt\u001dcXaTiXc\u001dhKbO)")
         );
      }

      int[] aint = this.spr_u244A__u2020_/* $VF was: spr⑊† */(this.spr_u2031_, i);
      return new spricf(this.spr_u201D_, aint);
   }

   public spricf[] spr_u25A1__u222E_/* $VF was: spr□∮ */(spricf spricf) {
      int[][] aint = this.spr_u203C__u2020_/* $VF was: spr‼† */(this.spr_u2031_, spricf.spr_u2031_);
      spricf[] aspricf = new spricf[2];
      boolean flag = true;
      boolean flag1 = false;
      aspricf[0] = new spricf(this.spr_u201D_, aint[0]);
      aspricf[1] = new spricf(this.spr_u201D_, aint[1]);
      return aspricf;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (spricf spricf = this; spricf.spr_u201D_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         spricf = this;
      }

      byte[] abyte1 = new byte[this.spr_u2031_.length * i];
      byte b3 = 1;
      byte[] abyte = abyte1;
      i = 0;

      int j;
      byte b1;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = i++;
            b3 = (byte)(this.spr_u2031_[j] >>> b1);
            b1 += 8;
            abyte[l] = b3;
         }
      }

      return abyte;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof spricf) {
         spricf spricf = (spricf)object;
         return this.spr_u201D_.equals(spricf.spr_u201D_) && this.spr_u203C_ == spricf.spr_u203C_ && spr_u250D__u2020_/* $VF was: spr┍† */(this.spr_u2031_, spricf.spr_u2031_);
      } else {
         return false;
      }
   }

   public spricf(sprnhf sprnhf, byte[] abyte) {
      super();
      sprnhf sprnhfx = sprnhf;
      this.spr_u201D_ = sprnhf;
      byte b0 = 8;

      int i;
      for (i = 1; sprnhfx.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprnhfx = sprnhf;
      }

      if (abyte.length % i != 0) {
         throw new IllegalArgumentException(
            sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\nC=^=\u000boS6E*\u0011.C=P6\u0011&Bo_ EoT!R U*UoA ]6_ \\&P#\u0011 G*CoV&G*_oW&_&E*\u0011)X*]+\u0011\bw}\\")
         );
      }

      int[] aint = new int[abyte.length / i];
      int i1 = 1;
      this.spr_u2031_ = aint;
      i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         byte b1;
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = this.spr_u2031_[j];
            i1 = abyte[i] & 255;
            i++;
            l ^= i1 << b1;
            b1 += 8;
            this.spr_u2031_[j] = l;
         }

         if (!this.spr_u201D_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(this.spr_u2031_[j])) {
            throw new IllegalArgumentException(
               sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'xuOhO=\u001deDsX'\\uOfD'Tt\u001diRs\u001dbSdRcXc\u001dwRkDiRjTfQ'RqXu\u001d`TqXi\u001daTiTsX'[nXkY'zA\u000fj")
            );
         }
      }

      if (this.spr_u2031_.length != 1 && this.spr_u2031_[this.spr_u2031_.length - 1] == 0) {
         throw new IllegalArgumentException(
            sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\nC=^=\u000boS6E*\u0011.C=P6\u0011&Bo_ EoT!R U*UoA ]6_ \\&P#\u0011 G*CoV&G*_oW&_&E*\u0011)X*]+\u0011\bw}\\")
         );
      }

      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public spricf spr_u258D__u222D_/* $VF was: spr▍∭ */(spricf spricf) {
      int[] aint = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u2031_, spricf.spr_u2031_);
      return new spricf(this.spr_u201D_, aint);
   }

   public spricf(sprnhf sprnhf, int[] aint) {
      this.spr_u201D_ = sprnhf;
      this.spr_u2031_ = spr_u2020__u2020_/* $VF was: spr†† */(aint);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public spricf spr_u2592__u2021_/* $VF was: spr▒‡ */(int i) {
      int[] aint = spr_u2247__u2020_/* $VF was: spr≇† */(this.spr_u2031_, i);
      return new spricf(this.spr_u201D_, aint);
   }

   public int spr_u2528_/* $VF was: spr┨ */() {
      int i = this.spr_u2031_.length - 1;
      return this.spr_u2031_[i] == 0 ? -1 : i;
   }

   public void spr_u2546__u222D_/* $VF was: spr╆∭ */(spricf spricf) {
      this.spr_u2031_ = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u2031_, spricf.spr_u2031_);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public int spr_u2243__u2020_/* $VF was: spr≃† */(int i) {
      return i >= 0 && i <= this.spr_u203C_ ? this.spr_u2031_[i] : 0;
   }

   public spricf(sprnhf sprnhf, int i, char j, SecureRandom securerandom) {
      this.spr_u201D_ = sprnhf;
      switch (j) {
         case 73:

            this.spr_u2031_ = this.spr_u2514__u2020_/* $VF was: spr└† */(i, securerandom);
            this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
            return;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'xuOhO=\u001dsDwX'"))
                  .append((char)j)
                  .append(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011&Bo_ EoU*W&_*UoW Cov\t\u0003<\\.]#\\\u001f^#H!^\"X.]"))
                  .toString()
            );
      }
   }

   public spricf(sprnhf sprnhf) {
      this.spr_u201D_ = sprnhf;
      this.spr_u203C_ = -1;
      int[] aint = new int[1];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   public spricf spr_u25D1__u222D_/* $VF was: spr◑∭ */(spricf spricf) {
      int[] aint = this.spr_u2531__u2020_/* $VF was: spr┱† */(this.spr_u2031_, spricf.spr_u2031_);
      return new spricf(this.spr_u201D_, aint);
   }

   public spricf spr_u2594__u222D_/* $VF was: spr▔∭ */(spricf spricf) {
      int[] aint = this.spr_u2031__u2020_/* $VF was: spr‱† */(new int[]{1}, this.spr_u2031_, spricf.spr_u2031_);
      return new spricf(this.spr_u201D_, aint);
   }

   public spricf spr_u2328__u222E_/* $VF was: spr⌨∮ */(spricf spricf) {
      int[] aint;
      int[] aint3 = aint = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);

      int[] aint1;
      for (int[] aint2 = aint1 = this.spr_u2526__u2020_/* $VF was: spr┦† */(aint3, aint3, spricf.spr_u2031_);
         !spr_u250D__u2020_/* $VF was: spr┍† */(aint2, this.spr_u2031_);
         aint2 = aint1 = this.spr_u2526__u2020_/* $VF was: spr┦† */(aint, aint, spricf.spr_u2031_)
      ) {
         aint = spr_u2020__u2020_/* $VF was: spr†† */(aint1);
      }

      return new spricf(this.spr_u201D_, aint);
   }

   public int spr_u233C__u2020_/* $VF was: spr⌼† */() {
      return this.spr_u203C_ == -1 ? 0 : this.spr_u2031_[this.spr_u203C_];
   }

      public com.spire.presentation.packages.spricf spr_u2541__u222D_(com.spire.presentation.packages.spricf arg0, com.spire.presentation.packages.spricf arg1) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spricf)(this)).spr_u2031_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.spricf)(arg0)).spr_u2031_;
      int[] recoveredValue2 = ((com.spire.presentation.packages.spricf)(arg1)).spr_u2031_;
      int[] recoveredValue3 = this.spr_u2031__u2020_((int[])(recoveredValue0), (int[])(recoveredValue1), (int[])(recoveredValue2));
      int[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spricf recoveredValue7 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((((com.spire.presentation.packages.spricf)(this)).spr_u201D_)), (int[])(recoveredValue4));
      return (com.spire.presentation.packages.spricf)(recoveredValue7);
   }


   public void spr_u2515__u2020_/* $VF was: spr┕† */(int i) {
      if (!this.spr_u201D_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(i)) {
         throw new ArithmeticException(
            sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("IRs\u001dfS'XkXjXiI'Ra\u001dsUb\u001daTiTsX'[nXkY'IoTt\u001dwRkDiRjTfQ'Tt\u001dcXaTiXc\u001dhKbO)")
         );
      }

      this.spr_u2031_ = this.spr_u244A__u2020_/* $VF was: spr⑊† */(this.spr_u2031_, i);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public spricf spr_u257B__u222E_/* $VF was: spr╻∮ */(spricf[] aspricf) {
      int i;
      int[] aint2 = new int[i = aspricf.length];
      int i2 = 1;
      int[] aint = aint2;
      aint2 = new int[i];
      i2 = 1;
      int[] aint1 = aint2;

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2031_.length; i1 = j) {
         int l1 = j;
         i2 = this.spr_u201D_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(this.spr_u2031_[j], this.spr_u2031_[j]);
         j++;
         aint1[l1] = i2;
      }

      int k;
      for (int j1 = j = 0; j1 < i; j1 = ++j) {
         for (int k1 = k = 0; k1 < i; k1 = ++k) {
            if (j < aspricf[k].spr_u2031_.length) {
               int l = this.spr_u201D_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aspricf[k].spr_u2031_[j], aint1[k]);
               aint[j] = this.spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(aint[j], l);
            }
         }
      }

      return new spricf(this.spr_u201D_, aint);
   }

   public com.spire.presentation.packages.spricf spr_u215B__u222D_(com.spire.presentation.packages.spricf arg0) {
      int[] recoveredValue0 = this.spr_u2031_;
      int[] recoveredValue1 = arg0.spr_u2031_;
      int[] recoveredValue2 = this.spr_u2120__u2021_((int[])(recoveredValue0), (int[])(recoveredValue1));
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.spricf recoveredValue6 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((this.spr_u201D_)), (int[])(recoveredValue3));
      return (com.spire.presentation.packages.spricf)(recoveredValue6);
   }

      public com.spire.presentation.packages.spricf spr_u250E__u222E_(com.spire.presentation.packages.spricf arg0, com.spire.presentation.packages.spricf arg1) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spricf)(this)).spr_u2031_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.spricf)(arg0)).spr_u2031_;
      int[] recoveredValue2 = ((com.spire.presentation.packages.spricf)(arg1)).spr_u2031_;
      int[] recoveredValue3 = this.spr_u2526__u2020_((int[])(recoveredValue0), (int[])(recoveredValue1), (int[])(recoveredValue2));
      int[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spricf recoveredValue7 = new com.spire.presentation.packages.spricf((com.spire.presentation.packages.sprnhf)((((com.spire.presentation.packages.spricf)(this)).spr_u201D_)), (int[])(recoveredValue4));
      return (com.spire.presentation.packages.spricf)(recoveredValue7);
   }


   public spricf(spricf spricf) {
      this.spr_u201D_ = spricf.spr_u201D_;
      this.spr_u203C_ = spricf.spr_u203C_;
      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(spricf.spr_u2031_);
   }

   public spricf spr_u244A__u222E_/* $VF was: spr⑊∮ */(spricf[] aspricf) {
      int i;
      int[] aint1 = new int[i = aspricf.length];
      int i2 = 1;
      int[] aint = aint1;

      int j;
      int k;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         for (int j1 = k = 0; j1 < i; j1 = ++k) {
            if (j < aspricf[k].spr_u2031_.length && k < this.spr_u2031_.length) {
               int l = this.spr_u201D_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aspricf[k].spr_u2031_[j], this.spr_u2031_[k]);
               aint[j] = this.spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(aint[j], l);
            }
         }
      }

      for (int k1 = j = 0; k1 < i; k1 = j) {
         int l1 = j;
         i2 = this.spr_u201D_.spr_u21A0__u2046_/* $VF was: spr↠⁆ */(aint[j]);
         j++;
         aint[l1] = i2;
      }

      return new spricf(this.spr_u201D_, aint);
   }

   public int spr_u2589__u2021_/* $VF was: spr▉‡ */(int i) {
      int j = this.spr_u2031_[this.spr_u203C_];

      int k;
      for (int l = k = this.spr_u203C_ - 1; l >= 0; l = k) {
         j = this.spr_u201D_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(j, i) ^ this.spr_u2031_[k--];
      }

      return j;
   }

   private static int[] spr_u2020__u2020_(int[] arg0) {
      int var1;
      if ((var1 = spr_u322B__u20E1__u2021_(arg0)) == -1) {
         int[] var3 = new int[1];
         boolean var4 = true;
         return var3;
      } else if (arg0.length == var1 + 1) {
         return sprydf.spr_u2247__u2021_(arg0);
      } else {
         int[] var10000 = new int[var1 + 1];
         boolean var10002 = true;
         int[] var2 = var10000;
         System.arraycopy(arg0, 0, var2, 0, var1 + 1);
         return var2;
      }
   }

   private static int spr_u322B__u20E1__u2021_(int[] arg0) {
      int var1;
      for(int var10000 = var1 = arg0.length - 1; var10000 >= 0 && arg0[var1] == 0; var10000 = var1) {
         --var1;
      }

      return var1;
   }

   private static boolean spr_u250D__u2020_(int[] arg0, int[] arg1) {
      int var2 = spr_u322B__u20E1__u2021_(arg0);
      int var3 = spr_u322B__u20E1__u2021_(arg1);
      if (var2 != var3) {
         return false;
      } else {
         int var4;
         for(int var10000 = var4 = 0; var10000 <= var2; var10000 = var4) {
            if (arg0[var4] != arg1[var4]) {
               return false;
            }

            ++var4;
         }

         return true;
      }
   }

   private void spr_u2590__u2021_() {
      this.spr_u203C_ = this.spr_u2031_.length - 1;

      for(spricf var10000 = this; var10000.spr_u203C_ >= 0 && this.spr_u2031_[this.spr_u203C_] == 0; --this.spr_u203C_) {
         var10000 = this;
      }

   }

   private int[] spr_u2526__u2020_(int[] arg0, int[] arg1, int[] arg2) {
      return this.spr_u2531__u2020_(this.spr_u3004__u2021_(arg0, arg1), arg2);
   }

   private int[] spr_u2013__u2020_(int[] arg0, int[] arg1) {
      int[] var3;
      int[] var4;
      int[] var6;
      if (arg0.length < arg1.length) {
         var6 = new int[arg1.length];
         boolean var10002 = true;
         var3 = var6;
         System.arraycopy(arg1, 0, var3, 0, arg1.length);
         var6 = var4 = arg0;
      } else {
         var6 = new int[arg0.length];
         boolean var9 = true;
         var3 = var6;
         System.arraycopy(arg0, 0, var3, 0, arg0.length);
         var6 = var4 = arg1;
      }

      int var5;
      for(int var8 = var5 = var6.length - 1; var8 >= 0; var8 = var5) {
         int var10001 = var5;
         int var10 = this.spr_u201D_.spr_u257D__u2020_(var3[var5], var4[var5]);
         --var5;
         var3[var10001] = var10;
      }

      return var3;
   }

   private int[] spr_u2531__u2020_(int[] arg0, int[] arg1) {
      int var3;
      if ((var3 = spr_u322B__u20E1__u2021_(arg1)) == -1) {
         throw new ArithmeticException(sprdtq.spr_u2156__u201C_("\u000bX9X<X _oS6\u00115T=^"));
      } else {
         int[] var10000 = new int[arg0.length];
         boolean var10002 = true;
         int[] var4 = var10000;
         int var5 = spr_u25A7__u2020_(arg1);
         var5 = this.spr_u201D_.spr_u232C__u2042_(var5);
         System.arraycopy(arg0, 0, var4, 0, var4.length);

         for(int var9 = var3; var9 <= spr_u322B__u20E1__u2021_(var4); var9 = var3) {
            int var7 = this.spr_u201D_.spr_u253E__u2046_(spr_u25A7__u2020_(var4), var5);
            var4 = this.spr_u2013__u2020_(this.spr_u244A__u2020_(spr_u2247__u2020_(arg1, spr_u322B__u20E1__u2021_(var4) - var3), var7), var4);
         }

         return var4;
      }
   }

   private int[][] spr_u203C__u2020_(int[] arg0, int[] arg1) {
      int recoveredValue0 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(arg1));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(arg0));
      int recoveredValue3 = (recoveredValue2 + 1);
      int recoveredValue4 = recoveredValue3;
      if (!(recoveredValue1 != -1)) {
         java.lang.ArithmeticException recoveredValue8 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprcxp.spr_u2156__u201C_((java.lang.String)(("CTqTtThS'_~\u001d}XuR)"))))));
         throw recoveredValue8;
      }
      int[][] recoveredValue9 = new int[2][];
      int[][] recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = new int[1];
      ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue11;
      int[] recoveredValue12 = new int[recoveredValue4];
      ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue12;
      int recoveredValue13 = com.spire.presentation.packages.spricf.spr_u25A7__u2020_((int[])(arg1));
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprnhf recoveredValue15 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
      int recoveredValue16 = ((com.spire.presentation.packages.sprnhf)(recoveredValue15)).spr_u232C__u2042_((int)(recoveredValue14));
      int recoveredValue17 = recoveredValue16;
      int[] recoveredValue18 = recoveredValue10[0];
      recoveredValue18[0] = 0;
      int[] recoveredValue19 = recoveredValue10[1];
      int[] recoveredValue20 = recoveredValue10[1];
      int recoveredValue21 = recoveredValue20.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue19), (int)(0), (int)(recoveredValue21));
      int recoveredValue22 = (int)(recoveredValue1);
      looprecoveredValue23: while (true) {
         int[] recoveredValue24 = recoveredValue10[1];
         int recoveredValue25 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(recoveredValue24));
         if (recoveredValue22 > recoveredValue25) {
            return (int[][])(recoveredValue10);
         } else {
            int[] recoveredValue26 = new int[1];
            int[] recoveredValue27 = recoveredValue26;
            com.spire.presentation.packages.sprnhf recoveredValue28 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
            int[] recoveredValue29 = recoveredValue10[1];
            int recoveredValue30 = com.spire.presentation.packages.spricf.spr_u25A7__u2020_((int[])(recoveredValue29));
            int recoveredValue31 = ((com.spire.presentation.packages.sprnhf)(recoveredValue28)).spr_u253E__u2046_((int)(recoveredValue30), (int)(recoveredValue17));
            recoveredValue27[0] = recoveredValue31;
            int recoveredValue32 = recoveredValue27[0];
            int[] recoveredValue33 = this.spr_u244A__u2020_((int[])(arg1), (int)(recoveredValue32));
            int[] recoveredValue34 = recoveredValue33;
            int[] recoveredValue35 = recoveredValue10[1];
            int recoveredValue36 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(recoveredValue35));
            int recoveredValue37 = (recoveredValue36 - recoveredValue1);
            int recoveredValue38 = recoveredValue37;
            int[] recoveredValue39 = com.spire.presentation.packages.spricf.spr_u2247__u2020_((int[])(recoveredValue33), (int)(recoveredValue37));
            int[] recoveredValue40 = recoveredValue39;
            int[] recoveredValue41 = com.spire.presentation.packages.spricf.spr_u2247__u2020_((int[])(recoveredValue27), (int)(recoveredValue38));
            int[] recoveredValue42 = recoveredValue41;
            int[] recoveredValue43 = recoveredValue10[0];
            int[] recoveredValue44 = this.spr_u2013__u2020_((int[])(recoveredValue42), (int[])(recoveredValue43));
            ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue44;
            int[] recoveredValue45 = recoveredValue10[1];
            int[] recoveredValue46 = this.spr_u2013__u2020_((int[])(recoveredValue40), (int[])(recoveredValue45));
            ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue46;
            int recoveredValue47 = (int)(recoveredValue1);
            recoveredValue22 = recoveredValue47;
            continue looprecoveredValue23;
         }
      }
   }

   private int[] spr_u3004__u2021_(int[] arg0, int[] arg1) {
      int[] var4;
      int[] var10000;
      if (spr_u322B__u20E1__u2021_(arg0) < spr_u322B__u20E1__u2021_(arg1)) {
         var4 = arg0;
         var10000 = arg1;
      } else {
         var4 = arg1;
         var10000 = arg0;
      }

      int[] var3 = spr_u2020__u2020_(var10000);
      if ((var4 = spr_u2020__u2020_(var4)).length == 1) {
         return this.spr_u244A__u2020_(var3, var4[0]);
      } else {
         int var5 = var3.length;
         int var6 = var4.length;
         var10000 = new int[var5 + var6 - 1];
         boolean var10002 = true;
         if (var6 != var5) {
            var10000 = new int[var6];
            var10002 = true;
            int[] var20 = var10000;
            var10000 = new int[var5 - var6];
            var10002 = true;
            int[] var22 = var10000;
            System.arraycopy(var3, 0, var20, 0, var20.length);
            System.arraycopy(var3, var6, var22, 0, var22.length);
            var20 = this.spr_u3004__u2021_(var20, var4);
            var22 = spr_u2247__u2020_(this.spr_u3004__u2021_(var22, var4), var6);
            return this.spr_u2013__u2020_(var20, var22);
         } else {
            var6 = var5 + 1 >>> 1;
            int var8 = var5 - var6;
            var10000 = new int[var6];
            var10002 = true;
            int[] var9 = var10000;
            var10000 = new int[var6];
            var10002 = true;
            int[] var10 = var10000;
            var10000 = new int[var8];
            var10002 = true;
            int[] var11 = var10000;
            var10000 = new int[var8];
            var10002 = true;
            int[] var12 = var10000;
            System.arraycopy(var3, 0, var9, 0, var9.length);
            System.arraycopy(var3, var6, var11, 0, var11.length);
            System.arraycopy(var4, 0, var10, 0, var10.length);
            System.arraycopy(var4, var6, var12, 0, var12.length);
            int[] var13 = this.spr_u2013__u2020_(var9, var11);
            int[] var14 = this.spr_u2013__u2020_(var10, var12);
            int[] var15 = this.spr_u3004__u2021_(var9, var10);
            int[] var16 = this.spr_u3004__u2021_(var13, var14);
            int[] var17 = this.spr_u3004__u2021_(var11, var12);
            var16 = this.spr_u2013__u2020_(this.spr_u2013__u2020_(var16, var15), var17);
            var17 = spr_u2247__u2020_(var17, var6);
            return this.spr_u2013__u2020_(spr_u2247__u2020_(this.spr_u2013__u2020_(var16, var17), var6), var15);
         }
      }
   }

   private int[] spr_u244A__u2020_(int[] arg0, int arg1) {
      int var3;
      if ((var3 = spr_u322B__u20E1__u2021_(arg0)) != -1 && arg1 != 0) {
         if (arg1 == 1) {
            return sprydf.spr_u2247__u2021_(arg0);
         } else {
            int[] var6 = new int[var3 + 1];
            int var8 = 1;
            int[] var4 = var6;

            int var5;
            for(int var7 = var5 = var3; var7 >= 0; var7 = var5) {
               int var10001 = var5;
               var8 = this.spr_u201D_.spr_u253E__u2046_(arg0[var5], arg1);
               --var5;
               var4[var10001] = var8;
            }

            return var4;
         }
      } else {
         int[] var10000 = new int[1];
         boolean var10002 = true;
         return var10000;
      }
   }

   private int[] spr_u2031__u2020_(int[] arg0, int[] arg1, int[] arg2) {
      int[] var4 = spr_u2020__u2020_(arg2);
      int[] var5 = this.spr_u2531__u2020_(arg1, arg2);
      int[] var10001 = new int[1];
      boolean var10003 = true;
      var10001[0] = 0;
      int[] var6 = var10001;
      int[] var7 = this.spr_u2531__u2020_(arg0, arg2);

      for(int[] var10000 = var5; spr_u322B__u20E1__u2021_(var10000) != -1; var10000 = var5) {
         int[][] var9 = this.spr_u203C__u2020_(var4, var5);
         var4 = spr_u2020__u2020_(var5);
         var5 = spr_u2020__u2020_(var9[1]);
         int[] var8 = this.spr_u2013__u2020_(var6, this.spr_u2526__u2020_(var9[0], var7, arg2));
         var6 = spr_u2020__u2020_(var7);
         var7 = spr_u2020__u2020_(var8);
      }

      int var10 = spr_u25A7__u2020_(var4);
      return this.spr_u244A__u2020_(var6, this.spr_u201D_.spr_u232C__u2042_(var10));
   }

   private static /* synthetic */ int[] spr_u2247__u2020_(int[] arg0, int arg1) {
        int n = spricf.spr_u322B__u20E1__u2021_(arg0);
        if (n == -1) {
            return new int[1];
        }
        int[] nArray = new int[n + arg1 + 1];
        System.arraycopy(arg0, 0, nArray, arg1, n + 1);
        return nArray;
    }

   private static /* synthetic */ int spr_u25A7__u2020_(int[] arg0) {
        int n = spricf.spr_u322B__u20E1__u2021_(arg0);
        if (n == -1) {
            return 0;
        }
        return arg0[n];
    }

   private int[] spr_u2120__u2021_(int[] arg0, int[] arg1) {
      int[] recoveredValue0 = arg0;
      int[] recoveredValue1 = arg1;
      int recoveredValue2 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(recoveredValue0));
      if (recoveredValue2 != -1) {
         int[] recoveredValue3 = (int[])(recoveredValue0);
         int[] recoveredValue4 = (int[])(recoveredValue1);
         int[] recoveredValue5 = (int[])(recoveredValue1);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(recoveredValue5));
            if (recoveredValue7 == -1) {
               com.spire.presentation.packages.sprnhf recoveredValue8 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
               int recoveredValue9 = com.spire.presentation.packages.spricf.spr_u25A7__u2020_((int[])(recoveredValue3));
               int recoveredValue10 = ((com.spire.presentation.packages.sprnhf)(recoveredValue8)).spr_u232C__u2042_((int)(recoveredValue9));
               int recoveredValue11 = recoveredValue10;
               int[] recoveredValue12 = this.spr_u244A__u2020_((int[])(recoveredValue3), (int)(recoveredValue10));
               return (int[])(recoveredValue12);
            } else {
               int[] recoveredValue13 = this.spr_u2531__u2020_((int[])(recoveredValue3), (int[])(recoveredValue4));
               int[] recoveredValue14 = recoveredValue13;
               int recoveredValue15 = recoveredValue4.length;
               int[] recoveredValue16 = new int[recoveredValue15];
               int[] recoveredValue17 = recoveredValue16;
               int recoveredValue18 = recoveredValue17.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue17), (int)(0), (int)(recoveredValue18));
               int recoveredValue19 = recoveredValue14.length;
               int[] recoveredValue20 = new int[recoveredValue19];
               int[] recoveredValue21 = recoveredValue20;
               int recoveredValue22 = recoveredValue21.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue21), (int)(0), (int)(recoveredValue22));
               int[] recoveredValue23 = (int[])(recoveredValue17);
               int[] recoveredValue24 = (int[])(recoveredValue21);
               int[] recoveredValue25 = (int[])(recoveredValue21);
               recoveredValue3 = recoveredValue23;
               recoveredValue4 = recoveredValue24;
               recoveredValue5 = recoveredValue25;
               continue looprecoveredValue6;
            }
         }
      } else {
         return (int[])(recoveredValue1);
      }
   }

   private int[] spr_u2514__u2020_(int arg0, java.security.SecureRandom arg1) {
      int recoveredValue0 = (arg0 + 1);
      int[] recoveredValue1 = new int[recoveredValue0];
      int[] recoveredValue2 = recoveredValue1;
      recoveredValue2[arg0] = 1;
      com.spire.presentation.packages.sprnhf recoveredValue3 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprnhf)(recoveredValue3)).spr_u232E__u2042_((java.security.SecureRandom)(arg1));
      recoveredValue2[0] = recoveredValue4;
      int recoveredValue5 = 1;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= arg0) {
            int recoveredValue9 = (int)(recoveredValue6);
            looprecoveredValue10: while (true) {
               boolean recoveredValue11 = this.spr_u25A6__u2020_((int[])(recoveredValue2));
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  return (int[])(recoveredValue2);
               } else {
                  int recoveredValue12 = com.spire.presentation.packages.sprfhf.spr_u258D__u2020_((java.security.SecureRandom)(arg1), (int)(arg0));
                  int recoveredValue13 = recoveredValue12;
                  if (recoveredValue12 != 0) {
                     com.spire.presentation.packages.sprnhf recoveredValue14 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprnhf)(recoveredValue14)).spr_u258B__u2046_((java.security.SecureRandom)(arg1));
                     recoveredValue2[recoveredValue13] = recoveredValue15;
                     int recoveredValue16 = (int)(recoveredValue13);
                     recoveredValue9 = recoveredValue16;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprnhf recoveredValue17 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
                     int recoveredValue18 = ((com.spire.presentation.packages.sprnhf)(recoveredValue17)).spr_u232E__u2042_((java.security.SecureRandom)(arg1));
                     recoveredValue2[0] = recoveredValue18;
                     int recoveredValue19 = (int)(recoveredValue13);
                     recoveredValue9 = recoveredValue19;
                     continue looprecoveredValue10;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnhf recoveredValue20 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
            int recoveredValue21 = ((com.spire.presentation.packages.sprnhf)(recoveredValue20)).spr_u258B__u2046_((java.security.SecureRandom)(arg1));
            int recoveredValue22 = recoveredValue6 + (1);
            recoveredValue2[recoveredValue6] = recoveredValue21;
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (int)(recoveredValue22);
            recoveredValue6 = recoveredValue23;
            recoveredValue7 = recoveredValue24;
            continue looprecoveredValue8;
         }
      }
   }

   private boolean spr_u25A6__u2020_(int[] arg0) {
      int recoveredValue0 = arg0[0];
      if (recoveredValue0 != 0) {
         int recoveredValue1 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(arg0));
         int recoveredValue2 = (recoveredValue1 >> 1);
         int recoveredValue3 = recoveredValue2;
         int[] recoveredValue4 = new int[2];
         recoveredValue4[0] = 0;
         recoveredValue4[1] = 1;
         int[] recoveredValue5 = recoveredValue4;
         int[] recoveredValue6 = new int[2];
         recoveredValue6[0] = 0;
         recoveredValue6[1] = 1;
         int[] recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprnhf recoveredValue8 = ((com.spire.presentation.packages.spricf)(this)).spr_u201D_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprnhf)(recoveredValue8)).spr_u2528_();
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int[] recoveredValue12 = (int[])(recoveredValue5);
         int recoveredValue13 = (int)(recoveredValue11);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= recoveredValue3) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue16 = (recoveredValue10 - 1);
               int recoveredValue17 = recoveredValue16;
               int[] recoveredValue18 = (int[])(recoveredValue12);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue16);
               looprecoveredValue21: while (true) {
                  if (recoveredValue20 < 0) {
                     int[] recoveredValue22 = com.spire.presentation.packages.spricf.spr_u2020__u2020_((int[])(recoveredValue18));
                     int[] recoveredValue23 = recoveredValue22;
                     int[] recoveredValue24 = this.spr_u2013__u2020_((int[])(recoveredValue23), (int[])(recoveredValue7));
                     int[] recoveredValue25 = this.spr_u2120__u2021_((int[])(recoveredValue24), (int[])(arg0));
                     int[] recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = com.spire.presentation.packages.spricf.spr_u322B__u20E1__u2021_((int[])(recoveredValue25));
                     if (recoveredValue27 == 0) {
                        int recoveredValue28 = recoveredValue13 + (1);
                        int[] recoveredValue29 = (int[])(recoveredValue23);
                        int recoveredValue30 = (int)(recoveredValue28);
                        int recoveredValue31 = (int)(recoveredValue28);
                        recoveredValue12 = recoveredValue29;
                        recoveredValue13 = recoveredValue30;
                        recoveredValue14 = recoveredValue31;
                        continue looprecoveredValue15;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue32 = recoveredValue19 + (-1);
                     int[] recoveredValue33 = this.spr_u2526__u2020_((int[])(recoveredValue18), (int[])(recoveredValue18), (int[])(arg0));
                     int[] recoveredValue34 = recoveredValue33;
                     int[] recoveredValue35 = (int[])(recoveredValue34);
                     int recoveredValue36 = (int)(recoveredValue32);
                     int recoveredValue37 = (int)(recoveredValue32);
                     recoveredValue18 = recoveredValue35;
                     recoveredValue19 = recoveredValue36;
                     recoveredValue20 = recoveredValue37;
                     continue looprecoveredValue21;
                  }
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
