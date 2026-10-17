package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazaa;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprbye;
import com.spire.presentation.packages.sprddf;
import com.spire.presentation.packages.sprgm;
import com.spire.presentation.packages.sprkaf;
import com.spire.presentation.packages.sprosc;
import com.spire.presentation.packages.sprqwe;
import com.spire.presentation.packages.sprrdf;
import com.spire.presentation.packages.sprwye;
import com.spire.presentation.packages.sprybl;
import java.security.SecureRandom;

public class sprhxe implements sprgm {
   public int spr_u2018_;
   public sprkaf spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprrdf spr_u203C_ = new sprrdf();
   private static final int spr_u201D_ = 65536;
   private short[] spr_u2031_;

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      short[] ashort3 = new short[abyte1.length];
      boolean flag1 = true;
      short[] ashort = ashort3;

      int i;
      for (int k = i = 0; k < abyte1.length; k = i) {
         short short1;
         short1 = (short)((short1 = abyte1[i]) & 0xFF);
         ashort[i++] = short1;
      }

      short[] ashort2 = this.spr_u2247__u2042_/* $VF was: spr≇⁂ */(abyte);
      short[] ashort1 = this.spr_u2121__u2020_/* $VF was: spr℡† */(ashort);
      boolean flag = true;
      if (ashort2.length != ashort1.length) {
         return false;
      }

      int j;
      for (int l = j = 0; l < ashort2.length; l = ++j) {
         flag = flag && ashort2[j] == ashort1[j];
      }

