package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprvrca {
   private String spr_u2022_;
   private int spr_u00AE_;
   private String spr_u00A9_;
   private String spr_u2019_;
   private int spr_u00B6_ = -1;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_;

   public void spr_u21C6__u3028_/* $VF was: spr⇆〨 */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2018_ != null) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptProviderType", this.spr_u201C_);
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptAlgorithmClass", this.spr_u00A9_);
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptAlgorithmType", this.spr_u2019_);
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptAlgorithmSid", Integer.toString(this.spr_u00B6_));
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("spinCount", Integer.toString(this.spr_u00AE_));
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("saltData", this.spr_u2020_);
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("hashData", this.spr_u2018_);
         if (this.spr_u201D_ != null) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptProvider", this.spr_u201D_);
         }

         if (this.spr_u2031_ != -1) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("algIdExt", Integer.toString(this.spr_u2031_));
         }

         if (this.spr_u2022_ != null) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("algIdExtSource", this.spr_u2022_);
         }

         if (this.spr_u2026_ != -1) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptProviderTypeExt", Integer.toString(this.spr_u2026_));
         }

         if (this.spr_u203C_ != null) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cryptProviderTypeExtSource", this.spr_u203C_);
         }
      }
   }

   public boolean spr_u222E__u322E__u20DE_/* $VF was: spr∮㈮⃞ */() {
      return this.spr_u2018_ != null;
   }

   public void spr_u253E__u322E__u20DE_/* $VF was: spr┾㈮⃞ */() {
      this.spr_u201C_ = null;
      this.spr_u00A9_ = null;
      this.spr_u2019_ = null;
      this.spr_u00B6_ = -1;
      this.spr_u00AE_ = -1;
      this.spr_u2020_ = null;
      this.spr_u2018_ = null;
      this.spr_u201D_ = null;
      this.spr_u2031_ = -1;
      this.spr_u2022_ = null;
      this.spr_u2026_ = -1;
      this.spr_u203C_ = null;
   }

   public sprvrca() {
      this.spr_u00AE_ = -1;
      this.spr_u2031_ = -1;
      this.spr_u2026_ = -1;
   }

   public void spr_u257C__u3181_/* $VF was: spr╼ㆁ */(String s) {
      byte[] abyte4 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte4;
      new sprbqha().spr_u2550__u222D__uFEFF__u2014_/* $VF was: spr═∭﻿— */(abyte);
      byte[] abyte1 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      abyte4 = new byte[abyte.length + abyte1.length];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      int i = 100000;
      sprrtha a;
      abyte2 = (a = new sprrtha()).spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
      abyte4 = new byte[4];
      flag = true;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         byte[] axx = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(ax);
         abyte2 = this.spr_u2582__u2156_/* $VF was: spr▂⅖ */(axx, abyte2);
         ax++;
         abyte2 = a.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
      }

      this.spr_u201C_ = "rsaFull";
      this.spr_u00A9_ = "hash";
      this.spr_u2019_ = "typeAny";
      this.spr_u00B6_ = 4;
      this.spr_u00AE_ = i;
      this.spr_u2020_ = sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(abyte);
      this.spr_u2018_ = sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(abyte2);
      this.spr_u201D_ = null;
      this.spr_u2031_ = -1;
      this.spr_u2022_ = null;
      this.spr_u2026_ = -1;
      this.spr_u203C_ = null;
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         this.spr_u201C_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("cryptProviderType", "", null);
         this.spr_u00A9_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("cryptAlgorithmClass", "", null);
         this.spr_u2019_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("cryptAlgorithmType", "", null);
         this.spr_u00B6_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("cryptAlgorithmSid", "", -1);
         this.spr_u00AE_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("spinCount", "", -1);
         this.spr_u2020_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("saltData", "", null);
         this.spr_u2018_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("hashData", "", null);
         this.spr_u201D_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("cryptProvider", "", null);
         this.spr_u2031_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("algIdExt", "", -1);
         this.spr_u2022_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("algIdExtSource", "", null);
         this.spr_u2026_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("cryptProviderTypeExt", "", -1);
         this.spr_u203C_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("cryptProviderTypeExtSource", "", null);
      }
   }

   private byte[] spr_u2582__u2156_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = arg1.length;
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(recoveredValue5));
      int recoveredValue6 = arg1.length;
      int recoveredValue7 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue6), (int)(recoveredValue7));
      return (byte[])(recoveredValue4);
   }
}
