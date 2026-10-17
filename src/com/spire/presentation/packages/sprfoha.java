package com.spire.presentation.packages;

import java.math.BigInteger;

@sprrsa
public class sprfoha extends sprdyp<sprfoha> implements Comparable<sprfoha> {
   public static final long spr_u2019_ = 600000000L;
   private long spr_u00B6_;
   public static final long spr_u201C_ = 10000L;
   public static sprfoha spr_u2018_ = new sprfoha(Long.MAX_VALUE);
   public static final long spr_u2020_ = 10000000L;
   public static final long spr_u2026_ = 36000000000L;
   public static final long spr_u203C_ = 864000000000L;
   public static sprfoha spr_u201D_ = new sprfoha(0L);
   public static sprfoha spr_u2031_ = new sprfoha(Long.MIN_VALUE);

   @Override
   public int compareTo(sprfoha value) { return spr_u25A4__u21C7__uFEFF__u2014_(this, value); }

   @Override
   public void spr_uFEFF__u2014__u252F_(sprfoha value) { value.spr_u00B6_ = this.spr_u00B6_; }

   private static sprfoha spr_u2449__u21C7__uFEFF__u2014_(double value, long unit) {
      return new sprfoha((long)(value * (double)unit));
   }

   public static boolean spr_u2514__u21C7__uFEFF__u2014_/* $VF was: spr└⇇﻿— */(int i, int j, int k, int l, int i1, boolean j1, long[] along) {
      long i2;
      boolean flag1;
      label50: {
         int k1 = j * 3600;
         int l1 = k * 60;
         i2 = ((k1 + l1 + l) * 1000L + i1) * 10000L;
         along[0] = 0L;
         boolean flag = false;
         if (i > 0) {
            long j2 = 864000000000L * i;
            if (i2 < 0L) {
               long k2 = i2;
               i2 += j2;
               flag = k2 > i2;
            } else {
               flag = (i2 += j2) < 0L;
            }
         } else if (i < 0) {
            long l2 = 864000000000L * i;
            if (i2 <= 0L) {
               flag = (i2 += l2) > 0L;
               flag1 = flag;
               break label50;
            }

            long i3 = i2;
            flag = (i2 += l2) > i3;
         }

         flag1 = flag;
      }

      if (flag1) {
         if (j1) {
            throw new sprawja(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("M:|rm;t7j\"x<9;jrm=vr{;~rv 9&v=9!t3u>7"));
         } else {
            return false;
         }
      } else {
         along[0] = i2;
         return true;
      }
   }

   public static sprfoha spr_u2021__u21C7__uFEFF__u2014_/* $VF was: spr‡⇇﻿— */(double d0) {
      return spr_u2449__u21C7__uFEFF__u2014_/* $VF was: spr⑉⇇﻿— */(d0, 864000000000L);
   }

