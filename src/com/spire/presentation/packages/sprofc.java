package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprofc extends SignatureSpi implements sprm, sprs {
   private spruj spr_u203C_ = new sprkrc();
   private sprlc spr_u201D_;
   private static byte[] spr_u2031_;

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\f\u007f\u000bv\u0007K\u0007l2y\u0010y\u000f}\u0016}\u00108\u0017v\u0011m\u0012h\rj\u0016}\u0006")
      );
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger = this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         byte[] abyte1 = abiginteger[0].toByteArray();
         byte[] abyte2 = abiginteger[1].toByteArray();
         byte[] abyte4 = new byte[abyte1.length > abyte2.length ? abyte1.length * 2 : abyte2.length * 2];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte2, 0, abyte3, abyte3.length / 2 - abyte2.length, abyte2.length);
         System.arraycopy(abyte1, 0, abyte3, abyte3.length - abyte1.length, abyte1.length);
         return new sprlqe(abyte3).spr_u2018_/* $VF was: spr‘ */();
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprofc sprofc;
      if (publickey instanceof sprvb) {
         sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprofc = this;
      } else {
         try {
            if (!((publickey = sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()))) instanceof sprvb)) {
               throw new InvalidKeyException(
                  sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "_\u0007RAHFN\u0003_\t[\bU\u0015YFW\u0003EFH\u001fL\u0003\u001c\u000fRFx5}F^\u0007O\u0003XFO\u000f[\bY\u0014"
                  )
               );
            }

            sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         } catch (Exception exception) {
            throw new InvalidKeyException(
               sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "{\u0003vElBj\u0007{\r\u007f\fq\u0011}Bs\u0007aBl\u001bh\u00078\u000bvB\\1YBz\u0003k\u0007|Bk\u000b\u007f\f}\u0010"
               )
            );
         }

         sprofc = this;
      }

      sprofc.spr_u201D_ = new sprzld(this.spr_u2509__u2022_/* $VF was: spr┉• */(((sprccd)publickey).spr_u2528__u2030_/* $VF was: spr┨‰ */()));
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte6 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte6;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         byte[] abyte2;
         byte[] abyte5 = new byte[(abyte2 = ((sprxue)sprxue.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length / 2];
         boolean flag = true;
         byte[] abyte3 = abyte5;
         abyte5 = new byte[abyte2.length / 2];
         flag = true;
         byte[] abyte4 = abyte5;
         System.arraycopy(abyte2, 0, abyte4, 0, abyte2.length / 2);
         System.arraycopy(abyte2, abyte2.length / 2, abyte3, 0, abyte2.length / 2);
         BigInteger[] abiginteger1 = new BigInteger[2];
         flag = true;
         abiginteger = abiginteger1;
         boolean flag2 = false;
         abiginteger[0] = new BigInteger(1, abyte3);
         abiginteger[1] = new BigInteger(1, abyte4);
      } catch (Exception exception) {
         throw new SignatureException(
            sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003N\u0014S\u0014\u001c\u0002Y\u0005S\u0002U\b[FO\u000f[\b]\u0012I\u0014YF^\u001fH\u0003OH")
         );
      }

      return this.spr_u203C_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\f\u007f\u000bv\u0007K\u0007l2y\u0010y\u000f}\u0016}\u00108\u0017v\u0011m\u0012h\rj\u0016}\u0006")
      );
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\b[\u000fR\u0003o\u0003H6]\u0014]\u000bY\u0012Y\u0014\u001c\u0013R\u0015I\u0016L\tN\u0012Y\u0002")
      );
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprhgb sprhgb = null;
      if (privatekey instanceof sprjb) {
         sprhgb = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      }

      this.spr_u201D_ = new sprzld(spr_u2031_);
      if (this.appRandom != null) {
         boolean flag = true;
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprhgb, this.appRandom));
      } else {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprhgb);
      }
   }

   public byte[] spr_u2509__u2022_/* $VF was: spr┉• */(byte[] abyte) {
      byte[] abyte2 = new byte[128];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         abyte1[i * 2] = (byte)(abyte[i] >> 4 & 15);
         int k = i * 2 + 1;
         b0 = (byte)(abyte[i] & 15);
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   static {
      byte[] abyte = new byte[128];
      boolean flag = true;
      abyte[0] = 10;
      abyte[1] = 9;
      abyte[2] = 13;
      abyte[3] = 6;
      abyte[4] = 14;
      abyte[5] = 11;
      abyte[6] = 4;
      abyte[7] = 5;
      abyte[8] = 15;
      abyte[9] = 1;
      abyte[10] = 3;
      abyte[11] = 12;
      abyte[12] = 7;
      abyte[13] = 0;
      abyte[14] = 8;
      abyte[15] = 2;
      abyte[16] = 8;
      abyte[17] = 0;
      abyte[18] = 12;
      abyte[19] = 4;
      abyte[20] = 9;
      abyte[21] = 6;
      abyte[22] = 7;
      abyte[23] = 11;
      abyte[24] = 2;
      abyte[25] = 3;
      abyte[26] = 1;
      abyte[27] = 15;
      abyte[28] = 5;
      abyte[29] = 14;
      abyte[30] = 10;
      abyte[31] = 13;
      abyte[32] = 15;
      abyte[33] = 6;
      abyte[34] = 5;
      abyte[35] = 8;
      abyte[36] = 14;
      abyte[37] = 11;
      abyte[38] = 10;
      abyte[39] = 4;
      abyte[40] = 12;
      abyte[41] = 0;
      abyte[42] = 3;
      abyte[43] = 7;
      abyte[44] = 2;
      abyte[45] = 9;
      abyte[46] = 1;
      abyte[47] = 13;
      abyte[48] = 3;
      abyte[49] = 8;
      abyte[50] = 13;
      abyte[51] = 9;
      abyte[52] = 6;
      abyte[53] = 11;
      abyte[54] = 15;
      abyte[55] = 0;
      abyte[56] = 2;
      abyte[57] = 5;
      abyte[58] = 12;
      abyte[59] = 10;
      abyte[60] = 4;
      abyte[61] = 14;
      abyte[62] = 1;
      abyte[63] = 7;
      abyte[64] = 15;
      abyte[65] = 8;
      abyte[66] = 14;
      abyte[67] = 9;
      abyte[68] = 7;
      abyte[69] = 2;
      abyte[70] = 0;
      abyte[71] = 13;
      abyte[72] = 12;
      abyte[73] = 6;
      abyte[74] = 1;
      abyte[75] = 5;
      abyte[76] = 11;
      abyte[77] = 4;
      abyte[78] = 3;
      abyte[79] = 10;
      abyte[80] = 2;
      abyte[81] = 8;
      abyte[82] = 9;
      abyte[83] = 7;
      abyte[84] = 5;
      abyte[85] = 15;
      abyte[86] = 0;
      abyte[87] = 11;
      abyte[88] = 12;
      abyte[89] = 1;
      abyte[90] = 13;
      abyte[91] = 14;
      abyte[92] = 10;
      abyte[93] = 3;
      abyte[94] = 6;
      abyte[95] = 4;
      abyte[96] = 3;
      abyte[97] = 8;
      abyte[98] = 11;
      abyte[99] = 5;
      abyte[100] = 6;
      abyte[101] = 4;
      abyte[102] = 14;
      abyte[103] = 10;
      abyte[104] = 2;
      abyte[105] = 12;
      abyte[106] = 1;
      abyte[107] = 7;
      abyte[108] = 9;
      abyte[109] = 15;
      abyte[110] = 13;
      abyte[111] = 0;
      abyte[112] = 1;
      abyte[113] = 2;
      abyte[114] = 3;
      abyte[115] = 14;
      abyte[116] = 6;
      abyte[117] = 13;
      abyte[118] = 11;
      abyte[119] = 8;
      abyte[120] = 15;
      abyte[121] = 10;
      abyte[122] = 12;
      abyte[123] = 5;
      abyte[124] = 7;
      abyte[125] = 9;
      abyte[126] = 0;
      abyte[127] = 4;
      spr_u2031_ = abyte;
   }
}
