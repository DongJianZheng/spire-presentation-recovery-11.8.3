package com.spire.presentation.packages;

public class sprxkda extends sprpnda {
   private String spr_u201D_;
   private String spr_u2031_;

   @Override
   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      super.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
      this.spr_u2247__u2507_/* $VF was: spr≇┇ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 12), 10));
      int i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 16), 8);
      int j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 20), 8);
      this.spr_u2031_ = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, j, i);
      int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 24), 8);
      this.spr_u201D_ = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 32, k);
   }

   public void spr_u258D__u215C_/* $VF was: spr▍⅜ */(String s) {
      if (s == null) {
         s = "";
      }

      sprxkda sprxkda;
      if ("".equals(s)) {
         sprxkda = this;
         this.spr_u2247__u2507_/* $VF was: spr≇┇ */(this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() & -8193);
      } else {
         sprxkda = this;
         this.spr_u2247__u2507_/* $VF was: spr≇┇ */(this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() | 8192);
      }

      sprxkda.spr_u201D_ = s;
   }

   public String spr_u250E__u215D_/* $VF was: spr┎⅝ */() {
      return this.spr_u201D_;
   }

   public String spr_u2580__u250A_/* $VF was: spr▀┊ */() {
      return this.spr_u2031_;
   }

   public void spr_u2030__u215D_/* $VF was: spr‰⅝ */(String s) {
      if (s == null) {
         s = "";
      }

      sprxkda sprxkda;
      if ("".equals(s)) {
         sprxkda = this;
         this.spr_u2247__u2507_/* $VF was: spr≇┇ */(this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() & -4097);
      } else {
         sprxkda = this;
         this.spr_u2247__u2507_/* $VF was: spr≇┇ */(this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() | 4096);
      }

      sprxkda.spr_u2031_ = s;
   }

   public sprxkda(byte[] abyte) {
      super(1);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   public sprxkda() {
      super(1);
      this.spr_u2031_ = sprbcja.spr_u2102__u232D__uFEFF__u2014_/* $VF was: sprℂ⌭﻿— */();
      this.spr_u201D_ = sprbcja.spr_u251B__u232D__uFEFF__u2014_/* $VF was: spr┛⌭﻿— */();
      this.spr_u2247__u2507_/* $VF was: spr≇┇ */(45575);
   }

   @Override
   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      short short1 = spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u2031_.length(), 9);
      short short2 = spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(this.spr_u201D_.length(), 9);
      byte[] abyte;
      byte[] abyte3 = abyte = this.spr_u257B__u215C_/* $VF was: spr╻⅜ */(32 + short1 + short2);
      abyte[12] = (byte)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */();
      abyte[13] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 8, 10), 10
      );
      abyte[14] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 16, 10), 10
      );
      abyte[15] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 24, 10), 10
      );
      short short3 = spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(32 + short2, 9);
      abyte[16] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short1, 7);
      abyte3[17] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short1 >> 8, 9);
      abyte[18] = abyte[16];
      abyte3[19] = abyte[17];
      abyte3[20] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short3, 7);
      abyte3[21] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short3 >> 8, 9);
      abyte3[24] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short2, 7);
      abyte3[25] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short2 >> 8, 9);
      abyte3[26] = abyte[24];
      abyte3[27] = abyte[25];
      abyte3[28] = 32;
      abyte3[29] = 0;
      byte[] abyte1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(
            abyte1 = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
               .spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2019__u222B__uFEFF__u2014_/* $VF was: spr’∫﻿— */(this.spr_u201D_, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()))
         ),
         0,
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
         32,
         abyte1.length
      );
      byte[] abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(
            abyte2 = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
               .spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2019__u222B__uFEFF__u2014_/* $VF was: spr’∫﻿— */(this.spr_u2031_, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()))
         ),
         0,
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
         short3,
         abyte2.length
      );
      return abyte;
   }
}
