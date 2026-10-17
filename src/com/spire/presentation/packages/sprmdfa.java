package com.spire.presentation.packages;

public class sprmdfa extends spreffa {
   private byte spr_u2021_;
   public static final byte spr_u2022_ = 12;
   private byte spr_u00AE_;
   public static final byte spr_u00A9_ = 1;
   private byte[] spr_u2019_;
   private byte spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   public static final byte spr_u2020_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)12, 6) + 3);
   private int spr_u2026_;
   private int spr_u203C_;
   private byte spr_u201D_;

   public sprmdfa() {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = 32;
      this.spr_u2019_ = abyte;
   }

   public void spr_u00A7__u2018__uFEFF__u2014_/* $VF was: spr§‘﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("value");
      }

      if (abyte.length < 1) {
         throw new sprawja("value", sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fJ~R;_-J~\u000f~Z?J?\u001e<G*[~W-\u001e,[/K7L;Zp"));
      }

      if (abyte != this.spr_u2019_) {
         this.spr_u2019_ = abyte;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public byte spr_u2557__u2026__uFEFF__u2014_/* $VF was: spr╗…﻿— */() {
      return this.spr_u00B6_;
   }

   public void spr_u2544__u2026__uFEFF__u2014_/* $VF was: spr╄…﻿— */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8)) {
         this.spr_u2026_ = i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public void spr_u322F__u20E0__u00B6__uFEFF__u2014_/* $VF was: spr㈯⃠¶﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2021_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u2021_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public byte[] spr_u2102__u00B6__uFEFF__u2014_/* $VF was: sprℂ¶﻿— */() {
      return this.spr_u2019_;
   }

   public void spr_u257D__u00B6__uFEFF__u2014_/* $VF was: spr╽¶﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00B6_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u00B6_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public sprmdfa(int i, int j, int k, int l, byte i1, byte j1, byte k1, byte l1, byte[] abyte) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = 32;
      this.spr_u2019_ = abyte1;
      this.spr_u201C_ = i;
      this.spr_u2018_ = j;
      this.spr_u2026_ = k;
      this.spr_u203C_ = l;
      this.spr_u201D_ = (byte)i1;
      this.spr_u00B6_ = (byte)j1;
      this.spr_u2021_ = (byte)k1;
      this.spr_u00AE_ = (byte)l1;
      this.spr_u2019_ = abyte;
   }

   public void spr_u25D1__u00B6__uFEFF__u2014_/* $VF was: spr◑¶﻿— */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u201C_, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8)) {
         this.spr_u201C_ = i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public byte spr_u322D__u20DF__u2026__uFEFF__u2014_/* $VF was: spr㈭⃟…﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_uFEFF__u2014__u2026__uFEFF__u2014_/* $VF was: spr﻿—…﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00AE_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u00AE_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public void spr_u222C__u2026__uFEFF__u2014_/* $VF was: spr∬…﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u201D_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public void spr_u2545__u2026__uFEFF__u2014_/* $VF was: spr╅…﻿— */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u203C_, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8)) {
         this.spr_u203C_ = i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   @Override
   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)33);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)1);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)12);
      byte[] abyte = new byte[2];
      boolean flag = true;
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u201C_), 0, 2);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u2018_), 0, 2);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u2026_), 0, 2);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u203C_), 0, 2);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u201D_);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u00B6_);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2021_);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u00AE_);
      sprbifa.spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(this.spr_u2019_, spreen);
   }

   public byte spr_u322C__u20DD__u2026__uFEFF__u2014_/* $VF was: spr㈬⃝…﻿— */() {
      return this.spr_u2021_;
   }

   public int spr_u2551__u2026__uFEFF__u2014_/* $VF was: spr║…﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_uFEFF__u2014__u2018__uFEFF__u2014_/* $VF was: spr﻿—‘﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2587__u2026__uFEFF__u2014_/* $VF was: spr▇…﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2594__u00B6__uFEFF__u2014_/* $VF was: spr▔¶﻿— */() {
      return this.spr_u201D_;
   }

   public int spr_u2013__u2018__uFEFF__u2014_/* $VF was: spr–‘﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2588__u00B6__uFEFF__u2014_/* $VF was: spr█¶﻿— */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2018_, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8)) {
         this.spr_u2018_ = i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }
}
