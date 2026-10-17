package com.spire.presentation.packages;

public abstract class sprsnda {
   private sprpzda spr_u2013_;
   private byte spr_uFEFF__u2014_;
   private sprzea spr_u00AC_;
   private byte spr_uFE3B_;
   private sprzea spr_u203B_;
   private sprpzda spr_u00A7_;
   private sprmqda spr_u2046_;
   private boolean spr_u2122_;
   private byte spr_u2021_;
   private byte spr_u2022_;
   private short spr_u00AE_;
   private sprzuda spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private String spr_u201C_;
   private sprzuda spr_u2018_;
   private int spr_u2020_;
   public static byte[] spr_u2026_;
   private short spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprmqda spr_u2531__u00AC_/* $VF was: spr┱¬ */() {
      return this.spr_u2046_;
   }

   public sprzea spr_u2507__u215C_/* $VF was: spr┇⅜ */() {
      return this.spr_u00AC_;
   }

   public void spr_u2109__u215B_/* $VF was: spr℉⅛ */(byte[] abyte, int i, long j) {
      if (i > abyte.length - 8) {
         throw new sprquha("offset");
      }

      abyte[i] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 56, 12);
      abyte[i + 1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 48, 12);
      abyte[i + 2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 40, 12);
      abyte[i + 3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 32, 12);
      abyte[i + 4] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 24, 12);
      abyte[i + 5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 16, 12);
      abyte[i + 6] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 8, 12);
      abyte[i + 7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j, 12);
   }

   public void spr_u21AE__u215C_/* $VF was: spr↮⅜ */(sprmqda sprmqda) {
      this.spr_u2046_ = sprmqda;
   }

   public byte spr_u2020__u215C_/* $VF was: spr†⅜ */() {
      return this.spr_u2022_;
   }

   public abstract void spr_u2581__u215B_/* $VF was: spr▁⅛ */();

   public int spr_u250B__u215B_/* $VF was: spr┋⅛ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u2449__u215B_/* $VF was: spr⑉⅛ */(byte[] abyte, String s, byte[] abyte1, int i) {
      int j = abyte.length >> 1;
      if ((abyte.length & 1) == 1) {
         j++;
      }

      sprhlda sprhldax;
      sprhlda sprhldax__local70_15 = sprhldax = new sprhlda();
      sprhldax__local70_15.spr_u25A1__u00A9_/* $VF was: spr□© */(sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
      sprhldax__local70_15.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
      byte[] abyte2 = sprhldax__local70_15.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprhldax__local70_15.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte8 = new byte[j];
      int j1 = 1;
      byte[] abyte3 = abyte8;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, j);
      byte[] abyte10 = new byte[j];
      boolean flag = true;
      byte[] abyte4 = abyte10;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), abyte.length - j, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4), 0, j);
      byte[] abyte5 = this.spr_u00A7__u215C_/* $VF was: spr§⅜ */(sprbbia.spr_u2447__u203B_/* $VF was: spr⑇※ */(), abyte3, abyte2, i);
      byte[] abyte6 = this.spr_u00A7__u215C_/* $VF was: spr§⅜ */(sprwtha.spr_u2447__u203B_/* $VF was: spr⑇※ */(), abyte4, abyte2, i);
      byte[] abyte9 = new byte[i];
      j1 = 1;
      byte[] abyte7 = abyte9;

      int k;
      for (int l = k = 0; l < abyte7.length; l = k) {
         j1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte5[k], 6);
         int i1 = k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j1 ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte6[k], 6), 9);
         k++;
         abyte7[i1] = b0;
      }

      return abyte7;
   }

   public void spr_u253D__u215C_/* $VF was: spr┽⅜ */(byte[] abyte, byte[][] abyte1, byte[][] abyte2) {
      int i = 0;
      int j = 0;
      this.spr_u2507__u215C_/* $VF was: spr┇⅜ */().spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
      byte[][] abyte3;
      if (this.spr_u250B__u215B_/* $VF was: spr┋⅛ */() == 1) {
         j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[abyte.length - 1], 6);
         i = abyte.length - (j + 1) - this.spr_u2122__u2446_/* $VF was: spr™⑆ */();
         abyte3 = abyte1;
      } else {
         i = abyte.length - this.spr_u2122__u2446_/* $VF was: spr™⑆ */();
         abyte3 = abyte1;
      }

      byte[] abyte4 = new byte[i];
      boolean flag = true;
      abyte3[0] = abyte4;
      byte[] abyte5 = new byte[this.spr_u2122__u2446_/* $VF was: spr™⑆ */()];
      boolean flag1 = true;
      abyte2[0] = abyte5;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1[0]), 0, abyte1[0].length);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), abyte1[0].length, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2[0]), 0, abyte2[0].length
      );
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public sprzuda spr_u2514__u215B_/* $VF was: spr└⅛ */() {
      return this.spr_u00A9_;
   }

   public abstract byte[] spr_u2542__u215B_/* $VF was: spr╂⅛ */(byte b0, byte[] abyte);

   public String spr_u2506__u201D_/* $VF was: spr┆” */() {
      switch (this.spr_u00B6_) {
         case 0:

            return "MD5";
         case 2:
            return "SHA1";
         default:
            return sprsdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7G\u0017M");
      }
   }

   public int spr_u2122__u2446_/* $VF was: spr™⑆ */() {
      switch (this.spr_u00B6_) {
         case 0:

            return 16;
         case 2:
            return 20;
         default:
            return 0;
      }
   }

   public int spr_u2524__u215C_/* $VF was: spr┤⅜ */() {
      return this.spr_u00B6_;
   }

   public byte[] spr_u2550__u215C_/* $VF was: spr═⅜ */() {
      sprvida sprvida = (sprvida)this.spr_u2046_;
      byte[] abyte = this.spr_u2046_.spr_u2447__u215D_/* $VF was: spr⑇⅝ */(48);
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprvida.spr_u00AE__u215D_/* $VF was: spr®⅝ */() >> 8, 9);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprvida.spr_u00AE__u215D_/* $VF was: spr®⅝ */(), 7);
      return abyte;
   }

   public short spr_u2539__u2531_/* $VF was: spr┹┱ */() {
      return this.spr_u00AE_;
   }

   public sprsnda(short i, String s, int j, int k, int l, boolean i1, boolean j1, byte k1, byte l1, short i2, byte j2, byte k2) {
      this.spr_u00AE_ = (short)i;
      this.spr_u201C_ = s;
      this.spr_u201D_ = j;
      this.spr_u00B6_ = k;
      this.spr_u2020_ = l;
      this.spr_u2122_ = (boolean)i1;
      if (j1) {
         this.spr_u2031_ = 1;
      }

      this.spr_uFE3B_ = (byte)k1;
      this.spr_u2022_ = (byte)l1;
      this.spr_u203C_ = (short)i2;
      this.spr_uFEFF__u2014_ = (byte)j2;
      this.spr_u2021_ = (byte)k2;
      this.spr_u2019_ = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFE3B_, 6) + this.spr_u2122__u2446_/* $VF was: spr™⑆ */() + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFEFF__u2014_, 6) << 1;
   }

   public int spr_u2551__u215B_/* $VF was: spr║⅛ */() {
      return this.spr_u201D_;
   }

   public sprzea spr_u2545__u215B_/* $VF was: spr╅⅛ */() {
      return this.spr_u203B_;
   }

   public spryhda spr_u2154__u215B_/* $VF was: spr⅔⅛ */() {
      switch (this.spr_u00B6_) {
         case 0:

            return sprbbia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         case 2:
            return sprwtha.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         default:
            return null;
      }
   }

   public abstract void spr_u322D__u20DF__u215B_/* $VF was: spr㈭⃟⅛ */(byte[] abyte);

   public int spr_u2556__u215B_/* $VF was: spr╖⅛ */() {
      return this.spr_u2020_;
   }

   public short spr_u250E__uFE34_/* $VF was: spr┎︴ */() {
      return this.spr_u203C_;
   }

   public byte spr_u215C__u2031_/* $VF was: spr⅜‱ */() {
      return this.spr_uFEFF__u2014_;
   }

   public sprzuda spr_u224B__u215C_/* $VF was: spr≋⅜ */() {
      return this.spr_u2018_;
   }

   public byte spr_uFEFF__u2014__u215C_/* $VF was: spr﻿—⅜ */() {
      return this.spr_uFE3B_;
   }

   public byte[] spr_u2585__u215B_/* $VF was: spr▅⅛ */(byte[] abyte, byte[] abyte1) {
      int i = abyte.length + abyte1.length;
      int j = 0;
      if (this.spr_u250B__u215B_/* $VF was: spr┋⅛ */() == 1) {
         if ((j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2021_, 6) - ++i % spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2021_, 6))
            == spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2021_, 6)) {
            j = 0;
         }

         i += j;
      }

      byte[] abyte3 = new byte[i];
      byte b0 = 1;
      byte[] abyte2 = abyte3;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, abyte.length);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), abyte.length, abyte1.length
      );
      if (j > 0) {
         int k;
         int l = k = abyte.length + abyte1.length;

         for (int i1 = l; i1 < k + j + 1; i1 = l) {
            int j1 = l;
            b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j, 9);
            l++;
            abyte2[j1] = b0;
         }
      }

      this.spr_u2545__u215B_/* $VF was: spr╅⅛ */().spr_u2555__u2019_/* $VF was: spr╕’ */(abyte2, 0, abyte2.length, abyte2, 0);
      return abyte2;
   }

   public int spr_u250A__u215C_/* $VF was: spr┊⅜ */() {
      return this.spr_u2019_;
   }

   public void spr_u00AE__u215C_/* $VF was: spr®⅜ */(byte[] abyte, int i, short j) {
      if (i > abyte.length - 2) {
         throw new sprquha("offset");
      }

      abyte[i] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j >> 8, 9);
      abyte[i + 1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(Short.valueOf((short)j), 7);
   }

   public boolean spr_uFEFF__u2014__u232C_/* $VF was: spr﻿—⌬ */() {
      return this.spr_u2122_;
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u2026_ = abyte;
   }

   public abstract byte[] spr_u232C__u215C_/* $VF was: spr⌬⅜ */(byte b0, byte[] abyte);

   public byte[] spr_u00A7__u215C_/* $VF was: spr§⅜ */(spryhda spryhda, byte[] abyte, byte[] abyte1, int i) {
      int j = spryhda.spr_u2122__u2446_/* $VF was: spr™⑆ */() / 8;
      int k = i / j;
      if (i % j > 0) {
         k++;
      }

      sprerda sprerda = new sprerda(spryhda, abyte);
      sprhlda sprhldax = new sprhlda();
      byte[][] abyte5 = new byte[k + 1][];
      boolean flag = true;
      byte[][] abyte2 = abyte5;
      int i1 = 1;
      abyte2[0] = abyte1;

      for (int l = 1; i1 <= k; i1 = l) {
         sprhlda sprhldax__local314_18 = new sprhlda();
         sprerda.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte2[l - 1], 0, abyte2[l - 1].length);
         abyte2[l] = sprerda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
         sprhldax__local314_18.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte2[l]);
         sprhldax__local314_18.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
         sprerda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprhldax__local314_18.spr_u2584__u222B_/* $VF was: spr▄∫ */(), 0, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprhldax__local314_18.spr_u2031__u2013_/* $VF was: spr‱– */(), 11));
         l++;
         sprhldax__local314_18.spr_u25A1__u00A9_/* $VF was: spr□© */(sprerda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
         sprhldax__local314_18.spr_u2504_/* $VF was: spr┄ */();
      }

      byte[] abyte4 = new byte[i];
      flag = true;
      byte[] abyte3 = abyte4;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprhldax.spr_u2584__u222B_/* $VF was: spr▄∫ */()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, abyte3.length
      );
      sprhldax.spr_u2504_/* $VF was: spr┄ */();
      return abyte3;
   }

   public void spr_u2593__u215B_() {
      this.spr_u258A__u215B_();
      this.spr_u2247__u215C_();
      return;
   }

   private void spr_u2247__u215C_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprsnda recoveredValue1 = (com.spire.presentation.packages.sprsnda)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprsnda recoveredValue3 = (com.spire.presentation.packages.sprsnda)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprfjia recoveredValue4 = com.spire.presentation.packages.sprfjia.spr_u2447__u203B_();
               ((com.spire.presentation.packages.sprsnda)(recoveredValue1)).spr_u2013_ = recoveredValue4;
               int recoveredValue5 = ((com.spire.presentation.packages.sprsnda)(recoveredValue1)).spr_u2031_;
               if (recoveredValue5 != 1) {
                  com.spire.presentation.packages.sprmqda recoveredValue6 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                  java.lang.Class recoveredValue7 = com.spire.presentation.packages.sprvida.class;
                  boolean recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
                  if ((recoveredValue8 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpzda recoveredValue9 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue10 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue11 = ((com.spire.presentation.packages.sprmqda)(recoveredValue10)).spr_u322F__u20E0__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue9)).spr_u2501__u2022_((byte[])(recoveredValue11));
                     com.spire.presentation.packages.sprpzda recoveredValue12 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue13 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue14 = ((com.spire.presentation.packages.sprmqda)(recoveredValue13)).spr_u215E__u215C_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue12)).spr_u21A1__u215F_((byte[])(recoveredValue14));
                     com.spire.presentation.packages.sprpzda recoveredValue15 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprzea recoveredValue16 = ((com.spire.presentation.packages.sprpzda)(recoveredValue15)).spr_u2500__u215E_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue16;
                     com.spire.presentation.packages.sprmqda recoveredValue17 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue18 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue19 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue18));
                     if (!((recoveredValue19 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue25 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue25;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue31 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue31;
                     return;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue32 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue33 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue34 = ((com.spire.presentation.packages.sprmqda)(recoveredValue33)).spr_u2157__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue32)).spr_u2501__u2022_((byte[])(recoveredValue34));
                     com.spire.presentation.packages.sprpzda recoveredValue35 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue36 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue37 = ((com.spire.presentation.packages.sprmqda)(recoveredValue36)).spr_u3028__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue35)).spr_u21A1__u215F_((byte[])(recoveredValue37));
                     com.spire.presentation.packages.sprpzda recoveredValue38 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprzea recoveredValue39 = ((com.spire.presentation.packages.sprpzda)(recoveredValue38)).spr_u2500__u215E_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue39;
                     com.spire.presentation.packages.sprmqda recoveredValue40 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue41 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue42 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue40), (java.lang.Class)(recoveredValue41));
                     if (!((recoveredValue42 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue48 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue48;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue54 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue54;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprpzda recoveredValue55 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                  int recoveredValue56 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue55)).spr_u2243__u2517_((int)(recoveredValue56));
                  com.spire.presentation.packages.sprpzda recoveredValue57 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue57)).spr_u2242__u2592_((int)(1));
                  com.spire.presentation.packages.sprpzda recoveredValue58 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                  byte recoveredValue59 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
                  java.lang.Byte recoveredValue60 = java.lang.Byte.valueOf((byte)(recoveredValue59));
                  int recoveredValue61 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue60), (int)(6));
                  int recoveredValue62 = (recoveredValue61 * 8);
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue58)).spr_u2339__u215F_((int)(recoveredValue62));
                  com.spire.presentation.packages.sprpzda recoveredValue63 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                  byte recoveredValue64 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
                  java.lang.Byte recoveredValue65 = java.lang.Byte.valueOf((byte)(recoveredValue64));
                  int recoveredValue66 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue65), (int)(6));
                  int recoveredValue67 = (recoveredValue66 * 8);
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue63)).spr_u2512__u215E_((int)(recoveredValue67));
                  com.spire.presentation.packages.sprmqda recoveredValue68 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                  java.lang.Class recoveredValue69 = com.spire.presentation.packages.sprvida.class;
                  boolean recoveredValue70 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue68), (java.lang.Class)(recoveredValue69));
                  if ((recoveredValue70 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpzda recoveredValue71 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue72 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue73 = ((com.spire.presentation.packages.sprmqda)(recoveredValue72)).spr_u322F__u20E0__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue71)).spr_u2501__u2022_((byte[])(recoveredValue73));
                     com.spire.presentation.packages.sprpzda recoveredValue74 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue75 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue76 = ((com.spire.presentation.packages.sprmqda)(recoveredValue75)).spr_u215E__u215C_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue74)).spr_u21A1__u215F_((byte[])(recoveredValue76));
                     com.spire.presentation.packages.sprpzda recoveredValue77 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprzea recoveredValue78 = ((com.spire.presentation.packages.sprpzda)(recoveredValue77)).spr_u2500__u215E_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue78;
                     com.spire.presentation.packages.sprmqda recoveredValue79 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue80 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue81 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue79), (java.lang.Class)(recoveredValue80));
                     if (!((recoveredValue81 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue87 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue87;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue93 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue93;
                     return;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue94 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue95 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue96 = ((com.spire.presentation.packages.sprmqda)(recoveredValue95)).spr_u2157__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue94)).spr_u2501__u2022_((byte[])(recoveredValue96));
                     com.spire.presentation.packages.sprpzda recoveredValue97 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprmqda recoveredValue98 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue99 = ((com.spire.presentation.packages.sprmqda)(recoveredValue98)).spr_u3028__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue97)).spr_u21A1__u215F_((byte[])(recoveredValue99));
                     com.spire.presentation.packages.sprpzda recoveredValue100 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprzea recoveredValue101 = ((com.spire.presentation.packages.sprpzda)(recoveredValue100)).spr_u2500__u215E_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue101;
                     com.spire.presentation.packages.sprmqda recoveredValue102 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue103 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue104 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue102), (java.lang.Class)(recoveredValue103));
                     if (!((recoveredValue104 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue110 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue110;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue116 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue116;
                     return;
                  }
               }
            }
         }
         }
         case 1: case 5: default: {
         int recoveredValue117 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue117 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue118 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue119 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue120 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue118), (java.lang.Class)(recoveredValue119));
            if ((recoveredValue120 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue121 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue122 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue123 = ((com.spire.presentation.packages.sprmqda)(recoveredValue122)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue121)).spr_u2501__u2022_((byte[])(recoveredValue123));
               com.spire.presentation.packages.sprpzda recoveredValue124 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue125 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue126 = ((com.spire.presentation.packages.sprmqda)(recoveredValue125)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue124)).spr_u21A1__u215F_((byte[])(recoveredValue126));
               com.spire.presentation.packages.sprpzda recoveredValue127 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue128 = ((com.spire.presentation.packages.sprpzda)(recoveredValue127)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue128;
               com.spire.presentation.packages.sprmqda recoveredValue129 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue130 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue131 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue129), (java.lang.Class)(recoveredValue130));
               if (!((recoveredValue131 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue137 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue137;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue143 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue143;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue144 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue145 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue146 = ((com.spire.presentation.packages.sprmqda)(recoveredValue145)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue144)).spr_u2501__u2022_((byte[])(recoveredValue146));
               com.spire.presentation.packages.sprpzda recoveredValue147 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue148 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue149 = ((com.spire.presentation.packages.sprmqda)(recoveredValue148)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue147)).spr_u21A1__u215F_((byte[])(recoveredValue149));
               com.spire.presentation.packages.sprpzda recoveredValue150 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue151 = ((com.spire.presentation.packages.sprpzda)(recoveredValue150)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue151;
               com.spire.presentation.packages.sprmqda recoveredValue152 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue153 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue154 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue152), (java.lang.Class)(recoveredValue153));
               if (!((recoveredValue154 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue160 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue160;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue166 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue166;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue167 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            int recoveredValue168 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue167)).spr_u2243__u2517_((int)(recoveredValue168));
            com.spire.presentation.packages.sprpzda recoveredValue169 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue169)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue170 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue171 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue172 = java.lang.Byte.valueOf((byte)(recoveredValue171));
            int recoveredValue173 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue172), (int)(6));
            int recoveredValue174 = (recoveredValue173 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue170)).spr_u2339__u215F_((int)(recoveredValue174));
            com.spire.presentation.packages.sprpzda recoveredValue175 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue176 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue177 = java.lang.Byte.valueOf((byte)(recoveredValue176));
            int recoveredValue178 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue177), (int)(6));
            int recoveredValue179 = (recoveredValue178 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue175)).spr_u2512__u215E_((int)(recoveredValue179));
            com.spire.presentation.packages.sprmqda recoveredValue180 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue181 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue182 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue180), (java.lang.Class)(recoveredValue181));
            if ((recoveredValue182 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue183 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue184 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue185 = ((com.spire.presentation.packages.sprmqda)(recoveredValue184)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue183)).spr_u2501__u2022_((byte[])(recoveredValue185));
               com.spire.presentation.packages.sprpzda recoveredValue186 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue187 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue188 = ((com.spire.presentation.packages.sprmqda)(recoveredValue187)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue186)).spr_u21A1__u215F_((byte[])(recoveredValue188));
               com.spire.presentation.packages.sprpzda recoveredValue189 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue190 = ((com.spire.presentation.packages.sprpzda)(recoveredValue189)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue190;
               com.spire.presentation.packages.sprmqda recoveredValue191 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue192 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue193 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue191), (java.lang.Class)(recoveredValue192));
               if (!((recoveredValue193 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue199 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue199;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue205 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue205;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue206 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue207 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue208 = ((com.spire.presentation.packages.sprmqda)(recoveredValue207)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue206)).spr_u2501__u2022_((byte[])(recoveredValue208));
               com.spire.presentation.packages.sprpzda recoveredValue209 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue210 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue211 = ((com.spire.presentation.packages.sprmqda)(recoveredValue210)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue209)).spr_u21A1__u215F_((byte[])(recoveredValue211));
               com.spire.presentation.packages.sprpzda recoveredValue212 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue213 = ((com.spire.presentation.packages.sprpzda)(recoveredValue212)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue213;
               com.spire.presentation.packages.sprmqda recoveredValue214 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue215 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue216 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue214), (java.lang.Class)(recoveredValue215));
               if (!((recoveredValue216 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue222 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue222;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue228 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue228;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprouha recoveredValue229 = com.spire.presentation.packages.sprouha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_ = recoveredValue229;
         int recoveredValue230 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue230 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue231 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue232 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue233 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue231), (java.lang.Class)(recoveredValue232));
            if ((recoveredValue233 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue234 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue235 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue236 = ((com.spire.presentation.packages.sprmqda)(recoveredValue235)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue234)).spr_u2501__u2022_((byte[])(recoveredValue236));
               com.spire.presentation.packages.sprpzda recoveredValue237 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue238 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue239 = ((com.spire.presentation.packages.sprmqda)(recoveredValue238)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue237)).spr_u21A1__u215F_((byte[])(recoveredValue239));
               com.spire.presentation.packages.sprpzda recoveredValue240 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue241 = ((com.spire.presentation.packages.sprpzda)(recoveredValue240)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue241;
               com.spire.presentation.packages.sprmqda recoveredValue242 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue243 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue244 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue242), (java.lang.Class)(recoveredValue243));
               if (!((recoveredValue244 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue250 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue250;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue256 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue256;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue257 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue258 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue259 = ((com.spire.presentation.packages.sprmqda)(recoveredValue258)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue257)).spr_u2501__u2022_((byte[])(recoveredValue259));
               com.spire.presentation.packages.sprpzda recoveredValue260 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue261 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue262 = ((com.spire.presentation.packages.sprmqda)(recoveredValue261)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue260)).spr_u21A1__u215F_((byte[])(recoveredValue262));
               com.spire.presentation.packages.sprpzda recoveredValue263 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue264 = ((com.spire.presentation.packages.sprpzda)(recoveredValue263)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue264;
               com.spire.presentation.packages.sprmqda recoveredValue265 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue266 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue267 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue265), (java.lang.Class)(recoveredValue266));
               if (!((recoveredValue267 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue273 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue273;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue279 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue279;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue280 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            int recoveredValue281 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue280)).spr_u2243__u2517_((int)(recoveredValue281));
            com.spire.presentation.packages.sprpzda recoveredValue282 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue282)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue283 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue284 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue285 = java.lang.Byte.valueOf((byte)(recoveredValue284));
            int recoveredValue286 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue285), (int)(6));
            int recoveredValue287 = (recoveredValue286 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue283)).spr_u2339__u215F_((int)(recoveredValue287));
            com.spire.presentation.packages.sprpzda recoveredValue288 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue289 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue290 = java.lang.Byte.valueOf((byte)(recoveredValue289));
            int recoveredValue291 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue290), (int)(6));
            int recoveredValue292 = (recoveredValue291 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue288)).spr_u2512__u215E_((int)(recoveredValue292));
            com.spire.presentation.packages.sprmqda recoveredValue293 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue294 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue295 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue293), (java.lang.Class)(recoveredValue294));
            if ((recoveredValue295 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue296 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue297 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue298 = ((com.spire.presentation.packages.sprmqda)(recoveredValue297)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue296)).spr_u2501__u2022_((byte[])(recoveredValue298));
               com.spire.presentation.packages.sprpzda recoveredValue299 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue300 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue301 = ((com.spire.presentation.packages.sprmqda)(recoveredValue300)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue299)).spr_u21A1__u215F_((byte[])(recoveredValue301));
               com.spire.presentation.packages.sprpzda recoveredValue302 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue303 = ((com.spire.presentation.packages.sprpzda)(recoveredValue302)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue303;
               com.spire.presentation.packages.sprmqda recoveredValue304 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue305 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue306 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue304), (java.lang.Class)(recoveredValue305));
               if (!((recoveredValue306 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue312 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue312;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue318 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue318;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue319 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue320 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue321 = ((com.spire.presentation.packages.sprmqda)(recoveredValue320)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue319)).spr_u2501__u2022_((byte[])(recoveredValue321));
               com.spire.presentation.packages.sprpzda recoveredValue322 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue323 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue324 = ((com.spire.presentation.packages.sprmqda)(recoveredValue323)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue322)).spr_u21A1__u215F_((byte[])(recoveredValue324));
               com.spire.presentation.packages.sprpzda recoveredValue325 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue326 = ((com.spire.presentation.packages.sprpzda)(recoveredValue325)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue326;
               com.spire.presentation.packages.sprmqda recoveredValue327 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue328 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue329 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue327), (java.lang.Class)(recoveredValue328));
               if (!((recoveredValue329 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue335 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue335;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue341 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue341;
               return;
            }
         }
         }
         case 3: {
         com.spire.presentation.packages.sprzvda recoveredValue343 = new com.spire.presentation.packages.sprzvda();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_ = recoveredValue343;
         int recoveredValue344 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue344 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue345 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue346 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue347 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue345), (java.lang.Class)(recoveredValue346));
            if ((recoveredValue347 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue348 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue349 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue350 = ((com.spire.presentation.packages.sprmqda)(recoveredValue349)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue348)).spr_u2501__u2022_((byte[])(recoveredValue350));
               com.spire.presentation.packages.sprpzda recoveredValue351 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue352 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue353 = ((com.spire.presentation.packages.sprmqda)(recoveredValue352)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue351)).spr_u21A1__u215F_((byte[])(recoveredValue353));
               com.spire.presentation.packages.sprpzda recoveredValue354 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue355 = ((com.spire.presentation.packages.sprpzda)(recoveredValue354)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue355;
               com.spire.presentation.packages.sprmqda recoveredValue356 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue357 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue358 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue356), (java.lang.Class)(recoveredValue357));
               if (!((recoveredValue358 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue364 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue364;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue370 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue370;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue371 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue372 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue373 = ((com.spire.presentation.packages.sprmqda)(recoveredValue372)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue371)).spr_u2501__u2022_((byte[])(recoveredValue373));
               com.spire.presentation.packages.sprpzda recoveredValue374 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue375 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue376 = ((com.spire.presentation.packages.sprmqda)(recoveredValue375)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue374)).spr_u21A1__u215F_((byte[])(recoveredValue376));
               com.spire.presentation.packages.sprpzda recoveredValue377 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue378 = ((com.spire.presentation.packages.sprpzda)(recoveredValue377)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue378;
               com.spire.presentation.packages.sprmqda recoveredValue379 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue380 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue381 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue379), (java.lang.Class)(recoveredValue380));
               if (!((recoveredValue381 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue387 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue387;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue393 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue393;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue394 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            int recoveredValue395 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue394)).spr_u2243__u2517_((int)(recoveredValue395));
            com.spire.presentation.packages.sprpzda recoveredValue396 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue396)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue397 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue398 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue399 = java.lang.Byte.valueOf((byte)(recoveredValue398));
            int recoveredValue400 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue399), (int)(6));
            int recoveredValue401 = (recoveredValue400 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue397)).spr_u2339__u215F_((int)(recoveredValue401));
            com.spire.presentation.packages.sprpzda recoveredValue402 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue403 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue404 = java.lang.Byte.valueOf((byte)(recoveredValue403));
            int recoveredValue405 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue404), (int)(6));
            int recoveredValue406 = (recoveredValue405 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue402)).spr_u2512__u215E_((int)(recoveredValue406));
            com.spire.presentation.packages.sprmqda recoveredValue407 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue408 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue409 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue407), (java.lang.Class)(recoveredValue408));
            if ((recoveredValue409 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue410 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue411 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue412 = ((com.spire.presentation.packages.sprmqda)(recoveredValue411)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue410)).spr_u2501__u2022_((byte[])(recoveredValue412));
               com.spire.presentation.packages.sprpzda recoveredValue413 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue414 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue415 = ((com.spire.presentation.packages.sprmqda)(recoveredValue414)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue413)).spr_u21A1__u215F_((byte[])(recoveredValue415));
               com.spire.presentation.packages.sprpzda recoveredValue416 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue417 = ((com.spire.presentation.packages.sprpzda)(recoveredValue416)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue417;
               com.spire.presentation.packages.sprmqda recoveredValue418 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue419 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue420 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue418), (java.lang.Class)(recoveredValue419));
               if (!((recoveredValue420 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue426 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue426;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue432 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue432;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue433 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue434 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue435 = ((com.spire.presentation.packages.sprmqda)(recoveredValue434)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue433)).spr_u2501__u2022_((byte[])(recoveredValue435));
               com.spire.presentation.packages.sprpzda recoveredValue436 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue437 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue438 = ((com.spire.presentation.packages.sprmqda)(recoveredValue437)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue436)).spr_u21A1__u215F_((byte[])(recoveredValue438));
               com.spire.presentation.packages.sprpzda recoveredValue439 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue440 = ((com.spire.presentation.packages.sprpzda)(recoveredValue439)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue440;
               com.spire.presentation.packages.sprmqda recoveredValue441 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue442 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue443 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue441), (java.lang.Class)(recoveredValue442));
               if (!((recoveredValue443 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue449 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue449;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue455 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue455;
               return;
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.spriyha recoveredValue456 = com.spire.presentation.packages.spriyha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_ = recoveredValue456;
         int recoveredValue457 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue457 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue458 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue459 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue460 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue458), (java.lang.Class)(recoveredValue459));
            if ((recoveredValue460 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue461 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue462 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue463 = ((com.spire.presentation.packages.sprmqda)(recoveredValue462)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue461)).spr_u2501__u2022_((byte[])(recoveredValue463));
               com.spire.presentation.packages.sprpzda recoveredValue464 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue465 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue466 = ((com.spire.presentation.packages.sprmqda)(recoveredValue465)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue464)).spr_u21A1__u215F_((byte[])(recoveredValue466));
               com.spire.presentation.packages.sprpzda recoveredValue467 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue468 = ((com.spire.presentation.packages.sprpzda)(recoveredValue467)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue468;
               com.spire.presentation.packages.sprmqda recoveredValue469 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue470 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue471 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue469), (java.lang.Class)(recoveredValue470));
               if (!((recoveredValue471 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue477 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue477;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue483 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue483;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue484 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue485 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue486 = ((com.spire.presentation.packages.sprmqda)(recoveredValue485)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue484)).spr_u2501__u2022_((byte[])(recoveredValue486));
               com.spire.presentation.packages.sprpzda recoveredValue487 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue488 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue489 = ((com.spire.presentation.packages.sprmqda)(recoveredValue488)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue487)).spr_u21A1__u215F_((byte[])(recoveredValue489));
               com.spire.presentation.packages.sprpzda recoveredValue490 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue491 = ((com.spire.presentation.packages.sprpzda)(recoveredValue490)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue491;
               com.spire.presentation.packages.sprmqda recoveredValue492 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue493 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue494 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue492), (java.lang.Class)(recoveredValue493));
               if (!((recoveredValue494 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue500 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue500;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue506 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue506;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue507 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            int recoveredValue508 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue507)).spr_u2243__u2517_((int)(recoveredValue508));
            com.spire.presentation.packages.sprpzda recoveredValue509 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue509)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue510 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue511 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue512 = java.lang.Byte.valueOf((byte)(recoveredValue511));
            int recoveredValue513 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue512), (int)(6));
            int recoveredValue514 = (recoveredValue513 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue510)).spr_u2339__u215F_((int)(recoveredValue514));
            com.spire.presentation.packages.sprpzda recoveredValue515 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue516 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue517 = java.lang.Byte.valueOf((byte)(recoveredValue516));
            int recoveredValue518 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue517), (int)(6));
            int recoveredValue519 = (recoveredValue518 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue515)).spr_u2512__u215E_((int)(recoveredValue519));
            com.spire.presentation.packages.sprmqda recoveredValue520 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue521 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue522 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue520), (java.lang.Class)(recoveredValue521));
            if ((recoveredValue522 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue523 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue524 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue525 = ((com.spire.presentation.packages.sprmqda)(recoveredValue524)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue523)).spr_u2501__u2022_((byte[])(recoveredValue525));
               com.spire.presentation.packages.sprpzda recoveredValue526 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue527 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue528 = ((com.spire.presentation.packages.sprmqda)(recoveredValue527)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue526)).spr_u21A1__u215F_((byte[])(recoveredValue528));
               com.spire.presentation.packages.sprpzda recoveredValue529 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue530 = ((com.spire.presentation.packages.sprpzda)(recoveredValue529)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue530;
               com.spire.presentation.packages.sprmqda recoveredValue531 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue532 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue533 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue531), (java.lang.Class)(recoveredValue532));
               if (!((recoveredValue533 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue539 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue539;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue545 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue545;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue546 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue547 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue548 = ((com.spire.presentation.packages.sprmqda)(recoveredValue547)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue546)).spr_u2501__u2022_((byte[])(recoveredValue548));
               com.spire.presentation.packages.sprpzda recoveredValue549 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue550 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue551 = ((com.spire.presentation.packages.sprmqda)(recoveredValue550)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue549)).spr_u21A1__u215F_((byte[])(recoveredValue551));
               com.spire.presentation.packages.sprpzda recoveredValue552 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue553 = ((com.spire.presentation.packages.sprpzda)(recoveredValue552)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue553;
               com.spire.presentation.packages.sprmqda recoveredValue554 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue555 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue556 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue554), (java.lang.Class)(recoveredValue555));
               if (!((recoveredValue556 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue562 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue562;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue568 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue568;
               return;
            }
         }
         }
         case 6: {
         com.spire.presentation.packages.spruwha recoveredValue569 = com.spire.presentation.packages.spruwha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_ = recoveredValue569;
         int recoveredValue570 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue570 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue571 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue572 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue573 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue571), (java.lang.Class)(recoveredValue572));
            if ((recoveredValue573 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue574 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue575 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue576 = ((com.spire.presentation.packages.sprmqda)(recoveredValue575)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue574)).spr_u2501__u2022_((byte[])(recoveredValue576));
               com.spire.presentation.packages.sprpzda recoveredValue577 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue578 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue579 = ((com.spire.presentation.packages.sprmqda)(recoveredValue578)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue577)).spr_u21A1__u215F_((byte[])(recoveredValue579));
               com.spire.presentation.packages.sprpzda recoveredValue580 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue581 = ((com.spire.presentation.packages.sprpzda)(recoveredValue580)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue581;
               com.spire.presentation.packages.sprmqda recoveredValue582 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue583 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue584 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue582), (java.lang.Class)(recoveredValue583));
               if (!((recoveredValue584 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue590 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue590;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue596 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue596;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue597 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue598 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue599 = ((com.spire.presentation.packages.sprmqda)(recoveredValue598)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue597)).spr_u2501__u2022_((byte[])(recoveredValue599));
               com.spire.presentation.packages.sprpzda recoveredValue600 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue601 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue602 = ((com.spire.presentation.packages.sprmqda)(recoveredValue601)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue600)).spr_u21A1__u215F_((byte[])(recoveredValue602));
               com.spire.presentation.packages.sprpzda recoveredValue603 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue604 = ((com.spire.presentation.packages.sprpzda)(recoveredValue603)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue604;
               com.spire.presentation.packages.sprmqda recoveredValue605 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue606 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue607 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue605), (java.lang.Class)(recoveredValue606));
               if (!((recoveredValue607 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue613 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue613;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue619 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue619;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue620 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            int recoveredValue621 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue620)).spr_u2243__u2517_((int)(recoveredValue621));
            com.spire.presentation.packages.sprpzda recoveredValue622 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue622)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue623 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue624 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue625 = java.lang.Byte.valueOf((byte)(recoveredValue624));
            int recoveredValue626 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue625), (int)(6));
            int recoveredValue627 = (recoveredValue626 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue623)).spr_u2339__u215F_((int)(recoveredValue627));
            com.spire.presentation.packages.sprpzda recoveredValue628 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
            byte recoveredValue629 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue630 = java.lang.Byte.valueOf((byte)(recoveredValue629));
            int recoveredValue631 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue630), (int)(6));
            int recoveredValue632 = (recoveredValue631 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue628)).spr_u2512__u215E_((int)(recoveredValue632));
            com.spire.presentation.packages.sprmqda recoveredValue633 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue634 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue635 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue633), (java.lang.Class)(recoveredValue634));
            if ((recoveredValue635 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue636 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue637 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue638 = ((com.spire.presentation.packages.sprmqda)(recoveredValue637)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue636)).spr_u2501__u2022_((byte[])(recoveredValue638));
               com.spire.presentation.packages.sprpzda recoveredValue639 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue640 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue641 = ((com.spire.presentation.packages.sprmqda)(recoveredValue640)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue639)).spr_u21A1__u215F_((byte[])(recoveredValue641));
               com.spire.presentation.packages.sprpzda recoveredValue642 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue643 = ((com.spire.presentation.packages.sprpzda)(recoveredValue642)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue643;
               com.spire.presentation.packages.sprmqda recoveredValue644 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue645 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue646 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue644), (java.lang.Class)(recoveredValue645));
               if (!((recoveredValue646 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue652 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue652;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue658 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue658;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue659 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue660 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue661 = ((com.spire.presentation.packages.sprmqda)(recoveredValue660)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue659)).spr_u2501__u2022_((byte[])(recoveredValue661));
               com.spire.presentation.packages.sprpzda recoveredValue662 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprmqda recoveredValue663 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue664 = ((com.spire.presentation.packages.sprmqda)(recoveredValue663)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue662)).spr_u21A1__u215F_((byte[])(recoveredValue664));
               com.spire.presentation.packages.sprpzda recoveredValue665 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2013_;
               com.spire.presentation.packages.sprzea recoveredValue666 = ((com.spire.presentation.packages.sprpzda)(recoveredValue665)).spr_u2500__u215E_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00AC_ = recoveredValue666;
               com.spire.presentation.packages.sprmqda recoveredValue667 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue668 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue669 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue667), (java.lang.Class)(recoveredValue668));
               if (!((recoveredValue669 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue675 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue675;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue681 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue681;
               return;
            }
         }
         }
      }
   }

   private void spr_u258A__u215B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprsnda recoveredValue1 = (com.spire.presentation.packages.sprsnda)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprsnda recoveredValue3 = (com.spire.presentation.packages.sprsnda)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprfjia recoveredValue4 = com.spire.presentation.packages.sprfjia.spr_u2447__u203B_();
               ((com.spire.presentation.packages.sprsnda)(recoveredValue1)).spr_u00A7_ = recoveredValue4;
               int recoveredValue5 = ((com.spire.presentation.packages.sprsnda)(recoveredValue1)).spr_u2031_;
               if (recoveredValue5 != 1) {
                  com.spire.presentation.packages.sprmqda recoveredValue6 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                  java.lang.Class recoveredValue7 = com.spire.presentation.packages.sprvida.class;
                  boolean recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
                  if ((recoveredValue8 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpzda recoveredValue9 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue10 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue11 = ((com.spire.presentation.packages.sprmqda)(recoveredValue10)).spr_u2157__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue9)).spr_u2501__u2022_((byte[])(recoveredValue11));
                     com.spire.presentation.packages.sprpzda recoveredValue12 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue13 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue14 = ((com.spire.presentation.packages.sprmqda)(recoveredValue13)).spr_u3028__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue12)).spr_u21A1__u215F_((byte[])(recoveredValue14));
                     com.spire.presentation.packages.sprpzda recoveredValue15 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprzea recoveredValue16 = ((com.spire.presentation.packages.sprpzda)(recoveredValue15)).spr_u2156__u250B_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue16;
                     com.spire.presentation.packages.sprmqda recoveredValue17 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue18 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue19 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue18));
                     if (!((recoveredValue19 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue25 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue25;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue31 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue31;
                     return;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue32 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue33 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue34 = ((com.spire.presentation.packages.sprmqda)(recoveredValue33)).spr_u322F__u20E0__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue32)).spr_u2501__u2022_((byte[])(recoveredValue34));
                     com.spire.presentation.packages.sprpzda recoveredValue35 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue36 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue37 = ((com.spire.presentation.packages.sprmqda)(recoveredValue36)).spr_u215E__u215C_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue35)).spr_u21A1__u215F_((byte[])(recoveredValue37));
                     com.spire.presentation.packages.sprpzda recoveredValue38 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprzea recoveredValue39 = ((com.spire.presentation.packages.sprpzda)(recoveredValue38)).spr_u2156__u250B_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue39;
                     com.spire.presentation.packages.sprmqda recoveredValue40 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue41 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue42 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue40), (java.lang.Class)(recoveredValue41));
                     if (!((recoveredValue42 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue48 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue48;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue54 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue54;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprpzda recoveredValue55 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                  int recoveredValue56 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue55)).spr_u2243__u2517_((int)(recoveredValue56));
                  com.spire.presentation.packages.sprpzda recoveredValue57 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue57)).spr_u2242__u2592_((int)(1));
                  com.spire.presentation.packages.sprpzda recoveredValue58 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                  byte recoveredValue59 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
                  java.lang.Byte recoveredValue60 = java.lang.Byte.valueOf((byte)(recoveredValue59));
                  int recoveredValue61 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue60), (int)(6));
                  int recoveredValue62 = (recoveredValue61 * 8);
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue58)).spr_u2339__u215F_((int)(recoveredValue62));
                  com.spire.presentation.packages.sprpzda recoveredValue63 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                  byte recoveredValue64 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
                  java.lang.Byte recoveredValue65 = java.lang.Byte.valueOf((byte)(recoveredValue64));
                  int recoveredValue66 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue65), (int)(6));
                  int recoveredValue67 = (recoveredValue66 * 8);
                  ((com.spire.presentation.packages.sprpzda)(recoveredValue63)).spr_u2512__u215E_((int)(recoveredValue67));
                  com.spire.presentation.packages.sprmqda recoveredValue68 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                  java.lang.Class recoveredValue69 = com.spire.presentation.packages.sprvida.class;
                  boolean recoveredValue70 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue68), (java.lang.Class)(recoveredValue69));
                  if ((recoveredValue70 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpzda recoveredValue71 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue72 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue73 = ((com.spire.presentation.packages.sprmqda)(recoveredValue72)).spr_u2157__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue71)).spr_u2501__u2022_((byte[])(recoveredValue73));
                     com.spire.presentation.packages.sprpzda recoveredValue74 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue75 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue76 = ((com.spire.presentation.packages.sprmqda)(recoveredValue75)).spr_u3028__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue74)).spr_u21A1__u215F_((byte[])(recoveredValue76));
                     com.spire.presentation.packages.sprpzda recoveredValue77 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprzea recoveredValue78 = ((com.spire.presentation.packages.sprpzda)(recoveredValue77)).spr_u2156__u250B_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue78;
                     com.spire.presentation.packages.sprmqda recoveredValue79 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue80 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue81 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue79), (java.lang.Class)(recoveredValue80));
                     if (!((recoveredValue81 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue87 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue87;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue93 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue93;
                     return;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue94 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue95 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue96 = ((com.spire.presentation.packages.sprmqda)(recoveredValue95)).spr_u322F__u20E0__u215D_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue94)).spr_u2501__u2022_((byte[])(recoveredValue96));
                     com.spire.presentation.packages.sprpzda recoveredValue97 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprmqda recoveredValue98 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     byte[] recoveredValue99 = ((com.spire.presentation.packages.sprmqda)(recoveredValue98)).spr_u215E__u215C_();
                     ((com.spire.presentation.packages.sprpzda)(recoveredValue97)).spr_u21A1__u215F_((byte[])(recoveredValue99));
                     com.spire.presentation.packages.sprpzda recoveredValue100 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
                     com.spire.presentation.packages.sprzea recoveredValue101 = ((com.spire.presentation.packages.sprpzda)(recoveredValue100)).spr_u2156__u250B_();
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue101;
                     com.spire.presentation.packages.sprmqda recoveredValue102 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
                     java.lang.Class recoveredValue103 = com.spire.presentation.packages.sprvida.class;
                     boolean recoveredValue104 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue102), (java.lang.Class)(recoveredValue103));
                     if (!((recoveredValue104 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprerda recoveredValue110 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                        ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue110;
                        return;
                     }
                     com.spire.presentation.packages.sprerda recoveredValue116 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
                     ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue116;
                     return;
                  }
               }
            }
         }
         }
         case 1: case 5: default: {
         int recoveredValue117 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue117 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue118 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue119 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue120 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue118), (java.lang.Class)(recoveredValue119));
            if ((recoveredValue120 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue121 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue122 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue123 = ((com.spire.presentation.packages.sprmqda)(recoveredValue122)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue121)).spr_u2501__u2022_((byte[])(recoveredValue123));
               com.spire.presentation.packages.sprpzda recoveredValue124 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue125 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue126 = ((com.spire.presentation.packages.sprmqda)(recoveredValue125)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue124)).spr_u21A1__u215F_((byte[])(recoveredValue126));
               com.spire.presentation.packages.sprpzda recoveredValue127 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue128 = ((com.spire.presentation.packages.sprpzda)(recoveredValue127)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue128;
               com.spire.presentation.packages.sprmqda recoveredValue129 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue130 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue131 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue129), (java.lang.Class)(recoveredValue130));
               if (!((recoveredValue131 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue137 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue137;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue143 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue143;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue144 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue145 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue146 = ((com.spire.presentation.packages.sprmqda)(recoveredValue145)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue144)).spr_u2501__u2022_((byte[])(recoveredValue146));
               com.spire.presentation.packages.sprpzda recoveredValue147 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue148 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue149 = ((com.spire.presentation.packages.sprmqda)(recoveredValue148)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue147)).spr_u21A1__u215F_((byte[])(recoveredValue149));
               com.spire.presentation.packages.sprpzda recoveredValue150 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue151 = ((com.spire.presentation.packages.sprpzda)(recoveredValue150)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue151;
               com.spire.presentation.packages.sprmqda recoveredValue152 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue153 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue154 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue152), (java.lang.Class)(recoveredValue153));
               if (!((recoveredValue154 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue160 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue160;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue166 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue166;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue167 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            int recoveredValue168 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue167)).spr_u2243__u2517_((int)(recoveredValue168));
            com.spire.presentation.packages.sprpzda recoveredValue169 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue169)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue170 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue171 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue172 = java.lang.Byte.valueOf((byte)(recoveredValue171));
            int recoveredValue173 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue172), (int)(6));
            int recoveredValue174 = (recoveredValue173 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue170)).spr_u2339__u215F_((int)(recoveredValue174));
            com.spire.presentation.packages.sprpzda recoveredValue175 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue176 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue177 = java.lang.Byte.valueOf((byte)(recoveredValue176));
            int recoveredValue178 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue177), (int)(6));
            int recoveredValue179 = (recoveredValue178 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue175)).spr_u2512__u215E_((int)(recoveredValue179));
            com.spire.presentation.packages.sprmqda recoveredValue180 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue181 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue182 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue180), (java.lang.Class)(recoveredValue181));
            if ((recoveredValue182 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue183 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue184 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue185 = ((com.spire.presentation.packages.sprmqda)(recoveredValue184)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue183)).spr_u2501__u2022_((byte[])(recoveredValue185));
               com.spire.presentation.packages.sprpzda recoveredValue186 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue187 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue188 = ((com.spire.presentation.packages.sprmqda)(recoveredValue187)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue186)).spr_u21A1__u215F_((byte[])(recoveredValue188));
               com.spire.presentation.packages.sprpzda recoveredValue189 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue190 = ((com.spire.presentation.packages.sprpzda)(recoveredValue189)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue190;
               com.spire.presentation.packages.sprmqda recoveredValue191 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue192 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue193 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue191), (java.lang.Class)(recoveredValue192));
               if (!((recoveredValue193 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue199 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue199;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue205 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue205;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue206 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue207 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue208 = ((com.spire.presentation.packages.sprmqda)(recoveredValue207)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue206)).spr_u2501__u2022_((byte[])(recoveredValue208));
               com.spire.presentation.packages.sprpzda recoveredValue209 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue210 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue211 = ((com.spire.presentation.packages.sprmqda)(recoveredValue210)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue209)).spr_u21A1__u215F_((byte[])(recoveredValue211));
               com.spire.presentation.packages.sprpzda recoveredValue212 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue213 = ((com.spire.presentation.packages.sprpzda)(recoveredValue212)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue213;
               com.spire.presentation.packages.sprmqda recoveredValue214 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue215 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue216 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue214), (java.lang.Class)(recoveredValue215));
               if (!((recoveredValue216 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue222 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue222;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue228 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue228;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprouha recoveredValue229 = com.spire.presentation.packages.sprouha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_ = recoveredValue229;
         int recoveredValue230 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue230 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue231 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue232 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue233 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue231), (java.lang.Class)(recoveredValue232));
            if ((recoveredValue233 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue234 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue235 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue236 = ((com.spire.presentation.packages.sprmqda)(recoveredValue235)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue234)).spr_u2501__u2022_((byte[])(recoveredValue236));
               com.spire.presentation.packages.sprpzda recoveredValue237 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue238 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue239 = ((com.spire.presentation.packages.sprmqda)(recoveredValue238)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue237)).spr_u21A1__u215F_((byte[])(recoveredValue239));
               com.spire.presentation.packages.sprpzda recoveredValue240 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue241 = ((com.spire.presentation.packages.sprpzda)(recoveredValue240)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue241;
               com.spire.presentation.packages.sprmqda recoveredValue242 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue243 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue244 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue242), (java.lang.Class)(recoveredValue243));
               if (!((recoveredValue244 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue250 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue250;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue256 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue256;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue257 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue258 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue259 = ((com.spire.presentation.packages.sprmqda)(recoveredValue258)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue257)).spr_u2501__u2022_((byte[])(recoveredValue259));
               com.spire.presentation.packages.sprpzda recoveredValue260 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue261 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue262 = ((com.spire.presentation.packages.sprmqda)(recoveredValue261)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue260)).spr_u21A1__u215F_((byte[])(recoveredValue262));
               com.spire.presentation.packages.sprpzda recoveredValue263 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue264 = ((com.spire.presentation.packages.sprpzda)(recoveredValue263)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue264;
               com.spire.presentation.packages.sprmqda recoveredValue265 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue266 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue267 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue265), (java.lang.Class)(recoveredValue266));
               if (!((recoveredValue267 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue273 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue273;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue279 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue279;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue280 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            int recoveredValue281 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue280)).spr_u2243__u2517_((int)(recoveredValue281));
            com.spire.presentation.packages.sprpzda recoveredValue282 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue282)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue283 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue284 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue285 = java.lang.Byte.valueOf((byte)(recoveredValue284));
            int recoveredValue286 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue285), (int)(6));
            int recoveredValue287 = (recoveredValue286 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue283)).spr_u2339__u215F_((int)(recoveredValue287));
            com.spire.presentation.packages.sprpzda recoveredValue288 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue289 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue290 = java.lang.Byte.valueOf((byte)(recoveredValue289));
            int recoveredValue291 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue290), (int)(6));
            int recoveredValue292 = (recoveredValue291 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue288)).spr_u2512__u215E_((int)(recoveredValue292));
            com.spire.presentation.packages.sprmqda recoveredValue293 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue294 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue295 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue293), (java.lang.Class)(recoveredValue294));
            if ((recoveredValue295 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue296 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue297 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue298 = ((com.spire.presentation.packages.sprmqda)(recoveredValue297)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue296)).spr_u2501__u2022_((byte[])(recoveredValue298));
               com.spire.presentation.packages.sprpzda recoveredValue299 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue300 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue301 = ((com.spire.presentation.packages.sprmqda)(recoveredValue300)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue299)).spr_u21A1__u215F_((byte[])(recoveredValue301));
               com.spire.presentation.packages.sprpzda recoveredValue302 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue303 = ((com.spire.presentation.packages.sprpzda)(recoveredValue302)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue303;
               com.spire.presentation.packages.sprmqda recoveredValue304 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue305 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue306 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue304), (java.lang.Class)(recoveredValue305));
               if (!((recoveredValue306 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue312 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue312;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue318 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue318;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue319 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue320 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue321 = ((com.spire.presentation.packages.sprmqda)(recoveredValue320)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue319)).spr_u2501__u2022_((byte[])(recoveredValue321));
               com.spire.presentation.packages.sprpzda recoveredValue322 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue323 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue324 = ((com.spire.presentation.packages.sprmqda)(recoveredValue323)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue322)).spr_u21A1__u215F_((byte[])(recoveredValue324));
               com.spire.presentation.packages.sprpzda recoveredValue325 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue326 = ((com.spire.presentation.packages.sprpzda)(recoveredValue325)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue326;
               com.spire.presentation.packages.sprmqda recoveredValue327 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue328 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue329 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue327), (java.lang.Class)(recoveredValue328));
               if (!((recoveredValue329 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue335 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue335;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue341 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue341;
               return;
            }
         }
         }
         case 3: {
         com.spire.presentation.packages.sprzvda recoveredValue343 = new com.spire.presentation.packages.sprzvda();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_ = recoveredValue343;
         int recoveredValue344 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue344 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue345 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue346 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue347 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue345), (java.lang.Class)(recoveredValue346));
            if ((recoveredValue347 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue348 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue349 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue350 = ((com.spire.presentation.packages.sprmqda)(recoveredValue349)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue348)).spr_u2501__u2022_((byte[])(recoveredValue350));
               com.spire.presentation.packages.sprpzda recoveredValue351 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue352 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue353 = ((com.spire.presentation.packages.sprmqda)(recoveredValue352)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue351)).spr_u21A1__u215F_((byte[])(recoveredValue353));
               com.spire.presentation.packages.sprpzda recoveredValue354 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue355 = ((com.spire.presentation.packages.sprpzda)(recoveredValue354)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue355;
               com.spire.presentation.packages.sprmqda recoveredValue356 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue357 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue358 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue356), (java.lang.Class)(recoveredValue357));
               if (!((recoveredValue358 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue364 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue364;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue370 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue370;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue371 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue372 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue373 = ((com.spire.presentation.packages.sprmqda)(recoveredValue372)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue371)).spr_u2501__u2022_((byte[])(recoveredValue373));
               com.spire.presentation.packages.sprpzda recoveredValue374 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue375 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue376 = ((com.spire.presentation.packages.sprmqda)(recoveredValue375)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue374)).spr_u21A1__u215F_((byte[])(recoveredValue376));
               com.spire.presentation.packages.sprpzda recoveredValue377 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue378 = ((com.spire.presentation.packages.sprpzda)(recoveredValue377)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue378;
               com.spire.presentation.packages.sprmqda recoveredValue379 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue380 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue381 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue379), (java.lang.Class)(recoveredValue380));
               if (!((recoveredValue381 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue387 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue387;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue393 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue393;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue394 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            int recoveredValue395 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue394)).spr_u2243__u2517_((int)(recoveredValue395));
            com.spire.presentation.packages.sprpzda recoveredValue396 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue396)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue397 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue398 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue399 = java.lang.Byte.valueOf((byte)(recoveredValue398));
            int recoveredValue400 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue399), (int)(6));
            int recoveredValue401 = (recoveredValue400 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue397)).spr_u2339__u215F_((int)(recoveredValue401));
            com.spire.presentation.packages.sprpzda recoveredValue402 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue403 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue404 = java.lang.Byte.valueOf((byte)(recoveredValue403));
            int recoveredValue405 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue404), (int)(6));
            int recoveredValue406 = (recoveredValue405 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue402)).spr_u2512__u215E_((int)(recoveredValue406));
            com.spire.presentation.packages.sprmqda recoveredValue407 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue408 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue409 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue407), (java.lang.Class)(recoveredValue408));
            if ((recoveredValue409 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue410 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue411 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue412 = ((com.spire.presentation.packages.sprmqda)(recoveredValue411)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue410)).spr_u2501__u2022_((byte[])(recoveredValue412));
               com.spire.presentation.packages.sprpzda recoveredValue413 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue414 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue415 = ((com.spire.presentation.packages.sprmqda)(recoveredValue414)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue413)).spr_u21A1__u215F_((byte[])(recoveredValue415));
               com.spire.presentation.packages.sprpzda recoveredValue416 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue417 = ((com.spire.presentation.packages.sprpzda)(recoveredValue416)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue417;
               com.spire.presentation.packages.sprmqda recoveredValue418 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue419 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue420 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue418), (java.lang.Class)(recoveredValue419));
               if (!((recoveredValue420 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue426 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue426;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue432 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue432;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue433 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue434 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue435 = ((com.spire.presentation.packages.sprmqda)(recoveredValue434)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue433)).spr_u2501__u2022_((byte[])(recoveredValue435));
               com.spire.presentation.packages.sprpzda recoveredValue436 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue437 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue438 = ((com.spire.presentation.packages.sprmqda)(recoveredValue437)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue436)).spr_u21A1__u215F_((byte[])(recoveredValue438));
               com.spire.presentation.packages.sprpzda recoveredValue439 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue440 = ((com.spire.presentation.packages.sprpzda)(recoveredValue439)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue440;
               com.spire.presentation.packages.sprmqda recoveredValue441 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue442 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue443 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue441), (java.lang.Class)(recoveredValue442));
               if (!((recoveredValue443 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue449 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue449;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue455 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue455;
               return;
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.spriyha recoveredValue456 = com.spire.presentation.packages.spriyha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_ = recoveredValue456;
         int recoveredValue457 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue457 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue458 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue459 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue460 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue458), (java.lang.Class)(recoveredValue459));
            if ((recoveredValue460 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue461 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue462 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue463 = ((com.spire.presentation.packages.sprmqda)(recoveredValue462)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue461)).spr_u2501__u2022_((byte[])(recoveredValue463));
               com.spire.presentation.packages.sprpzda recoveredValue464 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue465 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue466 = ((com.spire.presentation.packages.sprmqda)(recoveredValue465)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue464)).spr_u21A1__u215F_((byte[])(recoveredValue466));
               com.spire.presentation.packages.sprpzda recoveredValue467 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue468 = ((com.spire.presentation.packages.sprpzda)(recoveredValue467)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue468;
               com.spire.presentation.packages.sprmqda recoveredValue469 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue470 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue471 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue469), (java.lang.Class)(recoveredValue470));
               if (!((recoveredValue471 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue477 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue477;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue483 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue483;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue484 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue485 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue486 = ((com.spire.presentation.packages.sprmqda)(recoveredValue485)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue484)).spr_u2501__u2022_((byte[])(recoveredValue486));
               com.spire.presentation.packages.sprpzda recoveredValue487 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue488 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue489 = ((com.spire.presentation.packages.sprmqda)(recoveredValue488)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue487)).spr_u21A1__u215F_((byte[])(recoveredValue489));
               com.spire.presentation.packages.sprpzda recoveredValue490 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue491 = ((com.spire.presentation.packages.sprpzda)(recoveredValue490)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue491;
               com.spire.presentation.packages.sprmqda recoveredValue492 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue493 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue494 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue492), (java.lang.Class)(recoveredValue493));
               if (!((recoveredValue494 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue500 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue500;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue506 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue506;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue507 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            int recoveredValue508 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue507)).spr_u2243__u2517_((int)(recoveredValue508));
            com.spire.presentation.packages.sprpzda recoveredValue509 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue509)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue510 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue511 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue512 = java.lang.Byte.valueOf((byte)(recoveredValue511));
            int recoveredValue513 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue512), (int)(6));
            int recoveredValue514 = (recoveredValue513 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue510)).spr_u2339__u215F_((int)(recoveredValue514));
            com.spire.presentation.packages.sprpzda recoveredValue515 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue516 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue517 = java.lang.Byte.valueOf((byte)(recoveredValue516));
            int recoveredValue518 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue517), (int)(6));
            int recoveredValue519 = (recoveredValue518 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue515)).spr_u2512__u215E_((int)(recoveredValue519));
            com.spire.presentation.packages.sprmqda recoveredValue520 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue521 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue522 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue520), (java.lang.Class)(recoveredValue521));
            if ((recoveredValue522 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue523 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue524 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue525 = ((com.spire.presentation.packages.sprmqda)(recoveredValue524)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue523)).spr_u2501__u2022_((byte[])(recoveredValue525));
               com.spire.presentation.packages.sprpzda recoveredValue526 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue527 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue528 = ((com.spire.presentation.packages.sprmqda)(recoveredValue527)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue526)).spr_u21A1__u215F_((byte[])(recoveredValue528));
               com.spire.presentation.packages.sprpzda recoveredValue529 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue530 = ((com.spire.presentation.packages.sprpzda)(recoveredValue529)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue530;
               com.spire.presentation.packages.sprmqda recoveredValue531 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue532 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue533 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue531), (java.lang.Class)(recoveredValue532));
               if (!((recoveredValue533 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue539 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue539;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue545 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue545;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue546 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue547 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue548 = ((com.spire.presentation.packages.sprmqda)(recoveredValue547)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue546)).spr_u2501__u2022_((byte[])(recoveredValue548));
               com.spire.presentation.packages.sprpzda recoveredValue549 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue550 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue551 = ((com.spire.presentation.packages.sprmqda)(recoveredValue550)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue549)).spr_u21A1__u215F_((byte[])(recoveredValue551));
               com.spire.presentation.packages.sprpzda recoveredValue552 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue553 = ((com.spire.presentation.packages.sprpzda)(recoveredValue552)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue553;
               com.spire.presentation.packages.sprmqda recoveredValue554 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue555 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue556 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue554), (java.lang.Class)(recoveredValue555));
               if (!((recoveredValue556 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue562 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue562;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue568 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue568;
               return;
            }
         }
         }
         case 6: {
         com.spire.presentation.packages.spruwha recoveredValue569 = com.spire.presentation.packages.spruwha.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_ = recoveredValue569;
         int recoveredValue570 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
         if (recoveredValue570 != 1) {
            com.spire.presentation.packages.sprmqda recoveredValue571 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue572 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue573 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue571), (java.lang.Class)(recoveredValue572));
            if ((recoveredValue573 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue574 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue575 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue576 = ((com.spire.presentation.packages.sprmqda)(recoveredValue575)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue574)).spr_u2501__u2022_((byte[])(recoveredValue576));
               com.spire.presentation.packages.sprpzda recoveredValue577 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue578 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue579 = ((com.spire.presentation.packages.sprmqda)(recoveredValue578)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue577)).spr_u21A1__u215F_((byte[])(recoveredValue579));
               com.spire.presentation.packages.sprpzda recoveredValue580 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue581 = ((com.spire.presentation.packages.sprpzda)(recoveredValue580)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue581;
               com.spire.presentation.packages.sprmqda recoveredValue582 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue583 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue584 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue582), (java.lang.Class)(recoveredValue583));
               if (!((recoveredValue584 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue590 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue590;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue596 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue596;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue597 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue598 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue599 = ((com.spire.presentation.packages.sprmqda)(recoveredValue598)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue597)).spr_u2501__u2022_((byte[])(recoveredValue599));
               com.spire.presentation.packages.sprpzda recoveredValue600 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue601 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue602 = ((com.spire.presentation.packages.sprmqda)(recoveredValue601)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue600)).spr_u21A1__u215F_((byte[])(recoveredValue602));
               com.spire.presentation.packages.sprpzda recoveredValue603 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue604 = ((com.spire.presentation.packages.sprpzda)(recoveredValue603)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue604;
               com.spire.presentation.packages.sprmqda recoveredValue605 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue606 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue607 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue605), (java.lang.Class)(recoveredValue606));
               if (!((recoveredValue607 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue613 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue613;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue619 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue619;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue620 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            int recoveredValue621 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue620)).spr_u2243__u2517_((int)(recoveredValue621));
            com.spire.presentation.packages.sprpzda recoveredValue622 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprpzda)(recoveredValue622)).spr_u2242__u2592_((int)(1));
            com.spire.presentation.packages.sprpzda recoveredValue623 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue624 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2022_;
            java.lang.Byte recoveredValue625 = java.lang.Byte.valueOf((byte)(recoveredValue624));
            int recoveredValue626 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue625), (int)(6));
            int recoveredValue627 = (recoveredValue626 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue623)).spr_u2339__u215F_((int)(recoveredValue627));
            com.spire.presentation.packages.sprpzda recoveredValue628 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
            byte recoveredValue629 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2021_;
            java.lang.Byte recoveredValue630 = java.lang.Byte.valueOf((byte)(recoveredValue629));
            int recoveredValue631 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue630), (int)(6));
            int recoveredValue632 = (recoveredValue631 * 8);
            ((com.spire.presentation.packages.sprpzda)(recoveredValue628)).spr_u2512__u215E_((int)(recoveredValue632));
            com.spire.presentation.packages.sprmqda recoveredValue633 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
            java.lang.Class recoveredValue634 = com.spire.presentation.packages.sprvida.class;
            boolean recoveredValue635 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue633), (java.lang.Class)(recoveredValue634));
            if ((recoveredValue635 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpzda recoveredValue636 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue637 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue638 = ((com.spire.presentation.packages.sprmqda)(recoveredValue637)).spr_u2157__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue636)).spr_u2501__u2022_((byte[])(recoveredValue638));
               com.spire.presentation.packages.sprpzda recoveredValue639 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue640 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue641 = ((com.spire.presentation.packages.sprmqda)(recoveredValue640)).spr_u3028__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue639)).spr_u21A1__u215F_((byte[])(recoveredValue641));
               com.spire.presentation.packages.sprpzda recoveredValue642 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue643 = ((com.spire.presentation.packages.sprpzda)(recoveredValue642)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue643;
               com.spire.presentation.packages.sprmqda recoveredValue644 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue645 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue646 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue644), (java.lang.Class)(recoveredValue645));
               if (!((recoveredValue646 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue652 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue652;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue658 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue658;
               return;
            } else {
               com.spire.presentation.packages.sprpzda recoveredValue659 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue660 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue661 = ((com.spire.presentation.packages.sprmqda)(recoveredValue660)).spr_u322F__u20E0__u215D_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue659)).spr_u2501__u2022_((byte[])(recoveredValue661));
               com.spire.presentation.packages.sprpzda recoveredValue662 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqda recoveredValue663 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               byte[] recoveredValue664 = ((com.spire.presentation.packages.sprmqda)(recoveredValue663)).spr_u215E__u215C_();
               ((com.spire.presentation.packages.sprpzda)(recoveredValue662)).spr_u21A1__u215F_((byte[])(recoveredValue664));
               com.spire.presentation.packages.sprpzda recoveredValue665 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprzea recoveredValue666 = ((com.spire.presentation.packages.sprpzda)(recoveredValue665)).spr_u2156__u250B_();
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u203B_ = recoveredValue666;
               com.spire.presentation.packages.sprmqda recoveredValue667 = ((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_;
               java.lang.Class recoveredValue668 = com.spire.presentation.packages.sprvida.class;
               boolean recoveredValue669 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue667), (java.lang.Class)(recoveredValue668));
               if (!((recoveredValue669 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprerda recoveredValue675 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2593__u215D_())));
                  ((com.spire.presentation.packages.sprsnda)(this)).spr_u00A9_ = recoveredValue675;
                  return;
               }
               com.spire.presentation.packages.sprerda recoveredValue681 = new com.spire.presentation.packages.sprerda((com.spire.presentation.packages.spryhda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2154__u215B_())), (byte[])((((com.spire.presentation.packages.sprgida)((((com.spire.presentation.packages.sprmqda)((((com.spire.presentation.packages.sprsnda)(this)).spr_u2046_))).spr_u252C__u215D_()))).spr_u2153__u215D_())));
               ((com.spire.presentation.packages.sprsnda)(this)).spr_u2018_ = recoveredValue681;
               return;
            }
         }
         }
      }
   }
}
