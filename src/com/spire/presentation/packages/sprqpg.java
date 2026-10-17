package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprqpg {
   private static final Map spr_u2031_ = new HashMap();

   static {
      spr_u2031_.put(sprdl.spr_u2526_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-d+i]X\u0006[\u0007g\"n,|'n^"));
      spr_u2031_.put(sprdl.spr_u2247_, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`xfu\u0010DKGJ{ora`jr\u0010\u0006\u0014"));
      spr_u2031_.put(sprdl.spr_u2585_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-d+i]X\u0006[\u0007g\"n,|'nZ\u001e]"));
      spr_u2031_.put(sprdl.spr_u250C__uFEFF__u2014_, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`xfu\u0010DKGJ{ora`jr\u0010\u0001\u0016"));
      spr_u2031_.put(sprdl.spr_u2503_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-d+i]X\u0006[\u0007g\"n,|'n\\\u0017["));
      spr_u2031_.put(sprwr.spr_u203B_, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`xfu\u0010DKGJ{ora`jr\u0011\u001e\u0010\u0001\u0016"));
      spr_u2031_.put(sprwr.spr_u222C_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-d+i]X\u0006[\u0007g\"n,|'n\\\u0002]\u001aY"));
      spr_u2031_.put(sprwr.spr_uFEFF__u2014_, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`xfu\u0010DKGJ{ora`jr\u0011\u001e\u0011\u000b\u0016"));
      spr_u2031_.put(sprwr.spr_u201C_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-d+i]X\u0006[\u0007g\"n,|'n\\\u0002Z\u001e]"));
      spr_u2031_.put(sprqo.spr_u2031_, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`xfu\u0010DKGJ{oratm`v\u0000\u0016\u0002\u0013"));
   }

   public static String spr_u2328__u2327_/* $VF was: spr⌨⌧ */(sprlem sprlem) {
      if (!spr_u2031_.containsKey(sprlem)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0000\u000f\u001f]\t\u000f\t@\u001d\u000f\u000eC\b@\u001dF\u001bG\u0002\u0015O"))
               .append(sprlem)
               .toString()
         );
      } else {
         return (String)spr_u2031_.get(sprlem);
      }
   }
}
