package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

import java.math.BigInteger;

public class sprttl {
   private sprjj spr_u2031_;

   public sprzne spr_u222C__u2476_/* $VF was: spr∬⑶ */(sprvhm sprvhm) {
      return new sprzne(this.spr_u2588__u2476_/* $VF was: spr█⑶ */(sprvhm));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 1;
      int k1 = 2 ^ 5;
      int l1 = 2 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprvim spr_u2508__u2476_/* $VF was: spr┈⑶ */(sprvhm sprvhm) {
      return new sprvim(this.spr_u2588__u2476_/* $VF was: spr█⑶ */(sprvhm));
   }

   public sprvim spr_u251E__u2476_/* $VF was: spr┞⑶ */(sprvhm sprvhm) {
      byte[] abyte = this.spr_u2588__u2476_/* $VF was: spr█⑶ */(sprvhm);
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, abyte.length - 8, abyte1, 0, abyte1.length);
      abyte1[0] = (byte)(abyte1[0] & 15);
      abyte1[0] = (byte)(abyte1[0] | 64);
      return new sprvim(abyte1);
   }

   public sprzne spr_u25A4__u2476_/* $VF was: spr▤⑶ */(sprvhm sprvhm, spraem spraem, BigInteger biginteger) {
      return new sprzne(this.spr_u2588__u2476_/* $VF was: spr█⑶ */(sprvhm), spraem, biginteger);
   }

   public com.spire.presentation.packages.sprzne spr_u222D__u2500_(com.spire.presentation.packages.sprtpl arg0) {
      com.spire.presentation.packages.sprigm recoveredValue2 = new com.spire.presentation.packages.sprigm((com.spire.presentation.packages.sprnbm)((((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2022_())));
      com.spire.presentation.packages.sprigm recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprzne recoveredValue9 = new com.spire.presentation.packages.sprzne((byte[])((this.spr_u2554__u2476_((com.spire.presentation.packages.sprtpl)(arg0)))), (com.spire.presentation.packages.spraem)((new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprigm)(recoveredValue3)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprtpl)(arg0)).spr_u00AC_())));
      return (com.spire.presentation.packages.sprzne)(recoveredValue9);
   }

   public sprttl(sprjj sprjj) {
      this.spr_u2031_ = sprjj;
   }

   private byte[] spr_u2588__u2476_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprgbf recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprgbf)(recoveredValue0)).spr_u00A7__u00AC_();
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjj recoveredValue3 = ((com.spire.presentation.packages.sprttl)(this)).spr_u2031_;
      java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sprjj)(recoveredValue3)).spr_u233C_();
      java.io.OutputStream recoveredValue5 = recoveredValue4;
      tryExitrecoveredValue6: {
try {
         ((java.io.OutputStream)(recoveredValue5)).write((byte[])(recoveredValue2));
         ((java.io.OutputStream)(recoveredValue5)).close();
         
         break tryExitrecoveredValue6;
      } catch (java.io.IOException recoveredValue8) {
         com.spire.presentation.packages.sprewl recoveredValue18 = new com.spire.presentation.packages.sprewl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod.spr_u2156__u201C_((java.lang.String)(("6\u001b\"\u0017/\u0010c\u0001,U \u0014/\u00166\u0019\"\u0001&U*\u0011&\u001b7\u001c%\u001c&\u0007yU"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue8)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue8));
         throw recoveredValue18;
      }
      }
      com.spire.presentation.packages.sprjj recoveredValue19 = ((com.spire.presentation.packages.sprttl)(this)).spr_u2031_;
      byte[] recoveredValue20 = ((com.spire.presentation.packages.sprjj)(recoveredValue19)).spr_u2525_();
      return (byte[])(recoveredValue20);
   }

   private byte[] spr_u2554__u2476_(com.spire.presentation.packages.sprtpl arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2546__u21AE_();
      if (recoveredValue0 == 3) {
         com.spire.presentation.packages.sprlem recoveredValue1 = com.spire.presentation.packages.sprrdm.spr_u2030_;
         com.spire.presentation.packages.sprrdm recoveredValue2 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue1));
         com.spire.presentation.packages.sprrdm recoveredValue3 = recoveredValue2;
         if (recoveredValue2 == null) {
            com.spire.presentation.packages.sprvhm recoveredValue4 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2503__u203B_();
            byte[] recoveredValue5 = this.spr_u2588__u2476_((com.spire.presentation.packages.sprvhm)(recoveredValue4));
            return (byte[])(recoveredValue5);
         } else {
            com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprrdm)(recoveredValue3)).spr_u251E__u21AE_();
            com.spire.presentation.packages.sproug recoveredValue7 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sproug)(recoveredValue7)).spr_u222D__u21C6_();
            return (byte[])(recoveredValue8);
         }
      } else {
         com.spire.presentation.packages.sprvhm recoveredValue9 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2503__u203B_();
         byte[] recoveredValue10 = this.spr_u2588__u2476_((com.spire.presentation.packages.sprvhm)(recoveredValue9));
         return (byte[])(recoveredValue10);
      }
   }
}
