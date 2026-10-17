package com.spire.presentation.packages;

@sprtea
public class sprhmn {
   private sprvqo spr_u203C_;
   private sprghn spr_u201D_;
   private StringBuilder spr_u2031_ = new StringBuilder();

   @sprtea
   public String spr_u25D0__u250C_/* $VF was: spr◐┌ */(String s) {
      this.spr_u2031_.setLength(0);

      for (Object __boxedElement13 : new sprcop(s)) { int i = (Integer)__boxedElement13;
         if (this.spr_u203C_.spr_u3027__u2524_/* $VF was: spr〧┤ */(i) >= 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
         }
      }

      return this.spr_u2031_.toString();
   }

   @sprtea
   public String spr_u222E__u250C_/* $VF was: spr∮┌ */(sprpon[] asprpon) {
      this.spr_u2031_.setLength(0);
      sprpon[] asprpon1 = asprpon;
      int i = asprpon.length;

      int j;
      for (int k3 = j = 0; k3 < i; k3 = ++j) {
         sprpon sprpon;
         if ((sprpon = asprpon1[j]).spr_u2584__u2508_/* $VF was: spr▄┈ */() != 0) {
            boolean flag = sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length != 1 || sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length != 1;
            int k;
            if (!flag) {
               k = 0;
               sprqjn[] asprqjn;
               int l1 = (asprqjn = sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */()).length;

               int i2;
               for (int j3 = i2 = 0; j3 < l1; j3 = ++i2) {
                  sprqjn sprqjn = asprqjn[i2];
                  int k2 = this.spr_u06E9__u2508_/* $VF was: spr۩┈ */().spr_u2018__u2525_/* $VF was: spr‘┥ */(sprqjn.spr_u257C__u2507_/* $VF was: spr╼┇ */());
                  int k1 = sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */()[k];
                  this.spr_u06E9__u2508_/* $VF was: spr۩┈ */().spr_u2327__u251D_/* $VF was: spr⌧┝ */(k1, k2);
                  k++;
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(k1));
               }
            } else {
               for (int l2 = k = 0; l2 < sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length; l2 = k) {
                  sprqjn sprqjnx;
                  int l = (sprqjnx = sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */()[k]).spr_u257C__u2507_/* $VF was: spr╼┇ */();
                  int[] aint;
                  sprhmn sprhmn;
                  if (k >= sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length) {
                     int[] aint3 = new int[1];
                     boolean flag2 = true;
                     aint3[0] = sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */()[sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length - 1];
                     aint = aint3;
                     sprhmn = this;
                  } else {
                     if (k == sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length - 1) {
                        int[] aint1 = new int[sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length - k];
                        int i4 = 1;
                        aint = aint1;

                        int i1;
                        for (int i3 = i1 = 0; i3 < aint.length; i3 = i1) {
                           Integer[] ainteger = sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */();
                           int l3 = i1;
                           i4 = ainteger[k + i1];
                           i1++;
                           aint[l3] = i4;
                        }
                     } else {
                        int[] aint2 = new int[1];
                        boolean flag1 = true;
                        aint2[0] = sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */()[k];
                        aint = aint2;
                     }

                     sprhmn = this;
                  }

                  int j2 = sprhmn.spr_u06E9__u2508_/* $VF was: spr۩┈ */().spr_u2018__u2525_/* $VF was: spr‘┥ */(sprqjnx.spr_u257C__u2507_/* $VF was: spr╼┇ */());
                  int j1 = this.spr_u06E9__u2508_/* $VF was: spr۩┈ */().spr_u215B__u2524_/* $VF was: spr⅛┤ */(aint);
                  this.spr_u06E9__u2508_/* $VF was: spr۩┈ */().spr_u2327__u251D_/* $VF was: spr⌧┝ */(j1, j2);
                  k++;
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(j1));
               }
            }
         }
      }

      return this.spr_u2031_.toString();
   }

   @sprtea
   public sprhmn(sprfzo sprfzo) {
      this.spr_u203C_ = sprfzo.spr_u253D__u251D_/* $VF was: spr┽┝ */(false, true, false);
      this.spr_u201D_ = new sprghn(this.spr_u203C_);
      this.spr_u203C_.spr_u3027__u2524_/* $VF was: spr〧┤ */(32);
   }

   public sprvqo spr_u06E9__u2508_/* $VF was: spr۩┈ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u201D__u2019_/* $VF was: spr”’ */(spreen spreen) {
      this.spr_u203C_.spr_u2120__u2524_/* $VF was: spr℠┤ */(spreen);
      sproin sproin = new sproin(spreen);
      sprghn sprghn = this.spr_u201D_;
      String s = sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bs\ni(T2\u00144");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      sprghn.spr_u201C__u250C_/* $VF was: spr“┌ */(sproin, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      sproin.spr_u2538__u250A_/* $VF was: spr┸┊ */(
         sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("~W\u0006makq9\u0010A\u0012[0f*&,6\n9*&,Kqu>{!y\"s7y?bqf>f"), this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
      );
   }

   @sprtea
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      String s;
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s = this.spr_u203C_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u215C__u251C_/* $VF was: spr⅜├ */())) {
         s = this.spr_u203C_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u3020__u251C_/* $VF was: spr〠├ */();
      }

      return s;
   }
}
