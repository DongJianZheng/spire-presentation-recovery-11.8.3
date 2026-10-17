package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbsea;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgad;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprrwja;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprxpea;
public final class sprmoea extends sprxpea {
   private String spr_u2031_;

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      byte[] abyte;
      byte[] abyte1;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) > 4L) {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         abyte = sprbsea.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */(i);
         abyte1 = abyte;
      } else {
         abyte1 = new byte[4];
         boolean flag = true;
         abyte = abyte1;
         abyte1 = abyte;
         sprbsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte);
      }

      int j;
      if (abyte1 != null && (j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 10) - 1) >= 0) {
         this.spr_u2031_ = sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("&S\u001e[\u0004\u0003")).spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, j);
      }
   }

   @Override
   public long spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      long i = 1L;
      if (this.spr_u2031_ != null) {
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10)
               + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                     sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("'|\u001ft\u0005,")).spr_u232E__u215C_/* $VF was: spr⌮⅜ */(this.spr_u2031_), 9
                  ),
                  10
               ),
            10
         );
      }

      return i;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprmoea)sprxpea).spr_u2031_ = this.spr_u2031_;
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprmoea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 2;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public long spr_u2557__u2514_/* $VF was: spr╗└ */() {
      long i;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) <= 4L) {
         i = 0L;
      }

      return i;
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, String.class)) {
         throw new sprquha(sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0004^\u0013\u0012\u0019F\u0018[\u0004UJ[\u0019\u0012\u0019G\u001aB\u0005@\u001eW\u000e\u001c"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, String.class);
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u224B__u2122__uFEFF__u2014_/* $VF was: spr≋™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) > 4L) {
         sprbsea.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(i);
      } else {
         this.spr_u2019__u2122__uFEFF__u2014_/* $VF was: spr’™﻿— */(sprbsea);
      }
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2031_ = s;
   }

   public sprmoea(int i) {
      super(i);
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eS\u001eS9F\u0018W\u000b_"));
      }

      long i = 0L;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) > 4L) {
         i = this.spr_u2019__u2122__uFEFF__u2014_/* $VF was: spr’™﻿— */(sprbsea);
      }

      return i;
   }

   private /* synthetic */ long spr_u2019__u2122__uFEFF__u2014_(sprbsea arg0) {
        long l = 0L;
        if (this.spr_u2031_ != null) {
            byte[] byArray = sprszca.spr_u3181__u252E_((String)sprrwja.spr_u2156__u201C_((String)"'|\u001ft\u0005,")).spr_u2557__u2513_(this.spr_u2031_);
            arg0.spr_u25A1__u00A9_(byArray);
            int n = sprrgga.spr_u2042__u2022_((int)1, (int)(4 - byArray.length));
            arg0.spr_u25A1__u00A9_(new byte[n]);
            l = spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)byArray.length, (int)9), (int)10) + spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)n, (int)9), (int)10)), (int)10);
            return l;
        }
        arg0.spr_u25A1__u00A9_(new byte[4]);
        l = 4L;
        return 4L;
    }
}
