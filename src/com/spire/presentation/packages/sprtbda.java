package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbvca;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprffd;
import com.spire.presentation.packages.sprhada;
import com.spire.presentation.packages.sprlbd;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprmla;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sproeb;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxfd;
public class sprtbda implements sprmla {
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private static final int spr_u201C_ = 16;
   private final byte[] spr_u2018_;
   private sprt spr_u2020_;
   private final sprff spr_u2026_;
   private final sprpdja spr_u203C_ = new sprpdja();
   private boolean spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201D_ = (boolean)i;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprxfd.class)) {
         sprxfd sprxfdx;
         sprxfd sprxfdx__local19_17 = sprxfdx = (sprxfd)sprt;
         this.spr_u00B6_ = sprxfdx__local19_17.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2031_ = sprxfdx__local19_17.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         this.spr_u2019_ = sprxfdx__local19_17.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         this.spr_u2020_ = sprxfdx__local19_17.spr_u2447_/* $VF was: spr⑇ */();
      } else if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
         sprnjd sprnjd = (sprnjd)sprt;
         this.spr_u00B6_ = sprnjd.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2031_ = null;
         this.spr_u2019_ = this.spr_u2018_.length / 2;
         this.spr_u2020_ = sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         throw new sprquha(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("/q0~*v\"?6~4~+z2z4lfo'l5z\"?2pf\\\u0005R"));
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u215C__u2501_/* $VF was: spr⅜━ */(0L);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      return 0;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("k5\u0007;");
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2019_];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, abyte.length);
      return abyte;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_.spr_u257C_/* $VF was: spr╼ */();
   }

   public byte[] spr_u2554__uFE3B_/* $VF was: spr╔︻ */(byte[] abyte, int i, int j) {
      if (this.spr_u2020_ == null) {
         throw new spreica(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0005Rf|/o.z4?3q/k/~*v<z\"1"));
      }

      sprhada sprhada = new sprhada(this.spr_u2026_);
      byte[] abyte7 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte7;
      abyte7[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(15 - this.spr_u00B6_.length - 1 & 7, 9);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00B6_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 1, this.spr_u00B6_.length);
      sprhada.spr_u2510_/* $VF was: spr┐ */(this.spr_u201D_, new sprnjd(this.spr_u2020_, abyte1));
      if (this.spr_u201D_) {
         int i1 = i;
         int j1 = 0;
         abyte7 = new byte[j + this.spr_u2019_];
         flag = true;
         byte[] abyte4 = abyte7;
         int l1 = i1;
         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte, i, j, this.spr_u2018_);
         sprhada.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);

         while (l1 < j - 16) {
            sprhada.spr_u2543_/* $VF was: spr╃ */(abyte, i1, abyte4, j1);
            i1 += 16;
            l1 = i1;
            j1 += 16;
         }

         abyte7 = new byte[16];
         flag = true;
         byte[] abyte6 = abyte7;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte6), 0, j - i1);
         sprhada.spr_u2543_/* $VF was: spr╃ */(abyte6, 0, abyte6, 0);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte6), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4), j1, j - i1);
         j1 += j - i1;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4), j1, abyte4.length - j1
         );
         return abyte4;
      } else {
         int k = i;
         byte b0 = 0;
         abyte7 = new byte[j - this.spr_u2019_];
         flag = true;
         byte[] abyte2 = abyte7;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + j - this.spr_u2019_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, this.spr_u2019_
         );
         sprhada.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
         int l = this.spr_u2019_;

         for (int k1 = l; k1 != this.spr_u2018_.length; k1 = l) {
            this.spr_u2018_[l++] = 0;
         }

         for (byte b1 = b0; b1 < abyte2.length - 16; b1 = b0) {
            sprhada.spr_u2543_/* $VF was: spr╃ */(abyte, k, abyte2, b0);
            k += 16;
            b0 += 16;
         }

         abyte7 = new byte[16];
         flag = true;
         byte[] abyte5 = abyte7;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte5), 0, abyte2.length - b0);
         sprhada.spr_u2543_/* $VF was: spr╃ */(abyte5, 0, abyte5, 0);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte5), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), b0, abyte2.length - b0);
         abyte7 = new byte[16];
         flag = true;
         byte[] abyte3 = abyte7;
         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte2, 0, abyte2.length, abyte3);
         if (!sprbvca.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2018_, abyte3)) {
            throw new sprlcia(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b%\u0015d\u0015,\u0013'\u001dd\u001f*V\u00075\tV\"\u0017-\u001a!\u0012"));
         } else {
            return abyte2;
         }
      }
   }

   public sprtbda(sprff sprff) {
      this.spr_u2026_ = sprff;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      if (sprff.spr_u257C_/* $VF was: spr╼ */() != 16) {
         String[] astring = new String[3];
         flag = true;
         astring[0] = sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|/o.z4?4z7j/m#{fh/k.?'?$s)|-?5v<zfp ?");
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(16);
         astring[2] = ".";
         throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u201D_
         ? spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_.spr_u2031__u2013_/* $VF was: spr‱– */(), 11) + i + this.spr_u2019_
         : spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_.spr_u2031__u2013_/* $VF was: spr‱– */(), 11) + i - this.spr_u2019_;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      this.spr_u203C_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
      return 0;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte1 = this.spr_u203C_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      byte[] abyte2;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2 = this.spr_u2554__uFE3B_/* $VF was: spr╔︻ */(abyte1, 0, abyte1.length)),
         0,
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
         i,
         abyte2.length
      );
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte2.length;
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2026_;
   }

   private /* synthetic */ int spr_u252E__uFE3C_(byte[] arg0, int arg1, int arg2, byte[] arg3) {
        sprtbda sprtbda2 = this;
        sprffd sprffd2 = new sprffd(sprtbda2.spr_u2026_, sprtbda2.spr_u2019_ * 8);
        sprffd2.spr_u25A2__uFEFF__u2014_(this.spr_u2020_);
        byte[] byArray = new byte[16];
        if (this.spr_u2520__uFE3C_()) {
            byArray[0] = (byte)(spresca.spr_u232E__u2158_((Object)byArray[0], (int)6) | 0x40);
        }
        byArray[0] = (byte)(spresca.spr_u232E__u2158_((Object)byArray[0], (int)6) | spresca.spr_u232E__u2158_((Object)spresca.spr_u2507__u2158_((Object)(((sprffd2.spr_u2542__uFEFF__u2014_() - 2) / 2 & 7) << 3), (int)9), (int)6));
        byArray[0] = (byte)(spresca.spr_u232E__u2158_((Object)byArray[0], (int)6) | spresca.spr_u232E__u2158_((Object)spresca.spr_u2507__u2158_((Object)(15 - this.spr_u00B6_.length - 1 & 7), (int)9), (int)6));
        sprvvja.spr_u2026__u2449__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u00B6_), (int)0, (sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray), (int)1, (int)this.spr_u00B6_.length);
        int n = arg2;
        int n2 = 1;
        int n3 = n;
        while (n3 > 0) {
            byArray[byArray.length - n2] = spresca.spr_u2507__u2158_((Object)(n & 0xFF), (int)9);
            ++n2;
            n3 = n >>= 8;
        }
        sprffd2.spr_u2449_(byArray, 0, byArray.length);
        if (this.spr_u2520__uFE3C_()) {
            sprffd sprffd3;
            int n4;
            if (this.spr_u2031_.length < 65280) {
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)(this.spr_u2031_.length >> 8), (int)9));
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)this.spr_u2031_.length, (int)9));
                n4 = 2;
                sprffd3 = sprffd2;
            } else {
                sprffd sprffd4 = sprffd2;
                sprffd4.spr_u244A_(spresca.spr_u2507__u2158_((Object)255, (int)9));
                sprffd4.spr_u244A_(spresca.spr_u2507__u2158_((Object)254, (int)9));
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)(this.spr_u2031_.length >> 24), (int)9));
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)(this.spr_u2031_.length >> 16), (int)9));
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)(this.spr_u2031_.length >> 8), (int)9));
                sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)this.spr_u2031_.length, (int)9));
                n4 = 6;
                sprffd3 = sprffd2;
            }
            sprffd3.spr_u2449_(this.spr_u2031_, 0, this.spr_u2031_.length);
            n4 = (n4 + this.spr_u2031_.length) % 16;
            if (n4 != 0) {
                int n5;
                int n6 = n5 = 0;
                while (n6 != 16 - n4) {
                    sprffd2.spr_u244A_(spresca.spr_u2507__u2158_((Object)0, (int)9));
                    n6 = ++n5;
                }
            }
        }
        sprffd2.spr_u2449_(arg0, arg1, arg2);
        return sprffd2.spr_u257E_(arg3, 0);
    }

   private /* synthetic */ boolean spr_u2520__uFE3C_() {
        return this.spr_u2031_ != null && this.spr_u2031_.length != 0;
    }
}
