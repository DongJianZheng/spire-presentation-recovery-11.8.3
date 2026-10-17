package com.spire.presentation.packages;

public class sprdsea implements sprwfa {
   private final sprdvea spr_u201D_;
   private final spruyea spr_u2031_;

   @Override
   public void spr_u2527__u2018_/* $VF was: spr┧‘ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i;
      for (int k2 = i = 0; k2 < 7; k2 = ++i) {
         int j = spr_u21C7__u00B6__uFEFF__u2014_/* $VF was: spr⇇¶﻿— */((int)(this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() & 4294967295L), i);
         int k = spr_u2515__u00B6__uFEFF__u2014_/* $VF was: spr┕¶﻿— */((int)(this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() & 4294967295L), i);
         int l = spr_u2538__u00B6__uFEFF__u2014_/* $VF was: spr┸¶﻿— */(i);
         int i1 = spr_u2511__u00B6__uFEFF__u2014_/* $VF was: spr┑¶﻿— */(i);
         byte[] abyte2 = new byte[k * this.spr_u2031_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */() * j];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         int j1 = 0;

         int k1;
         int l1;
         for (int i2 = k1 = spr_u252A__u00B6__uFEFF__u2014_/* $VF was: spr┪¶﻿— */(i); i2 < (this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() & 4294967295L); i2 = k1 += l) {
            for (int j2 = l1 = spr_u25A6__u00A7__uFEFF__u2014_/* $VF was: spr▦§﻿— */(i); j2 < (this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() & 4294967295L); j2 = l1 += i1) {
               System.arraycopy(
                  abyte,
                  k1 * this.spr_u2031_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */() + l1 * this.spr_u2031_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */() * j,
                  abyte1,
                  j1,
                  this.spr_u2031_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */()
               );
               j1 += this.spr_u2031_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */();
            }
         }

         sprbyea sprbyea = new sprbyea(
            this.spr_u201D_, this.spr_u2031_.spr_u252E__u00A7__uFEFF__u2014_/* $VF was: spr┮§﻿— */(j), k, this.spr_u2031_.spr_u2046__u00B6__uFEFF__u2014_/* $VF was: spr⁆¶﻿— */(), this.spr_u2031_.spr_u2444__u00AE__uFEFF__u2014_/* $VF was: spr⑄®﻿— */()
         );
         if ((this.spr_u2031_.spr_u233C__u00AE__uFEFF__u2014_/* $VF was: spr⌼®﻿— */() & 255) < 8) {
            sprevea sprevea = new sprevea(this.spr_u2031_, sprbyea);
            sprevea.spr_u2527__u2018_/* $VF was: spr┧‘ */(new sprcrfa(new sprkrfa(), new sprbufa(j, k)), abyte1, new sprkrfa(), new sprkrfa(j, k));
         } else {
            sprbyea.spr_u2527__u2018_/* $VF was: spr┧‘ */(new sprcrfa(new sprkrfa(), new sprbufa(j, k)), abyte1, new sprkrfa(), new sprkrfa(j, k));
         }
      }
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   public sprdsea(sprdvea sprdvea, spruyea spruyea) {
      this.spr_u201D_ = sprdvea;
      this.spr_u2031_ = spruyea;
   }

   private static int spr_u2511__u00B6__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (7 - arg0);
      int recoveredValue1 = (recoveredValue0 >> 1);
      int recoveredValue2 = (1 << recoveredValue1);
      return (int)(recoveredValue2);
   }

   private static int spr_u2515__u00B6__uFEFF__u2014_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprdsea.spr_u2595__u00A7__uFEFF__u2014_((int)(arg1));
      int recoveredValue1 = (1 << recoveredValue0);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = com.spire.presentation.packages.sprdsea.spr_u252A__u00B6__uFEFF__u2014_((int)(arg1));
      int recoveredValue4 = (recoveredValue2 - recoveredValue3);
      int recoveredValue5 = (arg0 + recoveredValue4);
      int recoveredValue6 = com.spire.presentation.packages.sprdsea.spr_u2595__u00A7__uFEFF__u2014_((int)(arg1));
      int recoveredValue7 = (recoveredValue5 >> recoveredValue6);
      return (int)(recoveredValue7);
   }

   private static int spr_u25A6__u00A7__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (1 & arg0);
      int recoveredValue1 = (arg0 + 1);
      int recoveredValue2 = (recoveredValue1 >> 1);
      int recoveredValue3 = (3 - recoveredValue2);
      int recoveredValue4 = (recoveredValue0 << recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 7);
      return (int)(recoveredValue5);
   }

   private static int spr_u252A__u00B6__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (arg0 ^ -1);
      int recoveredValue1 = (1 & recoveredValue0);
      int recoveredValue2 = (arg0 >> 1);
      int recoveredValue3 = (3 - recoveredValue2);
      int recoveredValue4 = (recoveredValue1 << recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 7);
      return (int)(recoveredValue5);
   }

   private static int spr_u21C7__u00B6__uFEFF__u2014_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprdsea.spr_u3004__u00A7__uFEFF__u2014_((int)(arg1));
      int recoveredValue1 = (1 << recoveredValue0);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = com.spire.presentation.packages.sprdsea.spr_u25A6__u00A7__uFEFF__u2014_((int)(arg1));
      int recoveredValue4 = (recoveredValue2 - recoveredValue3);
      int recoveredValue5 = (arg0 + recoveredValue4);
      int recoveredValue6 = com.spire.presentation.packages.sprdsea.spr_u3004__u00A7__uFEFF__u2014_((int)(arg1));
      int recoveredValue7 = (recoveredValue5 >> recoveredValue6);
      return (int)(recoveredValue7);
   }

   private static int spr_u3004__u00A7__uFEFF__u2014_(int arg0) {
      if (arg0 <= 1) {
         return (int)(3);
      } else {
         int recoveredValue0 = (7 - arg0);
         int recoveredValue1 = (recoveredValue0 >> 1);
         return (int)(recoveredValue1);
      }
   }

   private static int spr_u2538__u00B6__uFEFF__u2014_(int arg0) {
      if (arg0 <= 2) {
         return (int)(8);
      } else {
         int recoveredValue0 = (arg0 - 1);
         int recoveredValue1 = (recoveredValue0 >> 1);
         int recoveredValue2 = (8 >> recoveredValue1);
         return (int)(recoveredValue2);
      }
   }

   private static int spr_u2595__u00A7__uFEFF__u2014_(int arg0) {
      if (arg0 <= 2) {
         return (int)(3);
      } else {
         int recoveredValue0 = (8 - arg0);
         int recoveredValue1 = (recoveredValue0 >> 1);
         return (int)(recoveredValue1);
      }
   }
}
