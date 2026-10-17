package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprkjl;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.spruua;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprxxda;
import com.spire.presentation.packages.sprybl;
public class sprxhl extends sprkjl implements sprmr {
   private boolean spr_u2026_;
   private int[] spr_u203C_ = null;
   private int[] spr_u201D_ = null;
   private int[] spr_u2031_ = null;
   public static final int spr_u201C_ = 8;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\f@,w,3,}.z'vi}&giz'z=z(\u007f `,w"));
      }

      if (i + 8 > abyte.length) {
         throw new sprddl(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b:\u0011!\u0015t\u0003!\u00072\u0004&A \u000e;A'\t;\u0013 "));
      }

      if (j + 8 > abyte1.length) {
         throw new sprwjl(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("|<g9f=3+f/u,aig&|i`!|;g"));
      }

      byte[] abyte3 = new byte[8];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      if (this.spr_u2026_) {
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u203C_, abyte, i, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u201D_, abyte2, 0, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2031_, abyte2, 0, abyte1, j);
      } else {
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2031_, abyte, i, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u201D_, abyte2, 0, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u203C_, abyte2, 0, abyte1, j);
      }

      return 8;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   public sprxhl() {
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), this.spr_u233E__u2013_/* $VF was: spr⌾– */()));
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u001121\u00051");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */(" }?r%z-39r;r$v=v;39r:`,wig&3\rV\u001av-viz'z=3d3"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      byte[] abyte;
      if ((abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */()).length != 24 && abyte.length != 16) {
         throw new IllegalArgumentException(
            sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n1\u0018t\u0012=\u001b1A9\u0014'\u0015t\u00031AeWt\u000e&AfUt\u0003-\u00151\u0012z")
         );
      }

      this.spr_u2026_ = (boolean)i;
      byte[] abyte4 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      this.spr_u203C_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, abyte1);
      abyte4 = new byte[8];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 8, abyte2, 0, abyte2.length);
      byte[] abyte5;
      if (!i) {
         flag = true;
         abyte5 = abyte2;
      } else {
         flag = false;
         abyte5 = abyte2;
      }

      this.spr_u201D_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */(flag, abyte5);
      if (abyte.length == 24) {
         abyte4 = new byte[8];
         flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 16, abyte3, 0, abyte3.length);
         this.spr_u2031_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, abyte3);
      } else {
         this.spr_u2031_ = this.spr_u203C_;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), this.spr_u233E__u2013_/* $VF was: spr⌾– */(), sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */(this.spr_u2026_))
      );
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   private /* synthetic */ int spr_u233E__u2013_() {
        if (this.spr_u203C_ != null) {
            sprxhl sprxhl2 = this;
            if (sprxhl2.spr_u203C_ == sprxhl2.spr_u2031_) {
                return 80;
            }
        }
        return 112;
    }
}
