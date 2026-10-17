package com.spire.presentation.packages;

public class sprwifa extends spreffa {
   private byte spr_u201C_;
   public static final int spr_u2018_ = 8;
   private byte spr_u2020_;
   public static final byte spr_u2026_ = 4;
   private int spr_u203C_;
   public static final byte spr_u201D_ = -7;

   public boolean spr_u2103__u00B6__uFEFF__u2014_/* $VF was: spr℃¶﻿— */() {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 2) > 0;
   }

   public byte spr_u06E9__u00A9__uFEFF__u2014_/* $VF was: spr۩©﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u2519__u2588_/* $VF was: spr┙█ */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u203C_, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8)) {
         this.spr_u203C_ = i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public static byte spr_u215D__u00B6__uFEFF__u2014_/* $VF was: spr⅝¶﻿— */(boolean i, boolean j, int k) {
      byte b0 = 0;
      if (i) {
         b0 = 1;
      }

      if (j) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 2);
      }

      byte b1;
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1 = (byte)k, 6) > 7) {
         throw new sprawja(
            sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006*\u00113\r0\u0003//&\u0016+\r'"),
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "f\u0018WPV\u0019A\u0000]\u0003S\u001c\u0012\u001dW\u0004Z\u001fVPD\u0011^\u0005WP[\u0003\u0012\u001e]\u0004\u0012\u0003G\u0000B\u001f@\u0004W\u0014\u001c"
            )
         );
      } else {
         return (byte)(
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6)
               | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) << 2, 9), 6)
         );
      }
   }

   @Override
   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)33);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-7);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)4);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2020_);
      byte[] abyte = sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u203C_);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u201C_);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
   }

   public int spr_u2156__u2026__uFEFF__u2014_/* $VF was: spr⅖…﻿— */() {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 28) >> 2;
   }

   public void spr_u25A4__u00A7__uFEFF__u2014_/* $VF was: spr▤§﻿— */(boolean i) {
      byte b0 = this.spr_u2020_;
      sprwifa sprwifa;
      if (i) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 1);
         sprwifa = this;
      } else {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 254);
         sprwifa = this;
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprwifa.spr_u2020_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6)) {
         this.spr_u2020_ = b0;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public int spr_u25A5__u2587_/* $VF was: spr▥▇ */() {
      return this.spr_u203C_;
   }

   public void spr_u258B__u2026__uFEFF__u2014_/* $VF was: spr▋…﻿— */(boolean i) {
      byte b0 = this.spr_u2020_;
      sprwifa sprwifa;
      if (i) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 2);
         sprwifa = this;
      } else {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 253);
         sprwifa = this;
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprwifa.spr_u2020_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6)) {
         this.spr_u2020_ = b0;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public void spr_u2592__u2026__uFEFF__u2014_/* $VF was: spr▒…﻿— */(int i) {
      byte b0;
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0 = (byte)i, 6) > 7) {
         throw new sprawja("value", sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\n&B5\u0003/\u0017&B.\u00170\u0016c\u0000&B!\u00077\u0015&\u0007-BsB\"\f'Bt"));
      }

      byte b1 = (byte)(
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 227), 6)
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) << 2, 9), 6)
      );
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6)) {
         this.spr_u2020_ = b1;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public byte spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2020_;
   }

   public sprwifa(int i, boolean j, byte k, boolean l, int i1) {
      this.spr_u2020_ = spr_u215D__u00B6__uFEFF__u2014_/* $VF was: spr⅝¶﻿— */((boolean)j, (boolean)l, i1);
      this.spr_u203C_ = i;
      this.spr_u201C_ = (byte)k;
   }

   public void spr_u00B6__u2026__uFEFF__u2014_/* $VF was: spr¶…﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u2020_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public sprwifa() {
   }

   public void spr_u2327__u2026__uFEFF__u2014_/* $VF was: spr⌧…﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201C_, 6)) {
         this.spr_u201C_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public boolean spr_u2524__u2122__uFEFF__u2014_/* $VF was: spr┤™﻿— */() {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 1) > 0;
   }

   public sprwifa(byte i, int j, byte k) {
      this.spr_u2020_ = (byte)i;
      this.spr_u203C_ = j;
      this.spr_u201C_ = (byte)k;
   }
}
