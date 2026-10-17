package com.spire.presentation.packages;

public class spruwy extends sprrys {
   public static final int spr_u201D_ = 4068;

   public void spr_u244A__u2516_/* $VF was: spr⑊┖ */(String s) {
      sprxez a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4026), sprxez.class)) != null) {
         if (s == null) {
            this.spr_u2031_.remove(a);
         } else {
            a.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
         }
      } else {
         if (s != null) {
            boolean flag = true;
            this.spr_u2031_.add(1, new sprxez(s, (short)0));
         }
      }
   }

   public void spr_u2539__u2588_/* $VF was: spr┹█ */(long i) {
      ((sprjwy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4120)).spr_u2539__u2588_/* $VF was: spr┹█ */(i);
   }

   public spruwy(long i, String s, long j) {
      this.spr_u2026_ = 4068;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)15);
      sprlfz a;
      (a = new sprlfz()).spr_u2542__u2590_/* $VF was: spr╂▐ */(i);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, a);
      if (s != null) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprxez(s, (short)0));
      }

      sprjwy ax = new sprjwy();
      ax.spr_u2539__u2588_/* $VF was: spr┹█ */(j);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, ax);
   }

   public long spr_u224C__u250C_/* $VF was: spr≌┌ */() {
      return ((sprlfz)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4051)).spr_u2517__u21C6_/* $VF was: spr┗⇆ */();
   }

   public long spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return ((sprjwy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4120)).spr_u2528__u21C7_/* $VF was: spr┨⇇ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4068;
   }

   public spruwy(int i, int j, int k, byte[] abyte) throws Exception {
      super(null, i, j, k, abyte);
   }

   public String spr_u250A__u2509_/* $VF was: spr┊┉ */() {
      sprxez a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4026), sprxez.class)) != null ? a.spr_u2327_/* $VF was: spr⌧ */() : null;
   }
}
