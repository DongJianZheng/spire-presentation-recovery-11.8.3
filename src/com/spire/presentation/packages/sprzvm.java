package com.spire.presentation.packages;


import com.spire.presentation.packages.spravr;
import com.spire.presentation.packages.sprdan;
import com.spire.presentation.packages.sprddn;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprjpfa;
import com.spire.presentation.packages.sprken;
import com.spire.presentation.packages.sprlcn;
import com.spire.presentation.packages.sprovm;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprqdn;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtzja;
import com.spire.presentation.packages.sprvwm;
@sprtea
public class sprzvm implements Cloneable {
   private boolean spr_u203B_;
   private int spr_u00A7_;
   private boolean spr_u2046_;
   private boolean spr_u2122_;
   private int spr_u2021_;
   private static final int spr_u2022_ = 255;
   private long spr_u00AE_;
   private sprddn spr_u00A9_;
   private String spr_u2019_;
   private long spr_u00B6_;
   private spreen spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_ = 8;
   private short spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_ = 5;
   private long spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 2;
      int k1 = 4 << 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static spreen spr_u2511__u2502_/* $VF was: spr┑│ */(spreen spreen) {
      if (spreen == null) {
         return null;
      }

      spreen spreenx = spreen;
      long i = spreen.spr_u25A6_/* $VF was: spr▦ */();
      sprpdja sprpdja = new sprpdja((int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      char c0 = '耀';
      byte[] abyte1 = new byte[32768];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      while ((j = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, c0)) != 0) {
         spreenx = spreen;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, j);
      }

      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      return sprpdja;
   }

   public spreen spr_u2514__u232C_/* $VF was: spr└⌬ */() {
      try {
         if (this.spr_u203B_) {
            this.spr_u2545__u2502_/* $VF was: spr╅│ */();
         }

         return this.spr_u201C_;
      } catch (Exception exception) {
         return new sprpdja();
      }
   }

   public void spr_u2026__u2503_/* $VF was: spr…┃ */(String s) {
      if (s != null && s.length() != 0) {
         this.spr_u2019_ = s;
      } else {
         throw new IllegalArgumentException(
            sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0018\u000e\u0018\u0011\u001c\b\u001c\u000eY\u0012\u0018\u0011\u001cFY5\r\u0019\u00142\u0018\u0011\u001c")
         );
      }
   }

