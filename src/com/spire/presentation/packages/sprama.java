package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfma;
import com.spire.presentation.packages.sprgna;
import com.spire.presentation.packages.sprhao;
import com.spire.presentation.packages.sprhpa;
import com.spire.presentation.packages.sprjva;
import com.spire.presentation.packages.sprk;
import com.spire.presentation.packages.sprona;
import com.spire.presentation.packages.sprqsa;
import com.spire.presentation.packages.sprvma;
import com.spire.presentation.packages.sprvqa;
import com.spire.presentation.packages.sprwna;
import com.spire.presentation.packages.spryta;
import com.spire.presentation.packages.sprzra;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

public class sprama implements sprk {
   public int[] spr_u2026_;
   private static final int[] spr_u203C_;
   private static final int spr_u201D_ = 3;
   private static final List spr_u2031_ = new ArrayList();

   @Override
   public boolean equals(Object object) {
      return object instanceof sprama ? sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2026_, ((sprama)object).spr_u2026_) : false;
   }

   public void spr_u2520__u2020_/* $VF was: spr┠† */(int i) {
      int j = (i + 1) / 2;

      int k;
      for (int l = k = 0; l < this.spr_u2026_.length; l = k) {
         this.spr_u2026_[k] = this.spr_u2026_[k] + (this.spr_u2026_[k] > 0 ? j : -j);
         int i1 = k;
         int j1 = this.spr_u2026_[k] / i;
         k++;
         this.spr_u2026_[i1] = j1;
      }
   }

   public sprgna spr_u2326__u2020_/* $VF was: spr⌦† */(int i) {
      int[] aint = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, this.spr_u2026_.length + 1);
      sprama spramaxxxxx = new sprama(aint);
      int j = aint.length;
      sprama spramax;
      sprama spramaxx = spramax = new sprama(j);
      spramaxx.spr_u2026_[0] = -1;
      spramaxx.spr_u2026_[j - 1] = 1;
      sprama spramaxxx = new sprama(spramaxxxxx.spr_u2026_);
      sprama spramaxxxx = new sprama(j);
      sprama spramaxxxxx__local49_14 = new sprama(j);
      spramaxxxxx__local49_14.spr_u2026_[0] = 1;
      int k = j - 1;
      int l = spramaxxx.spr_u25A5__u2020_/* $VF was: spr▥† */();
      int i1 = k;
      int j1 = 0;
      int k1 = 1;

      label24:
      while (true) {
         int i2 = l;

         while (i2 > 0) {
            j1 = sprhpa.spr_u2030__u201D_/* $VF was: spr‰” */(spramaxxx.spr_u2026_[l], i) * spramax.spr_u2026_[k] % i;
            spramax.spr_u2528__u2021_/* $VF was: spr┨‡ */(spramaxxx, j1, k - l, i);
            spramaxxxx.spr_u2528__u2021_/* $VF was: spr┨‡ */(spramaxxxxx__local49_14, j1, k - l, i);
            if ((k = spramax.spr_u25A5__u2020_/* $VF was: spr▥† */()) >= l) {
               continue label24;
            }

            k1 = k1 * sprhpa.spr_u25A1__u2020_/* $VF was: spr□† */(spramaxxx.spr_u2026_[l], i1 - k, i) % i;
            if (i1 % 2 == 1 && l % 2 == 1) {
               k1 = -k1 % i;
            }

            spramaxx = spramax;
            spramax = spramaxxx;
            spramaxxx = spramaxx;
            int l1 = k;
            k = l;
            spramaxx = spramaxxxx;
            spramaxxxx = spramaxxxxx__local49_14;
            spramaxxxxx__local49_14 = spramaxx;
            i1 = l;
            i2 = l = l1;
         }

         k1 = k1 * sprhpa.spr_u25A1__u2020_/* $VF was: spr□† */(spramaxxx.spr_u2026_[0], k, i) % i;
         j1 = sprhpa.spr_u2030__u201D_/* $VF was: spr‰” */(spramaxxx.spr_u2026_[0], i);
         spramaxxxxx__local49_14.spr_u222F__u2020_/* $VF was: spr∯† */(j1);
         spramaxxxxx__local49_14.spr_u2507__u2020_/* $VF was: spr┇† */(i);
         spramaxxxxx__local49_14.spr_u222F__u2020_/* $VF was: spr∯† */(k1);
         spramaxxxxx__local49_14.spr_u2507__u2020_/* $VF was: spr┇† */(i);
         spramaxxxxx__local49_14.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(spramaxxxxx__local49_14.spr_u2026_, spramaxxxxx__local49_14.spr_u2026_.length - 1);
         return new sprgna(new sprwna(spramaxxxxx__local49_14), BigInteger.valueOf(k1), BigInteger.valueOf(i));
      }
   }

   public int spr_u257F__u2020_/* $VF was: spr╿† */() {
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = j) {
         i += this.spr_u2026_[j++];
      }

      return i;
   }

   public byte[] spr_u25A4__u2021_/* $VF was: spr▤‡ */() {
      BigInteger biginteger = sprvma.spr_u2031_;

      int i;
      for (int j = i = this.spr_u2026_.length - 1; j >= 0; j = i) {
         BigInteger biginteger1 = biginteger.multiply(BigInteger.valueOf(3L));
         long k = this.spr_u2026_[i] + 1;
         i--;
         biginteger = biginteger1.add(BigInteger.valueOf(k));
      }

      i = (BigInteger.valueOf(3L).pow(this.spr_u2026_.length).bitLength() + 7) / 8;
      byte[] abyte;
      if ((abyte = biginteger.toByteArray()).length < i) {
         byte[] abyte2 = new byte[i];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, i - abyte.length, abyte.length);
         return abyte1;
      }

      if (abyte.length > i) {
         abyte = sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 1, abyte.length);
      }

      return abyte;
   }

   public void spr_u2554__u2020_/* $VF was: spr╔† */() {
      int i;
      for (int j = i = 0; j < this.spr_u2026_.length; j = ++i) {
         this.spr_u2026_[i] = this.spr_u2026_[i] % 3;
         if (this.spr_u2026_[i] > 1) {
            this.spr_u2026_[i] = this.spr_u2026_[i] - 3;
         }

         if (this.spr_u2026_[i] < -1) {
            this.spr_u2026_[i] = this.spr_u2026_[i] + 3;
         }
      }
   }

   public void spr_u322E__u20DE__u2021_/* $VF was: spr㈮⃞‡ */(int i) {
      this.spr_u21C6__u2020_/* $VF was: spr⇆† */(i);
      int[] aint;
      this.spr_u233E__u2020_/* $VF was: spr⌾† */(aint = sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2026_));
      int j = 0;
      int k = 0;

      int l;
      for (int l1 = l = 0; l1 < aint.length - 1; l1 = ++l) {
         int i1;
         if ((i1 = aint[l + 1] - aint[l]) > j) {
            j = i1;
            k = aint[l];
         }
      }

      l = aint[0];
      int k1 = aint[aint.length - 1];
      int j1;
      sprama sprama;
      if (i - k1 + l > j) {
         j1 = (k1 + l) / 2;
         sprama = this;
      } else {
         j1 = k + j / 2 + i / 2;
         sprama = this;
      }

      sprama.spr_u2539__u2020_/* $VF was: spr┹† */(j1);
   }

   public long spr_u252E__u2021_/* $VF was: spr┮‡ */(int i) {
      int j = this.spr_u2026_.length;
      sprama sprama = (sprama)this.clone();
      sprama.spr_u322E__u20DE__u2021_/* $VF was: spr㈮⃞‡ */(i);
      long k = 0L;
      long l = 0L;

      int i1;
      for (int l1 = i1 = 0; l1 != sprama.spr_u2026_.length; l1 = i1) {
         int j1 = sprama.spr_u2026_[i1];
         k += j1;
         int i2 = j1 * j1;
         i1++;
         l += i2;
      }

      long k1;
      return k1 = l - k * k / j;
   }

   public sprama spr_u257F__u2021_/* $VF was: spr╿‡ */() {
      int i = this.spr_u2026_.length;
      int j = 0;
      sprama spramaxxxxx;
      (spramaxxxxx = new sprama(i + 1)).spr_u2026_[0] = 1;
      sprama spramax = new sprama(i + 1);
      sprama spramaxx = new sprama(i + 1);
      spramaxx.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, i + 1);
      spramaxx.spr_u2557__u2020_/* $VF was: spr╗† */(3);
      sprama spramaxxx;
      sprama spramaxxxx = spramaxxx = new sprama(i + 1);
      spramaxxxx.spr_u2026_[0] = -1;
      spramaxxxx.spr_u2026_[i] = 1;

      do {
         spramaxxxx = spramaxx;

         while (spramaxxxx.spr_u2026_[0] != 0) {
            if (spramaxx.spr_u25D1__u2020_/* $VF was: spr◑† */()) {
               if (spramaxxxxx.spr_u2026_[i] != 0) {
                  return null;
               }

               sprama spramaxxxxx__local224_23 = new sprama(i);
               int k = 0;
               j %= i;

               int l;
               for (int j1 = l = i - 1; j1 >= 0; j1 = l) {
                  if ((k = l - j) < 0) {
                     k += i;
                  }

                  int j2 = spramaxx.spr_u2026_[0] * spramaxxxxx__local224_23.spr_u2026_[l];
                  l--;
                  spramaxxxxx__local224_23.spr_u2026_[k] = j2;
               }

               spramaxxxxx__local224_23.spr_u2476__u2020_/* $VF was: spr⑶† */(3);
               return spramaxxxxx__local224_23;
            }

            if (spramaxx.spr_u25A5__u2020_/* $VF was: spr▥† */() < spramaxxx.spr_u25A5__u2020_/* $VF was: spr▥† */()) {
               spramaxxxx = spramaxx;
               spramaxx = spramaxxx;
               spramaxxx = spramaxxxx;
               spramaxxxx = spramaxxxxx;
               spramaxxxxx = spramax;
               spramax = spramaxxxx;
            }

            if (spramaxx.spr_u2026_[0] == spramaxxx.spr_u2026_[0]) {
               spramaxxxx = spramaxx;
               spramaxx.spr_u2122__u2021_/* $VF was: spr™‡ */(spramaxxx, 3);
               spramaxxxxx.spr_u2122__u2021_/* $VF was: spr™‡ */(spramax, 3);
            } else {
               spramaxxxx = spramaxx;
               spramaxx.spr_u252C__u2021_/* $VF was: spr┬‡ */(spramaxxx, 3);
               spramaxxxxx.spr_u252C__u2021_/* $VF was: spr┬‡ */(spramax, 3);
            }
         }

         int i1;
         for (int k1 = i1 = 1; k1 <= i; k1 = i1) {
            spramaxx.spr_u2026_[i1 - 1] = spramaxx.spr_u2026_[i1];
            int i2 = i + 1 - i1;
            int l1 = spramax.spr_u2026_[i - i1];
            i1++;
            spramax.spr_u2026_[i2] = l1;
         }

         spramaxx.spr_u2026_[i] = 0;
         j++;
         spramax.spr_u2026_[0] = 0;
      } while (!spramaxx.spr_u2446__u2020_/* $VF was: spr⑆† */());

      return null;
   }

   public void spr_u2557__u2020_/* $VF was: spr╗† */(int i) {
      this.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      this.spr_u2476__u2020_/* $VF was: spr⑶† */(i);
   }

   public void spr_u2528__u2020_/* $VF was: spr┨† */(sprama sprama) {
      if (sprama.spr_u2026_.length > this.spr_u2026_.length) {
         this.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, sprama.spr_u2026_.length);
      }

      int i;
      for (int j = i = 0; j < sprama.spr_u2026_.length; j = i) {
         int k = i;
         int l = this.spr_u2026_[i] + sprama.spr_u2026_[i];
         i++;
         this.spr_u2026_[k] = l;
      }
   }

   @Override
   public sprwna spr_u222F_/* $VF was: spr∯ */(sprwna sprwna) {
      return new sprwna(this).spr_u222F_/* $VF was: spr∯ */(sprwna);
   }

   public void spr_u2555__u2021_/* $VF was: spr╕‡ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = ++j) {
         for (sprama spramax = this; spramax.spr_u2026_[j] < -i / 2; this.spr_u2026_[j] = this.spr_u2026_[j] + i) {
            spramax = this;
         }

         for (sprama sprama = this; sprama.spr_u2026_[j] > i / 2; this.spr_u2026_[j] = this.spr_u2026_[j] - i) {
            sprama = this;
         }
      }
   }

   public static sprama spr_u257C__u2021_/* $VF was: spr╼‡ */(byte[] abyte, int i, int j) {
      return new sprama(sprona.spr_u00A7__u2020_/* $VF was: spr§† */(abyte, i, j));
   }

   public void spr_u21C6__u2020_/* $VF was: spr⇆† */(int i) {
      int k = 0;
      this.spr_u2507__u2020_/* $VF was: spr┇† */(i);

      for (int j = 0; k < this.spr_u2026_.length; k = ++j) {
         for (sprama spramax = this; spramax.spr_u2026_[j] < i / 2; this.spr_u2026_[j] = this.spr_u2026_[j] + i) {
            spramax = this;
         }

         for (sprama sprama = this; sprama.spr_u2026_[j] >= i / 2; this.spr_u2026_[j] = this.spr_u2026_[j] - i) {
            sprama = this;
         }
      }
   }

   public sprama(int i) {
      int[] aint = new int[i];
      boolean flag = true;
      this.spr_u2026_ = aint;
   }

   public boolean spr_u2510__u2020_/* $VF was: spr┐† */() {
      int i;
      for (int j = i = 1; j < this.spr_u2026_.length; j = ++i) {
         if (this.spr_u2026_[i] != 0) {
            return false;
         }
      }

      return this.spr_u2026_[0] == 1;
   }

   @Override
   public sprama spr_u21A0_/* $VF was: spr↠ */(sprama sprama) {
      int i = this.spr_u2026_.length;
      if (sprama.spr_u2026_.length != i) {
         throw new IllegalArgumentException(sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("G`dwlg)zo5jzlso|j|l{}f)x|f}5kp)aap)fhxl"));
      }

      sprama spramax;
      if ((spramax = this.spr_u2042__u2020_/* $VF was: spr⁂† */(sprama)).spr_u2026_.length > i) {
         int j;
         for (int k = j = i; k < spramax.spr_u2026_.length; k = j) {
            int l = j - i;
            int i1 = spramax.spr_u2026_[j - i] + spramax.spr_u2026_[j];
            j++;
            spramax.spr_u2026_[l] = i1;
         }

         spramax.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(spramax.spr_u2026_, i);
      }

      return spramax;
   }

   public void spr_u2476__u2020_/* $VF was: spr⑶† */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = ++j) {
         sprama sprama = this;

         while (sprama.spr_u2026_[j] < 0) {
            sprama = this;
            this.spr_u2026_[j] = this.spr_u2026_[j] + i;
         }
      }
   }

   public void spr_u251A__u2020_/* $VF was: spr┚† */(sprama sprama) {
      if (sprama.spr_u2026_.length > this.spr_u2026_.length) {
         this.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, sprama.spr_u2026_.length);
      }

      int i;
      for (int j = i = 0; j < sprama.spr_u2026_.length; j = i) {
         int k = i;
         int l = this.spr_u2026_[i] - sprama.spr_u2026_[i];
         i++;
         this.spr_u2026_[k] = l;
      }
   }

   public void spr_u251C__u2020_/* $VF was: spr├† */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = j) {
         this.spr_u2026_[j] = this.spr_u2026_[j] * 3;
         int l = j;
         int i1 = this.spr_u2026_[j] % i;
         j++;
         this.spr_u2026_[l] = i1;
      }
   }

   public void spr_u2507__u2020_/* $VF was: spr┇† */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = j) {
         int l = j;
         int i1 = this.spr_u2026_[j] % i;
         j++;
         this.spr_u2026_[l] = i1;
      }
   }

   public com.spire.presentation.packages.sprvqa spr_u215C__u2021_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      java.util.LinkedList recoveredValue4 = new java.util.LinkedList();
      java.util.LinkedList recoveredValue5 = recoveredValue4;
      java.lang.Object recoveredValue6 = null;
      java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprvma.spr_u203C_;
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = com.spire.presentation.packages.sprvma.spr_u203C_;
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 1;
      java.util.List recoveredValue12 = com.spire.presentation.packages.sprama.spr_u2031_;
      java.util.Iterator recoveredValue13 = ((java.util.List)(recoveredValue12)).iterator();
      java.util.Iterator recoveredValue14 = recoveredValue13;
      java.math.BigInteger recoveredValue15 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue16 = (java.math.BigInteger)(recoveredValue8);
      java.math.BigInteger recoveredValue17 = (java.math.BigInteger)(recoveredValue10);
      int recoveredValue18 = (int)(recoveredValue11);
      looprecoveredValue19: while (true) {
         boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue14)).hasNext();
         java.math.BigInteger recoveredValue27;
         joinrecoveredValue21: {
   if ((recoveredValue20 ? 1 : 0) == 0) {
            java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue15)).nextProbablePrime();
            recoveredValue27 = (java.math.BigInteger)(recoveredValue22);
            break joinrecoveredValue21;
         } else {
            java.lang.Object recoveredValue24 = ((java.util.Iterator)(recoveredValue14)).next();
            java.math.BigInteger recoveredValue25 = (java.math.BigInteger)((java.lang.Object)(recoveredValue24));
            recoveredValue27 = (java.math.BigInteger)(recoveredValue25);
            break joinrecoveredValue21;
         }
         }
         java.math.BigInteger recoveredValue28 = recoveredValue27;
         int recoveredValue29 = ((java.math.BigInteger)(recoveredValue28)).intValue();
         com.spire.presentation.packages.sprgna recoveredValue30 = ((com.spire.presentation.packages.sprama)(this)).spr_u2326__u2020_((int)(recoveredValue29));
         com.spire.presentation.packages.sprgna recoveredValue31 = recoveredValue30;
         boolean recoveredValue32 = ((java.util.LinkedList)(recoveredValue5)).add((java.lang.Object)(recoveredValue31));
         java.math.BigInteger recoveredValue33 = ((java.math.BigInteger)(recoveredValue16)).multiply((java.math.BigInteger)(recoveredValue28));
         java.math.BigInteger recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprfma recoveredValue35 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue28), (java.math.BigInteger)(recoveredValue16));
         com.spire.presentation.packages.sprfma recoveredValue36 = recoveredValue35;
         java.math.BigInteger recoveredValue37 = recoveredValue17;
         java.math.BigInteger recoveredValue38 = ((com.spire.presentation.packages.sprfma)(recoveredValue36)).spr_u203C_;
         java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(recoveredValue38)).multiply((java.math.BigInteger)(recoveredValue28));
         java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue17)).multiply((java.math.BigInteger)(recoveredValue39));
         java.math.BigInteger recoveredValue41 = recoveredValue40;
         java.math.BigInteger recoveredValue42 = ((com.spire.presentation.packages.sprvqa)(recoveredValue31)).spr_u201D_;
         java.math.BigInteger recoveredValue43 = ((com.spire.presentation.packages.sprfma)(recoveredValue36)).spr_u201D_;
         java.math.BigInteger recoveredValue44 = ((java.math.BigInteger)(recoveredValue43)).multiply((java.math.BigInteger)(recoveredValue16));
         java.math.BigInteger recoveredValue45 = ((java.math.BigInteger)(recoveredValue42)).multiply((java.math.BigInteger)(recoveredValue44));
         java.math.BigInteger recoveredValue46 = recoveredValue45;
         java.math.BigInteger recoveredValue47 = ((java.math.BigInteger)(recoveredValue41)).add((java.math.BigInteger)(recoveredValue46));
         java.math.BigInteger recoveredValue48 = ((java.math.BigInteger)(recoveredValue47)).mod((java.math.BigInteger)(recoveredValue34));
         java.math.BigInteger recoveredValue49 = recoveredValue48;
         java.math.BigInteger recoveredValue50 = recoveredValue34;
         java.math.BigInteger recoveredValue51 = java.math.BigInteger.valueOf((long)(2L));
         java.math.BigInteger recoveredValue52 = ((java.math.BigInteger)(recoveredValue34)).divide((java.math.BigInteger)(recoveredValue51));
         java.math.BigInteger recoveredValue53 = recoveredValue52;
         java.math.BigInteger recoveredValue54 = ((java.math.BigInteger)(recoveredValue52)).negate();
         java.math.BigInteger recoveredValue55 = recoveredValue54;
         int recoveredValue56 = ((java.math.BigInteger)(recoveredValue49)).compareTo((java.math.BigInteger)(recoveredValue53));
         java.math.BigInteger recoveredValue69;
         java.math.BigInteger recoveredValue70;
         joinrecoveredValue57: {
   if (recoveredValue56 <= 0) {
            int recoveredValue58 = ((java.math.BigInteger)(recoveredValue49)).compareTo((java.math.BigInteger)(recoveredValue55));
            java.math.BigInteger recoveredValue64;
            joinrecoveredValue59: {
      if (recoveredValue58 >= 0) {
               recoveredValue64 = (java.math.BigInteger)(recoveredValue49);
               break joinrecoveredValue59;
            } else {
               java.math.BigInteger recoveredValue61 = ((java.math.BigInteger)(recoveredValue49)).add((java.math.BigInteger)(recoveredValue50));
               java.math.BigInteger recoveredValue62 = recoveredValue61;
               recoveredValue64 = (java.math.BigInteger)(recoveredValue62);
               break joinrecoveredValue59;
            }
            }
            recoveredValue69 = (java.math.BigInteger)(recoveredValue64);
   recoveredValue70 = (java.math.BigInteger)(recoveredValue64);
            break joinrecoveredValue57;
         } else {
            java.math.BigInteger recoveredValue66 = ((java.math.BigInteger)(recoveredValue49)).subtract((java.math.BigInteger)(recoveredValue50));
            java.math.BigInteger recoveredValue67 = recoveredValue66;
            recoveredValue69 = (java.math.BigInteger)(recoveredValue67);
   recoveredValue70 = (java.math.BigInteger)(recoveredValue66);
            break joinrecoveredValue57;
         }
         }
         boolean recoveredValue71 = ((java.math.BigInteger)(recoveredValue70)).equals((java.lang.Object)(recoveredValue37));
         if ((recoveredValue71 ? 1 : 0) == 0) {
            int recoveredValue72 = 1;
            java.math.BigInteger recoveredValue73 = (java.math.BigInteger)(recoveredValue28);
            java.math.BigInteger recoveredValue74 = (java.math.BigInteger)(recoveredValue50);
            java.math.BigInteger recoveredValue75 = (java.math.BigInteger)(recoveredValue69);
            int recoveredValue76 = (int)(recoveredValue72);
            recoveredValue15 = recoveredValue73;
            recoveredValue16 = recoveredValue74;
            recoveredValue17 = recoveredValue75;
            recoveredValue18 = recoveredValue76;
            continue looprecoveredValue19;
         } else {
            int recoveredValue77 = recoveredValue18 + (1);
            if (recoveredValue77 < 3) {
               java.math.BigInteger recoveredValue78 = (java.math.BigInteger)(recoveredValue28);
               java.math.BigInteger recoveredValue79 = (java.math.BigInteger)(recoveredValue50);
               java.math.BigInteger recoveredValue80 = (java.math.BigInteger)(recoveredValue69);
               int recoveredValue81 = (int)(recoveredValue77);
               recoveredValue15 = recoveredValue78;
               recoveredValue16 = recoveredValue79;
               recoveredValue17 = recoveredValue80;
               recoveredValue18 = recoveredValue81;
               continue looprecoveredValue19;
            } else {
               com.spire.presentation.packages.sprgna recoveredValue82 = (com.spire.presentation.packages.sprgna)(recoveredValue31);
               java.lang.Object recoveredValue83 = (java.lang.Object)(recoveredValue34);
               java.lang.Object recoveredValue84 = (java.lang.Object)(recoveredValue36);
               java.util.LinkedList recoveredValue85 = (java.util.LinkedList)(recoveredValue5);
               looprecoveredValue86: while (true) {
                  int recoveredValue87 = ((java.util.LinkedList)(recoveredValue85)).size();
                  if (recoveredValue87 <= 1) {
                     java.lang.Object recoveredValue88 = ((java.util.LinkedList)(recoveredValue5)).getFirst();
                     com.spire.presentation.packages.sprgna recoveredValue89 = (com.spire.presentation.packages.sprgna)((java.lang.Object)(recoveredValue88));
                     com.spire.presentation.packages.sprwna recoveredValue90 = ((com.spire.presentation.packages.sprvqa)(recoveredValue89)).spr_u2031_;
                     com.spire.presentation.packages.sprwna recoveredValue91 = recoveredValue90;
                     java.math.BigInteger recoveredValue92 = java.math.BigInteger.valueOf((long)(2L));
                     java.math.BigInteger recoveredValue93 = ((java.math.BigInteger)(recoveredValue50)).divide((java.math.BigInteger)(recoveredValue92));
                     java.math.BigInteger recoveredValue94 = recoveredValue93;
                     java.math.BigInteger recoveredValue95 = ((java.math.BigInteger)(recoveredValue93)).negate();
                     java.math.BigInteger recoveredValue96 = recoveredValue95;
                     int recoveredValue97 = ((java.math.BigInteger)(recoveredValue69)).compareTo((java.math.BigInteger)(recoveredValue94));
                     java.math.BigInteger recoveredValue103;
                     joinrecoveredValue98: {
               if (recoveredValue97 <= 0) {
                        recoveredValue103 = (java.math.BigInteger)(recoveredValue69);
                        break joinrecoveredValue98;
                     } else {
                        java.math.BigInteger recoveredValue100 = ((java.math.BigInteger)(recoveredValue69)).subtract((java.math.BigInteger)(recoveredValue50));
                        java.math.BigInteger recoveredValue101 = recoveredValue100;
                        recoveredValue103 = (java.math.BigInteger)(recoveredValue101);
                        break joinrecoveredValue98;
                     }
                     }
                     int recoveredValue104 = ((java.math.BigInteger)(recoveredValue103)).compareTo((java.math.BigInteger)(recoveredValue96));
                     java.math.BigInteger recoveredValue110;
                     joinrecoveredValue105: {
               if (recoveredValue104 >= 0) {
                        recoveredValue110 = (java.math.BigInteger)(recoveredValue103);
                        break joinrecoveredValue105;
                     } else {
                        java.math.BigInteger recoveredValue107 = ((java.math.BigInteger)(recoveredValue103)).add((java.math.BigInteger)(recoveredValue50));
                        java.math.BigInteger recoveredValue108 = recoveredValue107;
                        recoveredValue110 = (java.math.BigInteger)(recoveredValue108);
                        break joinrecoveredValue105;
                     }
                     }
                     int recoveredValue111 = 0;
                     int recoveredValue112 = (int)(recoveredValue111);
                     java.math.BigInteger recoveredValue113 = (java.math.BigInteger)(recoveredValue46);
                     int recoveredValue114 = (int)(0);
                     looprecoveredValue115: while (true) {
                        if (recoveredValue114 >= recoveredValue2) {
                           com.spire.presentation.packages.sprvqa recoveredValue117 = new com.spire.presentation.packages.sprvqa((com.spire.presentation.packages.sprwna)(recoveredValue91), (java.math.BigInteger)(recoveredValue110));
                           return (com.spire.presentation.packages.sprvqa)(recoveredValue117);
                        } else {
                           java.math.BigInteger[] recoveredValue118 = ((com.spire.presentation.packages.sprwna)(recoveredValue91)).spr_u201D_;
                           java.math.BigInteger recoveredValue119 = recoveredValue118[recoveredValue112];
                           java.math.BigInteger recoveredValue120 = recoveredValue119;
                           int recoveredValue121 = ((java.math.BigInteger)(recoveredValue119)).compareTo((java.math.BigInteger)(recoveredValue94));
                           joinrecoveredValue122: {
                     if (recoveredValue121 <= 0) {
                              
                              break joinrecoveredValue122;
                           } else {
                              java.math.BigInteger[] recoveredValue124 = ((com.spire.presentation.packages.sprwna)(recoveredValue91)).spr_u201D_;
                              java.math.BigInteger recoveredValue125 = ((java.math.BigInteger)(recoveredValue120)).subtract((java.math.BigInteger)(recoveredValue50));
                              ((java.lang.Object[])(recoveredValue124))[recoveredValue112] = recoveredValue125;
                              
                              break joinrecoveredValue122;
                           }
                           }
                           int recoveredValue127 = ((java.math.BigInteger)(recoveredValue120)).compareTo((java.math.BigInteger)(recoveredValue96));
                           joinrecoveredValue128: {
                     if (recoveredValue127 >= 0) {
                              
                              break joinrecoveredValue128;
                           } else {
                              java.math.BigInteger[] recoveredValue130 = ((com.spire.presentation.packages.sprwna)(recoveredValue91)).spr_u201D_;
                              java.math.BigInteger recoveredValue131 = ((java.math.BigInteger)(recoveredValue120)).add((java.math.BigInteger)(recoveredValue50));
                              ((java.lang.Object[])(recoveredValue130))[recoveredValue112] = recoveredValue131;
                              
                              break joinrecoveredValue128;
                           }
                           }
                           int recoveredValue133 = recoveredValue112 + (1);
                           int recoveredValue134 = (int)(recoveredValue133);
                           java.math.BigInteger recoveredValue135 = (java.math.BigInteger)(recoveredValue120);
                           int recoveredValue136 = (int)(recoveredValue133);
                           recoveredValue112 = recoveredValue134;
                           recoveredValue113 = recoveredValue135;
                           recoveredValue114 = recoveredValue136;
                           continue looprecoveredValue115;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue137 = ((java.util.LinkedList)(recoveredValue5)).removeFirst();
                     com.spire.presentation.packages.sprgna recoveredValue138 = (com.spire.presentation.packages.sprgna)((java.lang.Object)(recoveredValue137));
                     com.spire.presentation.packages.sprgna recoveredValue139 = recoveredValue138;
                     java.lang.Object recoveredValue140 = ((java.util.LinkedList)(recoveredValue5)).removeFirst();
                     com.spire.presentation.packages.sprgna recoveredValue141 = (com.spire.presentation.packages.sprgna)((java.lang.Object)(recoveredValue140));
                     com.spire.presentation.packages.sprgna recoveredValue142 = recoveredValue141;
                     com.spire.presentation.packages.sprgna recoveredValue143 = com.spire.presentation.packages.sprgna.spr_u254B__u2021_((com.spire.presentation.packages.sprgna)(recoveredValue139), (com.spire.presentation.packages.sprgna)(recoveredValue142));
                     com.spire.presentation.packages.sprgna recoveredValue144 = recoveredValue143;
                     ((java.util.LinkedList)(recoveredValue5)).addLast((java.lang.Object)(recoveredValue144));
                     com.spire.presentation.packages.sprgna recoveredValue145 = (com.spire.presentation.packages.sprgna)(recoveredValue139);
                     java.lang.Object recoveredValue146 = (java.lang.Object)(recoveredValue142);
                     java.lang.Object recoveredValue147 = (java.lang.Object)(recoveredValue144);
                     java.util.LinkedList recoveredValue148 = (java.util.LinkedList)(recoveredValue5);
                     recoveredValue82 = recoveredValue145;
                     recoveredValue83 = recoveredValue146;
                     recoveredValue84 = recoveredValue147;
                     recoveredValue85 = recoveredValue148;
                     continue looprecoveredValue86;
                  }
               }
            }
         }
      }
   }

   public void spr_u06E9__u2020_/* $VF was: spr۩† */() {
      int i = this.spr_u2026_[this.spr_u2026_.length - 1];

      int j;
      for (int k = j = this.spr_u2026_.length - 1; k > 0; k = j) {
         int l = j;
         int i1 = this.spr_u2026_[j - 1];
         j--;
         this.spr_u2026_[l] = i1;
      }

      this.spr_u2026_[0] = i;
   }

   public void spr_u222F__u2020_/* $VF was: spr∯† */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = j) {
         int l = j;
         int i1 = this.spr_u2026_[j] * i;
         j++;
         this.spr_u2026_[l] = i1;
      }
   }

   public int spr_u25A5__u2020_/* $VF was: spr▥† */() {
      int i;
      int j = i = this.spr_u2026_.length - 1;

      while (j > 0 && this.spr_u2026_[i] == 0) {
         j = --i;
      }

      return i;
   }

   static {
      int[] aint = new int[619];
      boolean flag = true;
      aint[0] = 4507;
      aint[1] = 4513;
      aint[2] = 4517;
      aint[3] = 4519;
      aint[4] = 4523;
      aint[5] = 4547;
      aint[6] = 4549;
      aint[7] = 4561;
      aint[8] = 4567;
      aint[9] = 4583;
      aint[10] = 4591;
      aint[11] = 4597;
      aint[12] = 4603;
      aint[13] = 4621;
      aint[14] = 4637;
      aint[15] = 4639;
      aint[16] = 4643;
      aint[17] = 4649;
      aint[18] = 4651;
      aint[19] = 4657;
      aint[20] = 4663;
      aint[21] = 4673;
      aint[22] = 4679;
      aint[23] = 4691;
      aint[24] = 4703;
      aint[25] = 4721;
      aint[26] = 4723;
      aint[27] = 4729;
      aint[28] = 4733;
      aint[29] = 4751;
      aint[30] = 4759;
      aint[31] = 4783;
      aint[32] = 4787;
      aint[33] = 4789;
      aint[34] = 4793;
      aint[35] = 4799;
      aint[36] = 4801;
      aint[37] = 4813;
      aint[38] = 4817;
      aint[39] = 4831;
      aint[40] = 4861;
      aint[41] = 4871;
      aint[42] = 4877;
      aint[43] = 4889;
      aint[44] = 4903;
      aint[45] = 4909;
      aint[46] = 4919;
      aint[47] = 4931;
      aint[48] = 4933;
      aint[49] = 4937;
      aint[50] = 4943;
      aint[51] = 4951;
      aint[52] = 4957;
      aint[53] = 4967;
      aint[54] = 4969;
      aint[55] = 4973;
      aint[56] = 4987;
      aint[57] = 4993;
      aint[58] = 4999;
      aint[59] = 5003;
      aint[60] = 5009;
      aint[61] = 5011;
      aint[62] = 5021;
      aint[63] = 5023;
      aint[64] = 5039;
      aint[65] = 5051;
      aint[66] = 5059;
      aint[67] = 5077;
      aint[68] = 5081;
      aint[69] = 5087;
      aint[70] = 5099;
      aint[71] = 5101;
      aint[72] = 5107;
      aint[73] = 5113;
      aint[74] = 5119;
      aint[75] = 5147;
      aint[76] = 5153;
      aint[77] = 5167;
      aint[78] = 5171;
      aint[79] = 5179;
      aint[80] = 5189;
      aint[81] = 5197;
      aint[82] = 5209;
      aint[83] = 5227;
      aint[84] = 5231;
      aint[85] = 5233;
      aint[86] = 5237;
      aint[87] = 5261;
      aint[88] = 5273;
      aint[89] = 5279;
      aint[90] = 5281;
      aint[91] = 5297;
      aint[92] = 5303;
      aint[93] = 5309;
      aint[94] = 5323;
      aint[95] = 5333;
      aint[96] = 5347;
      aint[97] = 5351;
      aint[98] = 5381;
      aint[99] = 5387;
      aint[100] = 5393;
      aint[101] = 5399;
      aint[102] = 5407;
      aint[103] = 5413;
      aint[104] = 5417;
      aint[105] = 5419;
      aint[106] = 5431;
      aint[107] = 5437;
      aint[108] = 5441;
      aint[109] = 5443;
      aint[110] = 5449;
      aint[111] = 5471;
      aint[112] = 5477;
      aint[113] = 5479;
      aint[114] = 5483;
      aint[115] = 5501;
      aint[116] = 5503;
      aint[117] = 5507;
      aint[118] = 5519;
      aint[119] = 5521;
      aint[120] = 5527;
      aint[121] = 5531;
      aint[122] = 5557;
      aint[123] = 5563;
      aint[124] = 5569;
      aint[125] = 5573;
      aint[126] = 5581;
      aint[127] = 5591;
      aint[128] = 5623;
      aint[129] = 5639;
      aint[130] = 5641;
      aint[131] = 5647;
      aint[132] = 5651;
      aint[133] = 5653;
      aint[134] = 5657;
      aint[135] = 5659;
      aint[136] = 5669;
      aint[137] = 5683;
      aint[138] = 5689;
      aint[139] = 5693;
      aint[140] = 5701;
      aint[141] = 5711;
      aint[142] = 5717;
      aint[143] = 5737;
      aint[144] = 5741;
      aint[145] = 5743;
      aint[146] = 5749;
      aint[147] = 5779;
      aint[148] = 5783;
      aint[149] = 5791;
      aint[150] = 5801;
      aint[151] = 5807;
      aint[152] = 5813;
      aint[153] = 5821;
      aint[154] = 5827;
      aint[155] = 5839;
      aint[156] = 5843;
      aint[157] = 5849;
      aint[158] = 5851;
      aint[159] = 5857;
      aint[160] = 5861;
      aint[161] = 5867;
      aint[162] = 5869;
      aint[163] = 5879;
      aint[164] = 5881;
      aint[165] = 5897;
      aint[166] = 5903;
      aint[167] = 5923;
      aint[168] = 5927;
      aint[169] = 5939;
      aint[170] = 5953;
      aint[171] = 5981;
      aint[172] = 5987;
      aint[173] = 6007;
      aint[174] = 6011;
      aint[175] = 6029;
      aint[176] = 6037;
      aint[177] = 6043;
      aint[178] = 6047;
      aint[179] = 6053;
      aint[180] = 6067;
      aint[181] = 6073;
      aint[182] = 6079;
      aint[183] = 6089;
      aint[184] = 6091;
      aint[185] = 6101;
      aint[186] = 6113;
      aint[187] = 6121;
      aint[188] = 6131;
      aint[189] = 6133;
      aint[190] = 6143;
      aint[191] = 6151;
      aint[192] = 6163;
      aint[193] = 6173;
      aint[194] = 6197;
      aint[195] = 6199;
      aint[196] = 6203;
      aint[197] = 6211;
      aint[198] = 6217;
      aint[199] = 6221;
      aint[200] = 6229;
      aint[201] = 6247;
      aint[202] = 6257;
      aint[203] = 6263;
      aint[204] = 6269;
      aint[205] = 6271;
      aint[206] = 6277;
      aint[207] = 6287;
      aint[208] = 6299;
      aint[209] = 6301;
      aint[210] = 6311;
      aint[211] = 6317;
      aint[212] = 6323;
      aint[213] = 6329;
      aint[214] = 6337;
      aint[215] = 6343;
      aint[216] = 6353;
      aint[217] = 6359;
      aint[218] = 6361;
      aint[219] = 6367;
      aint[220] = 6373;
      aint[221] = 6379;
      aint[222] = 6389;
      aint[223] = 6397;
      aint[224] = 6421;
      aint[225] = 6427;
      aint[226] = 6449;
      aint[227] = 6451;
      aint[228] = 6469;
      aint[229] = 6473;
      aint[230] = 6481;
      aint[231] = 6491;
      aint[232] = 6521;
      aint[233] = 6529;
      aint[234] = 6547;
      aint[235] = 6551;
      aint[236] = 6553;
      aint[237] = 6563;
      aint[238] = 6569;
      aint[239] = 6571;
      aint[240] = 6577;
      aint[241] = 6581;
      aint[242] = 6599;
      aint[243] = 6607;
      aint[244] = 6619;
      aint[245] = 6637;
      aint[246] = 6653;
      aint[247] = 6659;
      aint[248] = 6661;
      aint[249] = 6673;
      aint[250] = 6679;
      aint[251] = 6689;
      aint[252] = 6691;
      aint[253] = 6701;
      aint[254] = 6703;
      aint[255] = 6709;
      aint[256] = 6719;
      aint[257] = 6733;
      aint[258] = 6737;
      aint[259] = 6761;
      aint[260] = 6763;
      aint[261] = 6779;
      aint[262] = 6781;
      aint[263] = 6791;
      aint[264] = 6793;
      aint[265] = 6803;
      aint[266] = 6823;
      aint[267] = 6827;
      aint[268] = 6829;
      aint[269] = 6833;
      aint[270] = 6841;
      aint[271] = 6857;
      aint[272] = 6863;
      aint[273] = 6869;
      aint[274] = 6871;
      aint[275] = 6883;
      aint[276] = 6899;
      aint[277] = 6907;
      aint[278] = 6911;
      aint[279] = 6917;
      aint[280] = 6947;
      aint[281] = 6949;
      aint[282] = 6959;
      aint[283] = 6961;
      aint[284] = 6967;
      aint[285] = 6971;
      aint[286] = 6977;
      aint[287] = 6983;
      aint[288] = 6991;
      aint[289] = 6997;
      aint[290] = 7001;
      aint[291] = 7013;
      aint[292] = 7019;
      aint[293] = 7027;
      aint[294] = 7039;
      aint[295] = 7043;
      aint[296] = 7057;
      aint[297] = 7069;
      aint[298] = 7079;
      aint[299] = 7103;
      aint[300] = 7109;
      aint[301] = 7121;
      aint[302] = 7127;
      aint[303] = 7129;
      aint[304] = 7151;
      aint[305] = 7159;
      aint[306] = 7177;
      aint[307] = 7187;
      aint[308] = 7193;
      aint[309] = 7207;
      aint[310] = 7211;
      aint[311] = 7213;
      aint[312] = 7219;
      aint[313] = 7229;
      aint[314] = 7237;
      aint[315] = 7243;
      aint[316] = 7247;
      aint[317] = 7253;
      aint[318] = 7283;
      aint[319] = 7297;
      aint[320] = 7307;
      aint[321] = 7309;
      aint[322] = 7321;
      aint[323] = 7331;
      aint[324] = 7333;
      aint[325] = 7349;
      aint[326] = 7351;
      aint[327] = 7369;
      aint[328] = 7393;
      aint[329] = 7411;
      aint[330] = 7417;
      aint[331] = 7433;
      aint[332] = 7451;
      aint[333] = 7457;
      aint[334] = 7459;
      aint[335] = 7477;
      aint[336] = 7481;
      aint[337] = 7487;
      aint[338] = 7489;
      aint[339] = 7499;
      aint[340] = 7507;
      aint[341] = 7517;
      aint[342] = 7523;
      aint[343] = 7529;
      aint[344] = 7537;
      aint[345] = 7541;
      aint[346] = 7547;
      aint[347] = 7549;
      aint[348] = 7559;
      aint[349] = 7561;
      aint[350] = 7573;
      aint[351] = 7577;
      aint[352] = 7583;
      aint[353] = 7589;
      aint[354] = 7591;
      aint[355] = 7603;
      aint[356] = 7607;
      aint[357] = 7621;
      aint[358] = 7639;
      aint[359] = 7643;
      aint[360] = 7649;
      aint[361] = 7669;
      aint[362] = 7673;
      aint[363] = 7681;
      aint[364] = 7687;
      aint[365] = 7691;
      aint[366] = 7699;
      aint[367] = 7703;
      aint[368] = 7717;
      aint[369] = 7723;
      aint[370] = 7727;
      aint[371] = 7741;
      aint[372] = 7753;
      aint[373] = 7757;
      aint[374] = 7759;
      aint[375] = 7789;
      aint[376] = 7793;
      aint[377] = 7817;
      aint[378] = 7823;
      aint[379] = 7829;
      aint[380] = 7841;
      aint[381] = 7853;
      aint[382] = 7867;
      aint[383] = 7873;
      aint[384] = 7877;
      aint[385] = 7879;
      aint[386] = 7883;
      aint[387] = 7901;
      aint[388] = 7907;
      aint[389] = 7919;
      aint[390] = 7927;
      aint[391] = 7933;
      aint[392] = 7937;
      aint[393] = 7949;
      aint[394] = 7951;
      aint[395] = 7963;
      aint[396] = 7993;
      aint[397] = 8009;
      aint[398] = 8011;
      aint[399] = 8017;
      aint[400] = 8039;
      aint[401] = 8053;
      aint[402] = 8059;
      aint[403] = 8069;
      aint[404] = 8081;
      aint[405] = 8087;
      aint[406] = 8089;
      aint[407] = 8093;
      aint[408] = 8101;
      aint[409] = 8111;
      aint[410] = 8117;
      aint[411] = 8123;
      aint[412] = 8147;
      aint[413] = 8161;
      aint[414] = 8167;
      aint[415] = 8171;
      aint[416] = 8179;
      aint[417] = 8191;
      aint[418] = 8209;
      aint[419] = 8219;
      aint[420] = 8221;
      aint[421] = 8231;
      aint[422] = 8233;
      aint[423] = 8237;
      aint[424] = 8243;
      aint[425] = 8263;
      aint[426] = 8269;
      aint[427] = 8273;
      aint[428] = 8287;
      aint[429] = 8291;
      aint[430] = 8293;
      aint[431] = 8297;
      aint[432] = 8311;
      aint[433] = 8317;
      aint[434] = 8329;
      aint[435] = 8353;
      aint[436] = 8363;
      aint[437] = 8369;
      aint[438] = 8377;
      aint[439] = 8387;
      aint[440] = 8389;
      aint[441] = 8419;
      aint[442] = 8423;
      aint[443] = 8429;
      aint[444] = 8431;
      aint[445] = 8443;
      aint[446] = 8447;
      aint[447] = 8461;
      aint[448] = 8467;
      aint[449] = 8501;
      aint[450] = 8513;
      aint[451] = 8521;
      aint[452] = 8527;
      aint[453] = 8537;
      aint[454] = 8539;
      aint[455] = 8543;
      aint[456] = 8563;
      aint[457] = 8573;
      aint[458] = 8581;
      aint[459] = 8597;
      aint[460] = 8599;
      aint[461] = 8609;
      aint[462] = 8623;
      aint[463] = 8627;
      aint[464] = 8629;
      aint[465] = 8641;
      aint[466] = 8647;
      aint[467] = 8663;
      aint[468] = 8669;
      aint[469] = 8677;
      aint[470] = 8681;
      aint[471] = 8689;
      aint[472] = 8693;
      aint[473] = 8699;
      aint[474] = 8707;
      aint[475] = 8713;
      aint[476] = 8719;
      aint[477] = 8731;
      aint[478] = 8737;
      aint[479] = 8741;
      aint[480] = 8747;
      aint[481] = 8753;
      aint[482] = 8761;
      aint[483] = 8779;
      aint[484] = 8783;
      aint[485] = 8803;
      aint[486] = 8807;
      aint[487] = 8819;
      aint[488] = 8821;
      aint[489] = 8831;
      aint[490] = 8837;
      aint[491] = 8839;
      aint[492] = 8849;
      aint[493] = 8861;
      aint[494] = 8863;
      aint[495] = 8867;
      aint[496] = 8887;
      aint[497] = 8893;
      aint[498] = 8923;
      aint[499] = 8929;
      aint[500] = 8933;
      aint[501] = 8941;
      aint[502] = 8951;
      aint[503] = 8963;
      aint[504] = 8969;
      aint[505] = 8971;
      aint[506] = 8999;
      aint[507] = 9001;
      aint[508] = 9007;
      aint[509] = 9011;
      aint[510] = 9013;
      aint[511] = 9029;
      aint[512] = 9041;
      aint[513] = 9043;
      aint[514] = 9049;
      aint[515] = 9059;
      aint[516] = 9067;
      aint[517] = 9091;
      aint[518] = 9103;
      aint[519] = 9109;
      aint[520] = 9127;
      aint[521] = 9133;
      aint[522] = 9137;
      aint[523] = 9151;
      aint[524] = 9157;
      aint[525] = 9161;
      aint[526] = 9173;
      aint[527] = 9181;
      aint[528] = 9187;
      aint[529] = 9199;
      aint[530] = 9203;
      aint[531] = 9209;
      aint[532] = 9221;
      aint[533] = 9227;
      aint[534] = 9239;
      aint[535] = 9241;
      aint[536] = 9257;
      aint[537] = 9277;
      aint[538] = 9281;
      aint[539] = 9283;
      aint[540] = 9293;
      aint[541] = 9311;
      aint[542] = 9319;
      aint[543] = 9323;
      aint[544] = 9337;
      aint[545] = 9341;
      aint[546] = 9343;
      aint[547] = 9349;
      aint[548] = 9371;
      aint[549] = 9377;
      aint[550] = 9391;
      aint[551] = 9397;
      aint[552] = 9403;
      aint[553] = 9413;
      aint[554] = 9419;
      aint[555] = 9421;
      aint[556] = 9431;
      aint[557] = 9433;
      aint[558] = 9437;
      aint[559] = 9439;
      aint[560] = 9461;
      aint[561] = 9463;
      aint[562] = 9467;
      aint[563] = 9473;
      aint[564] = 9479;
      aint[565] = 9491;
      aint[566] = 9497;
      aint[567] = 9511;
      aint[568] = 9521;
      aint[569] = 9533;
      aint[570] = 9539;
      aint[571] = 9547;
      aint[572] = 9551;
      aint[573] = 9587;
      aint[574] = 9601;
      aint[575] = 9613;
      aint[576] = 9619;
      aint[577] = 9623;
      aint[578] = 9629;
      aint[579] = 9631;
      aint[580] = 9643;
      aint[581] = 9649;
      aint[582] = 9661;
      aint[583] = 9677;
      aint[584] = 9679;
      aint[585] = 9689;
      aint[586] = 9697;
      aint[587] = 9719;
      aint[588] = 9721;
      aint[589] = 9733;
      aint[590] = 9739;
      aint[591] = 9743;
      aint[592] = 9749;
      aint[593] = 9767;
      aint[594] = 9769;
      aint[595] = 9781;
      aint[596] = 9787;
      aint[597] = 9791;
      aint[598] = 9803;
      aint[599] = 9811;
      aint[600] = 9817;
      aint[601] = 9829;
      aint[602] = 9833;
      aint[603] = 9839;
      aint[604] = 9851;
      aint[605] = 9857;
      aint[606] = 9859;
      aint[607] = 9871;
      aint[608] = 9883;
      aint[609] = 9887;
      aint[610] = 9901;
      aint[611] = 9907;
      aint[612] = 9923;
      aint[613] = 9929;
      aint[614] = 9931;
      aint[615] = 9941;
      aint[616] = 9949;
      aint[617] = 9967;
      aint[618] = 9973;
      spr_u203C_ = aint;

      int i;
      for (int j = i = 0; j != spr_u203C_.length; j = i) {
         int k = spr_u203C_[i];
         i++;
         spr_u2031_.add(BigInteger.valueOf(k));
      }
   }

   public com.spire.presentation.packages.sprvqa spr_u2500__u2020_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = this.spr_u222B__u2020_();
      int recoveredValue4 = (recoveredValue2 + 1);
      int recoveredValue5 = (recoveredValue4 / 2);
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue3)).pow((int)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = java.math.BigInteger.valueOf((long)(2L));
      int recoveredValue9 = ((com.spire.presentation.packages.sprama)(this)).spr_u25A5__u2020_();
      int recoveredValue10 = (recoveredValue9 + 1);
      int recoveredValue11 = (recoveredValue10 / 2);
      java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue8)).pow((int)(recoveredValue11));
      java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue6)).multiply((java.math.BigInteger)(recoveredValue12));
      java.math.BigInteger recoveredValue14 = recoveredValue13;
      java.math.BigInteger recoveredValue15 = java.math.BigInteger.valueOf((long)(2L));
      java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue13)).multiply((java.math.BigInteger)(recoveredValue15));
      java.math.BigInteger recoveredValue17 = recoveredValue16;
      java.math.BigInteger recoveredValue18 = java.math.BigInteger.valueOf((long)(10000L));
      java.math.BigInteger recoveredValue19 = recoveredValue18;
      java.math.BigInteger recoveredValue20 = com.spire.presentation.packages.sprvma.spr_u203C_;
      java.math.BigInteger recoveredValue21 = recoveredValue20;
      java.util.concurrent.LinkedBlockingQueue recoveredValue23 = new java.util.concurrent.LinkedBlockingQueue();
      java.util.concurrent.LinkedBlockingQueue recoveredValue24 = recoveredValue23;
      java.util.List recoveredValue25 = com.spire.presentation.packages.sprama.spr_u2031_;
      java.util.Iterator recoveredValue26 = ((java.util.List)(recoveredValue25)).iterator();
      java.util.Iterator recoveredValue27 = recoveredValue26;
      java.lang.Runtime recoveredValue28 = java.lang.Runtime.getRuntime();
      int recoveredValue29 = ((java.lang.Runtime)(recoveredValue28)).availableProcessors();
      java.util.concurrent.ExecutorService recoveredValue30 = java.util.concurrent.Executors.newFixedThreadPool((int)(recoveredValue29));
      java.util.concurrent.ExecutorService recoveredValue31 = recoveredValue30;
      java.math.BigInteger recoveredValue32 = (java.math.BigInteger)(recoveredValue19);
      java.math.BigInteger recoveredValue33 = (java.math.BigInteger)(recoveredValue21);
      java.math.BigInteger recoveredValue34 = (java.math.BigInteger)(recoveredValue21);
      looprecoveredValue35: while (true) {
         int recoveredValue36 = ((java.math.BigInteger)(recoveredValue34)).compareTo((java.math.BigInteger)(recoveredValue17));
         if (recoveredValue36 >= 0) {
            java.lang.Object recoveredValue37 = null;
            java.lang.Object recoveredValue38 = (java.lang.Object)((java.lang.Object)(recoveredValue37));
            java.util.concurrent.LinkedBlockingQueue recoveredValue39 = (java.util.concurrent.LinkedBlockingQueue)(recoveredValue24);
            looprecoveredValue40: while (true) {
               boolean recoveredValue41 = ((java.util.concurrent.LinkedBlockingQueue)(recoveredValue39)).isEmpty();
               if ((recoveredValue41 ? 1 : 0) != 0) {
                  ((java.util.concurrent.ExecutorService)(recoveredValue31)).shutdown();
                  java.math.BigInteger recoveredValue42 = ((com.spire.presentation.packages.sprvqa)(recoveredValue38)).spr_u201D_;
                  java.math.BigInteger recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprwna recoveredValue44 = ((com.spire.presentation.packages.sprvqa)(recoveredValue38)).spr_u2031_;
                  com.spire.presentation.packages.sprwna recoveredValue45 = recoveredValue44;
                  java.math.BigInteger recoveredValue46 = java.math.BigInteger.valueOf((long)(2L));
                  java.math.BigInteger recoveredValue47 = ((java.math.BigInteger)(recoveredValue33)).divide((java.math.BigInteger)(recoveredValue46));
                  java.math.BigInteger recoveredValue48 = recoveredValue47;
                  java.math.BigInteger recoveredValue49 = ((java.math.BigInteger)(recoveredValue47)).negate();
                  java.math.BigInteger recoveredValue50 = recoveredValue49;
                  int recoveredValue51 = ((java.math.BigInteger)(recoveredValue43)).compareTo((java.math.BigInteger)(recoveredValue48));
                  java.math.BigInteger recoveredValue57;
                  joinrecoveredValue52: {
            if (recoveredValue51 <= 0) {
                     recoveredValue57 = (java.math.BigInteger)(recoveredValue43);
                     break joinrecoveredValue52;
                  } else {
                     java.math.BigInteger recoveredValue54 = ((java.math.BigInteger)(recoveredValue43)).subtract((java.math.BigInteger)(recoveredValue33));
                     java.math.BigInteger recoveredValue55 = recoveredValue54;
                     recoveredValue57 = (java.math.BigInteger)(recoveredValue55);
                     break joinrecoveredValue52;
                  }
                  }
                  int recoveredValue58 = ((java.math.BigInteger)(recoveredValue57)).compareTo((java.math.BigInteger)(recoveredValue50));
                  java.math.BigInteger recoveredValue64;
                  joinrecoveredValue59: {
            if (recoveredValue58 >= 0) {
                     recoveredValue64 = (java.math.BigInteger)(recoveredValue57);
                     break joinrecoveredValue59;
                  } else {
                     java.math.BigInteger recoveredValue61 = ((java.math.BigInteger)(recoveredValue57)).add((java.math.BigInteger)(recoveredValue33));
                     java.math.BigInteger recoveredValue62 = recoveredValue61;
                     recoveredValue64 = (java.math.BigInteger)(recoveredValue62);
                     break joinrecoveredValue59;
                  }
                  }
                  int recoveredValue65 = 0;
                  int recoveredValue66 = (int)(recoveredValue65);
                  int recoveredValue67 = (int)(0);
                  looprecoveredValue68: while (true) {
                     if (recoveredValue67 >= recoveredValue2) {
                        com.spire.presentation.packages.sprvqa recoveredValue70 = new com.spire.presentation.packages.sprvqa((com.spire.presentation.packages.sprwna)(recoveredValue45), (java.math.BigInteger)(recoveredValue64));
                        return (com.spire.presentation.packages.sprvqa)(recoveredValue70);
                     } else {
                        java.math.BigInteger[] recoveredValue71 = ((com.spire.presentation.packages.sprwna)(recoveredValue45)).spr_u201D_;
                        java.math.BigInteger recoveredValue72 = recoveredValue71[recoveredValue66];
                        java.math.BigInteger recoveredValue73 = recoveredValue72;
                        int recoveredValue74 = ((java.math.BigInteger)(recoveredValue72)).compareTo((java.math.BigInteger)(recoveredValue48));
                        joinrecoveredValue75: {
                  if (recoveredValue74 <= 0) {
                           
                           break joinrecoveredValue75;
                        } else {
                           java.math.BigInteger[] recoveredValue77 = ((com.spire.presentation.packages.sprwna)(recoveredValue45)).spr_u201D_;
                           java.math.BigInteger recoveredValue78 = ((java.math.BigInteger)(recoveredValue73)).subtract((java.math.BigInteger)(recoveredValue33));
                           ((java.lang.Object[])(recoveredValue77))[recoveredValue66] = recoveredValue78;
                           
                           break joinrecoveredValue75;
                        }
                        }
                        int recoveredValue80 = ((java.math.BigInteger)(recoveredValue73)).compareTo((java.math.BigInteger)(recoveredValue50));
                        joinrecoveredValue81: {
                  if (recoveredValue80 >= 0) {
                           
                           break joinrecoveredValue81;
                        } else {
                           java.math.BigInteger[] recoveredValue83 = ((com.spire.presentation.packages.sprwna)(recoveredValue45)).spr_u201D_;
                           java.math.BigInteger recoveredValue84 = ((java.math.BigInteger)(recoveredValue73)).add((java.math.BigInteger)(recoveredValue33));
                           ((java.lang.Object[])(recoveredValue83))[recoveredValue66] = recoveredValue84;
                           
                           break joinrecoveredValue81;
                        }
                        }
                        int recoveredValue86 = recoveredValue66 + (1);
                        int recoveredValue87 = (int)(recoveredValue86);
                        int recoveredValue88 = (int)(recoveredValue86);
                        recoveredValue66 = recoveredValue87;
                        recoveredValue67 = recoveredValue88;
                        continue looprecoveredValue68;
                     }
                  }
               } else {
                  java.util.concurrent.Future recoveredValue115;
                  java.util.concurrent.Future recoveredValue116;
                  java.util.concurrent.Future recoveredValue117;
                  com.spire.presentation.packages.sprgna recoveredValue118;
                  tryExitrecoveredValue89: {
            tryExitrecoveredValue90: {
            try {
                     java.lang.Object recoveredValue91 = ((java.util.concurrent.LinkedBlockingQueue)(recoveredValue24)).take();
                     java.util.concurrent.Future recoveredValue92 = (java.util.concurrent.Future)((java.lang.Object)(recoveredValue91));
                     java.util.concurrent.Future recoveredValue93 = recoveredValue92;
                     java.lang.Object recoveredValue94 = ((java.util.concurrent.LinkedBlockingQueue)(recoveredValue24)).poll();
                     java.util.concurrent.Future recoveredValue95 = (java.util.concurrent.Future)((java.lang.Object)(recoveredValue94));
                     java.util.concurrent.Future recoveredValue96 = recoveredValue95;
                     if (recoveredValue95 != null) {
                        com.spire.presentation.packages.sprjva recoveredValue102 = new com.spire.presentation.packages.sprjva((com.spire.presentation.packages.sprama)(this), (com.spire.presentation.packages.sprgna)(((com.spire.presentation.packages.sprgna)((java.lang.Object)((((java.util.concurrent.Future)(recoveredValue93)).get()))))), (com.spire.presentation.packages.sprgna)(((com.spire.presentation.packages.sprgna)((java.lang.Object)((((java.util.concurrent.Future)(recoveredValue96)).get()))))), (com.spire.presentation.packages.sprzpa)(null));
                        java.util.concurrent.Future recoveredValue103 = ((java.util.concurrent.ExecutorService)(recoveredValue31)).submit((java.util.concurrent.Callable)(recoveredValue102));
                        java.util.concurrent.Future recoveredValue104 = recoveredValue103;
                        boolean recoveredValue105 = ((java.util.concurrent.LinkedBlockingQueue)(recoveredValue24)).add((java.lang.Object)(recoveredValue104));
                        recoveredValue115 = (java.util.concurrent.Future)(recoveredValue93);
            recoveredValue116 = (java.util.concurrent.Future)(recoveredValue96);
            recoveredValue117 = (java.util.concurrent.Future)(recoveredValue104);
                        break tryExitrecoveredValue89;
                     } else {
                        java.lang.Object recoveredValue107 = ((java.util.concurrent.Future)(recoveredValue93)).get();
                        com.spire.presentation.packages.sprgna recoveredValue108 = (com.spire.presentation.packages.sprgna)((java.lang.Object)(recoveredValue107));
                        com.spire.presentation.packages.sprgna recoveredValue109 = recoveredValue108;
                        recoveredValue118 = (com.spire.presentation.packages.sprgna)(recoveredValue109);
                        break tryExitrecoveredValue90;
                     }
                  } catch (java.lang.Exception recoveredValue111) {
                     java.lang.IllegalStateException recoveredValue114 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue111)).toString())));
                     throw recoveredValue114;
                  }
                  }
                  ((java.util.concurrent.ExecutorService)(recoveredValue31)).shutdown();
                  java.math.BigInteger recoveredValue119 = ((com.spire.presentation.packages.sprvqa)(recoveredValue118)).spr_u201D_;
                  java.math.BigInteger recoveredValue120 = recoveredValue119;
                  com.spire.presentation.packages.sprwna recoveredValue121 = ((com.spire.presentation.packages.sprvqa)(recoveredValue118)).spr_u2031_;
                  com.spire.presentation.packages.sprwna recoveredValue122 = recoveredValue121;
                  java.math.BigInteger recoveredValue123 = java.math.BigInteger.valueOf((long)(2L));
                  java.math.BigInteger recoveredValue124 = ((java.math.BigInteger)(recoveredValue33)).divide((java.math.BigInteger)(recoveredValue123));
                  java.math.BigInteger recoveredValue125 = recoveredValue124;
                  java.math.BigInteger recoveredValue126 = ((java.math.BigInteger)(recoveredValue124)).negate();
                  java.math.BigInteger recoveredValue127 = recoveredValue126;
                  int recoveredValue128 = ((java.math.BigInteger)(recoveredValue120)).compareTo((java.math.BigInteger)(recoveredValue125));
                  java.math.BigInteger recoveredValue134;
                  joinrecoveredValue129: {
            if (recoveredValue128 <= 0) {
                     recoveredValue134 = (java.math.BigInteger)(recoveredValue120);
                     break joinrecoveredValue129;
                  } else {
                     java.math.BigInteger recoveredValue131 = ((java.math.BigInteger)(recoveredValue120)).subtract((java.math.BigInteger)(recoveredValue33));
                     java.math.BigInteger recoveredValue132 = recoveredValue131;
                     recoveredValue134 = (java.math.BigInteger)(recoveredValue132);
                     break joinrecoveredValue129;
                  }
                  }
                  int recoveredValue135 = ((java.math.BigInteger)(recoveredValue134)).compareTo((java.math.BigInteger)(recoveredValue127));
                  java.math.BigInteger recoveredValue141;
                  joinrecoveredValue136: {
            if (recoveredValue135 >= 0) {
                     recoveredValue141 = (java.math.BigInteger)(recoveredValue134);
                     break joinrecoveredValue136;
                  } else {
                     java.math.BigInteger recoveredValue138 = ((java.math.BigInteger)(recoveredValue134)).add((java.math.BigInteger)(recoveredValue33));
                     java.math.BigInteger recoveredValue139 = recoveredValue138;
                     recoveredValue141 = (java.math.BigInteger)(recoveredValue139);
                     break joinrecoveredValue136;
                  }
                  }
                  int recoveredValue142 = 0;
                  int recoveredValue143 = (int)(recoveredValue142);
                  int recoveredValue144 = (int)(0);
                  looprecoveredValue145: while (true) {
                     if (recoveredValue144 >= recoveredValue2) {
                        com.spire.presentation.packages.sprvqa recoveredValue147 = new com.spire.presentation.packages.sprvqa((com.spire.presentation.packages.sprwna)(recoveredValue122), (java.math.BigInteger)(recoveredValue141));
                        return (com.spire.presentation.packages.sprvqa)(recoveredValue147);
                     } else {
                        java.math.BigInteger[] recoveredValue148 = ((com.spire.presentation.packages.sprwna)(recoveredValue122)).spr_u201D_;
                        java.math.BigInteger recoveredValue149 = recoveredValue148[recoveredValue143];
                        java.math.BigInteger recoveredValue150 = recoveredValue149;
                        int recoveredValue151 = ((java.math.BigInteger)(recoveredValue149)).compareTo((java.math.BigInteger)(recoveredValue125));
                        joinrecoveredValue152: {
                  if (recoveredValue151 <= 0) {
                           
                           break joinrecoveredValue152;
                        } else {
                           java.math.BigInteger[] recoveredValue154 = ((com.spire.presentation.packages.sprwna)(recoveredValue122)).spr_u201D_;
                           java.math.BigInteger recoveredValue155 = ((java.math.BigInteger)(recoveredValue150)).subtract((java.math.BigInteger)(recoveredValue33));
                           ((java.lang.Object[])(recoveredValue154))[recoveredValue143] = recoveredValue155;
                           
                           break joinrecoveredValue152;
                        }
                        }
                        int recoveredValue157 = ((java.math.BigInteger)(recoveredValue150)).compareTo((java.math.BigInteger)(recoveredValue127));
                        joinrecoveredValue158: {
                  if (recoveredValue157 >= 0) {
                           
                           break joinrecoveredValue158;
                        } else {
                           java.math.BigInteger[] recoveredValue160 = ((com.spire.presentation.packages.sprwna)(recoveredValue122)).spr_u201D_;
                           java.math.BigInteger recoveredValue161 = ((java.math.BigInteger)(recoveredValue150)).add((java.math.BigInteger)(recoveredValue33));
                           ((java.lang.Object[])(recoveredValue160))[recoveredValue143] = recoveredValue161;
                           
                           break joinrecoveredValue158;
                        }
                        }
                        int recoveredValue163 = recoveredValue143 + (1);
                        int recoveredValue164 = (int)(recoveredValue163);
                        int recoveredValue165 = (int)(recoveredValue163);
                        recoveredValue143 = recoveredValue164;
                        recoveredValue144 = recoveredValue165;
                        continue looprecoveredValue145;
                     }
                  }
            
                  }
                  java.lang.Object recoveredValue166 = (java.lang.Object)((java.lang.Object)(recoveredValue38));
                  java.util.concurrent.LinkedBlockingQueue recoveredValue167 = (java.util.concurrent.LinkedBlockingQueue)(recoveredValue24);
                  recoveredValue38 = recoveredValue166;
                  recoveredValue39 = recoveredValue167;
                  continue looprecoveredValue40;
               }
            }
         } else {
            boolean recoveredValue168 = ((java.util.Iterator)(recoveredValue27)).hasNext();
            java.math.BigInteger recoveredValue177;
            joinrecoveredValue169: {
      if ((recoveredValue168 ? 1 : 0) == 0) {
               java.math.BigInteger recoveredValue170 = ((java.math.BigInteger)(recoveredValue32)).nextProbablePrime();
               java.math.BigInteger recoveredValue171 = recoveredValue170;
               recoveredValue177 = (java.math.BigInteger)(recoveredValue171);
               break joinrecoveredValue169;
            } else {
               java.lang.Object recoveredValue173 = ((java.util.Iterator)(recoveredValue27)).next();
               java.math.BigInteger recoveredValue174 = (java.math.BigInteger)((java.lang.Object)(recoveredValue173));
               java.math.BigInteger recoveredValue175 = recoveredValue174;
               recoveredValue177 = (java.math.BigInteger)(recoveredValue175);
               break joinrecoveredValue169;
            }
            }
            com.spire.presentation.packages.sprqsa recoveredValue180 = new com.spire.presentation.packages.sprqsa((com.spire.presentation.packages.sprama)(this), (int)((((java.math.BigInteger)(recoveredValue177)).intValue())), (com.spire.presentation.packages.sprzpa)(null));
            java.util.concurrent.Future recoveredValue181 = ((java.util.concurrent.ExecutorService)(recoveredValue31)).submit((java.util.concurrent.Callable)(recoveredValue180));
            java.util.concurrent.Future recoveredValue182 = recoveredValue181;
            boolean recoveredValue183 = ((java.util.concurrent.LinkedBlockingQueue)(recoveredValue24)).add((java.lang.Object)(recoveredValue182));
            java.math.BigInteger recoveredValue184 = ((java.math.BigInteger)(recoveredValue33)).multiply((java.math.BigInteger)(recoveredValue177));
            java.math.BigInteger recoveredValue185 = recoveredValue184;
            java.math.BigInteger recoveredValue186 = (java.math.BigInteger)(recoveredValue177);
            java.math.BigInteger recoveredValue187 = (java.math.BigInteger)(recoveredValue185);
            java.math.BigInteger recoveredValue188 = (java.math.BigInteger)(recoveredValue185);
            recoveredValue32 = recoveredValue186;
            recoveredValue33 = recoveredValue187;
            recoveredValue34 = recoveredValue188;
            continue looprecoveredValue35;
         }
      }
   }

   public byte[] spr_u2547__u2021_/* $VF was: spr╇‡ */() {
      return sprona.spr_u252D__u2020_/* $VF was: spr┭† */(this.spr_u2026_);
   }

   @Override
   public Object clone() {
      return new sprama((int[])this.spr_u2026_.clone());
   }

   public sprama(int[] aint) {
      this.spr_u2026_ = aint;
   }

   public void spr_u2539__u2020_/* $VF was: spr┹† */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = j) {
         int l = j;
         int i1 = this.spr_u2026_[j] - i;
         j++;
         this.spr_u2026_[l] = i1;
      }
   }

   @Override
   public sprama spr_u222C_/* $VF was: spr∬ */(sprama sprama, int i) {
      sprama spramax = this.spr_u21A0_/* $VF was: spr↠ */(sprama);
      spramax.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      return spramax;
   }

   @Override
   public sprama spr_u2247_/* $VF was: spr≇ */() {
      return (sprama)this.clone();
   }

   public static sprama spr_u253E__u2021_/* $VF was: spr┾‡ */(byte[] abyte, int i) {
      return new sprama(sprona.spr_u2504__u2020_/* $VF was: spr┄† */(abyte, i));
   }

   public static sprama spr_u2550__u2020_/* $VF was: spr═† */(InputStream inputstream, int i, int j) throws IOException {
      return new sprama(sprona.spr_u2544__u2021_/* $VF was: spr╄‡ */(inputstream, i, j));
   }

   public sprama spr_u215A__u2021_/* $VF was: spr⅚‡ */(int i) {
      int j = this.spr_u2026_.length;
      int k = 0;
      sprama spramaxxxxx;
      (spramaxxxxx = new sprama(j + 1)).spr_u2026_[0] = 1;
      sprama spramax = new sprama(j + 1);
      sprama spramaxx = new sprama(j + 1);
      spramaxx.spr_u2026_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, j + 1);
      spramaxx.spr_u2557__u2020_/* $VF was: spr╗† */(2);
      sprama spramaxxx;
      sprama spramaxxxx = spramaxxx = new sprama(j + 1);
      spramaxxxx.spr_u2026_[0] = 1;
      spramaxxxx.spr_u2026_[j] = 1;

      do {
         spramaxxxx = spramaxx;

         while (spramaxxxx.spr_u2026_[0] != 0) {
            if (spramaxx.spr_u2510__u2020_/* $VF was: spr┐† */()) {
               if (spramaxxxxx.spr_u2026_[j] != 0) {
                  return null;
               }

               sprama spramaxxxxx__local1316_23 = new sprama(j);
               int l = 0;
               k %= j;

               int i1;
               for (int k1 = i1 = j - 1; k1 >= 0; k1 = i1) {
                  if ((l = i1 - k) < 0) {
                     l += j;
                  }

                  int k2 = spramaxxxxx__local1316_23.spr_u2026_[i1];
                  i1--;
                  spramaxxxxx__local1316_23.spr_u2026_[l] = k2;
               }

               return this.spr_u2555__u2020_/* $VF was: spr╕† */(spramaxxxxx__local1316_23, i);
            }

            if (spramaxx.spr_u25A5__u2020_/* $VF was: spr▥† */() < spramaxxx.spr_u25A5__u2020_/* $VF was: spr▥† */()) {
               spramaxxxx = spramaxx;
               spramaxx = spramaxxx;
               spramaxxx = spramaxxxx;
               spramaxxxx = spramaxxxxx;
               spramaxxxxx = spramax;
               spramax = spramaxxxx;
            }

            spramaxxxx = spramaxx;
            spramaxx.spr_u252C__u2021_/* $VF was: spr┬‡ */(spramaxxx, 2);
            spramaxxxxx.spr_u252C__u2021_/* $VF was: spr┬‡ */(spramax, 2);
         }

         int j1;
         for (int l1 = j1 = 1; l1 <= j; l1 = j1) {
            spramaxx.spr_u2026_[j1 - 1] = spramaxx.spr_u2026_[j1];
            int j2 = j + 1 - j1;
            int i2 = spramax.spr_u2026_[j - j1];
            j1++;
            spramax.spr_u2026_[j2] = i2;
         }

         spramaxx.spr_u2026_[j] = 0;
         k++;
         spramax.spr_u2026_[0] = 0;
      } while (!spramaxx.spr_u2446__u2020_/* $VF was: spr⑆† */());

      return null;
   }

   public int spr_u252D__u2021_/* $VF was: spr┭‡ */(int i) {
      int j = 0;

      int k;
      for (int l = k = 0; l != this.spr_u2026_.length; l = ++k) {
         if (this.spr_u2026_[k] == i) {
            j++;
         }
      }

      return j;
   }

   public void spr_u2122__u2021_/* $VF was: spr™‡ */(sprama sprama, int i) {
      this.spr_u251A__u2020_/* $VF was: spr┚† */(sprama);
      this.spr_u2507__u2020_/* $VF was: spr┇† */(i);
   }

   public static sprama spr_u253E__u2020_/* $VF was: spr┾† */(InputStream inputstream, int i) throws IOException {
      return new sprama(sprona.spr_u258F__u2021_/* $VF was: spr▏‡ */(inputstream, i));
   }

   public void spr_u252C__u2021_/* $VF was: spr┬‡ */(sprama sprama, int i) {
      this.spr_u2528__u2020_/* $VF was: spr┨† */(sprama);
      this.spr_u2507__u2020_/* $VF was: spr┇† */(i);
   }

   public sprama(sprwna sprwna) {
      int[] aint1 = new int[sprwna.spr_u201D_.length];
      boolean flag = true;
      this.spr_u2026_ = aint1;

      int i;
      for (int k = i = 0; k < sprwna.spr_u201D_.length; k = i) {
         int[] aint = this.spr_u2026_;
         int j = i;
         int l = sprwna.spr_u201D_[i].intValue();
         i++;
         aint[j] = l;
      }
   }

   public byte[] spr_u2533__u2020_/* $VF was: spr┳† */(int i) {
      return sprona.spr_u2102__u2021_/* $VF was: sprℂ‡ */(this.spr_u2026_, i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }
   }

   public static sprama spr_u322D__u20DF__u2021_/* $VF was: spr㈭⃟‡ */(byte[] abyte, int i) {
      return new sprama(sprona.spr_u2522__u2021_/* $VF was: spr┢‡ */(abyte, i));
   }

   private /* synthetic */ void spr_u2528__u2021_(sprama arg0, int arg1, int arg2, int arg3) {
        int n;
        int n2 = this.spr_u2026_.length;
        int n3 = n = arg2;
        while (n3 < n2) {
            sprama sprama2 = this;
            int n4 = n;
            int n5 = (sprama2.spr_u2026_[n] - arg0.spr_u2026_[n4 - arg2] * arg1) % arg3;
            sprama2.spr_u2026_[n4] = n5;
            n3 = ++n;
        }
    }

   private /* synthetic */ boolean spr_u2446__u2020_() {
        int n;
        int n2 = n = 0;
        while (n2 < this.spr_u2026_.length) {
            if (this.spr_u2026_[n] != 0) {
                return false;
            }
            n2 = ++n;
        }
        return true;
    }

   private void spr_u233E__u2020_(int[] arg0) {
      int recoveredValue0 = 1;
      int recoveredValue1 = (int)(recoveredValue0);
      looprecoveredValue2: while (true) {
         if (recoveredValue1 == 0) {
            return;
         } else {
            int recoveredValue3 = 0;
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue3);
            int recoveredValue6 = (int)(recoveredValue4);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               int recoveredValue9 = arg0.length;
               int recoveredValue10 = (recoveredValue9 - 1);
               if (recoveredValue7 == recoveredValue10) {
                  int recoveredValue11 = (int)(recoveredValue5);
                  recoveredValue1 = recoveredValue11;
                  continue looprecoveredValue2;
               } else {
                  int recoveredValue12 = arg0[recoveredValue6];
                  int recoveredValue13 = (recoveredValue6 + 1);
                  int recoveredValue14 = arg0[recoveredValue13];
                  if (recoveredValue12 <= recoveredValue14) {
                     int recoveredValue15 = recoveredValue6 + (1);
                     int recoveredValue16 = (int)(recoveredValue5);
                     int recoveredValue17 = (int)(recoveredValue15);
                     int recoveredValue18 = (int)(recoveredValue15);
                     recoveredValue5 = recoveredValue16;
                     recoveredValue6 = recoveredValue17;
                     recoveredValue7 = recoveredValue18;
                     continue looprecoveredValue8;
                  } else {
                     int recoveredValue19 = arg0[recoveredValue6];
                     int recoveredValue20 = recoveredValue19;
                     int recoveredValue21 = (recoveredValue6 + 1);
                     int recoveredValue22 = arg0[recoveredValue21];
                     arg0[recoveredValue6] = recoveredValue22;
                     int recoveredValue23 = (recoveredValue6 + 1);
                     arg0[recoveredValue23] = recoveredValue20;
                     int recoveredValue24 = 1;
                     int recoveredValue25 = recoveredValue6 + (1);
                     int recoveredValue26 = (int)(recoveredValue24);
                     int recoveredValue27 = (int)(recoveredValue25);
                     int recoveredValue28 = (int)(recoveredValue25);
                     recoveredValue5 = recoveredValue26;
                     recoveredValue6 = recoveredValue27;
                     recoveredValue7 = recoveredValue28;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprama spr_u2042__u2020_(com.spire.presentation.packages.sprama arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 32) {
         int recoveredValue7 = (recoveredValue6 / 2);
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprama recoveredValue11 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u250E__u2021_((int[])(recoveredValue1), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprama recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprama recoveredValue15 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u3004__u201D_((int[])(recoveredValue1), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprama recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprama recoveredValue19 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u250E__u2021_((int[])(recoveredValue3), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprama recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprama recoveredValue23 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u3004__u201D_((int[])(recoveredValue3), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprama recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprama)(recoveredValue12)).clone();
         com.spire.presentation.packages.sprama recoveredValue26 = (com.spire.presentation.packages.sprama)(recoveredValue25);
         com.spire.presentation.packages.sprama recoveredValue27 = recoveredValue26;
         ((com.spire.presentation.packages.sprama)(recoveredValue27)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue16));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprama)(recoveredValue20)).clone();
         com.spire.presentation.packages.sprama recoveredValue29 = (com.spire.presentation.packages.sprama)(recoveredValue28);
         com.spire.presentation.packages.sprama recoveredValue30 = recoveredValue29;
         ((com.spire.presentation.packages.sprama)(recoveredValue30)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue24));
         com.spire.presentation.packages.sprama recoveredValue31 = recoveredValue12.spr_u2042__u2020_((com.spire.presentation.packages.sprama)(recoveredValue20));
         com.spire.presentation.packages.sprama recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprama recoveredValue33 = recoveredValue16.spr_u2042__u2020_((com.spire.presentation.packages.sprama)(recoveredValue24));
         com.spire.presentation.packages.sprama recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprama recoveredValue35 = recoveredValue27.spr_u2042__u2020_((com.spire.presentation.packages.sprama)(recoveredValue30));
         com.spire.presentation.packages.sprama recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.sprama)(recoveredValue36)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue32));
         ((com.spire.presentation.packages.sprama)(recoveredValue36)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue34));
         com.spire.presentation.packages.sprama recoveredValue40 = new com.spire.presentation.packages.sprama((int)(((((2 * recoveredValue6)) - 1))));
         com.spire.presentation.packages.sprama recoveredValue41 = recoveredValue40;
         int recoveredValue42 = 0;
         int recoveredValue43 = (int)(recoveredValue42);
         int recoveredValue44 = (int)(0);
         looprecoveredValue45: while (true) {
            int[] recoveredValue46 = ((com.spire.presentation.packages.sprama)(recoveredValue32)).spr_u2026_;
            int recoveredValue47 = recoveredValue46.length;
            if (recoveredValue44 >= recoveredValue47) {
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  int[] recoveredValue52 = ((com.spire.presentation.packages.sprama)(recoveredValue36)).spr_u2026_;
                  int recoveredValue53 = recoveredValue52.length;
                  if (recoveredValue50 >= recoveredValue53) {
                     int recoveredValue54 = 0;
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(0);
                     looprecoveredValue57: while (true) {
                        int[] recoveredValue58 = ((com.spire.presentation.packages.sprama)(recoveredValue34)).spr_u2026_;
                        int recoveredValue59 = recoveredValue58.length;
                        if (recoveredValue56 >= recoveredValue59) {
                           return (com.spire.presentation.packages.sprama)(recoveredValue41);
                        } else {
                           int[] recoveredValue60 = ((com.spire.presentation.packages.sprama)(recoveredValue41)).spr_u2026_;
                           int recoveredValue61 = (2 * recoveredValue8);
                           int recoveredValue62 = (recoveredValue61 + recoveredValue55);
                           int recoveredValue63 = recoveredValue60[recoveredValue62];
                           int[] recoveredValue64 = ((com.spire.presentation.packages.sprama)(recoveredValue34)).spr_u2026_;
                           int recoveredValue65 = recoveredValue64[recoveredValue55];
                           int recoveredValue66 = (recoveredValue63 + recoveredValue65);
                           int recoveredValue67 = recoveredValue55 + (1);
                           recoveredValue60[recoveredValue62] = recoveredValue66;
                           int recoveredValue68 = (int)(recoveredValue67);
                           int recoveredValue69 = (int)(recoveredValue67);
                           recoveredValue55 = recoveredValue68;
                           recoveredValue56 = recoveredValue69;
                           continue looprecoveredValue57;
                        }
                     }
                  } else {
                     int[] recoveredValue70 = ((com.spire.presentation.packages.sprama)(recoveredValue41)).spr_u2026_;
                     int recoveredValue71 = (recoveredValue8 + recoveredValue49);
                     int recoveredValue72 = recoveredValue70[recoveredValue71];
                     int[] recoveredValue73 = ((com.spire.presentation.packages.sprama)(recoveredValue36)).spr_u2026_;
                     int recoveredValue74 = recoveredValue73[recoveredValue49];
                     int recoveredValue75 = (recoveredValue72 + recoveredValue74);
                     int recoveredValue76 = recoveredValue49 + (1);
                     recoveredValue70[recoveredValue71] = recoveredValue75;
                     int recoveredValue77 = (int)(recoveredValue76);
                     int recoveredValue78 = (int)(recoveredValue76);
                     recoveredValue49 = recoveredValue77;
                     recoveredValue50 = recoveredValue78;
                     continue looprecoveredValue51;
                  }
               }
            } else {
               int[] recoveredValue79 = ((com.spire.presentation.packages.sprama)(recoveredValue41)).spr_u2026_;
               int[] recoveredValue80 = ((com.spire.presentation.packages.sprama)(recoveredValue32)).spr_u2026_;
               int recoveredValue81 = recoveredValue80[recoveredValue43];
               int recoveredValue82 = recoveredValue43 + (1);
               recoveredValue79[recoveredValue43] = recoveredValue81;
               int recoveredValue83 = (int)(recoveredValue82);
               int recoveredValue84 = (int)(recoveredValue82);
               recoveredValue43 = recoveredValue83;
               recoveredValue44 = recoveredValue84;
               continue looprecoveredValue45;
            }
         }
      } else {
         int recoveredValue85 = (2 * recoveredValue6);
         int recoveredValue86 = (recoveredValue85 - 1);
         int recoveredValue87 = recoveredValue86;
         com.spire.presentation.packages.sprama recoveredValue90 = new com.spire.presentation.packages.sprama((int[])((new int[recoveredValue87])));
         com.spire.presentation.packages.sprama recoveredValue91 = recoveredValue90;
         int recoveredValue92 = 0;
         int recoveredValue93 = (int)(recoveredValue92);
         int recoveredValue94 = (int)(0);
         looprecoveredValue95: while (true) {
            if (recoveredValue94 >= recoveredValue87) {
               return (com.spire.presentation.packages.sprama)(recoveredValue91);
            } else {
               int recoveredValue96 = (recoveredValue93 - recoveredValue6);
               int recoveredValue97 = (recoveredValue96 + 1);
               int recoveredValue98 = java.lang.Math.max((int)(0), (int)(recoveredValue97));
               int recoveredValue99 = recoveredValue98;
               int recoveredValue100 = (int)(recoveredValue99);
               int recoveredValue101 = (int)(recoveredValue98);
               looprecoveredValue102: while (true) {
                  int recoveredValue103 = (recoveredValue6 - 1);
                  int recoveredValue104 = java.lang.Math.min((int)(recoveredValue93), (int)(recoveredValue103));
                  if (recoveredValue101 > recoveredValue104) {
                     int recoveredValue105 = recoveredValue93 + (1);
                     int recoveredValue106 = (int)(recoveredValue105);
                     int recoveredValue107 = (int)(recoveredValue105);
                     recoveredValue93 = recoveredValue106;
                     recoveredValue94 = recoveredValue107;
                     continue looprecoveredValue95;
                  } else {
                     int[] recoveredValue108 = ((com.spire.presentation.packages.sprama)(recoveredValue91)).spr_u2026_;
                     int recoveredValue109 = recoveredValue108[recoveredValue93];
                     int recoveredValue110 = recoveredValue3[recoveredValue100];
                     int recoveredValue111 = (recoveredValue93 - recoveredValue100);
                     int recoveredValue112 = recoveredValue1[recoveredValue111];
                     int recoveredValue113 = (recoveredValue110 * recoveredValue112);
                     int recoveredValue114 = (recoveredValue109 + recoveredValue113);
                     int recoveredValue115 = recoveredValue100 + (1);
                     recoveredValue108[recoveredValue93] = recoveredValue114;
                     int recoveredValue116 = (int)(recoveredValue115);
                     int recoveredValue117 = (int)(recoveredValue115);
                     recoveredValue100 = recoveredValue116;
                     recoveredValue101 = recoveredValue117;
                     continue looprecoveredValue102;
                  }
               }
            }
         }
      }
   }

   private java.math.BigInteger spr_u222B__u2020_() {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprvma.spr_u2031_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      java.math.BigInteger recoveredValue3 = (java.math.BigInteger)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int[] recoveredValue7 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
         int recoveredValue8 = recoveredValue7.length;
         if (recoveredValue5 >= recoveredValue8) {
            return (java.math.BigInteger)(recoveredValue3);
         } else {
            int[] recoveredValue9 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue10 = recoveredValue9[recoveredValue4];
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue12 = recoveredValue11[recoveredValue4];
            int recoveredValue13 = (recoveredValue10 * recoveredValue12);
            long recoveredValue14 = (long)(recoveredValue13);
            int recoveredValue15 = recoveredValue4 + (1);
            java.math.BigInteger recoveredValue16 = java.math.BigInteger.valueOf((long)(recoveredValue14));
            java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue3)).add((java.math.BigInteger)(recoveredValue16));
            java.math.BigInteger recoveredValue18 = recoveredValue17;
            java.math.BigInteger recoveredValue19 = (java.math.BigInteger)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue15);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue3 = recoveredValue19;
            recoveredValue4 = recoveredValue20;
            recoveredValue5 = recoveredValue21;
            continue looprecoveredValue6;
         }
      }
   }

   private boolean spr_u25D1__u2020_() {
      int recoveredValue0 = 1;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(1);
      looprecoveredValue3: while (true) {
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue7 = recoveredValue6[0];
            int recoveredValue8 = java.lang.Math.abs((int)(recoveredValue7));
            if (recoveredValue8 != 1) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            int[] recoveredValue9 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue10 = recoveredValue9[recoveredValue1];
            if (recoveredValue10 == 0) {
               int recoveredValue11 = recoveredValue1 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue1 = recoveredValue12;
               recoveredValue2 = recoveredValue13;
               continue looprecoveredValue3;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }

   private com.spire.presentation.packages.sprama spr_u2555__u2020_(com.spire.presentation.packages.sprama arg0, int arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprhpa.spr_u250C__u2020_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = 2;
         com.spire.presentation.packages.sprama recoveredValue2 = (com.spire.presentation.packages.sprama)(arg0);
         int recoveredValue3 = (int)(recoveredValue1);
         int recoveredValue4 = (int)(2);
         looprecoveredValue5: while (true) {
            if (recoveredValue4 >= arg1) {
               return (com.spire.presentation.packages.sprama)(recoveredValue2);
            } else {
               int recoveredValue6 = (recoveredValue3 * 2);
               int recoveredValue7 = recoveredValue6;
               com.spire.presentation.packages.sprama recoveredValue13 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u250E__u2021_((int[])((((com.spire.presentation.packages.sprama)(recoveredValue2)).spr_u2026_)), (int)(((((com.spire.presentation.packages.sprama)(recoveredValue2)).spr_u2026_).length))))));
               com.spire.presentation.packages.sprama recoveredValue14 = recoveredValue13;
               recoveredValue14.spr_u224B__u2020_((int)(recoveredValue7));
               com.spire.presentation.packages.sprama recoveredValue15 = ((com.spire.presentation.packages.sprama)(this)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue2), (int)(recoveredValue7));
               com.spire.presentation.packages.sprama recoveredValue16 = ((com.spire.presentation.packages.sprama)(recoveredValue15)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue2), (int)(recoveredValue7));
               com.spire.presentation.packages.sprama recoveredValue17 = recoveredValue16;
               ((com.spire.presentation.packages.sprama)(recoveredValue14)).spr_u2122__u2021_((com.spire.presentation.packages.sprama)(recoveredValue16), (int)(recoveredValue7));
               com.spire.presentation.packages.sprama recoveredValue18 = recoveredValue14;
               com.spire.presentation.packages.sprama recoveredValue19 = (com.spire.presentation.packages.sprama)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue7);
               int recoveredValue21 = (int)(recoveredValue7);
               recoveredValue2 = recoveredValue19;
               recoveredValue3 = recoveredValue20;
               recoveredValue4 = recoveredValue21;
               continue looprecoveredValue5;
            }
         }
      } else {
         if (arg1 != 2048) {
            int recoveredValue22 = 2;
            com.spire.presentation.packages.sprama recoveredValue23 = (com.spire.presentation.packages.sprama)(arg0);
            int recoveredValue24 = (int)(recoveredValue22);
            int recoveredValue25 = (int)(2);
            looprecoveredValue26: while (true) {
               if (recoveredValue25 >= arg1) {
                  return (com.spire.presentation.packages.sprama)(recoveredValue23);
               } else {
                  int recoveredValue27 = (recoveredValue24 * 2);
                  int recoveredValue28 = recoveredValue27;
                  com.spire.presentation.packages.sprama recoveredValue34 = new com.spire.presentation.packages.sprama((int[])((com.spire.presentation.packages.sprzra.spr_u250E__u2021_((int[])((((com.spire.presentation.packages.sprama)(recoveredValue23)).spr_u2026_)), (int)(((((com.spire.presentation.packages.sprama)(recoveredValue23)).spr_u2026_).length))))));
                  com.spire.presentation.packages.sprama recoveredValue35 = recoveredValue34;
                  recoveredValue35.spr_u224B__u2020_((int)(recoveredValue28));
                  com.spire.presentation.packages.sprama recoveredValue36 = ((com.spire.presentation.packages.sprama)(this)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue23), (int)(recoveredValue28));
                  com.spire.presentation.packages.sprama recoveredValue37 = ((com.spire.presentation.packages.sprama)(recoveredValue36)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue23), (int)(recoveredValue28));
                  com.spire.presentation.packages.sprama recoveredValue38 = recoveredValue37;
                  ((com.spire.presentation.packages.sprama)(recoveredValue35)).spr_u2122__u2021_((com.spire.presentation.packages.sprama)(recoveredValue37), (int)(recoveredValue28));
                  com.spire.presentation.packages.sprama recoveredValue39 = recoveredValue35;
                  com.spire.presentation.packages.sprama recoveredValue40 = (com.spire.presentation.packages.sprama)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue28);
                  int recoveredValue42 = (int)(recoveredValue28);
                  recoveredValue23 = recoveredValue40;
                  recoveredValue24 = recoveredValue41;
                  recoveredValue25 = recoveredValue42;
                  continue looprecoveredValue26;
               }
            }
         } else {
            com.spire.presentation.packages.spryta recoveredValue44 = new com.spire.presentation.packages.spryta((com.spire.presentation.packages.sprama)(this));
            com.spire.presentation.packages.spryta recoveredValue45 = recoveredValue44;
            com.spire.presentation.packages.spryta recoveredValue47 = new com.spire.presentation.packages.spryta((com.spire.presentation.packages.sprama)(arg0));
            com.spire.presentation.packages.spryta recoveredValue48 = recoveredValue47;
            int recoveredValue49 = 2;
            com.spire.presentation.packages.spryta recoveredValue50 = (com.spire.presentation.packages.spryta)(recoveredValue48);
            int recoveredValue51 = (int)(recoveredValue49);
            int recoveredValue52 = (int)(2);
            looprecoveredValue53: while (true) {
               if (recoveredValue52 >= arg1) {
                  com.spire.presentation.packages.sprama recoveredValue54 = ((com.spire.presentation.packages.spryta)(recoveredValue50)).spr_u2247_();
                  return (com.spire.presentation.packages.sprama)(recoveredValue54);
               } else {
                  int recoveredValue55 = (recoveredValue51 * 2);
                  int recoveredValue56 = recoveredValue55;
                  java.lang.Object recoveredValue57 = ((com.spire.presentation.packages.spryta)(recoveredValue50)).clone();
                  com.spire.presentation.packages.spryta recoveredValue58 = (com.spire.presentation.packages.spryta)(recoveredValue57);
                  com.spire.presentation.packages.spryta recoveredValue59 = recoveredValue58;
                  int recoveredValue60 = (recoveredValue56 - 1);
                  ((com.spire.presentation.packages.spryta)(recoveredValue59)).spr_u25A8__u2021_((int)(recoveredValue60));
                  com.spire.presentation.packages.spryta recoveredValue61 = ((com.spire.presentation.packages.spryta)(recoveredValue45)).spr_u252C__u2020_((com.spire.presentation.packages.spryta)(recoveredValue50));
                  com.spire.presentation.packages.spryta recoveredValue62 = ((com.spire.presentation.packages.spryta)(recoveredValue61)).spr_u252C__u2020_((com.spire.presentation.packages.spryta)(recoveredValue50));
                  com.spire.presentation.packages.spryta recoveredValue63 = recoveredValue62;
                  int recoveredValue64 = (recoveredValue56 - 1);
                  ((com.spire.presentation.packages.spryta)(recoveredValue59)).spr_u2506__u2020_((com.spire.presentation.packages.spryta)(recoveredValue62), (int)(recoveredValue64));
                  com.spire.presentation.packages.spryta recoveredValue65 = recoveredValue59;
                  com.spire.presentation.packages.spryta recoveredValue66 = (com.spire.presentation.packages.spryta)(recoveredValue65);
                  int recoveredValue67 = (int)(recoveredValue56);
                  int recoveredValue68 = (int)(recoveredValue56);
                  recoveredValue50 = recoveredValue66;
                  recoveredValue51 = recoveredValue67;
                  recoveredValue52 = recoveredValue68;
                  continue looprecoveredValue53;
               }
            }
         }
      }
   }

   private void spr_u224B__u2020_(int arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue7 = recoveredValue6[recoveredValue1];
            int recoveredValue8 = (recoveredValue7 * 2);
            recoveredValue6[recoveredValue1] = recoveredValue8;
            int[] recoveredValue9 = ((com.spire.presentation.packages.sprama)(this)).spr_u2026_;
            int recoveredValue10 = recoveredValue9[recoveredValue1];
            int recoveredValue11 = (recoveredValue10 % arg0);
            int recoveredValue12 = recoveredValue1 + (1);
            recoveredValue9[recoveredValue1] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue1 = recoveredValue13;
            recoveredValue2 = recoveredValue14;
            continue looprecoveredValue3;
         }
      }
   }
}
