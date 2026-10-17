package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfjia;
import com.spire.presentation.packages.sprgyj;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprupq;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprxt;
import com.spire.presentation.packages.sprywda;
import com.spire.presentation.packages.sprzea;
@Deprecated
public class spripda implements sprxt {
   private static byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private static byte[] spr_u203C_;
   private boolean spr_u201D_ = false;
   private byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = 75;
      abyte[1] = 71;
      abyte[2] = 83;
      abyte[3] = 33;
      abyte[4] = 64;
      abyte[5] = 35;
      abyte[6] = 36;
      abyte[7] = 37;
      spr_u203C_ = abyte;
      abyte = new byte[8];
      flag = true;
      abyte[0] = -86;
      abyte[1] = -45;
      abyte[2] = -76;
      abyte[3] = 53;
      abyte[4] = -75;
      abyte[5] = 20;
      abyte[6] = 4;
      abyte[7] = -18;
      spr_u2018_ = abyte;
   }

   public void spr_u2509__u215D_/* $VF was: spr┉⅝ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("H6j2g;e9n"));
      }

      if (this.spr_u201D_) {
         throw new sprofia(sprupq.spr_u2156__u201C_/* $VF was: spr⅖“ */("qfj)ihql"));
      }

      this.spr_u2031_ = spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
   }

   public byte[] spr_u322C__u20DD__u215C_/* $VF was: spr㈬⃝⅜ */() {
      if (this.spr_u201D_) {
         throw new sprofia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("*d1+2j*n"));
      } else {
         return this.spr_u2501__u215D_/* $VF was: spr━⅝ */(this.spr_u2026_);
      }
   }

   public byte[] spr_u2535__u215D_/* $VF was: spr┵⅝ */() {
      if (this.spr_u201D_) {
         throw new sprofia(sprupq.spr_u2156__u201C_/* $VF was: spr⅖“ */("qfj)ihql"));
      } else {
         return this.spr_u2501__u215D_/* $VF was: spr━⅝ */(this.spr_u2020_);
      }
   }

   public byte[] spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return null;
   }

   public String spr_u2522_/* $VF was: spr┢ */() {
      return null;
   }

   @Override
   public void finalize() throws Throwable {
      if (!this.spr_u201D_) {
         this.dispose();
      }

      super.finalize();
   }

   public spripda() {
      byte[] abyte1 = new byte[21];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[21];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   public spripda(String s, byte[] abyte) {
      this();
      this.spr_u203C__u2504_/* $VF was: spr‼┄ */(s);
      this.spr_u2509__u215D_/* $VF was: spr┉⅝ */(abyte);
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u203C__u2504_/* $VF was: spr‼┄ */(String s) {
      if (this.spr_u201D_) {
         throw new sprofia(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("*d1+2j*n"));
      }

      sprfjia sprfjia = com.spire.presentation.packages.sprfjia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfjia.spr_u2243__u2517_/* $VF was: spr≃┗ */(2);
      sprzea sprzea = null;
      String s1;
      if (s != null && s.length() >= 1) {
         sprfjia.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u25CF__u215C_/* $VF was: spr●⅜ */(s, 0));
         sprzea = sprfjia.spr_u2156__u250B_/* $VF was: spr⅖┋ */();
         s1 = s;
         sprzea.spr_u2555__u2019_/* $VF was: spr╕’ */(spr_u203C_, 0, 8, this.spr_u2026_, 0);
      } else {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, 8);
         s1 = s;
      }

      if (s1 != null && s.length() >= 8) {
         sprfjia.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u25CF__u215C_/* $VF was: spr●⅜ */(s, 7));
         sprfjia.spr_u2156__u250B_/* $VF was: spr⅖┋ */().spr_u2555__u2019_/* $VF was: spr╕’ */(spr_u203C_, 0, 8, this.spr_u2026_, 8);
      } else {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 8, 8);
      }

      sprywda sprywda = com.spire.presentation.packages.sprywda.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      byte[] abyte2;
      if (s == null) {
         abyte2 = new byte[0];
         boolean flag = true;
      } else {
         abyte2 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      }

      byte[] abyte = abyte2;
      byte[] abyte1 = sprywda.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, 16);
      sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, abyte.length);
      sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, abyte1.length);
      sprfjia.spr_u222D_/* $VF was: spr∭ */();
   }

   private /* synthetic */ byte[] spr_u2501__u215D_(byte[] arg0) {
        sprfjia sprfjia2;
        byte[] byArray = new byte[24];
        sprfjia sprfjia3 = sprfjia2 = sprfjia.spr_u2447__u203B_();
        sprfjia3.spr_u2243__u2517_(2);
        sprfjia3.spr_u2501__u2022_(this.spr_u2592__u215C_(arg0, 0));
        sprzea sprzea2 = sprfjia3.spr_u2156__u250B_();
        sprzea2.spr_u2555__u2019_(this.spr_u2031_, 0, 8, byArray, 0);
        sprfjia sprfjia4 = sprfjia2;
        sprfjia4.spr_u2501__u2022_(this.spr_u2592__u215C_(arg0, 7));
        sprzea2 = sprfjia4.spr_u2156__u250B_();
        sprzea2.spr_u2555__u2019_(this.spr_u2031_, 0, 8, byArray, 8);
        sprfjia sprfjia5 = sprfjia2;
        sprfjia5.spr_u2501__u2022_(this.spr_u2592__u215C_(arg0, 14));
        sprzea2 = sprfjia5.spr_u2156__u250B_();
        sprzea2.spr_u2555__u2019_(this.spr_u2031_, 0, 8, byArray, 16);
        return byArray;
    }

   private /* synthetic */ byte[] spr_u25CF__u215C_(String arg0, int arg1) {
        byte[] byArray = new byte[7];
        int n = sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg0.length() - arg1), (int)7);
        sprszca.spr_u2536__u215B_().spr_u322B__u20E1__u215B_(sprraia.spr_u2019__u222B__uFEFF__u2014_((String)arg0, (sprvfja)sprvfja.spr_u25A9__u2528_()), arg1, n, byArray, 0);
        byte[] byArray2 = this.spr_u2592__u215C_(byArray, 0);
        sprvvja.spr_u246B__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray), (int)0, (int)byArray.length);
        return byArray2;
    }

   private /* synthetic */ byte[] spr_u2592__u215C_(byte[] arg0, int arg1) {
        byte[] byArray;
        byte[] byArray2 = byArray = new byte[8];
        byArray[0] = arg0[arg1];
        byArray[1] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1], (int)6) << 7 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 1], (int)6) >> 1), (int)9);
        byArray[2] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 1], (int)6) << 6 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 2], (int)6) >> 2), (int)9);
        byArray[3] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 2], (int)6) << 5 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 3], (int)6) >> 3), (int)9);
        byArray[4] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 3], (int)6) << 4 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 4], (int)6) >> 4), (int)9);
        byArray[5] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 4], (int)6) << 3 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 5], (int)6) >> 5), (int)9);
        byArray2[6] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 5], (int)6) << 2 | spresca.spr_u232E__u2158_((Object)arg0[arg1 + 6], (int)6) >> 6), (int)9);
        byArray[7] = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + 6], (int)6) << 1), (int)9);
        return byArray2;
    }


   private /* synthetic */ void spr_u257A__u2502_(boolean arg0) {
        if (!this.spr_u201D_) {
            sprvvja.spr_u246B__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2026_), (int)0, (int)this.spr_u2026_.length);
            sprvvja.spr_u246B__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2020_), (int)0, (int)this.spr_u2020_.length);
            if (this.spr_u2031_ != null) {
                sprvvja.spr_u246B__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2031_), (int)0, (int)this.spr_u2031_.length);
            }
            this.spr_u201D_ = true;
        }
    }
}
