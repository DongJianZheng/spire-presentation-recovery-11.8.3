package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbc;
import com.spire.presentation.packages.sprexc;
import com.spire.presentation.packages.sprgg;
import com.spire.presentation.packages.sprkvc;
import com.spire.presentation.packages.sprkxc;
import com.spire.presentation.packages.sprmc;
import com.spire.presentation.packages.sprpxc;
import com.spire.presentation.packages.sprsc;
import com.spire.presentation.packages.sprtwc;
import com.spire.presentation.packages.spryad;
import com.spire.presentation.packages.sprzsc;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprgcd {
   private long spr_u2013_;
   private sprsc spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private sprpxc spr_uFE3B_;
   private sprkxc spr_u203B_;
   private int spr_u00A7_;
   private boolean spr_u2046_;
   private sprgg spr_u2122_;
   private sprpxc spr_u2021_;
   private ByteArrayOutputStream spr_u2022_;
   private sprbc spr_u00AE_;
   private sprmc spr_u00A9_;
   private static int spr_u2019_ = 16384;
   private InputStream spr_u00B6_;
   private sprmc spr_u201C_;
   private OutputStream spr_u2018_;
   private long spr_u2020_;
   private sprbc spr_u2026_;
   private int spr_u203C_;
   private sprmc spr_u201D_;
   private sprbc spr_u2031_ = null;

   public sprpxc spr_u232E__uFE3B_/* $VF was: spr⌮︻ */() {
      return this.spr_uFE3B_;
   }

   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      this.spr_uFEFF__u2014_ = sprsc;
      this.spr_u2122_ = new sprkvc();
      this.spr_u2122_.spr_u252F_/* $VF was: spr┯ */(sprsc);
   }

   public void spr_u2018__uFE3B_/* $VF was: spr‘︻ */(int i) {
      this.spr_u00A7_ = i;
      this.spr_u00AC_ = this.spr_u00A7_ + 1024;
      this.spr_u203C_ = this.spr_u00AC_ + 1024;
   }

   public void spr_u2538__uFE3B_/* $VF was: spr┸︻ */(sprpxc sprpxc) {
      this.spr_uFE3B_ = sprpxc;
   }

   public void spr_u257B__uFE34_/* $VF was: spr╻︴ */(byte[] abyte, int i, int j) {
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u258B__uFE34_/* $VF was: spr▋︴ */() throws IOException {
      if (this.spr_u2031_ != null && this.spr_u201D_ != null) {
         this.spr_u00AE_ = this.spr_u2031_;
         this.spr_u00A9_ = this.spr_u201D_;
         this.spr_u2020_ = 0L;
      } else {
         throw new spryad((short)40);
      }
   }

   public void spr_u233C__uFE3B_/* $VF was: spr⌼︻ */(boolean i) {
      this.spr_u2046_ = (boolean)i;
   }

   public void spr_u250D__uFE3B_/* $VF was: spr┍︻ */() throws IOException {
      if (this.spr_u2031_ != null && this.spr_u201D_ != null) {
         this.spr_u2026_ = this.spr_u2031_;
         this.spr_u201C_ = this.spr_u201D_;
         this.spr_u2013_ = 0L;
      } else {
         throw new spryad((short)40);
      }
   }

   public void spr_u2514__uFE34_/* $VF was: spr└︴ */(short i, byte[] abyte, int j, int k) throws IOException {
      if (this.spr_u2021_ != null) {
         spr_u2031__uFE3B_/* $VF was: spr‱︻ */((short)i, (short)80);
         spr_u2583__uFE34_/* $VF was: spr▃︴ */(k, this.spr_u00A7_, (short)80);
         if (k < 1 && i != 23) {
            throw new spryad((short)80);
         }

         if (i == 22) {
            this.spr_u257B__uFE34_/* $VF was: spr╻︴ */(abyte, j, k);
         }

         OutputStream outputstream;
         byte[] abyte1;
         byte[] abyte4;
         if ((outputstream = this.spr_u2026_.spr_u2512__uFEFF__u2014_/* $VF was: spr┒﻿— */(this.spr_u2022_)) == this.spr_u2022_) {
            abyte4 = abyte1 = this.spr_u201C_.spr_u215F_/* $VF was: spr⅟ */(this.spr_u2013_++, (short)i, abyte, j, k);
         } else {
            outputstream.write(abyte, j, k);
            outputstream.flush();
            byte[] abyte2;
            spr_u2583__uFE34_/* $VF was: spr▃︴ */((abyte2 = this.spr_u2540__uFE34_/* $VF was: spr╀︴ */()).length, k + 1024, (short)80);
            abyte4 = abyte1 = this.spr_u201C_.spr_u215F_/* $VF was: spr⅟ */(this.spr_u2013_++, (short)i, abyte2, 0, abyte2.length);
         }

         spr_u2583__uFE34_/* $VF was: spr▃︴ */(abyte4.length, this.spr_u203C_, (short)80);
         abyte4 = new byte[abyte1.length + 5];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         sprzsc.spr_u2102__u2023_/* $VF was: sprℂ‣ */((short)i, abyte3, 0);
         sprzsc.spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(this.spr_u2021_, abyte3, 1);
         sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(abyte1.length, abyte3, 3);
         System.arraycopy(abyte1, 0, abyte3, 5, abyte1.length);
         this.spr_u2018_.write(abyte3);
         this.spr_u2018_.flush();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u250C__uFE3B_() {
      tryExitrecoveredValue0: {
try {
         java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.sprgcd)(this)).spr_u00B6_;
         ((java.io.InputStream)(recoveredValue1)).close();
         
         break tryExitrecoveredValue0;
      } catch (java.io.IOException recoveredValue3) {
         try {
            java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sprgcd)(this)).spr_u2018_;
            ((java.io.OutputStream)(recoveredValue4)).close();
            return;
         } catch (java.io.IOException recoveredValue5) {
            return;
         }
      }
      }
      try {
         java.io.OutputStream recoveredValue6 = ((com.spire.presentation.packages.sprgcd)(this)).spr_u2018_;
         ((java.io.OutputStream)(recoveredValue6)).close();
         return;
      } catch (java.io.IOException recoveredValue7) {
         return;
      }
   }

   public void spr_u25A0__uFE34_/* $VF was: spr■︴ */() {
      this.spr_u2122_ = this.spr_u2122_.spr_u2535_/* $VF was: spr┵ */();
   }

   public sprgcd(sprkxc sprkxc, InputStream inputstream, OutputStream outputstream) {
      this.spr_u00AE_ = null;
      this.spr_u2026_ = null;
      this.spr_u201D_ = null;
      this.spr_u00A9_ = null;
      this.spr_u201C_ = null;
      this.spr_u2020_ = 0L;
      this.spr_u2013_ = 0L;
      this.spr_u2022_ = new ByteArrayOutputStream();
      this.spr_uFEFF__u2014_ = null;
      this.spr_u2122_ = null;
      this.spr_uFE3B_ = null;
      this.spr_u2021_ = null;
      this.spr_u2046_ = true;
      this.spr_u203B_ = sprkxc;
      this.spr_u00B6_ = inputstream;
      this.spr_u2018_ = outputstream;
      this.spr_u00AE_ = new sprtwc();
      this.spr_u2026_ = this.spr_u00AE_;
      this.spr_u00A9_ = new sprexc(this.spr_uFEFF__u2014_);
      this.spr_u201C_ = this.spr_u00A9_;
      this.spr_u2018__uFE3B_/* $VF was: spr‘︻ */(spr_u2019_);
   }

   public sprgg spr_u2542__uFE34_/* $VF was: spr╂︴ */() {
      sprgg sprgg = this.spr_u2122_;
      this.spr_u2122_ = this.spr_u2122_.spr_u201C__uFEFF__u2014_/* $VF was: spr“﻿— */();
      return sprgg;
   }

   public void spr_u254B__uFE34_/* $VF was: spr╋︴ */(sprbc sprbc, sprmc sprmc) {
      this.spr_u2031_ = sprbc;
      this.spr_u201D_ = sprmc;
   }

   public sprgg spr_u252F__uFE3B_/* $VF was: spr┯︻ */() {
      return this.spr_u2122_;
   }

   public byte[] spr_u21AE__uFE3B_/* $VF was: spr↮︻ */(short i, InputStream inputstream, int j) throws IOException {
      spr_u2583__uFE34_/* $VF was: spr▃︴ */(j, this.spr_u203C_, (short)22);
      byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(j, inputstream);
      byte[] abyte1;
      spr_u2583__uFE34_/* $VF was: spr▃︴ */((abyte1 = this.spr_u00A9_.spr_u2122__uFEFF__u2014_/* $VF was: spr™﻿— */(this.spr_u2020_++, (short)i, abyte, 0, abyte.length)).length, this.spr_u00AC_, (short)22);
      OutputStream outputstream;
      if ((outputstream = this.spr_u00AE_.spr_u252C__uFEFF__u2014_/* $VF was: spr┬﻿— */(this.spr_u2022_)) != this.spr_u2022_) {
         outputstream.write(abyte1, 0, abyte1.length);
         outputstream.flush();
         abyte1 = this.spr_u2540__uFE34_/* $VF was: spr╀︴ */();
      }

      spr_u2583__uFE34_/* $VF was: spr▃︴ */(abyte1.length, this.spr_u00A7_, (short)30);
      if (abyte1.length < 1 && i != 23) {
         throw new spryad((short)47);
      } else {
         return abyte1;
      }
   }

   public boolean spr_u222E__uFE3B_/* $VF was: spr∮︻ */() throws IOException {
      byte[] abyte;
      if ((abyte = sprzsc.spr_u233B__u2023_/* $VF was: spr⌻‣ */(5, this.spr_u00B6_)) == null) {
         return false;
      }

      short short1;
      byte[] abyte2;
      label25: {
         spr_u2031__uFE3B_/* $VF was: spr‱︻ */(short1 = sprzsc.spr_u224C__u2023_/* $VF was: spr≌‣ */(abyte, 0), (short)10);
         if (!this.spr_u2046_) {
            if ((sprzsc.spr_u2535__u2023_/* $VF was: spr┵‣ */(abyte, 1) & -256) != 768) {
               throw new spryad((short)47);
            }
         } else {
            sprpxc sprpxc = sprzsc.spr_u2120__u2023_/* $VF was: spr℠‣ */(abyte, 1);
            if (this.spr_uFE3B_ == null) {
               abyte2 = abyte;
               this.spr_uFE3B_ = sprpxc;
               break label25;
            }

            if (!sprpxc.spr_u2595__uFE34_/* $VF was: spr▕︴ */(this.spr_uFE3B_)) {
               throw new spryad((short)47);
            }
         }

         abyte2 = abyte;
      }

      int i = sprzsc.spr_u2154__u2022_/* $VF was: spr⅔• */(abyte2, 3);
      byte[] abyte1 = this.spr_u21AE__uFE3B_/* $VF was: spr↮︻ */(short1, this.spr_u00B6_, i);
      this.spr_u203B_.spr_u250D__u2023_/* $VF was: spr┍‣ */(short1, abyte1, 0, abyte1.length);
      return true;
   }

   public int spr_u2525__uFE3B_/* $VF was: spr┥︻ */() {
      return this.spr_u00A7_;
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      this.spr_u2018_.flush();
   }

   public void spr_u233B__uFE34_/* $VF was: spr⌻︴ */(sprpxc sprpxc) {
      this.spr_u2021_ = sprpxc;
   }

   public void spr_u2543__uFE34_() throws java.io.IOException {
      com.spire.presentation.packages.sprbc recoveredValue0 = this.spr_u00AE_;
      com.spire.presentation.packages.sprbc recoveredValue1 = this.spr_u2031_;
      if (((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.packages.spryad recoveredValue3 = new com.spire.presentation.packages.spryad((short)((short)(40)));
         throw recoveredValue3;
      } else {
         com.spire.presentation.packages.sprbc recoveredValue4 = this.spr_u2026_;
         com.spire.presentation.packages.sprbc recoveredValue5 = this.spr_u2031_;
         if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
            com.spire.presentation.packages.spryad recoveredValue7 = new com.spire.presentation.packages.spryad((short)((short)(40)));
            throw recoveredValue7;
         } else {
            com.spire.presentation.packages.sprmc recoveredValue8 = this.spr_u00A9_;
            com.spire.presentation.packages.sprmc recoveredValue9 = this.spr_u201D_;
            if (((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(recoveredValue9))) {
               com.spire.presentation.packages.spryad recoveredValue11 = new com.spire.presentation.packages.spryad((short)((short)(40)));
               throw recoveredValue11;
            } else {
               com.spire.presentation.packages.sprmc recoveredValue12 = this.spr_u201C_;
               com.spire.presentation.packages.sprmc recoveredValue13 = this.spr_u201D_;
               if (((java.lang.Object)(recoveredValue12)) == ((java.lang.Object)(recoveredValue13))) {
                  this.spr_u2031_ = null;
                  this.spr_u201D_ = null;
                  return;
               } else {
                  com.spire.presentation.packages.spryad recoveredValue15 = new com.spire.presentation.packages.spryad((short)((short)(40)));
                  throw recoveredValue15;
               }
            }
         }
      }
   }

   private static void spr_u2583__uFE34_(int arg0, int arg1, short arg2) throws IOException {
      if (arg0 > arg1) {
         throw new spryad((short)arg2);
      }
   }

   private /* synthetic */ byte[] spr_u2540__uFE34_() {
        sprgcd sprgcd2 = this;
        byte[] byArray = sprgcd2.spr_u2022_.toByteArray();
        sprgcd2.spr_u2022_.reset();
        return byArray;
    }

   private static /* synthetic */ void spr_u2031__uFE3B_(short arg0, short arg1) throws IOException {
        switch (arg0) {
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: {
                return;
            }
        }
        throw new spryad(arg1);
    }
}
