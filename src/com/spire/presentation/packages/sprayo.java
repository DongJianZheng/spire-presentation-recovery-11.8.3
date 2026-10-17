package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbyo;
import com.spire.presentation.packages.sprchm;
import com.spire.presentation.packages.sprgxo;
import com.spire.presentation.packages.sprmzo;
import com.spire.presentation.packages.sproup;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprruo;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtvp;
@sprtea
public class sprayo extends sprgxo {
   private static final byte spr_u00B6_ = 4;
   private static final byte spr_u201C_ = 16;
   public sprbyo[] spr_u2018_;
   public static final byte spr_u2020_ = 2;
   public static final byte spr_u2026_ = 8;
   public byte[] spr_u203C_;
   public static final byte spr_u201D_ = 32;
   public static final byte spr_u2031_ = 1;

   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      if (!this.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         super.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
         this.spr_u215D__u251D_/* $VF was: spr⅝┝ */(sprruo);
         this.spr_u3028__u2524_/* $VF was: spr〨┤ */(sprruo);
         this.spr_u00A7__u251D_/* $VF was: spr§┝ */(sprruo);
      }
   }

   public void spr_u322E__u20DE__u250C_/* $VF was: spr㈮⃞┌ */() {
      if (this.spr_u2018_.length != 0) {
         super.spr_u2031_ = (short)this.spr_u2018_[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         super.spr_u2020_ = (short)this.spr_u2018_[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         super.spr_u201D_ = (short)this.spr_u2018_[0].spr_u3181_();
         super.spr_u203C_ = (short)this.spr_u2018_[0].spr_u3181_();

         int i;
         for (int j = i = 1; j < this.spr_u2018_.length; j = i) {
            super.spr_u2031_ = sprrgga.spr_u00AE__u203B__uFEFF__u2014_/* $VF was: spr®※﻿— */(super.spr_u2031_, (short)this.spr_u2018_[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            super.spr_u2020_ = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(super.spr_u2020_, (short)this.spr_u2018_[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            super.spr_u201D_ = sprrgga.spr_u00AE__u203B__uFEFF__u2014_/* $VF was: spr®※﻿— */(super.spr_u201D_, (short)this.spr_u2018_[i].spr_u3181_());
            short short1 = super.spr_u203C_;
            int k = this.spr_u2018_[i].spr_u3181_();
            i++;
            super.spr_u203C_ = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(short1, (short)k);
         }
      }
   }

   public static sprayo spr_u2553__u251D_/* $VF was: spr╓┝ */(sprmzo sprmzo) {
      sprayo sprayo;
      sprayo sprayox = sprayo = new sprayo();
      ((sprgxo)sprayox).spr_u2026_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      if (((sprgxo)sprayox).spr_u2026_ < 0) {
         throw new IllegalStateException(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001fb\u0010x\u0018pQw\u001ez\u0005{\u0004f\u00024\u001fa\u001cv\u0014f_"));
      }

      ((sprgxo)sprayo).spr_u2031_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      ((sprgxo)sprayo).spr_u201D_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      ((sprgxo)sprayo).spr_u2020_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      ((sprgxo)sprayo).spr_u203C_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      if (sprayo.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         return sprayo;
      }

      sprtvp sprtvp = new sprtvp(((sprgxo)sprayo).spr_u2026_);

      int i;
      for (int i2 = i = 0; i2 < ((sprgxo)sprayo).spr_u2026_; i2 = i) {
         int i4 = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         i++;
         sprtvp.spr_u2554__u00B6_/* $VF was: spr╔¶ */(i4 & 65535);
      }

      sprtvp.spr_u2500__u222B_/* $VF was: spr─∫ */();
      i = 1 + sprtvp.spr_u2534_/* $VF was: spr┴ */(((sprgxo)sprayo).spr_u2026_ - 1);
      int j = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      sprayo.spr_u203C_ = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(j);
      byte[] abyte1 = new byte[i];
      short short4 = 1;
      byte[] abyte = abyte1;
      int k = 0;

      while (k < i) {
         byte b0 = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */();
         abyte[k++] = b0;
         if (sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(b0, (byte)8)) {
            int l = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;

            int i1;
            for (int j2 = i1 = 0; j2 < l; j2 = i1) {
               int j3 = k++;
               i1++;
               abyte[j3] = b0;
            }
         }
      }

      int[] aint2 = new int[i];
      int[] aint = aint2;

      int k1;
      for (int k2 = k1 = 0; k2 < i; k2 = k1) {
         int k3 = k1;
         short4 = spr_uFE3B__u251D_/* $VF was: spr︻┝ */(sprmzo, sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(abyte[k1], (byte)2), sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(abyte[k1], (byte)16));
         k1++;
         aint[k3] = short4;
      }

      int[] aint3 = new int[i];
      short short3 = 1;
      int[] aint1 = aint3;

      int l1;
      for (int l2 = l1 = 0; l2 < i; l2 = l1) {
         int l3 = l1;
         short3 = spr_uFE3B__u251D_/* $VF was: spr︻┝ */(sprmzo, sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(abyte[l1], (byte)4), sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(abyte[l1], (byte)32));
         l1++;
         aint1[l3] = short3;
      }

      sprbyo[] asprbyo = new sprbyo[i];
      boolean flag = true;
      sprayo.spr_u2018_ = asprbyo;
      short short2 = 0;
      short short1 = 0;

      int j1;
      for (int i3 = j1 = 0; i3 < i; i3 = j1) {
         short2 = (short)(short2 + aint[j1]);
         short1 = (short)(short1 + aint1[j1]);
         sprbyo sprbyo = new sprbyo(
            aint[j1], aint1[j1], short2, short1, sproup.spr_u2557__u2523_/* $VF was: spr╗┣ */(abyte[j1], (byte)1), sprtvp.spr_u2534__u2522_/* $VF was: spr┴┢ */(j1)
         );
         sprayo.spr_u2018_[j1++] = sprbyo;
      }

      return sprayo;
   }

   private static /* synthetic */ short spr_uFE3B__u251D_(sprmzo arg0, boolean arg1, boolean arg2) {
        if (arg1) {
            return (short)((arg0.spr_u2501__u00A9_() & 0xFF) * (arg2 ? 1 : -1));
        }
        if (arg2) {
            return 0;
        }
        return arg0.spr_u2592__u2503_();
    }
   private byte[] spr_u232D__u251D_/* $VF was: spr⌭┝ */() {
      byte[] var10000 = new byte[this.spr_u2018_.length];
      boolean var10002 = true;
      byte[] var1 = var10000;

      int var2;
      for (int var4 = var2 = 0; var4 < this.spr_u2018_.length; var4 = var2) {
         byte var3 = 0;
         if (this.spr_u2018_[var2].spr_u233C__u2524_/* $VF was: spr⌼┤ */()) {
            var3 = (byte)((var3 & 255) + 1);
         }

         var1[var2++] = var3;
      }

      return var1;
   }

   private void spr_u3004__u251D_/* $VF was: spr〄┝ */(sprruo arg0) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < this.spr_u2018_.length; var10000 = var2) {
         arg0.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u2018_[var2++].spr_u2555__u251C_/* $VF was: spr╕├ */());
      }
   }

   private void spr_u00B6__u2525_/* $VF was: spr¶┥ */(sprruo arg0) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < this.spr_u2018_.length; var10000 = var2) {
         arg0.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u2018_[var2++].spr_u222D__u2524_/* $VF was: spr∭┤ */());
      }
   }

   private void spr_u00A7__u251D_/* $VF was: spr§┝ */(sprruo arg0) {
      byte[] var2 = this.spr_u232D__u251D_/* $VF was: spr⌭┝ */();
      spr_u322F__u20E0__u2524_/* $VF was: spr㈯⃠┤ */(arg0, var2);
      this.spr_u00B6__u2525_/* $VF was: spr¶┥ */(arg0);
      this.spr_u3004__u251D_/* $VF was: spr〄┝ */(arg0);
   }

   private void spr_u3028__u2524_/* $VF was: spr〨┤ */(sprruo arg0) {
      arg0.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203C_.length);
      arg0.spr_u2581__u2513_/* $VF was: spr▁┓ */(this.spr_u203C_, 0, this.spr_u203C_.length);
   }

   private static void spr_u322F__u20E0__u2524_/* $VF was: spr㈯⃠┤ */(sprruo arg0, byte[] arg1) {
      arg0.spr_u2581__u2513_/* $VF was: spr▁┓ */(arg1, 0, arg1.length);
   }

   private void spr_u215D__u251D_/* $VF was: spr⅝┝ */(sprruo arg0) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < this.spr_u2018_.length; var10000 = ++var2) {
         if (this.spr_u2018_[var2].spr_u2536__u2524_/* $VF was: spr┶┤ */()) {
            arg0.spr_u251B__u2517_/* $VF was: spr┛┗ */(var2);
         }
      }
   }
}
