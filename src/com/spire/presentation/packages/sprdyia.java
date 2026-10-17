package com.spire.presentation.packages;

@sprrsa
public class sprdyia {
   private long spr_u2022_;
   public static final sprdyia spr_u00AE_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00079"));
   public static final sprdyia spr_u00A9_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3l8"));
   private int[] spr_u2019_;
   public static final sprdyia spr_u00B6_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */(";c<x;c<x;c<x;c<"));
   private int spr_u201C_;
   public static final sprdyia spr_u2018_ = spr_u2591__u215F_/* $VF was: spr░⅟ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00079"));
   private int spr_u2020_;
   private long spr_u2026_;
   public static final sprdyia spr_u203C_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u000f4\u00133\u00133\u00132"));
   public static final sprdyia spr_u201D_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */(";c<x;c<x;c<x;c<"));
   public static final sprdyia spr_u2031_ = new sprdyia(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9));

   public static long spr_u251D__u2328__uFEFF__u2014_/* $VF was: spr┝⌨﻿— */(long i) {
      return spr_u2580__u215F_/* $VF was: spr▀⅟ */(i);
   }

   public byte[] spr_u00A7__u2122_/* $VF was: spr§™ */() {
      if (this.spr_u201C_ == 23) {
         return this.spr_u25A4__u2247__uFEFF__u2014_/* $VF was: spr▤≇﻿— */(this.spr_u2019_);
      }

      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2022_ & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2022_ >> 8 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11);
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2022_ >> 16 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11);
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2022_ >> 24, 11);
      return abyte;
   }

   public sprdyia(long i) {
      this.spr_u2022_ = i;
      this.spr_u201C_ = 2;
   }

   public int spr_u25A0__u2122_/* $VF was: spr■™ */() {
      return this.spr_u201C_;
   }

   public static sprdyia spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      sprdyia sprdyia = null;
      sprdyia[] asprdyia1 = new sprdyia[1];
      boolean flag1 = true;
      asprdyia1[0] = sprdyia;
      sprdyia[] asprdyia = asprdyia1;
      boolean flag = spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia);
      sprdyia = asprdyia[0];
      if (flag) {
         return sprdyia;
      } else {
         throw new sprrpha(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|m\u001djSu\\oTg\u001dJm#\\gYqXpN#JbN#NsX`TeTfY-"));
      }
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9));
      astring[1] = ".";
      astring[2] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 8 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9));
      astring[3] = ".";
      astring[4] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 16 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9));
      astring[5] = ".";
      astring[6] = sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i >> 24 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9));
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprdyia(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("h2m$l%z"));
      }

      int i;
      if ((i = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) != 16 && i != 4) {
         throw new sprquha(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|m\u001djSu\\oTg\u001dJm#\\gYqXpN#JbN#NsX`TeTfY-"), sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("h2m$l%z"));
      }

      if (i == 16) {
         this.spr_u2019_ = this.spr_u2501__u2247__uFEFF__u2014_/* $VF was: spr━≇﻿— */(abyte);
         this.spr_u201C_ = 23;
         this.spr_u2026_ = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9);
      } else {
         this.spr_u2022_ = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                        spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[3], 6), 10) << 24, 10)
                           + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) << 16, 9),
                        10
                     )
                     + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) << 8, 9),
                  10
               )
               + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[0], 6),
            10
         );
         this.spr_u201C_ = 2;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_ == 2
         ? spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2022_, 11)
         : spr_u2538__u215F_/* $VF was: spr┸⅟ */(
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[0], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[1], 8),
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[2], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[3], 8),
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[4], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[5], 8),
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[6], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_[7], 8)
         );
   }

   public static int spr_u257D__u2247__uFEFF__u2014_/* $VF was: spr╽≇﻿— */(int i) {
      return spr_u2545__u215F_/* $VF was: spr╅⅟ */(i);
   }

   public boolean spr_u2019__u2328__uFEFF__u2014_/* $VF was: spr’⌨﻿— */() {
      if (this.spr_u201C_ == 2) {
         return false;
      }

      int i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u2019_[0], 8)), 7) & 65520;
      return 65152 <= i && i < 65216;
   }

   public static short spr_u2444__u2328__uFEFF__u2014_/* $VF was: spr⑄⌨﻿— */(short i) {
      return spr_u2581__u215F_/* $VF was: spr▁⅟ */((short)i);
   }

   @Override
   public String toString() {
      if (this.spr_u201C_ == 2) {
         return spr_u2583__u2515_/* $VF was: spr▃┕ */(this.spr_u2022_);
      }

      int[] aint = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), int[].class);

      int i;
      for (int j = i = 0; j < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint).spr_u2031__u2013_/* $VF was: spr‱– */(); j = i) {
         int k = i;
         int l = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(aint[i], 8)), 7);
         i++;
         aint[k] = l;
      }

      sprcnia sprcnia = new sprcnia(aint);
      sprcnia.spr_u25A9__u2122_/* $VF was: spr▩™ */(this.spr_u253B__u215F_/* $VF was: spr┻⅟ */());
      return sprcnia.toString();
   }

   public sprdyia(byte[] abyte, long i) {
      if (abyte == null) {
         throw new sprkyja(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("bYgOfNp"));
      }

      if (sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */() != 16) {
         throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017gv`8\u007f7e?mv@\u0006)7m2{3z%)!h%)%y3j?o?l2'"), spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("bYgOfNp"));
      }

      this.spr_u2019_ = this.spr_u2501__u2247__uFEFF__u2014_/* $VF was: spr━≇﻿— */(abyte);
      this.spr_u201C_ = 23;
      this.spr_u2026_ = i;
   }

   @Override
   public boolean equals(Object object) {
      sprdyia sprdyia;
      if ((sprdyia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprdyia.class)) != null) {
         if (this.spr_u25A0__u2122_/* $VF was: spr■™ */() != sprdyia.spr_u25A0__u2122_/* $VF was: spr■™ */()) {
            return false;
         }

         if (this.spr_u25A0__u2122_/* $VF was: spr■™ */() == 2) {
            return this.spr_u2022_ == sprdyia.spr_u2022_;
         }

         int[] aint = sprdyia.spr_u2019_;

         int i;
         for (int j = i = 0; j < 8; j = ++i) {
            if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2019_[i], 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(aint[i], 8)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static long spr_u2339__u2328__uFEFF__u2014_/* $VF was: spr⌹⌨﻿— */(long i) {
      return spr_u2580__u215F_/* $VF was: spr▀⅟ */(i);
   }

   public static short spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(short i) {
      return spr_u2581__u215F_/* $VF was: spr▁⅟ */((short)i);
   }

   public static boolean spr_u2512__u2247__uFEFF__u2014_/* $VF was: spr┒≇﻿— */(sprdyia sprdyia) {
      if (sprdyia.spr_u201C_ == 2) {
         return (sprdyia.spr_u2022_ & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9)) == 127L;
      }

      int i;
      for (int j = i = 0; j < 6; j = ++i) {
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprdyia.spr_u2019_[i], 8) != 0) {
            return false;
         }
      }

      return spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(sprdyia.spr_u2019_[7], 8)) == 1;
   }

   public static int spr_u253A__u2328__uFEFF__u2014_/* $VF was: spr┺⌨﻿— */(int i) {
      return spr_u2545__u215F_/* $VF was: spr╅⅟ */(i);
   }

   public long spr_u00AC__u2122_/* $VF was: spr¬™ */() {
      return this.spr_u2022_;
   }

   @Deprecated
   public long spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      if (this.spr_u201C_ != 2) {
         throw new sprcqq(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002a3)7}\"l;y\"l2)9y3{7}?f8)?zvg9}vz#y&f$}3mvo9{v}>lv}/y3)9ovf4c3j\")$l0l$l8j3m"));
      } else {
         return this.spr_u2022_;
      }
   }

   public sprdyia(int[] aint, long i) {
      super();
      int k = 0;
      this.spr_u2019_ = aint;

      for (int j = 0; k < 8; k = j) {
         int[] aint1 = this.spr_u2019_;
         int l = j;
         int i1 = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spr_u2444__u2328__uFEFF__u2014_/* $VF was: spr⑄⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u2019_[j], 8)), 7);
         j++;
         aint1[l] = i1;
      }

      this.spr_u201C_ = 23;
      this.spr_u2026_ = i;
   }

   public long spr_u253B__u215F_/* $VF was: spr┻⅟ */() {
      if (this.spr_u201C_ != 23) {
         throw new sprtria(10045);
      } else {
         return this.spr_u2026_;
      }
   }

   @Deprecated
   public void spr_u257D__u215F_/* $VF was: spr╽⅟ */(long i) {
      if (this.spr_u201C_ != 2) {
         throw new sprcqq(
            spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ikX#\\wIfPsIfY#RsXq\\wTlS#Tp\u001dmRw\u001dpHsMlOwXg\u001deRq\u001dwUf\u001dwDsX#Re\u001dl_iX`I#Of[fOfS`Xg")
         );
      }

      this.spr_u2022_ = i;
   }

   public void spr_u25A9__u2122_/* $VF was: spr▩™ */(long i) {
      if (this.spr_u201C_ != 23) {
         throw new sprtria(10045);
      }

      if (i >= 0L && i <= spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(4294967295L, 10)) {
         this.spr_u2026_ = i;
      } else {
         throw new sprawja();
      }
   }

   public boolean spr_u2583__u2247__uFEFF__u2014_/* $VF was: spr▃≇﻿— */() {
      return this.spr_u201C_ != 2
         && (
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
                     spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u2019_[0], 8)), 7), 8
                  )
                  & 0xFF00
            )
            == 65280;
   }

   public static boolean spr_u25D0__u2247__uFEFF__u2014_(java.lang.String arg0, com.spire.presentation.packages.sprdyia[] arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("?y\u0005}$`8n"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprdyia recoveredValue4 = com.spire.presentation.packages.sprdyia.spr_u252C__u2122_((java.lang.String)(arg0));
      ((java.lang.Object[])(arg1))[0] = recoveredValue4;
      if (recoveredValue4 != null) {
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprdyia recoveredValue5 = com.spire.presentation.packages.sprdyia.spr_u2591__u215F_((java.lang.String)(arg0));
         ((java.lang.Object[])(arg1))[0] = recoveredValue5;
         if (!(recoveredValue5 != null)) {
            return ((0 & 1) != 0);
         }
         return ((1 & 1) != 0);
      }
   }

   public boolean spr_u2327__u2328__uFEFF__u2014_/* $VF was: spr⌧⌨﻿— */() {
      if (this.spr_u201C_ == 2) {
         return false;
      }

      int i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u250A__u2328__uFEFF__u2014_/* $VF was: spr┊⌨﻿— */(spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u2019_[0], 8)), 7) & 65520;
      return 65216 <= i && i < 65280;
   }

   private static sprdyia spr_u2591__u215F_(String arg0) {
      Object var1 = null;
      sprcnia[] var10000 = new sprcnia[1];
      boolean var10002 = true;
      var10000[0] = (sprcnia)var1;
      sprcnia[] var2 = var10000;
      boolean var3 = sprcnia.spr_u2476__u2328__uFEFF__u2014_(arg0, var2);
      sprcnia var4 = var2[0];
      return var3 ? new sprdyia(var4.spr_u233E__u2534_(), var4.spr_u253B__u215F_()) : null;
   }

   private static long spr_u2580__u215F_(long arg0) {
      return arg0 >> 56 & spresca.spr_u203B__u2158_(255, 9) | arg0 >> 40 & spresca.spr_u203B__u2158_(65280, 9) | arg0 >> 24 & spresca.spr_u203B__u2158_(16711680, 9) | arg0 >> 8 & spresca.spr_u203B__u2158_(4278190080L, 10) | arg0 << 8 & 1095216660480L | arg0 << 24 & 280375465082880L | arg0 << 40 & 71776119061217280L | arg0 << 56;
   }

   private static int spr_u2545__u215F_(int arg0) {
      return arg0 >> 24 & 255 | arg0 >> 8 & '\uff00' | arg0 << 8 & 16711680 | arg0 << 24;
   }

   private static short spr_u2581__u215F_(short arg0) {
      return (short)(arg0 >> 8 & 255 | arg0 << 8 & '\uff00');
   }

   private int[] spr_u2501__u2247__uFEFF__u2014_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 / 2);
      short[] recoveredValue2 = new short[recoveredValue1];
      short[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprvvja recoveredValue4 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprvvja recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue3));
      int recoveredValue6 = arg0.length;
      com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue4), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue5), (int)(0), (int)(recoveredValue6));
      int[] recoveredValue7 = this.spr_u25A0__u2247__uFEFF__u2014_((short[])(recoveredValue3));
      return (int[])(recoveredValue7);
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

   private byte[] spr_u25A4__u2247__uFEFF__u2014_(int[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 * 2);
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      short[] recoveredValue4 = this.spr_u2516__u2328__uFEFF__u2014_((int[])(arg0));
      com.spire.presentation.packages.sprvvja recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprvvja recoveredValue6 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue3));
      int recoveredValue7 = recoveredValue3.length;
      com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue5), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue6), (int)(0), (int)(recoveredValue7));
      return (byte[])(recoveredValue3);
   }

   private int[] spr_u25A0__u2247__uFEFF__u2014_(short[] arg0) {
      int recoveredValue0 = arg0.length;
      int[] recoveredValue1 = new int[recoveredValue0];
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 >= recoveredValue7) {
            return (int[])(recoveredValue2);
         } else {
            short recoveredValue8 = arg0[recoveredValue4];
            int recoveredValue9 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue4 = recoveredValue10;
            recoveredValue5 = recoveredValue11;
            continue looprecoveredValue6;
         }
      }
   }

   private short[] spr_u2516__u2328__uFEFF__u2014_(int[] arg0) {
      int recoveredValue0 = arg0.length;
      short[] recoveredValue1 = new short[recoveredValue0];
      short[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 >= recoveredValue7) {
            return (short[])(recoveredValue2);
         } else {
            int recoveredValue8 = arg0[recoveredValue4];
            short recoveredValue9 = (short)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   private static com.spire.presentation.packages.sprdyia spr_u252C__u2122_(java.lang.String arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(32)));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == -1) {
         int recoveredValue2 = ((java.lang.String)(arg0)).length();
         if (recoveredValue2 == 0) {
            return (com.spire.presentation.packages.sprdyia)(null);
         } else {
            int recoveredValue3 = ((java.lang.String)(arg0)).length();
            int recoveredValue4 = (recoveredValue3 - 1);
            char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
            if (!(recoveredValue5 != 46)) {
               return (com.spire.presentation.packages.sprdyia)(null);
            }
            char[] recoveredValue6 = new char[1];
            recoveredValue6[0] = (char)(46);
            java.lang.String[] recoveredValue7 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(arg0), (char[])(recoveredValue6));
            java.lang.String[] recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprvvja recoveredValue9 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue7));
            int recoveredValue10 = ((com.spire.presentation.packages.sprvvja)(recoveredValue9)).spr_u2031__u2013_();
            if (!(recoveredValue10 <= 4)) {
               return (com.spire.presentation.packages.sprdyia)(null);
            }
            long recoveredValue21;
            long recoveredValue22;
            int recoveredValue23;
            tryExitrecoveredValue11: {
      try {
               java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(0));
               long recoveredValue13 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue12), (int)(9));
               long recoveredValue14 = recoveredValue13;
               java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(0));
               long recoveredValue16 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue15), (int)(9));
               long recoveredValue17 = recoveredValue16;
               int recoveredValue18 = 0;
               recoveredValue21 = (long)(recoveredValue14);
      recoveredValue22 = (long)(recoveredValue17);
      recoveredValue23 = (int)(recoveredValue18);
               break tryExitrecoveredValue11;
            } catch (java.lang.RuntimeException recoveredValue20) {
               return (com.spire.presentation.packages.sprdyia)(null);
            }
            }
            long recoveredValue25 = (long)(recoveredValue21);
            long recoveredValue26 = (long)(recoveredValue22);
            int recoveredValue27 = (int)(recoveredValue23);
            int recoveredValue28 = (int)(0);
            long recoveredValue354;
            long recoveredValue355;
            int recoveredValue356;
            loopExitrecoveredValue24: {
      looprecoveredValue29: while (true) {
               long recoveredValue119;
               java.lang.String recoveredValue120;
               int recoveredValue121;
               java.lang.String recoveredValue122;
               long recoveredValue123;
               java.lang.String recoveredValue124;
               tryExitrecoveredValue30: {
         tryExitrecoveredValue31: {
         tryExitrecoveredValue32: {
         tryExitrecoveredValue33: {
         try {
                  com.spire.presentation.packages.sprvvja recoveredValue34 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
                  int recoveredValue35 = ((com.spire.presentation.packages.sprvvja)(recoveredValue34)).spr_u2031__u2013_();
                  if (recoveredValue28 >= recoveredValue35) {
                     
                     break tryExitrecoveredValue33;
                  } else {
                     java.lang.String recoveredValue37 = recoveredValue8[recoveredValue27];
                     java.lang.String recoveredValue38 = recoveredValue37;
                     int recoveredValue39 = ((java.lang.String)(recoveredValue38)).length();
                     if (3 > recoveredValue39) {
                        int recoveredValue40 = ((java.lang.String)(recoveredValue38)).length();
                        if (!(recoveredValue40 != 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        char recoveredValue41 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                        if (recoveredValue41 != 48) {
                           recoveredValue122 = (java.lang.String)(recoveredValue38);
                           break tryExitrecoveredValue31;
                        } else {
                           java.lang.Integer recoveredValue43 = java.lang.Integer.valueOf((int)(0));
                           long recoveredValue44 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue43), (int)(9));
                           long recoveredValue45 = recoveredValue44;
                           int recoveredValue46 = 1;
                           recoveredValue119 = (long)(recoveredValue45);
         recoveredValue120 = (java.lang.String)(recoveredValue38);
         recoveredValue121 = (int)(recoveredValue46);
                           break tryExitrecoveredValue30;
                        }
                     } else {
                        int recoveredValue48 = ((java.lang.String)(recoveredValue38)).length();
                        if (recoveredValue48 > 4) {
                           int recoveredValue49 = ((java.lang.String)(recoveredValue38)).length();
                           if (!(recoveredValue49 != 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           char recoveredValue50 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                           if (recoveredValue50 != 48) {
                              recoveredValue122 = (java.lang.String)(recoveredValue38);
                              break tryExitrecoveredValue31;
                           } else {
                              java.lang.Integer recoveredValue52 = java.lang.Integer.valueOf((int)(0));
                              long recoveredValue53 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue52), (int)(9));
                              long recoveredValue54 = recoveredValue53;
                              int recoveredValue55 = 1;
                              recoveredValue119 = (long)(recoveredValue54);
         recoveredValue120 = (java.lang.String)(recoveredValue38);
         recoveredValue121 = (int)(recoveredValue55);
                              break tryExitrecoveredValue30;
                           }
                        } else {
                           char recoveredValue57 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                           if (recoveredValue57 != 48) {
                              int recoveredValue58 = ((java.lang.String)(recoveredValue38)).length();
                              if (!(recoveredValue58 != 0)) {
                                 return (com.spire.presentation.packages.sprdyia)(null);
                              }
                              char recoveredValue59 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                              if (recoveredValue59 != 48) {
                                 recoveredValue122 = (java.lang.String)(recoveredValue38);
                                 break tryExitrecoveredValue31;
                              } else {
                                 java.lang.Integer recoveredValue61 = java.lang.Integer.valueOf((int)(0));
                                 long recoveredValue62 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue61), (int)(9));
                                 long recoveredValue63 = recoveredValue62;
                                 int recoveredValue64 = 1;
                                 recoveredValue119 = (long)(recoveredValue63);
         recoveredValue120 = (java.lang.String)(recoveredValue38);
         recoveredValue121 = (int)(recoveredValue64);
                                 break tryExitrecoveredValue30;
                              }
                           } else {
                              char recoveredValue66 = ((java.lang.String)(recoveredValue38)).charAt((int)(1));
                              if (recoveredValue66 == 120) {
                                 int recoveredValue67 = ((java.lang.String)(recoveredValue38)).length();
                                 if (recoveredValue67 != 3) {
                                    char recoveredValue68 = ((java.lang.String)(recoveredValue38)).charAt((int)(2));
                                    int recoveredValue69 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue68));
                                    int recoveredValue70 = (recoveredValue69 << 4);
                                    char recoveredValue71 = ((java.lang.String)(recoveredValue38)).charAt((int)(3));
                                    int recoveredValue72 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue71));
                                    int recoveredValue73 = (recoveredValue70 | recoveredValue72);
                                    java.lang.Integer recoveredValue74 = java.lang.Integer.valueOf((int)(recoveredValue73));
                                    byte recoveredValue75 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue74), (int)(9));
                                    java.lang.Byte recoveredValue76 = java.lang.Byte.valueOf((byte)(recoveredValue75));
                                    long recoveredValue77 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue76), (int)(6));
                                    long recoveredValue78 = recoveredValue77;
                                    recoveredValue123 = (long)(recoveredValue78);
         recoveredValue124 = (java.lang.String)(recoveredValue38);
                                    break tryExitrecoveredValue32;
                                 } else {
                                    char recoveredValue80 = ((java.lang.String)(recoveredValue38)).charAt((int)(2));
                                    int recoveredValue81 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue80));
                                    java.lang.Integer recoveredValue82 = java.lang.Integer.valueOf((int)(recoveredValue81));
                                    byte recoveredValue83 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue82), (int)(9));
                                    java.lang.Byte recoveredValue84 = java.lang.Byte.valueOf((byte)(recoveredValue83));
                                    long recoveredValue85 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue84), (int)(6));
                                    long recoveredValue86 = recoveredValue85;
                                    recoveredValue123 = (long)(recoveredValue86);
         recoveredValue124 = (java.lang.String)(recoveredValue38);
                                    break tryExitrecoveredValue32;
                                 }
                              } else {
                                 char recoveredValue88 = ((java.lang.String)(recoveredValue38)).charAt((int)(1));
                                 if (recoveredValue88 != 88) {
                                    int recoveredValue89 = ((java.lang.String)(recoveredValue38)).length();
                                    if (!(recoveredValue89 != 0)) {
                                       return (com.spire.presentation.packages.sprdyia)(null);
                                    }
                                    char recoveredValue90 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                                    if (recoveredValue90 != 48) {
                                       recoveredValue122 = (java.lang.String)(recoveredValue38);
                                       break tryExitrecoveredValue31;
                                    } else {
                                       java.lang.Integer recoveredValue92 = java.lang.Integer.valueOf((int)(0));
                                       long recoveredValue93 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue92), (int)(9));
                                       long recoveredValue94 = recoveredValue93;
                                       int recoveredValue95 = 1;
                                       recoveredValue119 = (long)(recoveredValue94);
         recoveredValue120 = (java.lang.String)(recoveredValue38);
         recoveredValue121 = (int)(recoveredValue95);
                                       break tryExitrecoveredValue30;
                                    }
                                 } else {
                                    int recoveredValue97 = ((java.lang.String)(recoveredValue38)).length();
                                    if (recoveredValue97 != 3) {
                                       char recoveredValue98 = ((java.lang.String)(recoveredValue38)).charAt((int)(2));
                                       int recoveredValue99 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue98));
                                       int recoveredValue100 = (recoveredValue99 << 4);
                                       char recoveredValue101 = ((java.lang.String)(recoveredValue38)).charAt((int)(3));
                                       int recoveredValue102 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue101));
                                       int recoveredValue103 = (recoveredValue100 | recoveredValue102);
                                       java.lang.Integer recoveredValue104 = java.lang.Integer.valueOf((int)(recoveredValue103));
                                       byte recoveredValue105 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue104), (int)(9));
                                       java.lang.Byte recoveredValue106 = java.lang.Byte.valueOf((byte)(recoveredValue105));
                                       long recoveredValue107 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue106), (int)(6));
                                       long recoveredValue108 = recoveredValue107;
                                       recoveredValue123 = (long)(recoveredValue108);
         recoveredValue124 = (java.lang.String)(recoveredValue38);
                                       break tryExitrecoveredValue32;
                                    } else {
                                       char recoveredValue110 = ((java.lang.String)(recoveredValue38)).charAt((int)(2));
                                       int recoveredValue111 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue110));
                                       java.lang.Integer recoveredValue112 = java.lang.Integer.valueOf((int)(recoveredValue111));
                                       byte recoveredValue113 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue112), (int)(9));
                                       java.lang.Byte recoveredValue114 = java.lang.Byte.valueOf((byte)(recoveredValue113));
                                       long recoveredValue115 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue114), (int)(6));
                                       long recoveredValue116 = recoveredValue115;
                                       recoveredValue123 = (long)(recoveredValue116);
         recoveredValue124 = (java.lang.String)(recoveredValue38);
                                       break tryExitrecoveredValue32;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } catch (java.lang.RuntimeException recoveredValue118) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               recoveredValue354 = (long)(recoveredValue25);
      recoveredValue355 = (long)(recoveredValue26);
      recoveredValue356 = (int)(recoveredValue27);
               break loopExitrecoveredValue24;
         
               }
               long recoveredValue176;
               long recoveredValue177;
               int recoveredValue178;
               int recoveredValue179;
               tryExitrecoveredValue126: {
         try {
                  com.spire.presentation.packages.sprvvja recoveredValue127 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
                  int recoveredValue128 = ((com.spire.presentation.packages.sprvvja)(recoveredValue127)).spr_u2031__u2013_();
                  int recoveredValue129 = (recoveredValue128 - 1);
                  int recoveredValue144;
                  joinrecoveredValue130: {
            if (recoveredValue27 != recoveredValue129) {
                     int recoveredValue131 = (recoveredValue123 > 256L ? 1 : recoveredValue123 == 256L ? 0 : -1);
                     if (!(recoveredValue131 < 0)) {
                        return (com.spire.presentation.packages.sprdyia)(null);
                     }
                     recoveredValue144 = (int)(recoveredValue27);
                     break joinrecoveredValue130;
                  } else {
                     if (recoveredValue27 == 0) {
                        int recoveredValue133 = (recoveredValue123 > 17179869182L ? 1 : recoveredValue123 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue133 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue134 = 3;
                        recoveredValue144 = (int)(recoveredValue134);
                        break joinrecoveredValue130;
                     } else {
                        int recoveredValue136 = (3 - recoveredValue27);
                        int recoveredValue137 = (recoveredValue136 * 8);
                        int recoveredValue138 = (256 << recoveredValue137);
                        long recoveredValue139 = (long)(recoveredValue138);
                        int recoveredValue140 = (recoveredValue123 > recoveredValue139 ? 1 : recoveredValue123 == recoveredValue139 ? 0 : -1);
                        if (!(recoveredValue140 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue141 = (recoveredValue123 > 17179869182L ? 1 : recoveredValue123 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue141 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue142 = 3;
                        recoveredValue144 = (int)(recoveredValue142);
                        break joinrecoveredValue130;
                     }
                  }
                  }
                  int recoveredValue145 = 0;
                  long recoveredValue147 = (long)(recoveredValue25);
                  long recoveredValue148 = (long)(recoveredValue123);
                  int recoveredValue149 = (int)(recoveredValue145);
                  long recoveredValue150 = (long)(recoveredValue123);
                  long recoveredValue171;
                  long recoveredValue172;
                  int recoveredValue173;
                  loopExitrecoveredValue146: {
            looprecoveredValue151: while (true) {
                     int recoveredValue152 = (recoveredValue150 > 0L ? 1 : recoveredValue150 == 0L ? 0 : -1);
                     if (recoveredValue152 <= 0) {
                        recoveredValue171 = (long)(recoveredValue147);
            recoveredValue172 = (long)(recoveredValue148);
            recoveredValue173 = (int)(recoveredValue149);
                        break loopExitrecoveredValue146;
                     } else {
                        java.lang.Integer recoveredValue154 = java.lang.Integer.valueOf((int)(255));
                        long recoveredValue155 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue154), (int)(9));
                        long recoveredValue156 = (recoveredValue148 & recoveredValue155);
                        int recoveredValue157 = (recoveredValue144 - recoveredValue149);
                        int recoveredValue158 = (recoveredValue157 << 3);
                        int recoveredValue159 = recoveredValue149 + (1);
                        long recoveredValue160 = (recoveredValue156 << recoveredValue158);
                        long recoveredValue161 = (recoveredValue147 | recoveredValue160);
                        long recoveredValue162 = recoveredValue161;
                        java.lang.Integer recoveredValue163 = java.lang.Integer.valueOf((int)(256));
                        long recoveredValue164 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue163), (int)(9));
                        long recoveredValue165 = (recoveredValue148 / recoveredValue164);
                        long recoveredValue166 = recoveredValue165;
                        long recoveredValue167 = (long)(recoveredValue162);
                        long recoveredValue168 = (long)(recoveredValue166);
                        int recoveredValue169 = (int)(recoveredValue159);
                        long recoveredValue170 = (long)(recoveredValue165);
                        recoveredValue147 = recoveredValue167;
                        recoveredValue148 = recoveredValue168;
                        recoveredValue149 = recoveredValue169;
                        recoveredValue150 = recoveredValue170;
                        continue looprecoveredValue151;
                     }
                  }
                  }
                  recoveredValue176 = (long)(recoveredValue171);
         recoveredValue177 = (long)(recoveredValue172);
         recoveredValue178 = (int)(recoveredValue144);
         recoveredValue179 = (int)(recoveredValue173);
                  break tryExitrecoveredValue126;
               } catch (java.lang.RuntimeException recoveredValue175) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               int recoveredValue180 = recoveredValue178 + (1);
               long recoveredValue181 = (long)(recoveredValue176);
               long recoveredValue182 = (long)(recoveredValue177);
               int recoveredValue183 = (int)(recoveredValue180);
               int recoveredValue184 = (int)(recoveredValue180);
               recoveredValue25 = recoveredValue181;
               recoveredValue26 = recoveredValue182;
               recoveredValue27 = recoveredValue183;
               recoveredValue28 = recoveredValue184;
               continue looprecoveredValue29;
         
               }
               long recoveredValue200;
               long[] recoveredValue201;
               int recoveredValue202;
               long recoveredValue203;
               tryExitrecoveredValue185: {
         tryExitrecoveredValue186: {
         try {
                  long[] recoveredValue187 = new long[1];
                  recoveredValue187[0] = recoveredValue26;
                  long[] recoveredValue188 = recoveredValue187;
                  boolean recoveredValue189 = com.spire.presentation.packages.sprraja.spr_u222F__u215A_((java.lang.String)(recoveredValue122), (int)(0), (com.spire.presentation.packages.sprcta)(null), (long[])(recoveredValue188));
                  int recoveredValue193;
                  joinrecoveredValue190: {
            if ((recoveredValue189 ? 1 : 0) != 0) {
                     recoveredValue193 = (int)(0);
                     break joinrecoveredValue190;
                  } else {
                     recoveredValue193 = (int)(1);
                     break joinrecoveredValue190;
                  }
                  }
                  int recoveredValue194 = recoveredValue193;
                  long recoveredValue195 = recoveredValue188[0];
                  long recoveredValue196 = recoveredValue195;
                  if (!(recoveredValue194 == 0)) {
                     recoveredValue200 = (long)(recoveredValue196);
         recoveredValue201 = (long[])(recoveredValue188);
         recoveredValue202 = (int)(recoveredValue194);
                     break tryExitrecoveredValue185;
                  }
                  recoveredValue203 = (long)(recoveredValue196);
                  break tryExitrecoveredValue186;
               } catch (java.lang.RuntimeException recoveredValue199) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               long recoveredValue254;
               long recoveredValue255;
               int recoveredValue256;
               int recoveredValue257;
               tryExitrecoveredValue204: {
         try {
                  com.spire.presentation.packages.sprvvja recoveredValue205 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
                  int recoveredValue206 = ((com.spire.presentation.packages.sprvvja)(recoveredValue205)).spr_u2031__u2013_();
                  int recoveredValue207 = (recoveredValue206 - 1);
                  int recoveredValue222;
                  joinrecoveredValue208: {
            if (recoveredValue27 != recoveredValue207) {
                     int recoveredValue209 = (recoveredValue203 > 256L ? 1 : recoveredValue203 == 256L ? 0 : -1);
                     if (!(recoveredValue209 < 0)) {
                        return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                     }
                     recoveredValue222 = (int)(recoveredValue27);
                     break joinrecoveredValue208;
                  } else {
                     if (recoveredValue27 == 0) {
                        int recoveredValue211 = (recoveredValue203 > 17179869182L ? 1 : recoveredValue203 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue211 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                        }
                        int recoveredValue212 = 3;
                        recoveredValue222 = (int)(recoveredValue212);
                        break joinrecoveredValue208;
                     } else {
                        int recoveredValue214 = (3 - recoveredValue27);
                        int recoveredValue215 = (recoveredValue214 * 8);
                        int recoveredValue216 = (256 << recoveredValue215);
                        long recoveredValue217 = (long)(recoveredValue216);
                        int recoveredValue218 = (recoveredValue203 > recoveredValue217 ? 1 : recoveredValue203 == recoveredValue217 ? 0 : -1);
                        if (!(recoveredValue218 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                        }
                        int recoveredValue219 = (recoveredValue203 > 17179869182L ? 1 : recoveredValue203 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue219 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                        }
                        int recoveredValue220 = 3;
                        recoveredValue222 = (int)(recoveredValue220);
                        break joinrecoveredValue208;
                     }
                  }
                  }
                  int recoveredValue223 = 0;
                  long recoveredValue225 = (long)(recoveredValue25);
                  long recoveredValue226 = (long)(recoveredValue203);
                  int recoveredValue227 = (int)(recoveredValue223);
                  long recoveredValue228 = (long)(recoveredValue203);
                  long recoveredValue249;
                  long recoveredValue250;
                  int recoveredValue251;
                  loopExitrecoveredValue224: {
            looprecoveredValue229: while (true) {
                     int recoveredValue230 = (recoveredValue228 > 0L ? 1 : recoveredValue228 == 0L ? 0 : -1);
                     if (recoveredValue230 <= 0) {
                        recoveredValue249 = (long)(recoveredValue225);
            recoveredValue250 = (long)(recoveredValue226);
            recoveredValue251 = (int)(recoveredValue227);
                        break loopExitrecoveredValue224;
                     } else {
                        java.lang.Integer recoveredValue232 = java.lang.Integer.valueOf((int)(255));
                        long recoveredValue233 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue232), (int)(9));
                        long recoveredValue234 = (recoveredValue226 & recoveredValue233);
                        int recoveredValue235 = (recoveredValue222 - recoveredValue227);
                        int recoveredValue236 = (recoveredValue235 << 3);
                        int recoveredValue237 = recoveredValue227 + (1);
                        long recoveredValue238 = (recoveredValue234 << recoveredValue236);
                        long recoveredValue239 = (recoveredValue225 | recoveredValue238);
                        long recoveredValue240 = recoveredValue239;
                        java.lang.Integer recoveredValue241 = java.lang.Integer.valueOf((int)(256));
                        long recoveredValue242 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue241), (int)(9));
                        long recoveredValue243 = (recoveredValue226 / recoveredValue242);
                        long recoveredValue244 = recoveredValue243;
                        long recoveredValue245 = (long)(recoveredValue240);
                        long recoveredValue246 = (long)(recoveredValue244);
                        int recoveredValue247 = (int)(recoveredValue237);
                        long recoveredValue248 = (long)(recoveredValue243);
                        recoveredValue225 = recoveredValue245;
                        recoveredValue226 = recoveredValue246;
                        recoveredValue227 = recoveredValue247;
                        recoveredValue228 = recoveredValue248;
                        continue looprecoveredValue229;
                     }
                  }
                  }
                  recoveredValue254 = (long)(recoveredValue249);
         recoveredValue255 = (long)(recoveredValue250);
         recoveredValue256 = (int)(recoveredValue222);
         recoveredValue257 = (int)(recoveredValue251);
                  break tryExitrecoveredValue204;
               } catch (java.lang.RuntimeException recoveredValue253) {
                  return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
               }
               }
               int recoveredValue258 = recoveredValue256 + (1);
               long recoveredValue259 = (long)(recoveredValue254);
               long recoveredValue260 = (long)(recoveredValue255);
               int recoveredValue261 = (int)(recoveredValue258);
               int recoveredValue262 = (int)(recoveredValue258);
               recoveredValue25 = recoveredValue259;
               recoveredValue26 = recoveredValue260;
               recoveredValue27 = recoveredValue261;
               recoveredValue28 = recoveredValue262;
               continue looprecoveredValue29;
         
               }
               return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
         
         
               }
               long recoveredValue264 = (long)(recoveredValue119);
               int recoveredValue265 = (int)(recoveredValue121);
               int recoveredValue266 = (int)(1);
               long recoveredValue294;
               loopExitrecoveredValue263: {
         looprecoveredValue267: while (true) {
                  long recoveredValue288;
                  tryExitrecoveredValue268: {
            tryExitrecoveredValue269: {
            tryExitrecoveredValue270: {
            try {
                     int recoveredValue271 = ((java.lang.String)(recoveredValue120)).length();
                     if (recoveredValue266 >= recoveredValue271) {
                        
                        break tryExitrecoveredValue270;
                     } else {
                        char recoveredValue273 = ((java.lang.String)(recoveredValue120)).charAt((int)(recoveredValue265));
                        if (48 > recoveredValue273) {
                           
                           break tryExitrecoveredValue268;
                        } else {
                           char recoveredValue275 = ((java.lang.String)(recoveredValue120)).charAt((int)(recoveredValue265));
                           if (recoveredValue275 > 55) {
                              
                              break tryExitrecoveredValue268;
                           } else {
                              long recoveredValue277 = (recoveredValue264 << 3);
                              char recoveredValue278 = ((java.lang.String)(recoveredValue120)).charAt((int)(recoveredValue265));
                              java.lang.Character recoveredValue279 = java.lang.Character.valueOf((char)(recoveredValue278));
                              long recoveredValue280 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue279), (int)(4));
                              long recoveredValue281 = (recoveredValue277 + recoveredValue280);
                              java.lang.Character recoveredValue282 = java.lang.Character.valueOf((char)((char)(48)));
                              long recoveredValue283 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue282), (int)(4));
                              long recoveredValue284 = (recoveredValue281 - recoveredValue283);
                              long recoveredValue285 = recoveredValue284;
                              recoveredValue288 = (long)(recoveredValue285);
                              break tryExitrecoveredValue269;
                           }
                        }
                     }
                  } catch (java.lang.RuntimeException recoveredValue287) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  recoveredValue294 = (long)(recoveredValue264);
                  break loopExitrecoveredValue263;
            
                  }
                  int recoveredValue290 = recoveredValue265 + (1);
                  long recoveredValue291 = (long)(recoveredValue288);
                  int recoveredValue292 = (int)(recoveredValue290);
                  int recoveredValue293 = (int)(recoveredValue290);
                  recoveredValue264 = recoveredValue291;
                  recoveredValue265 = recoveredValue292;
                  recoveredValue266 = recoveredValue293;
                  continue looprecoveredValue267;
            
                  }
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               long recoveredValue345;
               long recoveredValue346;
               int recoveredValue347;
               int recoveredValue348;
               tryExitrecoveredValue295: {
         try {
                  com.spire.presentation.packages.sprvvja recoveredValue296 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
                  int recoveredValue297 = ((com.spire.presentation.packages.sprvvja)(recoveredValue296)).spr_u2031__u2013_();
                  int recoveredValue298 = (recoveredValue297 - 1);
                  int recoveredValue313;
                  joinrecoveredValue299: {
            if (recoveredValue27 != recoveredValue298) {
                     int recoveredValue300 = (recoveredValue294 > 256L ? 1 : recoveredValue294 == 256L ? 0 : -1);
                     if (!(recoveredValue300 < 0)) {
                        return (com.spire.presentation.packages.sprdyia)(null);
                     }
                     recoveredValue313 = (int)(recoveredValue27);
                     break joinrecoveredValue299;
                  } else {
                     if (recoveredValue27 == 0) {
                        int recoveredValue302 = (recoveredValue294 > 17179869182L ? 1 : recoveredValue294 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue302 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue303 = 3;
                        recoveredValue313 = (int)(recoveredValue303);
                        break joinrecoveredValue299;
                     } else {
                        int recoveredValue305 = (3 - recoveredValue27);
                        int recoveredValue306 = (recoveredValue305 * 8);
                        int recoveredValue307 = (256 << recoveredValue306);
                        long recoveredValue308 = (long)(recoveredValue307);
                        int recoveredValue309 = (recoveredValue294 > recoveredValue308 ? 1 : recoveredValue294 == recoveredValue308 ? 0 : -1);
                        if (!(recoveredValue309 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue310 = (recoveredValue294 > 17179869182L ? 1 : recoveredValue294 == 17179869182L ? 0 : -1);
                        if (!(recoveredValue310 <= 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        int recoveredValue311 = 3;
                        recoveredValue313 = (int)(recoveredValue311);
                        break joinrecoveredValue299;
                     }
                  }
                  }
                  int recoveredValue314 = 0;
                  long recoveredValue316 = (long)(recoveredValue25);
                  long recoveredValue317 = (long)(recoveredValue294);
                  int recoveredValue318 = (int)(recoveredValue314);
                  long recoveredValue319 = (long)(recoveredValue294);
                  long recoveredValue340;
                  long recoveredValue341;
                  int recoveredValue342;
                  loopExitrecoveredValue315: {
            looprecoveredValue320: while (true) {
                     int recoveredValue321 = (recoveredValue319 > 0L ? 1 : recoveredValue319 == 0L ? 0 : -1);
                     if (recoveredValue321 <= 0) {
                        recoveredValue340 = (long)(recoveredValue316);
            recoveredValue341 = (long)(recoveredValue317);
            recoveredValue342 = (int)(recoveredValue318);
                        break loopExitrecoveredValue315;
                     } else {
                        java.lang.Integer recoveredValue323 = java.lang.Integer.valueOf((int)(255));
                        long recoveredValue324 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue323), (int)(9));
                        long recoveredValue325 = (recoveredValue317 & recoveredValue324);
                        int recoveredValue326 = (recoveredValue313 - recoveredValue318);
                        int recoveredValue327 = (recoveredValue326 << 3);
                        int recoveredValue328 = recoveredValue318 + (1);
                        long recoveredValue329 = (recoveredValue325 << recoveredValue327);
                        long recoveredValue330 = (recoveredValue316 | recoveredValue329);
                        long recoveredValue331 = recoveredValue330;
                        java.lang.Integer recoveredValue332 = java.lang.Integer.valueOf((int)(256));
                        long recoveredValue333 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue332), (int)(9));
                        long recoveredValue334 = (recoveredValue317 / recoveredValue333);
                        long recoveredValue335 = recoveredValue334;
                        long recoveredValue336 = (long)(recoveredValue331);
                        long recoveredValue337 = (long)(recoveredValue335);
                        int recoveredValue338 = (int)(recoveredValue328);
                        long recoveredValue339 = (long)(recoveredValue334);
                        recoveredValue316 = recoveredValue336;
                        recoveredValue317 = recoveredValue337;
                        recoveredValue318 = recoveredValue338;
                        recoveredValue319 = recoveredValue339;
                        continue looprecoveredValue320;
                     }
                  }
                  }
                  recoveredValue345 = (long)(recoveredValue340);
         recoveredValue346 = (long)(recoveredValue341);
         recoveredValue347 = (int)(recoveredValue313);
         recoveredValue348 = (int)(recoveredValue342);
                  break tryExitrecoveredValue295;
               } catch (java.lang.RuntimeException recoveredValue344) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               int recoveredValue349 = recoveredValue347 + (1);
               long recoveredValue350 = (long)(recoveredValue345);
               long recoveredValue351 = (long)(recoveredValue346);
               int recoveredValue352 = (int)(recoveredValue349);
               int recoveredValue353 = (int)(recoveredValue349);
               recoveredValue25 = recoveredValue350;
               recoveredValue26 = recoveredValue351;
               recoveredValue27 = recoveredValue352;
               recoveredValue28 = recoveredValue353;
               continue looprecoveredValue29;
            }
            }
            try {
               com.spire.presentation.packages.sprdyia recoveredValue358 = new com.spire.presentation.packages.sprdyia((long)(recoveredValue354));
               return (com.spire.presentation.packages.sprdyia)(recoveredValue358);
            } catch (java.lang.RuntimeException recoveredValue359) {
               return (com.spire.presentation.packages.sprdyia)(null);
            }
         }
      } else {
         int recoveredValue360 = (recoveredValue1 + 1);
         java.lang.String recoveredValue361 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue360));
         char[] recoveredValue362 = new char[1];
         recoveredValue362[0] = (char)(46);
         java.lang.String[] recoveredValue363 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue361), (char[])(recoveredValue362));
         java.lang.String[] recoveredValue364 = recoveredValue363;
         com.spire.presentation.packages.sprvvja recoveredValue365 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue363));
         int recoveredValue366 = ((com.spire.presentation.packages.sprvvja)(recoveredValue365)).spr_u2031__u2013_();
         if (recoveredValue366 <= 0) {
            java.lang.String recoveredValue367 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0), (int)(recoveredValue1));
            java.lang.String recoveredValue368 = recoveredValue367;
            int recoveredValue369 = ((java.lang.String)(recoveredValue368)).length();
            if (recoveredValue369 == 0) {
               return (com.spire.presentation.packages.sprdyia)(null);
            } else {
               int recoveredValue370 = ((java.lang.String)(recoveredValue368)).length();
               int recoveredValue371 = (recoveredValue370 - 1);
               char recoveredValue372 = ((java.lang.String)(recoveredValue368)).charAt((int)(recoveredValue371));
               if (!(recoveredValue372 != 46)) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               char[] recoveredValue373 = new char[1];
               recoveredValue373[0] = (char)(46);
               java.lang.String[] recoveredValue374 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue368), (char[])(recoveredValue373));
               java.lang.String[] recoveredValue375 = recoveredValue374;
               com.spire.presentation.packages.sprvvja recoveredValue376 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue374));
               int recoveredValue377 = ((com.spire.presentation.packages.sprvvja)(recoveredValue376)).spr_u2031__u2013_();
               if (!(recoveredValue377 <= 4)) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               long recoveredValue388;
               long recoveredValue389;
               int recoveredValue390;
               tryExitrecoveredValue378: {
         try {
                  java.lang.Integer recoveredValue379 = java.lang.Integer.valueOf((int)(0));
                  long recoveredValue380 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue379), (int)(9));
                  long recoveredValue381 = recoveredValue380;
                  java.lang.Integer recoveredValue382 = java.lang.Integer.valueOf((int)(0));
                  long recoveredValue383 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue382), (int)(9));
                  long recoveredValue384 = recoveredValue383;
                  int recoveredValue385 = 0;
                  recoveredValue388 = (long)(recoveredValue381);
         recoveredValue389 = (long)(recoveredValue384);
         recoveredValue390 = (int)(recoveredValue385);
                  break tryExitrecoveredValue378;
               } catch (java.lang.RuntimeException recoveredValue387) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               long recoveredValue392 = (long)(recoveredValue388);
               long recoveredValue393 = (long)(recoveredValue389);
               int recoveredValue394 = (int)(recoveredValue390);
               int recoveredValue395 = (int)(0);
               long recoveredValue721;
               long recoveredValue722;
               int recoveredValue723;
               loopExitrecoveredValue391: {
         looprecoveredValue396: while (true) {
                  long recoveredValue486;
                  java.lang.String recoveredValue487;
                  int recoveredValue488;
                  java.lang.String recoveredValue489;
                  long recoveredValue490;
                  java.lang.String recoveredValue491;
                  tryExitrecoveredValue397: {
            tryExitrecoveredValue398: {
            tryExitrecoveredValue399: {
            tryExitrecoveredValue400: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue401 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue375));
                     int recoveredValue402 = ((com.spire.presentation.packages.sprvvja)(recoveredValue401)).spr_u2031__u2013_();
                     if (recoveredValue395 >= recoveredValue402) {
                        
                        break tryExitrecoveredValue400;
                     } else {
                        java.lang.String recoveredValue404 = recoveredValue375[recoveredValue394];
                        java.lang.String recoveredValue405 = recoveredValue404;
                        int recoveredValue406 = ((java.lang.String)(recoveredValue405)).length();
                        if (3 > recoveredValue406) {
                           int recoveredValue407 = ((java.lang.String)(recoveredValue405)).length();
                           if (!(recoveredValue407 != 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           char recoveredValue408 = ((java.lang.String)(recoveredValue405)).charAt((int)(0));
                           if (recoveredValue408 != 48) {
                              recoveredValue489 = (java.lang.String)(recoveredValue405);
                              break tryExitrecoveredValue398;
                           } else {
                              java.lang.Integer recoveredValue410 = java.lang.Integer.valueOf((int)(0));
                              long recoveredValue411 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue410), (int)(9));
                              long recoveredValue412 = recoveredValue411;
                              int recoveredValue413 = 1;
                              recoveredValue486 = (long)(recoveredValue412);
            recoveredValue487 = (java.lang.String)(recoveredValue405);
            recoveredValue488 = (int)(recoveredValue413);
                              break tryExitrecoveredValue397;
                           }
                        } else {
                           int recoveredValue415 = ((java.lang.String)(recoveredValue405)).length();
                           if (recoveredValue415 > 4) {
                              int recoveredValue416 = ((java.lang.String)(recoveredValue405)).length();
                              if (!(recoveredValue416 != 0)) {
                                 return (com.spire.presentation.packages.sprdyia)(null);
                              }
                              char recoveredValue417 = ((java.lang.String)(recoveredValue405)).charAt((int)(0));
                              if (recoveredValue417 != 48) {
                                 recoveredValue489 = (java.lang.String)(recoveredValue405);
                                 break tryExitrecoveredValue398;
                              } else {
                                 java.lang.Integer recoveredValue419 = java.lang.Integer.valueOf((int)(0));
                                 long recoveredValue420 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue419), (int)(9));
                                 long recoveredValue421 = recoveredValue420;
                                 int recoveredValue422 = 1;
                                 recoveredValue486 = (long)(recoveredValue421);
            recoveredValue487 = (java.lang.String)(recoveredValue405);
            recoveredValue488 = (int)(recoveredValue422);
                                 break tryExitrecoveredValue397;
                              }
                           } else {
                              char recoveredValue424 = ((java.lang.String)(recoveredValue405)).charAt((int)(0));
                              if (recoveredValue424 != 48) {
                                 int recoveredValue425 = ((java.lang.String)(recoveredValue405)).length();
                                 if (!(recoveredValue425 != 0)) {
                                    return (com.spire.presentation.packages.sprdyia)(null);
                                 }
                                 char recoveredValue426 = ((java.lang.String)(recoveredValue405)).charAt((int)(0));
                                 if (recoveredValue426 != 48) {
                                    recoveredValue489 = (java.lang.String)(recoveredValue405);
                                    break tryExitrecoveredValue398;
                                 } else {
                                    java.lang.Integer recoveredValue428 = java.lang.Integer.valueOf((int)(0));
                                    long recoveredValue429 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue428), (int)(9));
                                    long recoveredValue430 = recoveredValue429;
                                    int recoveredValue431 = 1;
                                    recoveredValue486 = (long)(recoveredValue430);
            recoveredValue487 = (java.lang.String)(recoveredValue405);
            recoveredValue488 = (int)(recoveredValue431);
                                    break tryExitrecoveredValue397;
                                 }
                              } else {
                                 char recoveredValue433 = ((java.lang.String)(recoveredValue405)).charAt((int)(1));
                                 if (recoveredValue433 == 120) {
                                    int recoveredValue434 = ((java.lang.String)(recoveredValue405)).length();
                                    if (recoveredValue434 != 3) {
                                       char recoveredValue435 = ((java.lang.String)(recoveredValue405)).charAt((int)(2));
                                       int recoveredValue436 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue435));
                                       int recoveredValue437 = (recoveredValue436 << 4);
                                       char recoveredValue438 = ((java.lang.String)(recoveredValue405)).charAt((int)(3));
                                       int recoveredValue439 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue438));
                                       int recoveredValue440 = (recoveredValue437 | recoveredValue439);
                                       java.lang.Integer recoveredValue441 = java.lang.Integer.valueOf((int)(recoveredValue440));
                                       byte recoveredValue442 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue441), (int)(9));
                                       java.lang.Byte recoveredValue443 = java.lang.Byte.valueOf((byte)(recoveredValue442));
                                       long recoveredValue444 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue443), (int)(6));
                                       long recoveredValue445 = recoveredValue444;
                                       recoveredValue490 = (long)(recoveredValue445);
            recoveredValue491 = (java.lang.String)(recoveredValue405);
                                       break tryExitrecoveredValue399;
                                    } else {
                                       char recoveredValue447 = ((java.lang.String)(recoveredValue405)).charAt((int)(2));
                                       int recoveredValue448 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue447));
                                       java.lang.Integer recoveredValue449 = java.lang.Integer.valueOf((int)(recoveredValue448));
                                       byte recoveredValue450 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue449), (int)(9));
                                       java.lang.Byte recoveredValue451 = java.lang.Byte.valueOf((byte)(recoveredValue450));
                                       long recoveredValue452 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue451), (int)(6));
                                       long recoveredValue453 = recoveredValue452;
                                       recoveredValue490 = (long)(recoveredValue453);
            recoveredValue491 = (java.lang.String)(recoveredValue405);
                                       break tryExitrecoveredValue399;
                                    }
                                 } else {
                                    char recoveredValue455 = ((java.lang.String)(recoveredValue405)).charAt((int)(1));
                                    if (recoveredValue455 != 88) {
                                       int recoveredValue456 = ((java.lang.String)(recoveredValue405)).length();
                                       if (!(recoveredValue456 != 0)) {
                                          return (com.spire.presentation.packages.sprdyia)(null);
                                       }
                                       char recoveredValue457 = ((java.lang.String)(recoveredValue405)).charAt((int)(0));
                                       if (recoveredValue457 != 48) {
                                          recoveredValue489 = (java.lang.String)(recoveredValue405);
                                          break tryExitrecoveredValue398;
                                       } else {
                                          java.lang.Integer recoveredValue459 = java.lang.Integer.valueOf((int)(0));
                                          long recoveredValue460 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue459), (int)(9));
                                          long recoveredValue461 = recoveredValue460;
                                          int recoveredValue462 = 1;
                                          recoveredValue486 = (long)(recoveredValue461);
            recoveredValue487 = (java.lang.String)(recoveredValue405);
            recoveredValue488 = (int)(recoveredValue462);
                                          break tryExitrecoveredValue397;
                                       }
                                    } else {
                                       int recoveredValue464 = ((java.lang.String)(recoveredValue405)).length();
                                       if (recoveredValue464 != 3) {
                                          char recoveredValue465 = ((java.lang.String)(recoveredValue405)).charAt((int)(2));
                                          int recoveredValue466 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue465));
                                          int recoveredValue467 = (recoveredValue466 << 4);
                                          char recoveredValue468 = ((java.lang.String)(recoveredValue405)).charAt((int)(3));
                                          int recoveredValue469 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue468));
                                          int recoveredValue470 = (recoveredValue467 | recoveredValue469);
                                          java.lang.Integer recoveredValue471 = java.lang.Integer.valueOf((int)(recoveredValue470));
                                          byte recoveredValue472 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue471), (int)(9));
                                          java.lang.Byte recoveredValue473 = java.lang.Byte.valueOf((byte)(recoveredValue472));
                                          long recoveredValue474 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue473), (int)(6));
                                          long recoveredValue475 = recoveredValue474;
                                          recoveredValue490 = (long)(recoveredValue475);
            recoveredValue491 = (java.lang.String)(recoveredValue405);
                                          break tryExitrecoveredValue399;
                                       } else {
                                          char recoveredValue477 = ((java.lang.String)(recoveredValue405)).charAt((int)(2));
                                          int recoveredValue478 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue477));
                                          java.lang.Integer recoveredValue479 = java.lang.Integer.valueOf((int)(recoveredValue478));
                                          byte recoveredValue480 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue479), (int)(9));
                                          java.lang.Byte recoveredValue481 = java.lang.Byte.valueOf((byte)(recoveredValue480));
                                          long recoveredValue482 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue481), (int)(6));
                                          long recoveredValue483 = recoveredValue482;
                                          recoveredValue490 = (long)(recoveredValue483);
            recoveredValue491 = (java.lang.String)(recoveredValue405);
                                          break tryExitrecoveredValue399;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } catch (java.lang.RuntimeException recoveredValue485) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  recoveredValue721 = (long)(recoveredValue392);
         recoveredValue722 = (long)(recoveredValue393);
         recoveredValue723 = (int)(recoveredValue394);
                  break loopExitrecoveredValue391;
            
                  }
                  long recoveredValue543;
                  long recoveredValue544;
                  int recoveredValue545;
                  int recoveredValue546;
                  tryExitrecoveredValue493: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue494 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue375));
                     int recoveredValue495 = ((com.spire.presentation.packages.sprvvja)(recoveredValue494)).spr_u2031__u2013_();
                     int recoveredValue496 = (recoveredValue495 - 1);
                     int recoveredValue511;
                     joinrecoveredValue497: {
               if (recoveredValue394 != recoveredValue496) {
                        int recoveredValue498 = (recoveredValue490 > 256L ? 1 : recoveredValue490 == 256L ? 0 : -1);
                        if (!(recoveredValue498 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        recoveredValue511 = (int)(recoveredValue394);
                        break joinrecoveredValue497;
                     } else {
                        if (recoveredValue394 == 0) {
                           int recoveredValue500 = (recoveredValue490 > 17179869182L ? 1 : recoveredValue490 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue500 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue501 = 3;
                           recoveredValue511 = (int)(recoveredValue501);
                           break joinrecoveredValue497;
                        } else {
                           int recoveredValue503 = (3 - recoveredValue394);
                           int recoveredValue504 = (recoveredValue503 * 8);
                           int recoveredValue505 = (256 << recoveredValue504);
                           long recoveredValue506 = (long)(recoveredValue505);
                           int recoveredValue507 = (recoveredValue490 > recoveredValue506 ? 1 : recoveredValue490 == recoveredValue506 ? 0 : -1);
                           if (!(recoveredValue507 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue508 = (recoveredValue490 > 17179869182L ? 1 : recoveredValue490 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue508 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue509 = 3;
                           recoveredValue511 = (int)(recoveredValue509);
                           break joinrecoveredValue497;
                        }
                     }
                     }
                     int recoveredValue512 = 0;
                     long recoveredValue514 = (long)(recoveredValue392);
                     long recoveredValue515 = (long)(recoveredValue490);
                     int recoveredValue516 = (int)(recoveredValue512);
                     long recoveredValue517 = (long)(recoveredValue490);
                     long recoveredValue538;
                     long recoveredValue539;
                     int recoveredValue540;
                     loopExitrecoveredValue513: {
               looprecoveredValue518: while (true) {
                        int recoveredValue519 = (recoveredValue517 > 0L ? 1 : recoveredValue517 == 0L ? 0 : -1);
                        if (recoveredValue519 <= 0) {
                           recoveredValue538 = (long)(recoveredValue514);
               recoveredValue539 = (long)(recoveredValue515);
               recoveredValue540 = (int)(recoveredValue516);
                           break loopExitrecoveredValue513;
                        } else {
                           java.lang.Integer recoveredValue521 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue522 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue521), (int)(9));
                           long recoveredValue523 = (recoveredValue515 & recoveredValue522);
                           int recoveredValue524 = (recoveredValue511 - recoveredValue516);
                           int recoveredValue525 = (recoveredValue524 << 3);
                           int recoveredValue526 = recoveredValue516 + (1);
                           long recoveredValue527 = (recoveredValue523 << recoveredValue525);
                           long recoveredValue528 = (recoveredValue514 | recoveredValue527);
                           long recoveredValue529 = recoveredValue528;
                           java.lang.Integer recoveredValue530 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue531 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue530), (int)(9));
                           long recoveredValue532 = (recoveredValue515 / recoveredValue531);
                           long recoveredValue533 = recoveredValue532;
                           long recoveredValue534 = (long)(recoveredValue529);
                           long recoveredValue535 = (long)(recoveredValue533);
                           int recoveredValue536 = (int)(recoveredValue526);
                           long recoveredValue537 = (long)(recoveredValue532);
                           recoveredValue514 = recoveredValue534;
                           recoveredValue515 = recoveredValue535;
                           recoveredValue516 = recoveredValue536;
                           recoveredValue517 = recoveredValue537;
                           continue looprecoveredValue518;
                        }
                     }
                     }
                     recoveredValue543 = (long)(recoveredValue538);
            recoveredValue544 = (long)(recoveredValue539);
            recoveredValue545 = (int)(recoveredValue511);
            recoveredValue546 = (int)(recoveredValue540);
                     break tryExitrecoveredValue493;
                  } catch (java.lang.RuntimeException recoveredValue542) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  int recoveredValue547 = recoveredValue545 + (1);
                  long recoveredValue548 = (long)(recoveredValue543);
                  long recoveredValue549 = (long)(recoveredValue544);
                  int recoveredValue550 = (int)(recoveredValue547);
                  int recoveredValue551 = (int)(recoveredValue547);
                  recoveredValue392 = recoveredValue548;
                  recoveredValue393 = recoveredValue549;
                  recoveredValue394 = recoveredValue550;
                  recoveredValue395 = recoveredValue551;
                  continue looprecoveredValue396;
            
                  }
                  long recoveredValue567;
                  long[] recoveredValue568;
                  int recoveredValue569;
                  long recoveredValue570;
                  tryExitrecoveredValue552: {
            tryExitrecoveredValue553: {
            try {
                     long[] recoveredValue554 = new long[1];
                     recoveredValue554[0] = recoveredValue393;
                     long[] recoveredValue555 = recoveredValue554;
                     boolean recoveredValue556 = com.spire.presentation.packages.sprraja.spr_u222F__u215A_((java.lang.String)(recoveredValue489), (int)(0), (com.spire.presentation.packages.sprcta)(null), (long[])(recoveredValue555));
                     int recoveredValue560;
                     joinrecoveredValue557: {
               if ((recoveredValue556 ? 1 : 0) != 0) {
                        recoveredValue560 = (int)(0);
                        break joinrecoveredValue557;
                     } else {
                        recoveredValue560 = (int)(1);
                        break joinrecoveredValue557;
                     }
                     }
                     int recoveredValue561 = recoveredValue560;
                     long recoveredValue562 = recoveredValue555[0];
                     long recoveredValue563 = recoveredValue562;
                     if (!(recoveredValue561 == 0)) {
                        recoveredValue567 = (long)(recoveredValue563);
            recoveredValue568 = (long[])(recoveredValue555);
            recoveredValue569 = (int)(recoveredValue561);
                        break tryExitrecoveredValue552;
                     }
                     recoveredValue570 = (long)(recoveredValue563);
                     break tryExitrecoveredValue553;
                  } catch (java.lang.RuntimeException recoveredValue566) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  long recoveredValue621;
                  long recoveredValue622;
                  int recoveredValue623;
                  int recoveredValue624;
                  tryExitrecoveredValue571: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue572 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue375));
                     int recoveredValue573 = ((com.spire.presentation.packages.sprvvja)(recoveredValue572)).spr_u2031__u2013_();
                     int recoveredValue574 = (recoveredValue573 - 1);
                     int recoveredValue589;
                     joinrecoveredValue575: {
               if (recoveredValue394 != recoveredValue574) {
                        int recoveredValue576 = (recoveredValue570 > 256L ? 1 : recoveredValue570 == 256L ? 0 : -1);
                        if (!(recoveredValue576 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                        }
                        recoveredValue589 = (int)(recoveredValue394);
                        break joinrecoveredValue575;
                     } else {
                        if (recoveredValue394 == 0) {
                           int recoveredValue578 = (recoveredValue570 > 17179869182L ? 1 : recoveredValue570 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue578 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue579 = 3;
                           recoveredValue589 = (int)(recoveredValue579);
                           break joinrecoveredValue575;
                        } else {
                           int recoveredValue581 = (3 - recoveredValue394);
                           int recoveredValue582 = (recoveredValue581 * 8);
                           int recoveredValue583 = (256 << recoveredValue582);
                           long recoveredValue584 = (long)(recoveredValue583);
                           int recoveredValue585 = (recoveredValue570 > recoveredValue584 ? 1 : recoveredValue570 == recoveredValue584 ? 0 : -1);
                           if (!(recoveredValue585 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue586 = (recoveredValue570 > 17179869182L ? 1 : recoveredValue570 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue586 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue587 = 3;
                           recoveredValue589 = (int)(recoveredValue587);
                           break joinrecoveredValue575;
                        }
                     }
                     }
                     int recoveredValue590 = 0;
                     long recoveredValue592 = (long)(recoveredValue392);
                     long recoveredValue593 = (long)(recoveredValue570);
                     int recoveredValue594 = (int)(recoveredValue590);
                     long recoveredValue595 = (long)(recoveredValue570);
                     long recoveredValue616;
                     long recoveredValue617;
                     int recoveredValue618;
                     loopExitrecoveredValue591: {
               looprecoveredValue596: while (true) {
                        int recoveredValue597 = (recoveredValue595 > 0L ? 1 : recoveredValue595 == 0L ? 0 : -1);
                        if (recoveredValue597 <= 0) {
                           recoveredValue616 = (long)(recoveredValue592);
               recoveredValue617 = (long)(recoveredValue593);
               recoveredValue618 = (int)(recoveredValue594);
                           break loopExitrecoveredValue591;
                        } else {
                           java.lang.Integer recoveredValue599 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue600 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue599), (int)(9));
                           long recoveredValue601 = (recoveredValue593 & recoveredValue600);
                           int recoveredValue602 = (recoveredValue589 - recoveredValue594);
                           int recoveredValue603 = (recoveredValue602 << 3);
                           int recoveredValue604 = recoveredValue594 + (1);
                           long recoveredValue605 = (recoveredValue601 << recoveredValue603);
                           long recoveredValue606 = (recoveredValue592 | recoveredValue605);
                           long recoveredValue607 = recoveredValue606;
                           java.lang.Integer recoveredValue608 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue609 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue608), (int)(9));
                           long recoveredValue610 = (recoveredValue593 / recoveredValue609);
                           long recoveredValue611 = recoveredValue610;
                           long recoveredValue612 = (long)(recoveredValue607);
                           long recoveredValue613 = (long)(recoveredValue611);
                           int recoveredValue614 = (int)(recoveredValue604);
                           long recoveredValue615 = (long)(recoveredValue610);
                           recoveredValue592 = recoveredValue612;
                           recoveredValue593 = recoveredValue613;
                           recoveredValue594 = recoveredValue614;
                           recoveredValue595 = recoveredValue615;
                           continue looprecoveredValue596;
                        }
                     }
                     }
                     recoveredValue621 = (long)(recoveredValue616);
            recoveredValue622 = (long)(recoveredValue617);
            recoveredValue623 = (int)(recoveredValue589);
            recoveredValue624 = (int)(recoveredValue618);
                     break tryExitrecoveredValue571;
                  } catch (java.lang.RuntimeException recoveredValue620) {
                     return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                  }
                  }
                  int recoveredValue625 = recoveredValue623 + (1);
                  long recoveredValue626 = (long)(recoveredValue621);
                  long recoveredValue627 = (long)(recoveredValue622);
                  int recoveredValue628 = (int)(recoveredValue625);
                  int recoveredValue629 = (int)(recoveredValue625);
                  recoveredValue392 = recoveredValue626;
                  recoveredValue393 = recoveredValue627;
                  recoveredValue394 = recoveredValue628;
                  recoveredValue395 = recoveredValue629;
                  continue looprecoveredValue396;
            
                  }
                  return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
            
            
                  }
                  long recoveredValue631 = (long)(recoveredValue486);
                  int recoveredValue632 = (int)(recoveredValue488);
                  int recoveredValue633 = (int)(1);
                  long recoveredValue661;
                  loopExitrecoveredValue630: {
            looprecoveredValue634: while (true) {
                     long recoveredValue655;
                     tryExitrecoveredValue635: {
               tryExitrecoveredValue636: {
               tryExitrecoveredValue637: {
               try {
                        int recoveredValue638 = ((java.lang.String)(recoveredValue487)).length();
                        if (recoveredValue633 >= recoveredValue638) {
                           
                           break tryExitrecoveredValue637;
                        } else {
                           char recoveredValue640 = ((java.lang.String)(recoveredValue487)).charAt((int)(recoveredValue632));
                           if (48 > recoveredValue640) {
                              
                              break tryExitrecoveredValue635;
                           } else {
                              char recoveredValue642 = ((java.lang.String)(recoveredValue487)).charAt((int)(recoveredValue632));
                              if (recoveredValue642 > 55) {
                                 
                                 break tryExitrecoveredValue635;
                              } else {
                                 long recoveredValue644 = (recoveredValue631 << 3);
                                 char recoveredValue645 = ((java.lang.String)(recoveredValue487)).charAt((int)(recoveredValue632));
                                 java.lang.Character recoveredValue646 = java.lang.Character.valueOf((char)(recoveredValue645));
                                 long recoveredValue647 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue646), (int)(4));
                                 long recoveredValue648 = (recoveredValue644 + recoveredValue647);
                                 java.lang.Character recoveredValue649 = java.lang.Character.valueOf((char)((char)(48)));
                                 long recoveredValue650 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue649), (int)(4));
                                 long recoveredValue651 = (recoveredValue648 - recoveredValue650);
                                 long recoveredValue652 = recoveredValue651;
                                 recoveredValue655 = (long)(recoveredValue652);
                                 break tryExitrecoveredValue636;
                              }
                           }
                        }
                     } catch (java.lang.RuntimeException recoveredValue654) {
                        return (com.spire.presentation.packages.sprdyia)(null);
                     }
                     }
                     recoveredValue661 = (long)(recoveredValue631);
                     break loopExitrecoveredValue630;
               
                     }
                     int recoveredValue657 = recoveredValue632 + (1);
                     long recoveredValue658 = (long)(recoveredValue655);
                     int recoveredValue659 = (int)(recoveredValue657);
                     int recoveredValue660 = (int)(recoveredValue657);
                     recoveredValue631 = recoveredValue658;
                     recoveredValue632 = recoveredValue659;
                     recoveredValue633 = recoveredValue660;
                     continue looprecoveredValue634;
               
                     }
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  long recoveredValue712;
                  long recoveredValue713;
                  int recoveredValue714;
                  int recoveredValue715;
                  tryExitrecoveredValue662: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue663 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue375));
                     int recoveredValue664 = ((com.spire.presentation.packages.sprvvja)(recoveredValue663)).spr_u2031__u2013_();
                     int recoveredValue665 = (recoveredValue664 - 1);
                     int recoveredValue680;
                     joinrecoveredValue666: {
               if (recoveredValue394 != recoveredValue665) {
                        int recoveredValue667 = (recoveredValue661 > 256L ? 1 : recoveredValue661 == 256L ? 0 : -1);
                        if (!(recoveredValue667 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        recoveredValue680 = (int)(recoveredValue394);
                        break joinrecoveredValue666;
                     } else {
                        if (recoveredValue394 == 0) {
                           int recoveredValue669 = (recoveredValue661 > 17179869182L ? 1 : recoveredValue661 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue669 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue670 = 3;
                           recoveredValue680 = (int)(recoveredValue670);
                           break joinrecoveredValue666;
                        } else {
                           int recoveredValue672 = (3 - recoveredValue394);
                           int recoveredValue673 = (recoveredValue672 * 8);
                           int recoveredValue674 = (256 << recoveredValue673);
                           long recoveredValue675 = (long)(recoveredValue674);
                           int recoveredValue676 = (recoveredValue661 > recoveredValue675 ? 1 : recoveredValue661 == recoveredValue675 ? 0 : -1);
                           if (!(recoveredValue676 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue677 = (recoveredValue661 > 17179869182L ? 1 : recoveredValue661 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue677 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue678 = 3;
                           recoveredValue680 = (int)(recoveredValue678);
                           break joinrecoveredValue666;
                        }
                     }
                     }
                     int recoveredValue681 = 0;
                     long recoveredValue683 = (long)(recoveredValue392);
                     long recoveredValue684 = (long)(recoveredValue661);
                     int recoveredValue685 = (int)(recoveredValue681);
                     long recoveredValue686 = (long)(recoveredValue661);
                     long recoveredValue707;
                     long recoveredValue708;
                     int recoveredValue709;
                     loopExitrecoveredValue682: {
               looprecoveredValue687: while (true) {
                        int recoveredValue688 = (recoveredValue686 > 0L ? 1 : recoveredValue686 == 0L ? 0 : -1);
                        if (recoveredValue688 <= 0) {
                           recoveredValue707 = (long)(recoveredValue683);
               recoveredValue708 = (long)(recoveredValue684);
               recoveredValue709 = (int)(recoveredValue685);
                           break loopExitrecoveredValue682;
                        } else {
                           java.lang.Integer recoveredValue690 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue691 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue690), (int)(9));
                           long recoveredValue692 = (recoveredValue684 & recoveredValue691);
                           int recoveredValue693 = (recoveredValue680 - recoveredValue685);
                           int recoveredValue694 = (recoveredValue693 << 3);
                           int recoveredValue695 = recoveredValue685 + (1);
                           long recoveredValue696 = (recoveredValue692 << recoveredValue694);
                           long recoveredValue697 = (recoveredValue683 | recoveredValue696);
                           long recoveredValue698 = recoveredValue697;
                           java.lang.Integer recoveredValue699 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue700 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue699), (int)(9));
                           long recoveredValue701 = (recoveredValue684 / recoveredValue700);
                           long recoveredValue702 = recoveredValue701;
                           long recoveredValue703 = (long)(recoveredValue698);
                           long recoveredValue704 = (long)(recoveredValue702);
                           int recoveredValue705 = (int)(recoveredValue695);
                           long recoveredValue706 = (long)(recoveredValue701);
                           recoveredValue683 = recoveredValue703;
                           recoveredValue684 = recoveredValue704;
                           recoveredValue685 = recoveredValue705;
                           recoveredValue686 = recoveredValue706;
                           continue looprecoveredValue687;
                        }
                     }
                     }
                     recoveredValue712 = (long)(recoveredValue707);
            recoveredValue713 = (long)(recoveredValue708);
            recoveredValue714 = (int)(recoveredValue680);
            recoveredValue715 = (int)(recoveredValue709);
                     break tryExitrecoveredValue662;
                  } catch (java.lang.RuntimeException recoveredValue711) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  int recoveredValue716 = recoveredValue714 + (1);
                  long recoveredValue717 = (long)(recoveredValue712);
                  long recoveredValue718 = (long)(recoveredValue713);
                  int recoveredValue719 = (int)(recoveredValue716);
                  int recoveredValue720 = (int)(recoveredValue716);
                  recoveredValue392 = recoveredValue717;
                  recoveredValue393 = recoveredValue718;
                  recoveredValue394 = recoveredValue719;
                  recoveredValue395 = recoveredValue720;
                  continue looprecoveredValue396;
               }
               }
               try {
                  com.spire.presentation.packages.sprdyia recoveredValue725 = new com.spire.presentation.packages.sprdyia((long)(recoveredValue721));
                  return (com.spire.presentation.packages.sprdyia)(recoveredValue725);
               } catch (java.lang.RuntimeException recoveredValue726) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
            }
         } else {
            com.spire.presentation.packages.sprvvja recoveredValue727 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue364));
            int recoveredValue728 = ((com.spire.presentation.packages.sprvvja)(recoveredValue727)).spr_u2031__u2013_();
            int recoveredValue729 = (recoveredValue728 - 1);
            java.lang.String recoveredValue730 = recoveredValue364[recoveredValue729];
            java.lang.String recoveredValue731 = recoveredValue730;
            int recoveredValue732 = ((java.lang.String)(recoveredValue730)).length();
            if (!(recoveredValue732 != 0)) {
               return (com.spire.presentation.packages.sprdyia)(null);
            }
            int recoveredValue733 = 0;
            int recoveredValue735 = (int)(recoveredValue733);
            int recoveredValue736 = (int)(0);
            loopExitrecoveredValue734: {
      looprecoveredValue737: while (true) {
               int recoveredValue738 = ((java.lang.String)(recoveredValue731)).length();
               if (recoveredValue736 >= recoveredValue738) {
                  
                  break loopExitrecoveredValue734;
               } else {
                  char recoveredValue740 = ((java.lang.String)(recoveredValue731)).charAt((int)(recoveredValue735));
                  char recoveredValue741 = recoveredValue740;
                  boolean recoveredValue742 = com.spire.presentation.packages.sprspga.spr_u2512__u21C7_((char)(recoveredValue740));
                  if (!((recoveredValue742 ? 1 : 0) != 0)) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  int recoveredValue743 = recoveredValue735 + (1);
                  int recoveredValue744 = (int)(recoveredValue743);
                  int recoveredValue745 = (int)(recoveredValue743);
                  recoveredValue735 = recoveredValue744;
                  recoveredValue736 = recoveredValue745;
                  continue looprecoveredValue737;
               }
            }
            }
            java.lang.String recoveredValue746 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0), (int)(recoveredValue1));
            java.lang.String recoveredValue747 = recoveredValue746;
            int recoveredValue748 = ((java.lang.String)(recoveredValue747)).length();
            if (recoveredValue748 == 0) {
               return (com.spire.presentation.packages.sprdyia)(null);
            } else {
               int recoveredValue749 = ((java.lang.String)(recoveredValue747)).length();
               int recoveredValue750 = (recoveredValue749 - 1);
               char recoveredValue751 = ((java.lang.String)(recoveredValue747)).charAt((int)(recoveredValue750));
               if (!(recoveredValue751 != 46)) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               char[] recoveredValue752 = new char[1];
               recoveredValue752[0] = (char)(46);
               java.lang.String[] recoveredValue753 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue747), (char[])(recoveredValue752));
               java.lang.String[] recoveredValue754 = recoveredValue753;
               com.spire.presentation.packages.sprvvja recoveredValue755 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue753));
               int recoveredValue756 = ((com.spire.presentation.packages.sprvvja)(recoveredValue755)).spr_u2031__u2013_();
               if (!(recoveredValue756 <= 4)) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               long recoveredValue767;
               long recoveredValue768;
               int recoveredValue769;
               tryExitrecoveredValue757: {
         try {
                  java.lang.Integer recoveredValue758 = java.lang.Integer.valueOf((int)(0));
                  long recoveredValue759 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue758), (int)(9));
                  long recoveredValue760 = recoveredValue759;
                  java.lang.Integer recoveredValue761 = java.lang.Integer.valueOf((int)(0));
                  long recoveredValue762 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue761), (int)(9));
                  long recoveredValue763 = recoveredValue762;
                  int recoveredValue764 = 0;
                  recoveredValue767 = (long)(recoveredValue760);
         recoveredValue768 = (long)(recoveredValue763);
         recoveredValue769 = (int)(recoveredValue764);
                  break tryExitrecoveredValue757;
               } catch (java.lang.RuntimeException recoveredValue766) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
               }
               long recoveredValue771 = (long)(recoveredValue767);
               long recoveredValue772 = (long)(recoveredValue768);
               int recoveredValue773 = (int)(recoveredValue769);
               int recoveredValue774 = (int)(0);
               long recoveredValue1100;
               long recoveredValue1101;
               int recoveredValue1102;
               loopExitrecoveredValue770: {
         looprecoveredValue775: while (true) {
                  long recoveredValue865;
                  java.lang.String recoveredValue866;
                  int recoveredValue867;
                  java.lang.String recoveredValue868;
                  long recoveredValue869;
                  java.lang.String recoveredValue870;
                  tryExitrecoveredValue776: {
            tryExitrecoveredValue777: {
            tryExitrecoveredValue778: {
            tryExitrecoveredValue779: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue780 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue754));
                     int recoveredValue781 = ((com.spire.presentation.packages.sprvvja)(recoveredValue780)).spr_u2031__u2013_();
                     if (recoveredValue774 >= recoveredValue781) {
                        
                        break tryExitrecoveredValue779;
                     } else {
                        java.lang.String recoveredValue783 = recoveredValue754[recoveredValue773];
                        java.lang.String recoveredValue784 = recoveredValue783;
                        int recoveredValue785 = ((java.lang.String)(recoveredValue784)).length();
                        if (3 > recoveredValue785) {
                           int recoveredValue786 = ((java.lang.String)(recoveredValue784)).length();
                           if (!(recoveredValue786 != 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           char recoveredValue787 = ((java.lang.String)(recoveredValue784)).charAt((int)(0));
                           if (recoveredValue787 != 48) {
                              recoveredValue868 = (java.lang.String)(recoveredValue784);
                              break tryExitrecoveredValue777;
                           } else {
                              java.lang.Integer recoveredValue789 = java.lang.Integer.valueOf((int)(0));
                              long recoveredValue790 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue789), (int)(9));
                              long recoveredValue791 = recoveredValue790;
                              int recoveredValue792 = 1;
                              recoveredValue865 = (long)(recoveredValue791);
            recoveredValue866 = (java.lang.String)(recoveredValue784);
            recoveredValue867 = (int)(recoveredValue792);
                              break tryExitrecoveredValue776;
                           }
                        } else {
                           int recoveredValue794 = ((java.lang.String)(recoveredValue784)).length();
                           if (recoveredValue794 > 4) {
                              int recoveredValue795 = ((java.lang.String)(recoveredValue784)).length();
                              if (!(recoveredValue795 != 0)) {
                                 return (com.spire.presentation.packages.sprdyia)(null);
                              }
                              char recoveredValue796 = ((java.lang.String)(recoveredValue784)).charAt((int)(0));
                              if (recoveredValue796 != 48) {
                                 recoveredValue868 = (java.lang.String)(recoveredValue784);
                                 break tryExitrecoveredValue777;
                              } else {
                                 java.lang.Integer recoveredValue798 = java.lang.Integer.valueOf((int)(0));
                                 long recoveredValue799 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue798), (int)(9));
                                 long recoveredValue800 = recoveredValue799;
                                 int recoveredValue801 = 1;
                                 recoveredValue865 = (long)(recoveredValue800);
            recoveredValue866 = (java.lang.String)(recoveredValue784);
            recoveredValue867 = (int)(recoveredValue801);
                                 break tryExitrecoveredValue776;
                              }
                           } else {
                              char recoveredValue803 = ((java.lang.String)(recoveredValue784)).charAt((int)(0));
                              if (recoveredValue803 != 48) {
                                 int recoveredValue804 = ((java.lang.String)(recoveredValue784)).length();
                                 if (!(recoveredValue804 != 0)) {
                                    return (com.spire.presentation.packages.sprdyia)(null);
                                 }
                                 char recoveredValue805 = ((java.lang.String)(recoveredValue784)).charAt((int)(0));
                                 if (recoveredValue805 != 48) {
                                    recoveredValue868 = (java.lang.String)(recoveredValue784);
                                    break tryExitrecoveredValue777;
                                 } else {
                                    java.lang.Integer recoveredValue807 = java.lang.Integer.valueOf((int)(0));
                                    long recoveredValue808 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue807), (int)(9));
                                    long recoveredValue809 = recoveredValue808;
                                    int recoveredValue810 = 1;
                                    recoveredValue865 = (long)(recoveredValue809);
            recoveredValue866 = (java.lang.String)(recoveredValue784);
            recoveredValue867 = (int)(recoveredValue810);
                                    break tryExitrecoveredValue776;
                                 }
                              } else {
                                 char recoveredValue812 = ((java.lang.String)(recoveredValue784)).charAt((int)(1));
                                 if (recoveredValue812 == 120) {
                                    int recoveredValue813 = ((java.lang.String)(recoveredValue784)).length();
                                    if (recoveredValue813 != 3) {
                                       char recoveredValue814 = ((java.lang.String)(recoveredValue784)).charAt((int)(2));
                                       int recoveredValue815 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue814));
                                       int recoveredValue816 = (recoveredValue815 << 4);
                                       char recoveredValue817 = ((java.lang.String)(recoveredValue784)).charAt((int)(3));
                                       int recoveredValue818 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue817));
                                       int recoveredValue819 = (recoveredValue816 | recoveredValue818);
                                       java.lang.Integer recoveredValue820 = java.lang.Integer.valueOf((int)(recoveredValue819));
                                       byte recoveredValue821 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue820), (int)(9));
                                       java.lang.Byte recoveredValue822 = java.lang.Byte.valueOf((byte)(recoveredValue821));
                                       long recoveredValue823 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue822), (int)(6));
                                       long recoveredValue824 = recoveredValue823;
                                       recoveredValue869 = (long)(recoveredValue824);
            recoveredValue870 = (java.lang.String)(recoveredValue784);
                                       break tryExitrecoveredValue778;
                                    } else {
                                       char recoveredValue826 = ((java.lang.String)(recoveredValue784)).charAt((int)(2));
                                       int recoveredValue827 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue826));
                                       java.lang.Integer recoveredValue828 = java.lang.Integer.valueOf((int)(recoveredValue827));
                                       byte recoveredValue829 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue828), (int)(9));
                                       java.lang.Byte recoveredValue830 = java.lang.Byte.valueOf((byte)(recoveredValue829));
                                       long recoveredValue831 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue830), (int)(6));
                                       long recoveredValue832 = recoveredValue831;
                                       recoveredValue869 = (long)(recoveredValue832);
            recoveredValue870 = (java.lang.String)(recoveredValue784);
                                       break tryExitrecoveredValue778;
                                    }
                                 } else {
                                    char recoveredValue834 = ((java.lang.String)(recoveredValue784)).charAt((int)(1));
                                    if (recoveredValue834 != 88) {
                                       int recoveredValue835 = ((java.lang.String)(recoveredValue784)).length();
                                       if (!(recoveredValue835 != 0)) {
                                          return (com.spire.presentation.packages.sprdyia)(null);
                                       }
                                       char recoveredValue836 = ((java.lang.String)(recoveredValue784)).charAt((int)(0));
                                       if (recoveredValue836 != 48) {
                                          recoveredValue868 = (java.lang.String)(recoveredValue784);
                                          break tryExitrecoveredValue777;
                                       } else {
                                          java.lang.Integer recoveredValue838 = java.lang.Integer.valueOf((int)(0));
                                          long recoveredValue839 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue838), (int)(9));
                                          long recoveredValue840 = recoveredValue839;
                                          int recoveredValue841 = 1;
                                          recoveredValue865 = (long)(recoveredValue840);
            recoveredValue866 = (java.lang.String)(recoveredValue784);
            recoveredValue867 = (int)(recoveredValue841);
                                          break tryExitrecoveredValue776;
                                       }
                                    } else {
                                       int recoveredValue843 = ((java.lang.String)(recoveredValue784)).length();
                                       if (recoveredValue843 != 3) {
                                          char recoveredValue844 = ((java.lang.String)(recoveredValue784)).charAt((int)(2));
                                          int recoveredValue845 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue844));
                                          int recoveredValue846 = (recoveredValue845 << 4);
                                          char recoveredValue847 = ((java.lang.String)(recoveredValue784)).charAt((int)(3));
                                          int recoveredValue848 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue847));
                                          int recoveredValue849 = (recoveredValue846 | recoveredValue848);
                                          java.lang.Integer recoveredValue850 = java.lang.Integer.valueOf((int)(recoveredValue849));
                                          byte recoveredValue851 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue850), (int)(9));
                                          java.lang.Byte recoveredValue852 = java.lang.Byte.valueOf((byte)(recoveredValue851));
                                          long recoveredValue853 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue852), (int)(6));
                                          long recoveredValue854 = recoveredValue853;
                                          recoveredValue869 = (long)(recoveredValue854);
            recoveredValue870 = (java.lang.String)(recoveredValue784);
                                          break tryExitrecoveredValue778;
                                       } else {
                                          char recoveredValue856 = ((java.lang.String)(recoveredValue784)).charAt((int)(2));
                                          int recoveredValue857 = com.spire.presentation.packages.sprspga.spr_u2527__u2023__uFEFF__u2014_((char)(recoveredValue856));
                                          java.lang.Integer recoveredValue858 = java.lang.Integer.valueOf((int)(recoveredValue857));
                                          byte recoveredValue859 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue858), (int)(9));
                                          java.lang.Byte recoveredValue860 = java.lang.Byte.valueOf((byte)(recoveredValue859));
                                          long recoveredValue861 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue860), (int)(6));
                                          long recoveredValue862 = recoveredValue861;
                                          recoveredValue869 = (long)(recoveredValue862);
            recoveredValue870 = (java.lang.String)(recoveredValue784);
                                          break tryExitrecoveredValue778;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } catch (java.lang.RuntimeException recoveredValue864) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  recoveredValue1100 = (long)(recoveredValue771);
         recoveredValue1101 = (long)(recoveredValue772);
         recoveredValue1102 = (int)(recoveredValue773);
                  break loopExitrecoveredValue770;
            
                  }
                  long recoveredValue922;
                  long recoveredValue923;
                  int recoveredValue924;
                  int recoveredValue925;
                  tryExitrecoveredValue872: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue873 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue754));
                     int recoveredValue874 = ((com.spire.presentation.packages.sprvvja)(recoveredValue873)).spr_u2031__u2013_();
                     int recoveredValue875 = (recoveredValue874 - 1);
                     int recoveredValue890;
                     joinrecoveredValue876: {
               if (recoveredValue773 != recoveredValue875) {
                        int recoveredValue877 = (recoveredValue869 > 256L ? 1 : recoveredValue869 == 256L ? 0 : -1);
                        if (!(recoveredValue877 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        recoveredValue890 = (int)(recoveredValue773);
                        break joinrecoveredValue876;
                     } else {
                        if (recoveredValue773 == 0) {
                           int recoveredValue879 = (recoveredValue869 > 17179869182L ? 1 : recoveredValue869 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue879 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue880 = 3;
                           recoveredValue890 = (int)(recoveredValue880);
                           break joinrecoveredValue876;
                        } else {
                           int recoveredValue882 = (3 - recoveredValue773);
                           int recoveredValue883 = (recoveredValue882 * 8);
                           int recoveredValue884 = (256 << recoveredValue883);
                           long recoveredValue885 = (long)(recoveredValue884);
                           int recoveredValue886 = (recoveredValue869 > recoveredValue885 ? 1 : recoveredValue869 == recoveredValue885 ? 0 : -1);
                           if (!(recoveredValue886 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue887 = (recoveredValue869 > 17179869182L ? 1 : recoveredValue869 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue887 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue888 = 3;
                           recoveredValue890 = (int)(recoveredValue888);
                           break joinrecoveredValue876;
                        }
                     }
                     }
                     int recoveredValue891 = 0;
                     long recoveredValue893 = (long)(recoveredValue771);
                     long recoveredValue894 = (long)(recoveredValue869);
                     int recoveredValue895 = (int)(recoveredValue891);
                     long recoveredValue896 = (long)(recoveredValue869);
                     long recoveredValue917;
                     long recoveredValue918;
                     int recoveredValue919;
                     loopExitrecoveredValue892: {
               looprecoveredValue897: while (true) {
                        int recoveredValue898 = (recoveredValue896 > 0L ? 1 : recoveredValue896 == 0L ? 0 : -1);
                        if (recoveredValue898 <= 0) {
                           recoveredValue917 = (long)(recoveredValue893);
               recoveredValue918 = (long)(recoveredValue894);
               recoveredValue919 = (int)(recoveredValue895);
                           break loopExitrecoveredValue892;
                        } else {
                           java.lang.Integer recoveredValue900 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue901 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue900), (int)(9));
                           long recoveredValue902 = (recoveredValue894 & recoveredValue901);
                           int recoveredValue903 = (recoveredValue890 - recoveredValue895);
                           int recoveredValue904 = (recoveredValue903 << 3);
                           int recoveredValue905 = recoveredValue895 + (1);
                           long recoveredValue906 = (recoveredValue902 << recoveredValue904);
                           long recoveredValue907 = (recoveredValue893 | recoveredValue906);
                           long recoveredValue908 = recoveredValue907;
                           java.lang.Integer recoveredValue909 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue910 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue909), (int)(9));
                           long recoveredValue911 = (recoveredValue894 / recoveredValue910);
                           long recoveredValue912 = recoveredValue911;
                           long recoveredValue913 = (long)(recoveredValue908);
                           long recoveredValue914 = (long)(recoveredValue912);
                           int recoveredValue915 = (int)(recoveredValue905);
                           long recoveredValue916 = (long)(recoveredValue911);
                           recoveredValue893 = recoveredValue913;
                           recoveredValue894 = recoveredValue914;
                           recoveredValue895 = recoveredValue915;
                           recoveredValue896 = recoveredValue916;
                           continue looprecoveredValue897;
                        }
                     }
                     }
                     recoveredValue922 = (long)(recoveredValue917);
            recoveredValue923 = (long)(recoveredValue918);
            recoveredValue924 = (int)(recoveredValue890);
            recoveredValue925 = (int)(recoveredValue919);
                     break tryExitrecoveredValue872;
                  } catch (java.lang.RuntimeException recoveredValue921) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  int recoveredValue926 = recoveredValue924 + (1);
                  long recoveredValue927 = (long)(recoveredValue922);
                  long recoveredValue928 = (long)(recoveredValue923);
                  int recoveredValue929 = (int)(recoveredValue926);
                  int recoveredValue930 = (int)(recoveredValue926);
                  recoveredValue771 = recoveredValue927;
                  recoveredValue772 = recoveredValue928;
                  recoveredValue773 = recoveredValue929;
                  recoveredValue774 = recoveredValue930;
                  continue looprecoveredValue775;
            
                  }
                  long recoveredValue946;
                  long[] recoveredValue947;
                  int recoveredValue948;
                  long recoveredValue949;
                  tryExitrecoveredValue931: {
            tryExitrecoveredValue932: {
            try {
                     long[] recoveredValue933 = new long[1];
                     recoveredValue933[0] = recoveredValue772;
                     long[] recoveredValue934 = recoveredValue933;
                     boolean recoveredValue935 = com.spire.presentation.packages.sprraja.spr_u222F__u215A_((java.lang.String)(recoveredValue868), (int)(0), (com.spire.presentation.packages.sprcta)(null), (long[])(recoveredValue934));
                     int recoveredValue939;
                     joinrecoveredValue936: {
               if ((recoveredValue935 ? 1 : 0) != 0) {
                        recoveredValue939 = (int)(0);
                        break joinrecoveredValue936;
                     } else {
                        recoveredValue939 = (int)(1);
                        break joinrecoveredValue936;
                     }
                     }
                     int recoveredValue940 = recoveredValue939;
                     long recoveredValue941 = recoveredValue934[0];
                     long recoveredValue942 = recoveredValue941;
                     if (!(recoveredValue940 == 0)) {
                        recoveredValue946 = (long)(recoveredValue942);
            recoveredValue947 = (long[])(recoveredValue934);
            recoveredValue948 = (int)(recoveredValue940);
                        break tryExitrecoveredValue931;
                     }
                     recoveredValue949 = (long)(recoveredValue942);
                     break tryExitrecoveredValue932;
                  } catch (java.lang.RuntimeException recoveredValue945) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  long recoveredValue1000;
                  long recoveredValue1001;
                  int recoveredValue1002;
                  int recoveredValue1003;
                  tryExitrecoveredValue950: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue951 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue754));
                     int recoveredValue952 = ((com.spire.presentation.packages.sprvvja)(recoveredValue951)).spr_u2031__u2013_();
                     int recoveredValue953 = (recoveredValue952 - 1);
                     int recoveredValue968;
                     joinrecoveredValue954: {
               if (recoveredValue773 != recoveredValue953) {
                        int recoveredValue955 = (recoveredValue949 > 256L ? 1 : recoveredValue949 == 256L ? 0 : -1);
                        if (!(recoveredValue955 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                        }
                        recoveredValue968 = (int)(recoveredValue773);
                        break joinrecoveredValue954;
                     } else {
                        if (recoveredValue773 == 0) {
                           int recoveredValue957 = (recoveredValue949 > 17179869182L ? 1 : recoveredValue949 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue957 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue958 = 3;
                           recoveredValue968 = (int)(recoveredValue958);
                           break joinrecoveredValue954;
                        } else {
                           int recoveredValue960 = (3 - recoveredValue773);
                           int recoveredValue961 = (recoveredValue960 * 8);
                           int recoveredValue962 = (256 << recoveredValue961);
                           long recoveredValue963 = (long)(recoveredValue962);
                           int recoveredValue964 = (recoveredValue949 > recoveredValue963 ? 1 : recoveredValue949 == recoveredValue963 ? 0 : -1);
                           if (!(recoveredValue964 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue965 = (recoveredValue949 > 17179869182L ? 1 : recoveredValue949 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue965 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                           }
                           int recoveredValue966 = 3;
                           recoveredValue968 = (int)(recoveredValue966);
                           break joinrecoveredValue954;
                        }
                     }
                     }
                     int recoveredValue969 = 0;
                     long recoveredValue971 = (long)(recoveredValue771);
                     long recoveredValue972 = (long)(recoveredValue949);
                     int recoveredValue973 = (int)(recoveredValue969);
                     long recoveredValue974 = (long)(recoveredValue949);
                     long recoveredValue995;
                     long recoveredValue996;
                     int recoveredValue997;
                     loopExitrecoveredValue970: {
               looprecoveredValue975: while (true) {
                        int recoveredValue976 = (recoveredValue974 > 0L ? 1 : recoveredValue974 == 0L ? 0 : -1);
                        if (recoveredValue976 <= 0) {
                           recoveredValue995 = (long)(recoveredValue971);
               recoveredValue996 = (long)(recoveredValue972);
               recoveredValue997 = (int)(recoveredValue973);
                           break loopExitrecoveredValue970;
                        } else {
                           java.lang.Integer recoveredValue978 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue979 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue978), (int)(9));
                           long recoveredValue980 = (recoveredValue972 & recoveredValue979);
                           int recoveredValue981 = (recoveredValue968 - recoveredValue973);
                           int recoveredValue982 = (recoveredValue981 << 3);
                           int recoveredValue983 = recoveredValue973 + (1);
                           long recoveredValue984 = (recoveredValue980 << recoveredValue982);
                           long recoveredValue985 = (recoveredValue971 | recoveredValue984);
                           long recoveredValue986 = recoveredValue985;
                           java.lang.Integer recoveredValue987 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue988 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue987), (int)(9));
                           long recoveredValue989 = (recoveredValue972 / recoveredValue988);
                           long recoveredValue990 = recoveredValue989;
                           long recoveredValue991 = (long)(recoveredValue986);
                           long recoveredValue992 = (long)(recoveredValue990);
                           int recoveredValue993 = (int)(recoveredValue983);
                           long recoveredValue994 = (long)(recoveredValue989);
                           recoveredValue971 = recoveredValue991;
                           recoveredValue972 = recoveredValue992;
                           recoveredValue973 = recoveredValue993;
                           recoveredValue974 = recoveredValue994;
                           continue looprecoveredValue975;
                        }
                     }
                     }
                     recoveredValue1000 = (long)(recoveredValue995);
            recoveredValue1001 = (long)(recoveredValue996);
            recoveredValue1002 = (int)(recoveredValue968);
            recoveredValue1003 = (int)(recoveredValue997);
                     break tryExitrecoveredValue950;
                  } catch (java.lang.RuntimeException recoveredValue999) {
                     return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
                  }
                  }
                  int recoveredValue1004 = recoveredValue1002 + (1);
                  long recoveredValue1005 = (long)(recoveredValue1000);
                  long recoveredValue1006 = (long)(recoveredValue1001);
                  int recoveredValue1007 = (int)(recoveredValue1004);
                  int recoveredValue1008 = (int)(recoveredValue1004);
                  recoveredValue771 = recoveredValue1005;
                  recoveredValue772 = recoveredValue1006;
                  recoveredValue773 = recoveredValue1007;
                  recoveredValue774 = recoveredValue1008;
                  continue looprecoveredValue775;
            
                  }
                  return (com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia)(null));
            
            
                  }
                  long recoveredValue1010 = (long)(recoveredValue865);
                  int recoveredValue1011 = (int)(recoveredValue867);
                  int recoveredValue1012 = (int)(1);
                  long recoveredValue1040;
                  loopExitrecoveredValue1009: {
            looprecoveredValue1013: while (true) {
                     long recoveredValue1034;
                     tryExitrecoveredValue1014: {
               tryExitrecoveredValue1015: {
               tryExitrecoveredValue1016: {
               try {
                        int recoveredValue1017 = ((java.lang.String)(recoveredValue866)).length();
                        if (recoveredValue1012 >= recoveredValue1017) {
                           
                           break tryExitrecoveredValue1016;
                        } else {
                           char recoveredValue1019 = ((java.lang.String)(recoveredValue866)).charAt((int)(recoveredValue1011));
                           if (48 > recoveredValue1019) {
                              
                              break tryExitrecoveredValue1014;
                           } else {
                              char recoveredValue1021 = ((java.lang.String)(recoveredValue866)).charAt((int)(recoveredValue1011));
                              if (recoveredValue1021 > 55) {
                                 
                                 break tryExitrecoveredValue1014;
                              } else {
                                 long recoveredValue1023 = (recoveredValue1010 << 3);
                                 char recoveredValue1024 = ((java.lang.String)(recoveredValue866)).charAt((int)(recoveredValue1011));
                                 java.lang.Character recoveredValue1025 = java.lang.Character.valueOf((char)(recoveredValue1024));
                                 long recoveredValue1026 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue1025), (int)(4));
                                 long recoveredValue1027 = (recoveredValue1023 + recoveredValue1026);
                                 java.lang.Character recoveredValue1028 = java.lang.Character.valueOf((char)((char)(48)));
                                 long recoveredValue1029 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue1028), (int)(4));
                                 long recoveredValue1030 = (recoveredValue1027 - recoveredValue1029);
                                 long recoveredValue1031 = recoveredValue1030;
                                 recoveredValue1034 = (long)(recoveredValue1031);
                                 break tryExitrecoveredValue1015;
                              }
                           }
                        }
                     } catch (java.lang.RuntimeException recoveredValue1033) {
                        return (com.spire.presentation.packages.sprdyia)(null);
                     }
                     }
                     recoveredValue1040 = (long)(recoveredValue1010);
                     break loopExitrecoveredValue1009;
               
                     }
                     int recoveredValue1036 = recoveredValue1011 + (1);
                     long recoveredValue1037 = (long)(recoveredValue1034);
                     int recoveredValue1038 = (int)(recoveredValue1036);
                     int recoveredValue1039 = (int)(recoveredValue1036);
                     recoveredValue1010 = recoveredValue1037;
                     recoveredValue1011 = recoveredValue1038;
                     recoveredValue1012 = recoveredValue1039;
                     continue looprecoveredValue1013;
               
                     }
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  long recoveredValue1091;
                  long recoveredValue1092;
                  int recoveredValue1093;
                  int recoveredValue1094;
                  tryExitrecoveredValue1041: {
            try {
                     com.spire.presentation.packages.sprvvja recoveredValue1042 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue754));
                     int recoveredValue1043 = ((com.spire.presentation.packages.sprvvja)(recoveredValue1042)).spr_u2031__u2013_();
                     int recoveredValue1044 = (recoveredValue1043 - 1);
                     int recoveredValue1059;
                     joinrecoveredValue1045: {
               if (recoveredValue773 != recoveredValue1044) {
                        int recoveredValue1046 = (recoveredValue1040 > 256L ? 1 : recoveredValue1040 == 256L ? 0 : -1);
                        if (!(recoveredValue1046 < 0)) {
                           return (com.spire.presentation.packages.sprdyia)(null);
                        }
                        recoveredValue1059 = (int)(recoveredValue773);
                        break joinrecoveredValue1045;
                     } else {
                        if (recoveredValue773 == 0) {
                           int recoveredValue1048 = (recoveredValue1040 > 17179869182L ? 1 : recoveredValue1040 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue1048 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue1049 = 3;
                           recoveredValue1059 = (int)(recoveredValue1049);
                           break joinrecoveredValue1045;
                        } else {
                           int recoveredValue1051 = (3 - recoveredValue773);
                           int recoveredValue1052 = (recoveredValue1051 * 8);
                           int recoveredValue1053 = (256 << recoveredValue1052);
                           long recoveredValue1054 = (long)(recoveredValue1053);
                           int recoveredValue1055 = (recoveredValue1040 > recoveredValue1054 ? 1 : recoveredValue1040 == recoveredValue1054 ? 0 : -1);
                           if (!(recoveredValue1055 < 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue1056 = (recoveredValue1040 > 17179869182L ? 1 : recoveredValue1040 == 17179869182L ? 0 : -1);
                           if (!(recoveredValue1056 <= 0)) {
                              return (com.spire.presentation.packages.sprdyia)(null);
                           }
                           int recoveredValue1057 = 3;
                           recoveredValue1059 = (int)(recoveredValue1057);
                           break joinrecoveredValue1045;
                        }
                     }
                     }
                     int recoveredValue1060 = 0;
                     long recoveredValue1062 = (long)(recoveredValue771);
                     long recoveredValue1063 = (long)(recoveredValue1040);
                     int recoveredValue1064 = (int)(recoveredValue1060);
                     long recoveredValue1065 = (long)(recoveredValue1040);
                     long recoveredValue1086;
                     long recoveredValue1087;
                     int recoveredValue1088;
                     loopExitrecoveredValue1061: {
               looprecoveredValue1066: while (true) {
                        int recoveredValue1067 = (recoveredValue1065 > 0L ? 1 : recoveredValue1065 == 0L ? 0 : -1);
                        if (recoveredValue1067 <= 0) {
                           recoveredValue1086 = (long)(recoveredValue1062);
               recoveredValue1087 = (long)(recoveredValue1063);
               recoveredValue1088 = (int)(recoveredValue1064);
                           break loopExitrecoveredValue1061;
                        } else {
                           java.lang.Integer recoveredValue1069 = java.lang.Integer.valueOf((int)(255));
                           long recoveredValue1070 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue1069), (int)(9));
                           long recoveredValue1071 = (recoveredValue1063 & recoveredValue1070);
                           int recoveredValue1072 = (recoveredValue1059 - recoveredValue1064);
                           int recoveredValue1073 = (recoveredValue1072 << 3);
                           int recoveredValue1074 = recoveredValue1064 + (1);
                           long recoveredValue1075 = (recoveredValue1071 << recoveredValue1073);
                           long recoveredValue1076 = (recoveredValue1062 | recoveredValue1075);
                           long recoveredValue1077 = recoveredValue1076;
                           java.lang.Integer recoveredValue1078 = java.lang.Integer.valueOf((int)(256));
                           long recoveredValue1079 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue1078), (int)(9));
                           long recoveredValue1080 = (recoveredValue1063 / recoveredValue1079);
                           long recoveredValue1081 = recoveredValue1080;
                           long recoveredValue1082 = (long)(recoveredValue1077);
                           long recoveredValue1083 = (long)(recoveredValue1081);
                           int recoveredValue1084 = (int)(recoveredValue1074);
                           long recoveredValue1085 = (long)(recoveredValue1080);
                           recoveredValue1062 = recoveredValue1082;
                           recoveredValue1063 = recoveredValue1083;
                           recoveredValue1064 = recoveredValue1084;
                           recoveredValue1065 = recoveredValue1085;
                           continue looprecoveredValue1066;
                        }
                     }
                     }
                     recoveredValue1091 = (long)(recoveredValue1086);
            recoveredValue1092 = (long)(recoveredValue1087);
            recoveredValue1093 = (int)(recoveredValue1059);
            recoveredValue1094 = (int)(recoveredValue1088);
                     break tryExitrecoveredValue1041;
                  } catch (java.lang.RuntimeException recoveredValue1090) {
                     return (com.spire.presentation.packages.sprdyia)(null);
                  }
                  }
                  int recoveredValue1095 = recoveredValue1093 + (1);
                  long recoveredValue1096 = (long)(recoveredValue1091);
                  long recoveredValue1097 = (long)(recoveredValue1092);
                  int recoveredValue1098 = (int)(recoveredValue1095);
                  int recoveredValue1099 = (int)(recoveredValue1095);
                  recoveredValue771 = recoveredValue1096;
                  recoveredValue772 = recoveredValue1097;
                  recoveredValue773 = recoveredValue1098;
                  recoveredValue774 = recoveredValue1099;
                  continue looprecoveredValue775;
               }
               }
               try {
                  com.spire.presentation.packages.sprdyia recoveredValue1104 = new com.spire.presentation.packages.sprdyia((long)(recoveredValue1100));
                  return (com.spire.presentation.packages.sprdyia)(recoveredValue1104);
               } catch (java.lang.RuntimeException recoveredValue1105) {
                  return (com.spire.presentation.packages.sprdyia)(null);
               }
            }
         }
      }
   }
}
