package com.spire.presentation.packages;

public class sprbjy {
   private byte[] spr_u2026_;
   private long spr_u203C_;
   private sprwtha spr_u201D_ = new spriaia();
   private long spr_u2031_;

   public byte[] spr_u2531__u258D_/* $VF was: spr┱▍ */(long i) {
      byte[] abyte = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(i);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(4 == abyte.length);
      byte[] abyte4 = new byte[this.spr_u2026_.length + 4];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(this.spr_u2026_, 0, abyte1, 0, this.spr_u2026_.length);
      System.arraycopy(abyte, 0, abyte1, this.spr_u2026_.length, abyte.length);
      byte[] a = this.spr_u201D_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte1);
      byte[] abyte5 = new byte[(int)(this.spr_u2031_ & 4294967295L)];
      boolean flag1 = true;
      byte[] ax = abyte5;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((this.spr_u2031_ & 4294967295L) < a.length);
      System.arraycopy(a, 0, ax, 0, (int)(this.spr_u2031_ & 4294967295L));
      int axx;
      if ((this.spr_u203C_ & 4294967295L) == 40L) {
         for (int k = axx = 5; k < ax.length; k = axx) {
            ax[axx++] = 0;
         }
      }

      return ax;
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u201D_ = null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 5;
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 2;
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

   public sprbjy(String s, byte[] abyte, long i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != s);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != abyte);
      byte[] abyte1 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(abyte.length == 16);
      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      this.spr_u2026_ = this.spr_u201D_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((i & 4294967295L) > 0L);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((i & 4294967295L) % 8L == 0L);
      long j = (i & 4294967295L) / 8L;
      if ((i & 4294967295L) == 40L) {
         j = 16L;
      }

      this.spr_u2031_ = j;
      this.spr_u203C_ = i;
   }

   public sprgny spr_u2327__u258D_/* $VF was: spr⌧▍ */(long i) {
      byte[] abyte = this.spr_u2531__u258D_/* $VF was: spr┱▍ */(i);
      return new sprgny(abyte);
   }
}
