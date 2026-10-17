package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class sprdyd extends OutputStream {
   public final sprnud spr_u201D_;

   private sprhoe spr_u00B6_;
   private sprpa spr_u201C_;
   private sprhoe spr_u2018_;
   private sprtzd spr_u2020_;
   private sprhoe spr_u2026_;
   private OutputStream spr_u203C_;
   private sprha spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u203C_.write(abyte, i, j);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u203C_.write(abyte);
   }

      public sprdyd(com.spire.presentation.packages.sprnud arg0, com.spire.presentation.packages.sprha arg1, com.spire.presentation.packages.sprpa arg2, com.spire.presentation.packages.sprtzd arg3, java.io.OutputStream arg4, com.spire.presentation.packages.sprhoe arg5, com.spire.presentation.packages.sprhoe arg6, com.spire.presentation.packages.sprhoe arg7) {
      this.spr_u201D_ = arg0;
      super();
      this.spr_u2031_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u2020_ = arg3;
      this.spr_u203C_ = arg4;
      this.spr_u00B6_ = arg5;
      this.spr_u2018_ = arg6;
      this.spr_u2026_ = arg7;
      return;
   }


   @Override
   public void close() throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u203C_;
      ((java.io.OutputStream)(recoveredValue0)).close();
      com.spire.presentation.packages.sprhoe recoveredValue1 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2026_;
      ((com.spire.presentation.packages.sprhoe)(recoveredValue1)).spr_u222C__uFEFF__u2014_();
      com.spire.presentation.packages.sprpa recoveredValue2 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201C_;
      if (recoveredValue2 == null) {
         java.util.HashMap recoveredValue4 = new java.util.HashMap();
         java.util.Map recoveredValue5 = java.util.Collections.unmodifiableMap((java.util.Map)(recoveredValue4));
         java.util.Map recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprhoe recoveredValue7 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
         com.spire.presentation.packages.sprlqe recoveredValue11 = new com.spire.presentation.packages.sprlqe((byte[])((((com.spire.presentation.packages.sprha)((((com.spire.presentation.packages.sprdyd)(this)).spr_u2031_))).spr_u2444_())));
         ((com.spire.presentation.packages.sprhoe)(recoveredValue7)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue11));
         com.spire.presentation.packages.sprnud recoveredValue12 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
         com.spire.presentation.packages.sprn recoveredValue13 = ((com.spire.presentation.packages.sprgzd)(recoveredValue12)).spr_u201D_;
         if (recoveredValue13 == null) {
            com.spire.presentation.packages.sprhoe recoveredValue14 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprhoe)(recoveredValue14)).spr_u222C__uFEFF__u2014_();
            com.spire.presentation.packages.sprhoe recoveredValue15 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprhoe)(recoveredValue15)).spr_u222C__uFEFF__u2014_();
            return;
         } else {
            com.spire.presentation.packages.sprhoe recoveredValue16 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            com.spire.presentation.packages.sprhse recoveredValue24 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)((((com.spire.presentation.packages.sprn)((((com.spire.presentation.packages.sprgzd)((((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_))).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue6))))).spr_u251F__u21C7_()))))));
            ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue24));
            com.spire.presentation.packages.sprhoe recoveredValue25 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            ((com.spire.presentation.packages.sprhoe)(recoveredValue25)).spr_u222C__uFEFF__u2014_();
            com.spire.presentation.packages.sprhoe recoveredValue26 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprhoe)(recoveredValue26)).spr_u222C__uFEFF__u2014_();
            return;
         }
      } else {
         com.spire.presentation.packages.sprnud recoveredValue27 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
         com.spire.presentation.packages.sprtzd recoveredValue28 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2020_;
         com.spire.presentation.packages.sprpa recoveredValue29 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201C_;
         com.spire.presentation.packages.sprije recoveredValue30 = ((com.spire.presentation.packages.sprpa)(recoveredValue29)).spr_u250C_();
         com.spire.presentation.packages.sprpa recoveredValue31 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201C_;
         byte[] recoveredValue32 = ((com.spire.presentation.packages.sprpa)(recoveredValue31)).spr_u2525_();
         java.util.Map recoveredValue33 = ((com.spire.presentation.packages.sprnud)(recoveredValue27)).spr_u2538__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue28), (com.spire.presentation.packages.sprije)(recoveredValue30), (byte[])(recoveredValue32));
         java.util.Map recoveredValue34 = java.util.Collections.unmodifiableMap((java.util.Map)(recoveredValue33));
         java.util.Map recoveredValue35 = recoveredValue34;
         com.spire.presentation.packages.sprnud recoveredValue36 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
         com.spire.presentation.packages.sprn recoveredValue37 = ((com.spire.presentation.packages.sprgzd)(recoveredValue36)).spr_u2031_;
         if (recoveredValue37 != null) {
            com.spire.presentation.packages.sprcwe recoveredValue43 = new com.spire.presentation.packages.sprcwe((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)((((com.spire.presentation.packages.sprn)((((com.spire.presentation.packages.sprgzd)((((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_))).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_())));
            com.spire.presentation.packages.sprcwe recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.sprha recoveredValue45 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2031_;
            java.io.OutputStream recoveredValue46 = ((com.spire.presentation.packages.sprha)(recoveredValue45)).spr_u233C_();
            java.lang.String recoveredValue47 = "DER";
            byte[] recoveredValue48 = ((com.spire.presentation.packages.sprere)(recoveredValue44)).spr_u2339__u201C_((java.lang.String)(recoveredValue47));
            ((java.io.OutputStream)(recoveredValue46)).write((byte[])(recoveredValue48));
            ((java.io.OutputStream)(recoveredValue46)).close();
            com.spire.presentation.packages.sprhoe recoveredValue49 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            com.spire.presentation.packages.sprhse recoveredValue51 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(2), (com.spire.presentation.packages.spra)(recoveredValue44));
            ((com.spire.presentation.packages.sprhoe)(recoveredValue49)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue51));
            com.spire.presentation.packages.sprhoe recoveredValue52 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlqe recoveredValue56 = new com.spire.presentation.packages.sprlqe((byte[])((((com.spire.presentation.packages.sprha)((((com.spire.presentation.packages.sprdyd)(this)).spr_u2031_))).spr_u2444_())));
            ((com.spire.presentation.packages.sprhoe)(recoveredValue52)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue56));
            com.spire.presentation.packages.sprnud recoveredValue57 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
            com.spire.presentation.packages.sprn recoveredValue58 = ((com.spire.presentation.packages.sprgzd)(recoveredValue57)).spr_u201D_;
            if (recoveredValue58 == null) {
               com.spire.presentation.packages.sprhoe recoveredValue59 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue59)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprhoe recoveredValue60 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue60)).spr_u222C__uFEFF__u2014_();
               return;
            } else {
               com.spire.presentation.packages.sprhoe recoveredValue61 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               com.spire.presentation.packages.sprhse recoveredValue69 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)((((com.spire.presentation.packages.sprn)((((com.spire.presentation.packages.sprgzd)((((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_))).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_()))))));
               ((com.spire.presentation.packages.sprhoe)(recoveredValue61)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue69));
               com.spire.presentation.packages.sprhoe recoveredValue70 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue70)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprhoe recoveredValue71 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue71)).spr_u222C__uFEFF__u2014_();
               return;
            }
         } else {
            com.spire.presentation.packages.sprnud recoveredValue72 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
            com.spire.presentation.packages.sprrud recoveredValue74 = new com.spire.presentation.packages.sprrud();
            ((com.spire.presentation.packages.sprgzd)(recoveredValue72)).spr_u2031_ = recoveredValue74;
            com.spire.presentation.packages.sprcwe recoveredValue80 = new com.spire.presentation.packages.sprcwe((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)((((com.spire.presentation.packages.sprn)((((com.spire.presentation.packages.sprgzd)((((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_))).spr_u2031_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_())));
            com.spire.presentation.packages.sprcwe recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprha recoveredValue82 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2031_;
            java.io.OutputStream recoveredValue83 = ((com.spire.presentation.packages.sprha)(recoveredValue82)).spr_u233C_();
            java.lang.String recoveredValue84 = "DER";
            byte[] recoveredValue85 = ((com.spire.presentation.packages.sprere)(recoveredValue81)).spr_u2339__u201C_((java.lang.String)(recoveredValue84));
            ((java.io.OutputStream)(recoveredValue83)).write((byte[])(recoveredValue85));
            ((java.io.OutputStream)(recoveredValue83)).close();
            com.spire.presentation.packages.sprhoe recoveredValue86 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            com.spire.presentation.packages.sprhse recoveredValue88 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(2), (com.spire.presentation.packages.spra)(recoveredValue81));
            ((com.spire.presentation.packages.sprhoe)(recoveredValue86)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue88));
            com.spire.presentation.packages.sprhoe recoveredValue89 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlqe recoveredValue93 = new com.spire.presentation.packages.sprlqe((byte[])((((com.spire.presentation.packages.sprha)((((com.spire.presentation.packages.sprdyd)(this)).spr_u2031_))).spr_u2444_())));
            ((com.spire.presentation.packages.sprhoe)(recoveredValue89)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue93));
            com.spire.presentation.packages.sprnud recoveredValue94 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_;
            com.spire.presentation.packages.sprn recoveredValue95 = ((com.spire.presentation.packages.sprgzd)(recoveredValue94)).spr_u201D_;
            if (recoveredValue95 == null) {
               com.spire.presentation.packages.sprhoe recoveredValue96 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue96)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprhoe recoveredValue97 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue97)).spr_u222C__uFEFF__u2014_();
               return;
            } else {
               com.spire.presentation.packages.sprhoe recoveredValue98 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               com.spire.presentation.packages.sprhse recoveredValue106 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(3), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)((((com.spire.presentation.packages.sprn)((((com.spire.presentation.packages.sprgzd)((((com.spire.presentation.packages.sprdyd)(this)).spr_u201D_))).spr_u201D_))).spr_u2242_((java.util.Map)(recoveredValue35))))).spr_u251F__u21C7_()))))));
               ((com.spire.presentation.packages.sprhoe)(recoveredValue98)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue106));
               com.spire.presentation.packages.sprhoe recoveredValue107 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue107)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprhoe recoveredValue108 = ((com.spire.presentation.packages.sprdyd)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue108)).spr_u222C__uFEFF__u2014_();
               return;
            }
         }
      }
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u203C_.write(i);
   }
}
