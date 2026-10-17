package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprmfr implements sprxfa {
   private String spr_u2031_;

   public sprmfr(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public sprjbr[] spr_u25CF__u00AE_/* $VF was: spr●® */() {
      sprjbr[] asprjbr1;
      try {
         String[] a = sprsyia.spr_u2550__u2326__uFEFF__u2014_/* $VF was: spr═⌦﻿— */(this.spr_u2031_, sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("w-ww;"), 1);
         String[] astring1 = sprsyia.spr_u2550__u2326__uFEFF__u2014_/* $VF was: spr═⌦﻿— */(this.spr_u2031_, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("pH.\u00129"), 1);
         String[] astring4 = new String[a.length + astring1.length];
         boolean flag1 = true;
         String[] astring2 = astring4;
         System.arraycopy(a, 0, astring2, 0, a.length);
         System.arraycopy(astring1, 0, astring2, a.length, astring1.length);
         if (astring2.length >= 1) {
            int i = 0;
            ArrayList arraylist = new ArrayList(astring2.length);
            String[] ax = astring2;
            int j = astring2.length;

            int axx;
            for (int j1 = axx = 0; j1 < j; j1 = ++axx) {
               String s1 = ax[axx];

               try {
                  String s = "";
                  if ((i = s1.lastIndexOf(46)) < s1.length() - 1) {
                     s = s1.substring(i + 1, i + 1 + (s1.length() - i - 1));
                  }

                  if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, sprnwq.spr_u2023__u2539_/* $VF was: spr‣┹ */().spr_u253B__u252D_/* $VF was: spr┻┭ */(), true) == 0
                     || sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, sprnwq.spr_u2023__u2539_/* $VF was: spr‣┹ */().spr_u2540__u252C_/* $VF was: spr╀┬ */(), true) == 0) {
                     sprrbr sprrbr = new spraxq(s1);
                     sprjbr sprjbrxx;
                     if ((sprjbrxx = new sprdqq().spr_u2585__u00AE_/* $VF was: spr▅® */(sprrbr)) != null) {
                        sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, sprjbrxx);
                     }
                  } else if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, sprnwq.spr_u2023__u2539_/* $VF was: spr‣┹ */().spr_u2512__u252C_/* $VF was: spr┒┬ */(), true) == 0) {
                     sprjbr[] axxx;
                     int l = (axxx = sprybr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u251A__u2538_/* $VF was: spr┚┸ */().spr_u2593__u00AE_/* $VF was: spr▓® */(s1).spr_u25CF__u00AE_/* $VF was: spr●® */()).length;

                     int axxxx;
                     for (int k1 = axxxx = 0; k1 < l; k1 = axxxx) {
                        sprjbr axxxxx = axxx[axxxx];
                        axxxx++;
                        sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, axxxxx);
                     }
                  } else if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, sprnwq.spr_u215C__u2538_/* $VF was: spr⅜┸ */().spr_u2327__u252E_/* $VF was: spr⌧┮ */(), true) == 0
                     || sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, sprnwq.spr_u215C__u2538_/* $VF was: spr⅜┸ */().spr_u2446__u252D_/* $VF was: spr⑆┭ */(), true) == 0) {
                     sprrbr sprrbr = new spraxq(s1);
                     sprjbr sprjbr;
                     if ((sprjbr = new sprnuq().spr_u2585__u00AE_/* $VF was: spr▅® */(sprrbr)) != null) {
                        sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, sprjbr);
                     }
                  }
               } catch (Exception exception) {
                  System.out.println(new StringBuilder().insert(0, sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rb/p8#;l3w}f/q2qg")).append(s1).toString());
               }
            }

            sprjbr[] asprjbr2 = new sprjbr[0];
            boolean flag2 = true;
            return (com.spire.presentation.packages.sprjbr[])arraylist.toArray(asprjbr2);
         }

         asprjbr1 = new sprjbr[0];
      } catch (sprmmq sprmmq) {
         throw sprmmq;
      } catch (Exception exception1) {
         throw new sprmmq("Font parsing exception", exception1);
      }

      boolean flag = true;
      return asprjbr1;
   }
}
