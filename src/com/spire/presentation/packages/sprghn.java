package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbpn;
import com.spire.presentation.packages.sprcff;
import com.spire.presentation.packages.sprdsp;
import com.spire.presentation.packages.sprdvo;
import com.spire.presentation.packages.sprebp;
import com.spire.presentation.packages.spriso;
import com.spire.presentation.packages.sprlfo;
import com.spire.presentation.packages.sproin;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvqo;
@sprtea
public class sprghn extends sprbpn {
   private sprvqo spr_u2031_;

   public sprghn(sprvqo sprvqo) {
      super(false);
      this.spr_u2031_ = sprvqo;
   }

   @Override
   public void spr_u2328__u250C_/* $VF was: spr⌨┌ */(sproin sproin) {
      spriso[] aspriso = sprdvo.spr_u2030__u251D_/* $VF was: spr‰┝ */(this.spr_u2031_.spr_u232B__u2510_/* $VF was: spr⌫┐ */());
      boolean flag = this.spr_u2031_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u222B__u2510_/* $VF was: spr∫┐ */() && this.spr_u2031_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u25A5__u2524_/* $VF was: spr▥┤ */();
      byte b0 = 100;
      int i = 0;
      int j = aspriso.length;
      int k1 = i;

      while (k1 < j) {
         int k = b0 > j - i ? j - i : b0;
         sproin.spr_u222B__u250A_/* $VF was: spr∫┊ */(
            sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("IGOWIFO"),
            sprebp.spr_u2579__u2521_/* $VF was: spr╹┡ */(k),
            flag ? sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("p0u<|6{1q=s'") : sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0012U\u001e\\\u0015T\u0014Z\u0016@")
         );

         int l;
         for (int j1 = l = 0; j1 < k; j1 = ++l) {
            spriso spriso = aspriso[i + l];
            if (flag) {
               int i1 = this.spr_u06E9__u250C_/* $VF was: spr۩┌ */(spriso.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(), this.spr_u2031_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2013__u251D_/* $VF was: spr–┝ */());
               sproin.spr_u222B__u250A_/* $VF was: spr∫┊ */(
                  sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("..\"(,.#("), this.spr_u2540__u250C_/* $VF was: spr╀┌ */(spriso.spr_u2030__u00A9_/* $VF was: spr‰© */()), Integer.toString(i1)
               );
            } else {
               String s = sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("KIGOIIFO");
               String s1 = this.spr_u2540__u250C_/* $VF was: spr╀┌ */(spriso.spr_u2030__u00A9_/* $VF was: spr‰© */());
               String s2 = sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("=.\"(");
               Object[] aobject = new Object[1];
               boolean flag1 = true;
               aobject[0] = sprdvo.spr_u2518__u251D_/* $VF was: spr┘┝ */(spriso.spr_u2030__u00A9_/* $VF was: spr‰© */());
               sproin.spr_u222B__u250A_/* $VF was: spr∫┊ */(s, s1, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject));
            }
         }

         sproin.spr_u2538__u250A_/* $VF was: spr┸┊ */(
            "{0}", flag ? sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0013Q\u001eV\u0014Z\u0016@") : sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0|1p3q=s'")
         );
         k1 = i += k;
      }
   }

   private /* synthetic */ String spr_u2540__u250C_(int arg0) {
        return sprghn.spr_u252D__u250B_((int)arg0);
    }

   private int spr_u06E9__u250C_(int arg0, com.spire.presentation.packages.sprdsp arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprdsp)(arg1)).spr_u252B__u2529_((int)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprdsp)(arg1)).spr_u2534_((int)(arg0));
         java.lang.Integer recoveredValue2 = (java.lang.Integer)(recoveredValue1);
         int recoveredValue3 = ((java.lang.Integer)(recoveredValue2)).intValue();
         return (int)(recoveredValue3);
      } else {
         return (int)(0);
      }
   }
}
