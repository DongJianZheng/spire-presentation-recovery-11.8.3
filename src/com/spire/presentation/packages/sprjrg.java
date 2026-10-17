package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprjrg implements sprti {
   private static final sprrwg spr_u201D_ = new sprrwg();
   private final sprmah spr_u2031_;

   @Override
   public sprbg spr_u2593__u2013_/* $VF was: spr▓– */(sproam sproam, spraxg spraxg) throws sprtqg {
      return sprlxg.spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam, spraxg);
   }

   @Override
   public byte[] spr_u2546__u2013_/* $VF was: spr╆– */(int i, byte[][] abyte) throws sprtqg {
      try {
         spryye spryye = spr_u201D_.spr_u258F__u2326_/* $VF was: spr▏⌦ */(this.spr_u2031_);
         if (i != 18) {
            sprwn sprwn = sprczg.spr_u2515__u2326_/* $VF was: spr┕⌦ */(i);
            sprxll sprxll = new sprxll(sprwn);
            sprxll.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
            sprxll sprxllx;
            if (i != 2 && i != 1) {
               sprwrk sprwrk;
               int l;
               byte[] abyte9 = new byte[l = ((sprwrk = (sprwrk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8];
               boolean flag = true;
               byte[] abyte6 = abyte9;
               byte[] abyte7;
               byte[][] abyte10;
               if ((abyte7 = abyte[0]).length - 2 > l) {
                  sprxll.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte7, 3, abyte7.length - 3);
                  abyte10 = abyte;
               } else {
                  System.arraycopy(abyte7, 2, abyte6, abyte6.length - (abyte7.length - 2), abyte7.length - 2);
                  sprxll.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte6, 0, abyte6.length);
                  abyte10 = abyte;
               }

               abyte7 = abyte10[1];

               int i1;
               for (int j1 = i1 = 0; j1 != abyte6.length; j1 = i1) {
                  abyte6[i1++] = 0;
               }

               if (abyte7.length - 2 > l) {
                  sprxll.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte7, 3, abyte7.length - 3);
                  sprxllx = sprxll;
               } else {
                  System.arraycopy(abyte7, 2, abyte6, abyte6.length - (abyte7.length - 2), abyte7.length - 2);
                  sprxll.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte6, 0, abyte6.length);
                  sprxllx = sprxll;
               }
            } else {
               byte[] abyte5 = abyte[0];
               sprxll.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte5, 2, abyte5.length - 2);
               sprxllx = sprxll;
            }

            return sprxllx.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
         } else {
            sprvdm sprvdm = (sprvdm)this.spr_u2031_.spr_u2504__u2326_/* $VF was: spr┄⌦ */().spr_u2447_/* $VF was: spr⑇ */();
            byte[] abyte1;
            int j = ((((abyte1 = abyte[0])[0] & 255) << 8) + (abyte1[1] & 255) + 7) / 8;
            if (2 + j + 1 > abyte1.length) {
               throw new sprtqg(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";b=c:i:,2i0k*d~c+x~c8,,m0k;"));
            }

            byte[] abyte11 = new byte[j];
            boolean flag1 = true;
            byte[] abyte2 = abyte11;
            System.arraycopy(abyte1, 2, abyte2, 0, j);
            int k = abyte1[j + 2] & 255;
            if (2 + j + 1 + k > abyte1.length) {
               throw new sprtqg(sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018O\u001eN\u0019D\u0019\u0001\u0011D\u0013F\tI]N\bU]N\u001b\u0001\u000f@\u0013F\u0018"));
            }

            abyte11 = new byte[k];
            flag1 = true;
            byte[] abyte3 = abyte11;
            System.arraycopy(abyte1, 2 + j + 1, abyte3, 0, k);
            byte[] abyte4;
            if (sprvdm.spr_u3027__u2476_/* $VF was: spr〧⑶ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhrm.spr_u203C_)) {
               if (abyte2.length != 33 || 64 != abyte2[0]) {
                  throw new IllegalArgumentException(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017b(m2e:,\u001dy,z;>k9o5~|+n2e=,5i'"));
               }

               sprwgk sprwgk = new sprwgk(abyte2, 1);
               sprzgl sprzgl = new sprzgl();
               sprzgl.spr_u2547__u2013_/* $VF was: spr╇– */(spryye);
               byte[] abyte12 = new byte[sprzgl.spr_u252B__u2013_/* $VF was: spr┫– */()];
               boolean flag2 = true;
               abyte4 = abyte12;
               sprzgl.spr_u2540__u2013_/* $VF was: spr╀– */(sprwgk, abyte4, 0);
            } else {
               sprqxk sprqxk = ((sprzuk)spryye).spr_u25D1_/* $VF was: spr◑ */();
               sprnzk sprnzk = new sprnzk(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte2), sprqxk);
               sprqgl sprqgl = new sprqgl();
               sprqgl.spr_u2547__u2013_/* $VF was: spr╇– */(spryye);
               BigInteger biginteger = sprqgl.spr_u2531__u2013_/* $VF was: spr┱– */(sprnzk);
               abyte4 = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */(sprqgl.spr_u2588_/* $VF was: spr█ */(), biginteger);
            }

            sprpbh sprpbh = new sprpbh(new sprcvg().spr_u2534_/* $VF was: spr┴ */(sprvdm.spr_u2541__u2013_/* $VF was: spr╁– */()), sprvdm.spr_u2019__u2476_/* $VF was: spr’⑶ */());
            byte[] abyte8 = sprcwg.spr_u233B__u232B_/* $VF was: spr⌻⌫ */(this.spr_u2031_.spr_u2504__u2326_/* $VF was: spr┄⌦ */(), new sprlzg());
            sprtpk sprtpk = new sprtpk(sprpbh.spr_u2447__u2326_/* $VF was: spr⑇⌦ */(abyte4, abyte8));
            spryy spryy = sprczg.spr_u2505__u2326_/* $VF was: spr┅⌦ */(sprvdm.spr_u2019__u2476_/* $VF was: spr’⑶ */());
            spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
            return sproah.spr_u2530__u2326_/* $VF was: spr┰⌦ */(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte3, 0, abyte3.length));
         }
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(
                  0,
                  sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0018Y\u001eD\rU\u0014N\u0013\u0001\u001eS\u0018@\tH\u0013F]T\u000eD\u000f\u0001\u0016D\u0004H\u0013F]L\u001cU\u0018S\u0014@\u0011\u001b]"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (sprull sprull) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";t=i.x7c0,:i=~'|*e0k~\u007f;\u007f-e1b~e0j16~"))
               .append(sprull.getMessage())
               .toString(),
            sprull
         );
      }
   }

   @Override
   public sprbg spr_u2579__u2013_/* $VF was: spr╹– */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      return sprlxg.spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm, spraxg);
   }

   public sprjrg(sprmah sprmah) {
      this.spr_u2031_ = sprmah;
   }

   @Override
   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(j);
      return sprrxg.spr_u253A__u232B_/* $VF was: spr┺⌫ */((boolean)i, sprmr, abyte);
   }
}
