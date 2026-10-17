package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgui;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprraja;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprspga;
import com.spire.presentation.packages.sprtco;
import com.spire.presentation.packages.sprtzda;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvda;
@sprrsa
public class sprivda {
   public static sprivda spr_u2022_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("A5J"));
   private long spr_u00AE_;
   public static sprivda spr_u00A9_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011<\u0017 \u0010 \u0010 \u0011"));
   private long spr_u2019_;
   public static sprivda spr_u00B6_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("I:N!I:N!I:N!I:N"));
   private int spr_u201C_;
   public static sprivda spr_u2018_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001a"));
   private int[] spr_u2020_;
   private int spr_u2026_;
   public static sprivda spr_u203C_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001a"));
   public static sprivda spr_u201D_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("I:N!I:N!I:N!I:N"));
   public static sprivda spr_u2031_ = new sprivda(0L);

   public static int spr_u2155__u215F_/* $VF was: spr⅕⅟ */(int i) {
      return spr_u2545__u215F_/* $VF was: spr╅⅟ */(i);
   }

   @Deprecated
   public void spr_u257D__u215F_/* $VF was: spr╽⅟ */(long i) {
      if (this.spr_u201C_ != 2) {
         throw new sprcqq(
            sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u0013j[n\u000f{\u001eb\u000b{\u001ek[`\u000bj\tn\u000ff\u0014a[f\b/\u0015`\u000f/\bz\u000b\u007f\u0014}\u000fj\u001f/\u001d`\t/\u000fg\u001e/\u000fv\u000bj[`\u001d/\u0014m\u0011j\u0018{[}\u001ei\u001e}\u001ea\u0018j\u001f"
            )
         );
      }

      this.spr_u2019_ = i;
   }

   public static boolean spr_u2592__u2122_/* $VF was: spr▒™ */(sprivda sprivda) {
      if (sprivda.spr_u201C_ == 2) {
         return (sprivda.spr_u2019_ & 255L) == 127L;
      }

      int i;
      for (int j = i = 0; j < 6; j = ++i) {
         if ((sprivda.spr_u2020_[i] & 65535) != 0) {
            return false;
         }
      }

      return spr_u25CF__u2122_/* $VF was: spr●™ */((short)(sprivda.spr_u2020_[7] & 65535)) == 1;
   }

   public long spr_u00AC__u2122_/* $VF was: spr¬™ */() {
      return this.spr_u2019_;
   }

   public static boolean spr_u2154__u215F_(java.lang.String arg0, com.spire.presentation.packages.sprivda[] arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprgui.spr_u2156__u201C_((java.lang.String)(("gP]T|I`G"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprivda recoveredValue4 = com.spire.presentation.packages.sprivda.spr_u252C__u2122_((java.lang.String)(arg0));
      ((java.lang.Object[])(arg1))[0] = recoveredValue4;
      if (recoveredValue4 != null) {
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprivda recoveredValue5 = com.spire.presentation.packages.sprivda.spr_u2591__u215F_((java.lang.String)(arg0));
         ((java.lang.Object[])(arg1))[0] = recoveredValue5;
         if (!(recoveredValue5 != null)) {
            return ((0 & 1) != 0);
         }
         return ((1 & 1) != 0);
      }
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i & 255L);
      astring[1] = ".";
      astring[2] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 8 & 255L);
      astring[3] = ".";
      astring[4] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 16 & 255L);
      astring[5] = ".";
      astring[6] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 24 & 255L);
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public static long spr_u2579__u2122_/* $VF was: spr╹™ */(long i) {
      return spr_u2580__u215F_/* $VF was: spr▀⅟ */(i);
   }

   @Override
   public String toString() {
      if (this.spr_u201C_ == 2) {
         return spr_u2583__u2515_/* $VF was: spr▃┕ */(this.spr_u2019_);
      }

      int[] aint = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2020_.clone(), int[].class);

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         short short1 = spr_u25CF__u2122_/* $VF was: spr●™ */((short)(aint[i] & 65535));
         i++;
         aint[k] = short1;
      }

      sprwvda sprwvda = new sprwvda(aint);
      sprwvda.spr_u25A9__u2122_/* $VF was: spr▩™ */(this.spr_u253B__u215F_/* $VF was: spr┻⅟ */());
      return sprwvda.toString();
   }

   public sprivda(byte[] abyte, long i) {
      if (abyte == null) {
         throw new sprkyja(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ak\u001f}\u001e|\b"));
      }

      if (abyte.length != 16) {
         throw new sprquha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("AjD|E}S"));
      }

      int[] aint = new int[8];
      boolean flag = true;
      this.spr_u2020_ = aint;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, 16);
      this.spr_u201C_ = 23;
      this.spr_u00AE_ = i;
   }

   public int spr_u25A0__u2122_/* $VF was: spr■™ */() {
      return this.spr_u201C_;
   }

   public long spr_u253B__u215F_/* $VF was: spr┻⅟ */() {
      if (this.spr_u201C_ != 23) {
         throw new sprtzda(10045);
      } else {
         return this.spr_u00AE_;
      }
   }

   @Deprecated
   public long spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      if (this.spr_u201C_ != 2) {
         throw new sprcqq(
            sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u0013j[n\u000f{\u001eb\u000b{\u001ek[`\u000bj\tn\u000ff\u0014a[f\b/\u0015`\u000f/\bz\u000b\u007f\u0014}\u000fj\u001f/\u001d`\t/\u000fg\u001e/\u000fv\u000bj[`\u001d/\u0014m\u0011j\u0018{[}\u001ei\u001e}\u001ea\u0018j\u001f"
            )
         );
      } else {
         return this.spr_u2019_;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_ == 2
         ? (int)this.spr_u2019_
         : spr_u2538__u215F_/* $VF was: spr┸⅟ */(
            ((this.spr_u2020_[0] & 65535) << 16) + (this.spr_u2020_[1] & 65535),
            ((this.spr_u2020_[2] & 65535) << 16) + (this.spr_u2020_[3] & 65535),
            ((this.spr_u2020_[4] & 65535) << 16) + (this.spr_u2020_[5] & 65535),
            ((this.spr_u2020_[6] & 65535) << 16) + (this.spr_u2020_[7] & 65535)
         );
   }

   public sprivda(long i) {
      this.spr_u2019_ = i;
      this.spr_u201C_ = 2;
   }

   public byte[] spr_u00A7__u2122_/* $VF was: spr§™ */() {
      if (this.spr_u201C_ == 23) {
         byte[] abyte1 = new byte[16];
         boolean flag = true;
         byte[] abyte = abyte1;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 16);
         return abyte;
      } else {
         byte[] abyte2 = new byte[4];
         boolean flag1 = true;
         abyte2[0] = (byte)(this.spr_u2019_ & 255L);
         abyte2[1] = (byte)(this.spr_u2019_ >> 8 & 255L);
         abyte2[2] = (byte)(this.spr_u2019_ >> 16 & 255L);
         abyte2[3] = (byte)(this.spr_u2019_ >> 24);
         return abyte2;
      }
   }

   public void spr_u25A9__u2122_/* $VF was: spr▩™ */(long i) {
      if (this.spr_u201C_ != 23) {
         throw new sprtzda(10045);
      }

      if (i >= 0L && i <= 4294967295L) {
         this.spr_u00AE_ = i;
      } else {
         throw new sprawja();
      }
   }

   @Override
   public boolean equals(Object object) {
      sprivda sprivda = object instanceof sprivda ? (sprivda)object : null;
      if (sprivda != null) {
         if (this.spr_u25A0__u2122_/* $VF was: spr■™ */() != sprivda.spr_u25A0__u2122_/* $VF was: spr■™ */()) {
            return false;
         }

         if (this.spr_u25A0__u2122_/* $VF was: spr■™ */() == 2) {
            return this.spr_u2019_ == sprivda.spr_u2019_;
         }

         int[] aint = sprivda.spr_u2020_;

         int i;
         for (int j = i = 0; j < 8; j = ++i) {
            if (this.spr_u2020_[i] != aint[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static sprivda spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      sprivda sprivda = null;
      sprivda[] asprivda1 = new sprivda[1];
      boolean flag1 = true;
      asprivda1[0] = sprivda;
      sprivda[] asprivda = asprivda1;
      boolean flag = spr_u2154__u215F_/* $VF was: spr⅔⅟ */(s, asprivda);
      sprivda = asprivda[0];
      if (flag) {
         return sprivda;
      } else {
         throw new sprrpha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("ON.I`VoLgD.i^\u0000oDjRkS}\u0000yA}\u0000}PkCgFgEj\u000e"));
      }
   }

   public static short spr_u25CF__u2122_/* $VF was: spr●™ */(short i) {
      return spr_u2581__u215F_/* $VF was: spr▁⅟ */((short)i);
   }

   public sprivda(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ak\u001f}\u001e|\b"));
      }

      int i;
      if ((i = abyte.length) != 16) {
         throw new sprquha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("AjD|E}S"));
      }

      if (i == 16) {
         int[] aint = new int[8];
         boolean flag = true;
         this.spr_u2020_ = aint;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, 16);
         this.spr_u201C_ = 23;
         this.spr_u00AE_ = 0L;
      } else {
         this.spr_u2019_ = ((long)(abyte[3] & 0xFF) << 24 & 4294967295L) + ((abyte[2] & 255) << 16) + ((abyte[1] & 255) << 8) + (abyte[0] & 0xFF);
         this.spr_u201C_ = 2;
      }
   }

   public static long spr_u2592__u215F_/* $VF was: spr▒⅟ */(long i) {
      return spr_u2580__u215F_/* $VF was: spr▀⅟ */(i);
   }

   public static int spr_u2109__u215F_/* $VF was: spr℉⅟ */(int i) {
      return spr_u2545__u215F_/* $VF was: spr╅⅟ */(i);
   }

   public sprivda(int[] aint, long i) {
      super();
      int k = 0;
      this.spr_u2020_ = aint;

      for (int j = 0; k < 8; k = j) {
         int[] aint1 = this.spr_u2020_;
         int l = j;
         short short1 = spr_u253D__u215F_/* $VF was: spr┽⅟ */((short)(this.spr_u2020_[j] & 65535));
         j++;
         aint1[l] = short1;
      }

      this.spr_u201C_ = 23;
      this.spr_u00AE_ = i;
   }

   public static short spr_u253D__u215F_/* $VF was: spr┽⅟ */(short i) {
      return spr_u2581__u215F_/* $VF was: spr▁⅟ */((short)i);
   }

   private static sprivda spr_u2591__u215F_(String arg0) {
      Object var1 = null;
      sprwvda[] var10000 = new sprwvda[1];
      boolean var10002 = true;
      var10000[0] = (sprwvda)var1;
      sprwvda[] var2 = var10000;
      boolean var3 = sprwvda.spr_u2578__u2122_(arg0, var2);
      sprwvda var4 = var2[0];
      return var3 ? new sprivda(var4.spr_u233E__u2534_(), var4.spr_u253B__u215F_()) : null;
   }

   private static /* synthetic */ int spr_u2545__u215F_(int arg0) {
        return arg0 >> 24 & 0xFF | arg0 >> 8 & 0xFF00 | arg0 << 8 & 0xFF0000 | arg0 << 24;
    }

   private static /* synthetic */ long spr_u2580__u215F_(long arg0) {
        return arg0 >> 56 & 0xFFL | arg0 >> 40 & 0xFF00L | arg0 >> 24 & 0xFF0000L | arg0 >> 8 & 0xFF000000L | arg0 << 8 & 0xFF00000000L | arg0 << 24 & 0xFF0000000000L | arg0 << 40 & 0xFF000000000000L | arg0 << 56;
    }

   private static /* synthetic */ short spr_u2581__u215F_(short arg0) {
        return (short)(arg0 >> 8 & 0xFF | arg0 << 8 & 0xFF00);
    }

   private static int spr_u2538__u215F_(int arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg1 << 13);
      int recoveredValue1 = (arg1 >> 19);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg0 ^ recoveredValue2);
      int recoveredValue4 = (arg2 << 26);
      int recoveredValue5 = (arg2 >> 6);
      int recoveredValue6 = (recoveredValue4 | recoveredValue5);
      int recoveredValue7 = (recoveredValue3 ^ recoveredValue6);
      int recoveredValue8 = (arg3 << 7);
      int recoveredValue9 = (arg3 >> 25);
      int recoveredValue10 = (recoveredValue8 | recoveredValue9);
      int recoveredValue11 = (recoveredValue7 ^ recoveredValue10);
      return (int)(recoveredValue11);
   }

   private static com.spire.presentation.packages.sprivda spr_u252C__u2122_(java.lang.String arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(32)));
      int recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue7;
      joinrecoveredValue2: {
if (recoveredValue0 == -1) {
         recoveredValue7 = (java.lang.String)(arg0);
         break joinrecoveredValue2;
      } else {
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0), (int)(recoveredValue1));
         java.lang.String recoveredValue5 = recoveredValue4;
         recoveredValue7 = (java.lang.String)(recoveredValue5);
         break joinrecoveredValue2;
      }
      }
      int recoveredValue8 = ((java.lang.String)(recoveredValue7)).length();
      if (recoveredValue8 == 0) {
         return (com.spire.presentation.packages.sprivda)(null);
      } else {
         int recoveredValue9 = ((java.lang.String)(recoveredValue7)).length();
         int recoveredValue10 = (recoveredValue9 - 1);
         char recoveredValue11 = ((java.lang.String)(recoveredValue7)).charAt((int)(recoveredValue10));
         if (!(recoveredValue11 != 46)) {
            return (com.spire.presentation.packages.sprivda)(null);
         }
         char[] recoveredValue12 = new char[1];
         recoveredValue12[0] = (char)(46);
         java.lang.String[] recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue7), (char[])(recoveredValue12));
         java.lang.String[] recoveredValue14 = recoveredValue13;
         int recoveredValue15 = recoveredValue13.length;
         if (!(recoveredValue15 <= 4)) {
            return (com.spire.presentation.packages.sprivda)(null);
         }
         long recoveredValue16 = 0L;
         long recoveredValue17 = 0L;
         int recoveredValue18 = 0;
         long recoveredValue19 = (long)(recoveredValue16);
         long recoveredValue20 = (long)(recoveredValue17);
         int recoveredValue21 = (int)(recoveredValue18);
         int recoveredValue22 = (int)(0);
         looprecoveredValue23: while (true) {
            java.lang.String recoveredValue92;
            java.lang.String recoveredValue93;
            long recoveredValue94;
            java.lang.String recoveredValue95;
            tryExitrecoveredValue24: {
      tryExitrecoveredValue25: {
      tryExitrecoveredValue26: {
      tryExitrecoveredValue27: {
      try {
               int recoveredValue28 = recoveredValue14.length;
               if (recoveredValue22 >= recoveredValue28) {
                  
                  break tryExitrecoveredValue27;
               } else {
                  java.lang.String recoveredValue30 = recoveredValue14[recoveredValue21];
                  java.lang.String recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = ((java.lang.String)(recoveredValue31)).length();
                  if (3 > recoveredValue32) {
                     int recoveredValue33 = ((java.lang.String)(recoveredValue31)).length();
                     if (!(recoveredValue33 != 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     char recoveredValue34 = ((java.lang.String)(recoveredValue31)).charAt((int)(0));
                     if (recoveredValue34 != 48) {
                        recoveredValue93 = (java.lang.String)(recoveredValue31);
                        break tryExitrecoveredValue25;
                     } else {
                        recoveredValue92 = (java.lang.String)(recoveredValue31);
                        break tryExitrecoveredValue24;
                     }
                  } else {
                     int recoveredValue37 = ((java.lang.String)(recoveredValue31)).length();
                     if (recoveredValue37 > 4) {
                        int recoveredValue38 = ((java.lang.String)(recoveredValue31)).length();
                        if (!(recoveredValue38 != 0)) {
                           return (com.spire.presentation.packages.sprivda)(null);
                        }
                        char recoveredValue39 = ((java.lang.String)(recoveredValue31)).charAt((int)(0));
                        if (recoveredValue39 != 48) {
                           recoveredValue93 = (java.lang.String)(recoveredValue31);
                           break tryExitrecoveredValue25;
                        } else {
                           recoveredValue92 = (java.lang.String)(recoveredValue31);
                           break tryExitrecoveredValue24;
                        }
                     } else {
                        char recoveredValue42 = ((java.lang.String)(recoveredValue31)).charAt((int)(0));
                        if (recoveredValue42 != 48) {
                           int recoveredValue43 = ((java.lang.String)(recoveredValue31)).length();
                           if (!(recoveredValue43 != 0)) {
                              return (com.spire.presentation.packages.sprivda)(null);
                           }
                           char recoveredValue44 = ((java.lang.String)(recoveredValue31)).charAt((int)(0));
                           if (recoveredValue44 != 48) {
                              recoveredValue93 = (java.lang.String)(recoveredValue31);
                              break tryExitrecoveredValue25;
                           } else {
                              recoveredValue92 = (java.lang.String)(recoveredValue31);
                              break tryExitrecoveredValue24;
                           }
                        } else {
                           char recoveredValue47 = ((java.lang.String)(recoveredValue31)).charAt((int)(1));
                           if (recoveredValue47 == 120) {
                              int recoveredValue48 = ((java.lang.String)(recoveredValue31)).length();
                              if (recoveredValue48 != 3) {
                                 char recoveredValue49 = ((java.lang.String)(recoveredValue31)).charAt((int)(2));
                                 int recoveredValue50 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue49));
                                 int recoveredValue51 = (recoveredValue50 << 4);
                                 char recoveredValue52 = ((java.lang.String)(recoveredValue31)).charAt((int)(3));
                                 int recoveredValue53 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue52));
                                 int recoveredValue54 = (recoveredValue51 | recoveredValue53);
                                 byte recoveredValue55 = (byte)(recoveredValue54);
                                 int recoveredValue56 = (recoveredValue55 & 255);
                                 long recoveredValue57 = (long)(recoveredValue56);
                                 long recoveredValue58 = recoveredValue57;
                                 recoveredValue94 = (long)(recoveredValue58);
      recoveredValue95 = (java.lang.String)(recoveredValue31);
                                 break tryExitrecoveredValue26;
                              } else {
                                 char recoveredValue60 = ((java.lang.String)(recoveredValue31)).charAt((int)(2));
                                 int recoveredValue61 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue60));
                                 byte recoveredValue62 = (byte)(recoveredValue61);
                                 int recoveredValue63 = (recoveredValue62 & 255);
                                 long recoveredValue64 = (long)(recoveredValue63);
                                 long recoveredValue65 = recoveredValue64;
                                 recoveredValue94 = (long)(recoveredValue65);
      recoveredValue95 = (java.lang.String)(recoveredValue31);
                                 break tryExitrecoveredValue26;
                              }
                           } else {
                              char recoveredValue67 = ((java.lang.String)(recoveredValue31)).charAt((int)(1));
                              if (recoveredValue67 != 88) {
                                 int recoveredValue68 = ((java.lang.String)(recoveredValue31)).length();
                                 if (!(recoveredValue68 != 0)) {
                                    return (com.spire.presentation.packages.sprivda)(null);
                                 }
                                 char recoveredValue69 = ((java.lang.String)(recoveredValue31)).charAt((int)(0));
                                 if (recoveredValue69 != 48) {
                                    recoveredValue93 = (java.lang.String)(recoveredValue31);
                                    break tryExitrecoveredValue25;
                                 } else {
                                    recoveredValue92 = (java.lang.String)(recoveredValue31);
                                    break tryExitrecoveredValue24;
                                 }
                              } else {
                                 int recoveredValue72 = ((java.lang.String)(recoveredValue31)).length();
                                 if (recoveredValue72 != 3) {
                                    char recoveredValue73 = ((java.lang.String)(recoveredValue31)).charAt((int)(2));
                                    int recoveredValue74 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue73));
                                    int recoveredValue75 = (recoveredValue74 << 4);
                                    char recoveredValue76 = ((java.lang.String)(recoveredValue31)).charAt((int)(3));
                                    int recoveredValue77 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue76));
                                    int recoveredValue78 = (recoveredValue75 | recoveredValue77);
                                    byte recoveredValue79 = (byte)(recoveredValue78);
                                    int recoveredValue80 = (recoveredValue79 & 255);
                                    long recoveredValue81 = (long)(recoveredValue80);
                                    long recoveredValue82 = recoveredValue81;
                                    recoveredValue94 = (long)(recoveredValue82);
      recoveredValue95 = (java.lang.String)(recoveredValue31);
                                    break tryExitrecoveredValue26;
                                 } else {
                                    char recoveredValue84 = ((java.lang.String)(recoveredValue31)).charAt((int)(2));
                                    int recoveredValue85 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue84));
                                    byte recoveredValue86 = (byte)(recoveredValue85);
                                    int recoveredValue87 = (recoveredValue86 & 255);
                                    long recoveredValue88 = (long)(recoveredValue87);
                                    long recoveredValue89 = recoveredValue88;
                                    recoveredValue94 = (long)(recoveredValue89);
      recoveredValue95 = (java.lang.String)(recoveredValue31);
                                    break tryExitrecoveredValue26;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } catch (com.spire.presentation.packages.sprcqq recoveredValue91) {
               return (com.spire.presentation.packages.sprivda)(null);
            }
            }
            try {
               com.spire.presentation.packages.sprivda recoveredValue97 = new com.spire.presentation.packages.sprivda((long)(recoveredValue19));
               return (com.spire.presentation.packages.sprivda)(recoveredValue97);
            } catch (com.spire.presentation.packages.sprcqq recoveredValue98) {
               return (com.spire.presentation.packages.sprivda)(null);
            }
      
            }
            long recoveredValue176;
            long recoveredValue177;
            int recoveredValue178;
            int recoveredValue179;
            tryExitrecoveredValue99: {
      try {
               int recoveredValue100 = recoveredValue14.length;
               int recoveredValue101 = (recoveredValue100 - 1);
               if (recoveredValue21 != recoveredValue101) {
                  int recoveredValue102 = (recoveredValue94 > 256L ? 1 : recoveredValue94 == 256L ? 0 : -1);
                  if (!(recoveredValue102 < 0)) {
                     return (com.spire.presentation.packages.sprivda)(null);
                  }
                  int recoveredValue103 = 0;
                  long recoveredValue104 = (long)(recoveredValue19);
                  long recoveredValue105 = (long)(recoveredValue94);
                  int recoveredValue106 = (int)(recoveredValue103);
                  long recoveredValue107 = (long)(recoveredValue94);
                  looprecoveredValue108: while (true) {
                     int recoveredValue109 = (recoveredValue107 > 0L ? 1 : recoveredValue107 == 0L ? 0 : -1);
                     if (recoveredValue109 <= 0) {
                        recoveredValue176 = (long)(recoveredValue104);
      recoveredValue177 = (long)(recoveredValue105);
      recoveredValue178 = (int)(recoveredValue21);
      recoveredValue179 = (int)(recoveredValue106);
                        break tryExitrecoveredValue99;
                     } else {
                        long recoveredValue111 = (recoveredValue105 & 255L);
                        int recoveredValue112 = (recoveredValue21 - recoveredValue106);
                        int recoveredValue113 = (recoveredValue112 << 3);
                        int recoveredValue114 = recoveredValue106 + (1);
                        long recoveredValue115 = (recoveredValue111 << recoveredValue113);
                        long recoveredValue116 = (recoveredValue104 | recoveredValue115);
                        long recoveredValue117 = recoveredValue116;
                        long recoveredValue118 = (recoveredValue105 / 256L);
                        long recoveredValue119 = recoveredValue118;
                        long recoveredValue120 = (long)(recoveredValue117);
                        long recoveredValue121 = (long)(recoveredValue119);
                        int recoveredValue122 = (int)(recoveredValue114);
                        long recoveredValue123 = (long)(recoveredValue118);
                        recoveredValue104 = recoveredValue120;
                        recoveredValue105 = recoveredValue121;
                        recoveredValue106 = recoveredValue122;
                        recoveredValue107 = recoveredValue123;
                        continue looprecoveredValue108;
                     }
                  }
               } else {
                  if (recoveredValue21 == 0) {
                     int recoveredValue124 = (recoveredValue94 > 17179869182L ? 1 : recoveredValue94 == 17179869182L ? 0 : -1);
                     if (!(recoveredValue124 <= 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue125 = 3;
                     int recoveredValue126 = 0;
                     long recoveredValue127 = (long)(recoveredValue19);
                     long recoveredValue128 = (long)(recoveredValue94);
                     int recoveredValue129 = (int)(recoveredValue126);
                     long recoveredValue130 = (long)(recoveredValue94);
                     looprecoveredValue131: while (true) {
                        int recoveredValue132 = (recoveredValue130 > 0L ? 1 : recoveredValue130 == 0L ? 0 : -1);
                        if (recoveredValue132 <= 0) {
                           recoveredValue176 = (long)(recoveredValue127);
      recoveredValue177 = (long)(recoveredValue128);
      recoveredValue178 = (int)(recoveredValue125);
      recoveredValue179 = (int)(recoveredValue129);
                           break tryExitrecoveredValue99;
                        } else {
                           long recoveredValue134 = (recoveredValue128 & 255L);
                           int recoveredValue135 = (recoveredValue125 - recoveredValue129);
                           int recoveredValue136 = (recoveredValue135 << 3);
                           int recoveredValue137 = recoveredValue129 + (1);
                           long recoveredValue138 = (recoveredValue134 << recoveredValue136);
                           long recoveredValue139 = (recoveredValue127 | recoveredValue138);
                           long recoveredValue140 = recoveredValue139;
                           long recoveredValue141 = (recoveredValue128 / 256L);
                           long recoveredValue142 = recoveredValue141;
                           long recoveredValue143 = (long)(recoveredValue140);
                           long recoveredValue144 = (long)(recoveredValue142);
                           int recoveredValue145 = (int)(recoveredValue137);
                           long recoveredValue146 = (long)(recoveredValue141);
                           recoveredValue127 = recoveredValue143;
                           recoveredValue128 = recoveredValue144;
                           recoveredValue129 = recoveredValue145;
                           recoveredValue130 = recoveredValue146;
                           continue looprecoveredValue131;
                        }
                     }
                  } else {
                     int recoveredValue147 = (3 - recoveredValue21);
                     int recoveredValue148 = (recoveredValue147 * 8);
                     int recoveredValue149 = (256 << recoveredValue148);
                     long recoveredValue150 = (long)(recoveredValue149);
                     int recoveredValue151 = (recoveredValue94 > recoveredValue150 ? 1 : recoveredValue94 == recoveredValue150 ? 0 : -1);
                     if (!(recoveredValue151 < 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue152 = (recoveredValue94 > 17179869182L ? 1 : recoveredValue94 == 17179869182L ? 0 : -1);
                     if (!(recoveredValue152 <= 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue153 = 3;
                     int recoveredValue154 = 0;
                     long recoveredValue155 = (long)(recoveredValue19);
                     long recoveredValue156 = (long)(recoveredValue94);
                     int recoveredValue157 = (int)(recoveredValue154);
                     long recoveredValue158 = (long)(recoveredValue94);
                     looprecoveredValue159: while (true) {
                        int recoveredValue160 = (recoveredValue158 > 0L ? 1 : recoveredValue158 == 0L ? 0 : -1);
                        if (recoveredValue160 <= 0) {
                           recoveredValue176 = (long)(recoveredValue155);
      recoveredValue177 = (long)(recoveredValue156);
      recoveredValue178 = (int)(recoveredValue153);
      recoveredValue179 = (int)(recoveredValue157);
                           break tryExitrecoveredValue99;
                        } else {
                           long recoveredValue162 = (recoveredValue156 & 255L);
                           int recoveredValue163 = (recoveredValue153 - recoveredValue157);
                           int recoveredValue164 = (recoveredValue163 << 3);
                           int recoveredValue165 = recoveredValue157 + (1);
                           long recoveredValue166 = (recoveredValue162 << recoveredValue164);
                           long recoveredValue167 = (recoveredValue155 | recoveredValue166);
                           long recoveredValue168 = recoveredValue167;
                           long recoveredValue169 = (recoveredValue156 / 256L);
                           long recoveredValue170 = recoveredValue169;
                           long recoveredValue171 = (long)(recoveredValue168);
                           long recoveredValue172 = (long)(recoveredValue170);
                           int recoveredValue173 = (int)(recoveredValue165);
                           long recoveredValue174 = (long)(recoveredValue169);
                           recoveredValue155 = recoveredValue171;
                           recoveredValue156 = recoveredValue172;
                           recoveredValue157 = recoveredValue173;
                           recoveredValue158 = recoveredValue174;
                           continue looprecoveredValue159;
                        }
                     }
                  }
               }
            } catch (com.spire.presentation.packages.sprcqq recoveredValue175) {
               return (com.spire.presentation.packages.sprivda)(null);
            }
            }
            int recoveredValue180 = recoveredValue178 + (1);
            long recoveredValue181 = (long)(recoveredValue176);
            long recoveredValue182 = (long)(recoveredValue177);
            int recoveredValue183 = (int)(recoveredValue180);
            int recoveredValue184 = (int)(recoveredValue180);
            recoveredValue19 = recoveredValue181;
            recoveredValue20 = recoveredValue182;
            recoveredValue21 = recoveredValue183;
            recoveredValue22 = recoveredValue184;
            continue looprecoveredValue23;
      
            }
            long recoveredValue190;
            tryExitrecoveredValue185: {
      try {
               long recoveredValue186 = com.spire.presentation.packages.sprraja.spr_u215F__u2159_((java.lang.String)(recoveredValue93), (int)(0));
               long recoveredValue187 = recoveredValue186;
               recoveredValue190 = (long)(recoveredValue187);
               break tryExitrecoveredValue185;
            } catch (com.spire.presentation.packages.sprcqq recoveredValue189) {
               return (com.spire.presentation.packages.sprivda)(null);
            }
            }
            long recoveredValue268;
            long recoveredValue269;
            int recoveredValue270;
            int recoveredValue271;
            tryExitrecoveredValue191: {
      try {
               int recoveredValue192 = recoveredValue14.length;
               int recoveredValue193 = (recoveredValue192 - 1);
               if (recoveredValue21 != recoveredValue193) {
                  int recoveredValue194 = (recoveredValue190 > 256L ? 1 : recoveredValue190 == 256L ? 0 : -1);
                  if (!(recoveredValue194 < 0)) {
                     return (com.spire.presentation.packages.sprivda)(null);
                  }
                  int recoveredValue195 = 0;
                  long recoveredValue196 = (long)(recoveredValue19);
                  long recoveredValue197 = (long)(recoveredValue190);
                  int recoveredValue198 = (int)(recoveredValue195);
                  long recoveredValue199 = (long)(recoveredValue190);
                  looprecoveredValue200: while (true) {
                     int recoveredValue201 = (recoveredValue199 > 0L ? 1 : recoveredValue199 == 0L ? 0 : -1);
                     if (recoveredValue201 <= 0) {
                        recoveredValue268 = (long)(recoveredValue196);
      recoveredValue269 = (long)(recoveredValue197);
      recoveredValue270 = (int)(recoveredValue21);
      recoveredValue271 = (int)(recoveredValue198);
                        break tryExitrecoveredValue191;
                     } else {
                        long recoveredValue203 = (recoveredValue197 & 255L);
                        int recoveredValue204 = (recoveredValue21 - recoveredValue198);
                        int recoveredValue205 = (recoveredValue204 << 3);
                        int recoveredValue206 = recoveredValue198 + (1);
                        long recoveredValue207 = (recoveredValue203 << recoveredValue205);
                        long recoveredValue208 = (recoveredValue196 | recoveredValue207);
                        long recoveredValue209 = recoveredValue208;
                        long recoveredValue210 = (recoveredValue197 / 256L);
                        long recoveredValue211 = recoveredValue210;
                        long recoveredValue212 = (long)(recoveredValue209);
                        long recoveredValue213 = (long)(recoveredValue211);
                        int recoveredValue214 = (int)(recoveredValue206);
                        long recoveredValue215 = (long)(recoveredValue210);
                        recoveredValue196 = recoveredValue212;
                        recoveredValue197 = recoveredValue213;
                        recoveredValue198 = recoveredValue214;
                        recoveredValue199 = recoveredValue215;
                        continue looprecoveredValue200;
                     }
                  }
               } else {
                  if (recoveredValue21 == 0) {
                     int recoveredValue216 = (recoveredValue190 > 17179869182L ? 1 : recoveredValue190 == 17179869182L ? 0 : -1);
                     if (!(recoveredValue216 <= 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue217 = 3;
                     int recoveredValue218 = 0;
                     long recoveredValue219 = (long)(recoveredValue19);
                     long recoveredValue220 = (long)(recoveredValue190);
                     int recoveredValue221 = (int)(recoveredValue218);
                     long recoveredValue222 = (long)(recoveredValue190);
                     looprecoveredValue223: while (true) {
                        int recoveredValue224 = (recoveredValue222 > 0L ? 1 : recoveredValue222 == 0L ? 0 : -1);
                        if (recoveredValue224 <= 0) {
                           recoveredValue268 = (long)(recoveredValue219);
      recoveredValue269 = (long)(recoveredValue220);
      recoveredValue270 = (int)(recoveredValue217);
      recoveredValue271 = (int)(recoveredValue221);
                           break tryExitrecoveredValue191;
                        } else {
                           long recoveredValue226 = (recoveredValue220 & 255L);
                           int recoveredValue227 = (recoveredValue217 - recoveredValue221);
                           int recoveredValue228 = (recoveredValue227 << 3);
                           int recoveredValue229 = recoveredValue221 + (1);
                           long recoveredValue230 = (recoveredValue226 << recoveredValue228);
                           long recoveredValue231 = (recoveredValue219 | recoveredValue230);
                           long recoveredValue232 = recoveredValue231;
                           long recoveredValue233 = (recoveredValue220 / 256L);
                           long recoveredValue234 = recoveredValue233;
                           long recoveredValue235 = (long)(recoveredValue232);
                           long recoveredValue236 = (long)(recoveredValue234);
                           int recoveredValue237 = (int)(recoveredValue229);
                           long recoveredValue238 = (long)(recoveredValue233);
                           recoveredValue219 = recoveredValue235;
                           recoveredValue220 = recoveredValue236;
                           recoveredValue221 = recoveredValue237;
                           recoveredValue222 = recoveredValue238;
                           continue looprecoveredValue223;
                        }
                     }
                  } else {
                     int recoveredValue239 = (3 - recoveredValue21);
                     int recoveredValue240 = (recoveredValue239 * 8);
                     int recoveredValue241 = (256 << recoveredValue240);
                     long recoveredValue242 = (long)(recoveredValue241);
                     int recoveredValue243 = (recoveredValue190 > recoveredValue242 ? 1 : recoveredValue190 == recoveredValue242 ? 0 : -1);
                     if (!(recoveredValue243 < 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue244 = (recoveredValue190 > 17179869182L ? 1 : recoveredValue190 == 17179869182L ? 0 : -1);
                     if (!(recoveredValue244 <= 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue245 = 3;
                     int recoveredValue246 = 0;
                     long recoveredValue247 = (long)(recoveredValue19);
                     long recoveredValue248 = (long)(recoveredValue190);
                     int recoveredValue249 = (int)(recoveredValue246);
                     long recoveredValue250 = (long)(recoveredValue190);
                     looprecoveredValue251: while (true) {
                        int recoveredValue252 = (recoveredValue250 > 0L ? 1 : recoveredValue250 == 0L ? 0 : -1);
                        if (recoveredValue252 <= 0) {
                           recoveredValue268 = (long)(recoveredValue247);
      recoveredValue269 = (long)(recoveredValue248);
      recoveredValue270 = (int)(recoveredValue245);
      recoveredValue271 = (int)(recoveredValue249);
                           break tryExitrecoveredValue191;
                        } else {
                           long recoveredValue254 = (recoveredValue248 & 255L);
                           int recoveredValue255 = (recoveredValue245 - recoveredValue249);
                           int recoveredValue256 = (recoveredValue255 << 3);
                           int recoveredValue257 = recoveredValue249 + (1);
                           long recoveredValue258 = (recoveredValue254 << recoveredValue256);
                           long recoveredValue259 = (recoveredValue247 | recoveredValue258);
                           long recoveredValue260 = recoveredValue259;
                           long recoveredValue261 = (recoveredValue248 / 256L);
                           long recoveredValue262 = recoveredValue261;
                           long recoveredValue263 = (long)(recoveredValue260);
                           long recoveredValue264 = (long)(recoveredValue262);
                           int recoveredValue265 = (int)(recoveredValue257);
                           long recoveredValue266 = (long)(recoveredValue261);
                           recoveredValue247 = recoveredValue263;
                           recoveredValue248 = recoveredValue264;
                           recoveredValue249 = recoveredValue265;
                           recoveredValue250 = recoveredValue266;
                           continue looprecoveredValue251;
                        }
                     }
                  }
               }
            } catch (com.spire.presentation.packages.sprcqq recoveredValue267) {
               return (com.spire.presentation.packages.sprivda)(null);
            }
            }
            int recoveredValue272 = recoveredValue270 + (1);
            long recoveredValue273 = (long)(recoveredValue268);
            long recoveredValue274 = (long)(recoveredValue269);
            int recoveredValue275 = (int)(recoveredValue272);
            int recoveredValue276 = (int)(recoveredValue272);
            recoveredValue19 = recoveredValue273;
            recoveredValue20 = recoveredValue274;
            recoveredValue21 = recoveredValue275;
            recoveredValue22 = recoveredValue276;
            continue looprecoveredValue23;
      
            }
            long recoveredValue277 = 0L;
            int recoveredValue278 = 1;
            long recoveredValue279 = (long)(recoveredValue277);
            int recoveredValue280 = (int)(recoveredValue278);
            int recoveredValue281 = (int)(1);
            looprecoveredValue282: while (true) {
               long recoveredValue300;
               tryExitrecoveredValue283: {
         tryExitrecoveredValue284: {
         tryExitrecoveredValue285: {
         try {
                  int recoveredValue286 = ((java.lang.String)(recoveredValue92)).length();
                  if (recoveredValue281 >= recoveredValue286) {
                     
                     break tryExitrecoveredValue285;
                  } else {
                     char recoveredValue288 = ((java.lang.String)(recoveredValue92)).charAt((int)(recoveredValue280));
                     if (48 > recoveredValue288) {
                        
                        break tryExitrecoveredValue283;
                     } else {
                        char recoveredValue290 = ((java.lang.String)(recoveredValue92)).charAt((int)(recoveredValue280));
                        if (recoveredValue290 > 55) {
                           
                           break tryExitrecoveredValue283;
                        } else {
                           long recoveredValue292 = (recoveredValue279 << 3);
                           char recoveredValue293 = ((java.lang.String)(recoveredValue92)).charAt((int)(recoveredValue280));
                           long recoveredValue294 = (long)(recoveredValue293);
                           long recoveredValue295 = (recoveredValue292 + recoveredValue294);
                           long recoveredValue296 = (recoveredValue295 - 48L);
                           long recoveredValue297 = recoveredValue296;
                           recoveredValue300 = (long)(recoveredValue297);
                           break tryExitrecoveredValue284;
                        }
                     }
                  }
               } catch (com.spire.presentation.packages.sprcqq recoveredValue299) {
                  return (com.spire.presentation.packages.sprivda)(null);
               }
               }
               long recoveredValue378;
               long recoveredValue379;
               int recoveredValue380;
               int recoveredValue381;
               tryExitrecoveredValue301: {
         try {
                  int recoveredValue302 = recoveredValue14.length;
                  int recoveredValue303 = (recoveredValue302 - 1);
                  if (recoveredValue21 != recoveredValue303) {
                     int recoveredValue304 = (recoveredValue279 > 256L ? 1 : recoveredValue279 == 256L ? 0 : -1);
                     if (!(recoveredValue304 < 0)) {
                        return (com.spire.presentation.packages.sprivda)(null);
                     }
                     int recoveredValue305 = 0;
                     long recoveredValue306 = (long)(recoveredValue19);
                     long recoveredValue307 = (long)(recoveredValue279);
                     int recoveredValue308 = (int)(recoveredValue305);
                     long recoveredValue309 = (long)(recoveredValue279);
                     looprecoveredValue310: while (true) {
                        int recoveredValue311 = (recoveredValue309 > 0L ? 1 : recoveredValue309 == 0L ? 0 : -1);
                        if (recoveredValue311 <= 0) {
                           recoveredValue378 = (long)(recoveredValue306);
         recoveredValue379 = (long)(recoveredValue307);
         recoveredValue380 = (int)(recoveredValue21);
         recoveredValue381 = (int)(recoveredValue308);
                           break tryExitrecoveredValue301;
                        } else {
                           long recoveredValue313 = (recoveredValue307 & 255L);
                           int recoveredValue314 = (recoveredValue21 - recoveredValue308);
                           int recoveredValue315 = (recoveredValue314 << 3);
                           int recoveredValue316 = recoveredValue308 + (1);
                           long recoveredValue317 = (recoveredValue313 << recoveredValue315);
                           long recoveredValue318 = (recoveredValue306 | recoveredValue317);
                           long recoveredValue319 = recoveredValue318;
                           long recoveredValue320 = (recoveredValue307 / 256L);
                           long recoveredValue321 = recoveredValue320;
                           long recoveredValue322 = (long)(recoveredValue319);
                           long recoveredValue323 = (long)(recoveredValue321);
                           int recoveredValue324 = (int)(recoveredValue316);
                           long recoveredValue325 = (long)(recoveredValue320);
                           recoveredValue306 = recoveredValue322;
                           recoveredValue307 = recoveredValue323;
                           recoveredValue308 = recoveredValue324;
                           recoveredValue309 = recoveredValue325;
                           continue looprecoveredValue310;
                        }
                     }
                  } else {
                     if (recoveredValue21 == 0) {
                        int recoveredValue326 = (recoveredValue279 > 17179869182L ? 1 : recoveredValue279 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue326 <= 0)) {
                           return (com.spire.presentation.packages.sprivda)(null);
                        }
                        int recoveredValue327 = 3;
                        int recoveredValue328 = 0;
                        long recoveredValue329 = (long)(recoveredValue19);
                        long recoveredValue330 = (long)(recoveredValue279);
                        int recoveredValue331 = (int)(recoveredValue328);
                        long recoveredValue332 = (long)(recoveredValue279);
                        looprecoveredValue333: while (true) {
                           int recoveredValue334 = (recoveredValue332 > 0L ? 1 : recoveredValue332 == 0L ? 0 : -1);
                           if (recoveredValue334 <= 0) {
                              recoveredValue378 = (long)(recoveredValue329);
         recoveredValue379 = (long)(recoveredValue330);
         recoveredValue380 = (int)(recoveredValue327);
         recoveredValue381 = (int)(recoveredValue331);
                              break tryExitrecoveredValue301;
                           } else {
                              long recoveredValue336 = (recoveredValue330 & 255L);
                              int recoveredValue337 = (recoveredValue327 - recoveredValue331);
                              int recoveredValue338 = (recoveredValue337 << 3);
                              int recoveredValue339 = recoveredValue331 + (1);
                              long recoveredValue340 = (recoveredValue336 << recoveredValue338);
                              long recoveredValue341 = (recoveredValue329 | recoveredValue340);
                              long recoveredValue342 = recoveredValue341;
                              long recoveredValue343 = (recoveredValue330 / 256L);
                              long recoveredValue344 = recoveredValue343;
                              long recoveredValue345 = (long)(recoveredValue342);
                              long recoveredValue346 = (long)(recoveredValue344);
                              int recoveredValue347 = (int)(recoveredValue339);
                              long recoveredValue348 = (long)(recoveredValue343);
                              recoveredValue329 = recoveredValue345;
                              recoveredValue330 = recoveredValue346;
                              recoveredValue331 = recoveredValue347;
                              recoveredValue332 = recoveredValue348;
                              continue looprecoveredValue333;
                           }
                        }
                     } else {
                        int recoveredValue349 = (3 - recoveredValue21);
                        int recoveredValue350 = (recoveredValue349 * 8);
                        int recoveredValue351 = (256 << recoveredValue350);
                        long recoveredValue352 = (long)(recoveredValue351);
                        int recoveredValue353 = (recoveredValue279 > recoveredValue352 ? 1 : recoveredValue279 == recoveredValue352 ? 0 : -1);
                        if (!(recoveredValue353 < 0)) {
                           return (com.spire.presentation.packages.sprivda)(null);
                        }
                        int recoveredValue354 = (recoveredValue279 > 17179869182L ? 1 : recoveredValue279 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue354 <= 0)) {
                           return (com.spire.presentation.packages.sprivda)(null);
                        }
                        int recoveredValue355 = 3;
                        int recoveredValue356 = 0;
                        long recoveredValue357 = (long)(recoveredValue19);
                        long recoveredValue358 = (long)(recoveredValue279);
                        int recoveredValue359 = (int)(recoveredValue356);
                        long recoveredValue360 = (long)(recoveredValue279);
                        looprecoveredValue361: while (true) {
                           int recoveredValue362 = (recoveredValue360 > 0L ? 1 : recoveredValue360 == 0L ? 0 : -1);
                           if (recoveredValue362 <= 0) {
                              recoveredValue378 = (long)(recoveredValue357);
         recoveredValue379 = (long)(recoveredValue358);
         recoveredValue380 = (int)(recoveredValue355);
         recoveredValue381 = (int)(recoveredValue359);
                              break tryExitrecoveredValue301;
                           } else {
                              long recoveredValue364 = (recoveredValue358 & 255L);
                              int recoveredValue365 = (recoveredValue355 - recoveredValue359);
                              int recoveredValue366 = (recoveredValue365 << 3);
                              int recoveredValue367 = recoveredValue359 + (1);
                              long recoveredValue368 = (recoveredValue364 << recoveredValue366);
                              long recoveredValue369 = (recoveredValue357 | recoveredValue368);
                              long recoveredValue370 = recoveredValue369;
                              long recoveredValue371 = (recoveredValue358 / 256L);
                              long recoveredValue372 = recoveredValue371;
                              long recoveredValue373 = (long)(recoveredValue370);
                              long recoveredValue374 = (long)(recoveredValue372);
                              int recoveredValue375 = (int)(recoveredValue367);
                              long recoveredValue376 = (long)(recoveredValue371);
                              recoveredValue357 = recoveredValue373;
                              recoveredValue358 = recoveredValue374;
                              recoveredValue359 = recoveredValue375;
                              recoveredValue360 = recoveredValue376;
                              continue looprecoveredValue361;
                           }
                        }
                     }
                  }
               } catch (com.spire.presentation.packages.sprcqq recoveredValue377) {
                  return (com.spire.presentation.packages.sprivda)(null);
               }
               }
               int recoveredValue382 = recoveredValue380 + (1);
               long recoveredValue383 = (long)(recoveredValue378);
               long recoveredValue384 = (long)(recoveredValue379);
               int recoveredValue385 = (int)(recoveredValue382);
               int recoveredValue386 = (int)(recoveredValue382);
               recoveredValue19 = recoveredValue383;
               recoveredValue20 = recoveredValue384;
               recoveredValue21 = recoveredValue385;
               recoveredValue22 = recoveredValue386;
               continue looprecoveredValue23;
         
               }
               int recoveredValue387 = recoveredValue280 + (1);
               long recoveredValue388 = (long)(recoveredValue300);
               int recoveredValue389 = (int)(recoveredValue387);
               int recoveredValue390 = (int)(recoveredValue387);
               recoveredValue279 = recoveredValue388;
               recoveredValue280 = recoveredValue389;
               recoveredValue281 = recoveredValue390;
               continue looprecoveredValue282;
         
               }
               return (com.spire.presentation.packages.sprivda)(null);
            }
         }
      }
   }
}
