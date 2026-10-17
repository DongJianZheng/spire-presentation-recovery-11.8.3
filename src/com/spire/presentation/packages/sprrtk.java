package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproel;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrgl;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprud;
import com.spire.presentation.packages.sprxxda;
import com.spire.presentation.packages.sprzdq;
public class sprrtk implements spraq, sprud {
   private final int spr_u201C_;
   private byte[] spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private static final byte[] spr_u203C_;
   private final int spr_u201D_;
   private final sproel spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("iVCx")).append(this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */().substring(6)).toString();
   }

   static {
      byte[] abyte = new byte[100];
      boolean flag = true;
      spr_u203C_ = abyte;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u2031_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (this.spr_u2026_) {
         if (!this.spr_u2020_) {
            throw new IllegalStateException(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0019\u00007A:\u000e A=\u000f=\u0015=\u00008\b.\u00040"));
         }

         byte[] abyte1 = sprrgl.spr_u2535__u244A_/* $VF was: spr┵⑊ */(j * 8);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      }

      int k = this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (this.spr_u2026_) {
         if (!this.spr_u2020_) {
            throw new IllegalStateException(sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("iVCx\u0002uMo\u0002rLrVrCwKaG\u007f"));
         }

         byte[] abyte1 = sprrgl.spr_u2535__u244A_/* $VF was: spr┵⑊ */(0L);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         this.spr_u2026_ = false;
      }

      return this.spr_u2031_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      if (!this.spr_u2020_) {
         throw new IllegalStateException(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0019\u00007A:\u000e A=\u000f=\u0015=\u00008\b.\u00040"));
      }

      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      sprtpk sprtpk = (sprtpk)sprbj;
      this.spr_u2018_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
      this.spr_u2020_ = true;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (this.spr_u2026_) {
         if (!this.spr_u2020_) {
            throw new IllegalStateException(sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("iVCx\u0002uMo\u0002rLrVrCwKaG\u007f"));
         }

         byte[] abyte1 = sprrgl.spr_u2535__u244A_/* $VF was: spr┵⑊ */(this.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() * 8);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      }

      int j = this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */());
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      if (!this.spr_u2020_) {
         throw new IllegalStateException(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0019\u00007A:\u000e A=\u000f=\u0015=\u00008\b.\u00040"));
      }

      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprrtk sprrtk;
      label15: {
         this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
         if (this.spr_u2018_ != null) {
            if (this.spr_u201C_ == 128) {
               sprrtk = this;
               this.spr_u3027__u2446_/* $VF was: spr〧⑆ */(this.spr_u2018_, 168);
               break label15;
            }

            this.spr_u3027__u2446_/* $VF was: spr〧⑆ */(this.spr_u2018_, 136);
         }

         sprrtk = this;
      }

      sprrtk.spr_u2026_ = true;
   }

   public sprrtk(int i, byte[] abyte) {
      this.spr_u2031_ = new sproel(i, sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("iVCx")), abyte);
      this.spr_u201C_ = i;
      this.spr_u201D_ = i * 2 / 8;
   }

   private /* synthetic */ void spr_u3027__u2446_(byte[] arg0, int arg1) {
        byte[] byArray = sprrgl.spr_u25CF__u2449_((long)arg1);
        this.spr_u2449_(byArray, 0, byArray.length);
        byte[] byArray2 = sprrtk.spr_u251C__u201D_(arg0);
        this.spr_u2449_(byArray2, 0, byArray2.length);
        int n = arg1 - (byArray.length + byArray2.length) % arg1;
        if (n > 0 && n != arg1) {
            int n2 = n;
            while (n2 > spr_u203C_.length) {
                this.spr_u2449_(spr_u203C_, 0, spr_u203C_.length);
                n2 = n - spr_u203C_.length;
            }
            this.spr_u2449_(spr_u203C_, 0, n);
        }
    }

   private static byte[] spr_u251C__u201D_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 * 8);
      long recoveredValue2 = (long)(recoveredValue1);
      byte[] recoveredValue3 = com.spire.presentation.packages.sprrgl.spr_u25CF__u2449_((long)(recoveredValue2));
      byte[] recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue3), (byte[])(arg0));
      return (byte[])(recoveredValue4);
   }
}
