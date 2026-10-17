package com.spire.presentation.packages;

import java.io.IOException;
import java.util.List;

public final class sprgcq extends sprbeq {
   private final List<sprycq> spr_u2020_;
   private final sprmiq spr_u2026_;
   private long spr_u203C_ = -1L;
   private final List<sprbeq> spr_u201D_;
   private final sprvrp spr_u2031_;

   @Override
   public void spr_u2557__u2533_(com.spire.presentation.packages.sprhla arg0) throws java.io.IOException {
      long recoveredValue0 = this.spr_u25D1__u2533_((com.spire.presentation.packages.sprhla)(arg0), (boolean)(((0 & 1) != 0)));
      return;
   }

   @Override
   public sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */() {
      return this.spr_u2026_;
   }

   public sprgcq(sprmiq sprmiq, sprvrp sprvrp, List<sprycq> list, List<sprbeq> list1) {
      if (sprmiq == null) {
         throw new NullPointerException(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("eqam15,(\u007f}}d"));
      }

      this.spr_u2031_ = sprvrp;
      this.spr_u2026_ = sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprmiq + sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0014/[8Z)U?Mp") + sprvrp.spr_u3180__u252B_/* $VF was: sprㆀ┫ */());
      this.spr_u2020_ = sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list);
      this.spr_u201D_ = sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list1);
   }

   @Override
   public long spr_u2592__u2536_() throws java.io.IOException {
      long recoveredValue0 = this.spr_u203C_;
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 > -1L ? 1 : recoveredValue0 == -1L ? 0 : -1);
      if (recoveredValue2 == 0) {
         long recoveredValue3 = this.spr_u25D1__u2533_((com.spire.presentation.packages.sprhla)(null), (boolean)(((1 & 1) != 0)));
         this.spr_u203C_ = recoveredValue3;
         return (long)(recoveredValue3);
      } else {
         return (long)(recoveredValue1);
      }
   }

   private long spr_u25D1__u2533_(com.spire.presentation.packages.sprhla arg0, boolean arg1) throws java.io.IOException {
      long recoveredValue0 = 0L;
      java.lang.Object recoveredValue1 = null;
      if ((arg1 ? 1 : 0) == 0) {
         int recoveredValue2 = 0;
         java.util.List recoveredValue3 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2020_;
         int recoveredValue4 = ((java.util.List)(recoveredValue3)).size();
         int recoveredValue5 = recoveredValue4;
         long recoveredValue6 = (long)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue2);
         int recoveredValue8 = (int)(recoveredValue2);
         looprecoveredValue9: while (true) {
            if (recoveredValue8 >= recoveredValue5) {
               byte[] recoveredValue10 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue11 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue10));
               com.spire.presentation.packages.sprvrp recoveredValue12 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhla recoveredValue13 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u00AE__u00AE_((com.spire.presentation.packages.sprvrp)(recoveredValue12));
               byte[] recoveredValue14 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue15 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue14));
               byte[] recoveredValue16 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
               com.spire.presentation.packages.sprhla recoveredValue17 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue16));
               if ((arg1 ? 1 : 0) == 0) {
                  return (long)(recoveredValue6);
               } else {
                  long recoveredValue18 = ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u2339_();
                  long recoveredValue19 = (recoveredValue6 + recoveredValue18);
                  long recoveredValue20 = recoveredValue19;
                  ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u222D_();
                  return (long)(recoveredValue20);
               }
            } else {
               java.util.List recoveredValue21 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2020_;
               java.lang.Object recoveredValue22 = ((java.util.List)(recoveredValue21)).get((int)(recoveredValue7));
               com.spire.presentation.packages.sprycq recoveredValue23 = (com.spire.presentation.packages.sprycq)((java.lang.Object)(recoveredValue22));
               com.spire.presentation.packages.sprycq recoveredValue24 = recoveredValue23;
               java.util.List recoveredValue25 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
               java.lang.Object recoveredValue26 = ((java.util.List)(recoveredValue25)).get((int)(recoveredValue7));
               com.spire.presentation.packages.sprbeq recoveredValue27 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue26));
               com.spire.presentation.packages.sprbeq recoveredValue28 = recoveredValue27;
               byte[] recoveredValue29 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue30 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue29));
               com.spire.presentation.packages.sprvrp recoveredValue31 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhla recoveredValue32 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u00AE__u00AE_((com.spire.presentation.packages.sprvrp)(recoveredValue31));
               byte[] recoveredValue33 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
               com.spire.presentation.packages.sprhla recoveredValue34 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue33));
               if (recoveredValue24 == null) {
                  com.spire.presentation.packages.sprmiq recoveredValue35 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2527__u2536_();
                  com.spire.presentation.packages.sprmiq recoveredValue36 = recoveredValue35;
                  if (recoveredValue35 == null) {
                     long recoveredValue37 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2592__u2536_();
                     long recoveredValue38 = recoveredValue37;
                     int recoveredValue39 = (recoveredValue37 > -1L ? 1 : recoveredValue37 == -1L ? 0 : -1);
                     if (recoveredValue39 == 0) {
                        if (!((arg1 ? 1 : 0) == 0)) {
                           ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u222D_();
                           return (long)(-1L);
                        }
                        byte[] recoveredValue40 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue41 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue40));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue42 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue43 = ((java.util.List)(recoveredValue42)).get((int)(recoveredValue7));
                           com.spire.presentation.packages.sprbeq recoveredValue44 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue43));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue44)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                           byte[] recoveredValue45 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue46 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue47 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue45));
                           long recoveredValue48 = (long)(recoveredValue6);
                           int recoveredValue49 = (int)(recoveredValue46);
                           int recoveredValue50 = (int)(recoveredValue46);
                           recoveredValue6 = recoveredValue48;
                           recoveredValue7 = recoveredValue49;
                           recoveredValue8 = recoveredValue50;
                           continue looprecoveredValue9;
                        } else {
                           long recoveredValue51 = (recoveredValue6 + recoveredValue38);
                           long recoveredValue52 = recoveredValue51;
                           byte[] recoveredValue53 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue54 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue55 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue53));
                           long recoveredValue56 = (long)(recoveredValue52);
                           int recoveredValue57 = (int)(recoveredValue54);
                           int recoveredValue58 = (int)(recoveredValue54);
                           recoveredValue6 = recoveredValue56;
                           recoveredValue7 = recoveredValue57;
                           recoveredValue8 = recoveredValue58;
                           continue looprecoveredValue9;
                        }
                     } else {
                        java.lang.String recoveredValue59 = "w\"Z9Q#@`x(Z*@%\u000em";
                        java.lang.String recoveredValue60 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
                        com.spire.presentation.packages.sprhla recoveredValue61 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue60));
                        com.spire.presentation.packages.sprhla recoveredValue62 = ((com.spire.presentation.packages.sprhla)(recoveredValue61)).spr_u2541__u00AE_((long)(recoveredValue38));
                        byte[] recoveredValue63 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue64 = ((com.spire.presentation.packages.sprhla)(recoveredValue62)).spr_u25A1__u00A9_((byte[])(recoveredValue63));
                        byte[] recoveredValue65 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue66 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue65));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue67 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue68 = ((java.util.List)(recoveredValue67)).get((int)(recoveredValue7));
                           com.spire.presentation.packages.sprbeq recoveredValue69 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue68));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue69)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                           byte[] recoveredValue70 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue71 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue72 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue70));
                           long recoveredValue73 = (long)(recoveredValue6);
                           int recoveredValue74 = (int)(recoveredValue71);
                           int recoveredValue75 = (int)(recoveredValue71);
                           recoveredValue6 = recoveredValue73;
                           recoveredValue7 = recoveredValue74;
                           recoveredValue8 = recoveredValue75;
                           continue looprecoveredValue9;
                        } else {
                           long recoveredValue76 = (recoveredValue6 + recoveredValue38);
                           long recoveredValue77 = recoveredValue76;
                           byte[] recoveredValue78 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue79 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue80 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue78));
                           long recoveredValue81 = (long)(recoveredValue77);
                           int recoveredValue82 = (int)(recoveredValue79);
                           int recoveredValue83 = (int)(recoveredValue79);
                           recoveredValue6 = recoveredValue81;
                           recoveredValue7 = recoveredValue82;
                           recoveredValue8 = recoveredValue83;
                           continue looprecoveredValue9;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue84 = "Rg\u007f|tfe%Eqam+(";
                     java.lang.String recoveredValue85 = com.spire.presentation.packages.sprdkea.spr_u2156__u201C_((java.lang.String)(recoveredValue84));
                     com.spire.presentation.packages.sprhla recoveredValue86 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue85));
                     java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprmiq)(recoveredValue36)).toString();
                     com.spire.presentation.packages.sprhla recoveredValue88 = ((com.spire.presentation.packages.sprhla)(recoveredValue86)).spr_u250D__u00AE_((java.lang.String)(recoveredValue87));
                     byte[] recoveredValue89 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                     com.spire.presentation.packages.sprhla recoveredValue90 = ((com.spire.presentation.packages.sprhla)(recoveredValue88)).spr_u25A1__u00A9_((byte[])(recoveredValue89));
                     long recoveredValue91 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2592__u2536_();
                     long recoveredValue92 = recoveredValue91;
                     int recoveredValue93 = (recoveredValue91 > -1L ? 1 : recoveredValue91 == -1L ? 0 : -1);
                     if (recoveredValue93 == 0) {
                        if (!((arg1 ? 1 : 0) == 0)) {
                           ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u222D_();
                           return (long)(-1L);
                        }
                        byte[] recoveredValue94 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue95 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue94));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue96 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue97 = ((java.util.List)(recoveredValue96)).get((int)(recoveredValue7));
                           com.spire.presentation.packages.sprbeq recoveredValue98 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue97));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue98)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                           byte[] recoveredValue99 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue100 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue101 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue99));
                           long recoveredValue102 = (long)(recoveredValue6);
                           int recoveredValue103 = (int)(recoveredValue100);
                           int recoveredValue104 = (int)(recoveredValue100);
                           recoveredValue6 = recoveredValue102;
                           recoveredValue7 = recoveredValue103;
                           recoveredValue8 = recoveredValue104;
                           continue looprecoveredValue9;
                        } else {
                           long recoveredValue105 = (recoveredValue6 + recoveredValue92);
                           long recoveredValue106 = recoveredValue105;
                           byte[] recoveredValue107 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue108 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue109 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue107));
                           long recoveredValue110 = (long)(recoveredValue106);
                           int recoveredValue111 = (int)(recoveredValue108);
                           int recoveredValue112 = (int)(recoveredValue108);
                           recoveredValue6 = recoveredValue110;
                           recoveredValue7 = recoveredValue111;
                           recoveredValue8 = recoveredValue112;
                           continue looprecoveredValue9;
                        }
                     } else {
                        java.lang.String recoveredValue113 = "w\"Z9Q#@`x(Z*@%\u000em";
                        java.lang.String recoveredValue114 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
                        com.spire.presentation.packages.sprhla recoveredValue115 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue114));
                        com.spire.presentation.packages.sprhla recoveredValue116 = ((com.spire.presentation.packages.sprhla)(recoveredValue115)).spr_u2541__u00AE_((long)(recoveredValue92));
                        byte[] recoveredValue117 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue118 = ((com.spire.presentation.packages.sprhla)(recoveredValue116)).spr_u25A1__u00A9_((byte[])(recoveredValue117));
                        byte[] recoveredValue119 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue120 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue119));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue121 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue122 = ((java.util.List)(recoveredValue121)).get((int)(recoveredValue7));
                           com.spire.presentation.packages.sprbeq recoveredValue123 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue122));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue123)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                           byte[] recoveredValue124 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue125 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue126 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue124));
                           long recoveredValue127 = (long)(recoveredValue6);
                           int recoveredValue128 = (int)(recoveredValue125);
                           int recoveredValue129 = (int)(recoveredValue125);
                           recoveredValue6 = recoveredValue127;
                           recoveredValue7 = recoveredValue128;
                           recoveredValue8 = recoveredValue129;
                           continue looprecoveredValue9;
                        } else {
                           long recoveredValue130 = (recoveredValue6 + recoveredValue92);
                           long recoveredValue131 = recoveredValue130;
                           byte[] recoveredValue132 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue133 = recoveredValue7 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue134 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue132));
                           long recoveredValue135 = (long)(recoveredValue131);
                           int recoveredValue136 = (int)(recoveredValue133);
                           int recoveredValue137 = (int)(recoveredValue133);
                           recoveredValue6 = recoveredValue135;
                           recoveredValue7 = recoveredValue136;
                           recoveredValue8 = recoveredValue137;
                           continue looprecoveredValue9;
                        }
                     }
                  }
               } else {
                  int recoveredValue138 = 0;
                  int recoveredValue139 = ((com.spire.presentation.packages.sprycq)(recoveredValue24)).spr_u2339_();
                  int recoveredValue140 = recoveredValue139;
                  int recoveredValue141 = (int)(recoveredValue138);
                  int recoveredValue142 = (int)(recoveredValue138);
                  looprecoveredValue143: while (true) {
                     if (recoveredValue142 >= recoveredValue140) {
                        com.spire.presentation.packages.sprmiq recoveredValue144 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2527__u2536_();
                        com.spire.presentation.packages.sprmiq recoveredValue145 = recoveredValue144;
                        if (recoveredValue144 == null) {
                           long recoveredValue146 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2592__u2536_();
                           long recoveredValue147 = recoveredValue146;
                           int recoveredValue148 = (recoveredValue146 > -1L ? 1 : recoveredValue146 == -1L ? 0 : -1);
                           if (recoveredValue148 == 0) {
                              if (!((arg1 ? 1 : 0) == 0)) {
                                 ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u222D_();
                                 return (long)(-1L);
                              }
                              byte[] recoveredValue149 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue150 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue149));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue151 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue152 = ((java.util.List)(recoveredValue151)).get((int)(recoveredValue7));
                                 com.spire.presentation.packages.sprbeq recoveredValue153 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue152));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue153)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                                 byte[] recoveredValue154 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue155 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue156 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue154));
                                 long recoveredValue157 = (long)(recoveredValue6);
                                 int recoveredValue158 = (int)(recoveredValue155);
                                 int recoveredValue159 = (int)(recoveredValue155);
                                 recoveredValue6 = recoveredValue157;
                                 recoveredValue7 = recoveredValue158;
                                 recoveredValue8 = recoveredValue159;
                                 continue looprecoveredValue9;
                              } else {
                                 long recoveredValue160 = (recoveredValue6 + recoveredValue147);
                                 long recoveredValue161 = recoveredValue160;
                                 byte[] recoveredValue162 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue163 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue164 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue162));
                                 long recoveredValue165 = (long)(recoveredValue161);
                                 int recoveredValue166 = (int)(recoveredValue163);
                                 int recoveredValue167 = (int)(recoveredValue163);
                                 recoveredValue6 = recoveredValue165;
                                 recoveredValue7 = recoveredValue166;
                                 recoveredValue8 = recoveredValue167;
                                 continue looprecoveredValue9;
                              }
                           } else {
                              java.lang.String recoveredValue168 = "w\"Z9Q#@`x(Z*@%\u000em";
                              java.lang.String recoveredValue169 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue168));
                              com.spire.presentation.packages.sprhla recoveredValue170 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue169));
                              com.spire.presentation.packages.sprhla recoveredValue171 = ((com.spire.presentation.packages.sprhla)(recoveredValue170)).spr_u2541__u00AE_((long)(recoveredValue147));
                              byte[] recoveredValue172 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue173 = ((com.spire.presentation.packages.sprhla)(recoveredValue171)).spr_u25A1__u00A9_((byte[])(recoveredValue172));
                              byte[] recoveredValue174 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue175 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue174));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue176 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue177 = ((java.util.List)(recoveredValue176)).get((int)(recoveredValue7));
                                 com.spire.presentation.packages.sprbeq recoveredValue178 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue177));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue178)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                                 byte[] recoveredValue179 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue180 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue181 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue179));
                                 long recoveredValue182 = (long)(recoveredValue6);
                                 int recoveredValue183 = (int)(recoveredValue180);
                                 int recoveredValue184 = (int)(recoveredValue180);
                                 recoveredValue6 = recoveredValue182;
                                 recoveredValue7 = recoveredValue183;
                                 recoveredValue8 = recoveredValue184;
                                 continue looprecoveredValue9;
                              } else {
                                 long recoveredValue185 = (recoveredValue6 + recoveredValue147);
                                 long recoveredValue186 = recoveredValue185;
                                 byte[] recoveredValue187 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue188 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue189 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue187));
                                 long recoveredValue190 = (long)(recoveredValue186);
                                 int recoveredValue191 = (int)(recoveredValue188);
                                 int recoveredValue192 = (int)(recoveredValue188);
                                 recoveredValue6 = recoveredValue190;
                                 recoveredValue7 = recoveredValue191;
                                 recoveredValue8 = recoveredValue192;
                                 continue looprecoveredValue9;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue193 = "Rg\u007f|tfe%Eqam+(";
                           java.lang.String recoveredValue194 = com.spire.presentation.packages.sprdkea.spr_u2156__u201C_((java.lang.String)(recoveredValue193));
                           com.spire.presentation.packages.sprhla recoveredValue195 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue194));
                           java.lang.String recoveredValue196 = ((com.spire.presentation.packages.sprmiq)(recoveredValue145)).toString();
                           com.spire.presentation.packages.sprhla recoveredValue197 = ((com.spire.presentation.packages.sprhla)(recoveredValue195)).spr_u250D__u00AE_((java.lang.String)(recoveredValue196));
                           byte[] recoveredValue198 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           com.spire.presentation.packages.sprhla recoveredValue199 = ((com.spire.presentation.packages.sprhla)(recoveredValue197)).spr_u25A1__u00A9_((byte[])(recoveredValue198));
                           long recoveredValue200 = ((com.spire.presentation.packages.sprbeq)(recoveredValue28)).spr_u2592__u2536_();
                           long recoveredValue201 = recoveredValue200;
                           int recoveredValue202 = (recoveredValue200 > -1L ? 1 : recoveredValue200 == -1L ? 0 : -1);
                           if (recoveredValue202 == 0) {
                              if (!((arg1 ? 1 : 0) == 0)) {
                                 ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u222D_();
                                 return (long)(-1L);
                              }
                              byte[] recoveredValue203 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue204 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue203));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue205 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue206 = ((java.util.List)(recoveredValue205)).get((int)(recoveredValue7));
                                 com.spire.presentation.packages.sprbeq recoveredValue207 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue206));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue207)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                                 byte[] recoveredValue208 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue209 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue210 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue208));
                                 long recoveredValue211 = (long)(recoveredValue6);
                                 int recoveredValue212 = (int)(recoveredValue209);
                                 int recoveredValue213 = (int)(recoveredValue209);
                                 recoveredValue6 = recoveredValue211;
                                 recoveredValue7 = recoveredValue212;
                                 recoveredValue8 = recoveredValue213;
                                 continue looprecoveredValue9;
                              } else {
                                 long recoveredValue214 = (recoveredValue6 + recoveredValue201);
                                 long recoveredValue215 = recoveredValue214;
                                 byte[] recoveredValue216 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue217 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue218 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue216));
                                 long recoveredValue219 = (long)(recoveredValue215);
                                 int recoveredValue220 = (int)(recoveredValue217);
                                 int recoveredValue221 = (int)(recoveredValue217);
                                 recoveredValue6 = recoveredValue219;
                                 recoveredValue7 = recoveredValue220;
                                 recoveredValue8 = recoveredValue221;
                                 continue looprecoveredValue9;
                              }
                           } else {
                              java.lang.String recoveredValue222 = "w\"Z9Q#@`x(Z*@%\u000em";
                              java.lang.String recoveredValue223 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue222));
                              com.spire.presentation.packages.sprhla recoveredValue224 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue223));
                              com.spire.presentation.packages.sprhla recoveredValue225 = ((com.spire.presentation.packages.sprhla)(recoveredValue224)).spr_u2541__u00AE_((long)(recoveredValue201));
                              byte[] recoveredValue226 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue227 = ((com.spire.presentation.packages.sprhla)(recoveredValue225)).spr_u25A1__u00A9_((byte[])(recoveredValue226));
                              byte[] recoveredValue228 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue229 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue228));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue230 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue231 = ((java.util.List)(recoveredValue230)).get((int)(recoveredValue7));
                                 com.spire.presentation.packages.sprbeq recoveredValue232 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue231));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue232)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(arg0));
                                 byte[] recoveredValue233 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue234 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue235 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue233));
                                 long recoveredValue236 = (long)(recoveredValue6);
                                 int recoveredValue237 = (int)(recoveredValue234);
                                 int recoveredValue238 = (int)(recoveredValue234);
                                 recoveredValue6 = recoveredValue236;
                                 recoveredValue7 = recoveredValue237;
                                 recoveredValue8 = recoveredValue238;
                                 continue looprecoveredValue9;
                              } else {
                                 long recoveredValue239 = (recoveredValue6 + recoveredValue201);
                                 long recoveredValue240 = recoveredValue239;
                                 byte[] recoveredValue241 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue242 = recoveredValue7 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue243 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u25A1__u00A9_((byte[])(recoveredValue241));
                                 long recoveredValue244 = (long)(recoveredValue240);
                                 int recoveredValue245 = (int)(recoveredValue242);
                                 int recoveredValue246 = (int)(recoveredValue242);
                                 recoveredValue6 = recoveredValue244;
                                 recoveredValue7 = recoveredValue245;
                                 recoveredValue8 = recoveredValue246;
                                 continue looprecoveredValue9;
                              }
                           }
                        }
                     } else {
                        java.lang.String recoveredValue247 = ((com.spire.presentation.packages.sprycq)(recoveredValue24)).spr_u2525__u2533_((int)(recoveredValue141));
                        com.spire.presentation.packages.sprhla recoveredValue248 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u250D__u00AE_((java.lang.String)(recoveredValue247));
                        byte[] recoveredValue249 = com.spire.presentation.packages.sprteq.spr_u258A__u2031_();
                        com.spire.presentation.packages.sprhla recoveredValue250 = ((com.spire.presentation.packages.sprhla)(recoveredValue248)).spr_u25A1__u00A9_((byte[])(recoveredValue249));
                        java.lang.String recoveredValue251 = ((com.spire.presentation.packages.sprycq)(recoveredValue24)).spr_u21C6__u2533_((int)(recoveredValue141));
                        int recoveredValue252 = recoveredValue141 + (1);
                        com.spire.presentation.packages.sprhla recoveredValue253 = ((com.spire.presentation.packages.sprhla)(recoveredValue250)).spr_u250D__u00AE_((java.lang.String)(recoveredValue251));
                        byte[] recoveredValue254 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue255 = ((com.spire.presentation.packages.sprhla)(recoveredValue253)).spr_u25A1__u00A9_((byte[])(recoveredValue254));
                        int recoveredValue256 = (int)(recoveredValue252);
                        int recoveredValue257 = (int)(recoveredValue252);
                        recoveredValue141 = recoveredValue256;
                        recoveredValue142 = recoveredValue257;
                        continue looprecoveredValue143;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprhrp recoveredValue259 = new com.spire.presentation.packages.sprhrp();
         com.spire.presentation.packages.sprhrp recoveredValue260 = recoveredValue259;
         com.spire.presentation.packages.sprhrp recoveredValue261 = recoveredValue259;
         int recoveredValue262 = 0;
         java.util.List recoveredValue263 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2020_;
         int recoveredValue264 = ((java.util.List)(recoveredValue263)).size();
         int recoveredValue265 = recoveredValue264;
         long recoveredValue266 = (long)(recoveredValue0);
         int recoveredValue267 = (int)(recoveredValue262);
         int recoveredValue268 = (int)(recoveredValue262);
         looprecoveredValue269: while (true) {
            if (recoveredValue268 >= recoveredValue265) {
               byte[] recoveredValue270 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue271 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue270));
               com.spire.presentation.packages.sprvrp recoveredValue272 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhla recoveredValue273 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u00AE__u00AE_((com.spire.presentation.packages.sprvrp)(recoveredValue272));
               byte[] recoveredValue274 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue275 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue274));
               byte[] recoveredValue276 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
               com.spire.presentation.packages.sprhla recoveredValue277 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue276));
               if ((arg1 ? 1 : 0) == 0) {
                  return (long)(recoveredValue266);
               } else {
                  long recoveredValue278 = ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u2339_();
                  long recoveredValue279 = (recoveredValue266 + recoveredValue278);
                  long recoveredValue280 = recoveredValue279;
                  ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u222D_();
                  return (long)(recoveredValue280);
               }
            } else {
               java.util.List recoveredValue281 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2020_;
               java.lang.Object recoveredValue282 = ((java.util.List)(recoveredValue281)).get((int)(recoveredValue267));
               com.spire.presentation.packages.sprycq recoveredValue283 = (com.spire.presentation.packages.sprycq)((java.lang.Object)(recoveredValue282));
               com.spire.presentation.packages.sprycq recoveredValue284 = recoveredValue283;
               java.util.List recoveredValue285 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
               java.lang.Object recoveredValue286 = ((java.util.List)(recoveredValue285)).get((int)(recoveredValue267));
               com.spire.presentation.packages.sprbeq recoveredValue287 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue286));
               com.spire.presentation.packages.sprbeq recoveredValue288 = recoveredValue287;
               byte[] recoveredValue289 = com.spire.presentation.packages.sprteq.spr_u2584__u2022_();
               com.spire.presentation.packages.sprhla recoveredValue290 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue289));
               com.spire.presentation.packages.sprvrp recoveredValue291 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhla recoveredValue292 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u00AE__u00AE_((com.spire.presentation.packages.sprvrp)(recoveredValue291));
               byte[] recoveredValue293 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
               com.spire.presentation.packages.sprhla recoveredValue294 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue293));
               if (recoveredValue284 == null) {
                  com.spire.presentation.packages.sprmiq recoveredValue295 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2527__u2536_();
                  com.spire.presentation.packages.sprmiq recoveredValue296 = recoveredValue295;
                  if (recoveredValue295 == null) {
                     long recoveredValue297 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2592__u2536_();
                     long recoveredValue298 = recoveredValue297;
                     int recoveredValue299 = (recoveredValue297 > -1L ? 1 : recoveredValue297 == -1L ? 0 : -1);
                     if (recoveredValue299 == 0) {
                        if (!((arg1 ? 1 : 0) == 0)) {
                           ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u222D_();
                           return (long)(-1L);
                        }
                        byte[] recoveredValue300 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue301 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue300));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue302 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue303 = ((java.util.List)(recoveredValue302)).get((int)(recoveredValue267));
                           com.spire.presentation.packages.sprbeq recoveredValue304 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue303));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue304)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                           byte[] recoveredValue305 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue306 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue307 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue305));
                           long recoveredValue308 = (long)(recoveredValue266);
                           int recoveredValue309 = (int)(recoveredValue306);
                           int recoveredValue310 = (int)(recoveredValue306);
                           recoveredValue266 = recoveredValue308;
                           recoveredValue267 = recoveredValue309;
                           recoveredValue268 = recoveredValue310;
                           continue looprecoveredValue269;
                        } else {
                           long recoveredValue311 = (recoveredValue266 + recoveredValue298);
                           long recoveredValue312 = recoveredValue311;
                           byte[] recoveredValue313 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue314 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue315 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue313));
                           long recoveredValue316 = (long)(recoveredValue312);
                           int recoveredValue317 = (int)(recoveredValue314);
                           int recoveredValue318 = (int)(recoveredValue314);
                           recoveredValue266 = recoveredValue316;
                           recoveredValue267 = recoveredValue317;
                           recoveredValue268 = recoveredValue318;
                           continue looprecoveredValue269;
                        }
                     } else {
                        java.lang.String recoveredValue319 = "w\"Z9Q#@`x(Z*@%\u000em";
                        java.lang.String recoveredValue320 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue319));
                        com.spire.presentation.packages.sprhla recoveredValue321 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue320));
                        com.spire.presentation.packages.sprhla recoveredValue322 = ((com.spire.presentation.packages.sprhla)(recoveredValue321)).spr_u2541__u00AE_((long)(recoveredValue298));
                        byte[] recoveredValue323 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue324 = ((com.spire.presentation.packages.sprhla)(recoveredValue322)).spr_u25A1__u00A9_((byte[])(recoveredValue323));
                        byte[] recoveredValue325 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue326 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue325));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue327 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue328 = ((java.util.List)(recoveredValue327)).get((int)(recoveredValue267));
                           com.spire.presentation.packages.sprbeq recoveredValue329 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue328));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue329)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                           byte[] recoveredValue330 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue331 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue332 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue330));
                           long recoveredValue333 = (long)(recoveredValue266);
                           int recoveredValue334 = (int)(recoveredValue331);
                           int recoveredValue335 = (int)(recoveredValue331);
                           recoveredValue266 = recoveredValue333;
                           recoveredValue267 = recoveredValue334;
                           recoveredValue268 = recoveredValue335;
                           continue looprecoveredValue269;
                        } else {
                           long recoveredValue336 = (recoveredValue266 + recoveredValue298);
                           long recoveredValue337 = recoveredValue336;
                           byte[] recoveredValue338 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue339 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue340 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue338));
                           long recoveredValue341 = (long)(recoveredValue337);
                           int recoveredValue342 = (int)(recoveredValue339);
                           int recoveredValue343 = (int)(recoveredValue339);
                           recoveredValue266 = recoveredValue341;
                           recoveredValue267 = recoveredValue342;
                           recoveredValue268 = recoveredValue343;
                           continue looprecoveredValue269;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue344 = "Rg\u007f|tfe%Eqam+(";
                     java.lang.String recoveredValue345 = com.spire.presentation.packages.sprdkea.spr_u2156__u201C_((java.lang.String)(recoveredValue344));
                     com.spire.presentation.packages.sprhla recoveredValue346 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue345));
                     java.lang.String recoveredValue347 = ((com.spire.presentation.packages.sprmiq)(recoveredValue296)).toString();
                     com.spire.presentation.packages.sprhla recoveredValue348 = ((com.spire.presentation.packages.sprhla)(recoveredValue346)).spr_u250D__u00AE_((java.lang.String)(recoveredValue347));
                     byte[] recoveredValue349 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                     com.spire.presentation.packages.sprhla recoveredValue350 = ((com.spire.presentation.packages.sprhla)(recoveredValue348)).spr_u25A1__u00A9_((byte[])(recoveredValue349));
                     long recoveredValue351 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2592__u2536_();
                     long recoveredValue352 = recoveredValue351;
                     int recoveredValue353 = (recoveredValue351 > -1L ? 1 : recoveredValue351 == -1L ? 0 : -1);
                     if (recoveredValue353 == 0) {
                        if (!((arg1 ? 1 : 0) == 0)) {
                           ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u222D_();
                           return (long)(-1L);
                        }
                        byte[] recoveredValue354 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue355 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue354));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue356 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue357 = ((java.util.List)(recoveredValue356)).get((int)(recoveredValue267));
                           com.spire.presentation.packages.sprbeq recoveredValue358 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue357));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue358)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                           byte[] recoveredValue359 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue360 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue361 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue359));
                           long recoveredValue362 = (long)(recoveredValue266);
                           int recoveredValue363 = (int)(recoveredValue360);
                           int recoveredValue364 = (int)(recoveredValue360);
                           recoveredValue266 = recoveredValue362;
                           recoveredValue267 = recoveredValue363;
                           recoveredValue268 = recoveredValue364;
                           continue looprecoveredValue269;
                        } else {
                           long recoveredValue365 = (recoveredValue266 + recoveredValue352);
                           long recoveredValue366 = recoveredValue365;
                           byte[] recoveredValue367 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue368 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue369 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue367));
                           long recoveredValue370 = (long)(recoveredValue366);
                           int recoveredValue371 = (int)(recoveredValue368);
                           int recoveredValue372 = (int)(recoveredValue368);
                           recoveredValue266 = recoveredValue370;
                           recoveredValue267 = recoveredValue371;
                           recoveredValue268 = recoveredValue372;
                           continue looprecoveredValue269;
                        }
                     } else {
                        java.lang.String recoveredValue373 = "w\"Z9Q#@`x(Z*@%\u000em";
                        java.lang.String recoveredValue374 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue373));
                        com.spire.presentation.packages.sprhla recoveredValue375 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue374));
                        com.spire.presentation.packages.sprhla recoveredValue376 = ((com.spire.presentation.packages.sprhla)(recoveredValue375)).spr_u2541__u00AE_((long)(recoveredValue352));
                        byte[] recoveredValue377 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue378 = ((com.spire.presentation.packages.sprhla)(recoveredValue376)).spr_u25A1__u00A9_((byte[])(recoveredValue377));
                        byte[] recoveredValue379 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue380 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue379));
                        if ((arg1 ? 1 : 0) == 0) {
                           java.util.List recoveredValue381 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                           java.lang.Object recoveredValue382 = ((java.util.List)(recoveredValue381)).get((int)(recoveredValue267));
                           com.spire.presentation.packages.sprbeq recoveredValue383 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue382));
                           ((com.spire.presentation.packages.sprbeq)(recoveredValue383)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                           byte[] recoveredValue384 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue385 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue386 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue384));
                           long recoveredValue387 = (long)(recoveredValue266);
                           int recoveredValue388 = (int)(recoveredValue385);
                           int recoveredValue389 = (int)(recoveredValue385);
                           recoveredValue266 = recoveredValue387;
                           recoveredValue267 = recoveredValue388;
                           recoveredValue268 = recoveredValue389;
                           continue looprecoveredValue269;
                        } else {
                           long recoveredValue390 = (recoveredValue266 + recoveredValue352);
                           long recoveredValue391 = recoveredValue390;
                           byte[] recoveredValue392 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           int recoveredValue393 = recoveredValue267 + (1);
                           com.spire.presentation.packages.sprhla recoveredValue394 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue392));
                           long recoveredValue395 = (long)(recoveredValue391);
                           int recoveredValue396 = (int)(recoveredValue393);
                           int recoveredValue397 = (int)(recoveredValue393);
                           recoveredValue266 = recoveredValue395;
                           recoveredValue267 = recoveredValue396;
                           recoveredValue268 = recoveredValue397;
                           continue looprecoveredValue269;
                        }
                     }
                  }
               } else {
                  int recoveredValue398 = 0;
                  int recoveredValue399 = ((com.spire.presentation.packages.sprycq)(recoveredValue284)).spr_u2339_();
                  int recoveredValue400 = recoveredValue399;
                  int recoveredValue401 = (int)(recoveredValue398);
                  int recoveredValue402 = (int)(recoveredValue398);
                  looprecoveredValue403: while (true) {
                     if (recoveredValue402 >= recoveredValue400) {
                        com.spire.presentation.packages.sprmiq recoveredValue404 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2527__u2536_();
                        com.spire.presentation.packages.sprmiq recoveredValue405 = recoveredValue404;
                        if (recoveredValue404 == null) {
                           long recoveredValue406 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2592__u2536_();
                           long recoveredValue407 = recoveredValue406;
                           int recoveredValue408 = (recoveredValue406 > -1L ? 1 : recoveredValue406 == -1L ? 0 : -1);
                           if (recoveredValue408 == 0) {
                              if (!((arg1 ? 1 : 0) == 0)) {
                                 ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u222D_();
                                 return (long)(-1L);
                              }
                              byte[] recoveredValue409 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue410 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue409));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue411 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue412 = ((java.util.List)(recoveredValue411)).get((int)(recoveredValue267));
                                 com.spire.presentation.packages.sprbeq recoveredValue413 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue412));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue413)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                                 byte[] recoveredValue414 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue415 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue416 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue414));
                                 long recoveredValue417 = (long)(recoveredValue266);
                                 int recoveredValue418 = (int)(recoveredValue415);
                                 int recoveredValue419 = (int)(recoveredValue415);
                                 recoveredValue266 = recoveredValue417;
                                 recoveredValue267 = recoveredValue418;
                                 recoveredValue268 = recoveredValue419;
                                 continue looprecoveredValue269;
                              } else {
                                 long recoveredValue420 = (recoveredValue266 + recoveredValue407);
                                 long recoveredValue421 = recoveredValue420;
                                 byte[] recoveredValue422 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue423 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue424 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue422));
                                 long recoveredValue425 = (long)(recoveredValue421);
                                 int recoveredValue426 = (int)(recoveredValue423);
                                 int recoveredValue427 = (int)(recoveredValue423);
                                 recoveredValue266 = recoveredValue425;
                                 recoveredValue267 = recoveredValue426;
                                 recoveredValue268 = recoveredValue427;
                                 continue looprecoveredValue269;
                              }
                           } else {
                              java.lang.String recoveredValue428 = "w\"Z9Q#@`x(Z*@%\u000em";
                              java.lang.String recoveredValue429 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue428));
                              com.spire.presentation.packages.sprhla recoveredValue430 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue429));
                              com.spire.presentation.packages.sprhla recoveredValue431 = ((com.spire.presentation.packages.sprhla)(recoveredValue430)).spr_u2541__u00AE_((long)(recoveredValue407));
                              byte[] recoveredValue432 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue433 = ((com.spire.presentation.packages.sprhla)(recoveredValue431)).spr_u25A1__u00A9_((byte[])(recoveredValue432));
                              byte[] recoveredValue434 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue435 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue434));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue436 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue437 = ((java.util.List)(recoveredValue436)).get((int)(recoveredValue267));
                                 com.spire.presentation.packages.sprbeq recoveredValue438 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue437));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue438)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                                 byte[] recoveredValue439 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue440 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue441 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue439));
                                 long recoveredValue442 = (long)(recoveredValue266);
                                 int recoveredValue443 = (int)(recoveredValue440);
                                 int recoveredValue444 = (int)(recoveredValue440);
                                 recoveredValue266 = recoveredValue442;
                                 recoveredValue267 = recoveredValue443;
                                 recoveredValue268 = recoveredValue444;
                                 continue looprecoveredValue269;
                              } else {
                                 long recoveredValue445 = (recoveredValue266 + recoveredValue407);
                                 long recoveredValue446 = recoveredValue445;
                                 byte[] recoveredValue447 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue448 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue449 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue447));
                                 long recoveredValue450 = (long)(recoveredValue446);
                                 int recoveredValue451 = (int)(recoveredValue448);
                                 int recoveredValue452 = (int)(recoveredValue448);
                                 recoveredValue266 = recoveredValue450;
                                 recoveredValue267 = recoveredValue451;
                                 recoveredValue268 = recoveredValue452;
                                 continue looprecoveredValue269;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue453 = "Rg\u007f|tfe%Eqam+(";
                           java.lang.String recoveredValue454 = com.spire.presentation.packages.sprdkea.spr_u2156__u201C_((java.lang.String)(recoveredValue453));
                           com.spire.presentation.packages.sprhla recoveredValue455 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue454));
                           java.lang.String recoveredValue456 = ((com.spire.presentation.packages.sprmiq)(recoveredValue405)).toString();
                           com.spire.presentation.packages.sprhla recoveredValue457 = ((com.spire.presentation.packages.sprhla)(recoveredValue455)).spr_u250D__u00AE_((java.lang.String)(recoveredValue456));
                           byte[] recoveredValue458 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                           com.spire.presentation.packages.sprhla recoveredValue459 = ((com.spire.presentation.packages.sprhla)(recoveredValue457)).spr_u25A1__u00A9_((byte[])(recoveredValue458));
                           long recoveredValue460 = ((com.spire.presentation.packages.sprbeq)(recoveredValue288)).spr_u2592__u2536_();
                           long recoveredValue461 = recoveredValue460;
                           int recoveredValue462 = (recoveredValue460 > -1L ? 1 : recoveredValue460 == -1L ? 0 : -1);
                           if (recoveredValue462 == 0) {
                              if (!((arg1 ? 1 : 0) == 0)) {
                                 ((com.spire.presentation.packages.sprhrp)(recoveredValue260)).spr_u222D_();
                                 return (long)(-1L);
                              }
                              byte[] recoveredValue463 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue464 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue463));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue465 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue466 = ((java.util.List)(recoveredValue465)).get((int)(recoveredValue267));
                                 com.spire.presentation.packages.sprbeq recoveredValue467 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue466));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue467)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                                 byte[] recoveredValue468 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue469 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue470 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue468));
                                 long recoveredValue471 = (long)(recoveredValue266);
                                 int recoveredValue472 = (int)(recoveredValue469);
                                 int recoveredValue473 = (int)(recoveredValue469);
                                 recoveredValue266 = recoveredValue471;
                                 recoveredValue267 = recoveredValue472;
                                 recoveredValue268 = recoveredValue473;
                                 continue looprecoveredValue269;
                              } else {
                                 long recoveredValue474 = (recoveredValue266 + recoveredValue461);
                                 long recoveredValue475 = recoveredValue474;
                                 byte[] recoveredValue476 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue477 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue478 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue476));
                                 long recoveredValue479 = (long)(recoveredValue475);
                                 int recoveredValue480 = (int)(recoveredValue477);
                                 int recoveredValue481 = (int)(recoveredValue477);
                                 recoveredValue266 = recoveredValue479;
                                 recoveredValue267 = recoveredValue480;
                                 recoveredValue268 = recoveredValue481;
                                 continue looprecoveredValue269;
                              }
                           } else {
                              java.lang.String recoveredValue482 = "w\"Z9Q#@`x(Z*@%\u000em";
                              java.lang.String recoveredValue483 = com.spire.presentation.packages.sprbnja.spr_u2156__u201C_((java.lang.String)(recoveredValue482));
                              com.spire.presentation.packages.sprhla recoveredValue484 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue483));
                              com.spire.presentation.packages.sprhla recoveredValue485 = ((com.spire.presentation.packages.sprhla)(recoveredValue484)).spr_u2541__u00AE_((long)(recoveredValue461));
                              byte[] recoveredValue486 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue487 = ((com.spire.presentation.packages.sprhla)(recoveredValue485)).spr_u25A1__u00A9_((byte[])(recoveredValue486));
                              byte[] recoveredValue488 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                              com.spire.presentation.packages.sprhla recoveredValue489 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue488));
                              if ((arg1 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue490 = ((com.spire.presentation.packages.sprgcq)(this)).spr_u201D_;
                                 java.lang.Object recoveredValue491 = ((java.util.List)(recoveredValue490)).get((int)(recoveredValue267));
                                 com.spire.presentation.packages.sprbeq recoveredValue492 = (com.spire.presentation.packages.sprbeq)((java.lang.Object)(recoveredValue491));
                                 ((com.spire.presentation.packages.sprbeq)(recoveredValue492)).spr_u2557__u2533_((com.spire.presentation.packages.sprhla)(recoveredValue261));
                                 byte[] recoveredValue493 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue494 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue495 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue493));
                                 long recoveredValue496 = (long)(recoveredValue266);
                                 int recoveredValue497 = (int)(recoveredValue494);
                                 int recoveredValue498 = (int)(recoveredValue494);
                                 recoveredValue266 = recoveredValue496;
                                 recoveredValue267 = recoveredValue497;
                                 recoveredValue268 = recoveredValue498;
                                 continue looprecoveredValue269;
                              } else {
                                 long recoveredValue499 = (recoveredValue266 + recoveredValue461);
                                 long recoveredValue500 = recoveredValue499;
                                 byte[] recoveredValue501 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                                 int recoveredValue502 = recoveredValue267 + (1);
                                 com.spire.presentation.packages.sprhla recoveredValue503 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u25A1__u00A9_((byte[])(recoveredValue501));
                                 long recoveredValue504 = (long)(recoveredValue500);
                                 int recoveredValue505 = (int)(recoveredValue502);
                                 int recoveredValue506 = (int)(recoveredValue502);
                                 recoveredValue266 = recoveredValue504;
                                 recoveredValue267 = recoveredValue505;
                                 recoveredValue268 = recoveredValue506;
                                 continue looprecoveredValue269;
                              }
                           }
                        }
                     } else {
                        java.lang.String recoveredValue507 = ((com.spire.presentation.packages.sprycq)(recoveredValue284)).spr_u2525__u2533_((int)(recoveredValue401));
                        com.spire.presentation.packages.sprhla recoveredValue508 = ((com.spire.presentation.packages.sprhla)(recoveredValue261)).spr_u250D__u00AE_((java.lang.String)(recoveredValue507));
                        byte[] recoveredValue509 = com.spire.presentation.packages.sprteq.spr_u258A__u2031_();
                        com.spire.presentation.packages.sprhla recoveredValue510 = ((com.spire.presentation.packages.sprhla)(recoveredValue508)).spr_u25A1__u00A9_((byte[])(recoveredValue509));
                        java.lang.String recoveredValue511 = ((com.spire.presentation.packages.sprycq)(recoveredValue284)).spr_u21C6__u2533_((int)(recoveredValue401));
                        int recoveredValue512 = recoveredValue401 + (1);
                        com.spire.presentation.packages.sprhla recoveredValue513 = ((com.spire.presentation.packages.sprhla)(recoveredValue510)).spr_u250D__u00AE_((java.lang.String)(recoveredValue511));
                        byte[] recoveredValue514 = com.spire.presentation.packages.sprteq.spr_u2587__uFE3B_();
                        com.spire.presentation.packages.sprhla recoveredValue515 = ((com.spire.presentation.packages.sprhla)(recoveredValue513)).spr_u25A1__u00A9_((byte[])(recoveredValue514));
                        int recoveredValue516 = (int)(recoveredValue512);
                        int recoveredValue517 = (int)(recoveredValue512);
                        recoveredValue401 = recoveredValue516;
                        recoveredValue402 = recoveredValue517;
                        continue looprecoveredValue403;
                     }
                  }
               }
            }
         }
      }
   }
}
