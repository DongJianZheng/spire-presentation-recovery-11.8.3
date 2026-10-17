package com.spire.presentation.packages;

import java.io.IOException;

public class sprbpl implements sprjn {
   private final sprywl spr_u2031_;

   public sprbpl(byte[] abyte) throws spritl {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public sprug<sprpxl> spr_u2121__u201D_/* $VF was: spr℡” */() {
      return this.spr_u2031_.spr_u2121__u201D_/* $VF was: spr℡” */();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprbpl(sprlvm sprlvm) throws spritl {
      try {
         this.spr_u2031_ = new sprywl(sprlvm);
      } catch (sprlyl sprlyl) {
         throw new spritl(
            new StringBuilder().insert(0, sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("U>T9W-U:\\\u007fJ:K/W1K:\u0002\u007f")).append(sprlyl.getMessage()).toString(),
            sprlyl
         );
      }

      if (this.spr_u2031_.spr_u25A8__u21A1_/* $VF was: spr▨↡ */().spr_u2339_/* $VF was: spr⌹ */() != 0) {
         throw new spritl(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=$<#?7= 4e\" #5?+# je\u0003,7+57\u0019+6*p6$7%&$0\" #e6*%+4"));
      }

      if (this.spr_u2031_.spr_u2508__u21A0_/* $VF was: spr┈↠ */() != null) {
         throw new spritl(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("U>T9W-U:\\\u007fJ:K/W1K:\u0002\u007fk6_1];\u0018\u001cW1L:V+\u00189W*V;"));
      }
   }

   public sprug<sprtpl> spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2031_.spr_u233B__u2021_/* $VF was: spr⌻‡ */();
   }

   private static sprlvm spr_u233E__u203B_(byte[] arg0) throws spritl {
      try {
         return sprlvm.spr_u2531__u201C_(sprxgf.spr_u25D1__u2019_(arg0));
      } catch (Exception var2) {
         throw new spritl((new StringBuilder()).insert(0, sprqnaa.spr_u2156__u201C_("(1)6*\"(5!p!111\u007fp")).append(var2.getMessage()).toString(), var2);
      }
   }
}