      public static int spr_u25A4__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 >= 0)) {
         return (int)(-1);
      }
      long recoveredValue3 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
      long recoveredValue4 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
      int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
      if (!(recoveredValue5 <= 0)) {
         return (int)(1);
      }
      return (int)(0);
   }


   public static long spr_u2504__u21C7__uFEFF__u2014_/* $VF was: spr┄⇇﻿— */(sprfoha sprfoha) {
      return sprfoha == null ? 0L : sprfoha.spr_u00B6_;
   }

   public sprfoha spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprfoha sprfoha = new sprfoha();
      this.spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(sprfoha);
      return sprfoha;
   }

   public int spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */() {
      return (int)(this.spr_u00B6_ % 864000000000L / 36000000000L);
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha(14);
      if (this.spr_u00B6_ < 0L) {
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('-');
      }

      if (this.spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */() != 0) {
         sprghha.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(Math.abs(this.spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */()));
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
      }

      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
         sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(this.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()), sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("+a"))
      );
      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(':');
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
         sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(this.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */()), sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016+"))
      );
      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(':');
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
         sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(Math.abs(this.spr_u252C__u201D_/* $VF was: spr┬” */()), sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("+a"))
      );
      int i = (int)Math.abs(this.spr_u00B6_ % 10000000L);
      if (i != 0) {
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(i, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016.")));
      }

      return sprghha.toString();
   }

      public static boolean spr_u2328__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
         long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
         int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
         if (!(recoveredValue2 < 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public sprfoha spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      if (this.spr_u00B6_ == spr_u2031_.spr_u00B6_) {
         throw new sprskia(
            sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";;\u0006 O\u0007\u0006>\n\u0000\u001f2\u0001s\u00192\u0003&\ns\u0006 O\u001e\u0006=92\u0003&\ns\u000e=\u000bs\f2\u0001=\u0000'O1\ns\u00016\b2\u001b6\u000b}"
            )
         );
      } else {
         return new sprfoha(-this.spr_u00B6_);
      }
   }

   public sprfoha spr_u215A__u21C7__uFEFF__u2014_/* $VF was: spr⅚⇇﻿— */(sprfoha sprfoha) {
      BigInteger biginteger;
      if ((biginteger = BigInteger.valueOf(sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */()).add(BigInteger.valueOf(this.spr_u00B6_)))
            .compareTo(BigInteger.valueOf(Long.MAX_VALUE))
         > 0) {
         throw new sprskia(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000|!l>m;w59&p?|!i3wrp!9&v=90p57"));
      } else {
         return new sprfoha(biginteger.longValue());
      }
   }

   public sprfoha() {
   }

   public static sprfoha spr_u2042__u21C6__uFEFF__u2014_/* $VF was: spr⁂⇆﻿— */(long i) {
      return new sprfoha(i);
   }

   public sprfoha(int i, int j, int k) {
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = this.spr_u00B6_;
      long[] along = along1;
      spr_u2514__u21C7__uFEFF__u2014_/* $VF was: spr└⇇﻿— */(0, i, j, k, 0, true, along);
      this.spr_u00B6_ = along[0];
   }

   public double spr_u21AE__u21C7__uFEFF__u2014_/* $VF was: spr↮⇇﻿— */() {
      return this.spr_u00B6_ / 6.0E8;
   }

   public sprfoha(int i, int j, int k, int l, int i1) {
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = this.spr_u00B6_;
      long[] along = along1;
      spr_u2514__u21C7__uFEFF__u2014_/* $VF was: spr└⇇﻿— */(i, j, k, l, i1, true, along);
      this.spr_u00B6_ = along[0];
   }

      public static com.spire.presentation.packages.sprfoha spr_u2524__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return (com.spire.presentation.packages.sprfoha)(null);
      } else {
         if (!(arg1 != null)) {
            return (com.spire.presentation.packages.sprfoha)(null);
         }
         com.spire.presentation.packages.sprfoha recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprfoha recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u2507__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprfoha)(recoveredValue0));
         return (com.spire.presentation.packages.sprfoha)(recoveredValue1);
      }
   }


   public sprfoha spr_u2019__u21C7__uFEFF__u2014_/* $VF was: spr’⇇﻿— */() {
      BigInteger biginteger;
      if ((biginteger = BigInteger.valueOf(this.spr_u00B6_).abs()).compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0
         && biginteger.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0) {
         return new sprfoha(biginteger.longValue());
      } else {
         throw new sprskia(
            sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0007:\u001cs;:\u00026<#\u000e=O%\u000e?\u001a6O:\u001cs\":\u0001\u0005\u000e?\u001a6O \u0000s\u0016<\u001as\f2\u0001=\u0000'O4\n'O'\u00076O7\u001a!\u000e'\u0006<\u0001}"
            )
         );
      }
   }

   public static sprfoha spr_u322E__u20DE__u21C7__uFEFF__u2014_/* $VF was: spr㈮⃞⇇﻿— */(sprfoha sprfoha) {
      return sprfoha;
   }

   public int spr_u2509__u21C7__uFEFF__u2014_/* $VF was: spr┉⇇﻿— */(sprfoha sprfoha) {
      return sprfoha == null ? 1 : spr_u25A4__u21C7__uFEFF__u2014_/* $VF was: spr▤⇇﻿— */(this.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprfoha.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public double spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */() {
      return this.spr_u00B6_ / 10000.0;
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprfoha) ? false : this.spr_u00B6_ == ((sprfoha)object).spr_u00B6_;
   }

      public static boolean spr_u2583__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
         long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
         int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
         if (!(recoveredValue2 <= 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public double spr_u232C__u21C7__uFEFF__u2014_/* $VF was: spr⌬⇇﻿— */() {
      return this.spr_u00B6_ / 3.6E10;
   }

      public static boolean spr_u2446__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprfoha spr_u00B6__u21C6__uFEFF__u2014_/* $VF was: spr¶⇆﻿— */(double d0) {
      return spr_u2449__u21C7__uFEFF__u2014_/* $VF was: spr⑉⇇﻿— */(d0, 10000000L);
   }

      public static boolean spr_u00A7__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 == 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static boolean spr_u2513__u21C6__uFEFF__u2014_/* $VF was: spr┓⇆﻿— */(String s, sprfoha[] asprfoha) {
      if (s == null) {
         spr_u201D_.spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(asprfoha[0]);
         return false;
      } else {
         return new spranha(s).spr_u250E__u21C6__uFEFF__u2014_/* $VF was: spr┎⇆﻿— */(true, asprfoha);
      }
   }

   public sprfoha(long i) {
      this.spr_u00B6_ = i;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public static sprfoha spr_u253E__u21C7__uFEFF__u2014_/* $VF was: spr┾⇇﻿— */(sprfoha sprfoha) {
      return sprfoha.spr_u00AE__u2030_/* $VF was: spr®‰ */();
   }

   public double spr_u258D__u21C7__uFEFF__u2014_/* $VF was: spr▍⇇﻿— */() {
      return this.spr_u00B6_ / 1.0E7;
   }

      public static boolean spr_u00AC__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprfoha spr_u252F__u21C7__uFEFF__u2014_/* $VF was: spr┯⇇﻿— */(double d0) {
      return spr_u2449__u21C7__uFEFF__u2014_/* $VF was: spr⑉⇇﻿— */(d0, 10000L);
   }

      public static com.spire.presentation.packages.sprfoha spr_u2013__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return (com.spire.presentation.packages.sprfoha)(null);
      } else {
         if (!(arg1 != null)) {
            return (com.spire.presentation.packages.sprfoha)(null);
         }
         com.spire.presentation.packages.sprfoha recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprfoha recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u215A__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprfoha)(recoveredValue0));
         return (com.spire.presentation.packages.sprfoha)(recoveredValue1);
      }
   }


   public sprfoha spr_u2507__u21C7__uFEFF__u2014_/* $VF was: spr┇⇇﻿— */(sprfoha sprfoha) {
      BigInteger biginteger;
      if ((biginteger = BigInteger.valueOf(this.spr_u00B6_).subtract(BigInteger.valueOf(sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */())))
            .compareTo(BigInteger.valueOf(Long.MIN_VALUE))
         < 0) {
         throw new sprskia(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("=6\u001c&\u0003'\u0006=\bs\u001b:\u00026\u001c#\u000e=O:\u001cs\u001b<\u0000s\r:\b}"));
      } else {
         return new sprfoha(biginteger.longValue());
      }
   }

   public int spr_u252C__u201D_/* $VF was: spr┬” */() {
      return (int)(this.spr_u00B6_ % 600000000L / 10000000L);
   }

   public sprfoha(int i, int j, int k, int l) {
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = this.spr_u00B6_;
      long[] along = along1;
      spr_u2514__u21C7__uFEFF__u2014_/* $VF was: spr└⇇﻿— */(i, j, k, l, 0, true, along);
      this.spr_u00B6_ = along[0];
   }

      public static boolean spr_u232E__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
         long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
         int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
         if (!(recoveredValue2 >= 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public long spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */() {
      return (int)(this.spr_u00B6_ / 864000000000L);
   }

   public static sprfoha spr_u2513__u21C7__uFEFF__u2014_/* $VF was: spr┓⇇﻿— */(double d0) {
      return spr_u2449__u21C7__uFEFF__u2014_/* $VF was: spr⑉⇇﻿— */(d0, 36000000000L);
   }

      public static boolean spr_u2022__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprfoha arg0, com.spire.presentation.packages.sprfoha arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         long recoveredValue0 = ((com.spire.presentation.packages.sprfoha)(arg0)).spr_u00B6_;
         long recoveredValue1 = ((com.spire.presentation.packages.sprfoha)(arg1)).spr_u00B6_;
         int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
         if (!(recoveredValue2 > 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public boolean spr_u2557__u21C7__uFEFF__u2014_/* $VF was: spr╗⇇﻿— */(sprfoha sprfoha) {
      return sprfoha == null ? false : sprfoha.spr_u00B6_ == this.spr_u00B6_;
   }

   public static sprfoha spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         throw new sprkyja("s");
      }

      sprfoha sprfoha = new sprfoha();
      spranha spranha = new spranha(s);
      sprfoha[] asprfoha1 = new sprfoha[1];
      boolean flag = true;
      asprfoha1[0] = sprfoha;
      sprfoha[] asprfoha = asprfoha1;
      spranha.spr_u250E__u21C6__uFEFF__u2014_/* $VF was: spr┎⇆﻿— */(false, asprfoha);
      asprfoha[0].spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(sprfoha);
      return sprfoha;
   }

   public void spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(sprfoha sprfoha) {
      sprfoha.spr_u00B6_ = this.spr_u00B6_;
   }

   public static sprfoha spr_u2503__u21C6__uFEFF__u2014_/* $VF was: spr┃⇆﻿— */(double d0) {
      return spr_u2449__u21C7__uFEFF__u2014_/* $VF was: spr⑉⇇﻿— */(d0, 600000000L);
   }

   public static sprfoha spr_u222C__u21C6__uFEFF__u2014_/* $VF was: spr∬⇆﻿— */(long i) {
      return new sprfoha(i);
   }

   public double spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */() {
      return this.spr_u00B6_ / 8.64E11;
   }

   public static double spr_u253D__u21C7__uFEFF__u2014_/* $VF was: spr┽⇇﻿— */(sprfoha sprfoha) {
      return sprfoha == null ? 0.0 : sprfoha.spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */();
   }

   public int spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */() {
      return (int)(this.spr_u00B6_ % 36000000000L / 600000000L);
   }

   public int spr_u00A7__u21C6__uFEFF__u2014_/* $VF was: spr§⇆﻿— */() {
      return (int)(this.spr_u00B6_ % 10000000L / 10000L);
   }

   @Override
   public int hashCode() {
      return sprraja.spr_u25A4__u21A0__uFEFF__u2014_/* $VF was: spr▤↠﻿— */(this.spr_u00B6_);
   }
}
