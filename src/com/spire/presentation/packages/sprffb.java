package com.spire.presentation.packages;

import java.io.IOException;

public class sprffb {
   private sprgde spr_u2031_;

   public boolean spr_u2540__u2042_/* $VF was: spr╀⁂ */() {
      return this.spr_u2031_.spr_u25A0__u21C7_/* $VF was: spr■⇇ */() != null;
   }

   public sprgde spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprffb(sprgde sprgde) {
      this.spr_u2031_ = sprgde;
   }

   public sprffb(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public sprije spr_u2516__u203B_/* $VF was: spr┖※ */() {
      sprage sprage;
      return (sprage = this.spr_u2031_.spr_u25A0__u21C7_/* $VF was: spr■⇇ */()) != null ? sprage.spr_u2444_/* $VF was: spr⑄ */().spr_u203B__u21AE_/* $VF was: spr※↮ */() : null;
   }

   public byte[] spr_u2339__u201C_/* $VF was: spr⌹“ */(String s) throws IOException {
      return this.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2339__u201C_/* $VF was: spr⌹“ */(s);
   }

   public sproce[] spr_u2504__u2042_/* $VF was: spr┄⁂ */() {
      sprbne sprbne;
      sproce[] asproce1 = new sproce[(sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(
            sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u250B__u21C7_/* $VF was: spr┋⇇ */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         ))
         .spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sproce[] asproce = asproce1;

      int i;
      for (int j = i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sproce sproce = com.spire.presentation.packages.sproce.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asproce[k] = sproce;
      }

      return asproce;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2018_/* $VF was: spr‘ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3 ^ 5;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public boolean spr_u2519__u2042_/* $VF was: spr┙⁂ */(sprya sprya, char[] achar) throws sprfxa {
      if (this.spr_u2540__u2042_/* $VF was: spr╀⁂ */()) {
         sprage sprage = this.spr_u2031_.spr_u25A0__u21C7_/* $VF was: spr■⇇ */();
         sprpgb sprpgb = new sprpgb(
            sprya.spr_u2446_/* $VF was: spr⑆ */(
               new sprije(
                  sprage.spr_u2444_/* $VF was: spr⑄ */().spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u250F_/* $VF was: spr┏ */(),
                  new sprfbe(sprage.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprage.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue())
               )
            )
         );

         try {
            return sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(
               sprpgb.spr_u2516__u2042_/* $VF was: spr┖⁂ */(
                     achar, sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u250B__u21C7_/* $VF was: spr┋⇇ */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
                  )
                  .spr_u2018_/* $VF was: spr‘ */(),
               this.spr_u2031_.spr_u25A0__u21C7_/* $VF was: spr■⇇ */().spr_u2018_/* $VF was: spr‘ */()
            );
         } catch (IOException ioexception) {
            throw new sprfxa(
               new StringBuilder()
                  .insert(0, spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010M\u0004A\tFEW\n\u0003\u0015Q\n@\u0000P\u0016\u0003$V\u0011K6B\u0003F_\u0003"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalStateException(sprjog.spr_u2156__u201C_/* $VF was: spr⅖“ */(")vgT\u0006Zgi5|4|)mgv)9\u0017_\u001f"));
      }
   }

   private static sprgde spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprgde.spr_u2531__u201C_(sprvva.spr_u25D1__u2019_(arg0));
      } catch (ClassCastException var2) {
         throw new sprqwd((new StringBuilder()).insert(0, spronb.spr_u2156__u201C_("\bB\tE\nQ\bF\u0001\u0003\u0001B\u0011B_\u0003")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprqwd((new StringBuilder()).insert(0, sprjog.spr_u2156__u201C_("t&u!v5t\"}g}&m&#g")).append(var3.getMessage()).toString(), var3);
      }
   }
}
