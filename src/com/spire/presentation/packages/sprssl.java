package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Map;

public class sprssl extends OutputStream {
   public final sprnol spr_u2031_;

   private sprsf spr_u00B6_;
   private sprien spr_u201C_;
   private sprlem spr_u2018_;
   private sprjj spr_u2020_;
   private OutputStream spr_u2026_;
   private sprien spr_u203C_;
   private sprien spr_u201D_;

   @Override
   public void write(int i) throws IOException {
      this.spr_u2026_.write(i);
   }

      public sprssl(com.spire.presentation.packages.sprnol arg0, com.spire.presentation.packages.sprsf arg1, com.spire.presentation.packages.sprjj arg2, com.spire.presentation.packages.sprlem arg3, java.io.OutputStream arg4, com.spire.presentation.packages.sprien arg5, com.spire.presentation.packages.sprien arg6, com.spire.presentation.packages.sprien arg7) {
      this.spr_u2031_ = arg0;
      super();
      this.spr_u00B6_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u2018_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u203C_ = arg5;
      this.spr_u201C_ = arg6;
      this.spr_u201D_ = arg7;
      return;
   }


   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2026_.write(abyte);
   }

   @Override
   public void close() throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2026_;
      ((java.io.OutputStream)(recoveredValue0)).close();
      com.spire.presentation.packages.sprien recoveredValue1 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprien)(recoveredValue1)).spr_u222C__uFEFF__u2014_();
      com.spire.presentation.packages.sprjj recoveredValue2 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2020_;
      if (recoveredValue2 == null) {
         java.util.Map recoveredValue3 = java.util.Collections.EMPTY_MAP;
         java.util.Map recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprien recoveredValue5 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
         com.spire.presentation.packages.sprfvg recoveredValue9 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)((((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_))).spr_u2444_())));
         ((com.spire.presentation.packages.sprien)(recoveredValue5)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue9));
         com.spire.presentation.packages.sprnol recoveredValue10 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprak recoveredValue11 = ((com.spire.presentation.packages.sprgpl)(recoveredValue10)).spr_u2031_;
         if (recoveredValue11 == null) {
            com.spire.presentation.packages.sprien recoveredValue12 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
            com.spire.presentation.packages.sprien recoveredValue13 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprien)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
            return;
         } else {
            com.spire.presentation.packages.sprien recoveredValue14 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            com.spire.presentation.packages.sprycn recoveredValue22 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)((((com.spire.presentation.packages.sprssl)(this)).spr_u2031_))).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue4))))).spr_u251F__u21C7_()))))));
            ((com.spire.presentation.packages.sprien)(recoveredValue14)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue22));
            com.spire.presentation.packages.sprien recoveredValue23 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprien)(recoveredValue23)).spr_u222C__uFEFF__u2014_();
            com.spire.presentation.packages.sprien recoveredValue24 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprien)(recoveredValue24)).spr_u222C__uFEFF__u2014_();
            return;
         }
      } else {
         com.spire.presentation.packages.sprnol recoveredValue25 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprlem recoveredValue26 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2018_;
         com.spire.presentation.packages.sprjj recoveredValue27 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2020_;
         com.spire.presentation.packages.sprddm recoveredValue28 = ((com.spire.presentation.packages.sprjj)(recoveredValue27)).spr_u250C_();
         com.spire.presentation.packages.sprsf recoveredValue29 = ((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprddm recoveredValue30 = ((com.spire.presentation.packages.sprsf)(recoveredValue29)).spr_u250C_();
         com.spire.presentation.packages.sprjj recoveredValue31 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2020_;
         byte[] recoveredValue32 = ((com.spire.presentation.packages.sprjj)(recoveredValue31)).spr_u2525_();
         java.util.Map recoveredValue33 = ((com.spire.presentation.packages.sprnol)(recoveredValue25)).spr_u25A7__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue26), (com.spire.presentation.packages.sprddm)(recoveredValue28), (com.spire.presentation.packages.sprddm)(recoveredValue30), (byte[])(recoveredValue32));
         java.util.Map recoveredValue34 = java.util.Collections.unmodifiableMap((java.util.Map)(recoveredValue33));
         java.util.Map recoveredValue35 = recoveredValue34;
         com.spire.presentation.packages.sprnol recoveredValue36 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprak recoveredValue37 = ((com.spire.presentation.packages.sprgpl)(recoveredValue36)).spr_u201D_;
         if (recoveredValue37 != null) {
            com.spire.presentation.packages.sprocn recoveredValue43 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)((((com.spire.presentation.packages.sprssl)(this)).spr_u2031_))).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_())));
            com.spire.presentation.packages.sprocn recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.sprsf recoveredValue45 = ((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_;
            java.io.OutputStream recoveredValue46 = ((com.spire.presentation.packages.sprsf)(recoveredValue45)).spr_u233C_();
            java.lang.String recoveredValue47 = "DER";
            byte[] recoveredValue48 = ((com.spire.presentation.packages.spridn)(recoveredValue44)).spr_u2339__u201C_((java.lang.String)(recoveredValue47));
            ((java.io.OutputStream)(recoveredValue46)).write((byte[])(recoveredValue48));
            ((java.io.OutputStream)(recoveredValue46)).close();
            com.spire.presentation.packages.sprien recoveredValue49 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            com.spire.presentation.packages.sprycn recoveredValue51 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(2), (com.spire.presentation.packages.sprco)(recoveredValue44));
            ((com.spire.presentation.packages.sprien)(recoveredValue49)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue51));
            com.spire.presentation.packages.sprien recoveredValue52 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            com.spire.presentation.packages.sprfvg recoveredValue56 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)((((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_))).spr_u2444_())));
            ((com.spire.presentation.packages.sprien)(recoveredValue52)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue56));
            com.spire.presentation.packages.sprnol recoveredValue57 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
            com.spire.presentation.packages.sprak recoveredValue58 = ((com.spire.presentation.packages.sprgpl)(recoveredValue57)).spr_u2031_;
            if (recoveredValue58 == null) {
               com.spire.presentation.packages.sprien recoveredValue59 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue59)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprien recoveredValue60 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue60)).spr_u222C__uFEFF__u2014_();
               return;
            } else {
               com.spire.presentation.packages.sprien recoveredValue61 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               com.spire.presentation.packages.sprycn recoveredValue69 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)((((com.spire.presentation.packages.sprssl)(this)).spr_u2031_))).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_()))))));
               ((com.spire.presentation.packages.sprien)(recoveredValue61)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue69));
               com.spire.presentation.packages.sprien recoveredValue70 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue70)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprien recoveredValue71 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue71)).spr_u222C__uFEFF__u2014_();
               return;
            }
         } else {
            com.spire.presentation.packages.sprnol recoveredValue72 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
            com.spire.presentation.packages.spravl recoveredValue74 = new com.spire.presentation.packages.spravl();
            ((com.spire.presentation.packages.sprgpl)(recoveredValue72)).spr_u201D_ = recoveredValue74;
            com.spire.presentation.packages.sprocn recoveredValue80 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)((((com.spire.presentation.packages.sprssl)(this)).spr_u2031_))).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_())));
            com.spire.presentation.packages.sprocn recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprsf recoveredValue82 = ((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_;
            java.io.OutputStream recoveredValue83 = ((com.spire.presentation.packages.sprsf)(recoveredValue82)).spr_u233C_();
            java.lang.String recoveredValue84 = "DER";
            byte[] recoveredValue85 = ((com.spire.presentation.packages.spridn)(recoveredValue81)).spr_u2339__u201C_((java.lang.String)(recoveredValue84));
            ((java.io.OutputStream)(recoveredValue83)).write((byte[])(recoveredValue85));
            ((java.io.OutputStream)(recoveredValue83)).close();
            com.spire.presentation.packages.sprien recoveredValue86 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            com.spire.presentation.packages.sprycn recoveredValue88 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(2), (com.spire.presentation.packages.sprco)(recoveredValue81));
            ((com.spire.presentation.packages.sprien)(recoveredValue86)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue88));
            com.spire.presentation.packages.sprien recoveredValue89 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
            com.spire.presentation.packages.sprfvg recoveredValue93 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprsf)((((com.spire.presentation.packages.sprssl)(this)).spr_u00B6_))).spr_u2444_())));
            ((com.spire.presentation.packages.sprien)(recoveredValue89)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue93));
            com.spire.presentation.packages.sprnol recoveredValue94 = ((com.spire.presentation.packages.sprssl)(this)).spr_u2031_;
            com.spire.presentation.packages.sprak recoveredValue95 = ((com.spire.presentation.packages.sprgpl)(recoveredValue94)).spr_u2031_;
            if (recoveredValue95 == null) {
               com.spire.presentation.packages.sprien recoveredValue96 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue96)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprien recoveredValue97 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue97)).spr_u222C__uFEFF__u2014_();
               return;
            } else {
               com.spire.presentation.packages.sprien recoveredValue98 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               com.spire.presentation.packages.sprycn recoveredValue106 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)((((com.spire.presentation.packages.sprak)((((com.spire.presentation.packages.sprgpl)((((com.spire.presentation.packages.sprssl)(this)).spr_u2031_))).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_()))))));
               ((com.spire.presentation.packages.sprien)(recoveredValue98)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue106));
               com.spire.presentation.packages.sprien recoveredValue107 = ((com.spire.presentation.packages.sprssl)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue107)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprien recoveredValue108 = ((com.spire.presentation.packages.sprssl)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprien)(recoveredValue108)).spr_u222C__uFEFF__u2014_();
               return;
            }
         }
      }
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2026_.write(abyte, i, j);
   }
}
