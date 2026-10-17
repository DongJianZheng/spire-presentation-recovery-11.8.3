package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdus;
import com.spire.presentation.packages.sprhva;
import com.spire.presentation.packages.sprmpa;
import com.spire.presentation.packages.sprqna;
import com.spire.presentation.packages.spryeo;
import com.spire.presentation.packages.sprzta;
import java.security.SecureRandom;

public class sprxta {
   public static final char spr_u2026_ = 'I';
   private int spr_u203C_;
   private int[] spr_u201D_;
   private sprmpa spr_u2031_;

   public int spr_u2528_/* $VF was: spr┨ */() {
      int i = this.spr_u201D_.length - 1;
      return this.spr_u201D_[i] == 0 ? -1 : i;
   }

   public sprxta spr_u2242__u2020_/* $VF was: spr≂† */(int i) {
      int[] aint2 = new int[i + 1];
      boolean flag = true;
      int[] aint = aint2;
      aint[i] = 1;
      int[] aint1 = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u201D_, aint);
      return new sprxta(this.spr_u2031_, aint1);
   }

   public com.spire.presentation.packages.sprxta spr_u25A0__u2021_(com.spire.presentation.packages.sprxta arg0) {
      int[] recoveredValue0 = this.spr_u201D_;
      int[] recoveredValue1 = arg0.spr_u201D_;
      int[] recoveredValue2 = this.spr_u2120__u2021_((int[])(recoveredValue0), (int[])(recoveredValue1));
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprxta recoveredValue6 = new com.spire.presentation.packages.sprxta((com.spire.presentation.packages.sprmpa)((this.spr_u2031_)), (int[])(recoveredValue3));
      return (com.spire.presentation.packages.sprxta)(recoveredValue6);
   }

   public int spr_u2589__u2021_/* $VF was: spr▉‡ */(int i) {
      int j = this.spr_u201D_[this.spr_u203C_];

      int k;
      for (int l = k = this.spr_u203C_ - 1; l >= 0; l = k) {
         j = this.spr_u2031_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(j, i) ^ this.spr_u201D_[k--];
      }

      return j;
   }

   public sprxta spr_u2588__u2020_/* $VF was: spr█† */(int i) {
      if (!this.spr_u2031_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(i)) {
         throw new ArithmeticException(
            sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "56\u000fy\u001a7[<\u0017<\u0016<\u0015-[6\u001dy\u000f1\u001ey\u001d0\u00150\u000f<[?\u0012<\u0017=[-\u00130\by\u000b6\u0017 \u00156\u00160\u001a5[0\by\u001f<\u001d0\u0015<\u001fy\u0014/\u001e+U"
            )
         );
      }

      int[] aint = this.spr_u244A__u2020_/* $VF was: spr⑊† */(this.spr_u201D_, i);
      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta(sprmpa sprmpa, int[] aint) {
      this.spr_u2031_ = sprmpa;
      this.spr_u201D_ = spr_u2020__u2020_/* $VF was: spr†† */(aint);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public sprxta(sprzta sprzta) {
      this(sprzta.spr_u2580__u2020_/* $VF was: spr▀† */(), sprzta.spr_u2242__u2046_/* $VF was: spr≂⁆ */());
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprxta) {
         sprxta sprxta = (sprxta)object;
         return this.spr_u2031_.equals(sprxta.spr_u2031_) && this.spr_u203C_ == sprxta.spr_u203C_ && spr_u250D__u2020_/* $VF was: spr┍† */(this.spr_u201D_, sprxta.spr_u201D_);
      } else {
         return false;
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (sprxta sprxta = this; sprxta.spr_u2031_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprxta = this;
      }

      byte[] abyte1 = new byte[this.spr_u201D_.length * i];
      byte b3 = 1;
      byte[] abyte = abyte1;
      i = 0;

      int j;
      byte b1;
      for (int k = j = 0; k < this.spr_u201D_.length; k = ++j) {
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = i++;
            b3 = (byte)(this.spr_u201D_[j] >>> b1);
            b1 += 8;
            abyte[l] = b3;
         }
      }

      return abyte;
   }

   public sprxta spr_u251F__u2020_/* $VF was: spr┟† */(sprxta[] asprxta) {
      int i;
      int[] aint2 = new int[i = asprxta.length];
      int i2 = 1;
      int[] aint = aint2;
      aint2 = new int[i];
      i2 = 1;
      int[] aint1 = aint2;

      int j;
      for (int i1 = j = 0; i1 < this.spr_u201D_.length; i1 = j) {
         int l1 = j;
         i2 = this.spr_u2031_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(this.spr_u201D_[j], this.spr_u201D_[j]);
         j++;
         aint1[l1] = i2;
      }

      int k;
      for (int j1 = j = 0; j1 < i; j1 = ++j) {
         for (int k1 = k = 0; k1 < i; k1 = ++k) {
            if (j < asprxta[k].spr_u201D_.length) {
               int l = this.spr_u2031_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(asprxta[k].spr_u201D_[j], aint1[k]);
               aint[j] = this.spr_u2031_.spr_u257D__u2020_/* $VF was: spr╽† */(aint[j], l);
            }
         }
      }

      return new sprxta(this.spr_u2031_, aint);
   }

   public int spr_u233C__u2020_/* $VF was: spr⌼† */() {
      return this.spr_u203C_ == -1 ? 0 : this.spr_u201D_[this.spr_u203C_];
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_.hashCode();

      int j;
      for (int k = j = 0; k < this.spr_u201D_.length; k = j) {
         i = i * 31 + this.spr_u201D_[j++];
      }

      return i;
   }

      public com.spire.presentation.packages.sprxta spr_u2556__u2020_(com.spire.presentation.packages.sprxta arg0, com.spire.presentation.packages.sprxta arg1) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprxta)(this)).spr_u201D_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprxta)(arg0)).spr_u201D_;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprxta)(arg1)).spr_u201D_;
      int[] recoveredValue3 = this.spr_u2526__u2020_((int[])(recoveredValue0), (int[])(recoveredValue1), (int[])(recoveredValue2));
      int[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprxta recoveredValue7 = new com.spire.presentation.packages.sprxta((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.sprxta)(this)).spr_u2031_)), (int[])(recoveredValue4));
      return (com.spire.presentation.packages.sprxta)(recoveredValue7);
   }


   public sprxta(sprxta sprxta) {
      this.spr_u2031_ = sprxta.spr_u2031_;
      this.spr_u203C_ = sprxta.spr_u203C_;
      this.spr_u201D_ = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprxta.spr_u201D_);
   }

   public int spr_u2243__u2020_/* $VF was: spr≃† */(int i) {
      return i >= 0 && i <= this.spr_u203C_ ? this.spr_u201D_[i] : 0;
   }

   public sprxta spr_u2540__u2020_/* $VF was: spr╀† */(sprxta sprxta) {
      int[] aint = this.spr_u3004__u2021_/* $VF was: spr〄‡ */(this.spr_u201D_, sprxta.spr_u201D_);
      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta(sprmpa sprmpa, byte[] abyte) {
      super();
      sprmpa sprmpax = sprmpa;
      this.spr_u2031_ = sprmpa;
      byte b0 = 8;

      int i;
      for (i = 1; sprmpax.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprmpax = sprmpa;
      }

      if (abyte.length % i != 0) {
         throw new IllegalArgumentException(
            sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u001c\t+\u0014+Ay\u0019 \u000f<[8\t+\u001a [0\by\u00156\u000fy\u001e7\u00186\u001f<\u001fy\u000b6\u0017 \u00156\u00160\u001a5[6\r<\ty\u001c0\r<\u0015y\u001d0\u00150\u000f<[?\u0012<\u0017=[\u001e=k\u0016"
            )
         );
      }

      int[] aint = new int[abyte.length / i];
      int i1 = 1;
      this.spr_u201D_ = aint;
      i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u201D_.length; k = ++j) {
         byte b1;
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = this.spr_u201D_[j];
            i1 = abyte[i] & 255;
            i++;
            l ^= i1 << b1;
            b1 += 8;
            this.spr_u201D_[j] = l;
         }

         if (!this.spr_u2031_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(this.spr_u201D_[j])) {
            throw new IllegalArgumentException(
               spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00061T\u0006I\u0006\u001cTD\rR\u0011\u0006\u0015T\u0006G\r\u0006\u001dUTH\u001bRTC\u001aE\u001bB\u0011BTV\u001bJ\rH\u001bK\u001dG\u0018\u0006\u001bP\u0011TTA\u001dP\u0011HT@\u001dH\u001dR\u0011\u0006\u0012O\u0011J\u0010\u00063`FK"
               )
            );
         }
      }

      if (this.spr_u201D_.length != 1 && this.spr_u201D_[this.spr_u201D_.length - 1] == 0) {
         throw new IllegalArgumentException(
            sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u001c\t+\u0014+Ay\u0019 \u000f<[8\t+\u001a [0\by\u00156\u000fy\u001e7\u00186\u001f<\u001fy\u000b6\u0017 \u00156\u00160\u001a5[6\r<\ty\u001c0\r<\u0015y\u001d0\u00150\u000f<[?\u0012<\u0017=[\u001e=k\u0016"
            )
         );
      }

      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

      public com.spire.presentation.packages.sprxta spr_u222C__u2020_(com.spire.presentation.packages.sprxta arg0, com.spire.presentation.packages.sprxta arg1) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprxta)(this)).spr_u201D_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprxta)(arg0)).spr_u201D_;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprxta)(arg1)).spr_u201D_;
      int[] recoveredValue3 = this.spr_u2031__u2020_((int[])(recoveredValue0), (int[])(recoveredValue1), (int[])(recoveredValue2));
      int[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprxta recoveredValue7 = new com.spire.presentation.packages.sprxta((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.sprxta)(this)).spr_u2031_)), (int[])(recoveredValue4));
      return (com.spire.presentation.packages.sprxta)(recoveredValue7);
   }


   public sprxta(sprmpa sprmpa, int i, char j, SecureRandom securerandom) {
      this.spr_u2031_ = sprmpa;
      switch (j) {
         case 73:

            this.spr_u201D_ = this.spr_u2514__u2020_/* $VF was: spr└† */(i, securerandom);
            this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
            return;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00061T\u0006I\u0006\u001cTR\rV\u0011\u0006"))
                  .append((char)j)
                  .append(
                     sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "[0\by\u00156\u000fy\u001f<\u001d0\u0015<\u001fy\u001d6\ty<\u001fI*\u00168\u00175\u0016\t\u00145\u00027\u00144\u00128\u0017"
                     )
                  )
                  .toString()
            );
      }
   }

   public sprxta spr_u2543__u2021_/* $VF was: spr╃‡ */(sprxta sprxta) {
      int[] aint = this.spr_u2531__u2020_/* $VF was: spr┱† */(this.spr_u201D_, sprxta.spr_u201D_);
      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta[] spr_u2503__u2020_/* $VF was: spr┃† */(sprxta sprxta) {
      int[][] aint = this.spr_u203C__u2020_/* $VF was: spr‼† */(this.spr_u201D_, sprxta.spr_u201D_);
      sprxta[] asprxta = new sprxta[2];
      boolean flag = true;
      boolean flag1 = false;
      asprxta[0] = new sprxta(this.spr_u2031_, aint[0]);
      asprxta[1] = new sprxta(this.spr_u2031_, aint[1]);
      return asprxta;
   }

   public sprxta spr_u2592__u2021_/* $VF was: spr▒‡ */(int i) {
      int[] aint = spr_u2247__u2020_/* $VF was: spr≇† */(this.spr_u201D_, i);
      return new sprxta(this.spr_u2031_, aint);
   }

   public void spr_u2515__u2020_/* $VF was: spr┕† */(int i) {
      if (!this.spr_u2031_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(i)) {
         throw new ArithmeticException(
            sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "56\u000fy\u001a7[<\u0017<\u0016<\u0015-[6\u001dy\u000f1\u001ey\u001d0\u00150\u000f<[?\u0012<\u0017=[-\u00130\by\u000b6\u0017 \u00156\u00160\u001a5[0\by\u001f<\u001d0\u0015<\u001fy\u0014/\u001e+U"
            )
         );
      }

      this.spr_u201D_ = this.spr_u244A__u2020_/* $VF was: spr⑊† */(this.spr_u201D_, i);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   public sprxta(sprmpa sprmpa, int i) {
      this.spr_u2031_ = sprmpa;
      this.spr_u203C_ = i;
      int[] aint = new int[i + 1];
      boolean flag = true;
      this.spr_u201D_ = aint;
      this.spr_u201D_[i] = 1;
   }

   public sprxta spr_u2538__u2021_/* $VF was: spr┸‡ */(sprxta sprxta) {
      int[] aint = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u201D_, sprxta.spr_u201D_);
      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta(sprmpa sprmpa) {
      this.spr_u2031_ = sprmpa;
      this.spr_u203C_ = -1;
      int[] aint = new int[1];
      boolean flag = true;
      this.spr_u201D_ = aint;
   }

   public sprxta spr_u2591__u2020_/* $VF was: spr░† */(sprxta[] asprxta) {
      int i;
      int[] aint1 = new int[i = asprxta.length];
      int i2 = 1;
      int[] aint = aint1;

      int j;
      int k;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         for (int j1 = k = 0; j1 < i; j1 = ++k) {
            if (j < asprxta[k].spr_u201D_.length && k < this.spr_u201D_.length) {
               int l = this.spr_u2031_.spr_u253E__u2046_/* $VF was: spr┾⁆ */(asprxta[k].spr_u201D_[j], this.spr_u201D_[k]);
               aint[j] = this.spr_u2031_.spr_u257D__u2020_/* $VF was: spr╽† */(aint[j], l);
            }
         }
      }

      for (int k1 = j = 0; k1 < i; k1 = j) {
         int l1 = j;
         i2 = this.spr_u2031_.spr_u21A0__u2046_/* $VF was: spr↠⁆ */(aint[j]);
         j++;
         aint[l1] = i2;
      }

      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta spr_u257B__u2021_/* $VF was: spr╻‡ */(sprxta sprxta) {
      int[] aint;
      int[] aint3 = aint = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201D_);

      int[] aint1;
      for (int[] aint2 = aint1 = this.spr_u2526__u2020_/* $VF was: spr┦† */(aint3, aint3, sprxta.spr_u201D_);
         !spr_u250D__u2020_/* $VF was: spr┍† */(aint2, this.spr_u201D_);
         aint2 = aint1 = this.spr_u2526__u2020_/* $VF was: spr┦† */(aint, aint, sprxta.spr_u201D_)
      ) {
         aint = spr_u2020__u2020_/* $VF was: spr†† */(aint1);
      }

      return new sprxta(this.spr_u2031_, aint);
   }

   public void spr_u251B__u2020_/* $VF was: spr┛† */(sprxta sprxta) {
      this.spr_u201D_ = this.spr_u2013__u2020_/* $VF was: spr–† */(this.spr_u201D_, sprxta.spr_u201D_);
      this.spr_u2590__u2021_/* $VF was: spr▐‡ */();
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006$I\u0018_\u001aI\u0019O\u0015JTI\u0002C\u0006\u0006"))
         .append(this.spr_u2031_.toString())
         .append(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ayq"))
         .toString();

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         StringBuilder stringbuilder = new StringBuilder()
            .insert(0, s)
            .append(this.spr_u2031_.spr_u215B__u2020_/* $VF was: spr⅛† */(this.spr_u201D_[i]))
            .append(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("-x"))
            .append(i);
         i++;
         s = stringbuilder.append("+").toString();
      }

      return new StringBuilder().insert(0, s).append(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("@")).toString();
   }

   public sprxta spr_u2525__u2020_/* $VF was: spr┥† */(sprxta sprxta) {
      int[] aint = this.spr_u2031__u2020_/* $VF was: spr‱† */(new int[]{1}, this.spr_u201D_, sprxta.spr_u201D_);
      return new sprxta(this.spr_u2031_, aint);
   }

   public sprxta[] spr_u322C__u20DD__u2021_/* $VF was: spr㈬⃝‡ */(sprxta sprxta) {
      int i = sprxta.spr_u203C_ >> 1;
      int[] aint = spr_u2020__u2020_/* $VF was: spr†† */(sprxta.spr_u201D_);
      int[] aint1 = this.spr_u2531__u2020_/* $VF was: spr┱† */(this.spr_u201D_, sprxta.spr_u201D_);
      int[] aint7 = new int[1];
      boolean flag = true;
      aint7[0] = 0;
      int[] aint2 = aint7;
      int[] aint3 = new int[]{1};

      for (int[] aint6 = aint1; spr_u322B__u20E1__u2021_/* $VF was: spr㈫⃡‡ */(aint6) > i; aint6 = aint1) {
         int[][] aint4 = this.spr_u203C__u2020_/* $VF was: spr‼† */(aint, aint1);
         aint = aint1;
         aint1 = aint4[1];
         int[] aint5 = this.spr_u2013__u2020_/* $VF was: spr–† */(aint2, this.spr_u2526__u2020_/* $VF was: spr┦† */(aint4[0], aint3, sprxta.spr_u201D_));
         aint2 = aint3;
         aint3 = aint5;
      }

      sprxta[] asprxta = new sprxta[2];
      flag = true;
      boolean flag1 = false;
      asprxta[0] = new sprxta(this.spr_u2031_, aint1);
      asprxta[1] = new sprxta(this.spr_u2031_, aint3);
      return asprxta;
   }

   private static int[] spr_u2020__u2020_(int[] arg0) {
      int var1;
      if ((var1 = spr_u322B__u20E1__u2021_(arg0)) == -1) {
         int[] var3 = new int[1];
         boolean var4 = true;
         return var3;
      } else if (arg0.length == var1 + 1) {
         return sprhva.spr_u2247__u2021_(arg0);
      } else {
         int[] var10000 = new int[var1 + 1];
         boolean var10002 = true;
         int[] var2 = var10000;
         System.arraycopy(arg0, 0, var2, 0, var1 + 1);
         return var2;
      }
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

   private static int spr_u322B__u20E1__u2021_(int[] arg0) {
      int var1;
      for(int var10000 = var1 = arg0.length - 1; var10000 >= 0 && arg0[var1] == 0; var10000 = var1) {
         --var1;
      }

      return var1;
   }

   private void spr_u2590__u2021_() {
      this.spr_u203C_ = this.spr_u201D_.length - 1;

      for(sprxta var10000 = this; var10000.spr_u203C_ >= 0 && this.spr_u201D_[this.spr_u203C_] == 0; --this.spr_u203C_) {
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
         int var10 = this.spr_u2031_.spr_u257D__u2020_(var3[var5], var4[var5]);
         --var5;
         var3[var10001] = var10;
      }

      return var3;
   }

   private int[] spr_u244A__u2020_(int[] arg0, int arg1) {
      int var3;
      if ((var3 = spr_u322B__u20E1__u2021_(arg0)) != -1 && arg1 != 0) {
         if (arg1 == 1) {
            return sprhva.spr_u2247__u2021_(arg0);
         } else {
            int[] var6 = new int[var3 + 1];
            int var8 = 1;
            int[] var4 = var6;

            int var5;
            for(int var7 = var5 = var3; var7 >= 0; var7 = var5) {
               int var10001 = var5;
               var8 = this.spr_u2031_.spr_u253E__u2046_(arg0[var5], arg1);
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
      return this.spr_u244A__u2020_(var6, this.spr_u2031_.spr_u232C__u2042_(var10));
   }

   private int[] spr_u2531__u2020_(int[] arg0, int[] arg1) {
      int var3;
      if ((var3 = spr_u322B__u20E1__u2021_(arg1)) == -1) {
         throw new ArithmeticException(spryeo.spr_u2156__u201C_("0O\u0002O\u0007O\u001bHTD\r\u0006\u000eC\u0006I"));
      } else {
         int[] var10000 = new int[arg0.length];
         boolean var10002 = true;
         int[] var4 = var10000;
         int var5 = spr_u25A7__u2020_(arg1);
         var5 = this.spr_u2031_.spr_u232C__u2042_(var5);
         System.arraycopy(arg0, 0, var4, 0, var4.length);

         for(int var9 = var3; var9 <= spr_u322B__u20E1__u2021_(var4); var9 = var3) {
            int var7 = this.spr_u2031_.spr_u253E__u2046_(spr_u25A7__u2020_(var4), var5);
            var4 = this.spr_u2013__u2020_(this.spr_u244A__u2020_(spr_u2247__u2020_(arg1, spr_u322B__u20E1__u2021_(var4) - var3), var7), var4);
         }

         return var4;
      }
   }

   private int[][] spr_u203C__u2020_(int[] arg0, int[] arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(arg1));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(arg0));
      int recoveredValue3 = (recoveredValue2 + 1);
      int recoveredValue4 = recoveredValue3;
      if (!(recoveredValue1 != -1)) {
         java.lang.ArithmeticException recoveredValue8 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.spryeo.spr_u2156__u201C_((java.lang.String)(("b\u001dP\u001dU\u001dI\u001a\u0006\u0016_T\\\u0011T\u001b\b"))))));
         throw recoveredValue8;
      }
      int[][] recoveredValue9 = new int[2][];
      int[][] recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = new int[1];
      ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue11;
      int[] recoveredValue12 = new int[recoveredValue4];
      ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue12;
      int recoveredValue13 = com.spire.presentation.packages.sprxta.spr_u25A7__u2020_((int[])(arg1));
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprmpa recoveredValue15 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
      int recoveredValue16 = ((com.spire.presentation.packages.sprmpa)(recoveredValue15)).spr_u232C__u2042_((int)(recoveredValue14));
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
         int recoveredValue25 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(recoveredValue24));
         if (recoveredValue22 > recoveredValue25) {
            return (int[][])(recoveredValue10);
         } else {
            int[] recoveredValue26 = new int[1];
            int[] recoveredValue27 = recoveredValue26;
            com.spire.presentation.packages.sprmpa recoveredValue28 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
            int[] recoveredValue29 = recoveredValue10[1];
            int recoveredValue30 = com.spire.presentation.packages.sprxta.spr_u25A7__u2020_((int[])(recoveredValue29));
            int recoveredValue31 = ((com.spire.presentation.packages.sprmpa)(recoveredValue28)).spr_u253E__u2046_((int)(recoveredValue30), (int)(recoveredValue17));
            recoveredValue27[0] = recoveredValue31;
            int recoveredValue32 = recoveredValue27[0];
            int[] recoveredValue33 = this.spr_u244A__u2020_((int[])(arg1), (int)(recoveredValue32));
            int[] recoveredValue34 = recoveredValue33;
            int[] recoveredValue35 = recoveredValue10[1];
            int recoveredValue36 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(recoveredValue35));
            int recoveredValue37 = (recoveredValue36 - recoveredValue1);
            int recoveredValue38 = recoveredValue37;
            int[] recoveredValue39 = com.spire.presentation.packages.sprxta.spr_u2247__u2020_((int[])(recoveredValue33), (int)(recoveredValue37));
            int[] recoveredValue40 = recoveredValue39;
            int[] recoveredValue41 = com.spire.presentation.packages.sprxta.spr_u2247__u2020_((int[])(recoveredValue27), (int)(recoveredValue38));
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

   private static /* synthetic */ int[] spr_u2247__u2020_(int[] arg0, int arg1) {
        int n = sprxta.spr_u322B__u20E1__u2021_(arg0);
        if (n == -1) {
            return new int[1];
        }
        int[] nArray = new int[n + arg1 + 1];
        System.arraycopy(arg0, 0, nArray, arg1, n + 1);
        return nArray;
    }

   private static /* synthetic */ int spr_u25A7__u2020_(int[] arg0) {
        int n = sprxta.spr_u322B__u20E1__u2021_(arg0);
        if (n == -1) {
            return 0;
        }
        return arg0[n];
    }

   private int[] spr_u2120__u2021_(int[] arg0, int[] arg1) {
      int[] recoveredValue0 = arg0;
      int[] recoveredValue1 = arg1;
      int recoveredValue2 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(recoveredValue0));
      if (recoveredValue2 != -1) {
         int[] recoveredValue3 = (int[])(recoveredValue0);
         int[] recoveredValue4 = (int[])(recoveredValue1);
         int[] recoveredValue5 = (int[])(recoveredValue1);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(recoveredValue5));
            if (recoveredValue7 == -1) {
               com.spire.presentation.packages.sprmpa recoveredValue8 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
               int recoveredValue9 = com.spire.presentation.packages.sprxta.spr_u25A7__u2020_((int[])(recoveredValue3));
               int recoveredValue10 = ((com.spire.presentation.packages.sprmpa)(recoveredValue8)).spr_u232C__u2042_((int)(recoveredValue9));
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
      com.spire.presentation.packages.sprmpa recoveredValue3 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprmpa)(recoveredValue3)).spr_u232E__u2042_((java.security.SecureRandom)(arg1));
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
                  int recoveredValue12 = com.spire.presentation.packages.sprqna.spr_u258D__u2020_((java.security.SecureRandom)(arg1), (int)(arg0));
                  int recoveredValue13 = recoveredValue12;
                  if (recoveredValue12 != 0) {
                     com.spire.presentation.packages.sprmpa recoveredValue14 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprmpa)(recoveredValue14)).spr_u258B__u2046_((java.security.SecureRandom)(arg1));
                     recoveredValue2[recoveredValue13] = recoveredValue15;
                     int recoveredValue16 = (int)(recoveredValue13);
                     recoveredValue9 = recoveredValue16;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprmpa recoveredValue17 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
                     int recoveredValue18 = ((com.spire.presentation.packages.sprmpa)(recoveredValue17)).spr_u232E__u2042_((java.security.SecureRandom)(arg1));
                     recoveredValue2[0] = recoveredValue18;
                     int recoveredValue19 = (int)(recoveredValue13);
                     recoveredValue9 = recoveredValue19;
                     continue looprecoveredValue10;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprmpa recoveredValue20 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
            int recoveredValue21 = ((com.spire.presentation.packages.sprmpa)(recoveredValue20)).spr_u258B__u2046_((java.security.SecureRandom)(arg1));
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
         int recoveredValue1 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(arg0));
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
         com.spire.presentation.packages.sprmpa recoveredValue8 = ((com.spire.presentation.packages.sprxta)(this)).spr_u2031_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprmpa)(recoveredValue8)).spr_u2528_();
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
                     int[] recoveredValue22 = com.spire.presentation.packages.sprxta.spr_u2020__u2020_((int[])(recoveredValue18));
                     int[] recoveredValue23 = recoveredValue22;
                     int[] recoveredValue24 = this.spr_u2013__u2020_((int[])(recoveredValue23), (int[])(recoveredValue7));
                     int[] recoveredValue25 = this.spr_u2120__u2021_((int[])(recoveredValue24), (int[])(arg0));
                     int[] recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = com.spire.presentation.packages.sprxta.spr_u322B__u20E1__u2021_((int[])(recoveredValue25));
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
