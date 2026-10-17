package com.spire.presentation.packages;

public abstract class sprifia extends sprzuda {
   private sprbuda spr_u2018_;
   private String spr_u2020_;
   private spryhda spr_u2026_;
   private boolean spr_u203C_ = false;
   private int spr_u201D_ = 64;

   public String spr_u258A__u215C_/* $VF was: spr▊⅜ */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return (byte[])super.spr_u2447_/* $VF was: spr⑇ */().clone();
   }

   public static sprifia spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprifia)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   public void spr_u2500__u222E__uFEFF__u2014_/* $VF was: spr─∮﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         throw new sprofia("HMACSHA1");
      }

      if (!this.spr_u203C_) {
         this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
         this.spr_u203C_ = true;
      }

      this.spr_u253A__u2339_/* $VF was: spr┺⌹ */().spr_u222F__u215E_/* $VF was: spr∯⅞ */(abyte, i, j);
   }

   public static sprifia spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.HMAC");
   }

   public int spr_u21AE__u222C__uFEFF__u2014_/* $VF was: spr↮∬﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      if (this.spr_u203C_) {
         throw new sprofia(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("N_GQ"));
      }

      this.spr_u203C_ = false;
      this.spr_u253A__u2339_/* $VF was: spr┺⌹ */().spr_u250A__u2018_/* $VF was: spr┊‘ */();
      byte[] abyte = this.spr_u2554__u215E_/* $VF was: spr╔⅞ */(this.spr_u2447_/* $VF was: spr⑇ */(), (byte)54);
      this.spr_u2026_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u253A__u2339_/* $VF was: spr┺⌹ */().spr_u2103__u215E_/* $VF was: spr℃⅞ */(abyte);
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte, 0, abyte.length);
   }

   public void spr_u2444__u215F_/* $VF was: spr⑄⅟ */(String s) {
      this.spr_u2020_ = s;
      this.spr_u2026_ = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u2020_);
   }

   public sprbuda spr_u253A__u2339_/* $VF was: spr┺⌹ */() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprbuda(this.spr_u2026_, this.spr_u21AE__u222C__uFEFF__u2014_/* $VF was: spr↮∬﻿— */() >> 3);
      }

      return this.spr_u2018_;
   }

   @Override
   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte != null && abyte.length > this.spr_u21AE__u222C__uFEFF__u2014_/* $VF was: spr↮∬﻿— */()) {
         super.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u2026_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte));
      } else {
         super.spr_u2501__u2022_/* $VF was: spr━• */((byte[])abyte.clone());
      }
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      if (this.spr_u203C_) {
         throw new sprofia(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u00116\u001f"));
      }

      this.spr_u203C_ = false;
      this.spr_u253A__u2339_/* $VF was: spr┺⌹ */().spr_u2502__u00AE_/* $VF was: spr│® */();
      byte[] abyte = this.spr_u2026_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      byte[] abyte1 = this.spr_u2554__u215E_/* $VF was: spr╔⅞ */(this.spr_u2447_/* $VF was: spr⑇ */(), (byte)92);
      this.spr_u2026_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2026_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte1, 0, abyte1.length, abyte1, 0);
      this.spr_u2026_.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte, 0, abyte.length);
      byte[] abyte2 = this.spr_u2026_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      this.spr_u2026_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte1, 0, abyte1.length);
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte, 0, abyte.length);
      return abyte2;
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u203C_) {
         super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
      }
   }

   private byte[] spr_u2554__u215E_(byte[] arg0, byte arg1) {
      byte[] var10000 = new byte[this.spr_u21AE__u222C__uFEFF__u2014_()];
      byte var10002 = 1;
      byte[] var3 = var10000;

      int var4;
      for(int var6 = var4 = 0; var6 < arg0.length; var6 = var4) {
         int var10001 = var4;
         var10002 = (byte)(arg0[var4] & 255 ^ arg1 & 255);
         ++var4;
         var3[var10001] = var10002;
      }

      for(int var7 = var4 = arg0.length; var7 < this.spr_u21AE__u222C__uFEFF__u2014_(); var7 = var4) {
         var3[var4++] = (byte)arg1;
      }

      return var3;
   }
}