      return flag;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprhxe sprhxe;
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local47_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u2026_ = sprbgkx__local47_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2020_ = (sprwye)sprbgkx__local47_20.spr_u25D1_/* $VF was: spr◑ */();
            sprhxe = this;
         } else {
            this.spr_u2026_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u2020_ = (sprwye)sprbj;
            sprhxe = this;
         }
      } else {
         this.spr_u2020_ = (sprddf)sprbj;
         sprhxe = this;
      }

      sprhxe.spr_u2018_ = this.spr_u2020_.spr_u258D__u2046_/* $VF was: spr▍⁆ */();
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprbye[] asprbye;
      int i = (asprbye = ((sprwye)this.spr_u2020_).spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()).length;
      short[] ashort7 = new short[((sprwye)this.spr_u2020_).spr_u00AC__u2046_/* $VF was: spr¬⁆ */().length];
      boolean flag1 = true;
      this.spr_u2031_ = ashort7;
      byte[] ashort6 = new byte[asprbye[i - 1].spr_u2158__u2046_/* $VF was: spr⅘⁆ */()];
      short short1 = 1;
      byte[] abyte1 = (byte[])ashort6;
      short[] ashort5 = this.spr_u2247__u2042_/* $VF was: spr≇⁂ */(abyte);
      int k = 0;

      boolean flag;
      do {
         flag = true;
         int j = 0;

         try {
            short[] ashort = this.spr_u253F__u222E_/* $VF was: spr┿∮ */(asprbye, ashort5);

            int l;
            for (int j1 = l = 0; j1 < i; j1 = ++l) {
               ashort7 = new short[asprbye[l].spr_u2544__u2046_/* $VF was: spr╄⁆ */()];
               flag1 = true;
               short[] ashort1 = ashort7;
               short[] ashort6__short_array_737_84 = new short[asprbye[l].spr_u2544__u2046_/* $VF was: spr╄⁆ */()];
               short1 = 1;

               int i1;
               for (int k1 = i1 = 0; k1 < asprbye[l].spr_u2544__u2046_/* $VF was: spr╄⁆ */(); k1 = ++i1) {
                  short1 = ashort[j];
                  j++;
                  ashort1[i1] = short1;
               }

               short[] ashort2;
               if ((ashort2 = this.spr_u203C_.spr_u2578__u2046_/* $VF was: spr╸⁆ */(asprbye[l].spr_u2327__u2046_/* $VF was: spr⌧⁆ */(this.spr_u2031_), ashort1)) == null) {
                  throw new Exception(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("f&yCC\u0010\n\rE\u0017\n\u0010E\u000f\\\u0006K\u0001F\u0006\u000b"));
               }

               for (int l1 = i1 = 0; l1 < ashort2.length; l1 = i1) {
                  ashort6__short_array_737_84 = this.spr_u2031_;
                  int i2 = asprbye[l].spr_u2019__u2042_/* $VF was: spr’⁂ */() + i1;
                  short1 = ashort2[i1];
                  i1++;
                  ashort6__short_array_737_84[i2] = short1;
               }
            }

            short[] ashort3 = this.spr_u203C_.spr_u2514__u2046_/* $VF was: spr└⁆ */(((sprwye)this.spr_u2020_).spr_u2155__u2020_/* $VF was: spr⅕† */(), this.spr_u2031_);
            short[] ashort4 = this.spr_u203C_.spr_u251E__u2046_/* $VF was: spr┞⁆ */(((sprwye)this.spr_u2020_).spr_u00AC__u2046_/* $VF was: spr¬⁆ */(), ashort3);
            l = 0;

            while (l < abyte1.length) {
               int j2 = l;
               byte b0 = (byte)ashort4[l];
               l++;
               abyte1[j2] = b0;
            }
         } catch (Exception exception) {
            flag = false;
         }
      } while (!flag && ++k < 65536);

      if (k == 65536) {
         throw new IllegalStateException(sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'=31>6r'=s56<6 2&6r ;4<2&& 6r~r\u001f\u0017\u0000r=='r =?$20?7"));
      } else {
         return abyte1;
      }
   }

   private /* synthetic */ short[] spr_u2247__u2042_(byte[] arg0) {
        short[] sArray = new short[this.spr_u2018_];
        int n = 0;
        int n2 = 0;
        do {
            if (n2 >= arg0.length) {
                return sArray;
            }
            short[] sArray2 = sArray;
            int n3 = n2++;
            sArray[n3] = arg0[n];
            ++n;
            sArray2[n3] = (short)(sArray2[n3] & 0xFF);
        } while (n2 < sArray.length);
        return sArray;
    }

   private short[] spr_u253F__u222E_(com.spire.presentation.packages.sprbye[] arg0, short[] arg1) {
      int recoveredValue0 = arg1.length;
      short[] recoveredValue1 = new short[recoveredValue0];
      short[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprrdf recoveredValue3 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u203C_;
      com.spire.presentation.packages.sprkaf recoveredValue4 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2020_;
      com.spire.presentation.packages.sprwye recoveredValue5 = (com.spire.presentation.packages.sprwye)(recoveredValue4);
      short[] recoveredValue6 = ((com.spire.presentation.packages.sprwye)(recoveredValue5)).spr_u2328__u2042_();
      short[] recoveredValue7 = ((com.spire.presentation.packages.sprrdf)(recoveredValue3)).spr_u2514__u2046_((short[])(recoveredValue6), (short[])(arg1));
      short[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprrdf recoveredValue9 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u203C_;
      com.spire.presentation.packages.sprkaf recoveredValue10 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2020_;
      com.spire.presentation.packages.sprwye recoveredValue11 = (com.spire.presentation.packages.sprwye)(recoveredValue10);
      short[][] recoveredValue12 = ((com.spire.presentation.packages.sprwye)(recoveredValue11)).spr_u322D__u20DF__u2046_();
      short[] recoveredValue13 = ((com.spire.presentation.packages.sprrdf)(recoveredValue9)).spr_u251E__u2046_((short[][])(recoveredValue12), (short[])(recoveredValue8));
      short[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         com.spire.presentation.packages.sprbye recoveredValue19 = arg0[0];
         int recoveredValue20 = ((com.spire.presentation.packages.sprbye)(recoveredValue19)).spr_u2019__u2042_();
         if (recoveredValue17 >= recoveredValue20) {
            return (short[])(recoveredValue14);
         } else {
            short[] recoveredValue21 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2031_;
            java.security.SecureRandom recoveredValue22 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2026_;
            int recoveredValue23 = ((java.security.SecureRandom)(recoveredValue22)).nextInt();
            short recoveredValue24 = (short)(recoveredValue23);
            recoveredValue21[recoveredValue16] = recoveredValue24;
            short[] recoveredValue25 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2031_;
            short[] recoveredValue26 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2031_;
            short recoveredValue27 = recoveredValue26[recoveredValue16];
            int recoveredValue28 = (recoveredValue27 & 255);
            short recoveredValue29 = (short)(recoveredValue28);
            int recoveredValue30 = recoveredValue16 + (1);
            recoveredValue25[recoveredValue16] = recoveredValue29;
            int recoveredValue31 = (int)(recoveredValue30);
            int recoveredValue32 = (int)(recoveredValue30);
            recoveredValue16 = recoveredValue31;
            recoveredValue17 = recoveredValue32;
            continue looprecoveredValue18;
         }
      }
   }

   private short[] spr_u2121__u2020_(short[] arg0) {
      com.spire.presentation.packages.sprkaf recoveredValue0 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2020_;
      com.spire.presentation.packages.sprddf recoveredValue1 = (com.spire.presentation.packages.sprddf)(recoveredValue0);
      short[][] recoveredValue2 = ((com.spire.presentation.packages.sprddf)(recoveredValue1)).spr_u257E__u2046_();
      short[][] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkaf recoveredValue4 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2020_;
      com.spire.presentation.packages.sprddf recoveredValue5 = (com.spire.presentation.packages.sprddf)(recoveredValue4);
      short[][] recoveredValue6 = ((com.spire.presentation.packages.sprddf)(recoveredValue5)).spr_u258E__u2046_();
      short[][] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprkaf recoveredValue8 = ((com.spire.presentation.packages.sprhxe)(this)).spr_u2020_;
      com.spire.presentation.packages.sprddf recoveredValue9 = (com.spire.presentation.packages.sprddf)(recoveredValue8);
      short[] recoveredValue10 = ((com.spire.presentation.packages.sprddf)(recoveredValue9)).spr_u233E__u2042_();
      short[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = recoveredValue3.length;
      short[] recoveredValue13 = new short[recoveredValue12];
      short[] recoveredValue14 = recoveredValue13;
      short[] recoveredValue15 = recoveredValue7[0];
      int recoveredValue16 = recoveredValue15.length;
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = 0;
      int recoveredValue19 = 0;
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue18);
      int recoveredValue22 = (int)(recoveredValue19);
      int recoveredValue23 = (int)(recoveredValue20);
      int recoveredValue24 = (int)(0);
      looprecoveredValue25: while (true) {
         int recoveredValue26 = recoveredValue3.length;
         if (recoveredValue24 >= recoveredValue26) {
            return (short[])(recoveredValue14);
         } else {
            int recoveredValue27 = 0;
            int recoveredValue28 = 0;
            int recoveredValue29 = (int)(recoveredValue27);
            int recoveredValue30 = (int)(recoveredValue22);
            int recoveredValue31 = (int)(recoveredValue28);
            int recoveredValue32 = (int)(0);
            looprecoveredValue33: while (true) {
               if (recoveredValue32 >= recoveredValue17) {
                  short recoveredValue34 = recoveredValue14[recoveredValue23];
                  short recoveredValue35 = recoveredValue11[recoveredValue23];
                  short recoveredValue36 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue34), (short)(recoveredValue35));
                  int recoveredValue37 = recoveredValue23 + (1);
                  recoveredValue14[recoveredValue23] = recoveredValue36;
                  int recoveredValue38 = (int)(recoveredValue29);
                  int recoveredValue39 = (int)(recoveredValue30);
                  int recoveredValue40 = (int)(recoveredValue37);
                  int recoveredValue41 = (int)(recoveredValue37);
                  recoveredValue21 = recoveredValue38;
                  recoveredValue22 = recoveredValue39;
                  recoveredValue23 = recoveredValue40;
                  recoveredValue24 = recoveredValue41;
                  continue looprecoveredValue25;
               } else {
                  int recoveredValue42 = recoveredValue31;
                  int recoveredValue43 = (int)(recoveredValue29);
                  int recoveredValue44 = (int)(recoveredValue30);
                  int recoveredValue45 = (int)(recoveredValue42);
                  int recoveredValue46 = (int)(recoveredValue31);
                  looprecoveredValue47: while (true) {
                     if (recoveredValue46 >= recoveredValue17) {
                        short[] recoveredValue48 = recoveredValue7[recoveredValue23];
                        short recoveredValue49 = recoveredValue48[recoveredValue31];
                        short recoveredValue50 = arg0[recoveredValue31];
                        short recoveredValue51 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue49), (short)(recoveredValue50));
                        short recoveredValue52 = recoveredValue51;
                        short recoveredValue53 = recoveredValue14[recoveredValue23];
                        short recoveredValue54 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue53), (short)(recoveredValue52));
                        int recoveredValue55 = recoveredValue31 + (1);
                        recoveredValue14[recoveredValue23] = recoveredValue54;
                        int recoveredValue56 = (int)(recoveredValue43);
                        int recoveredValue57 = (int)(recoveredValue52);
                        int recoveredValue58 = (int)(recoveredValue55);
                        int recoveredValue59 = (int)(recoveredValue55);
                        recoveredValue29 = recoveredValue56;
                        recoveredValue30 = recoveredValue57;
                        recoveredValue31 = recoveredValue58;
                        recoveredValue32 = recoveredValue59;
                        continue looprecoveredValue33;
                     } else {
                        short[] recoveredValue60 = recoveredValue3[recoveredValue23];
                        short recoveredValue61 = recoveredValue60[recoveredValue43];
                        short recoveredValue62 = arg0[recoveredValue31];
                        short recoveredValue63 = arg0[recoveredValue45];
                        short recoveredValue64 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue62), (short)(recoveredValue63));
                        short recoveredValue65 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue61), (short)(recoveredValue64));
                        short recoveredValue66 = recoveredValue65;
                        short recoveredValue67 = recoveredValue14[recoveredValue23];
                        short recoveredValue68 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue67), (short)(recoveredValue66));
                        int recoveredValue69 = recoveredValue43 + (1);
                        recoveredValue14[recoveredValue23] = recoveredValue68;
                        int recoveredValue70 = recoveredValue45 + (1);
                        int recoveredValue71 = (int)(recoveredValue69);
                        int recoveredValue72 = (int)(recoveredValue66);
                        int recoveredValue73 = (int)(recoveredValue70);
                        int recoveredValue74 = (int)(recoveredValue70);
                        recoveredValue43 = recoveredValue71;
                        recoveredValue44 = recoveredValue72;
                        recoveredValue45 = recoveredValue73;
                        recoveredValue46 = recoveredValue74;
                        continue looprecoveredValue47;
                     }
                  }
               }
            }
         }
      }
   }
}
