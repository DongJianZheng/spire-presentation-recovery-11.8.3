package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcdka;
import com.spire.presentation.packages.sprery;
import com.spire.presentation.packages.sprhfd;
import com.spire.presentation.packages.sprkq;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;
@sprrsa
public final class sprpgka implements sprww, sprkq {
   private int spr_u203C_ = 0;
   private int spr_u201D_;
   private int[] spr_u2031_;

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public sprpgka(int i, boolean j) {
      this(i);
      int k;
      if (j) {
         for (int l = k = 0; l < this.spr_u2031_.length; l = k) {
            this.spr_u2031_[k++] = -1;
         }
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public sprpgka(boolean[] aboolean) {
      if (aboolean == null) {
         throw new sprkyja("values");
      }

      this.spr_u201D_ = aboolean.length;
      int j = 0;
      int[] aint = new int[(this.spr_u201D_ + 31) / 32];
      boolean flag = true;
      this.spr_u2031_ = aint;

      for (int i = 0; j < aboolean.length; j = i) {
         int k = i;
         this.spr_u215C__u2444__uFEFF__u2014_/* $VF was: spr⅜⑄﻿— */(i++, aboolean[k]);
      }
   }

   public void spr_u222D__u2447__uFEFF__u2014_/* $VF was: spr∭⑇﻿— */(int i, boolean j) {
      if (i >= 0 && i < this.spr_u201D_) {
         sprpgka sprpgka;
         if (j) {
            sprpgka = this;
            this.spr_u2031_[i >> 5] = this.spr_u2031_[i >> 5] | 1 << (i & 31);
         } else {
            sprpgka = this;
            this.spr_u2031_[i >> 5] = this.spr_u2031_[i >> 5] & ~(1 << (i & 31));
         }

         sprpgka.spr_u203C_++;
      } else {
         throw new sprawja();
      }
   }

   public sprpgka spr_u3004__u2446__uFEFF__u2014_/* $VF was: spr〄⑆﻿— */(sprpgka sprpgka) {
      this.spr_u252B__u2447__uFEFF__u2014_/* $VF was: spr┫⑇﻿— */(sprpgka);
      int i = (this.spr_u201D_ + 31) / 32;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         int i1 = this.spr_u2031_[j] | sprpgka.spr_u2031_[j];
         j++;
         this.spr_u2031_[l] = i1;
      }

      this.spr_u203C_++;
      return this;
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      if (this.spr_u201D_ != i) {
         if (i < 0) {
            throw new sprawja();
         }

         if (i > this.spr_u201D_) {
            int j = (i + 31) / 32;
            int k = (this.spr_u201D_ + 31) / 32;
            sprpgka sprpgka;
            if (j > this.spr_u2031_.length) {
               int[] aint1 = new int[j];
               boolean flag = true;
               int[] aint = aint1;
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
                  sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0, this.spr_u2031_.length
               );
               sprpgka = this;
               this.spr_u2031_ = aint;
            } else {
               sprpgka = this;
               sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), k, j - k);
            }

            int l;
            if ((l = sprpgka.spr_u201D_ % 32) > 0) {
               this.spr_u2031_[k - 1] = this.spr_u2031_[k - 1] & (1 << l) - 1;
            }
         }

