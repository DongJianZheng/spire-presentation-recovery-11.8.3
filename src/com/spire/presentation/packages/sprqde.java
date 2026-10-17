package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprqde extends sprkra {
   private sprbne spr_u203C_;
   private sprmee spr_u201D_;
   private sprnee spr_u2031_;

   public static com.spire.presentation.packages.sprqde spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprqde recoveredValue0 = (com.spire.presentation.packages.sprqde)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprqde)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprqde);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprqde recoveredValue2 = (com.spire.presentation.packages.sprqde)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprqde)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprqde recoveredValue6 = new com.spire.presentation.packages.sprqde((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqde)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("&T#](Y#\u0018 Z%],LoQ!\u0018(];q!K;Y![*\u0002o"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public sprmee spr_u2446__u21C7_/* $VF was: spr⑆⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2031_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      return new sprpse(sprlre);
   }

   public sprnee spr_u2543__u21C6_/* $VF was: spr╃⇆ */() {
      return this.spr_u2031_;
   }

   

   public sprehe[] spr_u2503__u21C7_/* $VF was: spr┃⇇ */() {
      sprehe[] asprehe1 = new sprehe[this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprehe[] asprehe = asprehe1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u203C_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprehe[j] = sprehe.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprehe;
   }


   public sprqde(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprnee arg1, com.spire.presentation.packages.sprehe[] arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg2));
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   private sprqde(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 <= 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfap.spr_u2156__u201C_((java.lang.String)(("vRP\u0013GVEFQ]WV\u0014@]IQ\t\u0014"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.spra recoveredValue14 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue13));
      com.spire.presentation.packages.spra recoveredValue15 = recoveredValue14;
      boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14) instanceof com.spire.presentation.packages.spryte);
      if ((recoveredValue16 ? 1 : 0) == 0) {
         boolean recoveredValue17 = ((java.lang.Object)(recoveredValue15) instanceof com.spire.presentation.packages.spryte);
         if ((recoveredValue17 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprbne recoveredValue18 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            this.spr_u203C_ = recoveredValue18;
            boolean recoveredValue19 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
            if (!((recoveredValue19 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
               throw recoveredValue30;
            }
            return;
         } else {
            com.spire.presentation.packages.spryte recoveredValue31 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
            int recoveredValue32 = ((com.spire.presentation.packages.spryte)(recoveredValue31)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue32) {
               case 1: {
               com.spire.presentation.packages.sprqde recoveredValue33 = (com.spire.presentation.packages.sprqde)(this);
               looprecoveredValue34: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprqde recoveredValue35 = (com.spire.presentation.packages.sprqde)(recoveredValue33);
                     recoveredValue33 = recoveredValue35;
                     continue looprecoveredValue34;
                  } else {
                     com.spire.presentation.packages.spryte recoveredValue36 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
                     com.spire.presentation.packages.sprnee recoveredValue37 = com.spire.presentation.packages.sprnee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue36), (boolean)(((1 & 1) != 0)));
                     ((com.spire.presentation.packages.sprqde)(recoveredValue33)).spr_u2031_ = recoveredValue37;
                     java.lang.Object recoveredValue38 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                     com.spire.presentation.packages.spra recoveredValue39 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue38));
                     com.spire.presentation.packages.spra recoveredValue40 = recoveredValue39;
                     com.spire.presentation.packages.sprbne recoveredValue41 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue40));
                     this.spr_u203C_ = recoveredValue41;
                     boolean recoveredValue42 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                     if (!((recoveredValue42 ? 1 : 0) == 0)) {
                        java.lang.IllegalArgumentException recoveredValue53 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                        throw recoveredValue53;
                     }
                     return;
                  }
               }
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue64 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfap.spr_u2156__u201C_((java.lang.String)(("qUW\u0014GUT\u0014]A^VVF\t\u0014"))))))))).append((int)((((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15))))).spr_u2502__uFEFF__u2014_())))))).toString())));
               throw recoveredValue64;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spryte recoveredValue65 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
         int recoveredValue66 = ((com.spire.presentation.packages.spryte)(recoveredValue65)).spr_u2502__uFEFF__u2014_();
         switch (recoveredValue66) {
            case 0: {
            com.spire.presentation.packages.sprqde recoveredValue67 = (com.spire.presentation.packages.sprqde)(this);
            looprecoveredValue68: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprqde recoveredValue69 = (com.spire.presentation.packages.sprqde)(recoveredValue67);
                  recoveredValue67 = recoveredValue69;
                  continue looprecoveredValue68;
               } else {
                  com.spire.presentation.packages.spryte recoveredValue70 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
                  com.spire.presentation.packages.sprmee recoveredValue71 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue70), (boolean)(((1 & 1) != 0)));
                  ((com.spire.presentation.packages.sprqde)(recoveredValue67)).spr_u201D_ = recoveredValue71;
                  java.lang.Object recoveredValue72 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                  com.spire.presentation.packages.spra recoveredValue73 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue72));
                  com.spire.presentation.packages.spra recoveredValue74 = recoveredValue73;
                  boolean recoveredValue75 = ((java.lang.Object)(recoveredValue74) instanceof com.spire.presentation.packages.spryte);
                  if ((recoveredValue75 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprbne recoveredValue76 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue74));
                     this.spr_u203C_ = recoveredValue76;
                     boolean recoveredValue77 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                     if (!((recoveredValue77 ? 1 : 0) == 0)) {
                        java.lang.IllegalArgumentException recoveredValue88 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                        throw recoveredValue88;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.spryte recoveredValue89 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue74));
                     int recoveredValue90 = ((com.spire.presentation.packages.spryte)(recoveredValue89)).spr_u2502__uFEFF__u2014_();
                     switch (recoveredValue90) {
                        case 1: {
                        com.spire.presentation.packages.sprqde recoveredValue91 = (com.spire.presentation.packages.sprqde)(this);
                        looprecoveredValue92: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprqde recoveredValue93 = (com.spire.presentation.packages.sprqde)(recoveredValue91);
                              recoveredValue91 = recoveredValue93;
                              continue looprecoveredValue92;
                           } else {
                              com.spire.presentation.packages.spryte recoveredValue94 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue74));
                              com.spire.presentation.packages.sprnee recoveredValue95 = com.spire.presentation.packages.sprnee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue94), (boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprqde)(recoveredValue91)).spr_u2031_ = recoveredValue95;
                              java.lang.Object recoveredValue96 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                              com.spire.presentation.packages.spra recoveredValue97 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue96));
                              com.spire.presentation.packages.spra recoveredValue98 = recoveredValue97;
                              com.spire.presentation.packages.sprbne recoveredValue99 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue98));
                              this.spr_u203C_ = recoveredValue99;
                              boolean recoveredValue100 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                              if (!((recoveredValue100 ? 1 : 0) == 0)) {
                                 java.lang.IllegalArgumentException recoveredValue111 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                                 throw recoveredValue111;
                              }
                              return;
                           }
                        }
                        }
                        default: {
                        java.lang.IllegalArgumentException recoveredValue122 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfap.spr_u2156__u201C_((java.lang.String)(("qUW\u0014GUT\u0014]A^VVF\t\u0014"))))))))).append((int)((((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue74))))).spr_u2502__uFEFF__u2014_())))))).toString())));
                        throw recoveredValue122;
                        }
                     }
                  }
               }
            }
            }
            case 1: {
            com.spire.presentation.packages.spryte recoveredValue123 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprnee recoveredValue124 = com.spire.presentation.packages.sprnee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue123), (boolean)(((1 & 1) != 0)));
            this.spr_u2031_ = recoveredValue124;
            java.lang.Object recoveredValue125 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
            com.spire.presentation.packages.spra recoveredValue126 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue125));
            com.spire.presentation.packages.spra recoveredValue127 = recoveredValue126;
            boolean recoveredValue128 = ((java.lang.Object)(recoveredValue127) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue128 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbne recoveredValue129 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue127));
               this.spr_u203C_ = recoveredValue129;
               boolean recoveredValue130 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
               if (!((recoveredValue130 ? 1 : 0) == 0)) {
                  java.lang.IllegalArgumentException recoveredValue141 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                  throw recoveredValue141;
               }
               return;
            } else {
               com.spire.presentation.packages.spryte recoveredValue142 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue127));
               int recoveredValue143 = ((com.spire.presentation.packages.spryte)(recoveredValue142)).spr_u2502__uFEFF__u2014_();
               switch (recoveredValue143) {
                  case 1: {
                  com.spire.presentation.packages.sprqde recoveredValue144 = (com.spire.presentation.packages.sprqde)(this);
                  looprecoveredValue145: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprqde recoveredValue146 = (com.spire.presentation.packages.sprqde)(recoveredValue144);
                        recoveredValue144 = recoveredValue146;
                        continue looprecoveredValue145;
                     } else {
                        com.spire.presentation.packages.spryte recoveredValue147 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue127));
                        com.spire.presentation.packages.sprnee recoveredValue148 = com.spire.presentation.packages.sprnee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue147), (boolean)(((1 & 1) != 0)));
                        ((com.spire.presentation.packages.sprqde)(recoveredValue144)).spr_u2031_ = recoveredValue148;
                        java.lang.Object recoveredValue149 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
                        com.spire.presentation.packages.spra recoveredValue150 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue149));
                        com.spire.presentation.packages.spra recoveredValue151 = recoveredValue150;
                        com.spire.presentation.packages.sprbne recoveredValue152 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue151));
                        this.spr_u203C_ = recoveredValue152;
                        boolean recoveredValue153 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
                        if (!((recoveredValue153 ? 1 : 0) == 0)) {
                           java.lang.IllegalArgumentException recoveredValue164 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oW-R*[;\u0018*V,W:V;]=]+\u0002o"))))))))).append((java.lang.Object)((((java.lang.Object)((((java.util.Enumeration)(recoveredValue12)).nextElement()))).getClass())))))).toString())));
                           throw recoveredValue164;
                        }
                        return;
                     }
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue175 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfap.spr_u2156__u201C_((java.lang.String)(("qUW\u0014GUT\u0014]A^VVF\t\u0014"))))))))).append((int)((((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue127))))).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue175;
                  }
               }
            }
            }
            default: {
            java.lang.IllegalArgumentException recoveredValue186 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("z.\\oL._oV:U-]=\u0002o"))))))))).append((int)((((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15))))).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue186;
            }
         }
      }
   }
}
