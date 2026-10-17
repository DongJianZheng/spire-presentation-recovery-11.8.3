package com.spire.presentation.packages;

public class sprigfa extends spreffa {
   private final byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   public static final int spr_u201C_ = 8;
   public static final int spr_u2018_ = 14;
   public static final byte spr_u2020_ = -1;
   private final byte[] spr_u2026_;
   public static final int spr_u203C_ = 3;
   public static final byte spr_u201D_ = 11;

   public void spr_u258F__u2026__uFEFF__u2014_/* $VF was: spr▏…﻿— */(byte[] abyte) {
      if (this.spr_u00B6_ != abyte) {
         this.spr_u00B6_ = abyte;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public String spr_u233A__u2026__uFEFF__u2014_/* $VF was: spr⌺…﻿— */() {
      String s = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u2019_, 0, 8);
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(0, 9);
      return sprraia.spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(s, achar);
   }

   public byte[] spr_u2582__u2026__uFEFF__u2014_/* $VF was: spr▂…﻿— */() {
      return this.spr_u00B6_;
   }

   public void spr_u232C__u2026__uFEFF__u2014_/* $VF was: spr⌬…﻿— */(byte[] abyte) {
      sprigfa sprigfa;
      if (abyte == null) {
         sprigfa = this;
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, 3);
      } else {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_),
            0,
            sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(abyte.length, 3)
         );
         if (abyte.length < 3) {
            sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), abyte.length, 3 - abyte.length);
         }

         sprigfa = this;
      }

      sprigfa.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
   }

   public sprigfa() {
      byte[] abyte1 = new byte[3];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[8];
      boolean flag = true;
      this.spr_u2019_ = abyte;
   }

   public byte[] spr_u2595__u2026__uFEFF__u2014_/* $VF was: spr▕…﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)33);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)11);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2019_, 0, 8);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, 3);
      sprbifa.spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(this.spr_u00B6_, spreen);
   }

   public void spr_u258D__u00B6__uFEFF__u2014_/* $VF was: spr▍¶﻿— */(String s) {
      sprigfa sprigfa;
      if (s == null) {
         sprigfa = this;
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, 8);
      } else {
         byte[] abyte;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s)),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_),
            0,
            sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(abyte.length, 8)
         );
         if (abyte.length < 8) {
            sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), abyte.length, 8 - abyte.length);
         }

         sprigfa = this;
      }

      sprigfa.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
   }

   public sprigfa(String s, byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[3];
      boolean flag1 = true;
      this.spr_u2026_ = abyte3;
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      this.spr_u2019_ = abyte2;
      this.spr_u258D__u00B6__uFEFF__u2014_/* $VF was: spr▍¶﻿— */(s);
      this.spr_u232C__u2026__uFEFF__u2014_/* $VF was: spr⌬…﻿— */(abyte);
      this.spr_u258F__u2026__uFEFF__u2014_/* $VF was: spr▏…﻿— */(abyte1);
      this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(false);
   }
}
