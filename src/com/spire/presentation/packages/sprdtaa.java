package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcaia;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spriaia;
import com.spire.presentation.packages.sprjnn;
import com.spire.presentation.packages.sprksha;
import com.spire.presentation.packages.sproqha;
import com.spire.presentation.packages.sprouba;
import com.spire.presentation.packages.sprowha;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprpkja;
import com.spire.presentation.packages.sprpmia;
import com.spire.presentation.packages.sprqwq;
import com.spire.presentation.packages.sprsuga;
import com.spire.presentation.packages.sprtzja;
import com.spire.presentation.packages.sprwaia;
import com.spire.presentation.packages.spryhda;
import com.spire.presentation.packages.sprywq;
import com.spire.presentation.packages.sprzea;
import java.io.InvalidObjectException;

public class sprdtaa {
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprpdja spr_u232B__u25A5_/* $VF was: spr⌫▥ */(sprpdja sprpdja) throws Exception {
      spryhda a = this.spr_u253A__u25A5_/* $VF was: spr┺▥ */(this.spr_u203C_);
      byte[] abyte9 = new byte[this.spr_u2018_.length + 8];
      boolean flag = true;
      byte[] abyte = abyte9;
      System.arraycopy(this.spr_u2018_, 0, abyte, 0, this.spr_u2018_.length);
      abyte9 = new byte[8];
      flag = true;
      abyte9[0] = 20;
      abyte9[1] = 110;
      abyte9[2] = 11;
      abyte9[3] = -25;
      abyte9[4] = -85;
      abyte9[5] = -84;
      abyte9[6] = -48;
      abyte9[7] = -42;
      System.arraycopy(abyte9, 0, abyte, this.spr_u2018_.length, 8);
      byte[] abyte1 = a.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
      byte[] abyte10 = new byte[this.spr_u2020_];
      boolean flag1 = true;
      abyte = abyte10;
      System.arraycopy(abyte1, 0, abyte, 0, this.spr_u2020_);
      abyte9 = new byte[this.spr_u2020_];
      flag = true;
      byte[] abyte2 = abyte9;
      sprksha ax = new sprksha();
      ax.spr_u2512__u215E_/* $VF was: spr┒⅞ */(128);
      ax.spr_u2339__u215F_/* $VF was: spr⌹⅟ */(this.spr_u2020_ * 8);
      ax.spr_u2243__u2517_/* $VF was: spr≃┗ */(1);
      ax.spr_u2242__u2592_/* $VF was: spr≂▒ */(3);
      ax.spr_u21A1__u215F_/* $VF was: spr↡⅟ */(this.spr_u2031_);
      ax.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      sprzea sprzea = ax.spr_u2500__u215E_/* $VF was: spr─⅞ */();
      sprpdja sprpdjax = new sprpdja(this.spr_u00B6_);
      sprpmia axx;
      (axx = new sprpmia(sprpdjax, sprzea, 0)).spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, this.spr_u2020_);
      axx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      long i = sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */();
      long j = 0L;
      sprpdja sprpdjax__local54_15 = new sprpdja((int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
      byte[] abyte7 = new byte[4096];
      boolean flag2 = true;
      byte[] abyte3 = abyte7;
      byte[] abyte8 = new byte[4096];
      flag2 = true;
      byte[] axxx = abyte8;
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(8L);
      abyte10 = new byte[20];
      flag1 = true;
      abyte = abyte10;
      abyte10 = new byte[16];
      flag1 = true;
      byte[] axxxx = abyte10;

      try {
         while (j < i - 8L) {
            System.arraycopy(this.spr_u2026_, 0, abyte, 0, 16);
            abyte9 = new byte[4];
            flag = true;
            byte[] abyte6 = abyte9;
            int axxxxx;
            int l = (axxxxx = (int)j / 4096) % 256;
            int i1 = axxxxx / 256;
            int j1 = 0;
            int k1 = 0;
            if (i1 > 255) {
               i1 = axxxxx / 256 % 256;
               if ((j1 = axxxxx / 256 / 256) > 255) {
                  k1 = axxxxx / 256 / 256 / 256;
                  j1 = axxxxx / 256 / 256 % 256;
               }
            }

            abyte6[0] = (byte)l;
            abyte6[1] = (byte)i1;
            abyte6[2] = (byte)j1;
            abyte6[3] = (byte)k1;
            System.arraycopy(abyte6, 0, abyte, 16, 4);
            System.arraycopy(a.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte), 0, axxxx, 0, 16);
            ax.spr_u21A1__u215F_/* $VF was: spr↡⅟ */(axxxx);
            ax.spr_u2501__u2022_/* $VF was: spr━• */(abyte2);
            sprzea = ax.spr_u2500__u215E_/* $VF was: spr─⅞ */();
            int l1 = sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte3, 0, 4096);
            sprpdjax__local54_15 = new sprpdja(abyte3);
            (axx = new sprpmia(sprpdjax__local54_15, sprzea, 0)).spr_u2586__u00AC_/* $VF was: spr▆¬ */(axxx, 0, l1);
            sprpdjax__local54_15.spr_u215F__u00A9_/* $VF was: spr⅟© */(axxx, 0, l1);
            axx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            j += l1;
         }
      } catch (Exception exception) {
         throw new InvalidObjectException(
            new StringBuilder().insert(0, sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1\u00110\r1Z9\u00133\u001f\u007f\u001c0\b2\u001b+[")).append(exception).toString()
         );
      }

      sprpdjax__local54_15.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdjax__local54_15;
   }

   public boolean spr_u224C__u25A5_/* $VF was: spr≌▥ */() throws Exception {
      byte[] a = this.spr_u06E9__u25A4_/* $VF was: spr۩▤ */(this.spr_u2018_, this.spr_u2031_, this.spr_u201D_);
      byte[] abyte1 = this.spr_u251E__u25A5_/* $VF was: spr┞▥ */(this.spr_u2018_, this.spr_u2031_, a);
      int i = 1;

      int ax;
      for (int k = ax = 0; k < abyte1.length; k = ++ax) {
         if (abyte1[ax] != this.spr_u201C_[ax]) {
            boolean flag = false;
            return false;
         }
      }

      return i != 0;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 5;
      int k1 = 4 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 1;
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

   public sprdtaa(byte[] abyte, byte[] abyte1) throws Exception {
      byte[] abyte10 = new byte[20];
      boolean flag6 = true;
      this.spr_u2018_ = abyte10;
      byte[] abyte9 = new byte[16];
      boolean flag4 = true;
      abyte9[0] = -13;
      abyte9[1] = 37;
      abyte9[2] = 115;
      abyte9[3] = -73;
      abyte9[4] = -5;
      abyte9[5] = -80;
      abyte9[6] = 94;
      abyte9[7] = 112;
      abyte9[8] = -52;
      abyte9[9] = 43;
      abyte9[10] = -38;
      abyte9[11] = 72;
      abyte9[12] = -22;
      abyte9[13] = -74;
      abyte9[14] = 124;
      abyte9[15] = -98;
      this.spr_u2026_ = abyte9;
      byte[] abyte8 = new byte[16];
      boolean flag3 = true;
      abyte8[0] = -122;
      abyte8[1] = -39;
      abyte8[2] = -127;
      abyte8[3] = 105;
      abyte8[4] = -11;
      abyte8[5] = -77;
      abyte8[6] = -126;
      abyte8[7] = 51;
      abyte8[8] = 86;
      abyte8[9] = -80;
      abyte8[10] = 21;
      abyte8[11] = -69;
      abyte8[12] = 51;
      abyte8[13] = -7;
      abyte8[14] = -33;
      abyte8[15] = -53;
      this.spr_u2031_ = abyte8;
      byte[] abyte7 = new byte[16];
      boolean flag2 = true;
      abyte7[0] = 26;
      abyte7[1] = -109;
      abyte7[2] = 86;
      abyte7[3] = 19;
      abyte7[4] = 26;
      abyte7[5] = 94;
      abyte7[6] = -86;
      abyte7[7] = -48;
      abyte7[8] = -38;
      abyte7[9] = 36;
      abyte7[10] = -71;
      abyte7[11] = -78;
      abyte7[12] = 23;
      abyte7[13] = -81;
      abyte7[14] = -73;
      abyte7[15] = -51;
      this.spr_u201D_ = abyte7;
      byte[] abyte6 = new byte[32];
      boolean flag1 = true;
      abyte6[0] = -50;
      abyte6[1] = -111;
      abyte6[2] = 10;
      abyte6[3] = 82;
      abyte6[4] = 17;
      abyte6[5] = -44;
      abyte6[6] = -1;
      abyte6[7] = 18;
      abyte6[8] = 74;
      abyte6[9] = -12;
      abyte6[10] = 35;
      abyte6[11] = 45;
      abyte6[12] = -37;
      abyte6[13] = 29;
      abyte6[14] = -58;
      abyte6[15] = -5;
      abyte6[16] = -72;
      abyte6[17] = -122;
      abyte6[18] = 111;
      abyte6[19] = -93;
      abyte6[20] = -88;
      abyte6[21] = -65;
      abyte6[22] = 39;
      abyte6[23] = 29;
      abyte6[24] = -55;
      abyte6[25] = -26;
      abyte6[26] = 33;
      abyte6[27] = -45;
      abyte6[28] = 120;
      abyte6[29] = -50;
      abyte6[30] = 24;
      abyte6[31] = -15;
      this.spr_u201C_ = abyte6;
      byte[] abyte5 = new byte[16];
      boolean flag = true;
      abyte5[0] = -57;
      abyte5[1] = -104;
      abyte5[2] = -55;
      abyte5[3] = -34;
      abyte5[4] = -51;
      abyte5[5] = -97;
      abyte5[6] = -53;
      abyte5[7] = -72;
      abyte5[8] = 39;
      abyte5[9] = 88;
      abyte5[10] = 114;
      abyte5[11] = 127;
      abyte5[12] = -18;
      abyte5[13] = -8;
      abyte5[14] = -26;
      abyte5[15] = -25;
      this.spr_u00B6_ = abyte5;
      sprywq sprywq = new sprywq();
      sprpdja a = new sprpdja(abyte);
      a.spr_u25CF__u2501_/* $VF was: spr●━ */(8L);
      sprywq.spr_u25D1__u251F_/* $VF was: spr◑┟ */(a);
      sprqwq ax;
      sprsuga axx = (sprsuga)(ax = sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */())
         .spr_u2243__u253B_/* $VF was: spr≃┻ */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("`yrXjhj"))
         .spr_u2042_/* $VF was: spr⁂ */()
         .spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t>\u0016+,>\u0016*\u001f"));
      this.spr_u2026_ = sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(axx.spr_u2540_/* $VF was: spr╀ */());
      sprqwq axxx;
      sprsuga axxxx = (sprsuga)(axxx = ax.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("`yrYe\u007fye{hdnx"))
            .spr_u2243__u253B_/* $VF was: spr≃┻ */(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001f&?1\u0019-\u0003/\u000e0\b"))
            .spr_u2243__u253B_/* $VF was: spr≃┻ */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("l1ye\u007fye{hnx@yr")))
         .spr_u2042_/* $VF was: spr⁂ */()
         .spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t>\u0016+,>\u0016*\u001f"));
      this.spr_u2031_ = sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(axxxx.spr_u2540_/* $VF was: spr╀ */());
      sprsuga axxxxx = (sprsuga)axxx.spr_u2042_/* $VF was: spr⁂ */()
         .spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ye\u007fye{hnx]yyumunnC}xtBr{i\u007f"));
      this.spr_u201D_ = sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(axxxxx.spr_u2540_/* $VF was: spr╀ */());
      sprsuga axxxxxx = (sprsuga)axxx.spr_u2042_/* $VF was: spr⁂ */()
         .spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0014<\b&\n+\u001f;,:\b6\u001c6\u001f-2>\t7,>\u0016*\u001f"));
      this.spr_u201C_ = sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(axxxxxx.spr_u2540_/* $VF was: spr╀ */());
      sprsuga axxxxxxx = (sprsuga)axxx.spr_u2042_/* $VF was: spr⁂ */().spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("nrhnrl\u007fyoWne]}gin"));
      this.spr_u00B6_ = sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(axxxxxxx.spr_u2540_/* $VF was: spr╀ */());
      sprsuga axxxxxxxx = (sprsuga)axxx.spr_u2042_/* $VF was: spr⁂ */()
         .spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012>\t7;3\u001d0\b6\u000e7\u0017"));
      this.spr_u203C_ = axxxxxxxx.spr_u2540_/* $VF was: spr╀ */();
      sprsuga sprsugaxxxxxx = (sprsuga)axxx.spr_u2042_/* $VF was: spr⁂ */().spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("`yr^bhx"));
      this.spr_u2020_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(sprsugaxxxxxx.spr_u2540_/* $VF was: spr╀ */()) / 8;
      spryhda axxxxxxxxx = this.spr_u253A__u25A5_/* $VF was: spr┺▥ */(this.spr_u203C_);
      byte[] abyte4 = new byte[this.spr_u2031_.length + abyte1.length];
      boolean flag5 = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(this.spr_u2031_, 0, abyte2, 0, this.spr_u2031_.length);
      System.arraycopy(abyte1, 0, abyte2, this.spr_u2031_.length, abyte1.length);
      this.spr_u2018_ = axxxxxxxxx.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
      abyte4 = new byte[this.spr_u2018_.length + 4];
      flag5 = true;
      byte[] abyte3 = abyte4;

      int axxxxxxxxxx;
      for (int j = axxxxxxxxxx = 0; j < 100000; j = axxxxxxxxxx) {
         System.arraycopy(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(axxxxxxxxxx), 0, abyte3, 0, 4);
         System.arraycopy(this.spr_u2018_, 0, abyte3, 4, this.spr_u2018_.length);
         axxxxxxxxxx++;
         this.spr_u2018_ = axxxxxxxxx.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte3);
      }
   }

   private /* synthetic */ spryhda spr_u253A__u25A5_(String hashAlgorithm) {
        if (hashAlgorithm == null) {
            return new spriaia();
        }
        String a = hashAlgorithm.toUpperCase();
        if ("MD5".equals(a)) {
            return new sprwaia();
        }
        if ("SHA1".equals(a)) {
            return new spriaia();
        }
        if ("SHA256".equals(a)) {
            return new sprowha();
        }
        if ("SHA384".equals(a)) {
            return new sproqha();
        }
        if ("SHA512".equals(a)) {
            return new sprcaia();
        }
        return new spriaia();
    }

   private byte[] spr_u251E__u25A5_(byte[] arg0, byte[] arg1, byte[] arg2) throws java.lang.Exception {
      byte[] recoveredValue0 = new byte[8];
      recoveredValue0[0] = (byte)-41;
      recoveredValue0[1] = (byte)-86;
      recoveredValue0[2] = (byte)15;
      recoveredValue0[3] = (byte)109;
      recoveredValue0[4] = (byte)48;
      recoveredValue0[5] = (byte)97;
      recoveredValue0[6] = (byte)52;
      recoveredValue0[7] = (byte)78;
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = this.spr_u203C_;
      com.spire.presentation.packages.spryhda recoveredValue3 = this.spr_u253A__u25A5_((java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.spryhda recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = recoveredValue1.length;
      int recoveredValue7 = (recoveredValue5 + recoveredValue6);
      byte[] recoveredValue8 = new byte[recoveredValue7];
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue9), (int)(0), (int)(recoveredValue10));
      int recoveredValue11 = arg0.length;
      int recoveredValue12 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue9), (int)(recoveredValue11), (int)(recoveredValue12));
      int recoveredValue13 = this.spr_u2020_;
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.spryhda)(recoveredValue4)).spr_u2518__u215C_((byte[])(recoveredValue9));
      int recoveredValue17 = this.spr_u2020_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue17));
      byte[] recoveredValue18 = this.spr_u201C_;
      int recoveredValue19 = recoveredValue18.length;
      byte[] recoveredValue20 = new byte[recoveredValue19];
      byte[] recoveredValue21 = recoveredValue20;
      byte[] recoveredValue22 = this.spr_u201C_;
      int recoveredValue23 = recoveredValue22.length;
      byte[] recoveredValue24 = new byte[recoveredValue23];
      byte[] recoveredValue25 = recoveredValue24;
      int recoveredValue26 = arg2.length;
      java.lang.System.arraycopy((java.lang.Object)(arg2), (int)(0), (java.lang.Object)(recoveredValue21), (int)(0), (int)(recoveredValue26));
      com.spire.presentation.packages.sprksha recoveredValue28 = new com.spire.presentation.packages.sprksha();
      com.spire.presentation.packages.sprksha recoveredValue29 = recoveredValue28;
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2512__u215E_((int)(128));
      int recoveredValue30 = this.spr_u2020_;
      int recoveredValue31 = (recoveredValue30 * 8);
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2339__u215F_((int)(recoveredValue31));
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2243__u2517_((int)(1));
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2242__u2592_((int)(3));
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u21A1__u215F_((byte[])(arg1));
      ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2501__u2022_((byte[])(recoveredValue15));
      com.spire.presentation.packages.sprzea recoveredValue32 = ((com.spire.presentation.packages.sprksha)(recoveredValue29)).spr_u2156__u250B_();
      com.spire.presentation.packages.sprzea recoveredValue33 = recoveredValue32;
      com.spire.presentation.packages.sprpdja recoveredValue35 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue25));
      com.spire.presentation.packages.sprpdja recoveredValue36 = recoveredValue35;
      com.spire.presentation.packages.sprpmia recoveredValue38 = new com.spire.presentation.packages.sprpmia((com.spire.presentation.packages.spreen)(recoveredValue36), (com.spire.presentation.packages.sprzea)(recoveredValue33), (int)(1));
      com.spire.presentation.packages.sprpmia recoveredValue39 = recoveredValue38;
      int recoveredValue40 = recoveredValue21.length;
      ((com.spire.presentation.packages.sprpmia)(recoveredValue38)).spr_u215F__u00A9_((byte[])(recoveredValue21), (int)(0), (int)(recoveredValue40));
      ((com.spire.presentation.packages.sprpmia)(recoveredValue39)).spr_u222C__uFEFF__u2014_();
      return (byte[])(recoveredValue25);
   }

   private byte[] spr_u06E9__u25A4_(byte[] arg0, byte[] arg1, byte[] arg2) throws java.lang.Exception {
      byte[] recoveredValue0 = new byte[8];
      recoveredValue0[0] = (byte)-2;
      recoveredValue0[1] = (byte)-89;
      recoveredValue0[2] = (byte)-46;
      recoveredValue0[3] = (byte)118;
      recoveredValue0[4] = (byte)59;
      recoveredValue0[5] = (byte)75;
      recoveredValue0[6] = (byte)-98;
      recoveredValue0[7] = (byte)121;
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = this.spr_u203C_;
      com.spire.presentation.packages.spryhda recoveredValue3 = this.spr_u253A__u25A5_((java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.spryhda recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = recoveredValue1.length;
      int recoveredValue7 = (recoveredValue5 + recoveredValue6);
      byte[] recoveredValue8 = new byte[recoveredValue7];
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue9), (int)(0), (int)(recoveredValue10));
      int recoveredValue11 = arg0.length;
      int recoveredValue12 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue9), (int)(recoveredValue11), (int)(recoveredValue12));
      int recoveredValue13 = this.spr_u2020_;
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.spryhda)(recoveredValue4)).spr_u2518__u215C_((byte[])(recoveredValue9));
      int recoveredValue17 = this.spr_u2020_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue17));
      int recoveredValue18 = arg2.length;
      byte[] recoveredValue19 = new byte[recoveredValue18];
      byte[] recoveredValue20 = recoveredValue19;
      com.spire.presentation.packages.sprksha recoveredValue22 = new com.spire.presentation.packages.sprksha();
      com.spire.presentation.packages.sprksha recoveredValue23 = recoveredValue22;
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2512__u215E_((int)(128));
      int recoveredValue24 = this.spr_u2020_;
      int recoveredValue25 = (recoveredValue24 * 8);
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2339__u215F_((int)(recoveredValue25));
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2243__u2517_((int)(1));
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2242__u2592_((int)(3));
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u21A1__u215F_((byte[])(arg1));
      ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2501__u2022_((byte[])(recoveredValue15));
      com.spire.presentation.packages.sprzea recoveredValue26 = ((com.spire.presentation.packages.sprksha)(recoveredValue23)).spr_u2500__u215E_();
      com.spire.presentation.packages.sprzea recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprpdja recoveredValue29 = new com.spire.presentation.packages.sprpdja((byte[])(arg2));
      com.spire.presentation.packages.sprpdja recoveredValue30 = recoveredValue29;
      com.spire.presentation.packages.sprpmia recoveredValue32 = new com.spire.presentation.packages.sprpmia((com.spire.presentation.packages.spreen)(recoveredValue30), (com.spire.presentation.packages.sprzea)(recoveredValue27), (int)(0));
      com.spire.presentation.packages.sprpmia recoveredValue33 = recoveredValue32;
      int recoveredValue34 = arg2.length;
      int recoveredValue35 = ((com.spire.presentation.packages.sprpmia)(recoveredValue32)).spr_u2586__u00AC_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue34));
      ((com.spire.presentation.packages.sprpmia)(recoveredValue33)).spr_u222C__uFEFF__u2014_();
      byte[] recoveredValue36 = ((com.spire.presentation.packages.spryhda)(recoveredValue4)).spr_u2518__u215C_((byte[])(recoveredValue20));
      return (byte[])(recoveredValue36);
   }
}
