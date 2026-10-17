package com.spire.presentation.packages;

public class sprbjea {
   public final int spr_u00AE_;
   public final sprddea spr_u00A9_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final boolean spr_u201C_;
   public final int spr_u2018_;
   public final int[][] spr_u2020_;
   public final int spr_u2026_;
   public final int spr_u203C_;
   public final sprndea spr_u201D_;
   public final byte[][] spr_u2031_;

   public sprbjea(sprndea sprndea, sprddea sprddea, boolean i, int j, int k, int l) {
      this.spr_u201D_ = sprndea;
      this.spr_u2019_ = sprndea.spr_u2019_;
      this.spr_u2018_ = sprndea.spr_u00AE_;
      this.spr_u00A9_ = sprddea;
      this.spr_u201C_ = i || !sprndea.spr_u2022_;
      this.spr_u203C_ = i ? sprndea.spr_u2018_ : sprndea.spr_u2031_;
      this.spr_u00AE_ = j;
      this.spr_u00B6_ = k;
      this.spr_u2026_ = l;
      if (sprddea == sprddea.spr_u201D_) {
         this.spr_u2020_ = new int[k][this.spr_u203C_];
         this.spr_u2031_ = (byte[][])null;
      } else if (sprddea == sprddea.spr_u2031_) {
         this.spr_u2031_ = new byte[k][this.spr_u203C_];
         this.spr_u2020_ = (int[][])null;
      } else {
         throw new sprmnea(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("J)Lha%I/M\u0004A&MhA&A<A)D!R)\\!G&"));
      }
   }

   public sprnkea spr_u2554__u00AC__uFEFF__u2014_/* $VF was: spr╔¬﻿— */(int i) {
      if (i >= 0 && i <= this.spr_u00B6_) {
         sprnkea sprnkea = this.spr_u00A9_ == sprddea.spr_u201D_
            ? new sprnkea(this.spr_u201D_, this.spr_u00A9_, this.spr_u201C_, this.spr_u2020_[i], null)
            : new sprnkea(this.spr_u201D_, this.spr_u00A9_, this.spr_u201C_, null, this.spr_u2031_[i]);
         sprnkea.spr_u215F__u00AC__uFEFF__u2014_/* $VF was: spr⅟¬﻿— */(this.spr_u3028__u00AC__uFEFF__u2014_/* $VF was: spr〨¬﻿— */(i));
         return sprnkea;
      } else {
         throw new sprseea(
            new StringBuilder()
               .insert(0, sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t6/w98<w"))
               .append(i)
               .append(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\b\u001b@']$LhJ-\b8G;A<A>MhI&LhD-[;\b<@)Fh"))
               .append(this.spr_u00B6_)
               .toString()
         );
      }
   }

   public int spr_u215C__u00AC__uFEFF__u2014_/* $VF was: spr⅜¬﻿— */(int i) {
      int j;
      if ((j = (i - this.spr_u00AE_) / this.spr_u2026_) < 0) {
         return 0;
      } else {
         return j < this.spr_u00B6_ ? j : this.spr_u00B6_ - 1;
      }
   }

   public int spr_u3028__u00AC__uFEFF__u2014_/* $VF was: spr〨¬﻿— */(int i) {
      return i * this.spr_u2026_ + this.spr_u00AE_;
   }

   public int spr_u2519__u00AC__uFEFF__u2014_/* $VF was: spr┙¬﻿— */(int i) {
      int k;
      int j = (k = i - this.spr_u00AE_) >= 0 && k % this.spr_u2026_ == 0 ? k / this.spr_u2026_ : -1;
      return j < this.spr_u00B6_ ? j : -1;
   }
}
