package com.spire.presentation.packages;

@sprtea
public class sprjzn extends sprrzn {
   @sprtea
   public sprjzn spr_u2446__u250E_/* $VF was: spr⑆┎ */(String s) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null)) {
         throw new IllegalArgumentException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("旖付剆衆旖付桖诨ｙg\u0015Ｇ乜胓乫穔"));
      }

      this.spr_u258E__u2511_/* $VF was: spr▎┑ */("ID", s);
      return this;
   }

   @sprtea
   public sprjzn() {
      super(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("N)d%"));
   }

   @sprtea
   public sprjzn spr_u06E9__u2512_/* $VF was: spr۩┒ */(sprlgo sprlgo) {
      if (sprlgo == null) {
         throw new IllegalArgumentException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("旖付剆衆旖付掞连ｙh8B4Ｇ乜胓乫穔"));
      }

      this.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprlgo.toString());
      return this;
   }

   @sprtea
   public String spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      String s;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("ID"), null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         return s;
      } else {
         throw new IllegalArgumentException(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("斏亶刟蠨斏亶栏讆\uff00\tLｉ丅肽串稺"));
      }
   }

   @sprtea
   public sprjzn(String s, sprlgo sprlgo) {
      this();
      this.spr_u2446__u250E_/* $VF was: spr⑆┎ */(s).spr_u06E9__u2512_/* $VF was: spr۩┒ */(sprlgo);
   }

   @sprtea
   public sprlgo spr_u250F__u250E_/* $VF was: spr┏┎ */() {
      String s;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         return sprlgo.spr_u2544__u201C_/* $VF was: spr╄“ */(s);
      } else {
         throw new IllegalArgumentException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("旖付剆衆旖付掞连ｙh8B4Ｇ乜胓乫穔"));
      }
   }

   @sprtea
   public sprjzn(sprnco sprnco) {
      super(sprnco);
   }
}
