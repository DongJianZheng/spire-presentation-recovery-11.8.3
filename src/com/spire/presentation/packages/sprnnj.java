package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public class sprnnj {
   private static Map spr_u2031_ = spr_u2512__u233E_/* $VF was: spr┒⌾ */();

   // $VF: synthetic method
   private static Map spr_u2512__u233E_/* $VF was: spr┒⌾ */() {
      HashMap var0 = new HashMap();
      Enumeration var1 = sprchl.spr_u2542__u2019_/* $VF was: spr╂’ */();

      while (var1.hasMoreElements()) {
         String var2;
         sprzkl var3;
         sprgxh var4;
         if ((var3 = sprnhm.spr_u2544__u2449_/* $VF was: spr╄⑉ */(var2 = (String)var1.nextElement())) != null
            && sprmvh.spr_u2327__u233C_/* $VF was: spr⌧⌼ */(var4 = var3.spr_u00AC__u203C_/* $VF was: spr¬‼ */())) {
            var0.put(var4, sprchl.spr_u2544__u2449_/* $VF was: spr╄⑉ */(var2).spr_u00AC__u203C_/* $VF was: spr¬‼ */());
         }
      }

      sprgxh var5 = sprchl.spr_u2544__u2449_/* $VF was: spr╄⑉ */(sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0011l\u0012{V+Q/]")).spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      var0.put(
         new sprvth(
            var5.spr_u2580__u2020_/* $VF was: spr▀† */().spr_u2518_/* $VF was: spr┘ */(),
            var5.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
            var5.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
            var5.spr_u252D__u2013_/* $VF was: spr┭– */(),
            var5.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */(),
            true
         ),
         var5
      );
      return var0;
   }

   public static sprgxh spr_u25D1__u233C_/* $VF was: spr◑⌼ */(sprgxh arg0) {
      sprgxh var1 = (sprgxh)spr_u2031_.get(arg0);
      return null != var1 ? var1 : arg0;
   }

   // $VF: synthetic method
   private sprnnj() {
   }
}
