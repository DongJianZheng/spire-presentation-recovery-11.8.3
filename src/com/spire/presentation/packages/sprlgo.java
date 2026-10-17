package com.spire.presentation.packages;

@sprtea
public class sprlgo extends sprmgo {
   private String spr_u2031_;

   @sprtea
   public boolean spr_u2593__u2512_/* $VF was: spr▓┒ */(String s) {
      return sprraia.spr_u25A8__u21C6__uFEFF__u2014_/* $VF was: spr▨⇆﻿— */(this.spr_u2031_, s, (short)4);
   }

   @sprtea
   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      int i;
      if ((i = this.spr_u2031_.lastIndexOf(47)) == -1) {
         return this.spr_u2031_;
      } else {
         return i == this.spr_u2031_.length() - 1 ? "" : this.spr_u2031_.substring(i + 1);
      }
   }

   @sprtea
   public static sprlgo spr_u2503__u2512_/* $VF was: spr┃┒ */(sprnco sprnco) {
      return sprnco == null ? null : spr_u2544__u201C_/* $VF was: spr╄“ */(sprnco.spr_u2529__u250E_/* $VF was: spr┩┎ */());
   }

   @sprtea
   public String[] spr_u2013__u2021_/* $VF was: spr–‡ */() {
      return sprqio.spr_u2512__u2513_/* $VF was: spr┒┓ */(this.spr_u2031_, "/", true);
   }

   @sprtea
   public sprlgo spr_u2595__u2512_/* $VF was: spr▕┒ */(String s) {
      this.spr_u2031_ = s;
      return this;
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprlgo spr_u257C__u2512_/* $VF was: spr╼┒ */(String s) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null)) {
         return this;
      }

      String s1 = this.spr_u2031_;
      if (sprraia.spr_u25A8__u21C6__uFEFF__u2014_/* $VF was: spr▨⇆﻿— */(this.spr_u2031_, "/", (short)4)) {
         s1 = s1.substring(0, 0 + (s1.length() - 1));
      }

      if (sprraia.spr_u2476__u222B__uFEFF__u2014_/* $VF was: spr⑶∫﻿— */(s, "/", (short)4)) {
         s = s.substring(1);
      }

      return new sprlgo(new StringBuilder().insert(0, s1).append("/").append(s).toString());
   }

   @sprtea
   public sprlgo(String s) {
      this.spr_u2031_ = s;
   }

   @sprtea
   public String spr_u2587__u2512_/* $VF was: spr▇┒ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public static sprlgo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? new sprlgo(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s))
         : null;
   }

   @sprtea
   public String spr_u2042__u250F_/* $VF was: spr⁂┏ */() {
      int i;
      return (i = this.spr_u2031_.lastIndexOf(47)) == -1 ? "" : this.spr_u2031_.substring(0, 0 + i);
   }

   @sprtea
   public sprlgo spr_u2506__u250F_/* $VF was: spr┆┏ */(sprlgo sprlgo) {
      return sprlgo == null ? this : this.spr_u257C__u2512_/* $VF was: spr╼┒ */(sprlgo.spr_u2587__u2512_/* $VF was: spr▇┒ */());
   }
}
