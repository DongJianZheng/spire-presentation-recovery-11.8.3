package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

public class spryvl extends sprgpl {
   public com.spire.presentation.packages.sprvtl spr_u2582__u2476_(com.spire.presentation.packages.sprsv arg0, com.spire.presentation.packages.sprsf arg1, com.spire.presentation.packages.sprjj arg2) throws com.spire.presentation.packages.sprlyl {
      com.spire.presentation.packages.sprrvm recoveredValue1 = new com.spire.presentation.packages.sprrvm();
      com.spire.presentation.packages.sprrvm recoveredValue2 = recoveredValue1;
      java.util.List recoveredValue3 = ((com.spire.presentation.packages.spruol)(this)).spr_u2022_;
      java.util.Iterator recoveredValue4 = ((java.util.List)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            if (arg2 == null) {
               com.spire.presentation.packages.sprfwm recoveredValue37;
               com.spire.presentation.packages.sprfvg recoveredValue38;
               java.io.ByteArrayOutputStream recoveredValue39;
               com.spire.presentation.packages.sprmve recoveredValue40;
               tryExitrecoveredValue9: {
         try {
                  java.io.ByteArrayOutputStream recoveredValue11 = new java.io.ByteArrayOutputStream();
                  java.io.ByteArrayOutputStream recoveredValue12 = recoveredValue11;
                  com.spire.presentation.packages.sprmve recoveredValue15 = new com.spire.presentation.packages.sprmve((java.io.OutputStream)(recoveredValue12), (java.io.OutputStream)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u233C_())));
                  com.spire.presentation.packages.sprmve recoveredValue16 = recoveredValue15;
                  ((com.spire.presentation.packages.sprsv)(arg0)).spr_u21AE__uFEFF__u2014_((java.io.OutputStream)(recoveredValue16));
                  ((java.io.OutputStream)(recoveredValue16)).close();
                  com.spire.presentation.packages.sprfwm recoveredValue19 = new com.spire.presentation.packages.sprfwm((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue12)).toByteArray())));
                  com.spire.presentation.packages.sprfwm recoveredValue20 = recoveredValue19;
                  com.spire.presentation.packages.sprfvg recoveredValue23 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)(arg1)).spr_u2444_())));
                  com.spire.presentation.packages.sprfvg recoveredValue24 = recoveredValue23;
                  recoveredValue37 = (com.spire.presentation.packages.sprfwm)(recoveredValue20);
         recoveredValue38 = (com.spire.presentation.packages.sprfvg)(recoveredValue24);
         recoveredValue39 = (java.io.ByteArrayOutputStream)(recoveredValue12);
         recoveredValue40 = (com.spire.presentation.packages.sprmve)(recoveredValue16);
                  break tryExitrecoveredValue9;
               } catch (java.io.IOException recoveredValue26) {
                  com.spire.presentation.packages.sprlyl recoveredValue36 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprapm.spr_u2156__u201C_((java.lang.String)(("\u0003[\u0017W\u001aPVA\u0019\u0015\u0006P\u0004S\u0019G\u001b\u0015;t5\u0015\u0015T\u001aV\u0003Y\u0017A\u001fZ\u0018\u000fV"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue26)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue26));
                  throw recoveredValue36;
               }
               }
               com.spire.presentation.packages.sprak recoveredValue41 = ((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_;
               if (recoveredValue41 == null) {
                  java.lang.Object recoveredValue42 = null;
                  com.spire.presentation.packages.sprlvm recoveredValue45 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue37));
                  com.spire.presentation.packages.sprlvm recoveredValue46 = recoveredValue45;
                  com.spire.presentation.packages.sprfpm recoveredValue52 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)(null), (com.spire.presentation.packages.sprlvm)(recoveredValue46), (com.spire.presentation.packages.spridn)(null), (com.spire.presentation.packages.sproug)(recoveredValue38), (com.spire.presentation.packages.spridn)((com.spire.presentation.packages.spridn)(recoveredValue42)));
                  com.spire.presentation.packages.sprfpm recoveredValue53 = recoveredValue52;
                  com.spire.presentation.packages.sprlvm recoveredValue56 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue53));
                  com.spire.presentation.packages.sprlvm recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sprvtl recoveredValue61 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue57), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                  return (com.spire.presentation.packages.sprvtl)(recoveredValue61);
               } else {
                  com.spire.presentation.packages.sprufn recoveredValue67 = new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_))).spr_u2242_((java.util.Map)((java.util.Collections.EMPTY_MAP)))))).spr_u251F__u21C7_())));
                  com.spire.presentation.packages.sprufn recoveredValue68 = recoveredValue67;
                  com.spire.presentation.packages.sprlvm recoveredValue71 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue37));
                  com.spire.presentation.packages.sprlvm recoveredValue72 = recoveredValue71;
                  com.spire.presentation.packages.sprfpm recoveredValue78 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)(null), (com.spire.presentation.packages.sprlvm)(recoveredValue72), (com.spire.presentation.packages.spridn)(null), (com.spire.presentation.packages.sproug)(recoveredValue38), (com.spire.presentation.packages.spridn)(recoveredValue68));
                  com.spire.presentation.packages.sprfpm recoveredValue79 = recoveredValue78;
                  com.spire.presentation.packages.sprlvm recoveredValue82 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue79));
                  com.spire.presentation.packages.sprlvm recoveredValue83 = recoveredValue82;
                  com.spire.presentation.packages.sprvtl recoveredValue87 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue83), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                  return (com.spire.presentation.packages.sprvtl)(recoveredValue87);
               }
            } else {
               com.spire.presentation.packages.sprfwm recoveredValue112;
               java.io.ByteArrayOutputStream recoveredValue113;
               com.spire.presentation.packages.sprmve recoveredValue114;
               tryExitrecoveredValue88: {
         try {
                  java.io.ByteArrayOutputStream recoveredValue90 = new java.io.ByteArrayOutputStream();
                  java.io.ByteArrayOutputStream recoveredValue91 = recoveredValue90;
                  com.spire.presentation.packages.sprmve recoveredValue94 = new com.spire.presentation.packages.sprmve((java.io.OutputStream)((((com.spire.presentation.packages.sprjj)(arg2)).spr_u233C_())), (java.io.OutputStream)(recoveredValue91));
                  com.spire.presentation.packages.sprmve recoveredValue95 = recoveredValue94;
                  ((com.spire.presentation.packages.sprsv)(arg0)).spr_u21AE__uFEFF__u2014_((java.io.OutputStream)(recoveredValue95));
                  ((java.io.OutputStream)(recoveredValue95)).close();
                  com.spire.presentation.packages.sprfwm recoveredValue98 = new com.spire.presentation.packages.sprfwm((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue91)).toByteArray())));
                  com.spire.presentation.packages.sprfwm recoveredValue99 = recoveredValue98;
                  recoveredValue112 = (com.spire.presentation.packages.sprfwm)(recoveredValue99);
         recoveredValue113 = (java.io.ByteArrayOutputStream)(recoveredValue91);
         recoveredValue114 = (com.spire.presentation.packages.sprmve)(recoveredValue95);
                  break tryExitrecoveredValue88;
               } catch (java.io.IOException recoveredValue101) {
                  com.spire.presentation.packages.sprlyl recoveredValue111 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprapm.spr_u2156__u201C_((java.lang.String)(("@\u0018T\u0014Y\u0013\u0015\u0002ZVE\u0013G\u0010Z\u0004XVQ\u001fR\u0013F\u0002\u0015\u0015T\u001aV\u0003Y\u0017A\u001fZ\u0018\u000fV"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue101)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue101));
                  throw recoveredValue111;
               }
               }
               com.spire.presentation.packages.sprlem recoveredValue115 = ((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_();
               com.spire.presentation.packages.sprddm recoveredValue116 = ((com.spire.presentation.packages.sprjj)(arg2)).spr_u250C_();
               com.spire.presentation.packages.sprddm recoveredValue117 = ((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_();
               byte[] recoveredValue118 = ((com.spire.presentation.packages.sprjj)(arg2)).spr_u2525_();
               java.util.Map recoveredValue119 = ((com.spire.presentation.packages.spryvl)(this)).spr_u25A7__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue115), (com.spire.presentation.packages.sprddm)(recoveredValue116), (com.spire.presentation.packages.sprddm)(recoveredValue117), (byte[])(recoveredValue118));
               java.util.Map recoveredValue120 = java.util.Collections.unmodifiableMap((java.util.Map)(recoveredValue119));
               java.util.Map recoveredValue121 = recoveredValue120;
               com.spire.presentation.packages.sprak recoveredValue122 = ((com.spire.presentation.packages.sprgpl)(this)).spr_u201D_;
               if (recoveredValue122 != null) {
                  com.spire.presentation.packages.sprocn recoveredValue127 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)(this)).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue121))))).spr_u251F__u21C7_())));
                  com.spire.presentation.packages.sprocn recoveredValue128 = recoveredValue127;
                  com.spire.presentation.packages.sprfvg recoveredValue150;
                  java.io.OutputStream recoveredValue151;
                  tryExitrecoveredValue129: {
            try {
                     java.io.OutputStream recoveredValue130 = ((com.spire.presentation.packages.sprsf)(arg1)).spr_u233C_();
                     java.io.OutputStream recoveredValue131 = recoveredValue130;
                     java.lang.String recoveredValue132 = "DER";
                     byte[] recoveredValue133 = ((com.spire.presentation.packages.spridn)(recoveredValue128)).spr_u2339__u201C_((java.lang.String)(recoveredValue132));
                     ((java.io.OutputStream)(recoveredValue130)).write((byte[])(recoveredValue133));
                     ((java.io.OutputStream)(recoveredValue130)).close();
                     com.spire.presentation.packages.sprfvg recoveredValue136 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)(arg1)).spr_u2444_())));
                     com.spire.presentation.packages.sprfvg recoveredValue137 = recoveredValue136;
                     recoveredValue150 = (com.spire.presentation.packages.sprfvg)(recoveredValue137);
            recoveredValue151 = (java.io.OutputStream)(recoveredValue131);
                     break tryExitrecoveredValue129;
                  } catch (java.io.IOException recoveredValue139) {
                     com.spire.presentation.packages.sprlyl recoveredValue149 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprppba.spr_u2156__u201C_((java.lang.String)(("a.u\"x%44{`d%f&{2y`Y\u0001W`w!x#a,u4}/zz4"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue139)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue139));
                     throw recoveredValue149;
                  }
                  }
                  com.spire.presentation.packages.sprak recoveredValue152 = ((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_;
                  if (recoveredValue152 == null) {
                     java.lang.Object recoveredValue153 = null;
                     com.spire.presentation.packages.sprlvm recoveredValue156 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue112));
                     com.spire.presentation.packages.sprlvm recoveredValue157 = recoveredValue156;
                     com.spire.presentation.packages.sprfpm recoveredValue164 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprjj)(arg2)).spr_u250C_())), (com.spire.presentation.packages.sprlvm)(recoveredValue157), (com.spire.presentation.packages.spridn)(recoveredValue128), (com.spire.presentation.packages.sproug)(recoveredValue150), (com.spire.presentation.packages.spridn)((com.spire.presentation.packages.spridn)(recoveredValue153)));
                     com.spire.presentation.packages.sprfpm recoveredValue165 = recoveredValue164;
                     com.spire.presentation.packages.sprlvm recoveredValue168 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue165));
                     com.spire.presentation.packages.sprlvm recoveredValue169 = recoveredValue168;
                     com.spire.presentation.packages.sprvtl recoveredValue173 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue169), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                     return (com.spire.presentation.packages.sprvtl)(recoveredValue173);
                  } else {
                     com.spire.presentation.packages.sprufn recoveredValue178 = new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue121))))).spr_u251F__u21C7_())));
                     com.spire.presentation.packages.sprufn recoveredValue179 = recoveredValue178;
                     com.spire.presentation.packages.sprlvm recoveredValue182 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue112));
                     com.spire.presentation.packages.sprlvm recoveredValue183 = recoveredValue182;
                     com.spire.presentation.packages.sprfpm recoveredValue190 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprjj)(arg2)).spr_u250C_())), (com.spire.presentation.packages.sprlvm)(recoveredValue183), (com.spire.presentation.packages.spridn)(recoveredValue128), (com.spire.presentation.packages.sproug)(recoveredValue150), (com.spire.presentation.packages.spridn)(recoveredValue179));
                     com.spire.presentation.packages.sprfpm recoveredValue191 = recoveredValue190;
                     com.spire.presentation.packages.sprlvm recoveredValue194 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue191));
                     com.spire.presentation.packages.sprlvm recoveredValue195 = recoveredValue194;
                     com.spire.presentation.packages.sprvtl recoveredValue199 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue195), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                     return (com.spire.presentation.packages.sprvtl)(recoveredValue199);
                  }
               } else {
                  com.spire.presentation.packages.spravl recoveredValue201 = new com.spire.presentation.packages.spravl();
                  ((com.spire.presentation.packages.sprgpl)(this)).spr_u201D_ = recoveredValue201;
                  com.spire.presentation.packages.sprocn recoveredValue206 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)(this)).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue121))))).spr_u251F__u21C7_())));
                  com.spire.presentation.packages.sprocn recoveredValue207 = recoveredValue206;
                  com.spire.presentation.packages.sprfvg recoveredValue229;
                  java.io.OutputStream recoveredValue230;
                  tryExitrecoveredValue208: {
            try {
                     java.io.OutputStream recoveredValue209 = ((com.spire.presentation.packages.sprsf)(arg1)).spr_u233C_();
                     java.io.OutputStream recoveredValue210 = recoveredValue209;
                     java.lang.String recoveredValue211 = "DER";
                     byte[] recoveredValue212 = ((com.spire.presentation.packages.spridn)(recoveredValue207)).spr_u2339__u201C_((java.lang.String)(recoveredValue211));
                     ((java.io.OutputStream)(recoveredValue209)).write((byte[])(recoveredValue212));
                     ((java.io.OutputStream)(recoveredValue209)).close();
                     com.spire.presentation.packages.sprfvg recoveredValue215 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)(arg1)).spr_u2444_())));
                     com.spire.presentation.packages.sprfvg recoveredValue216 = recoveredValue215;
                     recoveredValue229 = (com.spire.presentation.packages.sprfvg)(recoveredValue216);
            recoveredValue230 = (java.io.OutputStream)(recoveredValue210);
                     break tryExitrecoveredValue208;
                  } catch (java.io.IOException recoveredValue218) {
                     com.spire.presentation.packages.sprlyl recoveredValue228 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprppba.spr_u2156__u201C_((java.lang.String)(("a.u\"x%44{`d%f&{2y`Y\u0001W`w!x#a,u4}/zz4"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue218)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue218));
                     throw recoveredValue228;
                  }
                  }
                  com.spire.presentation.packages.sprak recoveredValue231 = ((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_;
                  if (recoveredValue231 == null) {
                     java.lang.Object recoveredValue232 = null;
                     com.spire.presentation.packages.sprlvm recoveredValue235 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue112));
                     com.spire.presentation.packages.sprlvm recoveredValue236 = recoveredValue235;
                     com.spire.presentation.packages.sprfpm recoveredValue243 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprjj)(arg2)).spr_u250C_())), (com.spire.presentation.packages.sprlvm)(recoveredValue236), (com.spire.presentation.packages.spridn)(recoveredValue207), (com.spire.presentation.packages.sproug)(recoveredValue229), (com.spire.presentation.packages.spridn)((com.spire.presentation.packages.spridn)(recoveredValue232)));
                     com.spire.presentation.packages.sprfpm recoveredValue244 = recoveredValue243;
                     com.spire.presentation.packages.sprlvm recoveredValue247 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue244));
                     com.spire.presentation.packages.sprlvm recoveredValue248 = recoveredValue247;
                     com.spire.presentation.packages.sprvtl recoveredValue252 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue248), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                     return (com.spire.presentation.packages.sprvtl)(recoveredValue252);
                  } else {
                     com.spire.presentation.packages.sprufn recoveredValue257 = new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)(this)).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue121))))).spr_u251F__u21C7_())));
                     com.spire.presentation.packages.sprufn recoveredValue258 = recoveredValue257;
                     com.spire.presentation.packages.sprlvm recoveredValue261 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprco)(recoveredValue112));
                     com.spire.presentation.packages.sprlvm recoveredValue262 = recoveredValue261;
                     com.spire.presentation.packages.sprfpm recoveredValue269 = new com.spire.presentation.packages.sprfpm((com.spire.presentation.packages.sprpnm)((((com.spire.presentation.packages.spruol)(this)).spr_u2031_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue2)))), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprsf)(arg1)).spr_u250C_())), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprjj)(arg2)).spr_u250C_())), (com.spire.presentation.packages.sprlvm)(recoveredValue262), (com.spire.presentation.packages.spridn)(recoveredValue207), (com.spire.presentation.packages.sproug)(recoveredValue229), (com.spire.presentation.packages.spridn)(recoveredValue258));
                     com.spire.presentation.packages.sprfpm recoveredValue270 = recoveredValue269;
                     com.spire.presentation.packages.sprlvm recoveredValue273 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_u00AC_)), (com.spire.presentation.packages.sprco)(recoveredValue270));
                     com.spire.presentation.packages.sprlvm recoveredValue274 = recoveredValue273;
                     com.spire.presentation.packages.sprvtl recoveredValue278 = new com.spire.presentation.packages.sprvtl((com.spire.presentation.packages.sprlvm)(recoveredValue274), (com.spire.presentation.packages.sprlj)((new com.spire.presentation.packages.sprmsl((com.spire.presentation.packages.spryvl)(this), (com.spire.presentation.packages.sprjj)(arg2)))));
                     return (com.spire.presentation.packages.sprvtl)(recoveredValue278);
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue279 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprfz recoveredValue280 = (com.spire.presentation.packages.sprfz)((java.lang.Object)(recoveredValue279));
            com.spire.presentation.packages.sprfz recoveredValue281 = recoveredValue280;
            com.spire.presentation.packages.sprnfg recoveredValue282 = ((com.spire.presentation.packages.sprsf)(arg1)).spr_u2447_();
            com.spire.presentation.packages.sprbpm recoveredValue283 = ((com.spire.presentation.packages.sprfz)(recoveredValue281)).spr_u233A__u2013_((com.spire.presentation.packages.sprnfg)(recoveredValue282));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue2)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue283));
            java.util.Iterator recoveredValue284 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue284;
            continue looprecoveredValue7;
         }
      }
   }

   public sprvtl spr_u246B__u2500_/* $VF was: spr⑫─ */(sprsv sprsv, sprsf sprsf) throws sprlyl {
      return this.spr_u2582__u2476_/* $VF was: spr▂⑶ */(sprsv, sprsf, null);
   }
}