         this.spr_u201D_ = i;
         this.spr_u203C_++;
      }
   }

   public sprpgka(int[] aint) {
      if (aint == null) {
         throw new sprkyja("values");
      }

      int i = aint.length;
      this.spr_u201D_ = i * 32;
      int[] aint1 = new int[i];
      boolean flag = true;
      this.spr_u2031_ = aint1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, i);
   }

   public sprpgka(int i) {
      if (i < 0) {
         throw new sprawja("length");
      }

      this.spr_u201D_ = i;
      int[] aint = new int[(this.spr_u201D_ + 31) / 32];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   public sprpgka(sprpgka sprpgka) {
      if (sprpgka == null) {
         throw new sprkyja(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0001X\u001b"));
      }

      this.spr_u201D_ = sprpgka.spr_u201D_;
      int[] aint = new int[(this.spr_u201D_ + 31) / 32];
      boolean flag = true;
      this.spr_u2031_ = aint;
      if (this.spr_u2031_.length == 1) {
         this.spr_u2031_[0] = sprpgka.spr_u2031_[0];
      } else {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprpgka.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u2031_.length
         );
      }
   }

   public boolean spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2534_/* $VF was: spr┴ */(i);
   }

   public void spr_u2511__u2447__uFEFF__u2014_/* $VF was: spr┑⑇﻿— */(boolean i) {
      int j;
      if (i) {
         for (int k = j = 0; k < this.spr_u2031_.length; k = j) {
            this.spr_u2031_[j++] = -1;
         }
      } else {
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u2031_.length);
      }

      this.spr_u203C_++;
   }

   public void spr_u215C__u2444__uFEFF__u2014_/* $VF was: spr⅜⑄﻿— */(int i, boolean j) {
      this.spr_u222D__u2447__uFEFF__u2014_/* $VF was: spr∭⑇﻿— */(i, (boolean)j);
   }

   public boolean spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i < this.spr_u201D_) {
         return (this.spr_u2031_[i >> 5] & 1 << (i & 31)) != 0;
      } else {
         throw new sprawja();
      }
   }

   @Override
   public sprtca iterator() {
      return new sprcdka(this);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja("index");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha("array", sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("y_JLA\rJLVF\u0018@M^L\rZH\u0018\u001c"));
      }

      if (i >= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() && this.spr_u201D_ > 0) {
         throw new sprquha("index", sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0006H\rTHE\u001b\f\u000f^\rM\u001cI\u001a\f\u001cD\tBHM\u001a^\tUF`\rB\u000fX\u0000"));
      }

      Object object;
      if ((object = sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja)) instanceof Boolean[]) {
         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u201D_) {
            throw new sprquha();
         }

         Boolean[] aboolean = (Boolean[])object;

         int j;
         for (int j3 = j = 0; j3 < this.spr_u201D_; j3 = j) {
            int k3 = i + j;
            Boolean obool = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
            j++;
            aboolean[k3] = obool;
         }
      } else if (object instanceof boolean[]) {
         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u201D_) {
            throw new sprquha();
         }

         boolean[] aboolean1 = (boolean[])object;

         int j1;
         for (int l1 = j1 = 0; l1 < this.spr_u201D_; l1 = j1) {
            int k2 = i + j1;
            boolean flag = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(j1);
            j1++;
            aboolean1[k2] = flag;
         }
      } else if (object instanceof Byte[]) {
         int l = (this.spr_u201D_ + 7) / 8;
         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < l) {
            throw new sprquha();
         }

         Byte[] abyte = (Byte[])object;

         int k;
         for (int i2 = k = 0; i2 < l; i2 = k) {
            int l2 = i + k;
            Byte obyte = this.spr_u2583__u224C_/* $VF was: spr▃≌ */(k);
            k++;
            abyte[l2] = obyte;
         }
      } else {
         if (!(object instanceof byte[])) {
            if (object instanceof Integer[]) {
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja, i, (this.spr_u201D_ + 31) / 32);
               return;
            }

            if (object instanceof int[]) {
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja, i, (this.spr_u201D_ + 31) / 32);
               return;
            }

            throw new sprquha("array", sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("mCKXH]W_LH\\\rLTHH"));
         }

         int i1 = (this.spr_u201D_ + 7) / 8;
         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < i1) {
            throw new sprquha();
         }

         byte[] abyte1 = (byte[])object;

         int k1;
         for (int j2 = k1 = 0; j2 < i1; j2 = k1) {
            int i3 = i + k1;
            byte b0 = this.spr_u2583__u224C_/* $VF was: spr▃≌ */(k1);
            k1++;
            abyte1[i3] = b0;
         }
      }
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprpgka(this);
   }

   public sprpgka spr_u215F__u2446__uFEFF__u2014_/* $VF was: spr⅟⑆﻿— */(sprpgka sprpgka) {
      this.spr_u252B__u2447__uFEFF__u2014_/* $VF was: spr┫⑇﻿— */(sprpgka);
      int i = (this.spr_u201D_ + 31) / 32;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         int i1 = this.spr_u2031_[j] ^ sprpgka.spr_u2031_[j];
         j++;
         this.spr_u2031_[l] = i1;
      }

      this.spr_u203C_++;
      return this;
   }

   @Override
   public int size() {
      return this.spr_u201D_;
   }

   public sprpgka spr_u2536__u2447__uFEFF__u2014_/* $VF was: spr┶⑇﻿— */(sprpgka sprpgka) {
      this.spr_u252B__u2447__uFEFF__u2014_/* $VF was: spr┫⑇﻿— */(sprpgka);
      int i = (this.spr_u201D_ + 31) / 32;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         int i1 = this.spr_u2031_[j] & sprpgka.spr_u2031_[j];
         j++;
         this.spr_u2031_[l] = i1;
      }

      this.spr_u203C_++;
      return this;
   }

   public sprpgka(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nU\u001cI\u001b"));
      }

      this.spr_u201D_ = abyte.length * 8;
      int j = 0;
      int[] aint = new int[(this.spr_u201D_ + 31) / 32];
      boolean flag = true;
      this.spr_u2031_ = aint;

      for (int i = 0; j < abyte.length; j = i) {
         int k = i;
         this.spr_u2547__u2446__uFEFF__u2014_/* $VF was: spr╇⑆﻿— */(i++, abyte[k]);
      }
   }

   public sprpgka spr_u21AE__u2538_/* $VF was: spr↮┸ */() {
      int i = (this.spr_u201D_ + 31) / 32;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         int i1 = ~this.spr_u2031_[j];
         j++;
         this.spr_u2031_[l] = i1;
      }

      this.spr_u203C_++;
      return this;
   }

   private void spr_u252B__u2447__uFEFF__u2014_(sprpgka arg0) {
      if (arg0 == null) {
         throw new sprkyja();
      } else if (arg0.spr_u201D_ != this.spr_u201D_) {
         throw new sprquha();
      }
   }

   private /* synthetic */ byte spr_u2583__u224C_(int arg0) {
        int n = arg0 / 4;
        int n2 = arg0 % 4 * 8;
        return (byte)((this.spr_u2031_[n] & 255 << n2) >> n2 & 0xFF);
    }

   public static int spr_u253B__u2446__uFEFF__u2014_(com.spire.presentation.packages.sprpgka arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   private void spr_u2547__u2446__uFEFF__u2014_(int arg0, byte arg1) {
      int recoveredValue0 = (arg0 / 4);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg0 % 4);
      int recoveredValue3 = (recoveredValue2 * 8);
      int recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = this.spr_u2031_;
      int recoveredValue6 = recoveredValue5[recoveredValue1];
      int recoveredValue7 = (255 << recoveredValue4);
      int recoveredValue8 = (recoveredValue7 ^ -1);
      int recoveredValue9 = (recoveredValue6 & recoveredValue8);
      recoveredValue5[recoveredValue1] = recoveredValue9;
      int[] recoveredValue11 = this.spr_u2031_;
      int recoveredValue12 = recoveredValue11[recoveredValue1];
      int recoveredValue13 = (arg1 & 255);
      int recoveredValue14 = (recoveredValue13 << recoveredValue4);
      int recoveredValue15 = (recoveredValue12 | recoveredValue14);
      recoveredValue11[recoveredValue1] = recoveredValue15;
      int recoveredValue17 = this.spr_u203C_;
      int recoveredValue18 = (recoveredValue17 + 1);
      this.spr_u203C_ = recoveredValue18;
      return;
   }
}
