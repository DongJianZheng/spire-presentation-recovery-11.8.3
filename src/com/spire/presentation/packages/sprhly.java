package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjqy;
import com.spire.presentation.packages.sprolha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtxaa;
import com.spire.presentation.packages.spruaz;
import com.spire.presentation.packages.sprujo;
public class sprhly extends sprjqy {
   private static final int spr_u00B6_ = 6;
   private static final int spr_u201C_ = 4;
   private int spr_u2018_;
   private static final int spr_u2020_ = 0;
   private static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 65520;
   private static final int spr_u201D_ = 2;
   private int spr_u2031_;

   public int spr_u2523__u258A_/* $VF was: spr┣▊ */() {
      return this.spr_u2018_;
   }

   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      if (i >= 0 && i < (this.spr_u2523__u258A_/* $VF was: spr┣▊ */() & 65535)) {
         if (((this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() & 65535) < 1 || (this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() & 65535) > 8) && this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() != 65520) {
            String s = spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"F\u000bJQ\u0015QTAR]\u000f\u0007N\u001dZ\u0014\u000f\u0002G\u001eZ\u001dKQM\u0014\u000f\u0013J\u0005X\u0014J\u001f\u000f@\u000f\u0010A\u0015\u000fI\u000f\u001e]Q\u001f\ti7iA\u0001"
            );
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = this.spr_u2449__u258A_/* $VF was: spr⑉▊ */();
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         int k = this.spr_u2109__u2589_/* $VF was: spr℉▉ */() & 65535;
         byte[] abyte1 = new byte[8];
         boolean flag = true;
         abyte1[0] = 0;
         abyte1[1] = 0;
         abyte1[2] = 0;
         abyte1[3] = 0;
         abyte1[4] = 0;
         abyte1[5] = 0;
         abyte1[6] = 0;
         abyte1[7] = 0;
         byte[] a = abyte1;
         sprtxaa.spr_u2527__u25A5_/* $VF was: spr┧▥ */(a, 0, j);
         System.arraycopy(a, 0, this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * (k & 65535), k & 65535);
      } else {
         throw new IllegalArgumentException(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("S}q}nywyq<m}ny9<jrgy{"));
      }
   }

   public sprhly(int i, int j) {
      super(i, j == 0 ? j : j + 6);
   }

   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i < (this.spr_u2523__u258A_/* $VF was: spr┣▊ */() & 65535)) {
         if (((this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() & 65535) < 1 || (this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() & 65535) > 8) && this.spr_u2449__u258A_/* $VF was: spr⑉▊ */() != 65520) {
            String s = spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"F\u000bJQ\u0015QTAR]\u000f\u0007N\u001dZ\u0014\u000f\u0002G\u001eZ\u001dKQM\u0014\u000f\u0013J\u0005X\u0014J\u001f\u000f@\u000f\u0010A\u0015\u000fI\u000f\u001e]Q\u001f\ti7iA\u0001"
            );
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = this.spr_u2449__u258A_/* $VF was: spr⑉▊ */();
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         } else {
            int j = this.spr_u2109__u2589_/* $VF was: spr℉▉ */() & 65535;
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            abyte1[0] = 0;
            abyte1[1] = 0;
            abyte1[2] = 0;
            abyte1[3] = 0;
            abyte1[4] = 0;
            abyte1[5] = 0;
            abyte1[6] = 0;
            abyte1[7] = 0;
            byte[] a = abyte1;
            System.arraycopy(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * (j & 65535), a, 0, j & 65535);
            return sprtxaa.spr_u253D__u25A5_/* $VF was: spr┽▥ */(a);
         }
      } else {
         throw new IllegalArgumentException(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("S}q}nywyq<m}ny9<jrgy{"));
      }
   }

   public int spr_u2449__u258A_/* $VF was: spr⑉▊ */() {
      return this.spr_u2031_;
   }

   public sprhly(int i, int j, int k) {
      super(i, 6 + (j & 65535) * (k != 65520 ? k & 65535 : 4));
      int i1 = 4;
      this.spr_u2593__u258A_/* $VF was: spr▓▊ */(j);
      this.spr_u252E__u258A_/* $VF was: spr┮▊ */(k);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 0, j & 65535);
      int a = 4;

      while ((i1 & 65535) < (j & 65535)) {
         i1 = a = a * 2 & 65535;
      }

      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 2, a & 65535);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 4, k & 65535);
   }

   @Override
   public void spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo sprujo) throws Exception {
      if (this.spr_u252F__u2013_/* $VF was: spr┯– */() != 0) {
         sprujo.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2540_/* $VF was: spr╀ */(), 0, 6);
         this.spr_u2593__u258A_/* $VF was: spr▓▊ */(sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 0));
         this.spr_u252E__u258A_/* $VF was: spr┮▊ */(sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 4));
         this.spr_u25A4__u258A_/* $VF was: spr▤▊ */(6 + (this.spr_u2523__u258A_/* $VF was: spr┣▊ */() & 65535) * (this.spr_u2109__u2589_/* $VF was: spr℉▉ */() & 65535));
         sprujo.spr_u2586__u00AC_/* $VF was: spr▆¬ */(
            this.spr_u2540_/* $VF was: spr╀ */(), 6, (this.spr_u2523__u258A_/* $VF was: spr┣▊ */() & 65535) * (this.spr_u2109__u2589_/* $VF was: spr℉▉ */() & 65535)
         );
      }
   }

   public byte[] spr_u25A9__u2589_/* $VF was: spr▩▉ */(int i) {
      int a;
      byte[] abyte1 = new byte[a = this.spr_u2109__u2589_/* $VF was: spr℉▉ */() & 65535];
      boolean flag = true;
      byte[] ax = abyte1;
      System.arraycopy(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * (a & 65535), ax, 0, a & 65535);
      return ax;
   }

   private int spr_u2109__u2589_() {
      return this.spr_u2449__u258A_() != 65520 ? this.spr_u2449__u258A_() : 4;
   }

   private /* synthetic */ void spr_u2593__u258A_(int value) {
        this.spr_u2018_ = value;
    }

   private /* synthetic */ void spr_u252E__u258A_(int value) {
        this.spr_u2031_ = value;
    }
}
