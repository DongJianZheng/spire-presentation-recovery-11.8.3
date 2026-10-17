package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprafb;
import com.spire.presentation.packages.sprddb;
import com.spire.presentation.packages.sprhfb;
import com.spire.presentation.packages.sprjya;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprteb;
import com.spire.presentation.packages.spru;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprygb;
import java.security.SecureRandom;

public class sprvbb implements spru {
   public sprafb spr_u2020_;
   private short[] spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprteb spr_u201D_ = new sprteb();
   public int spr_u2031_;

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprjya[] asprjya;
      int i = (asprjya = ((sprygb)this.spr_u2020_).spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()).length;
      short[] ashort7 = new short[((sprygb)this.spr_u2020_).spr_u00AC__u2046_/* $VF was: spr¬⁆ */().length];
      boolean flag1 = true;
      this.spr_u2026_ = ashort7;
      byte[] ashort6 = new byte[asprjya[i - 1].spr_u2158__u2046_/* $VF was: spr⅘⁆ */()];
      short short1 = 1;
      byte[] abyte1 = (byte[])ashort6;
      short[] ashort5 = this.spr_u2247__u2042_/* $VF was: spr≇⁂ */(abyte);

      boolean flag;
      do {
         flag = true;
         int j = 0;

         try {
            short[] ashort = this.spr_u215F__u2020_/* $VF was: spr⅟† */(asprjya, ashort5);

            int k;
            for (int i1 = k = 0; i1 < i; i1 = ++k) {
               ashort7 = new short[asprjya[k].spr_u2544__u2046_/* $VF was: spr╄⁆ */()];
               flag1 = true;
               short[] ashort1 = ashort7;
               short[] ashort6__short_array_737_30 = new short[asprjya[k].spr_u2544__u2046_/* $VF was: spr╄⁆ */()];
               short1 = 1;

               int l;
               for (int j1 = l = 0; j1 < asprjya[k].spr_u2544__u2046_/* $VF was: spr╄⁆ */(); j1 = ++l) {
                  short1 = ashort[j];
                  j++;
                  ashort1[l] = short1;
               }

               short[] ashort2;
               if ((ashort2 = this.spr_u201D_.spr_u2578__u2046_/* $VF was: spr╸⁆ */(asprjya[k].spr_u2327__u2046_/* $VF was: spr⌧⁆ */(this.spr_u2026_), ashort1)) == null) {
                  throw new Exception(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006D\u0019!#rjo%ujr%m<d+c&dk"));
               }

               for (int k1 = l = 0; k1 < ashort2.length; k1 = l) {
                  ashort6__short_array_737_30 = this.spr_u2026_;
                  int l1 = asprjya[k].spr_u2019__u2042_/* $VF was: spr’⁂ */() + l;
                  short1 = ashort2[l];
                  l++;
                  ashort6__short_array_737_30[l1] = short1;
               }
            }

            short[] ashort3 = this.spr_u201D_.spr_u2514__u2046_/* $VF was: spr└⁆ */(((sprygb)this.spr_u2020_).spr_u2155__u2020_/* $VF was: spr⅕† */(), this.spr_u2026_);
            short[] ashort4 = this.spr_u201D_.spr_u251E__u2046_/* $VF was: spr┞⁆ */(((sprygb)this.spr_u2020_).spr_u00AC__u2046_/* $VF was: spr¬⁆ */(), ashort3);
            k = 0;

            while (k < abyte1.length) {
               int i2 = k;
               byte b0 = (byte)ashort4[k];
               k++;
               abyte1[i2] = b0;
            }
         } catch (Exception exception) {
            flag = false;
         }
      } while (!flag);

      return abyte1;
   }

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
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprvbb sprvbb;
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local113_20 = spraedx = (spraed)sprt;
            this.spr_u203C_ = spraedx__local113_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2020_ = (sprygb)spraedx__local113_20.spr_u25D1_/* $VF was: spr◑ */();
            sprvbb = this;
         } else {
            this.spr_u203C_ = new SecureRandom();
            this.spr_u2020_ = (sprygb)sprt;
            sprvbb = this;
         }
      } else {
         this.spr_u2020_ = (sprhfb)sprt;
         sprvbb = this;
      }

      sprvbb.spr_u2031_ = this.spr_u2020_.spr_u258D__u2046_/* $VF was: spr▍⁆ */();
   }

   private /* synthetic */ short[] spr_u2247__u2042_(byte[] arg0) {
        short[] sArray = new short[this.spr_u2031_];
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

   private short[] spr_u215F__u2020_(com.spire.presentation.packages.sprjya[] arg0, short[] arg1) {
      int recoveredValue0 = arg1.length;
      short[] recoveredValue1 = new short[recoveredValue0];
      short[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprteb recoveredValue3 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u201D_;
      com.spire.presentation.packages.sprafb recoveredValue4 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprygb recoveredValue5 = (com.spire.presentation.packages.sprygb)(recoveredValue4);
      short[] recoveredValue6 = ((com.spire.presentation.packages.sprygb)(recoveredValue5)).spr_u2328__u2042_();
      short[] recoveredValue7 = ((com.spire.presentation.packages.sprteb)(recoveredValue3)).spr_u2514__u2046_((short[])(recoveredValue6), (short[])(arg1));
      short[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprteb recoveredValue9 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u201D_;
      com.spire.presentation.packages.sprafb recoveredValue10 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprygb recoveredValue11 = (com.spire.presentation.packages.sprygb)(recoveredValue10);
      short[][] recoveredValue12 = ((com.spire.presentation.packages.sprygb)(recoveredValue11)).spr_u322D__u20DF__u2046_();
      short[] recoveredValue13 = ((com.spire.presentation.packages.sprteb)(recoveredValue9)).spr_u251E__u2046_((short[][])(recoveredValue12), (short[])(recoveredValue8));
      short[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         com.spire.presentation.packages.sprjya recoveredValue19 = arg0[0];
         int recoveredValue20 = ((com.spire.presentation.packages.sprjya)(recoveredValue19)).spr_u2019__u2042_();
         if (recoveredValue17 >= recoveredValue20) {
            return (short[])(recoveredValue14);
         } else {
            short[] recoveredValue21 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2026_;
            java.security.SecureRandom recoveredValue22 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u203C_;
            int recoveredValue23 = ((java.security.SecureRandom)(recoveredValue22)).nextInt();
            short recoveredValue24 = (short)(recoveredValue23);
            recoveredValue21[recoveredValue16] = recoveredValue24;
            short[] recoveredValue25 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2026_;
            short[] recoveredValue26 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2026_;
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
      com.spire.presentation.packages.sprafb recoveredValue0 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprhfb recoveredValue1 = (com.spire.presentation.packages.sprhfb)(recoveredValue0);
      short[][] recoveredValue2 = ((com.spire.presentation.packages.sprhfb)(recoveredValue1)).spr_u257E__u2046_();
      short[][] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprafb recoveredValue4 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprhfb recoveredValue5 = (com.spire.presentation.packages.sprhfb)(recoveredValue4);
      short[][] recoveredValue6 = ((com.spire.presentation.packages.sprhfb)(recoveredValue5)).spr_u258E__u2046_();
      short[][] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprafb recoveredValue8 = ((com.spire.presentation.packages.sprvbb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprhfb recoveredValue9 = (com.spire.presentation.packages.sprhfb)(recoveredValue8);
      short[] recoveredValue10 = ((com.spire.presentation.packages.sprhfb)(recoveredValue9)).spr_u233E__u2042_();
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
                  short recoveredValue36 = com.spire.presentation.packages.sprddb.spr_u2585__u2046_((short)(recoveredValue34), (short)(recoveredValue35));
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
                        short recoveredValue51 = com.spire.presentation.packages.sprddb.spr_u2545__u2046_((short)(recoveredValue49), (short)(recoveredValue50));
                        short recoveredValue52 = recoveredValue51;
                        short recoveredValue53 = recoveredValue14[recoveredValue23];
                        short recoveredValue54 = com.spire.presentation.packages.sprddb.spr_u2585__u2046_((short)(recoveredValue53), (short)(recoveredValue52));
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
                        short recoveredValue64 = com.spire.presentation.packages.sprddb.spr_u2545__u2046_((short)(recoveredValue62), (short)(recoveredValue63));
                        short recoveredValue65 = com.spire.presentation.packages.sprddb.spr_u2545__u2046_((short)(recoveredValue61), (short)(recoveredValue64));
                        short recoveredValue66 = recoveredValue65;
                        short recoveredValue67 = recoveredValue14[recoveredValue23];
                        short recoveredValue68 = com.spire.presentation.packages.sprddb.spr_u2585__u2046_((short)(recoveredValue67), (short)(recoveredValue66));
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
