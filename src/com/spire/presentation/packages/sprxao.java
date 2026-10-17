package com.spire.presentation.packages;

@sprtea
public class sprxao extends sprrzn {
   @sprtea
   public sprxao() {
      super(sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\u001c\n\u001a\u0010\u000e\u0016\u001e"));
   }

   @sprtea
   public sprlgo spr_u25D0__u250E_/* $VF was: spr◐┎ */() {
      String s;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("BaseLoc"), null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         )
       {
         return sprlgo.spr_u2544__u201C_/* $VF was: spr╄“ */(s);
      } else {
         throw new IllegalArgumentException(sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("挱各匳冐皲筫吻揚迆斒什＝ttEpzzU＜丌穯"));
      }
   }

   @sprtea
   public sprxao spr_u2446__u250E_/* $VF was: spr⑆┎ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */("ID", s);
         return this;
      } else {
         throw new IllegalArgumentException(sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("笚呶扲笅窄盿档讽ｬ2 ｲ乞稁"));
      }
   }

   @sprtea
   public sprxao(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprxao spr_u2243__u250E_/* $VF was: spr≃┎ */(sprlgo sprlgo) {
      if (sprlgo == null) {
         throw new IllegalArgumentException(sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("挱各匳冐皲筫吻揚迆斒什＝ttEpzzU＜丌穯"));
      }

      this.spr_u258E__u2511_/* $VF was: spr▎┑ */("BaseLoc", sprlgo.toString());
      return this;
   }

   @sprtea
   public sprtvn spr_u2583_/* $VF was: spr▃ */() {
      return sprtvn.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("Type"));
   }

   @sprtea
   public sprxao spr_u2507__u250F_/* $VF was: spr┇┏ */(sprtvn sprtvn) {
      if (sprtvn == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */("Type");
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */("Type", sprtvn.toString());
         return this;
      }
   }

   @sprtea
   public String spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      String s;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("ID"), null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         return s;
      } else {
         throw new IllegalArgumentException(sprcqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("笚呶扲笅窄盿档讽ｬ2 ｲ乞稁"));
      }
   }
}