   @sprtea
   public sprzvm spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprzvm sprzvm = (sprzvm)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprzvm.spr_u201C_ = spr_u2511__u2502_/* $VF was: spr┑│ */(this.spr_u201C_);
      return sprzvm;
   }

   public int spr_u250B__u2502_/* $VF was: spr┋│ */() {
      return this.spr_u2020_;
   }

   public sprzvm() {
      this.spr_u215D__u2122_/* $VF was: spr⅝™ */();
   }

   public void spr_u215E__u2501_/* $VF was: spr⅞━ */(spreen spreen, boolean i) {
      if (this.spr_u201C_ != null && this.spr_u2122_) {
         this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u2122_ = (boolean)i;
      this.spr_u201C_ = spreen;
      this.spr_u2103__u2501_/* $VF was: spr℃━ */();
      this.spr_u00B6_ = spreen != null ? spreen.spr_u2031__u2013_/* $VF was: spr‱– */() : 0L;
   }

   @sprtea
   public void spr_u2583__u2502_(com.spire.presentation.packages.spreen arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(33639248));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue0), (int)(0), (int)(4));
      byte[] recoveredValue1 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)((short)(45)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(2));
      byte[] recoveredValue2 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)((short)(20)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue2), (int)(0), (int)(2));
      short recoveredValue3 = this.spr_u2026_;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue3));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue4), (int)(0), (int)(2));
      int recoveredValue5 = this.spr_u2020_;
      short recoveredValue6 = (short)(recoveredValue5);
      byte[] recoveredValue7 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue6));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue7), (int)(0), (int)(2));
      com.spire.presentation.packages.sprgtja recoveredValue8 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
      int recoveredValue9 = this.spr_u2328__u2502_((com.spire.presentation.packages.sprgtja)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      byte[] recoveredValue11 = new byte[4];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue10 & 255);
      byte recoveredValue14 = (byte)(recoveredValue13);
      recoveredValue12[0] = recoveredValue14;
      int recoveredValue15 = (recoveredValue10 & 65280);
      int recoveredValue16 = (recoveredValue15 >> 8);
      byte recoveredValue17 = (byte)(recoveredValue16);
      recoveredValue12[1] = recoveredValue17;
      int recoveredValue18 = (recoveredValue10 & 16711680);
      int recoveredValue19 = (recoveredValue18 >> 16);
      byte recoveredValue20 = (byte)(recoveredValue19);
      recoveredValue12[2] = recoveredValue20;
      long recoveredValue21 = (long)(recoveredValue10);
      long recoveredValue22 = (recoveredValue21 & 4278190080L);
      long recoveredValue23 = (recoveredValue22 >> 24);
      int recoveredValue24 = (int)(recoveredValue23);
      byte recoveredValue25 = (byte)(recoveredValue24);
      recoveredValue12[3] = recoveredValue25;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue12), (int)(0), (int)(4));
      long recoveredValue26 = this.spr_u203C_;
      byte[] recoveredValue27 = com.spire.presentation.packages.sprtzja.spr_u2243__u2447__uFEFF__u2014_((long)(recoveredValue26));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue27), (int)(0), (int)(4));
      long recoveredValue28 = this.spr_u00AE_;
      int recoveredValue29 = (int)(recoveredValue28);
      byte[] recoveredValue30 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue29));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue30), (int)(0), (int)(4));
      long recoveredValue31 = this.spr_u00B6_;
      int recoveredValue32 = (int)(recoveredValue31);
      byte[] recoveredValue33 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue32));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue33), (int)(0), (int)(4));
      short recoveredValue34 = this.spr_u2026_;
      int recoveredValue35 = (recoveredValue34 & 2048);
      if (recoveredValue35 == 0) {
         com.spire.presentation.packages.sprszca recoveredValue36 = com.spire.presentation.packages.sprszca.spr_u2592__u2534_();
         com.spire.presentation.packages.sprszca recoveredValue37 = recoveredValue36;
         java.lang.String recoveredValue38 = this.spr_u2019_;
         byte[] recoveredValue39 = ((com.spire.presentation.packages.sprszca)(recoveredValue37)).spr_u2557__u2513_((java.lang.String)(recoveredValue38));
         byte[] recoveredValue40 = recoveredValue39;
         int recoveredValue41 = recoveredValue40.length;
         short recoveredValue42 = (short)(recoveredValue41);
         byte[] recoveredValue43 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue42));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue43), (int)(0), (int)(2));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         int recoveredValue44 = this.spr_u2021_;
         byte[] recoveredValue45 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue44));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue45), (int)(0), (int)(4));
         int recoveredValue46 = this.spr_u00A7_;
         byte[] recoveredValue47 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue46));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue47), (int)(0), (int)(4));
         java.lang.String recoveredValue48 = this.spr_u2019_;
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sprszca)(recoveredValue37)).spr_u2557__u2513_((java.lang.String)(recoveredValue48));
         byte[] recoveredValue50 = recoveredValue49;
         int recoveredValue51 = recoveredValue50.length;
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue50), (int)(0), (int)(recoveredValue51));
         return;
      } else {
         com.spire.presentation.packages.sprszca recoveredValue52 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
         com.spire.presentation.packages.sprszca recoveredValue53 = recoveredValue52;
         java.lang.String recoveredValue54 = this.spr_u2019_;
         byte[] recoveredValue55 = ((com.spire.presentation.packages.sprszca)(recoveredValue53)).spr_u2557__u2513_((java.lang.String)(recoveredValue54));
         byte[] recoveredValue56 = recoveredValue55;
         int recoveredValue57 = recoveredValue56.length;
         short recoveredValue58 = (short)(recoveredValue57);
         byte[] recoveredValue59 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue58));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue59), (int)(0), (int)(2));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
         int recoveredValue60 = this.spr_u2021_;
         byte[] recoveredValue61 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue60));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue61), (int)(0), (int)(4));
         int recoveredValue62 = this.spr_u00A7_;
         byte[] recoveredValue63 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue62));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue63), (int)(0), (int)(4));
         java.lang.String recoveredValue64 = this.spr_u2019_;
         byte[] recoveredValue65 = ((com.spire.presentation.packages.sprszca)(recoveredValue53)).spr_u2557__u2513_((java.lang.String)(recoveredValue64));
         byte[] recoveredValue66 = recoveredValue65;
         int recoveredValue67 = recoveredValue66.length;
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue66), (int)(0), (int)(recoveredValue67));
         return;
      }
   }

   public int spr_u2042__u2502_/* $VF was: spr⁂│ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u2154__u2501_(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue1 = (recoveredValue0 + 4L);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue1));
      com.spire.presentation.packages.sprddn recoveredValue2 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue3 = ((com.spire.presentation.packages.sprddn)(recoveredValue2)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.sprddn recoveredValue4 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue5 = ((com.spire.presentation.packages.sprddn)(recoveredValue4)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u2020_ = recoveredValue5;
      this.spr_u203B_ = ((1 & 1) != 0);
      long recoveredValue6 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue7 = (recoveredValue6 + 4L);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue7));
      com.spire.presentation.packages.sprddn recoveredValue8 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue9 = ((com.spire.presentation.packages.sprddn)(recoveredValue8)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      long recoveredValue10 = (long)(recoveredValue9);
      long recoveredValue11 = (recoveredValue10 & 4294967295L);
      this.spr_u203C_ = recoveredValue11;
      com.spire.presentation.packages.sprddn recoveredValue12 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue13 = ((com.spire.presentation.packages.sprddn)(recoveredValue12)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      long recoveredValue14 = (long)(recoveredValue13);
      this.spr_u00AE_ = recoveredValue14;
      com.spire.presentation.packages.sprddn recoveredValue15 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue16 = ((com.spire.presentation.packages.sprddn)(recoveredValue15)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      long recoveredValue17 = (long)(recoveredValue16);
      this.spr_u00B6_ = recoveredValue17;
      com.spire.presentation.packages.sprddn recoveredValue18 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue19 = ((com.spire.presentation.packages.sprddn)(recoveredValue18)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      short recoveredValue20 = recoveredValue19;
      com.spire.presentation.packages.sprddn recoveredValue21 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue22 = ((com.spire.presentation.packages.sprddn)(recoveredValue21)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      short recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprddn recoveredValue24 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue25 = ((com.spire.presentation.packages.sprddn)(recoveredValue24)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      short recoveredValue26 = recoveredValue25;
      long recoveredValue27 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue28 = (recoveredValue27 + 4L);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue28));
      com.spire.presentation.packages.sprddn recoveredValue29 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue30 = ((com.spire.presentation.packages.sprddn)(recoveredValue29)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u2021_ = recoveredValue30;
      com.spire.presentation.packages.sprddn recoveredValue31 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue32 = ((com.spire.presentation.packages.sprddn)(recoveredValue31)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u00A7_ = recoveredValue32;
      byte[] recoveredValue33 = new byte[recoveredValue20];
      byte[] recoveredValue34 = recoveredValue33;
      int recoveredValue35 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue33), (int)(0), (int)(recoveredValue20));
      short recoveredValue36 = this.spr_u2026_;
      int recoveredValue37 = (recoveredValue36 & 2048);
      if (recoveredValue37 == 0) {
         com.spire.presentation.packages.sprszca recoveredValue38 = com.spire.presentation.packages.sprszca.spr_u2592__u2534_();
         com.spire.presentation.packages.sprszca recoveredValue39 = recoveredValue38;
         int recoveredValue40 = recoveredValue34.length;
         java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprszca)(recoveredValue39)).spr_u252C__u215B_((byte[])(recoveredValue34), (int)(0), (int)(recoveredValue40));
         this.spr_u2019_ = recoveredValue41;
         long recoveredValue42 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
         int recoveredValue43 = (recoveredValue23 + recoveredValue26);
         long recoveredValue44 = (long)(recoveredValue43);
         long recoveredValue45 = (recoveredValue42 + recoveredValue44);
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue45));
         return;
      } else {
         com.spire.presentation.packages.sprszca recoveredValue46 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
         com.spire.presentation.packages.sprszca recoveredValue47 = recoveredValue46;
         int recoveredValue48 = recoveredValue34.length;
         java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprszca)(recoveredValue47)).spr_u252C__u215B_((byte[])(recoveredValue34), (int)(0), (int)(recoveredValue48));
         this.spr_u2019_ = recoveredValue49;
         long recoveredValue50 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
         int recoveredValue51 = (recoveredValue23 + recoveredValue26);
         long recoveredValue52 = (long)(recoveredValue51);
         long recoveredValue53 = (recoveredValue50 + recoveredValue52);
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue53));
         return;
      }
   }

   public void spr_u2550__u2502_/* $VF was: spr═│ */(int i) {
      this.spr_u2020_ = i;
   }

   public long spr_u258D__u2501_/* $VF was: spr▍━ */() {
      return this.spr_u00AE_;
   }

   public void spr_u215C__u2502_/* $VF was: spr⅜│ */(int i) {
      this.spr_u2021_ = i;
   }

   public void spr_u2103__u2501_/* $VF was: spr℃━ */() {
      this.spr_u00AE_ = 0L;
      this.spr_u00B6_ = 0L;
      this.spr_u203B_ = false;
      this.spr_u203C_ = 0L;
   }

   public void spr_u00B6__u2502_/* $VF was: spr¶│ */(int i) throws Exception {
      if (this.spr_u201D_ != i) {
         if (this.spr_u203B_) {
            this.spr_u2545__u2502_/* $VF was: spr╅│ */();
         }

         this.spr_u201D_ = i;
      }
   }

   public sprddn spr_u257F__u2502_/* $VF was: spr╿│ */() {
      return this.spr_u00A9_;
   }

   @sprtea
   public void spr_u222C__uFEFF__u2014_() {
      com.spire.presentation.packages.spreen recoveredValue0 = this.spr_u201C_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue1 = this.spr_u201C_;
         ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u222D__u00AE_();
         boolean recoveredValue2 = this.spr_u2122_;
         if ((recoveredValue2 ? 1 : 0) == 0) {
            this.spr_u201C_ = null;
            this.spr_u2019_ = null;
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue3 = this.spr_u201C_;
            ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u222C__uFEFF__u2014_();
            this.spr_u201C_ = null;
            this.spr_u2019_ = null;
            return;
         }
      }
   }

   public boolean spr_u2592__u2502_/* $VF was: spr▒│ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u250D__u2502_/* $VF was: spr┍│ */() {
      return this.spr_u203B_;
   }

   public String spr_u2153__u2501_/* $VF was: spr⅓━ */() {
      return this.spr_u2019_;
   }

   public boolean spr_u232C__u2502_/* $VF was: spr⌬│ */() {
      return this.spr_u2122_;
   }

   public long spr_u2019__u2503_/* $VF was: spr’┃ */() {
      return this.spr_u00B6_;
   }

   public int spr_u2585__u2502_/* $VF was: spr▅│ */() {
      return this.spr_u2021_;
   }

   public sprzvm(sprddn sprddn, String s, spreen spreen, boolean i, int j) {
      this(sprddn);
      this.spr_u2019_ = s;
      this.spr_u2122_ = (boolean)i;
      this.spr_u201C_ = spreen;
      this.spr_u2021_ = j;
      if (this.spr_u2508__u2502_/* $VF was: spr┈│ */(this.spr_u2019_)) {
         this.spr_u2026_ = (short)(this.spr_u2026_ | 2048);
      }
   }

   public void spr_u2103__u2502_/* $VF was: spr℃│ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @sprtea
   public sprzvm(sprddn sprddn) {
      this.spr_u00A9_ = sprddn;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public void spr_u2500__u2502_/* $VF was: spr─│ */(spreen spreen) {
      if (spreen != null) {
         sprzvm sprzvm = this;
         this.spr_u2514__u232C_/* $VF was: spr└⌬ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         char c0 = '耀';
         byte[] abyte1 = new byte[32768];
         boolean flag = true;
         byte[] abyte = abyte1;

         int i;
         while ((i = sprzvm.spr_u2514__u232C_/* $VF was: spr└⌬ */().spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, c0)) != 0) {
            sprzvm = this;
            spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i);
         }

         this.spr_u2514__u232C_/* $VF was: spr└⌬ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      }
   }

   public long spr_u25CD__u2501_/* $VF was: spr◍━ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u201D__u2019_(com.spire.presentation.packages.spreen arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = this.spr_u201C_;
      if (recoveredValue0 == null) {
         this.spr_u201D_ = 0;
         this.spr_u2020_ = 0;
         this.spr_u2158__u2502_((com.spire.presentation.packages.spreen)(arg0));
         this.spr_u2157__u2501_((com.spire.presentation.packages.spreen)(arg0));
         this.spr_u233C__u2502_((com.spire.presentation.packages.spreen)(arg0));
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue1 = this.spr_u201C_;
         long recoveredValue2 = ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u2031__u2013_();
         int recoveredValue3 = (recoveredValue2 > 0L ? 1 : recoveredValue2 == 0L ? 0 : -1);
         if (recoveredValue3 != 0) {
            this.spr_u2158__u2502_((com.spire.presentation.packages.spreen)(arg0));
            this.spr_u2157__u2501_((com.spire.presentation.packages.spreen)(arg0));
            this.spr_u233C__u2502_((com.spire.presentation.packages.spreen)(arg0));
            return;
         } else {
            this.spr_u201D_ = 0;
            this.spr_u2020_ = 0;
            this.spr_u2158__u2502_((com.spire.presentation.packages.spreen)(arg0));
            this.spr_u2157__u2501_((com.spire.presentation.packages.spreen)(arg0));
            this.spr_u233C__u2502_((com.spire.presentation.packages.spreen)(arg0));
            return;
         }
      }
   }

   @sprtea
   public void spr_u257E__u2502_(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("stream")));
         throw recoveredValue2;
      }
      int recoveredValue3 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00A7_;
      long recoveredValue4 = (long)(recoveredValue3);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue4));
      ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_ = arg1;
      this.spr_u21C6__u2503_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u2588__u2502_((com.spire.presentation.packages.spreen)(arg0));
      return;
   }

   public void spr_u21AE__u2502_/* $VF was: spr↮│ */(sprdan sprdan) {
      if (sprdan == null) {
         throw new NullPointerException("stream");
      }

      if (this.spr_u201C_ != null && this.spr_u2122_) {
         this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u201C_ = sprdan.spr_u322E__u20DE__u2501_/* $VF was: spr㈮⃞━ */();
      this.spr_u00AE_ = this.spr_u201C_.spr_u2031__u2013_/* $VF was: spr‱– */();
      this.spr_u00B6_ = sprdan.spr_u2507__u2502_/* $VF was: spr┇│ */();
      this.spr_u203B_ = true;
      this.spr_u203C_ = sprdan.spr_u25CD__u2501_/* $VF was: spr◍━ */();
      this.spr_u2122_ = false;
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u2019_ != null) {
         this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u2019_ = null;
      }
   }

   private void spr_u2545__u2502_() throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
         if (!(recoveredValue1 != 8)) {
            com.spire.presentation.packages.spreen recoveredValue2 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
            ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u25CF__u2501_((long)(0L));
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2018_;
            if ((recoveredValue3 ? 1 : 0) == 0) {
               this.spr_u25A7__u2502_();
               com.spire.presentation.packages.spreen recoveredValue4 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreen)(recoveredValue4)).spr_u25CF__u2501_((long)(0L));
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_ = ((0 & 1) != 0);
               return;
            } else {
               this.spr_u222F__u2502_();
               com.spire.presentation.packages.spreen recoveredValue5 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreen)(recoveredValue5)).spr_u25CF__u2501_((long)(0L));
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_ = ((0 & 1) != 0);
               return;
            }
         }
         int recoveredValue6 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
         if (!(recoveredValue6 != 0)) {
            ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_ = ((0 & 1) != 0);
            return;
         }
         java.lang.UnsupportedOperationException recoveredValue20 = new java.lang.UnsupportedOperationException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spravr.spr_u2156__u201C_((java.lang.String)(("z)T6K#J5P)WfM?I#\u0003f"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprken.spr_u2581__u2502_((int)((((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_))))))))).append((java.lang.String)((com.spire.presentation.packages.sprjpfa.spr_u2156__u201C_((java.lang.String)(("Y\u0015\n\\\u0017\u0013\r\\\n\t\t\f\u0016\u000e\r\u0019\u001d"))))))))).toString())));
         throw recoveredValue20;
      }
      return;
   }

   private int spr_u2328__u2502_(com.spire.presentation.packages.sprgtja arg0) {
      com.spire.presentation.packages.sprgtja recoveredValue0 = ((com.spire.presentation.packages.sprgtja)(arg0)).spr_u3181__u233E__uFEFF__u2014_();
      com.spire.presentation.packages.sprgtja recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgtja)(recoveredValue0)).spr_u2541__u2013__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue2 & 31);
      int recoveredValue4 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u2122__u233E__uFEFF__u2014_();
      int recoveredValue5 = (recoveredValue4 << 5);
      int recoveredValue6 = (recoveredValue5 & 480);
      int recoveredValue7 = (recoveredValue3 | recoveredValue6);
      int recoveredValue8 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u2580__uFEFF__u2014__uFEFF__u2014_();
      int recoveredValue9 = (recoveredValue8 - 1980);
      int recoveredValue10 = (recoveredValue9 << 9);
      int recoveredValue11 = (recoveredValue10 & 65024);
      int recoveredValue12 = (recoveredValue7 | recoveredValue11);
      int recoveredValue13 = (recoveredValue12 & 65535);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u233E__u2440__uFEFF__u2014_();
      int recoveredValue16 = (recoveredValue15 / 2);
      int recoveredValue17 = (recoveredValue16 & 31);
      int recoveredValue18 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u215A__u2440__uFEFF__u2014_();
      int recoveredValue19 = (recoveredValue18 << 5);
      int recoveredValue20 = (recoveredValue19 & 2016);
      int recoveredValue21 = (recoveredValue17 | recoveredValue20);
      int recoveredValue22 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u2155__uFEFF__u2014__uFEFF__u2014_();
      int recoveredValue23 = (recoveredValue22 << 11);
      int recoveredValue24 = (recoveredValue23 & 63488);
      int recoveredValue25 = (recoveredValue21 | recoveredValue24);
      int recoveredValue26 = (recoveredValue25 & 65535);
      int recoveredValue27 = recoveredValue26;
      int recoveredValue28 = (recoveredValue14 & 65535);
      int recoveredValue29 = (recoveredValue28 << 16);
      long recoveredValue30 = (long)(recoveredValue29);
      int recoveredValue31 = (recoveredValue27 & 65535);
      long recoveredValue32 = (long)(recoveredValue31);
      long recoveredValue33 = (recoveredValue30 | recoveredValue32);
      int recoveredValue34 = (int)(recoveredValue33);
      return (int)(recoveredValue34);
   }

   private void spr_u222F__u2502_() {
      com.spire.presentation.packages.sprvwm recoveredValue3 = new com.spire.presentation.packages.sprvwm((com.spire.presentation.packages.spreen)((this.spr_u201C_)), (int)(1), (boolean)((this.spr_u2122_)));
      this.spr_u201C_ = recoveredValue3;
      com.spire.presentation.packages.spreen recoveredValue4 = this.spr_u201C_;
      ((com.spire.presentation.packages.spreen)(recoveredValue4)).spr_u25CF__u2501_((long)(0L));
      return;
   }

   private void spr_u2158__u2502_(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      int recoveredValue1 = (int)(recoveredValue0);
      this.spr_u00A7_ = recoveredValue1;
      byte[] recoveredValue2 = com.spire.presentation.packages.sprtzja.spr_u2243__u2447__uFEFF__u2014_((long)(67324752L));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue2), (int)(0), (int)(4));
      byte[] recoveredValue3 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)((short)20));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue3), (int)(0), (int)(2));
      short recoveredValue4 = this.spr_u2026_;
      byte[] recoveredValue5 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue4));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(2));
      int recoveredValue6 = this.spr_u2020_;
      short recoveredValue7 = (short)(recoveredValue6);
      byte[] recoveredValue8 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue7));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(0), (int)(2));
      com.spire.presentation.packages.sprgtja recoveredValue9 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
      int recoveredValue10 = this.spr_u2328__u2502_((com.spire.presentation.packages.sprgtja)(recoveredValue9));
      int recoveredValue11 = recoveredValue10;
      byte[] recoveredValue12 = new byte[4];
      byte[] recoveredValue13 = recoveredValue12;
      int recoveredValue14 = (recoveredValue11 & 255);
      byte recoveredValue15 = (byte)(recoveredValue14);
      recoveredValue13[0] = recoveredValue15;
      int recoveredValue16 = (recoveredValue11 & 65280);
      int recoveredValue17 = (recoveredValue16 >> 8);
      byte recoveredValue18 = (byte)(recoveredValue17);
      recoveredValue13[1] = recoveredValue18;
      int recoveredValue19 = (recoveredValue11 & 16711680);
      int recoveredValue20 = (recoveredValue19 >> 16);
      byte recoveredValue21 = (byte)(recoveredValue20);
      recoveredValue13[2] = recoveredValue21;
      long recoveredValue22 = (long)(recoveredValue11);
      long recoveredValue23 = (recoveredValue22 & 4278190080L);
      long recoveredValue24 = (recoveredValue23 >> 24);
      int recoveredValue25 = (int)(recoveredValue24);
      byte recoveredValue26 = (byte)(recoveredValue25);
      recoveredValue13[3] = recoveredValue26;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue13), (int)(0), (int)(4));
      long recoveredValue27 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      this.spr_u2031_ = recoveredValue27;
      long recoveredValue28 = this.spr_u203C_;
      byte[] recoveredValue29 = com.spire.presentation.packages.sprtzja.spr_u2243__u2447__uFEFF__u2014_((long)(recoveredValue28));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue29), (int)(0), (int)(4));
      long recoveredValue30 = this.spr_u00AE_;
      int recoveredValue31 = (int)(recoveredValue30);
      byte[] recoveredValue32 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue31));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue32), (int)(0), (int)(4));
      long recoveredValue33 = this.spr_u00B6_;
      int recoveredValue34 = (int)(recoveredValue33);
      byte[] recoveredValue35 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue34));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue35), (int)(0), (int)(4));
      short recoveredValue36 = this.spr_u2026_;
      int recoveredValue37 = (recoveredValue36 & 2048);
      if (recoveredValue37 == 0) {
         com.spire.presentation.packages.sprszca recoveredValue38 = com.spire.presentation.packages.sprszca.spr_u2592__u2534_();
         com.spire.presentation.packages.sprszca recoveredValue39 = recoveredValue38;
         java.lang.String recoveredValue40 = this.spr_u2019_;
         byte[] recoveredValue41 = ((com.spire.presentation.packages.sprszca)(recoveredValue39)).spr_u2557__u2513_((java.lang.String)(recoveredValue40));
         byte[] recoveredValue42 = recoveredValue41;
         int recoveredValue43 = recoveredValue41.length;
         int recoveredValue44 = recoveredValue43;
         short recoveredValue45 = (short)(recoveredValue44);
         byte[] recoveredValue46 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue45));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue46), (int)(0), (int)(2));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)0));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)0));
         int recoveredValue47 = recoveredValue42.length;
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue42), (int)(0), (int)(recoveredValue47));
         return;
      } else {
         com.spire.presentation.packages.sprszca recoveredValue48 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
         com.spire.presentation.packages.sprszca recoveredValue49 = recoveredValue48;
         java.lang.String recoveredValue50 = this.spr_u2019_;
         byte[] recoveredValue51 = ((com.spire.presentation.packages.sprszca)(recoveredValue49)).spr_u2557__u2513_((java.lang.String)(recoveredValue50));
         byte[] recoveredValue52 = recoveredValue51;
         int recoveredValue53 = recoveredValue51.length;
         int recoveredValue54 = recoveredValue53;
         short recoveredValue55 = (short)(recoveredValue54);
         byte[] recoveredValue56 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue55));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue56), (int)(0), (int)(2));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)0));
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)0));
         int recoveredValue57 = recoveredValue52.length;
         ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue52), (int)(0), (int)(recoveredValue57));
         return;
      }
   }

   private void spr_u233C__u2502_(com.spire.presentation.packages.spreen arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprjpfa.spr_u2156__u201C_((java.lang.String)(("\u0013\f\b\t\t\r/\r\u000e\u001c\u001d\u0014"))))));
         throw recoveredValue3;
      }
      long recoveredValue4 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue5 = recoveredValue4;
      long recoveredValue6 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue6));
      long recoveredValue7 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
      byte[] recoveredValue8 = com.spire.presentation.packages.sprtzja.spr_u2243__u2447__uFEFF__u2014_((long)(recoveredValue7));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(0), (int)(4));
      long recoveredValue9 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_;
      int recoveredValue10 = (int)(recoveredValue9);
      byte[] recoveredValue11 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue10));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue11), (int)(0), (int)(4));
      long recoveredValue12 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
      int recoveredValue13 = (int)(recoveredValue12);
      byte[] recoveredValue14 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue13));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue14), (int)(0), (int)(4));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue5));
      return;
   }

   private void spr_u21C6__u2503_(com.spire.presentation.packages.spreen arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("stream")));
         throw recoveredValue2;
      }
      com.spire.presentation.packages.sprddn recoveredValue3 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      int recoveredValue4 = ((com.spire.presentation.packages.sprddn)(recoveredValue3)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      if (!(recoveredValue4 == 67324752)) {
         com.spire.presentation.packages.sprovm recoveredValue8 = new com.spire.presentation.packages.sprovm((java.lang.String)((com.spire.presentation.packages.sprjpfa.spr_u2156__u201C_((java.lang.String)((":\u001d\u0017[\r\\\u001f\u0015\u0017\u0018Y\u0010\u0016\u001f\u0018\u0010Y\u0014\u001c\u001d\u001d\u0019\u000b\\\n\u0015\u001e\u0012\u0018\b\f\u000e\u001c\\T\\\u000e\u000e\u0016\u0012\u001e\\\u001f\u0015\u0015\u0019Y\u001a\u0016\u000e\u0014\u001d\r\\\u0016\u000eY\u001a\u0010\u0010\u001c\\\u0010\u000fY\u001f\u0016\u000e\u000b\t\t\bW"))))));
         throw recoveredValue8;
      }
      long recoveredValue9 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue10 = (recoveredValue9 + 22L);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue10));
      com.spire.presentation.packages.sprddn recoveredValue11 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue12 = ((com.spire.presentation.packages.sprddn)(recoveredValue11)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      short recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprddn recoveredValue14 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u257F__u2502_();
      short recoveredValue15 = ((com.spire.presentation.packages.sprddn)(recoveredValue14)).spr_u2526__u2503_((com.spire.presentation.packages.spreen)(arg0));
      short recoveredValue16 = recoveredValue15;
      long recoveredValue17 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      int recoveredValue18 = (recoveredValue13 + recoveredValue16);
      long recoveredValue19 = (long)(recoveredValue18);
      long recoveredValue20 = (recoveredValue17 + recoveredValue19);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue20));
      return;
   }

   private void spr_u2157__u2501_(com.spire.presentation.packages.spreen arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
      if (recoveredValue0 == null) {
         long recoveredValue1 = 0L;
         int recoveredValue2 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
         if (recoveredValue2 > 0) {
            long recoveredValue3 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
            long recoveredValue4 = recoveredValue3;
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_;
            if ((recoveredValue5 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spreen recoveredValue6 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreen)(recoveredValue6)).spr_u25CF__u2501_((long)(0L));
               byte[] recoveredValue7 = new byte[4096];
               byte[] recoveredValue8 = recoveredValue7;
               long recoveredValue9 = (long)(recoveredValue1);
               looprecoveredValue10: while (true) {
                  int recoveredValue11 = (recoveredValue9 > 0L ? 1 : recoveredValue9 == 0L ? 0 : -1);
                  if (recoveredValue11 <= 0) {
                     long recoveredValue12 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue13 = (recoveredValue12 - recoveredValue4);
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue13;
                     return;
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue14 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     int recoveredValue15 = ((com.spire.presentation.packages.spreen)(recoveredValue14)).spr_u2586__u00AC_((byte[])(recoveredValue8), (int)(0), (int)(4096));
                     int recoveredValue16 = recoveredValue15;
                     ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue16));
                     long recoveredValue17 = (long)(recoveredValue16);
                     long recoveredValue18 = (recoveredValue9 - recoveredValue17);
                     long recoveredValue19 = recoveredValue18;
                     int recoveredValue20 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                     if (recoveredValue20 != 0) {
                        long recoveredValue21 = (long)(recoveredValue19);
                        recoveredValue9 = recoveredValue21;
                        continue looprecoveredValue10;
                     } else {
                        long recoveredValue22 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                        long recoveredValue23 = (recoveredValue22 & 4294967295L);
                        int recoveredValue24 = (recoveredValue23 > 0L ? 1 : recoveredValue23 == 0L ? 0 : -1);
                        if (recoveredValue24 != 0) {
                           long recoveredValue25 = (long)(recoveredValue19);
                           recoveredValue9 = recoveredValue25;
                           continue looprecoveredValue10;
                        } else {
                           long recoveredValue26 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                           long recoveredValue27 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue16), (long)(recoveredValue26));
                           ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue27;
                           long recoveredValue28 = (long)(recoveredValue19);
                           recoveredValue9 = recoveredValue28;
                           continue looprecoveredValue10;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue29 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
               if (recoveredValue29 != 0) {
                  int recoveredValue30 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                  if (recoveredValue30 != 8) {
                     long recoveredValue31 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue32 = (recoveredValue31 - recoveredValue4);
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue32;
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_ = recoveredValue1;
                     com.spire.presentation.packages.spreen recoveredValue33 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue33)).spr_u25CF__u2501_((long)(0L));
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = 0L;
                     byte[] recoveredValue34 = new byte[4096];
                     byte[] recoveredValue35 = recoveredValue34;
                     com.spire.presentation.packages.sprddn recoveredValue36 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprwen recoveredValue37 = ((com.spire.presentation.packages.sprddn)(recoveredValue36)).spr_u201C_;
                     com.spire.presentation.packages.spreen recoveredValue38 = ((com.spire.presentation.packages.sprwen)(recoveredValue37)).spr_u222D__u2502_((com.spire.presentation.packages.spreen)(arg0));
                     com.spire.presentation.packages.spreen recoveredValue39 = recoveredValue38;
                     long recoveredValue40 = (long)(recoveredValue1);
                     long recoveredValue41 = (long)(recoveredValue1);
                     looprecoveredValue42: while (true) {
                        int recoveredValue43 = (recoveredValue41 > 0L ? 1 : recoveredValue41 == 0L ? 0 : -1);
                        if (recoveredValue43 <= 0) {
                           ((com.spire.presentation.packages.spreen)(recoveredValue39)).spr_u222C__uFEFF__u2014_();
                           long recoveredValue44 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                           long recoveredValue45 = (recoveredValue44 - recoveredValue4);
                           ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue45;
                           return;
                        } else {
                           com.spire.presentation.packages.spreen recoveredValue46 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           int recoveredValue47 = ((com.spire.presentation.packages.spreen)(recoveredValue46)).spr_u2586__u00AC_((byte[])(recoveredValue35), (int)(0), (int)(4096));
                           int recoveredValue48 = recoveredValue47;
                           int recoveredValue49 = (recoveredValue40 > 4096L ? 1 : recoveredValue40 == 4096L ? 0 : -1);
                           if (recoveredValue49 > 0) {
                              int recoveredValue50 = 0;
                              ((com.spire.presentation.packages.spreen)(recoveredValue39)).spr_u215F__u00A9_((byte[])(recoveredValue35), (int)(0), (int)(recoveredValue48));
                              long recoveredValue51 = (long)(recoveredValue48);
                              long recoveredValue52 = (recoveredValue40 - recoveredValue51);
                              long recoveredValue53 = recoveredValue52;
                              long recoveredValue54 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue55 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue35), (int)(0), (int)(recoveredValue48), (long)(recoveredValue54));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue55;
                              long recoveredValue56 = (long)(recoveredValue53);
                              long recoveredValue57 = (long)(recoveredValue53);
                              recoveredValue40 = recoveredValue56;
                              recoveredValue41 = recoveredValue57;
                              continue looprecoveredValue42;
                           } else {
                              int recoveredValue58 = 1;
                              ((com.spire.presentation.packages.spreen)(recoveredValue39)).spr_u215F__u00A9_((byte[])(recoveredValue35), (int)(0), (int)(recoveredValue48));
                              long recoveredValue59 = (long)(recoveredValue48);
                              long recoveredValue60 = (recoveredValue40 - recoveredValue59);
                              long recoveredValue61 = recoveredValue60;
                              long recoveredValue62 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue63 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue35), (int)(0), (int)(recoveredValue48), (long)(recoveredValue62));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue63;
                              long recoveredValue64 = (long)(recoveredValue61);
                              long recoveredValue65 = (long)(recoveredValue61);
                              recoveredValue40 = recoveredValue64;
                              recoveredValue41 = recoveredValue65;
                              continue looprecoveredValue42;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue66 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue66)).spr_u25CF__u2501_((long)(0L));
                  byte[] recoveredValue67 = new byte[4096];
                  byte[] recoveredValue68 = recoveredValue67;
                  long recoveredValue69 = (long)(recoveredValue1);
                  looprecoveredValue70: while (true) {
                     int recoveredValue71 = (recoveredValue69 > 0L ? 1 : recoveredValue69 == 0L ? 0 : -1);
                     if (recoveredValue71 <= 0) {
                        long recoveredValue72 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                        long recoveredValue73 = (recoveredValue72 - recoveredValue4);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue73;
                        return;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue74 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        int recoveredValue75 = ((com.spire.presentation.packages.spreen)(recoveredValue74)).spr_u2586__u00AC_((byte[])(recoveredValue68), (int)(0), (int)(4096));
                        int recoveredValue76 = recoveredValue75;
                        ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue76));
                        long recoveredValue77 = (long)(recoveredValue76);
                        long recoveredValue78 = (recoveredValue69 - recoveredValue77);
                        long recoveredValue79 = recoveredValue78;
                        int recoveredValue80 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                        if (recoveredValue80 != 0) {
                           long recoveredValue81 = (long)(recoveredValue79);
                           recoveredValue69 = recoveredValue81;
                           continue looprecoveredValue70;
                        } else {
                           long recoveredValue82 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                           long recoveredValue83 = (recoveredValue82 & 4294967295L);
                           int recoveredValue84 = (recoveredValue83 > 0L ? 1 : recoveredValue83 == 0L ? 0 : -1);
                           if (recoveredValue84 != 0) {
                              long recoveredValue85 = (long)(recoveredValue79);
                              recoveredValue69 = recoveredValue85;
                              continue looprecoveredValue70;
                           } else {
                              long recoveredValue86 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue87 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue76), (long)(recoveredValue86));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue87;
                              long recoveredValue88 = (long)(recoveredValue79);
                              recoveredValue69 = recoveredValue88;
                              continue looprecoveredValue70;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            return;
         }
      } else {
         com.spire.presentation.packages.spreen recoveredValue89 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
         long recoveredValue90 = ((com.spire.presentation.packages.spreen)(recoveredValue89)).spr_u2031__u2013_();
         long recoveredValue91 = recoveredValue90;
         int recoveredValue92 = (recoveredValue91 > 0L ? 1 : recoveredValue91 == 0L ? 0 : -1);
         if (recoveredValue92 > 0) {
            long recoveredValue93 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
            long recoveredValue94 = recoveredValue93;
            boolean recoveredValue95 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203B_;
            if ((recoveredValue95 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spreen recoveredValue96 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreen)(recoveredValue96)).spr_u25CF__u2501_((long)(0L));
               byte[] recoveredValue97 = new byte[4096];
               byte[] recoveredValue98 = recoveredValue97;
               long recoveredValue99 = (long)(recoveredValue91);
               looprecoveredValue100: while (true) {
                  int recoveredValue101 = (recoveredValue99 > 0L ? 1 : recoveredValue99 == 0L ? 0 : -1);
                  if (recoveredValue101 <= 0) {
                     long recoveredValue102 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue103 = (recoveredValue102 - recoveredValue94);
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue103;
                     return;
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue104 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     int recoveredValue105 = ((com.spire.presentation.packages.spreen)(recoveredValue104)).spr_u2586__u00AC_((byte[])(recoveredValue98), (int)(0), (int)(4096));
                     int recoveredValue106 = recoveredValue105;
                     ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue98), (int)(0), (int)(recoveredValue106));
                     long recoveredValue107 = (long)(recoveredValue106);
                     long recoveredValue108 = (recoveredValue99 - recoveredValue107);
                     long recoveredValue109 = recoveredValue108;
                     int recoveredValue110 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                     if (recoveredValue110 != 0) {
                        long recoveredValue111 = (long)(recoveredValue109);
                        recoveredValue99 = recoveredValue111;
                        continue looprecoveredValue100;
                     } else {
                        long recoveredValue112 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                        long recoveredValue113 = (recoveredValue112 & 4294967295L);
                        int recoveredValue114 = (recoveredValue113 > 0L ? 1 : recoveredValue113 == 0L ? 0 : -1);
                        if (recoveredValue114 != 0) {
                           long recoveredValue115 = (long)(recoveredValue109);
                           recoveredValue99 = recoveredValue115;
                           continue looprecoveredValue100;
                        } else {
                           long recoveredValue116 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                           long recoveredValue117 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue98), (int)(0), (int)(recoveredValue106), (long)(recoveredValue116));
                           ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue117;
                           long recoveredValue118 = (long)(recoveredValue109);
                           recoveredValue99 = recoveredValue118;
                           continue looprecoveredValue100;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue119 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
               if (recoveredValue119 != 0) {
                  int recoveredValue120 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                  if (recoveredValue120 != 8) {
                     long recoveredValue121 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue122 = (recoveredValue121 - recoveredValue94);
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue122;
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_ = recoveredValue91;
                     com.spire.presentation.packages.spreen recoveredValue123 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue123)).spr_u25CF__u2501_((long)(0L));
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = 0L;
                     byte[] recoveredValue124 = new byte[4096];
                     byte[] recoveredValue125 = recoveredValue124;
                     com.spire.presentation.packages.sprddn recoveredValue126 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprwen recoveredValue127 = ((com.spire.presentation.packages.sprddn)(recoveredValue126)).spr_u201C_;
                     com.spire.presentation.packages.spreen recoveredValue128 = ((com.spire.presentation.packages.sprwen)(recoveredValue127)).spr_u222D__u2502_((com.spire.presentation.packages.spreen)(arg0));
                     com.spire.presentation.packages.spreen recoveredValue129 = recoveredValue128;
                     long recoveredValue130 = (long)(recoveredValue91);
                     long recoveredValue131 = (long)(recoveredValue91);
                     looprecoveredValue132: while (true) {
                        int recoveredValue133 = (recoveredValue131 > 0L ? 1 : recoveredValue131 == 0L ? 0 : -1);
                        if (recoveredValue133 <= 0) {
                           ((com.spire.presentation.packages.spreen)(recoveredValue129)).spr_u222C__uFEFF__u2014_();
                           long recoveredValue134 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                           long recoveredValue135 = (recoveredValue134 - recoveredValue94);
                           ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue135;
                           return;
                        } else {
                           com.spire.presentation.packages.spreen recoveredValue136 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           int recoveredValue137 = ((com.spire.presentation.packages.spreen)(recoveredValue136)).spr_u2586__u00AC_((byte[])(recoveredValue125), (int)(0), (int)(4096));
                           int recoveredValue138 = recoveredValue137;
                           int recoveredValue139 = (recoveredValue130 > 4096L ? 1 : recoveredValue130 == 4096L ? 0 : -1);
                           if (recoveredValue139 > 0) {
                              int recoveredValue140 = 0;
                              ((com.spire.presentation.packages.spreen)(recoveredValue129)).spr_u215F__u00A9_((byte[])(recoveredValue125), (int)(0), (int)(recoveredValue138));
                              long recoveredValue141 = (long)(recoveredValue138);
                              long recoveredValue142 = (recoveredValue130 - recoveredValue141);
                              long recoveredValue143 = recoveredValue142;
                              long recoveredValue144 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue145 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue125), (int)(0), (int)(recoveredValue138), (long)(recoveredValue144));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue145;
                              long recoveredValue146 = (long)(recoveredValue143);
                              long recoveredValue147 = (long)(recoveredValue143);
                              recoveredValue130 = recoveredValue146;
                              recoveredValue131 = recoveredValue147;
                              continue looprecoveredValue132;
                           } else {
                              int recoveredValue148 = 1;
                              ((com.spire.presentation.packages.spreen)(recoveredValue129)).spr_u215F__u00A9_((byte[])(recoveredValue125), (int)(0), (int)(recoveredValue138));
                              long recoveredValue149 = (long)(recoveredValue138);
                              long recoveredValue150 = (recoveredValue130 - recoveredValue149);
                              long recoveredValue151 = recoveredValue150;
                              long recoveredValue152 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue153 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue125), (int)(0), (int)(recoveredValue138), (long)(recoveredValue152));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue153;
                              long recoveredValue154 = (long)(recoveredValue151);
                              long recoveredValue155 = (long)(recoveredValue151);
                              recoveredValue130 = recoveredValue154;
                              recoveredValue131 = recoveredValue155;
                              continue looprecoveredValue132;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue156 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue156)).spr_u25CF__u2501_((long)(0L));
                  byte[] recoveredValue157 = new byte[4096];
                  byte[] recoveredValue158 = recoveredValue157;
                  long recoveredValue159 = (long)(recoveredValue91);
                  looprecoveredValue160: while (true) {
                     int recoveredValue161 = (recoveredValue159 > 0L ? 1 : recoveredValue159 == 0L ? 0 : -1);
                     if (recoveredValue161 <= 0) {
                        long recoveredValue162 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                        long recoveredValue163 = (recoveredValue162 - recoveredValue94);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue163;
                        return;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue164 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        int recoveredValue165 = ((com.spire.presentation.packages.spreen)(recoveredValue164)).spr_u2586__u00AC_((byte[])(recoveredValue158), (int)(0), (int)(4096));
                        int recoveredValue166 = recoveredValue165;
                        ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue158), (int)(0), (int)(recoveredValue166));
                        long recoveredValue167 = (long)(recoveredValue166);
                        long recoveredValue168 = (recoveredValue159 - recoveredValue167);
                        long recoveredValue169 = recoveredValue168;
                        int recoveredValue170 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2020_;
                        if (recoveredValue170 != 0) {
                           long recoveredValue171 = (long)(recoveredValue169);
                           recoveredValue159 = recoveredValue171;
                           continue looprecoveredValue160;
                        } else {
                           long recoveredValue172 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                           long recoveredValue173 = (recoveredValue172 & 4294967295L);
                           int recoveredValue174 = (recoveredValue173 > 0L ? 1 : recoveredValue173 == 0L ? 0 : -1);
                           if (recoveredValue174 != 0) {
                              long recoveredValue175 = (long)(recoveredValue169);
                              recoveredValue159 = recoveredValue175;
                              continue looprecoveredValue160;
                           } else {
                              long recoveredValue176 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
                              long recoveredValue177 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(recoveredValue158), (int)(0), (int)(recoveredValue166), (long)(recoveredValue176));
                              ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_ = recoveredValue177;
                              long recoveredValue178 = (long)(recoveredValue169);
                              recoveredValue159 = recoveredValue178;
                              continue looprecoveredValue160;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            return;
         }
      }
   }

   private void spr_u2588__u2502_(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_;
      int recoveredValue1 = (recoveredValue0 > 0L ? 1 : recoveredValue0 == 0L ? 0 : -1);
      if (recoveredValue1 <= 0) {
         long recoveredValue2 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
         long recoveredValue3 = recoveredValue2;
         long recoveredValue4 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
         long recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         com.spire.presentation.packages.sprpdja recoveredValue8 = new com.spire.presentation.packages.sprpdja();
         com.spire.presentation.packages.sprpdja recoveredValue9 = recoveredValue8;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u233E__u2507_((int)(4096));
         int recoveredValue10 = 0;
         byte[] recoveredValue11 = new byte[1];
         byte[] recoveredValue12 = recoveredValue11;
         long recoveredValue13 = (long)(recoveredValue5);
         int recoveredValue14 = (int)(recoveredValue6);
         int recoveredValue15 = (int)(recoveredValue10);
         long recoveredValue16 = (long)(recoveredValue5);
         looprecoveredValue17: while (true) {
            int recoveredValue18 = (recoveredValue16 > recoveredValue3 ? 1 : recoveredValue16 == recoveredValue3 ? 0 : -1);
            if (recoveredValue18 > 0) {
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue9;
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
               int recoveredValue19 = (recoveredValue14 - 1);
               long recoveredValue20 = (long)(recoveredValue19);
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue20;
               return;
            } else {
               int recoveredValue21 = 1;
               int recoveredValue22 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue21));
               if (!(recoveredValue22 == recoveredValue21)) {
                  com.spire.presentation.packages.sprovm recoveredValue26 = new com.spire.presentation.packages.sprovm((java.lang.String)((com.spire.presentation.packages.spravr.spr_u2156__u201C_((java.lang.String)(("\u0003W\"\u0019)_f_/U#\u00194\\'Z.\\\"\u0019k\u00191K)W!\u0019 P*\\f_)K+X2\u0019)Kf_/U#\u0019/JfZ)K4L6Mh"))))));
                  throw recoveredValue26;
               }
               if (recoveredValue15 != 80) {
                  long recoveredValue27 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                  long recoveredValue28 = recoveredValue27;
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue21));
                  int recoveredValue29 = recoveredValue14 + (1);
                  byte recoveredValue30 = recoveredValue12[0];
                  byte recoveredValue31 = recoveredValue30;
                  long recoveredValue32 = (long)(recoveredValue28);
                  int recoveredValue33 = (int)(recoveredValue29);
                  int recoveredValue34 = (int)(recoveredValue31);
                  long recoveredValue35 = (long)(recoveredValue28);
                  recoveredValue13 = recoveredValue32;
                  recoveredValue14 = recoveredValue33;
                  recoveredValue15 = recoveredValue34;
                  recoveredValue16 = recoveredValue35;
                  continue looprecoveredValue17;
               } else {
                  byte recoveredValue36 = recoveredValue12[0];
                  if (recoveredValue36 != 75) {
                     long recoveredValue37 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue38 = recoveredValue37;
                     ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue21));
                     int recoveredValue39 = recoveredValue14 + (1);
                     byte recoveredValue40 = recoveredValue12[0];
                     byte recoveredValue41 = recoveredValue40;
                     long recoveredValue42 = (long)(recoveredValue38);
                     int recoveredValue43 = (int)(recoveredValue39);
                     int recoveredValue44 = (int)(recoveredValue41);
                     long recoveredValue45 = (long)(recoveredValue38);
                     recoveredValue13 = recoveredValue42;
                     recoveredValue14 = recoveredValue43;
                     recoveredValue15 = recoveredValue44;
                     recoveredValue16 = recoveredValue45;
                     continue looprecoveredValue17;
                  } else {
                     long recoveredValue46 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
                     long recoveredValue47 = (recoveredValue46 - 2L);
                     ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue47));
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue9;
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                     int recoveredValue48 = (recoveredValue14 - 1);
                     long recoveredValue49 = (long)(recoveredValue48);
                     ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_ = recoveredValue49;
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprpdja recoveredValue51 = new com.spire.presentation.packages.sprpdja();
         com.spire.presentation.packages.sprpdja recoveredValue52 = recoveredValue51;
         long recoveredValue53 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00AE_;
         int recoveredValue54 = (int)(recoveredValue53);
         int recoveredValue55 = recoveredValue54;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue51)).spr_u233E__u2507_((int)(recoveredValue54));
         byte[] recoveredValue56 = new byte[4096];
         byte[] recoveredValue57 = recoveredValue56;
         int recoveredValue58 = (int)(recoveredValue55);
         int recoveredValue59 = (int)(recoveredValue55);
         looprecoveredValue60: while (true) {
            if (recoveredValue59 <= 0) {
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue52;
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
               return;
            } else {
               int recoveredValue61 = java.lang.Math.min((int)(recoveredValue58), (int)(4096));
               int recoveredValue62 = recoveredValue61;
               int recoveredValue63 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue57), (int)(0), (int)(recoveredValue62));
               if (!(recoveredValue63 == recoveredValue62)) {
                  com.spire.presentation.packages.sprovm recoveredValue67 = new com.spire.presentation.packages.sprovm((java.lang.String)((com.spire.presentation.packages.sprjpfa.spr_u2156__u201C_((java.lang.String)(("<\u0012\u001d\\\u0016\u001aY\u001a\u0010\u0010\u001c\\\u000b\u0019\u0018\u001f\u0011\u0019\u001d\\T\\\u000e\u000e\u0016\u0012\u001e\\\u001f\u0015\u0015\u0019Y\u001a\u0016\u000e\u0014\u001d\r\\\u0016\u000eY\u001a\u0010\u0010\u001c\\\u0010\u000fY\u001f\u0016\u000e\u000b\t\t\bW"))))));
                  throw recoveredValue67;
               }
               ((com.spire.presentation.packages.sprpdja)(recoveredValue52)).spr_u215F__u00A9_((byte[])(recoveredValue57), (int)(0), (int)(recoveredValue62));
               int recoveredValue68 = (recoveredValue58 - recoveredValue62);
               int recoveredValue69 = recoveredValue68;
               int recoveredValue70 = (int)(recoveredValue69);
               int recoveredValue71 = (int)(recoveredValue68);
               recoveredValue58 = recoveredValue70;
               recoveredValue59 = recoveredValue71;
               continue looprecoveredValue60;
            }
         }
      }
   }

   private void spr_u25A7__u2502_() throws java.lang.Exception {
      com.spire.presentation.packages.sprvwm recoveredValue2 = new com.spire.presentation.packages.sprvwm((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_)), (int)(1), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprvwm recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpdja recoveredValue5 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue6 = recoveredValue5;
      long recoveredValue7 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
      int recoveredValue8 = (recoveredValue7 > 0L ? 1 : recoveredValue7 == 0L ? 0 : -1);
      if (recoveredValue8 <= 0) {
         int recoveredValue9 = (int)(4096L);
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u233E__u2507_((int)(recoveredValue9));
         byte[] recoveredValue10 = new byte[4096];
         byte[] recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         long recoveredValue13 = 0L;
         int recoveredValue14 = (int)(recoveredValue12);
         long recoveredValue15 = (long)(recoveredValue13);
         com.spire.presentation.packages.sprvwm recoveredValue16 = (com.spire.presentation.packages.sprvwm)(recoveredValue3);
         looprecoveredValue17: while (true) {
            int recoveredValue18 = ((com.spire.presentation.packages.sprvwm)(recoveredValue16)).spr_u2586__u00AC_((byte[])(recoveredValue11), (int)(0), (int)(4096));
            int recoveredValue19 = recoveredValue18;
            if (recoveredValue18 <= 0) {
               ((com.spire.presentation.packages.sprvwm)(recoveredValue3)).dispose();
               long recoveredValue20 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
               int recoveredValue21 = (recoveredValue20 > 0L ? 1 : recoveredValue20 == 0L ? 0 : -1);
               if (recoveredValue21 > 0) {
                  if (recoveredValue14 != 0) {
                     boolean recoveredValue22 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue23 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue23));
                        long recoveredValue24 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue25 = (int)(recoveredValue24);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue25));
                        boolean recoveredValue26 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue26 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue27 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue28 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue28));
                           com.spire.presentation.packages.spreen recoveredValue29 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue29)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue30 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        ((com.spire.presentation.packages.spreen)(recoveredValue30)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue31 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue31));
                        long recoveredValue32 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue33 = (int)(recoveredValue32);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue33));
                        boolean recoveredValue34 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue34 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue35 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue35)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue36 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue36));
                           com.spire.presentation.packages.spreen recoveredValue37 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue37)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue38 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue38)).spr_u25CF__u2501_((long)(0L));
                     this.spr_u2247__u2502_();
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_ = recoveredValue15;
                  if (recoveredValue14 != 0) {
                     boolean recoveredValue39 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
                     if ((recoveredValue39 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue40 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue40));
                        long recoveredValue41 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue42 = (int)(recoveredValue41);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue42));
                        boolean recoveredValue43 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue43 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue44 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue44)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue45 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue45));
                           com.spire.presentation.packages.spreen recoveredValue46 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue46)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue47 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        ((com.spire.presentation.packages.spreen)(recoveredValue47)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue48 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue48));
                        long recoveredValue49 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue50 = (int)(recoveredValue49);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue50));
                        boolean recoveredValue51 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue51 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue52 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue52)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue53 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue53));
                           com.spire.presentation.packages.spreen recoveredValue54 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue54)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue55 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue55)).spr_u25CF__u2501_((long)(0L));
                     this.spr_u2247__u2502_();
                     return;
                  }
               }
            } else {
               int recoveredValue56 = 1;
               ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215F__u00A9_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue19));
               long recoveredValue57 = (long)(recoveredValue19);
               long recoveredValue58 = (recoveredValue15 + recoveredValue57);
               long recoveredValue59 = recoveredValue58;
               int recoveredValue60 = (int)(recoveredValue56);
               long recoveredValue61 = (long)(recoveredValue59);
               com.spire.presentation.packages.sprvwm recoveredValue62 = (com.spire.presentation.packages.sprvwm)(recoveredValue3);
               recoveredValue14 = recoveredValue60;
               recoveredValue15 = recoveredValue61;
               recoveredValue16 = recoveredValue62;
               continue looprecoveredValue17;
            }
         }
      } else {
         long recoveredValue63 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
         int recoveredValue64 = (int)(recoveredValue63);
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u233E__u2507_((int)(recoveredValue64));
         byte[] recoveredValue65 = new byte[4096];
         byte[] recoveredValue66 = recoveredValue65;
         int recoveredValue67 = 0;
         long recoveredValue68 = 0L;
         int recoveredValue69 = (int)(recoveredValue67);
         long recoveredValue70 = (long)(recoveredValue68);
         com.spire.presentation.packages.sprvwm recoveredValue71 = (com.spire.presentation.packages.sprvwm)(recoveredValue3);
         looprecoveredValue72: while (true) {
            int recoveredValue73 = ((com.spire.presentation.packages.sprvwm)(recoveredValue71)).spr_u2586__u00AC_((byte[])(recoveredValue66), (int)(0), (int)(4096));
            int recoveredValue74 = recoveredValue73;
            if (recoveredValue73 <= 0) {
               ((com.spire.presentation.packages.sprvwm)(recoveredValue3)).dispose();
               long recoveredValue75 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
               int recoveredValue76 = (recoveredValue75 > 0L ? 1 : recoveredValue75 == 0L ? 0 : -1);
               if (recoveredValue76 > 0) {
                  if (recoveredValue69 != 0) {
                     boolean recoveredValue77 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
                     if ((recoveredValue77 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue78 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue78));
                        long recoveredValue79 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue80 = (int)(recoveredValue79);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue80));
                        boolean recoveredValue81 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue81 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue82 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue82)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue83 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue83));
                           com.spire.presentation.packages.spreen recoveredValue84 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue84)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue85 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        ((com.spire.presentation.packages.spreen)(recoveredValue85)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue86 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue86));
                        long recoveredValue87 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue88 = (int)(recoveredValue87);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue88));
                        boolean recoveredValue89 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue89 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue90 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue90)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue91 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue91));
                           com.spire.presentation.packages.spreen recoveredValue92 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue92)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue93 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue93)).spr_u25CF__u2501_((long)(0L));
                     this.spr_u2247__u2502_();
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_ = recoveredValue70;
                  if (recoveredValue69 != 0) {
                     boolean recoveredValue94 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
                     if ((recoveredValue94 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue95 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue95));
                        long recoveredValue96 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue97 = (int)(recoveredValue96);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue97));
                        boolean recoveredValue98 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue98 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue99 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue99)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue100 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue100));
                           com.spire.presentation.packages.spreen recoveredValue101 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue101)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue102 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                        ((com.spire.presentation.packages.spreen)(recoveredValue102)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                        long recoveredValue103 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue103));
                        long recoveredValue104 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                        int recoveredValue105 = (int)(recoveredValue104);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue105));
                        boolean recoveredValue106 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                        if ((recoveredValue106 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreen recoveredValue107 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue107)).spr_u25CF__u2501_((long)(0L));
                           return;
                        } else {
                           byte[] recoveredValue108 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                           this.spr_u2109__u2501_((byte[])(recoveredValue108));
                           com.spire.presentation.packages.spreen recoveredValue109 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.spreen)(recoveredValue109)).spr_u25CF__u2501_((long)(0L));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spreen recoveredValue110 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue110)).spr_u25CF__u2501_((long)(0L));
                     this.spr_u2247__u2502_();
                     return;
                  }
               }
            } else {
               int recoveredValue111 = 1;
               ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215F__u00A9_((byte[])(recoveredValue66), (int)(0), (int)(recoveredValue74));
               long recoveredValue112 = (long)(recoveredValue74);
               long recoveredValue113 = (recoveredValue70 + recoveredValue112);
               long recoveredValue114 = recoveredValue113;
               int recoveredValue115 = (int)(recoveredValue111);
               long recoveredValue116 = (long)(recoveredValue114);
               com.spire.presentation.packages.sprvwm recoveredValue117 = (com.spire.presentation.packages.sprvwm)(recoveredValue3);
               recoveredValue69 = recoveredValue115;
               recoveredValue70 = recoveredValue116;
               recoveredValue71 = recoveredValue117;
               continue looprecoveredValue72;
            }
         }
      }
   }

   private boolean spr_u2508__u2502_(java.lang.String arg0) {
      if (arg0 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spravr.spr_u2156__u201C_((java.lang.String)(("_/U#w'T#"))))));
         throw recoveredValue3;
      } else {
         java.lang.String recoveredValue4 = "";
         boolean recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue4));
         if (!((recoveredValue5 ? 1 : 0) == 0)) {
            java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spravr.spr_u2156__u201C_((java.lang.String)(("_/U#w'T#"))))));
            throw recoveredValue9;
         }
         char[] recoveredValue10 = ((java.lang.String)(arg0)).toCharArray();
         char[] recoveredValue11 = recoveredValue10;
         int recoveredValue12 = recoveredValue10.length;
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue14);
         int recoveredValue16 = (int)(0);
         looprecoveredValue17: while (true) {
            if (recoveredValue16 >= recoveredValue13) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue18 = recoveredValue11[recoveredValue15];
               if (!(recoveredValue18 <= 255)) {
                  return ((1 & 1) != 0);
               }
               int recoveredValue19 = recoveredValue15 + (1);
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue15 = recoveredValue20;
               recoveredValue16 = recoveredValue21;
               continue looprecoveredValue17;
            }
         }
      }
   }

   private void spr_u2109__u2501_(byte[] arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
      int recoveredValue1 = (int)(recoveredValue0);
      long recoveredValue2 = com.spire.presentation.packages.sprqdn.spr_u25A5__u2502_((byte[])(arg0), (int)(0), (int)(recoveredValue1), (long)(0L));
      long recoveredValue3 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u203C_;
      int recoveredValue4 = (recoveredValue2 > recoveredValue3 ? 1 : recoveredValue2 == recoveredValue3 ? 0 : -1);
      if (!(recoveredValue4 == 0)) {
         com.spire.presentation.packages.sprovm recoveredValue8 = new com.spire.presentation.packages.sprovm((java.lang.String)((com.spire.presentation.packages.spravr.spr_u2156__u201C_((java.lang.String)(("n4V(^fz4ZfO'U3\\h"))))));
         throw recoveredValue8;
      }
      return;
   }

   private void spr_u2247__u2502_() throws java.lang.Exception {
      com.spire.presentation.packages.sprlcn recoveredValue2 = new com.spire.presentation.packages.sprlcn((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_)), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprlcn recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpdja recoveredValue5 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = new byte[4096];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      com.spire.presentation.packages.sprlcn recoveredValue11 = (com.spire.presentation.packages.sprlcn)(recoveredValue3);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = ((com.spire.presentation.packages.sprlcn)(recoveredValue11)).spr_u2586__u00AC_((byte[])(recoveredValue8), (int)(0), (int)(4096));
         int recoveredValue14 = recoveredValue13;
         if (recoveredValue13 <= 0) {
            long recoveredValue15 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
            int recoveredValue16 = (recoveredValue15 > 0L ? 1 : recoveredValue15 == 0L ? 0 : -1);
            if (recoveredValue16 > 0) {
               boolean recoveredValue17 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                  long recoveredValue18 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue18));
                  long recoveredValue19 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  int recoveredValue20 = (int)(recoveredValue19);
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue20));
                  boolean recoveredValue21 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spreen recoveredValue22 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue22)).spr_u25CF__u2501_((long)(0L));
                     return;
                  } else {
                     byte[] recoveredValue23 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                     this.spr_u2109__u2501_((byte[])(recoveredValue23));
                     com.spire.presentation.packages.spreen recoveredValue24 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue24)).spr_u25CF__u2501_((long)(0L));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue25 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue25)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                  long recoveredValue26 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue26));
                  long recoveredValue27 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  int recoveredValue28 = (int)(recoveredValue27);
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue28));
                  boolean recoveredValue29 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                  if ((recoveredValue29 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spreen recoveredValue30 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue30)).spr_u25CF__u2501_((long)(0L));
                     return;
                  } else {
                     byte[] recoveredValue31 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                     this.spr_u2109__u2501_((byte[])(recoveredValue31));
                     com.spire.presentation.packages.spreen recoveredValue32 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue32)).spr_u25CF__u2501_((long)(0L));
                     return;
                  }
               }
            } else {
               long recoveredValue33 = (long)(recoveredValue10);
               ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_ = recoveredValue33;
               boolean recoveredValue34 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_;
               if ((recoveredValue34 ? 1 : 0) == 0) {
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                  long recoveredValue35 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue35));
                  long recoveredValue36 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  int recoveredValue37 = (int)(recoveredValue36);
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue37));
                  boolean recoveredValue38 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                  if ((recoveredValue38 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spreen recoveredValue39 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue39)).spr_u25CF__u2501_((long)(0L));
                     return;
                  } else {
                     byte[] recoveredValue40 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                     this.spr_u2109__u2501_((byte[])(recoveredValue40));
                     com.spire.presentation.packages.spreen recoveredValue41 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue41)).spr_u25CF__u2501_((long)(0L));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue42 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue42)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u2122_ = ((1 & 1) != 0);
                  ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_ = recoveredValue6;
                  long recoveredValue43 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215C__u2501_((long)(recoveredValue43));
                  long recoveredValue44 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u00B6_;
                  int recoveredValue45 = (int)(recoveredValue44);
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u233E__u2507_((int)(recoveredValue45));
                  boolean recoveredValue46 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u2046_;
                  if ((recoveredValue46 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spreen recoveredValue47 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue47)).spr_u25CF__u2501_((long)(0L));
                     return;
                  } else {
                     byte[] recoveredValue48 = ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u2157__uFE3B_();
                     this.spr_u2109__u2501_((byte[])(recoveredValue48));
                     com.spire.presentation.packages.spreen recoveredValue49 = ((com.spire.presentation.packages.sprzvm)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.spreen)(recoveredValue49)).spr_u25CF__u2501_((long)(0L));
                     return;
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue14));
            int recoveredValue50 = (recoveredValue10 + recoveredValue14);
            int recoveredValue51 = recoveredValue50;
            int recoveredValue52 = (int)(recoveredValue51);
            com.spire.presentation.packages.sprlcn recoveredValue53 = (com.spire.presentation.packages.sprlcn)(recoveredValue3);
            recoveredValue10 = recoveredValue52;
            recoveredValue11 = recoveredValue53;
            continue looprecoveredValue12;
         }
      }
   }
}
