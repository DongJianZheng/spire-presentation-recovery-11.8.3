package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;

public class sprnvj implements sprmq {
   private final sprrr spr_u2019_;
   private final spryhk spr_u00B6_;
   private final byte[] spr_u201C_;
   private final String spr_u2018_;
   private final sprlem spr_u2020_;
   private final ECPrivateKey spr_u2026_;
   private final sprddm spr_u203C_;
   private final byte[] spr_u201D_;
   private final sprjj spr_u2031_;

   @Override
   public boolean spr_u2159__uFEFF__u2014_/* $VF was: spr⅙﻿— */() {
      return this.spr_u201D_ == null;
   }

   @Override
   public spryhk spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u00B6_;
   }

   @Override
   public byte[] spr_u2022__u2013_/* $VF was: spr•– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201C_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
   }

   @Override
   public sprddm spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u203C_;
   }

   @Override
   public sprlem spr_u257D__u2013_/* $VF was: spr╽– */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      byte[] abyte = this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */();

      try {
         Signature signature = this.spr_u2019_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(this.spr_u2018_);
         signature.initSign(this.spr_u2026_);
         signature.update(abyte, 0, abyte.length);
         signature.update(this.spr_u201C_, 0, this.spr_u201C_.length);
         return signature.sign();
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }


   

   


   private sprnvj(java.security.interfaces.ECPrivateKey arg0, com.spire.presentation.packages.spryhk arg1, com.spire.presentation.packages.sprrr arg2) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u00B6_ = arg1;
      this.spr_u2019_ = arg2;
      byte[] recoveredValue0 = ((java.security.interfaces.ECPrivateKey)(arg0)).getEncoded();
      com.spire.presentation.packages.sprcom recoveredValue1 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprddm recoveredValue2 = ((com.spire.presentation.packages.sprcom)(recoveredValue1)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u25D1_();
      com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
      this.spr_u2020_ = recoveredValue4;
      com.spire.presentation.packages.sprlem recoveredValue5 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2020_;
      com.spire.presentation.packages.sprlem recoveredValue6 = com.spire.presentation.packages.sprhr.spr_u2026_;
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprlem)(recoveredValue5)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue6));
      if ((recoveredValue7 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprlem recoveredValue8 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2020_;
         com.spire.presentation.packages.sprlem recoveredValue9 = com.spire.presentation.packages.spris.spr_uFE3B_;
         boolean recoveredValue10 = ((com.spire.presentation.packages.sprlem)(recoveredValue8)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue9));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlem recoveredValue11 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2020_;
            com.spire.presentation.packages.sprlem recoveredValue12 = com.spire.presentation.packages.spris.spr_u00AE_;
            boolean recoveredValue13 = ((com.spire.presentation.packages.sprlem)(recoveredValue11)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue12));
            if ((recoveredValue13 ? 1 : 0) == 0) {
               java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("|#b#f:gmb(pm}4y("))))));
               throw recoveredValue17;
            } else {
               java.lang.String recoveredValue18 = "SHA384withECDSA";
               com.spire.presentation.packages.sprddm recoveredValue21 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u00B6_)));
               this.spr_u203C_ = recoveredValue21;
               this.spr_u2018_ = recoveredValue18;
               com.spire.presentation.packages.sprlj recoveredValue34;
               com.spire.presentation.packages.sprzlg recoveredValue35;
               tryExitrecoveredValue22: {
         try {
                  com.spire.presentation.packages.sprzlg recoveredValue24 = new com.spire.presentation.packages.sprzlg();
                  com.spire.presentation.packages.sprzlg recoveredValue25 = ((com.spire.presentation.packages.sprzlg)(recoveredValue24)).spr_u2583__u2327_((com.spire.presentation.packages.sprrr)(arg2));
                  com.spire.presentation.packages.sprzlg recoveredValue26 = recoveredValue25;
                  com.spire.presentation.packages.sprlj recoveredValue27 = ((com.spire.presentation.packages.sprzlg)(recoveredValue25)).spr_u2535__u2013_();
                  com.spire.presentation.packages.sprlj recoveredValue28 = recoveredValue27;
                  recoveredValue34 = (com.spire.presentation.packages.sprlj)(recoveredValue28);
         recoveredValue35 = (com.spire.presentation.packages.sprzlg)(recoveredValue26);
                  break tryExitrecoveredValue22;
               } catch (java.lang.Exception recoveredValue30) {
                  java.lang.IllegalStateException recoveredValue33 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue30)).getMessage())), (java.lang.Throwable)(recoveredValue30));
                  throw recoveredValue33;
               }
               }
               tryExitrecoveredValue36: {
         try {
                  com.spire.presentation.packages.sprddm recoveredValue37 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprjj recoveredValue38 = ((com.spire.presentation.packages.sprlj)(recoveredValue34)).spr_u2013__u00AC_((com.spire.presentation.packages.sprddm)(recoveredValue37));
                  this.spr_u2031_ = recoveredValue38;
                  
                  break tryExitrecoveredValue36;
               } catch (com.spire.presentation.packages.sprhjg recoveredValue40) {
                  java.lang.IllegalStateException recoveredValue51 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("5h8g9}v{3j9n8`%lvm?n3z\")\"p&ll)"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_))).spr_u250F_())))))).toString())), (java.lang.Throwable)(recoveredValue40));
                  throw recoveredValue51;
               }
               }
               if (!(arg1 == null)) {
                  try {
                     byte[] recoveredValue52 = ((com.spire.presentation.packages.spryhk)(arg1)).spr_u2018_();
                     this.spr_u201D_ = recoveredValue52;
                     com.spire.presentation.packages.sprjj recoveredValue53 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
                     java.io.OutputStream recoveredValue54 = ((com.spire.presentation.packages.sprjj)(recoveredValue53)).spr_u233C_();
                     java.io.OutputStream recoveredValue55 = recoveredValue54;
                     byte[] recoveredValue56 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
                     byte[] recoveredValue57 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
                     int recoveredValue58 = recoveredValue57.length;
                     ((java.io.OutputStream)(recoveredValue54)).write((byte[])(recoveredValue56), (int)(0), (int)(recoveredValue58));
                     ((java.io.OutputStream)(recoveredValue55)).close();
                     com.spire.presentation.packages.sprjj recoveredValue59 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
                     byte[] recoveredValue60 = ((com.spire.presentation.packages.sprjj)(recoveredValue59)).spr_u2525_();
                     this.spr_u201C_ = recoveredValue60;
                     return;
                  } catch (java.io.IOException recoveredValue61) {
                     java.lang.IllegalStateException recoveredValue71 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("z$n#l?).l?}$o$j,}()(g.f)`#nmo,`!l)3m"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue61)).getMessage())))))).toString())));
                     throw recoveredValue71;
                  }
               }
               this.spr_u201D_ = null;
               com.spire.presentation.packages.sprjj recoveredValue72 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
               byte[] recoveredValue73 = ((com.spire.presentation.packages.sprjj)(recoveredValue72)).spr_u2525_();
               this.spr_u201C_ = recoveredValue73;
               return;
            }
         } else {
            java.lang.String recoveredValue74 = "SHA256withECDSA";
            com.spire.presentation.packages.sprddm recoveredValue77 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u233B_)));
            this.spr_u203C_ = recoveredValue77;
            this.spr_u2018_ = recoveredValue74;
            com.spire.presentation.packages.sprlj recoveredValue90;
            com.spire.presentation.packages.sprzlg recoveredValue91;
            tryExitrecoveredValue78: {
      try {
               com.spire.presentation.packages.sprzlg recoveredValue80 = new com.spire.presentation.packages.sprzlg();
               com.spire.presentation.packages.sprzlg recoveredValue81 = ((com.spire.presentation.packages.sprzlg)(recoveredValue80)).spr_u2583__u2327_((com.spire.presentation.packages.sprrr)(arg2));
               com.spire.presentation.packages.sprzlg recoveredValue82 = recoveredValue81;
               com.spire.presentation.packages.sprlj recoveredValue83 = ((com.spire.presentation.packages.sprzlg)(recoveredValue81)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprlj recoveredValue84 = recoveredValue83;
               recoveredValue90 = (com.spire.presentation.packages.sprlj)(recoveredValue84);
      recoveredValue91 = (com.spire.presentation.packages.sprzlg)(recoveredValue82);
               break tryExitrecoveredValue78;
            } catch (java.lang.Exception recoveredValue86) {
               java.lang.IllegalStateException recoveredValue89 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue86)).getMessage())), (java.lang.Throwable)(recoveredValue86));
               throw recoveredValue89;
            }
            }
            tryExitrecoveredValue92: {
      try {
               com.spire.presentation.packages.sprddm recoveredValue93 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_;
               com.spire.presentation.packages.sprjj recoveredValue94 = ((com.spire.presentation.packages.sprlj)(recoveredValue90)).spr_u2013__u00AC_((com.spire.presentation.packages.sprddm)(recoveredValue93));
               this.spr_u2031_ = recoveredValue94;
               
               break tryExitrecoveredValue92;
            } catch (com.spire.presentation.packages.sprhjg recoveredValue96) {
               java.lang.IllegalStateException recoveredValue107 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("5h8g9}v{3j9n8`%lvm?n3z\")\"p&ll)"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_))).spr_u250F_())))))).toString())), (java.lang.Throwable)(recoveredValue96));
               throw recoveredValue107;
            }
            }
            if (!(arg1 == null)) {
               try {
                  byte[] recoveredValue108 = ((com.spire.presentation.packages.spryhk)(arg1)).spr_u2018_();
                  this.spr_u201D_ = recoveredValue108;
                  com.spire.presentation.packages.sprjj recoveredValue109 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
                  java.io.OutputStream recoveredValue110 = ((com.spire.presentation.packages.sprjj)(recoveredValue109)).spr_u233C_();
                  java.io.OutputStream recoveredValue111 = recoveredValue110;
                  byte[] recoveredValue112 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
                  byte[] recoveredValue113 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
                  int recoveredValue114 = recoveredValue113.length;
                  ((java.io.OutputStream)(recoveredValue110)).write((byte[])(recoveredValue112), (int)(0), (int)(recoveredValue114));
                  ((java.io.OutputStream)(recoveredValue111)).close();
                  com.spire.presentation.packages.sprjj recoveredValue115 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
                  byte[] recoveredValue116 = ((com.spire.presentation.packages.sprjj)(recoveredValue115)).spr_u2525_();
                  this.spr_u201C_ = recoveredValue116;
                  return;
               } catch (java.io.IOException recoveredValue117) {
                  java.lang.IllegalStateException recoveredValue127 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("z$n#l?).l?}$o$j,}()(g.f)`#nmo,`!l)3m"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue117)).getMessage())))))).toString())));
                  throw recoveredValue127;
               }
            }
            this.spr_u201D_ = null;
            com.spire.presentation.packages.sprjj recoveredValue128 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
            byte[] recoveredValue129 = ((com.spire.presentation.packages.sprjj)(recoveredValue128)).spr_u2525_();
            this.spr_u201C_ = recoveredValue129;
            return;
         }
      } else {
         java.lang.String recoveredValue130 = "SHA256withECDSA";
         com.spire.presentation.packages.sprddm recoveredValue133 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u233B_)));
         this.spr_u203C_ = recoveredValue133;
         this.spr_u2018_ = recoveredValue130;
         com.spire.presentation.packages.sprlj recoveredValue146;
         com.spire.presentation.packages.sprzlg recoveredValue147;
         tryExitrecoveredValue134: {
   try {
            com.spire.presentation.packages.sprzlg recoveredValue136 = new com.spire.presentation.packages.sprzlg();
            com.spire.presentation.packages.sprzlg recoveredValue137 = ((com.spire.presentation.packages.sprzlg)(recoveredValue136)).spr_u2583__u2327_((com.spire.presentation.packages.sprrr)(arg2));
            com.spire.presentation.packages.sprzlg recoveredValue138 = recoveredValue137;
            com.spire.presentation.packages.sprlj recoveredValue139 = ((com.spire.presentation.packages.sprzlg)(recoveredValue137)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprlj recoveredValue140 = recoveredValue139;
            recoveredValue146 = (com.spire.presentation.packages.sprlj)(recoveredValue140);
   recoveredValue147 = (com.spire.presentation.packages.sprzlg)(recoveredValue138);
            break tryExitrecoveredValue134;
         } catch (java.lang.Exception recoveredValue142) {
            java.lang.IllegalStateException recoveredValue145 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue142)).getMessage())), (java.lang.Throwable)(recoveredValue142));
            throw recoveredValue145;
         }
         }
         tryExitrecoveredValue148: {
   try {
            com.spire.presentation.packages.sprddm recoveredValue149 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_;
            com.spire.presentation.packages.sprjj recoveredValue150 = ((com.spire.presentation.packages.sprlj)(recoveredValue146)).spr_u2013__u00AC_((com.spire.presentation.packages.sprddm)(recoveredValue149));
            this.spr_u2031_ = recoveredValue150;
            
            break tryExitrecoveredValue148;
         } catch (com.spire.presentation.packages.sprhjg recoveredValue152) {
            java.lang.IllegalStateException recoveredValue163 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("5h8g9}v{3j9n8`%lvm?n3z\")\"p&ll)"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprnvj)(this)).spr_u203C_))).spr_u250F_())))))).toString())), (java.lang.Throwable)(recoveredValue152));
            throw recoveredValue163;
         }
         }
         if (!(arg1 == null)) {
            try {
               byte[] recoveredValue164 = ((com.spire.presentation.packages.spryhk)(arg1)).spr_u2018_();
               this.spr_u201D_ = recoveredValue164;
               com.spire.presentation.packages.sprjj recoveredValue165 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
               java.io.OutputStream recoveredValue166 = ((com.spire.presentation.packages.sprjj)(recoveredValue165)).spr_u233C_();
               java.io.OutputStream recoveredValue167 = recoveredValue166;
               byte[] recoveredValue168 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
               byte[] recoveredValue169 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u201D_;
               int recoveredValue170 = recoveredValue169.length;
               ((java.io.OutputStream)(recoveredValue166)).write((byte[])(recoveredValue168), (int)(0), (int)(recoveredValue170));
               ((java.io.OutputStream)(recoveredValue167)).close();
               com.spire.presentation.packages.sprjj recoveredValue171 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
               byte[] recoveredValue172 = ((com.spire.presentation.packages.sprjj)(recoveredValue171)).spr_u2525_();
               this.spr_u201C_ = recoveredValue172;
               return;
            } catch (java.io.IOException recoveredValue173) {
               java.lang.IllegalStateException recoveredValue183 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("z$n#l?).l?}$o$j,}()(g.f)`#nmo,`!l)3m"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue173)).getMessage())))))).toString())));
               throw recoveredValue183;
            }
         }
         this.spr_u201D_ = null;
         com.spire.presentation.packages.sprjj recoveredValue184 = ((com.spire.presentation.packages.sprnvj)(this)).spr_u2031_;
         byte[] recoveredValue185 = ((com.spire.presentation.packages.sprjj)(recoveredValue184)).spr_u2525_();
         this.spr_u201C_ = recoveredValue185;
         return;
      }
   }

   public sprnvj(java.security.interfaces.ECPrivateKey arg0, com.spire.presentation.packages.spryhk arg1, com.spire.presentation.packages.sprrr arg2, com.spire.presentation.packages.sprjuj arg3) {
      this((java.security.interfaces.ECPrivateKey)(arg0), (com.spire.presentation.packages.spryhk)(arg1), (com.spire.presentation.packages.sprrr)(arg2));
      return;
   }
}
