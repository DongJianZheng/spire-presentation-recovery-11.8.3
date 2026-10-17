package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprxlm extends sprqqe {
   private sprgpm spr_u203C_;
   private sprigm spr_u201D_;
   private sprszm spr_u2031_;

   public sprgpm spr_u2543__u21C6_/* $VF was: spr╃⇆ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u201D_));
      }

      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u203C_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprxlm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprxlm recoveredValue0 = (com.spire.presentation.packages.sprxlm)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprxlm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprxlm);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprxlm recoveredValue2 = (com.spire.presentation.packages.sprxlm)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprxlm)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprszm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprxlm recoveredValue6 = new com.spire.presentation.packages.sprxlm((com.spire.presentation.packages.sprszm)(((com.spire.presentation.packages.sprszm)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxlm)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepy.spr_u2156__u201C_((java.lang.String)(("O8J1A5JtI6L1E \u0006=HtA1R\u001dH'R5H7Cn\u0006"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public spriqm[] spr_u2503__u21C7_/* $VF was: spr┃⇇ */() {
      spriqm[] aspriqm1 = new spriqm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      spriqm[] aspriqm = aspriqm1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         aspriqm[j] = spriqm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return aspriqm;
   }

   public sprigm spr_u2446__u21C7_/* $VF was: spr⑆⇇ */() {
      return this.spr_u201D_;
   }


   public sprxlm(com.spire.presentation.packages.sprigm arg0, com.spire.presentation.packages.sprgpm arg1, com.spire.presentation.packages.spriqm[] arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg2));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprxlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 <= 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepy.spr_u2156__u201C_((java.lang.String)(("d5BtU1W!C:E1\u0006'O.Cn\u0006"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprco recoveredValue14 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue13));
      com.spire.presentation.packages.sprco recoveredValue15 = recoveredValue14;
      boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14) instanceof com.spire.presentation.packages.sprnvm);
      if ((recoveredValue16 ? 1 : 0) == 0) {
         boolean recoveredValue17 = ((java.lang.Object)(recoveredValue15) instanceof com.spire.presentation.packages.sprnvm);
         if ((recoveredValue17 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprszm recoveredValue18 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            this.spr_u2031_ = recoveredValue18;
            boolean recoveredValue19 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
            if (!((recoveredValue19 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
               throw recoveredValue30;
            }
            return;
         } else {
            com.spire.presentation.packages.sprnvm recoveredValue31 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15));
            int recoveredValue32 = ((com.spire.presentation.packages.sprnvm)(recoveredValue31)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue32) {
               case 1: {
               com.spire.presentation.packages.sprxlm recoveredValue33 = (com.spire.presentation.packages.sprxlm)(this);
               looprecoveredValue34: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprxlm recoveredValue35 = (com.spire.presentation.packages.sprxlm)(recoveredValue33);
                     recoveredValue33 = recoveredValue35;
                     continue looprecoveredValue34;
                  } else {
                     com.spire.presentation.packages.sprnvm recoveredValue36 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15));
                     com.spire.presentation.packages.sprgpm recoveredValue37 = com.spire.presentation.packages.sprgpm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue36), (boolean)(((1 & 1) != 0)));
                     ((com.spire.presentation.packages.sprxlm)(recoveredValue33)).spr_u203C_ = recoveredValue37;
                     java.lang.Object recoveredValue38 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                     com.spire.presentation.packages.sprco recoveredValue39 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue38));
                     com.spire.presentation.packages.sprco recoveredValue40 = recoveredValue39;
                     com.spire.presentation.packages.sprszm recoveredValue41 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue40));
                     this.spr_u2031_ = recoveredValue41;
                     boolean recoveredValue42 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                     if (!((recoveredValue42 ? 1 : 0) == 0)) {
                        java.lang.IllegalArgumentException recoveredValue53 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                        throw recoveredValue53;
                     }
                     return;
                  }
               }
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue64 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepy.spr_u2156__u201C_((java.lang.String)(("\u0016G0\u0006 G3\u0006:S9D1Tn\u0006"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15))))).spr_u2502__uFEFF__u2014_())))))).toString())));
               throw recoveredValue64;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprnvm recoveredValue65 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15));
         int recoveredValue66 = ((com.spire.presentation.packages.sprnvm)(recoveredValue65)).spr_u2502__uFEFF__u2014_();
         switch (recoveredValue66) {
            case 0: {
            com.spire.presentation.packages.sprxlm recoveredValue67 = (com.spire.presentation.packages.sprxlm)(this);
            looprecoveredValue68: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprxlm recoveredValue69 = (com.spire.presentation.packages.sprxlm)(recoveredValue67);
                  recoveredValue67 = recoveredValue69;
                  continue looprecoveredValue68;
               } else {
                  com.spire.presentation.packages.sprnvm recoveredValue70 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15));
                  com.spire.presentation.packages.sprigm recoveredValue71 = com.spire.presentation.packages.sprigm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue70), (boolean)(((1 & 1) != 0)));
                  ((com.spire.presentation.packages.sprxlm)(recoveredValue67)).spr_u201D_ = recoveredValue71;
                  java.lang.Object recoveredValue72 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                  com.spire.presentation.packages.sprco recoveredValue73 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue72));
                  com.spire.presentation.packages.sprco recoveredValue74 = recoveredValue73;
                  boolean recoveredValue75 = ((java.lang.Object)(recoveredValue74) instanceof com.spire.presentation.packages.sprnvm);
                  if ((recoveredValue75 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprszm recoveredValue76 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue74));
                     this.spr_u2031_ = recoveredValue76;
                     boolean recoveredValue77 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                     if (!((recoveredValue77 ? 1 : 0) == 0)) {
                        java.lang.IllegalArgumentException recoveredValue88 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                        throw recoveredValue88;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprnvm recoveredValue89 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue74));
                     int recoveredValue90 = ((com.spire.presentation.packages.sprnvm)(recoveredValue89)).spr_u2502__uFEFF__u2014_();
                     switch (recoveredValue90) {
                        case 1: {
                        com.spire.presentation.packages.sprxlm recoveredValue91 = (com.spire.presentation.packages.sprxlm)(this);
                        looprecoveredValue92: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprxlm recoveredValue93 = (com.spire.presentation.packages.sprxlm)(recoveredValue91);
                              recoveredValue91 = recoveredValue93;
                              continue looprecoveredValue92;
                           } else {
                              com.spire.presentation.packages.sprnvm recoveredValue94 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue74));
                              com.spire.presentation.packages.sprgpm recoveredValue95 = com.spire.presentation.packages.sprgpm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue94), (boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprxlm)(recoveredValue91)).spr_u203C_ = recoveredValue95;
                              java.lang.Object recoveredValue96 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                              com.spire.presentation.packages.sprco recoveredValue97 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue96));
                              com.spire.presentation.packages.sprco recoveredValue98 = recoveredValue97;
                              com.spire.presentation.packages.sprszm recoveredValue99 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue98));
                              this.spr_u2031_ = recoveredValue99;
                              boolean recoveredValue100 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                              if (!((recoveredValue100 ? 1 : 0) == 0)) {
                                 java.lang.IllegalArgumentException recoveredValue111 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                                 throw recoveredValue111;
                              }
                              return;
                           }
                        }
                        }
                        default: {
                        java.lang.IllegalArgumentException recoveredValue122 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepy.spr_u2156__u201C_((java.lang.String)(("\u0016G0\u0006 G3\u0006:S9D1Tn\u0006"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue74))))).spr_u2502__uFEFF__u2014_())))))).toString())));
                        throw recoveredValue122;
                        }
                     }
                  }
               }
            }
            }
            case 1: {
            com.spire.presentation.packages.sprnvm recoveredValue123 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprgpm recoveredValue124 = com.spire.presentation.packages.sprgpm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue123), (boolean)(((1 & 1) != 0)));
            this.spr_u203C_ = recoveredValue124;
            java.lang.Object recoveredValue125 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
            com.spire.presentation.packages.sprco recoveredValue126 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue125));
            com.spire.presentation.packages.sprco recoveredValue127 = recoveredValue126;
            boolean recoveredValue128 = ((java.lang.Object)(recoveredValue127) instanceof com.spire.presentation.packages.sprnvm);
            if ((recoveredValue128 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprszm recoveredValue129 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue127));
               this.spr_u2031_ = recoveredValue129;
               boolean recoveredValue130 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
               if (!((recoveredValue130 ? 1 : 0) == 0)) {
                  java.lang.IllegalArgumentException recoveredValue141 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                  throw recoveredValue141;
               }
               return;
            } else {
               com.spire.presentation.packages.sprnvm recoveredValue142 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue127));
               int recoveredValue143 = ((com.spire.presentation.packages.sprnvm)(recoveredValue142)).spr_u2502__uFEFF__u2014_();
               switch (recoveredValue143) {
                  case 1: {
                  com.spire.presentation.packages.sprxlm recoveredValue144 = (com.spire.presentation.packages.sprxlm)(this);
                  looprecoveredValue145: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprxlm recoveredValue146 = (com.spire.presentation.packages.sprxlm)(recoveredValue144);
                        recoveredValue144 = recoveredValue146;
                        continue looprecoveredValue145;
                     } else {
                        com.spire.presentation.packages.sprnvm recoveredValue147 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue127));
                        com.spire.presentation.packages.sprgpm recoveredValue148 = com.spire.presentation.packages.sprgpm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue147), (boolean)(((1 & 1) != 0)));
                        ((com.spire.presentation.packages.sprxlm)(recoveredValue144)).spr_u203C_ = recoveredValue148;
                        java.lang.Object recoveredValue149 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                        com.spire.presentation.packages.sprco recoveredValue150 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue149));
                        com.spire.presentation.packages.sprco recoveredValue151 = recoveredValue150;
                        com.spire.presentation.packages.sprszm recoveredValue152 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue151));
                        this.spr_u2031_ = recoveredValue152;
                        boolean recoveredValue153 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                        if (!((recoveredValue153 ? 1 : 0) == 0)) {
                           java.lang.IllegalArgumentException recoveredValue164 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVK]\tX\u000eQ\u001f\u0012\u000e\\\b]\u001e\\\u001fW\u0019W\u000f\bK"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                           throw recoveredValue164;
                        }
                        return;
                     }
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue175 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepy.spr_u2156__u201C_((java.lang.String)(("\u0016G0\u0006 G3\u0006:S9D1Tn\u0006"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue127))))).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue175;
                  }
               }
            }
            }
            default: {
            java.lang.IllegalArgumentException recoveredValue186 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhig.spr_u2156__u201C_((java.lang.String)(("p\nVKF\nUK\\\u001e_\tW\u0019\bK"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue15))))).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue186;
            }
         }
      }
   }
}
