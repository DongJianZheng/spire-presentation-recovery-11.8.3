package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhdca;
import com.spire.presentation.packages.sprhyda;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprozda;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.spruoo;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprzea;
public class sprzvda extends sprozda implements sprzea {
   private byte[] spr_u2020_;
   private byte spr_u2026_;
   private boolean spr_u203C_;
   private byte[] spr_u201D_;
   private byte spr_u2031_;

   @Override
   public void finalize() throws Throwable {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      super.finalize();
   }

   @Override
   public int spr_u2555__u2019_/* $VF was: spr╕’ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u250A__u215E_/* $VF was: spr┊⅞ */(abyte, i, j);
      if (abyte1 == null) {
         throw new sprkyja(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bI\u0000L\u0001H6I\u0012Z\u0011N"));
      } else if (k < 0) {
         throw new sprawja(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IsRvSri`@uCr"), sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000T\f"));
      } else if (k > abyte1.length - j) {
         throw new sprquha(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IsRvSrds@`Ct"), sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(";J\u0011N\u0012P\u001bK"));
      } else {
         return this.spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, j, abyte1, k);
      }
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return 1;
   }

   @Override
   public byte[] spr_u222D__u2019_/* $VF was: spr∭’ */(byte[] abyte, int i, int j) {
      this.spr_u250A__u215E_/* $VF was: spr┊⅞ */(abyte, i, j);
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, j, abyte1, 0);
      return abyte1;
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u203C_) {
         this.spr_u2026_ = 0;
         this.spr_u2031_ = 0;
         if (this.spr_u2020_ != null) {
            sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, this.spr_u2020_.length);
            this.spr_u2020_ = null;
         }

         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, this.spr_u201D_.length);
         this.spr_u201D_ = null;
         sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
         this.spr_u203C_ = true;
      }
   }

   @Override
   public void spr_u2501__u2022_(byte[] arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("Key")));
         throw recoveredValue2;
      }
      java.lang.Object recoveredValue3 = ((byte[])(arg0)).clone();
      byte[] recoveredValue4 = (byte[])((java.lang.Object)(recoveredValue3));
      ((com.spire.presentation.packages.sprzvda)(this)).spr_u2020_ = recoveredValue4;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u00A9_ = recoveredValue4;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u2020_;
      this.spr_uFE3C__u215F_((byte[])(recoveredValue5));
      return;
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return 1;
   }

   @Override
   public void spr_u258B__uFE3C_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpzda)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 >> 3);
      byte[] recoveredValue2 = com.spire.presentation.packages.sprhyda.spr_u244A__u215E_((int)(recoveredValue1));
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u00A9_ = recoveredValue2;
      return;
   }

   @Override
   public void spr_u251F__u215E_/* $VF was: spr┟⅞ */() {
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u21A1__u215F_/* $VF was: spr↡⅟ */(abyte);
   }

   public sprzvda() {
      byte[] abyte = new byte[256];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = false;
   }

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u00A9_ == null) {
         this.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
      }

      return (byte[])this.spr_u00A9_.clone();
   }

   @Override
   public sprzea spr_u251C__u215F_/* $VF was: spr├⅟ */(byte[] abyte, byte[] abyte1) {
      this.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      return this.spr_u2156__u250B_/* $VF was: spr⅖┋ */();
   }

   @Override
   public boolean spr_u2500__u2018_/* $VF was: spr─‘ */() {
      return false;
   }

   @Override
   public sprzea spr_u2519__u215E_/* $VF was: spr┙⅞ */(byte[] abyte, byte[] abyte1) {
      this.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      return this;
   }

   @Override
   public boolean spr_u25A4__u2018_/* $VF was: spr▤‘ */() {
      return true;
   }

   private /* synthetic */ void spr_u250A__u215E_(byte[] arg0, int arg1, int arg2) {
        if (arg0 == null) {
            throw new sprkyja(spruoo.spr_u2156__u201C_((String)"oHvSrds@`Ct"));
        }
        if (arg1 < 0) {
            throw new sprawja(sprhdca.spr_u2156__u201C_((String)"U\u001aL\u0001H;Z\u0012O\u0011H"), spruoo.spr_u2156__u201C_((String)":\u00066"));
        }
        if (arg2 < 0) {
            throw new sprawja(sprhdca.spr_u2156__u201C_((String)"\u001dR\u0004I\u0000\u007f\u001bI\u001aH"), spruoo.spr_u2156__u201C_((String)":\u00066"));
        }
        if (arg1 > arg0.length - arg2) {
            throw new sprquha(sprhdca.spr_u2156__u201C_((String)"U\u001aL\u0001H6I\u0012Z\u0011N"), spruoo.spr_u2156__u201C_((String)"ipCt@jIq"));
        }
    }

   private /* synthetic */ int spr_u2109__u215E_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
        int n;
        int n2 = n = 0;
        while (n2 < arg2) {
            sprzvda sprzvda2 = this;
            sprzvda2.spr_u2026_ = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)sprzvda2.spr_u2026_, (int)6) + 1), (int)9);
            sprzvda2.spr_u2031_ = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)sprzvda2.spr_u201D_[spresca.spr_u232E__u2158_((Object)this.spr_u2026_, (int)6)], (int)6) + spresca.spr_u232E__u2158_((Object)this.spr_u2031_, (int)6)), (int)9);
            byte by = sprzvda2.spr_u201D_[spresca.spr_u232E__u2158_((Object)this.spr_u2026_, (int)6)];
            sprzvda sprzvda3 = this;
            sprzvda2.spr_u201D_[spresca.spr_u232E__u2158_((Object)Byte.valueOf((byte)this.spr_u2026_), (int)6)] = sprzvda3.spr_u201D_[spresca.spr_u232E__u2158_((Object)sprzvda3.spr_u2031_, (int)6)];
            sprzvda2.spr_u201D_[spresca.spr_u232E__u2158_((Object)Byte.valueOf((byte)this.spr_u2031_), (int)6)] = by;
            sprzvda sprzvda4 = this;
            byte by2 = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)sprzvda2.spr_u201D_[spresca.spr_u232E__u2158_((Object)this.spr_u2026_, (int)6)], (int)6) + spresca.spr_u232E__u2158_((Object)sprzvda4.spr_u201D_[spresca.spr_u232E__u2158_((Object)sprzvda4.spr_u2031_, (int)6)], (int)6)), (int)9);
            int n3 = arg4 + n;
            byte by3 = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)arg0[arg1 + n], (int)6) ^ spresca.spr_u232E__u2158_((Object)this.spr_u201D_[spresca.spr_u232E__u2158_((Object)by2, (int)6)], (int)6)), (int)9);
            arg3[n3] = by3;
            n2 = ++n;
        }
        return arg2;
    }

   private void spr_uFE3C__u215F_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 256) {
            ((com.spire.presentation.packages.sprzvda)(this)).spr_u2026_ = (byte)(0);
            ((com.spire.presentation.packages.sprzvda)(this)).spr_u2031_ = (byte)(0);
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue0);
            int recoveredValue8 = (int)(recoveredValue1);
            int recoveredValue9 = (int)(recoveredValue6);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               if (recoveredValue10 >= 256) {
                  return;
               } else {
                  java.lang.Byte recoveredValue12 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue7)));
                  int recoveredValue13 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue12), (int)(6));
                  byte recoveredValue14 = arg0[recoveredValue13];
                  java.lang.Byte recoveredValue15 = java.lang.Byte.valueOf((byte)(recoveredValue14));
                  int recoveredValue16 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue15), (int)(6));
                  byte[] recoveredValue17 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
                  byte recoveredValue18 = recoveredValue17[recoveredValue9];
                  java.lang.Byte recoveredValue19 = java.lang.Byte.valueOf((byte)(recoveredValue18));
                  int recoveredValue20 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue19), (int)(6));
                  int recoveredValue21 = (recoveredValue16 + recoveredValue20);
                  java.lang.Byte recoveredValue22 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue8)));
                  int recoveredValue23 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue22), (int)(6));
                  int recoveredValue24 = (recoveredValue21 + recoveredValue23);
                  java.lang.Integer recoveredValue25 = java.lang.Integer.valueOf((int)(recoveredValue24));
                  byte recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue25), (int)(9));
                  byte recoveredValue27 = recoveredValue26;
                  byte[] recoveredValue28 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
                  byte recoveredValue29 = recoveredValue28[recoveredValue9];
                  byte recoveredValue30 = recoveredValue29;
                  byte[] recoveredValue31 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
                  byte[] recoveredValue32 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
                  java.lang.Byte recoveredValue33 = java.lang.Byte.valueOf((byte)(recoveredValue27));
                  int recoveredValue34 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue33), (int)(6));
                  byte recoveredValue35 = recoveredValue32[recoveredValue34];
                  recoveredValue31[recoveredValue9] = recoveredValue35;
                  byte[] recoveredValue36 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
                  java.lang.Byte recoveredValue37 = java.lang.Byte.valueOf((byte)(recoveredValue27));
                  int recoveredValue38 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue37), (int)(6));
                  recoveredValue36[recoveredValue38] = recoveredValue30;
                  java.lang.Byte recoveredValue39 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue7)));
                  int recoveredValue40 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue39), (int)(6));
                  int recoveredValue41 = (recoveredValue40 + 1);
                  int recoveredValue42 = arg0.length;
                  int recoveredValue43 = (recoveredValue41 % recoveredValue42);
                  java.lang.Integer recoveredValue44 = java.lang.Integer.valueOf((int)(recoveredValue43));
                  int recoveredValue45 = recoveredValue9 + (1);
                  byte recoveredValue46 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue44), (int)(9));
                  byte recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (int)(recoveredValue47);
                  int recoveredValue49 = (int)(recoveredValue27);
                  int recoveredValue50 = (int)(recoveredValue45);
                  int recoveredValue51 = (int)(recoveredValue45);
                  recoveredValue7 = recoveredValue48;
                  recoveredValue8 = recoveredValue49;
                  recoveredValue9 = recoveredValue50;
                  recoveredValue10 = recoveredValue51;
                  continue looprecoveredValue11;
               }
            }
         } else {
            byte[] recoveredValue52 = ((com.spire.presentation.packages.sprzvda)(this)).spr_u201D_;
            java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue3));
            byte recoveredValue54 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue53), (int)(9));
            int recoveredValue55 = recoveredValue3 + (1);
            recoveredValue52[recoveredValue3] = recoveredValue54;
            int recoveredValue56 = (int)(recoveredValue55);
            int recoveredValue57 = (int)(recoveredValue55);
            recoveredValue3 = recoveredValue56;
            recoveredValue4 = recoveredValue57;
            continue looprecoveredValue5;
         }
      }
   }
}
