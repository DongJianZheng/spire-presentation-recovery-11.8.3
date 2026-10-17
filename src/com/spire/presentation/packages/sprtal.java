package com.spire.presentation.packages;

public class sprtal implements sprmr {
   private static final int spr_u00A9_ = 32;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_ = false;
   private static final int spr_u2020_ = -1640531527;
   private static final int spr_u2026_ = 8;
   private static final int spr_u203C_ = -957401312;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bsDi\u000btEt_tJqBnNy")).toString()
         );
      } else if (i + 8 > abyte.length) {
         throw new sprddl(sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\\(G,\u0012:G>T=@xF7]xA0]*F"));
      } else if (j + 8 > abyte1.length) {
         throw new sprwjl(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("r^i[h_=IhM{No\u000biDr\u000bnCrYi"));
      } else {
         return this.spr_u2019_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[6D9^1VxB9@9_=F=@xB9A+W<\u0012,]xf\u001dsx[6[,\u0012u\u0012"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      this.spr_u2019_ = (boolean)i;
      this.spr_u2018_ = true;
      sprtpk sprtpk = (sprtpk)sprbj;
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u001ds");
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           if (arg0.length != 16) {
               throw new IllegalArgumentException(sprniaa.spr_u2156__u201C_("`xR=XtQx\u000bp^n_=Ix\u000b,\u0019%\u000b\u007fBiX3"));
           }
           this.spr_u2031_ = this.spr_u257E__uFE3B_(arg0, 0);
           this.spr_u201D_ = this.spr_u257E__uFE3B_(arg0, 4);
           this.spr_u201C_ = this.spr_u257E__uFE3B_(arg0, 8);
           this.spr_u00B6_ = this.spr_u257E__uFE3B_(arg0, 12);
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtal sprtal2 = this;
           int n4 = sprtal2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprtal2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = -957401312;
           int n7 = n3 = 0;
           while (n7 != 32) {
               n4 -= ((n5 -= (n4 << 4) + this.spr_u201C_ ^ n4 + n6 ^ (n4 >>> 5) + this.spr_u00B6_) << 4) + this.spr_u2031_ ^ n5 + n6 ^ (n5 >>> 5) + this.spr_u201D_;
               n6 += 1640531527;
               n7 = ++n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtal sprtal2 = this;
           int n4 = sprtal2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprtal2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = 0;
           int n7 = n3 = 0;
           while (n7 != 32) {
               n5 += ((n4 += (n5 << 4) + this.spr_u2031_ ^ n5 + (n6 -= 1640531527) ^ (n5 >>> 5) + this.spr_u201D_) << 4) + this.spr_u201C_ ^ n4 + n6 ^ (n4 >>> 5) + this.spr_u00B6_;
               n7 = ++n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

   
       private /* synthetic */ int spr_u257E__uFE3B_(byte[] arg0, int arg1) {
           return arg0[arg1] << 24 | (arg0[++arg1] & 0xFF) << 16 | (arg0[++arg1] & 0xFF) << 8 | arg0[++arg1] & 0xFF;
       }

   
       private /* synthetic */ void spr_u258E__uFE3C_(int arg0, byte[] arg1, int arg2) {
           byte[] byArray = arg1;
           byte[] byArray2 = arg1;
           byArray[arg2++] = (byte)(arg0 >>> 24);
           byArray2[arg2++] = (byte)(arg0 >>> 16);
           byArray[arg2++] = (byte)(arg0 >>> 8);
           byArray2[arg2] = (byte)arg0;
       }
}
