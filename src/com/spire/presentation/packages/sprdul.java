package com.spire.presentation.packages;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprdul {
   private static final Map spr_u2019_ = new HashMap();
   private static final short[] spr_u00B6_;
   public static final Map spr_u201C_ = new HashMap();
   public static final sprni spr_u2018_ = sprlgg.spr_u201D_;
   private static final short[] spr_u2020_;
   private sprmz spr_u2026_;
   public static final Map spr_u203C_ = new HashMap();
   public static final Map spr_u201D_ = new HashMap();
   private static final Set spr_u2031_ = new HashSet();

   public void spr_u00A9__u246B_/* $VF was: spr©⑫ */(sprddm sprddm, Key key) throws sprlyl {
      int i;
      if ((i = spr_u2018_.spr_u258A__u2013_/* $VF was: spr▊– */(sprddm)) > 0) {
         byte[] abyte = null;

         byte[] abyte1;
         label20: {
            try {
               abyte = key.getEncoded();
            } catch (Exception exception) {
               abyte1 = abyte;
               break label20;
            }

            abyte1 = abyte;
         }

         if (abyte1 != null && abyte.length * 8 != i) {
            throw new sprlyl(
               spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "[\u0000n\u001d}\f{\u001c>\u0013{\u0001>\u000bw\u0002{Xx\u0017lX\u007f\u0014y\u0017l\u0011j\u0010sXQ1ZXp\u0017jXx\u0017k\u0016zXw\u0016>\n{\u001bw\bw\u001dp\f0"
               )
            );
         }
      }
   }

   public Mac spr_u2582__u246B_/* $VF was: spr▂⑫ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u201C_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b,\u0006#\u00079H.\u001a(\t9\rm\u0005,\u000bwH"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Mac spr_u2013__u246B_/* $VF was: spr–⑫ */(Key key, sprddm sprddm) throws sprlyl {
      return (Mac)spr_u251D__u246B_/* $VF was: spr┝⑫ */(new sprknl(this, sprddm, key));
   }

   public sprddm spr_u2533__u232B_/* $VF was: spr┳⌫ */(sprlem sprlem, AlgorithmParameterSpec algorithmparameterspec) {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         return new sprddm(sprlem, new sprfvg(((IvParameterSpec)algorithmparameterspec).getIV()));
      }

      if (algorithmparameterspec instanceof RC2ParameterSpec) {
         RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
         int i;
         if ((i = ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits()) != -1) {
            int j;
            if (i < 256) {
               j = spr_u00B6_[i];
            } else {
               j = i;
            }

            return new sprddm(sprlem, new sprfkm(j, rc2parameterspec.getIV()));
         } else {
            return new sprddm(sprlem, new sprfkm(rc2parameterspec.getIV()));
         }
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rp\u0013p\u0017i\u0016>\b\u007f\n\u007f\u0015{\f{\n>\u000bn\u001d}B>"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   public KeyGenerator spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b,\u0006#\u00079H.\u001a(\t9\rm\u0003(\u0011m\u000f(\u0006(\u001a,\u001c\"\u001awH"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public boolean spr_u254B__u244A_/* $VF was: spr╋⑊ */(sprlem sprlem) {
      return spr_u2031_.contains(sprlem);
   }

   public KeyFactory spr_u2158__u246B_/* $VF was: spr⅘⑫ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_u2158_/* $VF was: spr⅘ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u2158_/* $VF was: spr⅘ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0019p\u0016q\f>\u001bl\u001d\u007f\f{Xu\u001dgXx\u0019}\fq\ngB>"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Cipher spr_u224B__u246B_/* $VF was: spr≋⑫ */(sprlem sprlem) throws sprlyl {
      String s;
      if ((s = (String)spr_u201D_.get(sprlem)) == null) {
         throw new sprlyl(new StringBuilder().insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0007m\u0006,\u0005(H+\u0007?H")).append(sprlem).toString());
      }

      s = new StringBuilder().insert(0, s).append(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("L>]K,I//l\u0019n")).toString();

      try {
         return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(s);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t#\u0006\"\u001cm\u000b?\r,\u001c(H.\u0001=\u0000(\u001awH"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   static {
      spr_u201D_.put(sprpsl.spr_u2440_, "DES");
      spr_u201D_.put(sprpsl.spr_u250D_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<[+[<["));
      spr_u201D_.put(sprpsl.spr_u2013_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\b;"));
      spr_u201D_.put(sprpsl.spr_u21A0_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("_=M"));
      spr_u201D_.put(sprpsl.spr_u2022_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\b;"));
      spr_u201D_.put(sprpsl.spr_u201D_, "RC2");
      spr_u201D_.put(sprpsl.spr_u2511_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]9M,+"));
      spr_u201D_.put(sprpsl.spr_u244A_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\t \r!\u0004$\t"));
      spr_u201D_.put(sprpsl.spr_u2510_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u007f\u0015{\u0014r\u0011\u007f"));
      spr_u201D_.put(sprpsl.spr_u222B_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\t \r!\u0004$\t"));
      spr_u201D_.put(sprpsl.spr_u222E_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+[=Z"));
      spr_u201D_.put(sprdl.spr_u244A_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000e\\"));
      spr_u201D_.put(sprqo.spr_u2021_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y7M,,@/L)"));
      spr_u203C_.put(sprpsl.spr_u2440_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t-\u001eG\u000e*\u000eG\u001d#\u000e;x8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u201D_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("*]J1;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprpsl.spr_u250D_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\b;\b,\bG\u000e*\u000eG\u001d#\u000e;x8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u2013_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9[+1;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprpsl.spr_u21A0_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f-\u001eG\u000e*\u000eG\u001d#\u000e;x8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u2022_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9[+1;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprdl.spr_u252A_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f;\fG\b+\u000fG\u001d#\u000e;|8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u2511_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";_+JM1;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprpsl.spr_u244A_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("+,\u0005(\u0004!\u0001,G\u000e*\u000eG\u001d#\u000e;x8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u2510_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0019s\u001dr\u0014w\u00191;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprpsl.spr_u222B_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("+,\u0005(\u0004!\u0001,G\u000e*\u000eG\u001d#\u000e;x8,\f)\u0001#\u000f"));
      spr_u203C_.put(sprpsl.spr_u222E_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("M=[<1;\\;1(U;MMN\u0019z\u001cw\u0016y"));
      spr_u203C_.put(sprdl.spr_u244A_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000e\\"));
      spr_u201C_.put(sprpsl.spr_u250D_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z=M=Z=S\u0019}"));
      spr_u201C_.put(sprpsl.spr_u2013_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f-\u001e%,\u000b"));
      spr_u201C_.put(sprpsl.spr_u21A0_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9[+S\u0019}"));
      spr_u201C_.put(sprpsl.spr_u2022_, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f-\u001e%,\u000b"));
      spr_u201C_.put(sprpsl.spr_u201D_, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("*]JS\u0019}"));
      spr_u2019_.put(spraol.spr_u2020_.spr_u25A5__u244A_/* $VF was: spr▥⑊ */(), sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d*\u0006,\u000bZ\u001a!\u0019 \u0005%\f+\u001e \fY"));
      spr_u2019_.put(spraol.spr_u2031_.spr_u25A5__u244A_/* $VF was: spr▥⑊ */(), spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\\3Z>,/W,V0S9]+V9,J*"));
      spr_u2019_.put(spraol.spr_u201D_.spr_u25A5__u244A_/* $VF was: spr▥⑊ */(), sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d*\u0006,\u000bZ\u001a!\u0019 \u0005%\f+\u001e \fZx^"));
      spr_u2019_.put(spraol.spr_u2018_.spr_u25A5__u244A_/* $VF was: spr▥⑊ */(), spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\\3Z>,/W,V0S9]+V9-@*"));
      spr_u2019_.put(spraol.spr_u203C_.spr_u25A5__u244A_/* $VF was: spr▥⑊ */(), sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d*\u0006,\u000bZ\u001a!\u0019 \u0005%\f+\u001e \f]|Z"));
      spr_u2031_.add(sprwr.spr_u2242_);
      spr_u2031_.add(sprwr.spr_u232C_);
      spr_u2031_.add(sprwr.spr_u21AE_);
      spr_u2031_.add(sprwr.spr_u232B_);
      spr_u2031_.add(sprwr.spr_u2122_);
      spr_u2031_.add(sprwr.spr_u2328_);
      short[] ashort = new short[256];
      boolean flag = true;
      ashort[0] = 189;
      ashort[1] = 86;
      ashort[2] = 234;
      ashort[3] = 242;
      ashort[4] = 162;
      ashort[5] = 241;
      ashort[6] = 172;
      ashort[7] = 42;
      ashort[8] = 176;
      ashort[9] = 147;
      ashort[10] = 209;
      ashort[11] = 156;
      ashort[12] = 27;
      ashort[13] = 51;
      ashort[14] = 253;
      ashort[15] = 208;
      ashort[16] = 48;
      ashort[17] = 4;
      ashort[18] = 182;
      ashort[19] = 220;
      ashort[20] = 125;
      ashort[21] = 223;
      ashort[22] = 50;
      ashort[23] = 75;
      ashort[24] = 247;
      ashort[25] = 203;
      ashort[26] = 69;
      ashort[27] = 155;
      ashort[28] = 49;
      ashort[29] = 187;
      ashort[30] = 33;
      ashort[31] = 90;
      ashort[32] = 65;
      ashort[33] = 159;
      ashort[34] = 225;
      ashort[35] = 217;
      ashort[36] = 74;
      ashort[37] = 77;
      ashort[38] = 158;
      ashort[39] = 218;
      ashort[40] = 160;
      ashort[41] = 104;
      ashort[42] = 44;
      ashort[43] = 195;
      ashort[44] = 39;
      ashort[45] = 95;
      ashort[46] = 128;
      ashort[47] = 54;
      ashort[48] = 62;
      ashort[49] = 238;
      ashort[50] = 251;
      ashort[51] = 149;
      ashort[52] = 26;
      ashort[53] = 254;
      ashort[54] = 206;
      ashort[55] = 168;
      ashort[56] = 52;
      ashort[57] = 169;
      ashort[58] = 19;
      ashort[59] = 240;
      ashort[60] = 166;
      ashort[61] = 63;
      ashort[62] = 216;
      ashort[63] = 12;
      ashort[64] = 120;
      ashort[65] = 36;
      ashort[66] = 175;
      ashort[67] = 35;
      ashort[68] = 82;
      ashort[69] = 193;
      ashort[70] = 103;
      ashort[71] = 23;
      ashort[72] = 245;
      ashort[73] = 102;
      ashort[74] = 144;
      ashort[75] = 231;
      ashort[76] = 232;
      ashort[77] = 7;
      ashort[78] = 184;
      ashort[79] = 96;
      ashort[80] = 72;
      ashort[81] = 230;
      ashort[82] = 30;
      ashort[83] = 83;
      ashort[84] = 243;
      ashort[85] = 146;
      ashort[86] = 164;
      ashort[87] = 114;
      ashort[88] = 140;
      ashort[89] = 8;
      ashort[90] = 21;
      ashort[91] = 110;
      ashort[92] = 134;
      ashort[93] = 0;
      ashort[94] = 132;
      ashort[95] = 250;
      ashort[96] = 244;
      ashort[97] = 127;
      ashort[98] = 138;
      ashort[99] = 66;
      ashort[100] = 25;
      ashort[101] = 246;
      ashort[102] = 219;
      ashort[103] = 205;
      ashort[104] = 20;
      ashort[105] = 141;
      ashort[106] = 80;
      ashort[107] = 18;
      ashort[108] = 186;
      ashort[109] = 60;
      ashort[110] = 6;
      ashort[111] = 78;
      ashort[112] = 236;
      ashort[113] = 179;
      ashort[114] = 53;
      ashort[115] = 17;
      ashort[116] = 161;
      ashort[117] = 136;
      ashort[118] = 142;
      ashort[119] = 43;
      ashort[120] = 148;
      ashort[121] = 153;
      ashort[122] = 183;
      ashort[123] = 113;
      ashort[124] = 116;
      ashort[125] = 211;
      ashort[126] = 228;
      ashort[127] = 191;
      ashort[128] = 58;
      ashort[129] = 222;
      ashort[130] = 150;
      ashort[131] = 14;
      ashort[132] = 188;
      ashort[133] = 10;
      ashort[134] = 237;
      ashort[135] = 119;
      ashort[136] = 252;
      ashort[137] = 55;
      ashort[138] = 107;
      ashort[139] = 3;
      ashort[140] = 121;
      ashort[141] = 137;
      ashort[142] = 98;
      ashort[143] = 198;
      ashort[144] = 215;
      ashort[145] = 192;
      ashort[146] = 210;
      ashort[147] = 124;
      ashort[148] = 106;
      ashort[149] = 139;
      ashort[150] = 34;
      ashort[151] = 163;
      ashort[152] = 91;
      ashort[153] = 5;
      ashort[154] = 93;
      ashort[155] = 2;
      ashort[156] = 117;
      ashort[157] = 213;
      ashort[158] = 97;
      ashort[159] = 227;
      ashort[160] = 24;
      ashort[161] = 143;
      ashort[162] = 85;
      ashort[163] = 81;
      ashort[164] = 173;
      ashort[165] = 31;
      ashort[166] = 11;
      ashort[167] = 94;
      ashort[168] = 133;
      ashort[169] = 229;
      ashort[170] = 194;
      ashort[171] = 87;
      ashort[172] = 99;
      ashort[173] = 202;
      ashort[174] = 61;
      ashort[175] = 108;
      ashort[176] = 180;
      ashort[177] = 197;
      ashort[178] = 204;
      ashort[179] = 112;
      ashort[180] = 178;
      ashort[181] = 145;
      ashort[182] = 89;
      ashort[183] = 13;
      ashort[184] = 71;
      ashort[185] = 32;
      ashort[186] = 200;
      ashort[187] = 79;
      ashort[188] = 88;
      ashort[189] = 224;
      ashort[190] = 1;
      ashort[191] = 226;
      ashort[192] = 22;
      ashort[193] = 56;
      ashort[194] = 196;
      ashort[195] = 111;
      ashort[196] = 59;
      ashort[197] = 15;
      ashort[198] = 101;
      ashort[199] = 70;
      ashort[200] = 190;
      ashort[201] = 126;
      ashort[202] = 45;
      ashort[203] = 123;
      ashort[204] = 130;
      ashort[205] = 249;
      ashort[206] = 64;
      ashort[207] = 181;
      ashort[208] = 29;
      ashort[209] = 115;
      ashort[210] = 248;
      ashort[211] = 235;
      ashort[212] = 38;
      ashort[213] = 199;
      ashort[214] = 135;
      ashort[215] = 151;
      ashort[216] = 37;
      ashort[217] = 84;
      ashort[218] = 177;
      ashort[219] = 40;
      ashort[220] = 170;
      ashort[221] = 152;
      ashort[222] = 157;
      ashort[223] = 165;
      ashort[224] = 100;
      ashort[225] = 109;
      ashort[226] = 122;
      ashort[227] = 212;
      ashort[228] = 16;
      ashort[229] = 129;
      ashort[230] = 68;
      ashort[231] = 239;
      ashort[232] = 73;
      ashort[233] = 214;
      ashort[234] = 174;
      ashort[235] = 46;
      ashort[236] = 221;
      ashort[237] = 118;
      ashort[238] = 92;
      ashort[239] = 47;
      ashort[240] = 167;
      ashort[241] = 28;
      ashort[242] = 201;
      ashort[243] = 9;
      ashort[244] = 105;
      ashort[245] = 154;
      ashort[246] = 131;
      ashort[247] = 207;
      ashort[248] = 41;
      ashort[249] = 57;
      ashort[250] = 185;
      ashort[251] = 233;
      ashort[252] = 76;
      ashort[253] = 255;
      ashort[254] = 67;
      ashort[255] = 171;
      spr_u00B6_ = ashort;
      ashort = new short[256];
      flag = true;
      ashort[0] = 93;
      ashort[1] = 190;
      ashort[2] = 155;
      ashort[3] = 139;
      ashort[4] = 17;
      ashort[5] = 153;
      ashort[6] = 110;
      ashort[7] = 77;
      ashort[8] = 89;
      ashort[9] = 243;
      ashort[10] = 133;
      ashort[11] = 166;
      ashort[12] = 63;
      ashort[13] = 183;
      ashort[14] = 131;
      ashort[15] = 197;
      ashort[16] = 228;
      ashort[17] = 115;
      ashort[18] = 107;
      ashort[19] = 58;
      ashort[20] = 104;
      ashort[21] = 90;
      ashort[22] = 192;
      ashort[23] = 71;
      ashort[24] = 160;
      ashort[25] = 100;
      ashort[26] = 52;
      ashort[27] = 12;
      ashort[28] = 241;
      ashort[29] = 208;
      ashort[30] = 82;
      ashort[31] = 165;
      ashort[32] = 185;
      ashort[33] = 30;
      ashort[34] = 150;
      ashort[35] = 67;
      ashort[36] = 65;
      ashort[37] = 216;
      ashort[38] = 212;
      ashort[39] = 44;
      ashort[40] = 219;
      ashort[41] = 248;
      ashort[42] = 7;
      ashort[43] = 119;
      ashort[44] = 42;
      ashort[45] = 202;
      ashort[46] = 235;
      ashort[47] = 239;
      ashort[48] = 16;
      ashort[49] = 28;
      ashort[50] = 22;
      ashort[51] = 13;
      ashort[52] = 56;
      ashort[53] = 114;
      ashort[54] = 47;
      ashort[55] = 137;
      ashort[56] = 193;
      ashort[57] = 249;
      ashort[58] = 128;
      ashort[59] = 196;
      ashort[60] = 109;
      ashort[61] = 174;
      ashort[62] = 48;
      ashort[63] = 61;
      ashort[64] = 206;
      ashort[65] = 32;
      ashort[66] = 99;
      ashort[67] = 254;
      ashort[68] = 230;
      ashort[69] = 26;
      ashort[70] = 199;
      ashort[71] = 184;
      ashort[72] = 80;
      ashort[73] = 232;
      ashort[74] = 36;
      ashort[75] = 23;
      ashort[76] = 252;
      ashort[77] = 37;
      ashort[78] = 111;
      ashort[79] = 187;
      ashort[80] = 106;
      ashort[81] = 163;
      ashort[82] = 68;
      ashort[83] = 83;
      ashort[84] = 217;
      ashort[85] = 162;
      ashort[86] = 1;
      ashort[87] = 171;
      ashort[88] = 188;
      ashort[89] = 182;
      ashort[90] = 31;
      ashort[91] = 152;
      ashort[92] = 238;
      ashort[93] = 154;
      ashort[94] = 167;
      ashort[95] = 45;
      ashort[96] = 79;
      ashort[97] = 158;
      ashort[98] = 142;
      ashort[99] = 172;
      ashort[100] = 224;
      ashort[101] = 198;
      ashort[102] = 73;
      ashort[103] = 70;
      ashort[104] = 41;
      ashort[105] = 244;
      ashort[106] = 148;
      ashort[107] = 138;
      ashort[108] = 175;
      ashort[109] = 225;
      ashort[110] = 91;
      ashort[111] = 195;
      ashort[112] = 179;
      ashort[113] = 123;
      ashort[114] = 87;
      ashort[115] = 209;
      ashort[116] = 124;
      ashort[117] = 156;
      ashort[118] = 237;
      ashort[119] = 135;
      ashort[120] = 64;
      ashort[121] = 140;
      ashort[122] = 226;
      ashort[123] = 203;
      ashort[124] = 147;
      ashort[125] = 20;
      ashort[126] = 201;
      ashort[127] = 97;
      ashort[128] = 46;
      ashort[129] = 229;
      ashort[130] = 204;
      ashort[131] = 246;
      ashort[132] = 94;
      ashort[133] = 168;
      ashort[134] = 92;
      ashort[135] = 214;
      ashort[136] = 117;
      ashort[137] = 141;
      ashort[138] = 98;
      ashort[139] = 149;
      ashort[140] = 88;
      ashort[141] = 105;
      ashort[142] = 118;
      ashort[143] = 161;
      ashort[144] = 74;
      ashort[145] = 181;
      ashort[146] = 85;
      ashort[147] = 9;
      ashort[148] = 120;
      ashort[149] = 51;
      ashort[150] = 130;
      ashort[151] = 215;
      ashort[152] = 221;
      ashort[153] = 121;
      ashort[154] = 245;
      ashort[155] = 27;
      ashort[156] = 11;
      ashort[157] = 222;
      ashort[158] = 38;
      ashort[159] = 33;
      ashort[160] = 40;
      ashort[161] = 116;
      ashort[162] = 4;
      ashort[163] = 151;
      ashort[164] = 86;
      ashort[165] = 223;
      ashort[166] = 60;
      ashort[167] = 240;
      ashort[168] = 55;
      ashort[169] = 57;
      ashort[170] = 220;
      ashort[171] = 255;
      ashort[172] = 6;
      ashort[173] = 164;
      ashort[174] = 234;
      ashort[175] = 66;
      ashort[176] = 8;
      ashort[177] = 218;
      ashort[178] = 180;
      ashort[179] = 113;
      ashort[180] = 176;
      ashort[181] = 207;
      ashort[182] = 18;
      ashort[183] = 122;
      ashort[184] = 78;
      ashort[185] = 250;
      ashort[186] = 108;
      ashort[187] = 29;
      ashort[188] = 132;
      ashort[189] = 0;
      ashort[190] = 200;
      ashort[191] = 127;
      ashort[192] = 145;
      ashort[193] = 69;
      ashort[194] = 170;
      ashort[195] = 43;
      ashort[196] = 194;
      ashort[197] = 177;
      ashort[198] = 143;
      ashort[199] = 213;
      ashort[200] = 186;
      ashort[201] = 242;
      ashort[202] = 173;
      ashort[203] = 25;
      ashort[204] = 178;
      ashort[205] = 103;
      ashort[206] = 54;
      ashort[207] = 247;
      ashort[208] = 15;
      ashort[209] = 10;
      ashort[210] = 146;
      ashort[211] = 125;
      ashort[212] = 227;
      ashort[213] = 157;
      ashort[214] = 233;
      ashort[215] = 144;
      ashort[216] = 62;
      ashort[217] = 35;
      ashort[218] = 39;
      ashort[219] = 102;
      ashort[220] = 19;
      ashort[221] = 236;
      ashort[222] = 129;
      ashort[223] = 21;
      ashort[224] = 189;
      ashort[225] = 34;
      ashort[226] = 191;
      ashort[227] = 159;
      ashort[228] = 126;
      ashort[229] = 169;
      ashort[230] = 81;
      ashort[231] = 75;
      ashort[232] = 76;
      ashort[233] = 251;
      ashort[234] = 2;
      ashort[235] = 211;
      ashort[236] = 112;
      ashort[237] = 134;
      ashort[238] = 49;
      ashort[239] = 231;
      ashort[240] = 59;
      ashort[241] = 5;
      ashort[242] = 3;
      ashort[243] = 84;
      ashort[244] = 96;
      ashort[245] = 72;
      ashort[246] = 101;
      ashort[247] = 24;
      ashort[248] = 210;
      ashort[249] = 205;
      ashort[250] = 95;
      ashort[251] = 50;
      ashort[252] = 136;
      ashort[253] = 14;
      ashort[254] = 53;
      ashort[255] = 253;
      spr_u2020_ = ashort;
   }

   public sprnng spr_u322B__u20E1__u2013_/* $VF was: spr㈫⃡– */(sprddm sprddm, PrivateKey privatekey) {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return this.spr_u2026_.spr_u322B__u20E1__u2013_/* $VF was: spr㈫⃡– */(sprddm, privatekey);
   }

   public Cipher spr_u2553__u246B_/* $VF was: spr╓⑫ */(Key key, sprddm sprddm) throws sprlyl {
      return (Cipher)spr_u251D__u246B_/* $VF was: spr┝⑫ */(new sprdql(this, sprddm, key));
   }

   public sprddm spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem sprlem, AlgorithmParameters algorithmparameters) throws sprlyl {
      sprco sprco;
      if (algorithmparameters != null) {
         sprco = sproul.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
      } else {
         sprco = sprpen.spr_u2031_;
      }

      return new sprddm(sprlem, sprco);
   }

   public sprdul(sprmz sprmz) {
      this.spr_u2026_ = sprmz;
   }

   public SecretKeyFactory spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
      return this.spr_u2026_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(s);
   }

   public static Object spr_u251D__u246B_/* $VF was: spr┝⑫ */(sprzz sprzz) throws sprlyl {
      try {
         return sprzz.spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprlyl(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0019p_jXx\u0011p\u001c>\u0019r\u001fq\nw\fv\u00150"), nosuchalgorithmexception);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprlyl(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003(\u0011m\u0001#\u001e,\u0004$\fm\u0001#H \r>\u001b,\u000f(F"), invalidkeyexception);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprlyl(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u007f\u00169\f>\u001ew\u0016zXn\nq\u000ew\u001c{\n0"), nosuchproviderexception);
      } catch (NoSuchPaddingException nosuchpaddingexception) {
         throw new sprlyl(
            sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a(\u00198\u0001?\r)H=\t)\f$\u0006*H#\u00079H>\u001d=\u0018\"\u001a9\r)F"), nosuchpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprlyl(
            spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0014y\u0017l\u0011j\u0010sXn\u0019l\u0019s\u001dj\u001dl\u000b>\u0011p\u000e\u007f\u0014w\u001c0"),
            invalidalgorithmparameterexception
         );
      } catch (InvalidParameterSpecException invalidparameterspecexception) {
         throw new sprlyl(
            sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\f+m\t!\u000f\"\u001a$\u001c%\u0005m\u0018,\u001a,\u0005(\u001c(\u001am\u001b=\r.H$\u0006;\t!\u0001)F"),
            invalidparameterspecexception
         );
      }
   }

   public KeyAgreement spr_u2554__u2327_/* $VF was: spr╔⌧ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0019p\u0016q\f>\u001bl\u001d\u007f\f{Xu\u001dgX\u007f\u001fl\u001d{\u0015{\u0016jB>"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u2545__u246B_/* $VF was: spr╅⑫ */(sprlem sprlem) throws NoSuchAlgorithmException, NoSuchProviderException {
      String s;
      if ((s = (String)spr_u201D_.get(sprlem)) != null) {
         try {
            return this.spr_u2026_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u2026_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public Cipher spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u203C_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t#\u0006\"\u001cm\u000b?\r,\u001c(H.\u0001=\u0000(\u001awH"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem sprlem, SecretKey secretkey, SecureRandom securerandom) throws sprlyl {
      try {
         AlgorithmParameterGenerator algorithmparametergenerator = this.spr_u2502__u246B_/* $VF was: spr│⑫ */(sprlem);
         AlgorithmParameterGenerator algorithmparametergenerator1;
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u201D_)) {
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            byte[] abyte = abyte1;
            securerandom.nextBytes(abyte);

            try {
               algorithmparametergenerator.init(new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte), securerandom);
            } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
               throw new sprlyl(
                  new StringBuilder()
                     .insert(0, spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0019l\u0019s\u001dj\u001dl\u000b>\u001f{\u0016{\n\u007f\fw\u0017pX{\nl\u0017lB>"))
                     .append(invalidalgorithmparameterexception)
                     .toString(),
                  invalidalgorithmparameterexception
               );
            }

            algorithmparametergenerator1 = algorithmparametergenerator;
         } else {
            algorithmparametergenerator1 = algorithmparametergenerator;
         }

         return algorithmparametergenerator1.generateParameters();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         return null;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(
                  0,
                  sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "(\u0010.\r=\u001c$\u0007#H.\u001a(\t9\u0001#\u000fm\t!\u000f\"\u001a$\u001c%\u0005m\u0018,\u001a,\u0005(\u001c(\u001am\u000f(\u0006(\u001a,\u001c\"\u001awH"
                  )
               )
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprjlg spr_u2592__u2013_/* $VF was: spr▒– */(sprddm sprddm, SecretKey secretkey) {
      return this.spr_u2026_.spr_u2592__u2013_/* $VF was: spr▒– */(sprddm, secretkey);
   }

   public sprajg spr_u2551__u2013_/* $VF was: spr║– */(sprddm sprddm, PrivateKey privatekey) {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return this.spr_u2026_.spr_u2551__u2013_/* $VF was: spr║– */(sprddm, privatekey);
   }

   public byte[] spr_u2547__u246B_/* $VF was: spr╇⑫ */(int i, char[] achar, sprddm sprddm, int j) throws sprlyl {
      spryrm spryrm = com.spire.presentation.packages.spryrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());

      try {
         return (i == 0
               ? this.spr_u2026_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\\3Z>,\u000fw\fv@\\1J"))
               : this.spr_u2026_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */((String)spr_u2019_.get(spryrm.spr_u2243__u2022_/* $VF was: spr≃• */())))
            .generateSecret(new PBEKeySpec(achar, spryrm.spr_u2501__u2031_/* $VF was: spr━‱ */(), spryrm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue(), j))
            .getEncoded();
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(
                  0,
                  sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "=#\t/\u0004(H9\u0007m\u000b,\u0004.\u001d!\t9\rm\f(\u001a$\u001e(\fm\u0003(\u0011m\u000e?\u0007 H=\t>\u001b:\u0007?\fwH"
                  )
               )
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprtlg spr_u233B__u00AC_/* $VF was: spr⌻¬ */(sprddm sprddm, PrivateKey privatekey, byte[] abyte, byte[] abyte1) {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return this.spr_u2026_.spr_u233B__u00AC_/* $VF was: spr⌻¬ */(sprddm, privatekey, abyte, abyte1);
   }

   public Key spr_u2583__u244A_/* $VF was: spr▃⑊ */(sprlem sprlem, sprnfg sprnfg) {
      if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof Key) {
         return (Key)sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */();
      } else if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof byte[]) {
         return new SecretKeySpec((byte[])sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */(), this.spr_u2541__u246B_/* $VF was: spr╁⑫ */(sprlem));
      } else {
         throw new IllegalArgumentException(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rp\u0013p\u0017i\u0016>\u001f{\u0016{\nw\u001b>\u0013{\u0001>\fg\b{"));
      }
   }

   public AlgorithmParameterGenerator spr_u2502__u246B_/* $VF was: spr│⑫ */(sprlem sprlem) throws GeneralSecurityException {
      String s;
      if ((s = (String)spr_u201D_.get(sprlem)) != null) {
         try {
            return this.spr_u2026_.spr_u2122_/* $VF was: spr™ */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u2026_.spr_u2122_/* $VF was: spr™ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public String spr_u2541__u246B_/* $VF was: spr╁⑫ */(sprlem sprlem) {
      String s;
      return (s = (String)spr_u201D_.get(sprlem)) == null ? sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */() : s;
   }

   public KeyPairGenerator spr_u2579__u2327_/* $VF was: spr╹⌧ */(sprlem sprlem) throws sprlyl {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprlem)) != null) {
            try {
               return this.spr_u2026_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t#\u0006\"\u001cm\u000b?\r,\u001c(H&\r4H=\t$\u001am\u000f(\u0006(\u001a,\u001c\"\u001awH"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Key spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg sprnfg) {
      if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof Key) {
         return (Key)sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */();
      } else if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof byte[]) {
         return new SecretKeySpec((byte[])sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */(), spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[6]"));
      } else {
         throw new IllegalArgumentException(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0006&\u0006\"\u001f#H*\r#\r?\u0001.H&\r4H9\u0011=\r"));
      }
   }
}
