package com.spire.presentation.packages;

public class spreuia {
   public static final spreuia spr_u203C_;
   private byte[] spr_u201D_;
   private static final int spr_u2031_ = 6;

   @Override
   public int hashCode() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[5], 6) << 8
         ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[4], 6)
         ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[3], 6) << 24
         ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[2], 6) << 16
         ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[1], 6) << 8
         ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[0], 6);
   }

   public byte[] spr_u00A7__u2122_/* $VF was: spr§™ */() {
      return this.spr_u201D_;
   }

   public static spreuia spr_u2516__u224C__uFEFF__u2014_/* $VF was: spr┖≌﻿— */(String s) {
      if (s == null) {
         return spr_u203C_;
      }

      String[] astring;
      byte[] abyte1 = new byte[(astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ':')).length];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int i = 0;
      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         String s1 = astring1[k];
         int i1 = i;
         b0 = sprlyja.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s1, 515);
         i++;
         k++;
         abyte[i1] = b0;
      }

      return new spreuia(abyte);
   }

   @Override
   public boolean equals(Object object) {
      spreuia spreuia;
      if ((spreuia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, spreuia.class)) == null) {
         return false;
      }

      if (this.spr_u201D_.length != spreuia.spr_u201D_.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = ++i) {
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[i], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spreuia.spr_u201D_[i], 6)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public String toString() {
      if (this.spr_u201D_ == null) {
         return "";
      }

      sprghha sprghha = new sprghha();
      byte[] abyte = this.spr_u201D_;
      int i = this.spr_u201D_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         byte b0 = abyte[j];
         String s = sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0002PjXO");
         Object[] aobject = new Object[1];
         boolean flag = true;
         Object object = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(b0);
         j++;
         aobject[0] = object;
         sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      }

      return sprghha.toString();
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u203C_ = new spreuia(abyte);
   }

   public static spreuia spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         return spr_u203C_;
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
         throw new sprrpha(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017hvo8p7j?bvv>\u007f%o5g:&7b2t3u%&!g%&%v3e?`?c2("));
      }

      String[] astring;
      if ((astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, '-')).length == 1) {
         if (s.length() != 12) {
            throw new sprrpha(
               sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+\\J[\u0004D\u000b^\u0003VJB\u0002K\u0019[\tS\u0006\u0012\u000bV\u000e@\u000fA\u0019\u0012\u001dS\u0019\u0012\u0019B\u000fQ\u0003T\u0003W\u000e\u001c"
               )
            );
         }

         String[] astring2 = new String[6];
         boolean flag1 = true;
         astring = astring2;

         int i;
         for (int l = i = 0; l < astring.length; l = i) {
            int k1 = i;
            String s2 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i * 2, 2);
            i++;
            astring[k1] = s2;
         }
      }

      if (astring.length != 6) {
         throw new sprrpha(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017hvo8p7j?bvv>\u007f%o5g:&7b2t3u%&!g%&%v3e?`?c2("));
      }

      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         String s1;
         if ((s1 = astring1[k]).length() > 2) {
            throw new sprrpha(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017hvo8p7j?bvv>\u007f%o5g:&7b2t3u%&!g%&%v3e?`?c2("));
         }

         if (s1.length() < 2) {
            throw new sprdeja(
               sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+\\J[\u0004D\u000b^\u0003VJB\u0002K\u0019[\tS\u0006\u0012\u000bV\u000e@\u000fA\u0019\u0012\u001dS\u0019\u0012\u0019B\u000fQ\u0003T\u0003W\u000e\u001c"
               )
            );
         }
      }

      byte[] abyte1 = new byte[6];
      boolean flag = true;
      byte[] abyte = abyte1;

      for (int j1 = j = 0; j1 < 6; j1 = j) {
         byte b0 = (byte)(
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
                  spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u2518__u224C__uFEFF__u2014_/* $VF was: spr┘≌﻿— */(astring[j].charAt(0)), 6) << 4, 9), 6
               )
               + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u2518__u224C__uFEFF__u2014_/* $VF was: spr┘≌﻿— */(astring[j].charAt(1)), 6)
         );
         abyte[j++] = b0;
      }

      return new spreuia(abyte);
   }

   public static byte spr_u2518__u224C__uFEFF__u2014_/* $VF was: spr┘≌﻿— */(char i) {
      if (i >= 48 && i <= 57) {
         return spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i - 48, 9);
      } else if (i >= 97 && i <= 102) {
         return spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i - 97 + 10, 9);
      } else if (i >= 65 && i <= 70) {
         return spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i - 65 + 10, 9);
      } else {
         throw new sprrpha(sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0004D\u000b^\u0003VJB\u0002K\u0019[\tS\u0006\u0012\u000bV\u000e@\u000fA\u0019\u001c"));
      }
   }

   public spreuia(byte[] abyte) {
      if (abyte == null) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         this.spr_u201D_ = abyte1;
      } else {
         this.spr_u201D_ = abyte;
      }
   }
}
