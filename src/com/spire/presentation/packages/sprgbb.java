package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.StringTokenizer;

public class sprgbb implements sprea {
   private final sprnb spr_u201D_;
   // $VF: synthetic field
   public final sprgab spr_u2031_;

   public sprgbb(sprgab arg0, sprnb arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
   }

   public Object spr_u2527_/* $VF was: spr┧ */(sprpva arg0) throws IOException {
      boolean var2 = false;
      String var3 = null;
      Iterator var5 = arg0.spr_u2540__u201D_/* $VF was: spr╀” */().iterator();

      while (var5.hasNext()) {
         sprgoa var6;
         if ((var6 = (sprgoa)var5.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0002Y\u0013\u001b$O\u0000S"))
            && var6.spr_u2540_/* $VF was: spr╀ */().equals(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ak0\t6\u0015,\u0017!\u00021"))) {
            var2 = true;
         } else if (var6.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4s;\u001b9X\u0016Y"))) {
            var3 = var6.spr_u2540_/* $VF was: spr╀ */();
         }
      }

      byte[] var11 = arg0.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */();

      try {
         if (var2) {
            StringTokenizer var10000 = new StringTokenizer(var3, ",");
            String var7 = var10000.nextToken();
            byte[] var8 = sprmma.spr_u250A__u201D_/* $VF was: spr┊” */(var10000.nextToken());
            return new spreab(var7, var8, var11, this.spr_u201D_);
         } else {
            return this.spr_u201D_.spr_u2529_/* $VF was: spr┩ */(var11);
         }
      } catch (IOException var9) {
         if (var2) {
            throw new sprkza(
               sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\"\r$\u00107\u0001.\u001a)U#\u0010$\u001a#\u001c)\u0012gXg\u0005+\u0010&\u0006\"U$\u001d\"\u0016,U7\u00144\u00060\u001a5\u0011g\u0014)\u0011g\u0011&\u0001&["
               ),
               var9
            );
         } else {
            throw new sprkza(var9.getMessage(), var9);
         }
      } catch (IllegalArgumentException var10) {
         if (var2) {
            throw new sprkza(
               sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0015N\u0013S\u0000B\u0019Y\u001e\u0016\u0014S\u0013Y\u0014_\u001eQP\u001bPF\u001cS\u0011E\u0015\u0016\u0013^\u0015U\u001b\u0016\u0000W\u0003E\u0007Y\u0002RPW\u001eRPR\u0011B\u0011\u0018"
               ),
               var10
            );
         } else {
            throw new sprkza(var10.getMessage(), var10);
         }
      }
   }
}
