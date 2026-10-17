package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbmh;
import com.spire.presentation.packages.sprbxm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.spreih;
import com.spire.presentation.packages.sprenh;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprjgba;
import com.spire.presentation.packages.sprkgn;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprmdh;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpfh;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprupm;
import com.spire.presentation.packages.sprvhh;
import com.spire.presentation.packages.sprvlh;
import com.spire.presentation.packages.sprxll;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

public class spridh extends OutputStream {
   private static final int[] spr_u203C_ = new int[]{1, 2, 4, 8, 16, 32, 64, 128};
   private final OutputStream spr_u201D_;
   public PrintWriter spr_u2031_ = null;

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.write(i);
   }

   public void spr_u2554__u232E_/* $VF was: spr╔⌮ */(String s) {
      if (this.spr_u2031_ != null) {
         StackTraceElement[] astacktraceelement = Thread.currentThread().getStackTrace();
         int i = -1;

         int j;
         for (int l = j = 0; l != astacktraceelement.length; l = ++j) {
            StackTraceElement stacktraceelement;
            if ((stacktraceelement = astacktraceelement[j]).getMethodName().equals(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("yv\u007ffzCozsg"))) {
               i = 0;
            } else if (stacktraceelement.getClassName().contains(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0015\u0006\u0019: !$"))) {
               i++;
            }
         }

         for (int k = i; k > 0; k = i) {
            i--;
            this.spr_u2031_.append("    ");
         }

         this.spr_u2031_.append(s).append("\n");
         this.spr_u2031_.flush();
      }
   }

   public void spr_u2580__u232E_/* $VF was: spr▀⌮ */(sprco sprco, sprvlh sprvlh) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      spridh spridh = new spridh(bytearrayoutputstream);
      spridh.spr_u253D__u232E_/* $VF was: spr┽⌮ */(sprco, sprvlh);
      spridh.flush();
      spridh.close();
      this.spr_u251A__u2339_/* $VF was: spr┚⌹ */(bytearrayoutputstream.size());
      this.write(bytearrayoutputstream.toByteArray());
   }

   public spridh(OutputStream outputstream) {
      this.spr_u201D_ = outputstream;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u253D__u232E_(com.spire.presentation.packages.sprco arg0, com.spire.presentation.packages.sprvlh arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprenh recoveredValue0 = com.spire.presentation.packages.sprenh.spr_u201D_;
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue0)))) {
         return;
      }
      boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprenh);
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprenh recoveredValue2 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprenh)(recoveredValue2)).spr_u2500_();
         ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue3), (com.spire.presentation.packages.sprvlh)(arg1));
         return;
      }
      com.spire.presentation.packages.sprxgf recoveredValue4 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
      com.spire.presentation.packages.sprxgf recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = com.spire.presentation.packages.sprmdh.spr_u2031_;
      com.spire.presentation.packages.sprvhh recoveredValue7 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2583__u232E_();
      int recoveredValue8 = ((com.spire.presentation.packages.sprvhh)(recoveredValue7)).ordinal();
      int recoveredValue9 = recoveredValue6[recoveredValue8];
      switch ((int)(recoveredValue9)) {
         case 1: {
         com.spire.presentation.packages.spridh recoveredValue10 = (com.spire.presentation.packages.spridh)(this);
         looprecoveredValue11: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprzl recoveredValue12 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u253B__u233A_();
               com.spire.presentation.packages.sprvlh recoveredValue13 = ((com.spire.presentation.packages.sprzl)(recoveredValue12)).spr_u2535__u2013_();
               ((com.spire.presentation.packages.spridh)(recoveredValue10)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue5), (com.spire.presentation.packages.sprvlh)(recoveredValue13));
               return;
            }
            com.spire.presentation.packages.spridh recoveredValue14 = (com.spire.presentation.packages.spridh)(recoveredValue10);
            recoveredValue10 = recoveredValue14;
            continue looprecoveredValue11;
         }
         }
         case 2: {
         com.spire.presentation.packages.sprszm recoveredValue15 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprszm recoveredValue16 = recoveredValue15;
         int recoveredValue17 = 7;
         int recoveredValue18 = 0;
         int recoveredValue19 = 0;
         boolean recoveredValue20 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u258D__u232E_();
         if ((recoveredValue20 ? 1 : 0) == 0) {
            int recoveredValue21 = 0;
            int recoveredValue22 = (int)(recoveredValue17);
            int recoveredValue23 = (int)(recoveredValue18);
            int recoveredValue24 = (int)(recoveredValue21);
            int recoveredValue25 = (int)(0);
            looprecoveredValue26: while (true) {
               java.util.List recoveredValue27 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
               int recoveredValue28 = ((java.util.List)(recoveredValue27)).size();
               if (recoveredValue25 >= recoveredValue28) {
                  joinrecoveredValue29: {
            if (recoveredValue22 == 7) {
                     
                     break joinrecoveredValue29;
                  } else {
                     java.io.OutputStream recoveredValue31 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue31)).write((int)(recoveredValue23));
                     
                     break joinrecoveredValue29;
                  }
                  }
                  java.util.List recoveredValue33 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                  java.util.List recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = 0;
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(0);
                  looprecoveredValue38: while (true) {
                     int recoveredValue39 = ((java.util.List)(recoveredValue34)).size();
                     if (recoveredValue37 >= recoveredValue39) {
                        if (recoveredValue19 == 0) {
                           java.lang.String recoveredValue40 = "";
                           java.io.OutputStream recoveredValue41 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue41)).flush();
                           java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue40));
                           ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue42));
                           return;
                        } else {
                           int recoveredValue43 = recoveredValue36;
                           java.io.ByteArrayOutputStream recoveredValue45 = new java.io.ByteArrayOutputStream();
                           java.io.ByteArrayOutputStream recoveredValue46 = recoveredValue45;
                           int recoveredValue47 = 7;
                           int recoveredValue48 = 0;
                           int recoveredValue49 = recoveredValue43;
                           int recoveredValue50 = (int)(recoveredValue47);
                           int recoveredValue51 = (int)(recoveredValue48);
                           int recoveredValue52 = (int)(recoveredValue49);
                           int recoveredValue53 = (int)(recoveredValue43);
                           looprecoveredValue54: while (true) {
                              int recoveredValue55 = ((java.util.List)(recoveredValue34)).size();
                              if (recoveredValue53 >= recoveredValue55) {
                                 joinrecoveredValue56: {
                           if (recoveredValue50 == 7) {
                                    
                                    break joinrecoveredValue56;
                                 } else {
                                    ((java.io.ByteArrayOutputStream)(recoveredValue46)).write((int)(recoveredValue51));
                                    
                                    break joinrecoveredValue56;
                                 }
                                 }
                                 int recoveredValue59 = ((java.io.ByteArrayOutputStream)(recoveredValue46)).size();
                                 int recoveredValue60 = (recoveredValue59 + 1);
                                 long recoveredValue61 = (long)(recoveredValue60);
                                 this.spr_u251A__u2339_((long)(recoveredValue61));
                                 joinrecoveredValue62: {
                           if (recoveredValue50 != 7) {
                                    int recoveredValue63 = (recoveredValue50 + 1);
                                    ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue63));
                                    
                                    break joinrecoveredValue62;
                                 } else {
                                    ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                    
                                    break joinrecoveredValue62;
                                 }
                                 }
                                 byte[] recoveredValue66 = ((java.io.ByteArrayOutputStream)(recoveredValue46)).toByteArray();
                                 ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue66));
                                 int recoveredValue67 = (int)(recoveredValue36);
                                 int recoveredValue68 = (int)(recoveredValue36);
                                 looprecoveredValue69: while (true) {
                                    int recoveredValue70 = ((java.util.List)(recoveredValue34)).size();
                                    if (recoveredValue68 >= recoveredValue70) {
                                       java.lang.String recoveredValue71 = "";
                                       java.io.OutputStream recoveredValue72 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                       ((java.io.OutputStream)(recoveredValue72)).flush();
                                       java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue71));
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue73));
                                       return;
                                    } else {
                                       int recoveredValue74 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                       joinrecoveredValue75: {
                                 if (recoveredValue67 >= recoveredValue74) {
                                          
                                          break joinrecoveredValue75;
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue77 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          com.spire.presentation.packages.sprco recoveredValue78 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue67));
                                          boolean recoveredValue79 = ((com.spire.presentation.packages.sprenh)(recoveredValue77)).equals((java.lang.Object)(recoveredValue78));
                                          if ((recoveredValue79 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue75;
                                          } else {
                                             com.spire.presentation.packages.sprco recoveredValue81 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue67));
                                             java.lang.Object recoveredValue82 = ((java.util.List)(recoveredValue34)).get((int)(recoveredValue67));
                                             com.spire.presentation.packages.sprvlh recoveredValue83 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue82));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue81), (com.spire.presentation.packages.sprvlh)(recoveredValue83));
                                             
                                             break joinrecoveredValue75;
                                          }
                                       }
                                       }
                                       int recoveredValue85 = recoveredValue67 + (1);
                                       int recoveredValue86 = (int)(recoveredValue85);
                                       int recoveredValue87 = (int)(recoveredValue85);
                                       recoveredValue67 = recoveredValue86;
                                       recoveredValue68 = recoveredValue87;
                                       continue looprecoveredValue69;
                                    }
                                 }
                              } else {
                                 int recoveredValue93;
                                 int recoveredValue94;
                                 joinrecoveredValue88: {
                           if (recoveredValue50 >= 0) {
                                    recoveredValue93 = (int)(recoveredValue50);
                           recoveredValue94 = (int)(recoveredValue51);
                                    break joinrecoveredValue88;
                                 } else {
                                    ((java.io.ByteArrayOutputStream)(recoveredValue46)).write((int)(recoveredValue51));
                                    int recoveredValue90 = 7;
                                    int recoveredValue91 = 0;
                                    recoveredValue93 = (int)(recoveredValue90);
                           recoveredValue94 = (int)(recoveredValue91);
                                    break joinrecoveredValue88;
                                 }
                                 }
                                 int recoveredValue95 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                 int recoveredValue107;
                                 joinrecoveredValue96: {
                           if (recoveredValue52 >= recoveredValue95) {
                                    recoveredValue107 = (int)(recoveredValue94);
                                    break joinrecoveredValue96;
                                 } else {
                                    com.spire.presentation.packages.sprenh recoveredValue98 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                    com.spire.presentation.packages.sprco recoveredValue99 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue52));
                                    boolean recoveredValue100 = ((com.spire.presentation.packages.sprenh)(recoveredValue98)).equals((java.lang.Object)(recoveredValue99));
                                    if ((recoveredValue100 ? 1 : 0) != 0) {
                                       recoveredValue107 = (int)(recoveredValue94);
                                       break joinrecoveredValue96;
                                    } else {
                                       int[] recoveredValue102 = com.spire.presentation.packages.spridh.spr_u203C_;
                                       int recoveredValue103 = recoveredValue102[recoveredValue93];
                                       int recoveredValue104 = (recoveredValue94 | recoveredValue103);
                                       int recoveredValue105 = recoveredValue104;
                                       recoveredValue107 = (int)(recoveredValue105);
                                       break joinrecoveredValue96;
                                    }
                                 }
                                 }
                                 int recoveredValue108 = recoveredValue93 + (-1);
                                 int recoveredValue109 = recoveredValue52 + (1);
                                 int recoveredValue110 = (int)(recoveredValue108);
                                 int recoveredValue111 = (int)(recoveredValue107);
                                 int recoveredValue112 = (int)(recoveredValue109);
                                 int recoveredValue113 = (int)(recoveredValue109);
                                 recoveredValue50 = recoveredValue110;
                                 recoveredValue51 = recoveredValue111;
                                 recoveredValue52 = recoveredValue112;
                                 recoveredValue53 = recoveredValue113;
                                 continue looprecoveredValue54;
                              }
                           }
                        }
                     } else {
                        java.util.List recoveredValue114 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue115 = ((java.util.List)(recoveredValue114)).get((int)(recoveredValue36));
                        com.spire.presentation.packages.sprvlh recoveredValue116 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue115));
                        com.spire.presentation.packages.sprvlh recoveredValue117 = recoveredValue116;
                        com.spire.presentation.packages.sprvhh recoveredValue118 = ((com.spire.presentation.packages.sprvlh)(recoveredValue116)).spr_u2583__u232E_();
                        com.spire.presentation.packages.sprvhh recoveredValue119 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                        if (((java.lang.Object)(recoveredValue118)) != ((java.lang.Object)(recoveredValue119))) {
                           int recoveredValue120 = ((com.spire.presentation.packages.sprvlh)(recoveredValue117)).spr_u253A__u2339_();
                           if (recoveredValue120 <= 0) {
                              com.spire.presentation.packages.sprco recoveredValue121 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue36));
                              com.spire.presentation.packages.sprco recoveredValue122 = recoveredValue121;
                              com.spire.presentation.packages.spraj recoveredValue123 = ((com.spire.presentation.packages.sprvlh)(recoveredValue117)).spr_u2159__u2339_();
                              com.spire.presentation.packages.sprvlh recoveredValue132;
                              joinrecoveredValue124: {
                        if (recoveredValue123 == null) {
                                 recoveredValue132 = (com.spire.presentation.packages.sprvlh)(recoveredValue117);
                                 break joinrecoveredValue124;
                              } else {
                                 com.spire.presentation.packages.spraj recoveredValue126 = ((com.spire.presentation.packages.sprvlh)(recoveredValue117)).spr_u2159__u2339_();
                                 com.spire.presentation.packages.sprbmh recoveredValue128 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                 com.spire.presentation.packages.sprvlh recoveredValue129 = ((com.spire.presentation.packages.spraj)(recoveredValue126)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue128));
                                 com.spire.presentation.packages.sprvlh recoveredValue130 = recoveredValue129;
                                 recoveredValue132 = (com.spire.presentation.packages.sprvlh)(recoveredValue130);
                                 break joinrecoveredValue124;
                              }
                              }
                              com.spire.presentation.packages.sprco recoveredValue133 = ((com.spire.presentation.packages.sprvlh)(recoveredValue132)).spr_u258F__u232E_();
                              joinrecoveredValue134: {
                        if (recoveredValue133 == null) {
                                 ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue122), (com.spire.presentation.packages.sprvlh)(recoveredValue132));
                                 
                                 break joinrecoveredValue134;
                              } else {
                                 com.spire.presentation.packages.sprco recoveredValue136 = ((com.spire.presentation.packages.sprvlh)(recoveredValue132)).spr_u258F__u232E_();
                                 boolean recoveredValue137 = ((java.lang.Object)(recoveredValue136)).equals((java.lang.Object)(recoveredValue122));
                                 if ((recoveredValue137 ? 1 : 0) == 0) {
                                    ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue122), (com.spire.presentation.packages.sprvlh)(recoveredValue132));
                                    
                                    break joinrecoveredValue134;
                                 } else {
                                    
                                    break joinrecoveredValue134;
                                 }
                              }
                              }
                              int recoveredValue140 = recoveredValue36 + (1);
                              int recoveredValue141 = (int)(recoveredValue140);
                              int recoveredValue142 = (int)(recoveredValue140);
                              recoveredValue36 = recoveredValue141;
                              recoveredValue37 = recoveredValue142;
                              continue looprecoveredValue38;
                           } else {
                              if (recoveredValue19 == 0) {
                                 java.lang.String recoveredValue143 = "";
                                 java.io.OutputStream recoveredValue144 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                 ((java.io.OutputStream)(recoveredValue144)).flush();
                                 java.lang.String recoveredValue145 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue143));
                                 ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue145));
                                 return;
                              } else {
                                 int recoveredValue146 = recoveredValue36;
                                 java.io.ByteArrayOutputStream recoveredValue148 = new java.io.ByteArrayOutputStream();
                                 java.io.ByteArrayOutputStream recoveredValue149 = recoveredValue148;
                                 int recoveredValue150 = 7;
                                 int recoveredValue151 = 0;
                                 int recoveredValue152 = recoveredValue146;
                                 int recoveredValue153 = (int)(recoveredValue150);
                                 int recoveredValue154 = (int)(recoveredValue151);
                                 int recoveredValue155 = (int)(recoveredValue152);
                                 int recoveredValue156 = (int)(recoveredValue146);
                                 looprecoveredValue157: while (true) {
                                    int recoveredValue158 = ((java.util.List)(recoveredValue34)).size();
                                    if (recoveredValue156 >= recoveredValue158) {
                                       joinrecoveredValue159: {
                                 if (recoveredValue153 == 7) {
                                          
                                          break joinrecoveredValue159;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue149)).write((int)(recoveredValue154));
                                          
                                          break joinrecoveredValue159;
                                       }
                                       }
                                       int recoveredValue162 = ((java.io.ByteArrayOutputStream)(recoveredValue149)).size();
                                       int recoveredValue163 = (recoveredValue162 + 1);
                                       long recoveredValue164 = (long)(recoveredValue163);
                                       this.spr_u251A__u2339_((long)(recoveredValue164));
                                       joinrecoveredValue165: {
                                 if (recoveredValue153 != 7) {
                                          int recoveredValue166 = (recoveredValue153 + 1);
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue166));
                                          
                                          break joinrecoveredValue165;
                                       } else {
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                          
                                          break joinrecoveredValue165;
                                       }
                                       }
                                       byte[] recoveredValue169 = ((java.io.ByteArrayOutputStream)(recoveredValue149)).toByteArray();
                                       ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue169));
                                       int recoveredValue170 = (int)(recoveredValue36);
                                       int recoveredValue171 = (int)(recoveredValue36);
                                       looprecoveredValue172: while (true) {
                                          int recoveredValue173 = ((java.util.List)(recoveredValue34)).size();
                                          if (recoveredValue171 >= recoveredValue173) {
                                             java.lang.String recoveredValue174 = "";
                                             java.io.OutputStream recoveredValue175 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue175)).flush();
                                             java.lang.String recoveredValue176 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue174));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue176));
                                             return;
                                          } else {
                                             int recoveredValue177 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             joinrecoveredValue178: {
                                       if (recoveredValue170 >= recoveredValue177) {
                                                
                                                break joinrecoveredValue178;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue180 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue181 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue170));
                                                boolean recoveredValue182 = ((com.spire.presentation.packages.sprenh)(recoveredValue180)).equals((java.lang.Object)(recoveredValue181));
                                                if ((recoveredValue182 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue178;
                                                } else {
                                                   com.spire.presentation.packages.sprco recoveredValue184 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue170));
                                                   java.lang.Object recoveredValue185 = ((java.util.List)(recoveredValue34)).get((int)(recoveredValue170));
                                                   com.spire.presentation.packages.sprvlh recoveredValue186 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue185));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue184), (com.spire.presentation.packages.sprvlh)(recoveredValue186));
                                                   
                                                   break joinrecoveredValue178;
                                                }
                                             }
                                             }
                                             int recoveredValue188 = recoveredValue170 + (1);
                                             int recoveredValue189 = (int)(recoveredValue188);
                                             int recoveredValue190 = (int)(recoveredValue188);
                                             recoveredValue170 = recoveredValue189;
                                             recoveredValue171 = recoveredValue190;
                                             continue looprecoveredValue172;
                                          }
                                       }
                                    } else {
                                       int recoveredValue196;
                                       int recoveredValue197;
                                       joinrecoveredValue191: {
                                 if (recoveredValue153 >= 0) {
                                          recoveredValue196 = (int)(recoveredValue153);
                                 recoveredValue197 = (int)(recoveredValue154);
                                          break joinrecoveredValue191;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue149)).write((int)(recoveredValue154));
                                          int recoveredValue193 = 7;
                                          int recoveredValue194 = 0;
                                          recoveredValue196 = (int)(recoveredValue193);
                                 recoveredValue197 = (int)(recoveredValue194);
                                          break joinrecoveredValue191;
                                       }
                                       }
                                       int recoveredValue198 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                       int recoveredValue210;
                                       joinrecoveredValue199: {
                                 if (recoveredValue155 >= recoveredValue198) {
                                          recoveredValue210 = (int)(recoveredValue197);
                                          break joinrecoveredValue199;
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue201 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          com.spire.presentation.packages.sprco recoveredValue202 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue155));
                                          boolean recoveredValue203 = ((com.spire.presentation.packages.sprenh)(recoveredValue201)).equals((java.lang.Object)(recoveredValue202));
                                          if ((recoveredValue203 ? 1 : 0) != 0) {
                                             recoveredValue210 = (int)(recoveredValue197);
                                             break joinrecoveredValue199;
                                          } else {
                                             int[] recoveredValue205 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue206 = recoveredValue205[recoveredValue196];
                                             int recoveredValue207 = (recoveredValue197 | recoveredValue206);
                                             int recoveredValue208 = recoveredValue207;
                                             recoveredValue210 = (int)(recoveredValue208);
                                             break joinrecoveredValue199;
                                          }
                                       }
                                       }
                                       int recoveredValue211 = recoveredValue196 + (-1);
                                       int recoveredValue212 = recoveredValue155 + (1);
                                       int recoveredValue213 = (int)(recoveredValue211);
                                       int recoveredValue214 = (int)(recoveredValue210);
                                       int recoveredValue215 = (int)(recoveredValue212);
                                       int recoveredValue216 = (int)(recoveredValue212);
                                       recoveredValue153 = recoveredValue213;
                                       recoveredValue154 = recoveredValue214;
                                       recoveredValue155 = recoveredValue215;
                                       recoveredValue156 = recoveredValue216;
                                       continue looprecoveredValue157;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue217 = recoveredValue36 + (1);
                           int recoveredValue218 = (int)(recoveredValue217);
                           int recoveredValue219 = (int)(recoveredValue217);
                           recoveredValue36 = recoveredValue218;
                           recoveredValue37 = recoveredValue219;
                           continue looprecoveredValue38;
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue220 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                  java.lang.Object recoveredValue221 = ((java.util.List)(recoveredValue220)).get((int)(recoveredValue24));
                  com.spire.presentation.packages.sprvlh recoveredValue222 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue221));
                  com.spire.presentation.packages.sprvlh recoveredValue223 = recoveredValue222;
                  com.spire.presentation.packages.sprvhh recoveredValue224 = ((com.spire.presentation.packages.sprvlh)(recoveredValue222)).spr_u2583__u232E_();
                  com.spire.presentation.packages.sprvhh recoveredValue225 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                  if (((java.lang.Object)(recoveredValue224)) != ((java.lang.Object)(recoveredValue225))) {
                     int recoveredValue226 = ((com.spire.presentation.packages.sprvlh)(recoveredValue223)).spr_u253A__u2339_();
                     if (recoveredValue226 <= 0) {
                        com.spire.presentation.packages.sprvlh recoveredValue227 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue223), (com.spire.presentation.packages.sprvlh)(arg1));
                        com.spire.presentation.packages.sprvlh recoveredValue228 = recoveredValue227;
                        com.spire.presentation.packages.spraj recoveredValue229 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                        com.spire.presentation.packages.sprvlh recoveredValue240;
                        joinrecoveredValue230: {
                  if (recoveredValue229 == null) {
                           recoveredValue240 = (com.spire.presentation.packages.sprvlh)(recoveredValue228);
                           break joinrecoveredValue230;
                        } else {
                           com.spire.presentation.packages.spraj recoveredValue232 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                           com.spire.presentation.packages.sprbmh recoveredValue234 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                           com.spire.presentation.packages.sprvlh recoveredValue235 = ((com.spire.presentation.packages.spraj)(recoveredValue232)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue234));
                           com.spire.presentation.packages.sprvlh recoveredValue236 = recoveredValue235;
                           com.spire.presentation.packages.sprvlh recoveredValue237 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue235), (com.spire.presentation.packages.sprvlh)(arg1));
                           com.spire.presentation.packages.sprvlh recoveredValue238 = recoveredValue237;
                           recoveredValue240 = (com.spire.presentation.packages.sprvlh)(recoveredValue238);
                           break joinrecoveredValue230;
                        }
                        }
                        int recoveredValue247;
                        int recoveredValue248;
                        joinrecoveredValue241: {
                  if (recoveredValue22 >= 0) {
                           recoveredValue247 = (int)(recoveredValue22);
                  recoveredValue248 = (int)(recoveredValue23);
                           break joinrecoveredValue241;
                        } else {
                           java.io.OutputStream recoveredValue243 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue243)).write((int)(recoveredValue23));
                           int recoveredValue244 = 7;
                           int recoveredValue245 = 0;
                           recoveredValue247 = (int)(recoveredValue244);
                  recoveredValue248 = (int)(recoveredValue245);
                           break joinrecoveredValue241;
                        }
                        }
                        com.spire.presentation.packages.sprco recoveredValue249 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue24));
                        com.spire.presentation.packages.sprco recoveredValue250 = recoveredValue249;
                        boolean recoveredValue251 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u2546__u222B_();
                        if ((recoveredValue251 ? 1 : 0) == 0) {
                           boolean recoveredValue252 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u2546__u222B_();
                           int recoveredValue291;
                           int recoveredValue292;
                           joinrecoveredValue253: {
                     if ((recoveredValue252 ? 1 : 0) != 0) {
                              recoveredValue291 = (int)(recoveredValue247);
                     recoveredValue292 = (int)(recoveredValue248);
                              break joinrecoveredValue253;
                           } else {
                              com.spire.presentation.packages.sprco recoveredValue255 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue24));
                              com.spire.presentation.packages.sprco recoveredValue256 = recoveredValue255;
                              com.spire.presentation.packages.sprco recoveredValue257 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                              int recoveredValue288;
                              joinrecoveredValue258: {
                        if (recoveredValue257 == null) {
                                 com.spire.presentation.packages.sprenh recoveredValue259 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                 if (((java.lang.Object)(recoveredValue250)) == ((java.lang.Object)(recoveredValue259))) {
                                    recoveredValue288 = (int)(recoveredValue248);
                                    break joinrecoveredValue258;
                                 } else {
                                    int[] recoveredValue261 = com.spire.presentation.packages.spridh.spr_u203C_;
                                    int recoveredValue262 = recoveredValue261[recoveredValue247];
                                    int recoveredValue263 = (recoveredValue248 | recoveredValue262);
                                    int recoveredValue264 = recoveredValue263;
                                    recoveredValue288 = (int)(recoveredValue264);
                                    break joinrecoveredValue258;
                                 }
                              } else {
                                 boolean recoveredValue266 = ((java.lang.Object)(recoveredValue256) instanceof com.spire.presentation.packages.sprenh);
                                 if ((recoveredValue266 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprco recoveredValue267 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                                    boolean recoveredValue268 = ((java.lang.Object)(recoveredValue267)).equals((java.lang.Object)(recoveredValue256));
                                    if ((recoveredValue268 ? 1 : 0) != 0) {
                                       recoveredValue288 = (int)(recoveredValue248);
                                       break joinrecoveredValue258;
                                    } else {
                                       int[] recoveredValue270 = com.spire.presentation.packages.spridh.spr_u203C_;
                                       int recoveredValue271 = recoveredValue270[recoveredValue247];
                                       int recoveredValue272 = (recoveredValue248 | recoveredValue271);
                                       int recoveredValue273 = recoveredValue272;
                                       recoveredValue288 = (int)(recoveredValue273);
                                       break joinrecoveredValue258;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprenh recoveredValue275 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue256));
                                    boolean recoveredValue276 = ((com.spire.presentation.packages.sprenh)(recoveredValue275)).spr_u21C6__u2339_();
                                    if ((recoveredValue276 ? 1 : 0) == 0) {
                                       recoveredValue288 = (int)(recoveredValue248);
                                       break joinrecoveredValue258;
                                    } else {
                                       com.spire.presentation.packages.sprenh recoveredValue278 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue256));
                                       com.spire.presentation.packages.sprco recoveredValue279 = ((com.spire.presentation.packages.sprenh)(recoveredValue278)).spr_u2500_();
                                       com.spire.presentation.packages.sprco recoveredValue280 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                                       boolean recoveredValue281 = ((java.lang.Object)(recoveredValue279)).equals((java.lang.Object)(recoveredValue280));
                                       if ((recoveredValue281 ? 1 : 0) != 0) {
                                          recoveredValue288 = (int)(recoveredValue248);
                                          break joinrecoveredValue258;
                                       } else {
                                          int[] recoveredValue283 = com.spire.presentation.packages.spridh.spr_u203C_;
                                          int recoveredValue284 = recoveredValue283[recoveredValue247];
                                          int recoveredValue285 = (recoveredValue248 | recoveredValue284);
                                          int recoveredValue286 = recoveredValue285;
                                          recoveredValue288 = (int)(recoveredValue286);
                                          break joinrecoveredValue258;
                                       }
                                    }
                                 }
                              }
                              }
                              int recoveredValue289 = recoveredValue247 + (-1);
                              recoveredValue291 = (int)(recoveredValue289);
                     recoveredValue292 = (int)(recoveredValue288);
                              break joinrecoveredValue253;
                           }
                           }
                           int recoveredValue293 = recoveredValue24 + (1);
                           int recoveredValue294 = (int)(recoveredValue291);
                           int recoveredValue295 = (int)(recoveredValue292);
                           int recoveredValue296 = (int)(recoveredValue293);
                           int recoveredValue297 = (int)(recoveredValue293);
                           recoveredValue22 = recoveredValue294;
                           recoveredValue23 = recoveredValue295;
                           recoveredValue24 = recoveredValue296;
                           recoveredValue25 = recoveredValue297;
                           continue looprecoveredValue26;
                        } else {
                           boolean recoveredValue298 = ((java.lang.Object)(recoveredValue250) instanceof com.spire.presentation.packages.sprenh);
                           if (!((recoveredValue298 ? 1 : 0) == 0)) {
                              java.lang.IllegalStateException recoveredValue302 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("|qnvsg=`xbhvspx3x\u007fx~x}i3i{|g=zn3ovlftaxw=qd3rvo3yv{zszizr}"))))));
                              throw recoveredValue302;
                           }
                           boolean recoveredValue303 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u2546__u222B_();
                           int recoveredValue342;
                           int recoveredValue343;
                           joinrecoveredValue304: {
                     if ((recoveredValue303 ? 1 : 0) != 0) {
                              recoveredValue342 = (int)(recoveredValue247);
                     recoveredValue343 = (int)(recoveredValue248);
                              break joinrecoveredValue304;
                           } else {
                              com.spire.presentation.packages.sprco recoveredValue306 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue24));
                              com.spire.presentation.packages.sprco recoveredValue307 = recoveredValue306;
                              com.spire.presentation.packages.sprco recoveredValue308 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                              int recoveredValue339;
                              joinrecoveredValue309: {
                        if (recoveredValue308 == null) {
                                 com.spire.presentation.packages.sprenh recoveredValue310 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                 if (((java.lang.Object)(recoveredValue250)) == ((java.lang.Object)(recoveredValue310))) {
                                    recoveredValue339 = (int)(recoveredValue248);
                                    break joinrecoveredValue309;
                                 } else {
                                    int[] recoveredValue312 = com.spire.presentation.packages.spridh.spr_u203C_;
                                    int recoveredValue313 = recoveredValue312[recoveredValue247];
                                    int recoveredValue314 = (recoveredValue248 | recoveredValue313);
                                    int recoveredValue315 = recoveredValue314;
                                    recoveredValue339 = (int)(recoveredValue315);
                                    break joinrecoveredValue309;
                                 }
                              } else {
                                 boolean recoveredValue317 = ((java.lang.Object)(recoveredValue307) instanceof com.spire.presentation.packages.sprenh);
                                 if ((recoveredValue317 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprco recoveredValue318 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                                    boolean recoveredValue319 = ((java.lang.Object)(recoveredValue318)).equals((java.lang.Object)(recoveredValue307));
                                    if ((recoveredValue319 ? 1 : 0) != 0) {
                                       recoveredValue339 = (int)(recoveredValue248);
                                       break joinrecoveredValue309;
                                    } else {
                                       int[] recoveredValue321 = com.spire.presentation.packages.spridh.spr_u203C_;
                                       int recoveredValue322 = recoveredValue321[recoveredValue247];
                                       int recoveredValue323 = (recoveredValue248 | recoveredValue322);
                                       int recoveredValue324 = recoveredValue323;
                                       recoveredValue339 = (int)(recoveredValue324);
                                       break joinrecoveredValue309;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprenh recoveredValue326 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue307));
                                    boolean recoveredValue327 = ((com.spire.presentation.packages.sprenh)(recoveredValue326)).spr_u21C6__u2339_();
                                    if ((recoveredValue327 ? 1 : 0) == 0) {
                                       recoveredValue339 = (int)(recoveredValue248);
                                       break joinrecoveredValue309;
                                    } else {
                                       com.spire.presentation.packages.sprenh recoveredValue329 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue307));
                                       com.spire.presentation.packages.sprco recoveredValue330 = ((com.spire.presentation.packages.sprenh)(recoveredValue329)).spr_u2500_();
                                       com.spire.presentation.packages.sprco recoveredValue331 = ((com.spire.presentation.packages.sprvlh)(recoveredValue240)).spr_u258F__u232E_();
                                       boolean recoveredValue332 = ((java.lang.Object)(recoveredValue330)).equals((java.lang.Object)(recoveredValue331));
                                       if ((recoveredValue332 ? 1 : 0) != 0) {
                                          recoveredValue339 = (int)(recoveredValue248);
                                          break joinrecoveredValue309;
                                       } else {
                                          int[] recoveredValue334 = com.spire.presentation.packages.spridh.spr_u203C_;
                                          int recoveredValue335 = recoveredValue334[recoveredValue247];
                                          int recoveredValue336 = (recoveredValue248 | recoveredValue335);
                                          int recoveredValue337 = recoveredValue336;
                                          recoveredValue339 = (int)(recoveredValue337);
                                          break joinrecoveredValue309;
                                       }
                                    }
                                 }
                              }
                              }
                              int recoveredValue340 = recoveredValue247 + (-1);
                              recoveredValue342 = (int)(recoveredValue340);
                     recoveredValue343 = (int)(recoveredValue339);
                              break joinrecoveredValue304;
                           }
                           }
                           int recoveredValue344 = recoveredValue24 + (1);
                           int recoveredValue345 = (int)(recoveredValue342);
                           int recoveredValue346 = (int)(recoveredValue343);
                           int recoveredValue347 = (int)(recoveredValue344);
                           int recoveredValue348 = (int)(recoveredValue344);
                           recoveredValue22 = recoveredValue345;
                           recoveredValue23 = recoveredValue346;
                           recoveredValue24 = recoveredValue347;
                           recoveredValue25 = recoveredValue348;
                           continue looprecoveredValue26;
                        }
                     } else {
                        joinrecoveredValue349: {
                  if (recoveredValue22 == 7) {
                           
                           break joinrecoveredValue349;
                        } else {
                           java.io.OutputStream recoveredValue351 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue351)).write((int)(recoveredValue23));
                           
                           break joinrecoveredValue349;
                        }
                        }
                        java.util.List recoveredValue353 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                        java.util.List recoveredValue354 = recoveredValue353;
                        int recoveredValue355 = 0;
                        int recoveredValue356 = (int)(recoveredValue355);
                        int recoveredValue357 = (int)(0);
                        looprecoveredValue358: while (true) {
                           int recoveredValue359 = ((java.util.List)(recoveredValue354)).size();
                           if (recoveredValue357 >= recoveredValue359) {
                              if (recoveredValue19 == 0) {
                                 java.lang.String recoveredValue360 = "";
                                 java.io.OutputStream recoveredValue361 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                 ((java.io.OutputStream)(recoveredValue361)).flush();
                                 java.lang.String recoveredValue362 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue360));
                                 ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue362));
                                 return;
                              } else {
                                 int recoveredValue363 = recoveredValue356;
                                 java.io.ByteArrayOutputStream recoveredValue365 = new java.io.ByteArrayOutputStream();
                                 java.io.ByteArrayOutputStream recoveredValue366 = recoveredValue365;
                                 int recoveredValue367 = 7;
                                 int recoveredValue368 = 0;
                                 int recoveredValue369 = recoveredValue363;
                                 int recoveredValue370 = (int)(recoveredValue367);
                                 int recoveredValue371 = (int)(recoveredValue368);
                                 int recoveredValue372 = (int)(recoveredValue369);
                                 int recoveredValue373 = (int)(recoveredValue363);
                                 looprecoveredValue374: while (true) {
                                    int recoveredValue375 = ((java.util.List)(recoveredValue354)).size();
                                    if (recoveredValue373 >= recoveredValue375) {
                                       joinrecoveredValue376: {
                                 if (recoveredValue370 == 7) {
                                          
                                          break joinrecoveredValue376;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue366)).write((int)(recoveredValue371));
                                          
                                          break joinrecoveredValue376;
                                       }
                                       }
                                       int recoveredValue379 = ((java.io.ByteArrayOutputStream)(recoveredValue366)).size();
                                       int recoveredValue380 = (recoveredValue379 + 1);
                                       long recoveredValue381 = (long)(recoveredValue380);
                                       this.spr_u251A__u2339_((long)(recoveredValue381));
                                       joinrecoveredValue382: {
                                 if (recoveredValue370 != 7) {
                                          int recoveredValue383 = (recoveredValue370 + 1);
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue383));
                                          
                                          break joinrecoveredValue382;
                                       } else {
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                          
                                          break joinrecoveredValue382;
                                       }
                                       }
                                       byte[] recoveredValue386 = ((java.io.ByteArrayOutputStream)(recoveredValue366)).toByteArray();
                                       ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue386));
                                       int recoveredValue387 = (int)(recoveredValue356);
                                       int recoveredValue388 = (int)(recoveredValue356);
                                       looprecoveredValue389: while (true) {
                                          int recoveredValue390 = ((java.util.List)(recoveredValue354)).size();
                                          if (recoveredValue388 >= recoveredValue390) {
                                             java.lang.String recoveredValue391 = "";
                                             java.io.OutputStream recoveredValue392 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue392)).flush();
                                             java.lang.String recoveredValue393 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue391));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue393));
                                             return;
                                          } else {
                                             int recoveredValue394 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             joinrecoveredValue395: {
                                       if (recoveredValue387 >= recoveredValue394) {
                                                
                                                break joinrecoveredValue395;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue397 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue398 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue387));
                                                boolean recoveredValue399 = ((com.spire.presentation.packages.sprenh)(recoveredValue397)).equals((java.lang.Object)(recoveredValue398));
                                                if ((recoveredValue399 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue395;
                                                } else {
                                                   com.spire.presentation.packages.sprco recoveredValue401 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue387));
                                                   java.lang.Object recoveredValue402 = ((java.util.List)(recoveredValue354)).get((int)(recoveredValue387));
                                                   com.spire.presentation.packages.sprvlh recoveredValue403 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue402));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue401), (com.spire.presentation.packages.sprvlh)(recoveredValue403));
                                                   
                                                   break joinrecoveredValue395;
                                                }
                                             }
                                             }
                                             int recoveredValue405 = recoveredValue387 + (1);
                                             int recoveredValue406 = (int)(recoveredValue405);
                                             int recoveredValue407 = (int)(recoveredValue405);
                                             recoveredValue387 = recoveredValue406;
                                             recoveredValue388 = recoveredValue407;
                                             continue looprecoveredValue389;
                                          }
                                       }
                                    } else {
                                       int recoveredValue413;
                                       int recoveredValue414;
                                       joinrecoveredValue408: {
                                 if (recoveredValue370 >= 0) {
                                          recoveredValue413 = (int)(recoveredValue370);
                                 recoveredValue414 = (int)(recoveredValue371);
                                          break joinrecoveredValue408;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue366)).write((int)(recoveredValue371));
                                          int recoveredValue410 = 7;
                                          int recoveredValue411 = 0;
                                          recoveredValue413 = (int)(recoveredValue410);
                                 recoveredValue414 = (int)(recoveredValue411);
                                          break joinrecoveredValue408;
                                       }
                                       }
                                       int recoveredValue415 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                       int recoveredValue427;
                                       joinrecoveredValue416: {
                                 if (recoveredValue372 >= recoveredValue415) {
                                          recoveredValue427 = (int)(recoveredValue414);
                                          break joinrecoveredValue416;
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue418 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          com.spire.presentation.packages.sprco recoveredValue419 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue372));
                                          boolean recoveredValue420 = ((com.spire.presentation.packages.sprenh)(recoveredValue418)).equals((java.lang.Object)(recoveredValue419));
                                          if ((recoveredValue420 ? 1 : 0) != 0) {
                                             recoveredValue427 = (int)(recoveredValue414);
                                             break joinrecoveredValue416;
                                          } else {
                                             int[] recoveredValue422 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue423 = recoveredValue422[recoveredValue413];
                                             int recoveredValue424 = (recoveredValue414 | recoveredValue423);
                                             int recoveredValue425 = recoveredValue424;
                                             recoveredValue427 = (int)(recoveredValue425);
                                             break joinrecoveredValue416;
                                          }
                                       }
                                       }
                                       int recoveredValue428 = recoveredValue413 + (-1);
                                       int recoveredValue429 = recoveredValue372 + (1);
                                       int recoveredValue430 = (int)(recoveredValue428);
                                       int recoveredValue431 = (int)(recoveredValue427);
                                       int recoveredValue432 = (int)(recoveredValue429);
                                       int recoveredValue433 = (int)(recoveredValue429);
                                       recoveredValue370 = recoveredValue430;
                                       recoveredValue371 = recoveredValue431;
                                       recoveredValue372 = recoveredValue432;
                                       recoveredValue373 = recoveredValue433;
                                       continue looprecoveredValue374;
                                    }
                                 }
                              }
                           } else {
                              java.util.List recoveredValue434 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                              java.lang.Object recoveredValue435 = ((java.util.List)(recoveredValue434)).get((int)(recoveredValue356));
                              com.spire.presentation.packages.sprvlh recoveredValue436 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue435));
                              com.spire.presentation.packages.sprvlh recoveredValue437 = recoveredValue436;
                              com.spire.presentation.packages.sprvhh recoveredValue438 = ((com.spire.presentation.packages.sprvlh)(recoveredValue436)).spr_u2583__u232E_();
                              com.spire.presentation.packages.sprvhh recoveredValue439 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                              if (((java.lang.Object)(recoveredValue438)) != ((java.lang.Object)(recoveredValue439))) {
                                 int recoveredValue440 = ((com.spire.presentation.packages.sprvlh)(recoveredValue437)).spr_u253A__u2339_();
                                 if (recoveredValue440 <= 0) {
                                    com.spire.presentation.packages.sprco recoveredValue441 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue356));
                                    com.spire.presentation.packages.sprco recoveredValue442 = recoveredValue441;
                                    com.spire.presentation.packages.spraj recoveredValue443 = ((com.spire.presentation.packages.sprvlh)(recoveredValue437)).spr_u2159__u2339_();
                                    com.spire.presentation.packages.sprvlh recoveredValue452;
                                    joinrecoveredValue444: {
                              if (recoveredValue443 == null) {
                                       recoveredValue452 = (com.spire.presentation.packages.sprvlh)(recoveredValue437);
                                       break joinrecoveredValue444;
                                    } else {
                                       com.spire.presentation.packages.spraj recoveredValue446 = ((com.spire.presentation.packages.sprvlh)(recoveredValue437)).spr_u2159__u2339_();
                                       com.spire.presentation.packages.sprbmh recoveredValue448 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                       com.spire.presentation.packages.sprvlh recoveredValue449 = ((com.spire.presentation.packages.spraj)(recoveredValue446)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue448));
                                       com.spire.presentation.packages.sprvlh recoveredValue450 = recoveredValue449;
                                       recoveredValue452 = (com.spire.presentation.packages.sprvlh)(recoveredValue450);
                                       break joinrecoveredValue444;
                                    }
                                    }
                                    com.spire.presentation.packages.sprco recoveredValue453 = ((com.spire.presentation.packages.sprvlh)(recoveredValue452)).spr_u258F__u232E_();
                                    joinrecoveredValue454: {
                              if (recoveredValue453 == null) {
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue442), (com.spire.presentation.packages.sprvlh)(recoveredValue452));
                                       
                                       break joinrecoveredValue454;
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue456 = ((com.spire.presentation.packages.sprvlh)(recoveredValue452)).spr_u258F__u232E_();
                                       boolean recoveredValue457 = ((java.lang.Object)(recoveredValue456)).equals((java.lang.Object)(recoveredValue442));
                                       if ((recoveredValue457 ? 1 : 0) == 0) {
                                          ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue442), (com.spire.presentation.packages.sprvlh)(recoveredValue452));
                                          
                                          break joinrecoveredValue454;
                                       } else {
                                          
                                          break joinrecoveredValue454;
                                       }
                                    }
                                    }
                                    int recoveredValue460 = recoveredValue356 + (1);
                                    int recoveredValue461 = (int)(recoveredValue460);
                                    int recoveredValue462 = (int)(recoveredValue460);
                                    recoveredValue356 = recoveredValue461;
                                    recoveredValue357 = recoveredValue462;
                                    continue looprecoveredValue358;
                                 } else {
                                    if (recoveredValue19 == 0) {
                                       java.lang.String recoveredValue463 = "";
                                       java.io.OutputStream recoveredValue464 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                       ((java.io.OutputStream)(recoveredValue464)).flush();
                                       java.lang.String recoveredValue465 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue463));
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue465));
                                       return;
                                    } else {
                                       int recoveredValue466 = recoveredValue356;
                                       java.io.ByteArrayOutputStream recoveredValue468 = new java.io.ByteArrayOutputStream();
                                       java.io.ByteArrayOutputStream recoveredValue469 = recoveredValue468;
                                       int recoveredValue470 = 7;
                                       int recoveredValue471 = 0;
                                       int recoveredValue472 = recoveredValue466;
                                       int recoveredValue473 = (int)(recoveredValue470);
                                       int recoveredValue474 = (int)(recoveredValue471);
                                       int recoveredValue475 = (int)(recoveredValue472);
                                       int recoveredValue476 = (int)(recoveredValue466);
                                       looprecoveredValue477: while (true) {
                                          int recoveredValue478 = ((java.util.List)(recoveredValue354)).size();
                                          if (recoveredValue476 >= recoveredValue478) {
                                             joinrecoveredValue479: {
                                       if (recoveredValue473 == 7) {
                                                
                                                break joinrecoveredValue479;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue469)).write((int)(recoveredValue474));
                                                
                                                break joinrecoveredValue479;
                                             }
                                             }
                                             int recoveredValue482 = ((java.io.ByteArrayOutputStream)(recoveredValue469)).size();
                                             int recoveredValue483 = (recoveredValue482 + 1);
                                             long recoveredValue484 = (long)(recoveredValue483);
                                             this.spr_u251A__u2339_((long)(recoveredValue484));
                                             joinrecoveredValue485: {
                                       if (recoveredValue473 != 7) {
                                                int recoveredValue486 = (recoveredValue473 + 1);
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue486));
                                                
                                                break joinrecoveredValue485;
                                             } else {
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                
                                                break joinrecoveredValue485;
                                             }
                                             }
                                             byte[] recoveredValue489 = ((java.io.ByteArrayOutputStream)(recoveredValue469)).toByteArray();
                                             ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue489));
                                             int recoveredValue490 = (int)(recoveredValue356);
                                             int recoveredValue491 = (int)(recoveredValue356);
                                             looprecoveredValue492: while (true) {
                                                int recoveredValue493 = ((java.util.List)(recoveredValue354)).size();
                                                if (recoveredValue491 >= recoveredValue493) {
                                                   java.lang.String recoveredValue494 = "";
                                                   java.io.OutputStream recoveredValue495 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                   ((java.io.OutputStream)(recoveredValue495)).flush();
                                                   java.lang.String recoveredValue496 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue494));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue496));
                                                   return;
                                                } else {
                                                   int recoveredValue497 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                   joinrecoveredValue498: {
                                             if (recoveredValue490 >= recoveredValue497) {
                                                      
                                                      break joinrecoveredValue498;
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue500 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                      com.spire.presentation.packages.sprco recoveredValue501 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue490));
                                                      boolean recoveredValue502 = ((com.spire.presentation.packages.sprenh)(recoveredValue500)).equals((java.lang.Object)(recoveredValue501));
                                                      if ((recoveredValue502 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue498;
                                                      } else {
                                                         com.spire.presentation.packages.sprco recoveredValue504 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue490));
                                                         java.lang.Object recoveredValue505 = ((java.util.List)(recoveredValue354)).get((int)(recoveredValue490));
                                                         com.spire.presentation.packages.sprvlh recoveredValue506 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue505));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue504), (com.spire.presentation.packages.sprvlh)(recoveredValue506));
                                                         
                                                         break joinrecoveredValue498;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue508 = recoveredValue490 + (1);
                                                   int recoveredValue509 = (int)(recoveredValue508);
                                                   int recoveredValue510 = (int)(recoveredValue508);
                                                   recoveredValue490 = recoveredValue509;
                                                   recoveredValue491 = recoveredValue510;
                                                   continue looprecoveredValue492;
                                                }
                                             }
                                          } else {
                                             int recoveredValue516;
                                             int recoveredValue517;
                                             joinrecoveredValue511: {
                                       if (recoveredValue473 >= 0) {
                                                recoveredValue516 = (int)(recoveredValue473);
                                       recoveredValue517 = (int)(recoveredValue474);
                                                break joinrecoveredValue511;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue469)).write((int)(recoveredValue474));
                                                int recoveredValue513 = 7;
                                                int recoveredValue514 = 0;
                                                recoveredValue516 = (int)(recoveredValue513);
                                       recoveredValue517 = (int)(recoveredValue514);
                                                break joinrecoveredValue511;
                                             }
                                             }
                                             int recoveredValue518 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             int recoveredValue530;
                                             joinrecoveredValue519: {
                                       if (recoveredValue475 >= recoveredValue518) {
                                                recoveredValue530 = (int)(recoveredValue517);
                                                break joinrecoveredValue519;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue521 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue522 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue475));
                                                boolean recoveredValue523 = ((com.spire.presentation.packages.sprenh)(recoveredValue521)).equals((java.lang.Object)(recoveredValue522));
                                                if ((recoveredValue523 ? 1 : 0) != 0) {
                                                   recoveredValue530 = (int)(recoveredValue517);
                                                   break joinrecoveredValue519;
                                                } else {
                                                   int[] recoveredValue525 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                   int recoveredValue526 = recoveredValue525[recoveredValue516];
                                                   int recoveredValue527 = (recoveredValue517 | recoveredValue526);
                                                   int recoveredValue528 = recoveredValue527;
                                                   recoveredValue530 = (int)(recoveredValue528);
                                                   break joinrecoveredValue519;
                                                }
                                             }
                                             }
                                             int recoveredValue531 = recoveredValue516 + (-1);
                                             int recoveredValue532 = recoveredValue475 + (1);
                                             int recoveredValue533 = (int)(recoveredValue531);
                                             int recoveredValue534 = (int)(recoveredValue530);
                                             int recoveredValue535 = (int)(recoveredValue532);
                                             int recoveredValue536 = (int)(recoveredValue532);
                                             recoveredValue473 = recoveredValue533;
                                             recoveredValue474 = recoveredValue534;
                                             recoveredValue475 = recoveredValue535;
                                             recoveredValue476 = recoveredValue536;
                                             continue looprecoveredValue477;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue537 = recoveredValue356 + (1);
                                 int recoveredValue538 = (int)(recoveredValue537);
                                 int recoveredValue539 = (int)(recoveredValue537);
                                 recoveredValue356 = recoveredValue538;
                                 recoveredValue357 = recoveredValue539;
                                 continue looprecoveredValue358;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue540 = recoveredValue24 + (1);
                     int recoveredValue541 = (int)(recoveredValue22);
                     int recoveredValue542 = (int)(recoveredValue23);
                     int recoveredValue543 = (int)(recoveredValue540);
                     int recoveredValue544 = (int)(recoveredValue540);
                     recoveredValue22 = recoveredValue541;
                     recoveredValue23 = recoveredValue542;
                     recoveredValue24 = recoveredValue543;
                     recoveredValue25 = recoveredValue544;
                     continue looprecoveredValue26;
                  }
               }
            }
         } else {
            int recoveredValue545 = 0;
            int recoveredValue546 = (int)(recoveredValue19);
            int recoveredValue547 = (int)(recoveredValue545);
            int recoveredValue548 = (int)(0);
            looprecoveredValue549: while (true) {
               java.util.List recoveredValue550 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
               int recoveredValue551 = ((java.util.List)(recoveredValue550)).size();
               if (recoveredValue548 >= recoveredValue551) {
                  int recoveredValue559;
                  joinrecoveredValue552: {
            if (recoveredValue546 == 0) {
                     recoveredValue559 = (int)(recoveredValue18);
                     break joinrecoveredValue552;
                  } else {
                     int[] recoveredValue554 = com.spire.presentation.packages.spridh.spr_u203C_;
                     int recoveredValue555 = recoveredValue554[recoveredValue17];
                     int recoveredValue556 = (recoveredValue18 | recoveredValue555);
                     int recoveredValue557 = recoveredValue556;
                     recoveredValue559 = (int)(recoveredValue557);
                     break joinrecoveredValue552;
                  }
                  }
                  int recoveredValue560 = recoveredValue17 + (-1);
                  int recoveredValue561 = 0;
                  int recoveredValue562 = (int)(recoveredValue560);
                  int recoveredValue563 = (int)(recoveredValue559);
                  int recoveredValue564 = (int)(recoveredValue561);
                  int recoveredValue565 = (int)(0);
                  looprecoveredValue566: while (true) {
                     java.util.List recoveredValue567 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                     int recoveredValue568 = ((java.util.List)(recoveredValue567)).size();
                     if (recoveredValue565 >= recoveredValue568) {
                        joinrecoveredValue569: {
                  if (recoveredValue562 == 7) {
                           
                           break joinrecoveredValue569;
                        } else {
                           java.io.OutputStream recoveredValue571 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue571)).write((int)(recoveredValue563));
                           
                           break joinrecoveredValue569;
                        }
                        }
                        java.util.List recoveredValue573 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                        java.util.List recoveredValue574 = recoveredValue573;
                        int recoveredValue575 = 0;
                        int recoveredValue576 = (int)(recoveredValue575);
                        int recoveredValue577 = (int)(0);
                        looprecoveredValue578: while (true) {
                           int recoveredValue579 = ((java.util.List)(recoveredValue574)).size();
                           if (recoveredValue577 >= recoveredValue579) {
                              if (recoveredValue546 == 0) {
                                 java.lang.String recoveredValue580 = "";
                                 java.io.OutputStream recoveredValue581 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                 ((java.io.OutputStream)(recoveredValue581)).flush();
                                 java.lang.String recoveredValue582 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue580));
                                 ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue582));
                                 return;
                              } else {
                                 int recoveredValue583 = recoveredValue576;
                                 java.io.ByteArrayOutputStream recoveredValue585 = new java.io.ByteArrayOutputStream();
                                 java.io.ByteArrayOutputStream recoveredValue586 = recoveredValue585;
                                 int recoveredValue587 = 7;
                                 int recoveredValue588 = 0;
                                 int recoveredValue589 = recoveredValue583;
                                 int recoveredValue590 = (int)(recoveredValue587);
                                 int recoveredValue591 = (int)(recoveredValue588);
                                 int recoveredValue592 = (int)(recoveredValue589);
                                 int recoveredValue593 = (int)(recoveredValue583);
                                 looprecoveredValue594: while (true) {
                                    int recoveredValue595 = ((java.util.List)(recoveredValue574)).size();
                                    if (recoveredValue593 >= recoveredValue595) {
                                       joinrecoveredValue596: {
                                 if (recoveredValue590 == 7) {
                                          
                                          break joinrecoveredValue596;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue586)).write((int)(recoveredValue591));
                                          
                                          break joinrecoveredValue596;
                                       }
                                       }
                                       int recoveredValue599 = ((java.io.ByteArrayOutputStream)(recoveredValue586)).size();
                                       int recoveredValue600 = (recoveredValue599 + 1);
                                       long recoveredValue601 = (long)(recoveredValue600);
                                       this.spr_u251A__u2339_((long)(recoveredValue601));
                                       joinrecoveredValue602: {
                                 if (recoveredValue590 != 7) {
                                          int recoveredValue603 = (recoveredValue590 + 1);
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue603));
                                          
                                          break joinrecoveredValue602;
                                       } else {
                                          ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                          
                                          break joinrecoveredValue602;
                                       }
                                       }
                                       byte[] recoveredValue606 = ((java.io.ByteArrayOutputStream)(recoveredValue586)).toByteArray();
                                       ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue606));
                                       int recoveredValue607 = (int)(recoveredValue576);
                                       int recoveredValue608 = (int)(recoveredValue576);
                                       looprecoveredValue609: while (true) {
                                          int recoveredValue610 = ((java.util.List)(recoveredValue574)).size();
                                          if (recoveredValue608 >= recoveredValue610) {
                                             java.lang.String recoveredValue611 = "";
                                             java.io.OutputStream recoveredValue612 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue612)).flush();
                                             java.lang.String recoveredValue613 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue611));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue613));
                                             return;
                                          } else {
                                             int recoveredValue614 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             joinrecoveredValue615: {
                                       if (recoveredValue607 >= recoveredValue614) {
                                                
                                                break joinrecoveredValue615;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue617 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue618 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue607));
                                                boolean recoveredValue619 = ((com.spire.presentation.packages.sprenh)(recoveredValue617)).equals((java.lang.Object)(recoveredValue618));
                                                if ((recoveredValue619 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue615;
                                                } else {
                                                   com.spire.presentation.packages.sprco recoveredValue621 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue607));
                                                   java.lang.Object recoveredValue622 = ((java.util.List)(recoveredValue574)).get((int)(recoveredValue607));
                                                   com.spire.presentation.packages.sprvlh recoveredValue623 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue622));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue621), (com.spire.presentation.packages.sprvlh)(recoveredValue623));
                                                   
                                                   break joinrecoveredValue615;
                                                }
                                             }
                                             }
                                             int recoveredValue625 = recoveredValue607 + (1);
                                             int recoveredValue626 = (int)(recoveredValue625);
                                             int recoveredValue627 = (int)(recoveredValue625);
                                             recoveredValue607 = recoveredValue626;
                                             recoveredValue608 = recoveredValue627;
                                             continue looprecoveredValue609;
                                          }
                                       }
                                    } else {
                                       int recoveredValue633;
                                       int recoveredValue634;
                                       joinrecoveredValue628: {
                                 if (recoveredValue590 >= 0) {
                                          recoveredValue633 = (int)(recoveredValue590);
                                 recoveredValue634 = (int)(recoveredValue591);
                                          break joinrecoveredValue628;
                                       } else {
                                          ((java.io.ByteArrayOutputStream)(recoveredValue586)).write((int)(recoveredValue591));
                                          int recoveredValue630 = 7;
                                          int recoveredValue631 = 0;
                                          recoveredValue633 = (int)(recoveredValue630);
                                 recoveredValue634 = (int)(recoveredValue631);
                                          break joinrecoveredValue628;
                                       }
                                       }
                                       int recoveredValue635 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                       int recoveredValue647;
                                       joinrecoveredValue636: {
                                 if (recoveredValue592 >= recoveredValue635) {
                                          recoveredValue647 = (int)(recoveredValue634);
                                          break joinrecoveredValue636;
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue638 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          com.spire.presentation.packages.sprco recoveredValue639 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue592));
                                          boolean recoveredValue640 = ((com.spire.presentation.packages.sprenh)(recoveredValue638)).equals((java.lang.Object)(recoveredValue639));
                                          if ((recoveredValue640 ? 1 : 0) != 0) {
                                             recoveredValue647 = (int)(recoveredValue634);
                                             break joinrecoveredValue636;
                                          } else {
                                             int[] recoveredValue642 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue643 = recoveredValue642[recoveredValue633];
                                             int recoveredValue644 = (recoveredValue634 | recoveredValue643);
                                             int recoveredValue645 = recoveredValue644;
                                             recoveredValue647 = (int)(recoveredValue645);
                                             break joinrecoveredValue636;
                                          }
                                       }
                                       }
                                       int recoveredValue648 = recoveredValue633 + (-1);
                                       int recoveredValue649 = recoveredValue592 + (1);
                                       int recoveredValue650 = (int)(recoveredValue648);
                                       int recoveredValue651 = (int)(recoveredValue647);
                                       int recoveredValue652 = (int)(recoveredValue649);
                                       int recoveredValue653 = (int)(recoveredValue649);
                                       recoveredValue590 = recoveredValue650;
                                       recoveredValue591 = recoveredValue651;
                                       recoveredValue592 = recoveredValue652;
                                       recoveredValue593 = recoveredValue653;
                                       continue looprecoveredValue594;
                                    }
                                 }
                              }
                           } else {
                              java.util.List recoveredValue654 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                              java.lang.Object recoveredValue655 = ((java.util.List)(recoveredValue654)).get((int)(recoveredValue576));
                              com.spire.presentation.packages.sprvlh recoveredValue656 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue655));
                              com.spire.presentation.packages.sprvlh recoveredValue657 = recoveredValue656;
                              com.spire.presentation.packages.sprvhh recoveredValue658 = ((com.spire.presentation.packages.sprvlh)(recoveredValue656)).spr_u2583__u232E_();
                              com.spire.presentation.packages.sprvhh recoveredValue659 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                              if (((java.lang.Object)(recoveredValue658)) != ((java.lang.Object)(recoveredValue659))) {
                                 int recoveredValue660 = ((com.spire.presentation.packages.sprvlh)(recoveredValue657)).spr_u253A__u2339_();
                                 if (recoveredValue660 <= 0) {
                                    com.spire.presentation.packages.sprco recoveredValue661 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue576));
                                    com.spire.presentation.packages.sprco recoveredValue662 = recoveredValue661;
                                    com.spire.presentation.packages.spraj recoveredValue663 = ((com.spire.presentation.packages.sprvlh)(recoveredValue657)).spr_u2159__u2339_();
                                    com.spire.presentation.packages.sprvlh recoveredValue672;
                                    joinrecoveredValue664: {
                              if (recoveredValue663 == null) {
                                       recoveredValue672 = (com.spire.presentation.packages.sprvlh)(recoveredValue657);
                                       break joinrecoveredValue664;
                                    } else {
                                       com.spire.presentation.packages.spraj recoveredValue666 = ((com.spire.presentation.packages.sprvlh)(recoveredValue657)).spr_u2159__u2339_();
                                       com.spire.presentation.packages.sprbmh recoveredValue668 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                       com.spire.presentation.packages.sprvlh recoveredValue669 = ((com.spire.presentation.packages.spraj)(recoveredValue666)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue668));
                                       com.spire.presentation.packages.sprvlh recoveredValue670 = recoveredValue669;
                                       recoveredValue672 = (com.spire.presentation.packages.sprvlh)(recoveredValue670);
                                       break joinrecoveredValue664;
                                    }
                                    }
                                    com.spire.presentation.packages.sprco recoveredValue673 = ((com.spire.presentation.packages.sprvlh)(recoveredValue672)).spr_u258F__u232E_();
                                    joinrecoveredValue674: {
                              if (recoveredValue673 == null) {
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue662), (com.spire.presentation.packages.sprvlh)(recoveredValue672));
                                       
                                       break joinrecoveredValue674;
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue676 = ((com.spire.presentation.packages.sprvlh)(recoveredValue672)).spr_u258F__u232E_();
                                       boolean recoveredValue677 = ((java.lang.Object)(recoveredValue676)).equals((java.lang.Object)(recoveredValue662));
                                       if ((recoveredValue677 ? 1 : 0) == 0) {
                                          ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue662), (com.spire.presentation.packages.sprvlh)(recoveredValue672));
                                          
                                          break joinrecoveredValue674;
                                       } else {
                                          
                                          break joinrecoveredValue674;
                                       }
                                    }
                                    }
                                    int recoveredValue680 = recoveredValue576 + (1);
                                    int recoveredValue681 = (int)(recoveredValue680);
                                    int recoveredValue682 = (int)(recoveredValue680);
                                    recoveredValue576 = recoveredValue681;
                                    recoveredValue577 = recoveredValue682;
                                    continue looprecoveredValue578;
                                 } else {
                                    if (recoveredValue546 == 0) {
                                       java.lang.String recoveredValue683 = "";
                                       java.io.OutputStream recoveredValue684 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                       ((java.io.OutputStream)(recoveredValue684)).flush();
                                       java.lang.String recoveredValue685 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue683));
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue685));
                                       return;
                                    } else {
                                       int recoveredValue686 = recoveredValue576;
                                       java.io.ByteArrayOutputStream recoveredValue688 = new java.io.ByteArrayOutputStream();
                                       java.io.ByteArrayOutputStream recoveredValue689 = recoveredValue688;
                                       int recoveredValue690 = 7;
                                       int recoveredValue691 = 0;
                                       int recoveredValue692 = recoveredValue686;
                                       int recoveredValue693 = (int)(recoveredValue690);
                                       int recoveredValue694 = (int)(recoveredValue691);
                                       int recoveredValue695 = (int)(recoveredValue692);
                                       int recoveredValue696 = (int)(recoveredValue686);
                                       looprecoveredValue697: while (true) {
                                          int recoveredValue698 = ((java.util.List)(recoveredValue574)).size();
                                          if (recoveredValue696 >= recoveredValue698) {
                                             joinrecoveredValue699: {
                                       if (recoveredValue693 == 7) {
                                                
                                                break joinrecoveredValue699;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue689)).write((int)(recoveredValue694));
                                                
                                                break joinrecoveredValue699;
                                             }
                                             }
                                             int recoveredValue702 = ((java.io.ByteArrayOutputStream)(recoveredValue689)).size();
                                             int recoveredValue703 = (recoveredValue702 + 1);
                                             long recoveredValue704 = (long)(recoveredValue703);
                                             this.spr_u251A__u2339_((long)(recoveredValue704));
                                             joinrecoveredValue705: {
                                       if (recoveredValue693 != 7) {
                                                int recoveredValue706 = (recoveredValue693 + 1);
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue706));
                                                
                                                break joinrecoveredValue705;
                                             } else {
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                
                                                break joinrecoveredValue705;
                                             }
                                             }
                                             byte[] recoveredValue709 = ((java.io.ByteArrayOutputStream)(recoveredValue689)).toByteArray();
                                             ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue709));
                                             int recoveredValue710 = (int)(recoveredValue576);
                                             int recoveredValue711 = (int)(recoveredValue576);
                                             looprecoveredValue712: while (true) {
                                                int recoveredValue713 = ((java.util.List)(recoveredValue574)).size();
                                                if (recoveredValue711 >= recoveredValue713) {
                                                   java.lang.String recoveredValue714 = "";
                                                   java.io.OutputStream recoveredValue715 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                   ((java.io.OutputStream)(recoveredValue715)).flush();
                                                   java.lang.String recoveredValue716 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue714));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue716));
                                                   return;
                                                } else {
                                                   int recoveredValue717 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                   joinrecoveredValue718: {
                                             if (recoveredValue710 >= recoveredValue717) {
                                                      
                                                      break joinrecoveredValue718;
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue720 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                      com.spire.presentation.packages.sprco recoveredValue721 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue710));
                                                      boolean recoveredValue722 = ((com.spire.presentation.packages.sprenh)(recoveredValue720)).equals((java.lang.Object)(recoveredValue721));
                                                      if ((recoveredValue722 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue718;
                                                      } else {
                                                         com.spire.presentation.packages.sprco recoveredValue724 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue710));
                                                         java.lang.Object recoveredValue725 = ((java.util.List)(recoveredValue574)).get((int)(recoveredValue710));
                                                         com.spire.presentation.packages.sprvlh recoveredValue726 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue725));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue724), (com.spire.presentation.packages.sprvlh)(recoveredValue726));
                                                         
                                                         break joinrecoveredValue718;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue728 = recoveredValue710 + (1);
                                                   int recoveredValue729 = (int)(recoveredValue728);
                                                   int recoveredValue730 = (int)(recoveredValue728);
                                                   recoveredValue710 = recoveredValue729;
                                                   recoveredValue711 = recoveredValue730;
                                                   continue looprecoveredValue712;
                                                }
                                             }
                                          } else {
                                             int recoveredValue736;
                                             int recoveredValue737;
                                             joinrecoveredValue731: {
                                       if (recoveredValue693 >= 0) {
                                                recoveredValue736 = (int)(recoveredValue693);
                                       recoveredValue737 = (int)(recoveredValue694);
                                                break joinrecoveredValue731;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue689)).write((int)(recoveredValue694));
                                                int recoveredValue733 = 7;
                                                int recoveredValue734 = 0;
                                                recoveredValue736 = (int)(recoveredValue733);
                                       recoveredValue737 = (int)(recoveredValue734);
                                                break joinrecoveredValue731;
                                             }
                                             }
                                             int recoveredValue738 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             int recoveredValue750;
                                             joinrecoveredValue739: {
                                       if (recoveredValue695 >= recoveredValue738) {
                                                recoveredValue750 = (int)(recoveredValue737);
                                                break joinrecoveredValue739;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue741 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue742 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue695));
                                                boolean recoveredValue743 = ((com.spire.presentation.packages.sprenh)(recoveredValue741)).equals((java.lang.Object)(recoveredValue742));
                                                if ((recoveredValue743 ? 1 : 0) != 0) {
                                                   recoveredValue750 = (int)(recoveredValue737);
                                                   break joinrecoveredValue739;
                                                } else {
                                                   int[] recoveredValue745 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                   int recoveredValue746 = recoveredValue745[recoveredValue736];
                                                   int recoveredValue747 = (recoveredValue737 | recoveredValue746);
                                                   int recoveredValue748 = recoveredValue747;
                                                   recoveredValue750 = (int)(recoveredValue748);
                                                   break joinrecoveredValue739;
                                                }
                                             }
                                             }
                                             int recoveredValue751 = recoveredValue736 + (-1);
                                             int recoveredValue752 = recoveredValue695 + (1);
                                             int recoveredValue753 = (int)(recoveredValue751);
                                             int recoveredValue754 = (int)(recoveredValue750);
                                             int recoveredValue755 = (int)(recoveredValue752);
                                             int recoveredValue756 = (int)(recoveredValue752);
                                             recoveredValue693 = recoveredValue753;
                                             recoveredValue694 = recoveredValue754;
                                             recoveredValue695 = recoveredValue755;
                                             recoveredValue696 = recoveredValue756;
                                             continue looprecoveredValue697;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue757 = recoveredValue576 + (1);
                                 int recoveredValue758 = (int)(recoveredValue757);
                                 int recoveredValue759 = (int)(recoveredValue757);
                                 recoveredValue576 = recoveredValue758;
                                 recoveredValue577 = recoveredValue759;
                                 continue looprecoveredValue578;
                              }
                           }
                        }
                     } else {
                        java.util.List recoveredValue760 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue761 = ((java.util.List)(recoveredValue760)).get((int)(recoveredValue564));
                        com.spire.presentation.packages.sprvlh recoveredValue762 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue761));
                        com.spire.presentation.packages.sprvlh recoveredValue763 = recoveredValue762;
                        com.spire.presentation.packages.sprvhh recoveredValue764 = ((com.spire.presentation.packages.sprvlh)(recoveredValue762)).spr_u2583__u232E_();
                        com.spire.presentation.packages.sprvhh recoveredValue765 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                        if (((java.lang.Object)(recoveredValue764)) != ((java.lang.Object)(recoveredValue765))) {
                           int recoveredValue766 = ((com.spire.presentation.packages.sprvlh)(recoveredValue763)).spr_u253A__u2339_();
                           if (recoveredValue766 <= 0) {
                              com.spire.presentation.packages.sprvlh recoveredValue767 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue763), (com.spire.presentation.packages.sprvlh)(arg1));
                              com.spire.presentation.packages.sprvlh recoveredValue768 = recoveredValue767;
                              com.spire.presentation.packages.spraj recoveredValue769 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                              com.spire.presentation.packages.sprvlh recoveredValue780;
                              joinrecoveredValue770: {
                        if (recoveredValue769 == null) {
                                 recoveredValue780 = (com.spire.presentation.packages.sprvlh)(recoveredValue768);
                                 break joinrecoveredValue770;
                              } else {
                                 com.spire.presentation.packages.spraj recoveredValue772 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                                 com.spire.presentation.packages.sprbmh recoveredValue774 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                 com.spire.presentation.packages.sprvlh recoveredValue775 = ((com.spire.presentation.packages.spraj)(recoveredValue772)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue774));
                                 com.spire.presentation.packages.sprvlh recoveredValue776 = recoveredValue775;
                                 com.spire.presentation.packages.sprvlh recoveredValue777 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue775), (com.spire.presentation.packages.sprvlh)(arg1));
                                 com.spire.presentation.packages.sprvlh recoveredValue778 = recoveredValue777;
                                 recoveredValue780 = (com.spire.presentation.packages.sprvlh)(recoveredValue778);
                                 break joinrecoveredValue770;
                              }
                              }
                              int recoveredValue787;
                              int recoveredValue788;
                              joinrecoveredValue781: {
                        if (recoveredValue562 >= 0) {
                                 recoveredValue787 = (int)(recoveredValue562);
                        recoveredValue788 = (int)(recoveredValue563);
                                 break joinrecoveredValue781;
                              } else {
                                 java.io.OutputStream recoveredValue783 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                 ((java.io.OutputStream)(recoveredValue783)).write((int)(recoveredValue563));
                                 int recoveredValue784 = 7;
                                 int recoveredValue785 = 0;
                                 recoveredValue787 = (int)(recoveredValue784);
                        recoveredValue788 = (int)(recoveredValue785);
                                 break joinrecoveredValue781;
                              }
                              }
                              com.spire.presentation.packages.sprco recoveredValue789 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue564));
                              com.spire.presentation.packages.sprco recoveredValue790 = recoveredValue789;
                              boolean recoveredValue791 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u2546__u222B_();
                              if ((recoveredValue791 ? 1 : 0) == 0) {
                                 boolean recoveredValue792 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u2546__u222B_();
                                 int recoveredValue831;
                                 int recoveredValue832;
                                 joinrecoveredValue793: {
                           if ((recoveredValue792 ? 1 : 0) != 0) {
                                    recoveredValue831 = (int)(recoveredValue787);
                           recoveredValue832 = (int)(recoveredValue788);
                                    break joinrecoveredValue793;
                                 } else {
                                    com.spire.presentation.packages.sprco recoveredValue795 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue564));
                                    com.spire.presentation.packages.sprco recoveredValue796 = recoveredValue795;
                                    com.spire.presentation.packages.sprco recoveredValue797 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                    int recoveredValue828;
                                    joinrecoveredValue798: {
                              if (recoveredValue797 == null) {
                                       com.spire.presentation.packages.sprenh recoveredValue799 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                       if (((java.lang.Object)(recoveredValue790)) == ((java.lang.Object)(recoveredValue799))) {
                                          recoveredValue828 = (int)(recoveredValue788);
                                          break joinrecoveredValue798;
                                       } else {
                                          int[] recoveredValue801 = com.spire.presentation.packages.spridh.spr_u203C_;
                                          int recoveredValue802 = recoveredValue801[recoveredValue787];
                                          int recoveredValue803 = (recoveredValue788 | recoveredValue802);
                                          int recoveredValue804 = recoveredValue803;
                                          recoveredValue828 = (int)(recoveredValue804);
                                          break joinrecoveredValue798;
                                       }
                                    } else {
                                       boolean recoveredValue806 = ((java.lang.Object)(recoveredValue796) instanceof com.spire.presentation.packages.sprenh);
                                       if ((recoveredValue806 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprco recoveredValue807 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                          boolean recoveredValue808 = ((java.lang.Object)(recoveredValue807)).equals((java.lang.Object)(recoveredValue796));
                                          if ((recoveredValue808 ? 1 : 0) != 0) {
                                             recoveredValue828 = (int)(recoveredValue788);
                                             break joinrecoveredValue798;
                                          } else {
                                             int[] recoveredValue810 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue811 = recoveredValue810[recoveredValue787];
                                             int recoveredValue812 = (recoveredValue788 | recoveredValue811);
                                             int recoveredValue813 = recoveredValue812;
                                             recoveredValue828 = (int)(recoveredValue813);
                                             break joinrecoveredValue798;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue815 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue796));
                                          boolean recoveredValue816 = ((com.spire.presentation.packages.sprenh)(recoveredValue815)).spr_u21C6__u2339_();
                                          if ((recoveredValue816 ? 1 : 0) == 0) {
                                             recoveredValue828 = (int)(recoveredValue788);
                                             break joinrecoveredValue798;
                                          } else {
                                             com.spire.presentation.packages.sprenh recoveredValue818 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue796));
                                             com.spire.presentation.packages.sprco recoveredValue819 = ((com.spire.presentation.packages.sprenh)(recoveredValue818)).spr_u2500_();
                                             com.spire.presentation.packages.sprco recoveredValue820 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                             boolean recoveredValue821 = ((java.lang.Object)(recoveredValue819)).equals((java.lang.Object)(recoveredValue820));
                                             if ((recoveredValue821 ? 1 : 0) != 0) {
                                                recoveredValue828 = (int)(recoveredValue788);
                                                break joinrecoveredValue798;
                                             } else {
                                                int[] recoveredValue823 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                int recoveredValue824 = recoveredValue823[recoveredValue787];
                                                int recoveredValue825 = (recoveredValue788 | recoveredValue824);
                                                int recoveredValue826 = recoveredValue825;
                                                recoveredValue828 = (int)(recoveredValue826);
                                                break joinrecoveredValue798;
                                             }
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue829 = recoveredValue787 + (-1);
                                    recoveredValue831 = (int)(recoveredValue829);
                           recoveredValue832 = (int)(recoveredValue828);
                                    break joinrecoveredValue793;
                                 }
                                 }
                                 int recoveredValue833 = recoveredValue564 + (1);
                                 int recoveredValue834 = (int)(recoveredValue831);
                                 int recoveredValue835 = (int)(recoveredValue832);
                                 int recoveredValue836 = (int)(recoveredValue833);
                                 int recoveredValue837 = (int)(recoveredValue833);
                                 recoveredValue562 = recoveredValue834;
                                 recoveredValue563 = recoveredValue835;
                                 recoveredValue564 = recoveredValue836;
                                 recoveredValue565 = recoveredValue837;
                                 continue looprecoveredValue566;
                              } else {
                                 boolean recoveredValue838 = ((java.lang.Object)(recoveredValue790) instanceof com.spire.presentation.packages.sprenh);
                                 if (!((recoveredValue838 ? 1 : 0) == 0)) {
                                    java.lang.IllegalStateException recoveredValue842 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("|qnvsg=`xbhvspx3x\u007fx~x}i3i{|g=zn3ovlftaxw=qd3rvo3yv{zszizr}"))))));
                                    throw recoveredValue842;
                                 }
                                 boolean recoveredValue843 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u2546__u222B_();
                                 int recoveredValue882;
                                 int recoveredValue883;
                                 joinrecoveredValue844: {
                           if ((recoveredValue843 ? 1 : 0) != 0) {
                                    recoveredValue882 = (int)(recoveredValue787);
                           recoveredValue883 = (int)(recoveredValue788);
                                    break joinrecoveredValue844;
                                 } else {
                                    com.spire.presentation.packages.sprco recoveredValue846 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue564));
                                    com.spire.presentation.packages.sprco recoveredValue847 = recoveredValue846;
                                    com.spire.presentation.packages.sprco recoveredValue848 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                    int recoveredValue879;
                                    joinrecoveredValue849: {
                              if (recoveredValue848 == null) {
                                       com.spire.presentation.packages.sprenh recoveredValue850 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                       if (((java.lang.Object)(recoveredValue790)) == ((java.lang.Object)(recoveredValue850))) {
                                          recoveredValue879 = (int)(recoveredValue788);
                                          break joinrecoveredValue849;
                                       } else {
                                          int[] recoveredValue852 = com.spire.presentation.packages.spridh.spr_u203C_;
                                          int recoveredValue853 = recoveredValue852[recoveredValue787];
                                          int recoveredValue854 = (recoveredValue788 | recoveredValue853);
                                          int recoveredValue855 = recoveredValue854;
                                          recoveredValue879 = (int)(recoveredValue855);
                                          break joinrecoveredValue849;
                                       }
                                    } else {
                                       boolean recoveredValue857 = ((java.lang.Object)(recoveredValue847) instanceof com.spire.presentation.packages.sprenh);
                                       if ((recoveredValue857 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprco recoveredValue858 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                          boolean recoveredValue859 = ((java.lang.Object)(recoveredValue858)).equals((java.lang.Object)(recoveredValue847));
                                          if ((recoveredValue859 ? 1 : 0) != 0) {
                                             recoveredValue879 = (int)(recoveredValue788);
                                             break joinrecoveredValue849;
                                          } else {
                                             int[] recoveredValue861 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue862 = recoveredValue861[recoveredValue787];
                                             int recoveredValue863 = (recoveredValue788 | recoveredValue862);
                                             int recoveredValue864 = recoveredValue863;
                                             recoveredValue879 = (int)(recoveredValue864);
                                             break joinrecoveredValue849;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprenh recoveredValue866 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue847));
                                          boolean recoveredValue867 = ((com.spire.presentation.packages.sprenh)(recoveredValue866)).spr_u21C6__u2339_();
                                          if ((recoveredValue867 ? 1 : 0) == 0) {
                                             recoveredValue879 = (int)(recoveredValue788);
                                             break joinrecoveredValue849;
                                          } else {
                                             com.spire.presentation.packages.sprenh recoveredValue869 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue847));
                                             com.spire.presentation.packages.sprco recoveredValue870 = ((com.spire.presentation.packages.sprenh)(recoveredValue869)).spr_u2500_();
                                             com.spire.presentation.packages.sprco recoveredValue871 = ((com.spire.presentation.packages.sprvlh)(recoveredValue780)).spr_u258F__u232E_();
                                             boolean recoveredValue872 = ((java.lang.Object)(recoveredValue870)).equals((java.lang.Object)(recoveredValue871));
                                             if ((recoveredValue872 ? 1 : 0) != 0) {
                                                recoveredValue879 = (int)(recoveredValue788);
                                                break joinrecoveredValue849;
                                             } else {
                                                int[] recoveredValue874 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                int recoveredValue875 = recoveredValue874[recoveredValue787];
                                                int recoveredValue876 = (recoveredValue788 | recoveredValue875);
                                                int recoveredValue877 = recoveredValue876;
                                                recoveredValue879 = (int)(recoveredValue877);
                                                break joinrecoveredValue849;
                                             }
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue880 = recoveredValue787 + (-1);
                                    recoveredValue882 = (int)(recoveredValue880);
                           recoveredValue883 = (int)(recoveredValue879);
                                    break joinrecoveredValue844;
                                 }
                                 }
                                 int recoveredValue884 = recoveredValue564 + (1);
                                 int recoveredValue885 = (int)(recoveredValue882);
                                 int recoveredValue886 = (int)(recoveredValue883);
                                 int recoveredValue887 = (int)(recoveredValue884);
                                 int recoveredValue888 = (int)(recoveredValue884);
                                 recoveredValue562 = recoveredValue885;
                                 recoveredValue563 = recoveredValue886;
                                 recoveredValue564 = recoveredValue887;
                                 recoveredValue565 = recoveredValue888;
                                 continue looprecoveredValue566;
                              }
                           } else {
                              joinrecoveredValue889: {
                        if (recoveredValue562 == 7) {
                                 
                                 break joinrecoveredValue889;
                              } else {
                                 java.io.OutputStream recoveredValue891 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                 ((java.io.OutputStream)(recoveredValue891)).write((int)(recoveredValue563));
                                 
                                 break joinrecoveredValue889;
                              }
                              }
                              java.util.List recoveredValue893 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                              java.util.List recoveredValue894 = recoveredValue893;
                              int recoveredValue895 = 0;
                              int recoveredValue896 = (int)(recoveredValue895);
                              int recoveredValue897 = (int)(0);
                              looprecoveredValue898: while (true) {
                                 int recoveredValue899 = ((java.util.List)(recoveredValue894)).size();
                                 if (recoveredValue897 >= recoveredValue899) {
                                    if (recoveredValue546 == 0) {
                                       java.lang.String recoveredValue900 = "";
                                       java.io.OutputStream recoveredValue901 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                       ((java.io.OutputStream)(recoveredValue901)).flush();
                                       java.lang.String recoveredValue902 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue900));
                                       ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue902));
                                       return;
                                    } else {
                                       int recoveredValue903 = recoveredValue896;
                                       java.io.ByteArrayOutputStream recoveredValue905 = new java.io.ByteArrayOutputStream();
                                       java.io.ByteArrayOutputStream recoveredValue906 = recoveredValue905;
                                       int recoveredValue907 = 7;
                                       int recoveredValue908 = 0;
                                       int recoveredValue909 = recoveredValue903;
                                       int recoveredValue910 = (int)(recoveredValue907);
                                       int recoveredValue911 = (int)(recoveredValue908);
                                       int recoveredValue912 = (int)(recoveredValue909);
                                       int recoveredValue913 = (int)(recoveredValue903);
                                       looprecoveredValue914: while (true) {
                                          int recoveredValue915 = ((java.util.List)(recoveredValue894)).size();
                                          if (recoveredValue913 >= recoveredValue915) {
                                             joinrecoveredValue916: {
                                       if (recoveredValue910 == 7) {
                                                
                                                break joinrecoveredValue916;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue906)).write((int)(recoveredValue911));
                                                
                                                break joinrecoveredValue916;
                                             }
                                             }
                                             int recoveredValue919 = ((java.io.ByteArrayOutputStream)(recoveredValue906)).size();
                                             int recoveredValue920 = (recoveredValue919 + 1);
                                             long recoveredValue921 = (long)(recoveredValue920);
                                             this.spr_u251A__u2339_((long)(recoveredValue921));
                                             joinrecoveredValue922: {
                                       if (recoveredValue910 != 7) {
                                                int recoveredValue923 = (recoveredValue910 + 1);
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue923));
                                                
                                                break joinrecoveredValue922;
                                             } else {
                                                ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                
                                                break joinrecoveredValue922;
                                             }
                                             }
                                             byte[] recoveredValue926 = ((java.io.ByteArrayOutputStream)(recoveredValue906)).toByteArray();
                                             ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue926));
                                             int recoveredValue927 = (int)(recoveredValue896);
                                             int recoveredValue928 = (int)(recoveredValue896);
                                             looprecoveredValue929: while (true) {
                                                int recoveredValue930 = ((java.util.List)(recoveredValue894)).size();
                                                if (recoveredValue928 >= recoveredValue930) {
                                                   java.lang.String recoveredValue931 = "";
                                                   java.io.OutputStream recoveredValue932 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                   ((java.io.OutputStream)(recoveredValue932)).flush();
                                                   java.lang.String recoveredValue933 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue931));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue933));
                                                   return;
                                                } else {
                                                   int recoveredValue934 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                   joinrecoveredValue935: {
                                             if (recoveredValue927 >= recoveredValue934) {
                                                      
                                                      break joinrecoveredValue935;
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue937 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                      com.spire.presentation.packages.sprco recoveredValue938 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue927));
                                                      boolean recoveredValue939 = ((com.spire.presentation.packages.sprenh)(recoveredValue937)).equals((java.lang.Object)(recoveredValue938));
                                                      if ((recoveredValue939 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue935;
                                                      } else {
                                                         com.spire.presentation.packages.sprco recoveredValue941 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue927));
                                                         java.lang.Object recoveredValue942 = ((java.util.List)(recoveredValue894)).get((int)(recoveredValue927));
                                                         com.spire.presentation.packages.sprvlh recoveredValue943 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue942));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue941), (com.spire.presentation.packages.sprvlh)(recoveredValue943));
                                                         
                                                         break joinrecoveredValue935;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue945 = recoveredValue927 + (1);
                                                   int recoveredValue946 = (int)(recoveredValue945);
                                                   int recoveredValue947 = (int)(recoveredValue945);
                                                   recoveredValue927 = recoveredValue946;
                                                   recoveredValue928 = recoveredValue947;
                                                   continue looprecoveredValue929;
                                                }
                                             }
                                          } else {
                                             int recoveredValue953;
                                             int recoveredValue954;
                                             joinrecoveredValue948: {
                                       if (recoveredValue910 >= 0) {
                                                recoveredValue953 = (int)(recoveredValue910);
                                       recoveredValue954 = (int)(recoveredValue911);
                                                break joinrecoveredValue948;
                                             } else {
                                                ((java.io.ByteArrayOutputStream)(recoveredValue906)).write((int)(recoveredValue911));
                                                int recoveredValue950 = 7;
                                                int recoveredValue951 = 0;
                                                recoveredValue953 = (int)(recoveredValue950);
                                       recoveredValue954 = (int)(recoveredValue951);
                                                break joinrecoveredValue948;
                                             }
                                             }
                                             int recoveredValue955 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                             int recoveredValue967;
                                             joinrecoveredValue956: {
                                       if (recoveredValue912 >= recoveredValue955) {
                                                recoveredValue967 = (int)(recoveredValue954);
                                                break joinrecoveredValue956;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue958 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                com.spire.presentation.packages.sprco recoveredValue959 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue912));
                                                boolean recoveredValue960 = ((com.spire.presentation.packages.sprenh)(recoveredValue958)).equals((java.lang.Object)(recoveredValue959));
                                                if ((recoveredValue960 ? 1 : 0) != 0) {
                                                   recoveredValue967 = (int)(recoveredValue954);
                                                   break joinrecoveredValue956;
                                                } else {
                                                   int[] recoveredValue962 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                   int recoveredValue963 = recoveredValue962[recoveredValue953];
                                                   int recoveredValue964 = (recoveredValue954 | recoveredValue963);
                                                   int recoveredValue965 = recoveredValue964;
                                                   recoveredValue967 = (int)(recoveredValue965);
                                                   break joinrecoveredValue956;
                                                }
                                             }
                                             }
                                             int recoveredValue968 = recoveredValue953 + (-1);
                                             int recoveredValue969 = recoveredValue912 + (1);
                                             int recoveredValue970 = (int)(recoveredValue968);
                                             int recoveredValue971 = (int)(recoveredValue967);
                                             int recoveredValue972 = (int)(recoveredValue969);
                                             int recoveredValue973 = (int)(recoveredValue969);
                                             recoveredValue910 = recoveredValue970;
                                             recoveredValue911 = recoveredValue971;
                                             recoveredValue912 = recoveredValue972;
                                             recoveredValue913 = recoveredValue973;
                                             continue looprecoveredValue914;
                                          }
                                       }
                                    }
                                 } else {
                                    java.util.List recoveredValue974 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                    java.lang.Object recoveredValue975 = ((java.util.List)(recoveredValue974)).get((int)(recoveredValue896));
                                    com.spire.presentation.packages.sprvlh recoveredValue976 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue975));
                                    com.spire.presentation.packages.sprvlh recoveredValue977 = recoveredValue976;
                                    com.spire.presentation.packages.sprvhh recoveredValue978 = ((com.spire.presentation.packages.sprvlh)(recoveredValue976)).spr_u2583__u232E_();
                                    com.spire.presentation.packages.sprvhh recoveredValue979 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                    if (((java.lang.Object)(recoveredValue978)) != ((java.lang.Object)(recoveredValue979))) {
                                       int recoveredValue980 = ((com.spire.presentation.packages.sprvlh)(recoveredValue977)).spr_u253A__u2339_();
                                       if (recoveredValue980 <= 0) {
                                          com.spire.presentation.packages.sprco recoveredValue981 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue896));
                                          com.spire.presentation.packages.sprco recoveredValue982 = recoveredValue981;
                                          com.spire.presentation.packages.spraj recoveredValue983 = ((com.spire.presentation.packages.sprvlh)(recoveredValue977)).spr_u2159__u2339_();
                                          com.spire.presentation.packages.sprvlh recoveredValue992;
                                          joinrecoveredValue984: {
                                    if (recoveredValue983 == null) {
                                             recoveredValue992 = (com.spire.presentation.packages.sprvlh)(recoveredValue977);
                                             break joinrecoveredValue984;
                                          } else {
                                             com.spire.presentation.packages.spraj recoveredValue986 = ((com.spire.presentation.packages.sprvlh)(recoveredValue977)).spr_u2159__u2339_();
                                             com.spire.presentation.packages.sprbmh recoveredValue988 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                             com.spire.presentation.packages.sprvlh recoveredValue989 = ((com.spire.presentation.packages.spraj)(recoveredValue986)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue988));
                                             com.spire.presentation.packages.sprvlh recoveredValue990 = recoveredValue989;
                                             recoveredValue992 = (com.spire.presentation.packages.sprvlh)(recoveredValue990);
                                             break joinrecoveredValue984;
                                          }
                                          }
                                          com.spire.presentation.packages.sprco recoveredValue993 = ((com.spire.presentation.packages.sprvlh)(recoveredValue992)).spr_u258F__u232E_();
                                          joinrecoveredValue994: {
                                    if (recoveredValue993 == null) {
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue982), (com.spire.presentation.packages.sprvlh)(recoveredValue992));
                                             
                                             break joinrecoveredValue994;
                                          } else {
                                             com.spire.presentation.packages.sprco recoveredValue996 = ((com.spire.presentation.packages.sprvlh)(recoveredValue992)).spr_u258F__u232E_();
                                             boolean recoveredValue997 = ((java.lang.Object)(recoveredValue996)).equals((java.lang.Object)(recoveredValue982));
                                             if ((recoveredValue997 ? 1 : 0) == 0) {
                                                ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue982), (com.spire.presentation.packages.sprvlh)(recoveredValue992));
                                                
                                                break joinrecoveredValue994;
                                             } else {
                                                
                                                break joinrecoveredValue994;
                                             }
                                          }
                                          }
                                          int recoveredValue1000 = recoveredValue896 + (1);
                                          int recoveredValue1001 = (int)(recoveredValue1000);
                                          int recoveredValue1002 = (int)(recoveredValue1000);
                                          recoveredValue896 = recoveredValue1001;
                                          recoveredValue897 = recoveredValue1002;
                                          continue looprecoveredValue898;
                                       } else {
                                          if (recoveredValue546 == 0) {
                                             java.lang.String recoveredValue1003 = "";
                                             java.io.OutputStream recoveredValue1004 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue1004)).flush();
                                             java.lang.String recoveredValue1005 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1003));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1005));
                                             return;
                                          } else {
                                             int recoveredValue1006 = recoveredValue896;
                                             java.io.ByteArrayOutputStream recoveredValue1008 = new java.io.ByteArrayOutputStream();
                                             java.io.ByteArrayOutputStream recoveredValue1009 = recoveredValue1008;
                                             int recoveredValue1010 = 7;
                                             int recoveredValue1011 = 0;
                                             int recoveredValue1012 = recoveredValue1006;
                                             int recoveredValue1013 = (int)(recoveredValue1010);
                                             int recoveredValue1014 = (int)(recoveredValue1011);
                                             int recoveredValue1015 = (int)(recoveredValue1012);
                                             int recoveredValue1016 = (int)(recoveredValue1006);
                                             looprecoveredValue1017: while (true) {
                                                int recoveredValue1018 = ((java.util.List)(recoveredValue894)).size();
                                                if (recoveredValue1016 >= recoveredValue1018) {
                                                   joinrecoveredValue1019: {
                                             if (recoveredValue1013 == 7) {
                                                      
                                                      break joinrecoveredValue1019;
                                                   } else {
                                                      ((java.io.ByteArrayOutputStream)(recoveredValue1009)).write((int)(recoveredValue1014));
                                                      
                                                      break joinrecoveredValue1019;
                                                   }
                                                   }
                                                   int recoveredValue1022 = ((java.io.ByteArrayOutputStream)(recoveredValue1009)).size();
                                                   int recoveredValue1023 = (recoveredValue1022 + 1);
                                                   long recoveredValue1024 = (long)(recoveredValue1023);
                                                   this.spr_u251A__u2339_((long)(recoveredValue1024));
                                                   joinrecoveredValue1025: {
                                             if (recoveredValue1013 != 7) {
                                                      int recoveredValue1026 = (recoveredValue1013 + 1);
                                                      ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1026));
                                                      
                                                      break joinrecoveredValue1025;
                                                   } else {
                                                      ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                      
                                                      break joinrecoveredValue1025;
                                                   }
                                                   }
                                                   byte[] recoveredValue1029 = ((java.io.ByteArrayOutputStream)(recoveredValue1009)).toByteArray();
                                                   ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1029));
                                                   int recoveredValue1030 = (int)(recoveredValue896);
                                                   int recoveredValue1031 = (int)(recoveredValue896);
                                                   looprecoveredValue1032: while (true) {
                                                      int recoveredValue1033 = ((java.util.List)(recoveredValue894)).size();
                                                      if (recoveredValue1031 >= recoveredValue1033) {
                                                         java.lang.String recoveredValue1034 = "";
                                                         java.io.OutputStream recoveredValue1035 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                         ((java.io.OutputStream)(recoveredValue1035)).flush();
                                                         java.lang.String recoveredValue1036 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1034));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1036));
                                                         return;
                                                      } else {
                                                         int recoveredValue1037 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                         joinrecoveredValue1038: {
                                                   if (recoveredValue1030 >= recoveredValue1037) {
                                                            
                                                            break joinrecoveredValue1038;
                                                         } else {
                                                            com.spire.presentation.packages.sprenh recoveredValue1040 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                            com.spire.presentation.packages.sprco recoveredValue1041 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1030));
                                                            boolean recoveredValue1042 = ((com.spire.presentation.packages.sprenh)(recoveredValue1040)).equals((java.lang.Object)(recoveredValue1041));
                                                            if ((recoveredValue1042 ? 1 : 0) != 0) {
                                                               
                                                               break joinrecoveredValue1038;
                                                            } else {
                                                               com.spire.presentation.packages.sprco recoveredValue1044 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1030));
                                                               java.lang.Object recoveredValue1045 = ((java.util.List)(recoveredValue894)).get((int)(recoveredValue1030));
                                                               com.spire.presentation.packages.sprvlh recoveredValue1046 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1045));
                                                               ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1044), (com.spire.presentation.packages.sprvlh)(recoveredValue1046));
                                                               
                                                               break joinrecoveredValue1038;
                                                            }
                                                         }
                                                         }
                                                         int recoveredValue1048 = recoveredValue1030 + (1);
                                                         int recoveredValue1049 = (int)(recoveredValue1048);
                                                         int recoveredValue1050 = (int)(recoveredValue1048);
                                                         recoveredValue1030 = recoveredValue1049;
                                                         recoveredValue1031 = recoveredValue1050;
                                                         continue looprecoveredValue1032;
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue1056;
                                                   int recoveredValue1057;
                                                   joinrecoveredValue1051: {
                                             if (recoveredValue1013 >= 0) {
                                                      recoveredValue1056 = (int)(recoveredValue1013);
                                             recoveredValue1057 = (int)(recoveredValue1014);
                                                      break joinrecoveredValue1051;
                                                   } else {
                                                      ((java.io.ByteArrayOutputStream)(recoveredValue1009)).write((int)(recoveredValue1014));
                                                      int recoveredValue1053 = 7;
                                                      int recoveredValue1054 = 0;
                                                      recoveredValue1056 = (int)(recoveredValue1053);
                                             recoveredValue1057 = (int)(recoveredValue1054);
                                                      break joinrecoveredValue1051;
                                                   }
                                                   }
                                                   int recoveredValue1058 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                   int recoveredValue1070;
                                                   joinrecoveredValue1059: {
                                             if (recoveredValue1015 >= recoveredValue1058) {
                                                      recoveredValue1070 = (int)(recoveredValue1057);
                                                      break joinrecoveredValue1059;
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue1061 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                      com.spire.presentation.packages.sprco recoveredValue1062 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1015));
                                                      boolean recoveredValue1063 = ((com.spire.presentation.packages.sprenh)(recoveredValue1061)).equals((java.lang.Object)(recoveredValue1062));
                                                      if ((recoveredValue1063 ? 1 : 0) != 0) {
                                                         recoveredValue1070 = (int)(recoveredValue1057);
                                                         break joinrecoveredValue1059;
                                                      } else {
                                                         int[] recoveredValue1065 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                         int recoveredValue1066 = recoveredValue1065[recoveredValue1056];
                                                         int recoveredValue1067 = (recoveredValue1057 | recoveredValue1066);
                                                         int recoveredValue1068 = recoveredValue1067;
                                                         recoveredValue1070 = (int)(recoveredValue1068);
                                                         break joinrecoveredValue1059;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue1071 = recoveredValue1056 + (-1);
                                                   int recoveredValue1072 = recoveredValue1015 + (1);
                                                   int recoveredValue1073 = (int)(recoveredValue1071);
                                                   int recoveredValue1074 = (int)(recoveredValue1070);
                                                   int recoveredValue1075 = (int)(recoveredValue1072);
                                                   int recoveredValue1076 = (int)(recoveredValue1072);
                                                   recoveredValue1013 = recoveredValue1073;
                                                   recoveredValue1014 = recoveredValue1074;
                                                   recoveredValue1015 = recoveredValue1075;
                                                   recoveredValue1016 = recoveredValue1076;
                                                   continue looprecoveredValue1017;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue1077 = recoveredValue896 + (1);
                                       int recoveredValue1078 = (int)(recoveredValue1077);
                                       int recoveredValue1079 = (int)(recoveredValue1077);
                                       recoveredValue896 = recoveredValue1078;
                                       recoveredValue897 = recoveredValue1079;
                                       continue looprecoveredValue898;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue1080 = recoveredValue564 + (1);
                           int recoveredValue1081 = (int)(recoveredValue562);
                           int recoveredValue1082 = (int)(recoveredValue563);
                           int recoveredValue1083 = (int)(recoveredValue1080);
                           int recoveredValue1084 = (int)(recoveredValue1080);
                           recoveredValue562 = recoveredValue1081;
                           recoveredValue563 = recoveredValue1082;
                           recoveredValue564 = recoveredValue1083;
                           recoveredValue565 = recoveredValue1084;
                           continue looprecoveredValue566;
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue1085 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                  java.lang.Object recoveredValue1086 = ((java.util.List)(recoveredValue1085)).get((int)(recoveredValue547));
                  com.spire.presentation.packages.sprvlh recoveredValue1087 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1086));
                  com.spire.presentation.packages.sprvlh recoveredValue1088 = recoveredValue1087;
                  com.spire.presentation.packages.sprvhh recoveredValue1089 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1087)).spr_u2583__u232E_();
                  com.spire.presentation.packages.sprvhh recoveredValue1090 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                  if (((java.lang.Object)(recoveredValue1089)) != ((java.lang.Object)(recoveredValue1090))) {
                     int recoveredValue1091 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1088)).spr_u253A__u2339_();
                     if (recoveredValue1091 <= 0) {
                        int recoveredValue1092 = recoveredValue547 + (1);
                        int recoveredValue1093 = (int)(recoveredValue546);
                        int recoveredValue1094 = (int)(recoveredValue1092);
                        int recoveredValue1095 = (int)(recoveredValue1092);
                        recoveredValue546 = recoveredValue1093;
                        recoveredValue547 = recoveredValue1094;
                        recoveredValue548 = recoveredValue1095;
                        continue looprecoveredValue549;
                     } else {
                        int recoveredValue1096 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                        if (recoveredValue547 >= recoveredValue1096) {
                           int recoveredValue1097 = recoveredValue547 + (1);
                           int recoveredValue1098 = (int)(recoveredValue546);
                           int recoveredValue1099 = (int)(recoveredValue1097);
                           int recoveredValue1100 = (int)(recoveredValue1097);
                           recoveredValue546 = recoveredValue1098;
                           recoveredValue547 = recoveredValue1099;
                           recoveredValue548 = recoveredValue1100;
                           continue looprecoveredValue549;
                        } else {
                           com.spire.presentation.packages.sprenh recoveredValue1101 = com.spire.presentation.packages.sprenh.spr_u201D_;
                           com.spire.presentation.packages.sprco recoveredValue1102 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue547));
                           boolean recoveredValue1103 = ((com.spire.presentation.packages.sprenh)(recoveredValue1101)).equals((java.lang.Object)(recoveredValue1102));
                           if ((recoveredValue1103 ? 1 : 0) != 0) {
                              int recoveredValue1104 = recoveredValue547 + (1);
                              int recoveredValue1105 = (int)(recoveredValue546);
                              int recoveredValue1106 = (int)(recoveredValue1104);
                              int recoveredValue1107 = (int)(recoveredValue1104);
                              recoveredValue546 = recoveredValue1105;
                              recoveredValue547 = recoveredValue1106;
                              recoveredValue548 = recoveredValue1107;
                              continue looprecoveredValue549;
                           } else {
                              int recoveredValue1108 = 1;
                              int recoveredValue1116;
                              joinrecoveredValue1109: {
                        if (1 == 0) {
                                 recoveredValue1116 = (int)(recoveredValue18);
                                 break joinrecoveredValue1109;
                              } else {
                                 int[] recoveredValue1111 = com.spire.presentation.packages.spridh.spr_u203C_;
                                 int recoveredValue1112 = recoveredValue1111[recoveredValue17];
                                 int recoveredValue1113 = (recoveredValue18 | recoveredValue1112);
                                 int recoveredValue1114 = recoveredValue1113;
                                 recoveredValue1116 = (int)(recoveredValue1114);
                                 break joinrecoveredValue1109;
                              }
                              }
                              int recoveredValue1117 = recoveredValue17 + (-1);
                              int recoveredValue1118 = 0;
                              int recoveredValue1119 = (int)(recoveredValue1117);
                              int recoveredValue1120 = (int)(recoveredValue1116);
                              int recoveredValue1121 = (int)(recoveredValue1118);
                              int recoveredValue1122 = (int)(0);
                              looprecoveredValue1123: while (true) {
                                 java.util.List recoveredValue1124 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                 int recoveredValue1125 = ((java.util.List)(recoveredValue1124)).size();
                                 if (recoveredValue1122 >= recoveredValue1125) {
                                    joinrecoveredValue1126: {
                              if (recoveredValue1119 == 7) {
                                       
                                       break joinrecoveredValue1126;
                                    } else {
                                       java.io.OutputStream recoveredValue1128 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                       ((java.io.OutputStream)(recoveredValue1128)).write((int)(recoveredValue1120));
                                       
                                       break joinrecoveredValue1126;
                                    }
                                    }
                                    java.util.List recoveredValue1130 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                    java.util.List recoveredValue1131 = recoveredValue1130;
                                    int recoveredValue1132 = 0;
                                    int recoveredValue1133 = (int)(recoveredValue1132);
                                    int recoveredValue1134 = (int)(0);
                                    looprecoveredValue1135: while (true) {
                                       int recoveredValue1136 = ((java.util.List)(recoveredValue1131)).size();
                                       if (recoveredValue1134 >= recoveredValue1136) {
                                          if (recoveredValue1108 == 0) {
                                             java.lang.String recoveredValue1137 = "";
                                             java.io.OutputStream recoveredValue1138 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue1138)).flush();
                                             java.lang.String recoveredValue1139 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1137));
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1139));
                                             return;
                                          } else {
                                             int recoveredValue1140 = recoveredValue1133;
                                             java.io.ByteArrayOutputStream recoveredValue1142 = new java.io.ByteArrayOutputStream();
                                             java.io.ByteArrayOutputStream recoveredValue1143 = recoveredValue1142;
                                             int recoveredValue1144 = 7;
                                             int recoveredValue1145 = 0;
                                             int recoveredValue1146 = recoveredValue1140;
                                             int recoveredValue1147 = (int)(recoveredValue1144);
                                             int recoveredValue1148 = (int)(recoveredValue1145);
                                             int recoveredValue1149 = (int)(recoveredValue1146);
                                             int recoveredValue1150 = (int)(recoveredValue1140);
                                             looprecoveredValue1151: while (true) {
                                                int recoveredValue1152 = ((java.util.List)(recoveredValue1131)).size();
                                                if (recoveredValue1150 >= recoveredValue1152) {
                                                   joinrecoveredValue1153: {
                                             if (recoveredValue1147 == 7) {
                                                      
                                                      break joinrecoveredValue1153;
                                                   } else {
                                                      ((java.io.ByteArrayOutputStream)(recoveredValue1143)).write((int)(recoveredValue1148));
                                                      
                                                      break joinrecoveredValue1153;
                                                   }
                                                   }
                                                   int recoveredValue1156 = ((java.io.ByteArrayOutputStream)(recoveredValue1143)).size();
                                                   int recoveredValue1157 = (recoveredValue1156 + 1);
                                                   long recoveredValue1158 = (long)(recoveredValue1157);
                                                   this.spr_u251A__u2339_((long)(recoveredValue1158));
                                                   joinrecoveredValue1159: {
                                             if (recoveredValue1147 != 7) {
                                                      int recoveredValue1160 = (recoveredValue1147 + 1);
                                                      ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1160));
                                                      
                                                      break joinrecoveredValue1159;
                                                   } else {
                                                      ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                      
                                                      break joinrecoveredValue1159;
                                                   }
                                                   }
                                                   byte[] recoveredValue1163 = ((java.io.ByteArrayOutputStream)(recoveredValue1143)).toByteArray();
                                                   ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1163));
                                                   int recoveredValue1164 = (int)(recoveredValue1133);
                                                   int recoveredValue1165 = (int)(recoveredValue1133);
                                                   looprecoveredValue1166: while (true) {
                                                      int recoveredValue1167 = ((java.util.List)(recoveredValue1131)).size();
                                                      if (recoveredValue1165 >= recoveredValue1167) {
                                                         java.lang.String recoveredValue1168 = "";
                                                         java.io.OutputStream recoveredValue1169 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                         ((java.io.OutputStream)(recoveredValue1169)).flush();
                                                         java.lang.String recoveredValue1170 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1168));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1170));
                                                         return;
                                                      } else {
                                                         int recoveredValue1171 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                         joinrecoveredValue1172: {
                                                   if (recoveredValue1164 >= recoveredValue1171) {
                                                            
                                                            break joinrecoveredValue1172;
                                                         } else {
                                                            com.spire.presentation.packages.sprenh recoveredValue1174 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                            com.spire.presentation.packages.sprco recoveredValue1175 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1164));
                                                            boolean recoveredValue1176 = ((com.spire.presentation.packages.sprenh)(recoveredValue1174)).equals((java.lang.Object)(recoveredValue1175));
                                                            if ((recoveredValue1176 ? 1 : 0) != 0) {
                                                               
                                                               break joinrecoveredValue1172;
                                                            } else {
                                                               com.spire.presentation.packages.sprco recoveredValue1178 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1164));
                                                               java.lang.Object recoveredValue1179 = ((java.util.List)(recoveredValue1131)).get((int)(recoveredValue1164));
                                                               com.spire.presentation.packages.sprvlh recoveredValue1180 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1179));
                                                               ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1178), (com.spire.presentation.packages.sprvlh)(recoveredValue1180));
                                                               
                                                               break joinrecoveredValue1172;
                                                            }
                                                         }
                                                         }
                                                         int recoveredValue1182 = recoveredValue1164 + (1);
                                                         int recoveredValue1183 = (int)(recoveredValue1182);
                                                         int recoveredValue1184 = (int)(recoveredValue1182);
                                                         recoveredValue1164 = recoveredValue1183;
                                                         recoveredValue1165 = recoveredValue1184;
                                                         continue looprecoveredValue1166;
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue1190;
                                                   int recoveredValue1191;
                                                   joinrecoveredValue1185: {
                                             if (recoveredValue1147 >= 0) {
                                                      recoveredValue1190 = (int)(recoveredValue1147);
                                             recoveredValue1191 = (int)(recoveredValue1148);
                                                      break joinrecoveredValue1185;
                                                   } else {
                                                      ((java.io.ByteArrayOutputStream)(recoveredValue1143)).write((int)(recoveredValue1148));
                                                      int recoveredValue1187 = 7;
                                                      int recoveredValue1188 = 0;
                                                      recoveredValue1190 = (int)(recoveredValue1187);
                                             recoveredValue1191 = (int)(recoveredValue1188);
                                                      break joinrecoveredValue1185;
                                                   }
                                                   }
                                                   int recoveredValue1192 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                   int recoveredValue1204;
                                                   joinrecoveredValue1193: {
                                             if (recoveredValue1149 >= recoveredValue1192) {
                                                      recoveredValue1204 = (int)(recoveredValue1191);
                                                      break joinrecoveredValue1193;
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue1195 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                      com.spire.presentation.packages.sprco recoveredValue1196 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1149));
                                                      boolean recoveredValue1197 = ((com.spire.presentation.packages.sprenh)(recoveredValue1195)).equals((java.lang.Object)(recoveredValue1196));
                                                      if ((recoveredValue1197 ? 1 : 0) != 0) {
                                                         recoveredValue1204 = (int)(recoveredValue1191);
                                                         break joinrecoveredValue1193;
                                                      } else {
                                                         int[] recoveredValue1199 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                         int recoveredValue1200 = recoveredValue1199[recoveredValue1190];
                                                         int recoveredValue1201 = (recoveredValue1191 | recoveredValue1200);
                                                         int recoveredValue1202 = recoveredValue1201;
                                                         recoveredValue1204 = (int)(recoveredValue1202);
                                                         break joinrecoveredValue1193;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue1205 = recoveredValue1190 + (-1);
                                                   int recoveredValue1206 = recoveredValue1149 + (1);
                                                   int recoveredValue1207 = (int)(recoveredValue1205);
                                                   int recoveredValue1208 = (int)(recoveredValue1204);
                                                   int recoveredValue1209 = (int)(recoveredValue1206);
                                                   int recoveredValue1210 = (int)(recoveredValue1206);
                                                   recoveredValue1147 = recoveredValue1207;
                                                   recoveredValue1148 = recoveredValue1208;
                                                   recoveredValue1149 = recoveredValue1209;
                                                   recoveredValue1150 = recoveredValue1210;
                                                   continue looprecoveredValue1151;
                                                }
                                             }
                                          }
                                       } else {
                                          java.util.List recoveredValue1211 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                          java.lang.Object recoveredValue1212 = ((java.util.List)(recoveredValue1211)).get((int)(recoveredValue1133));
                                          com.spire.presentation.packages.sprvlh recoveredValue1213 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1212));
                                          com.spire.presentation.packages.sprvlh recoveredValue1214 = recoveredValue1213;
                                          com.spire.presentation.packages.sprvhh recoveredValue1215 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1213)).spr_u2583__u232E_();
                                          com.spire.presentation.packages.sprvhh recoveredValue1216 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                          if (((java.lang.Object)(recoveredValue1215)) != ((java.lang.Object)(recoveredValue1216))) {
                                             int recoveredValue1217 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1214)).spr_u253A__u2339_();
                                             if (recoveredValue1217 <= 0) {
                                                com.spire.presentation.packages.sprco recoveredValue1218 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1133));
                                                com.spire.presentation.packages.sprco recoveredValue1219 = recoveredValue1218;
                                                com.spire.presentation.packages.spraj recoveredValue1220 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1214)).spr_u2159__u2339_();
                                                com.spire.presentation.packages.sprvlh recoveredValue1229;
                                                joinrecoveredValue1221: {
                                          if (recoveredValue1220 == null) {
                                                   recoveredValue1229 = (com.spire.presentation.packages.sprvlh)(recoveredValue1214);
                                                   break joinrecoveredValue1221;
                                                } else {
                                                   com.spire.presentation.packages.spraj recoveredValue1223 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1214)).spr_u2159__u2339_();
                                                   com.spire.presentation.packages.sprbmh recoveredValue1225 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                                   com.spire.presentation.packages.sprvlh recoveredValue1226 = ((com.spire.presentation.packages.spraj)(recoveredValue1223)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue1225));
                                                   com.spire.presentation.packages.sprvlh recoveredValue1227 = recoveredValue1226;
                                                   recoveredValue1229 = (com.spire.presentation.packages.sprvlh)(recoveredValue1227);
                                                   break joinrecoveredValue1221;
                                                }
                                                }
                                                com.spire.presentation.packages.sprco recoveredValue1230 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1229)).spr_u258F__u232E_();
                                                joinrecoveredValue1231: {
                                          if (recoveredValue1230 == null) {
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1219), (com.spire.presentation.packages.sprvlh)(recoveredValue1229));
                                                   
                                                   break joinrecoveredValue1231;
                                                } else {
                                                   com.spire.presentation.packages.sprco recoveredValue1233 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1229)).spr_u258F__u232E_();
                                                   boolean recoveredValue1234 = ((java.lang.Object)(recoveredValue1233)).equals((java.lang.Object)(recoveredValue1219));
                                                   if ((recoveredValue1234 ? 1 : 0) == 0) {
                                                      ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1219), (com.spire.presentation.packages.sprvlh)(recoveredValue1229));
                                                      
                                                      break joinrecoveredValue1231;
                                                   } else {
                                                      
                                                      break joinrecoveredValue1231;
                                                   }
                                                }
                                                }
                                                int recoveredValue1237 = recoveredValue1133 + (1);
                                                int recoveredValue1238 = (int)(recoveredValue1237);
                                                int recoveredValue1239 = (int)(recoveredValue1237);
                                                recoveredValue1133 = recoveredValue1238;
                                                recoveredValue1134 = recoveredValue1239;
                                                continue looprecoveredValue1135;
                                             } else {
                                                if (recoveredValue1108 == 0) {
                                                   java.lang.String recoveredValue1240 = "";
                                                   java.io.OutputStream recoveredValue1241 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                   ((java.io.OutputStream)(recoveredValue1241)).flush();
                                                   java.lang.String recoveredValue1242 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1240));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1242));
                                                   return;
                                                } else {
                                                   int recoveredValue1243 = recoveredValue1133;
                                                   java.io.ByteArrayOutputStream recoveredValue1245 = new java.io.ByteArrayOutputStream();
                                                   java.io.ByteArrayOutputStream recoveredValue1246 = recoveredValue1245;
                                                   int recoveredValue1247 = 7;
                                                   int recoveredValue1248 = 0;
                                                   int recoveredValue1249 = recoveredValue1243;
                                                   int recoveredValue1250 = (int)(recoveredValue1247);
                                                   int recoveredValue1251 = (int)(recoveredValue1248);
                                                   int recoveredValue1252 = (int)(recoveredValue1249);
                                                   int recoveredValue1253 = (int)(recoveredValue1243);
                                                   looprecoveredValue1254: while (true) {
                                                      int recoveredValue1255 = ((java.util.List)(recoveredValue1131)).size();
                                                      if (recoveredValue1253 >= recoveredValue1255) {
                                                         joinrecoveredValue1256: {
                                                   if (recoveredValue1250 == 7) {
                                                            
                                                            break joinrecoveredValue1256;
                                                         } else {
                                                            ((java.io.ByteArrayOutputStream)(recoveredValue1246)).write((int)(recoveredValue1251));
                                                            
                                                            break joinrecoveredValue1256;
                                                         }
                                                         }
                                                         int recoveredValue1259 = ((java.io.ByteArrayOutputStream)(recoveredValue1246)).size();
                                                         int recoveredValue1260 = (recoveredValue1259 + 1);
                                                         long recoveredValue1261 = (long)(recoveredValue1260);
                                                         this.spr_u251A__u2339_((long)(recoveredValue1261));
                                                         joinrecoveredValue1262: {
                                                   if (recoveredValue1250 != 7) {
                                                            int recoveredValue1263 = (recoveredValue1250 + 1);
                                                            ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1263));
                                                            
                                                            break joinrecoveredValue1262;
                                                         } else {
                                                            ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                            
                                                            break joinrecoveredValue1262;
                                                         }
                                                         }
                                                         byte[] recoveredValue1266 = ((java.io.ByteArrayOutputStream)(recoveredValue1246)).toByteArray();
                                                         ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1266));
                                                         int recoveredValue1267 = (int)(recoveredValue1133);
                                                         int recoveredValue1268 = (int)(recoveredValue1133);
                                                         looprecoveredValue1269: while (true) {
                                                            int recoveredValue1270 = ((java.util.List)(recoveredValue1131)).size();
                                                            if (recoveredValue1268 >= recoveredValue1270) {
                                                               java.lang.String recoveredValue1271 = "";
                                                               java.io.OutputStream recoveredValue1272 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                               ((java.io.OutputStream)(recoveredValue1272)).flush();
                                                               java.lang.String recoveredValue1273 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1271));
                                                               ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1273));
                                                               return;
                                                            } else {
                                                               int recoveredValue1274 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                               joinrecoveredValue1275: {
                                                         if (recoveredValue1267 >= recoveredValue1274) {
                                                                  
                                                                  break joinrecoveredValue1275;
                                                               } else {
                                                                  com.spire.presentation.packages.sprenh recoveredValue1277 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                                  com.spire.presentation.packages.sprco recoveredValue1278 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1267));
                                                                  boolean recoveredValue1279 = ((com.spire.presentation.packages.sprenh)(recoveredValue1277)).equals((java.lang.Object)(recoveredValue1278));
                                                                  if ((recoveredValue1279 ? 1 : 0) != 0) {
                                                                     
                                                                     break joinrecoveredValue1275;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprco recoveredValue1281 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1267));
                                                                     java.lang.Object recoveredValue1282 = ((java.util.List)(recoveredValue1131)).get((int)(recoveredValue1267));
                                                                     com.spire.presentation.packages.sprvlh recoveredValue1283 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1282));
                                                                     ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1281), (com.spire.presentation.packages.sprvlh)(recoveredValue1283));
                                                                     
                                                                     break joinrecoveredValue1275;
                                                                  }
                                                               }
                                                               }
                                                               int recoveredValue1285 = recoveredValue1267 + (1);
                                                               int recoveredValue1286 = (int)(recoveredValue1285);
                                                               int recoveredValue1287 = (int)(recoveredValue1285);
                                                               recoveredValue1267 = recoveredValue1286;
                                                               recoveredValue1268 = recoveredValue1287;
                                                               continue looprecoveredValue1269;
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue1293;
                                                         int recoveredValue1294;
                                                         joinrecoveredValue1288: {
                                                   if (recoveredValue1250 >= 0) {
                                                            recoveredValue1293 = (int)(recoveredValue1250);
                                                   recoveredValue1294 = (int)(recoveredValue1251);
                                                            break joinrecoveredValue1288;
                                                         } else {
                                                            ((java.io.ByteArrayOutputStream)(recoveredValue1246)).write((int)(recoveredValue1251));
                                                            int recoveredValue1290 = 7;
                                                            int recoveredValue1291 = 0;
                                                            recoveredValue1293 = (int)(recoveredValue1290);
                                                   recoveredValue1294 = (int)(recoveredValue1291);
                                                            break joinrecoveredValue1288;
                                                         }
                                                         }
                                                         int recoveredValue1295 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                         int recoveredValue1307;
                                                         joinrecoveredValue1296: {
                                                   if (recoveredValue1252 >= recoveredValue1295) {
                                                            recoveredValue1307 = (int)(recoveredValue1294);
                                                            break joinrecoveredValue1296;
                                                         } else {
                                                            com.spire.presentation.packages.sprenh recoveredValue1298 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                            com.spire.presentation.packages.sprco recoveredValue1299 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1252));
                                                            boolean recoveredValue1300 = ((com.spire.presentation.packages.sprenh)(recoveredValue1298)).equals((java.lang.Object)(recoveredValue1299));
                                                            if ((recoveredValue1300 ? 1 : 0) != 0) {
                                                               recoveredValue1307 = (int)(recoveredValue1294);
                                                               break joinrecoveredValue1296;
                                                            } else {
                                                               int[] recoveredValue1302 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                               int recoveredValue1303 = recoveredValue1302[recoveredValue1293];
                                                               int recoveredValue1304 = (recoveredValue1294 | recoveredValue1303);
                                                               int recoveredValue1305 = recoveredValue1304;
                                                               recoveredValue1307 = (int)(recoveredValue1305);
                                                               break joinrecoveredValue1296;
                                                            }
                                                         }
                                                         }
                                                         int recoveredValue1308 = recoveredValue1293 + (-1);
                                                         int recoveredValue1309 = recoveredValue1252 + (1);
                                                         int recoveredValue1310 = (int)(recoveredValue1308);
                                                         int recoveredValue1311 = (int)(recoveredValue1307);
                                                         int recoveredValue1312 = (int)(recoveredValue1309);
                                                         int recoveredValue1313 = (int)(recoveredValue1309);
                                                         recoveredValue1250 = recoveredValue1310;
                                                         recoveredValue1251 = recoveredValue1311;
                                                         recoveredValue1252 = recoveredValue1312;
                                                         recoveredValue1253 = recoveredValue1313;
                                                         continue looprecoveredValue1254;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue1314 = recoveredValue1133 + (1);
                                             int recoveredValue1315 = (int)(recoveredValue1314);
                                             int recoveredValue1316 = (int)(recoveredValue1314);
                                             recoveredValue1133 = recoveredValue1315;
                                             recoveredValue1134 = recoveredValue1316;
                                             continue looprecoveredValue1135;
                                          }
                                       }
                                    }
                                 } else {
                                    java.util.List recoveredValue1317 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                    java.lang.Object recoveredValue1318 = ((java.util.List)(recoveredValue1317)).get((int)(recoveredValue1121));
                                    com.spire.presentation.packages.sprvlh recoveredValue1319 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1318));
                                    com.spire.presentation.packages.sprvlh recoveredValue1320 = recoveredValue1319;
                                    com.spire.presentation.packages.sprvhh recoveredValue1321 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1319)).spr_u2583__u232E_();
                                    com.spire.presentation.packages.sprvhh recoveredValue1322 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                    if (((java.lang.Object)(recoveredValue1321)) != ((java.lang.Object)(recoveredValue1322))) {
                                       int recoveredValue1323 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1320)).spr_u253A__u2339_();
                                       if (recoveredValue1323 <= 0) {
                                          com.spire.presentation.packages.sprvlh recoveredValue1324 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue1320), (com.spire.presentation.packages.sprvlh)(arg1));
                                          com.spire.presentation.packages.sprvlh recoveredValue1325 = recoveredValue1324;
                                          com.spire.presentation.packages.spraj recoveredValue1326 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                                          com.spire.presentation.packages.sprvlh recoveredValue1337;
                                          joinrecoveredValue1327: {
                                    if (recoveredValue1326 == null) {
                                             recoveredValue1337 = (com.spire.presentation.packages.sprvlh)(recoveredValue1325);
                                             break joinrecoveredValue1327;
                                          } else {
                                             com.spire.presentation.packages.spraj recoveredValue1329 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                                             com.spire.presentation.packages.sprbmh recoveredValue1331 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                             com.spire.presentation.packages.sprvlh recoveredValue1332 = ((com.spire.presentation.packages.spraj)(recoveredValue1329)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue1331));
                                             com.spire.presentation.packages.sprvlh recoveredValue1333 = recoveredValue1332;
                                             com.spire.presentation.packages.sprvlh recoveredValue1334 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue1332), (com.spire.presentation.packages.sprvlh)(arg1));
                                             com.spire.presentation.packages.sprvlh recoveredValue1335 = recoveredValue1334;
                                             recoveredValue1337 = (com.spire.presentation.packages.sprvlh)(recoveredValue1335);
                                             break joinrecoveredValue1327;
                                          }
                                          }
                                          int recoveredValue1344;
                                          int recoveredValue1345;
                                          joinrecoveredValue1338: {
                                    if (recoveredValue1119 >= 0) {
                                             recoveredValue1344 = (int)(recoveredValue1119);
                                    recoveredValue1345 = (int)(recoveredValue1120);
                                             break joinrecoveredValue1338;
                                          } else {
                                             java.io.OutputStream recoveredValue1340 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue1340)).write((int)(recoveredValue1120));
                                             int recoveredValue1341 = 7;
                                             int recoveredValue1342 = 0;
                                             recoveredValue1344 = (int)(recoveredValue1341);
                                    recoveredValue1345 = (int)(recoveredValue1342);
                                             break joinrecoveredValue1338;
                                          }
                                          }
                                          com.spire.presentation.packages.sprco recoveredValue1346 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1121));
                                          com.spire.presentation.packages.sprco recoveredValue1347 = recoveredValue1346;
                                          boolean recoveredValue1348 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u2546__u222B_();
                                          if ((recoveredValue1348 ? 1 : 0) == 0) {
                                             boolean recoveredValue1349 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u2546__u222B_();
                                             int recoveredValue1388;
                                             int recoveredValue1389;
                                             joinrecoveredValue1350: {
                                       if ((recoveredValue1349 ? 1 : 0) != 0) {
                                                recoveredValue1388 = (int)(recoveredValue1344);
                                       recoveredValue1389 = (int)(recoveredValue1345);
                                                break joinrecoveredValue1350;
                                             } else {
                                                com.spire.presentation.packages.sprco recoveredValue1352 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1121));
                                                com.spire.presentation.packages.sprco recoveredValue1353 = recoveredValue1352;
                                                com.spire.presentation.packages.sprco recoveredValue1354 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                int recoveredValue1385;
                                                joinrecoveredValue1355: {
                                          if (recoveredValue1354 == null) {
                                                   com.spire.presentation.packages.sprenh recoveredValue1356 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                   if (((java.lang.Object)(recoveredValue1347)) == ((java.lang.Object)(recoveredValue1356))) {
                                                      recoveredValue1385 = (int)(recoveredValue1345);
                                                      break joinrecoveredValue1355;
                                                   } else {
                                                      int[] recoveredValue1358 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                      int recoveredValue1359 = recoveredValue1358[recoveredValue1344];
                                                      int recoveredValue1360 = (recoveredValue1345 | recoveredValue1359);
                                                      int recoveredValue1361 = recoveredValue1360;
                                                      recoveredValue1385 = (int)(recoveredValue1361);
                                                      break joinrecoveredValue1355;
                                                   }
                                                } else {
                                                   boolean recoveredValue1363 = ((java.lang.Object)(recoveredValue1353) instanceof com.spire.presentation.packages.sprenh);
                                                   if ((recoveredValue1363 ? 1 : 0) == 0) {
                                                      com.spire.presentation.packages.sprco recoveredValue1364 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                      boolean recoveredValue1365 = ((java.lang.Object)(recoveredValue1364)).equals((java.lang.Object)(recoveredValue1353));
                                                      if ((recoveredValue1365 ? 1 : 0) != 0) {
                                                         recoveredValue1385 = (int)(recoveredValue1345);
                                                         break joinrecoveredValue1355;
                                                      } else {
                                                         int[] recoveredValue1367 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                         int recoveredValue1368 = recoveredValue1367[recoveredValue1344];
                                                         int recoveredValue1369 = (recoveredValue1345 | recoveredValue1368);
                                                         int recoveredValue1370 = recoveredValue1369;
                                                         recoveredValue1385 = (int)(recoveredValue1370);
                                                         break joinrecoveredValue1355;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue1372 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1353));
                                                      boolean recoveredValue1373 = ((com.spire.presentation.packages.sprenh)(recoveredValue1372)).spr_u21C6__u2339_();
                                                      if ((recoveredValue1373 ? 1 : 0) == 0) {
                                                         recoveredValue1385 = (int)(recoveredValue1345);
                                                         break joinrecoveredValue1355;
                                                      } else {
                                                         com.spire.presentation.packages.sprenh recoveredValue1375 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1353));
                                                         com.spire.presentation.packages.sprco recoveredValue1376 = ((com.spire.presentation.packages.sprenh)(recoveredValue1375)).spr_u2500_();
                                                         com.spire.presentation.packages.sprco recoveredValue1377 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                         boolean recoveredValue1378 = ((java.lang.Object)(recoveredValue1376)).equals((java.lang.Object)(recoveredValue1377));
                                                         if ((recoveredValue1378 ? 1 : 0) != 0) {
                                                            recoveredValue1385 = (int)(recoveredValue1345);
                                                            break joinrecoveredValue1355;
                                                         } else {
                                                            int[] recoveredValue1380 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                            int recoveredValue1381 = recoveredValue1380[recoveredValue1344];
                                                            int recoveredValue1382 = (recoveredValue1345 | recoveredValue1381);
                                                            int recoveredValue1383 = recoveredValue1382;
                                                            recoveredValue1385 = (int)(recoveredValue1383);
                                                            break joinrecoveredValue1355;
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                                int recoveredValue1386 = recoveredValue1344 + (-1);
                                                recoveredValue1388 = (int)(recoveredValue1386);
                                       recoveredValue1389 = (int)(recoveredValue1385);
                                                break joinrecoveredValue1350;
                                             }
                                             }
                                             int recoveredValue1390 = recoveredValue1121 + (1);
                                             int recoveredValue1391 = (int)(recoveredValue1388);
                                             int recoveredValue1392 = (int)(recoveredValue1389);
                                             int recoveredValue1393 = (int)(recoveredValue1390);
                                             int recoveredValue1394 = (int)(recoveredValue1390);
                                             recoveredValue1119 = recoveredValue1391;
                                             recoveredValue1120 = recoveredValue1392;
                                             recoveredValue1121 = recoveredValue1393;
                                             recoveredValue1122 = recoveredValue1394;
                                             continue looprecoveredValue1123;
                                          } else {
                                             boolean recoveredValue1395 = ((java.lang.Object)(recoveredValue1347) instanceof com.spire.presentation.packages.sprenh);
                                             if (!((recoveredValue1395 ? 1 : 0) == 0)) {
                                                java.lang.IllegalStateException recoveredValue1399 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("|qnvsg=`xbhvspx3x\u007fx~x}i3i{|g=zn3ovlftaxw=qd3rvo3yv{zszizr}"))))));
                                                throw recoveredValue1399;
                                             }
                                             boolean recoveredValue1400 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u2546__u222B_();
                                             int recoveredValue1439;
                                             int recoveredValue1440;
                                             joinrecoveredValue1401: {
                                       if ((recoveredValue1400 ? 1 : 0) != 0) {
                                                recoveredValue1439 = (int)(recoveredValue1344);
                                       recoveredValue1440 = (int)(recoveredValue1345);
                                                break joinrecoveredValue1401;
                                             } else {
                                                com.spire.presentation.packages.sprco recoveredValue1403 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1121));
                                                com.spire.presentation.packages.sprco recoveredValue1404 = recoveredValue1403;
                                                com.spire.presentation.packages.sprco recoveredValue1405 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                int recoveredValue1436;
                                                joinrecoveredValue1406: {
                                          if (recoveredValue1405 == null) {
                                                   com.spire.presentation.packages.sprenh recoveredValue1407 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                   if (((java.lang.Object)(recoveredValue1347)) == ((java.lang.Object)(recoveredValue1407))) {
                                                      recoveredValue1436 = (int)(recoveredValue1345);
                                                      break joinrecoveredValue1406;
                                                   } else {
                                                      int[] recoveredValue1409 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                      int recoveredValue1410 = recoveredValue1409[recoveredValue1344];
                                                      int recoveredValue1411 = (recoveredValue1345 | recoveredValue1410);
                                                      int recoveredValue1412 = recoveredValue1411;
                                                      recoveredValue1436 = (int)(recoveredValue1412);
                                                      break joinrecoveredValue1406;
                                                   }
                                                } else {
                                                   boolean recoveredValue1414 = ((java.lang.Object)(recoveredValue1404) instanceof com.spire.presentation.packages.sprenh);
                                                   if ((recoveredValue1414 ? 1 : 0) == 0) {
                                                      com.spire.presentation.packages.sprco recoveredValue1415 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                      boolean recoveredValue1416 = ((java.lang.Object)(recoveredValue1415)).equals((java.lang.Object)(recoveredValue1404));
                                                      if ((recoveredValue1416 ? 1 : 0) != 0) {
                                                         recoveredValue1436 = (int)(recoveredValue1345);
                                                         break joinrecoveredValue1406;
                                                      } else {
                                                         int[] recoveredValue1418 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                         int recoveredValue1419 = recoveredValue1418[recoveredValue1344];
                                                         int recoveredValue1420 = (recoveredValue1345 | recoveredValue1419);
                                                         int recoveredValue1421 = recoveredValue1420;
                                                         recoveredValue1436 = (int)(recoveredValue1421);
                                                         break joinrecoveredValue1406;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprenh recoveredValue1423 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1404));
                                                      boolean recoveredValue1424 = ((com.spire.presentation.packages.sprenh)(recoveredValue1423)).spr_u21C6__u2339_();
                                                      if ((recoveredValue1424 ? 1 : 0) == 0) {
                                                         recoveredValue1436 = (int)(recoveredValue1345);
                                                         break joinrecoveredValue1406;
                                                      } else {
                                                         com.spire.presentation.packages.sprenh recoveredValue1426 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1404));
                                                         com.spire.presentation.packages.sprco recoveredValue1427 = ((com.spire.presentation.packages.sprenh)(recoveredValue1426)).spr_u2500_();
                                                         com.spire.presentation.packages.sprco recoveredValue1428 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1337)).spr_u258F__u232E_();
                                                         boolean recoveredValue1429 = ((java.lang.Object)(recoveredValue1427)).equals((java.lang.Object)(recoveredValue1428));
                                                         if ((recoveredValue1429 ? 1 : 0) != 0) {
                                                            recoveredValue1436 = (int)(recoveredValue1345);
                                                            break joinrecoveredValue1406;
                                                         } else {
                                                            int[] recoveredValue1431 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                            int recoveredValue1432 = recoveredValue1431[recoveredValue1344];
                                                            int recoveredValue1433 = (recoveredValue1345 | recoveredValue1432);
                                                            int recoveredValue1434 = recoveredValue1433;
                                                            recoveredValue1436 = (int)(recoveredValue1434);
                                                            break joinrecoveredValue1406;
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                                int recoveredValue1437 = recoveredValue1344 + (-1);
                                                recoveredValue1439 = (int)(recoveredValue1437);
                                       recoveredValue1440 = (int)(recoveredValue1436);
                                                break joinrecoveredValue1401;
                                             }
                                             }
                                             int recoveredValue1441 = recoveredValue1121 + (1);
                                             int recoveredValue1442 = (int)(recoveredValue1439);
                                             int recoveredValue1443 = (int)(recoveredValue1440);
                                             int recoveredValue1444 = (int)(recoveredValue1441);
                                             int recoveredValue1445 = (int)(recoveredValue1441);
                                             recoveredValue1119 = recoveredValue1442;
                                             recoveredValue1120 = recoveredValue1443;
                                             recoveredValue1121 = recoveredValue1444;
                                             recoveredValue1122 = recoveredValue1445;
                                             continue looprecoveredValue1123;
                                          }
                                       } else {
                                          joinrecoveredValue1446: {
                                    if (recoveredValue1119 == 7) {
                                             
                                             break joinrecoveredValue1446;
                                          } else {
                                             java.io.OutputStream recoveredValue1448 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                             ((java.io.OutputStream)(recoveredValue1448)).write((int)(recoveredValue1120));
                                             
                                             break joinrecoveredValue1446;
                                          }
                                          }
                                          java.util.List recoveredValue1450 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                          java.util.List recoveredValue1451 = recoveredValue1450;
                                          int recoveredValue1452 = 0;
                                          int recoveredValue1453 = (int)(recoveredValue1452);
                                          int recoveredValue1454 = (int)(0);
                                          looprecoveredValue1455: while (true) {
                                             int recoveredValue1456 = ((java.util.List)(recoveredValue1451)).size();
                                             if (recoveredValue1454 >= recoveredValue1456) {
                                                if (recoveredValue1108 == 0) {
                                                   java.lang.String recoveredValue1457 = "";
                                                   java.io.OutputStream recoveredValue1458 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                   ((java.io.OutputStream)(recoveredValue1458)).flush();
                                                   java.lang.String recoveredValue1459 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1457));
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1459));
                                                   return;
                                                } else {
                                                   int recoveredValue1460 = recoveredValue1453;
                                                   java.io.ByteArrayOutputStream recoveredValue1462 = new java.io.ByteArrayOutputStream();
                                                   java.io.ByteArrayOutputStream recoveredValue1463 = recoveredValue1462;
                                                   int recoveredValue1464 = 7;
                                                   int recoveredValue1465 = 0;
                                                   int recoveredValue1466 = recoveredValue1460;
                                                   int recoveredValue1467 = (int)(recoveredValue1464);
                                                   int recoveredValue1468 = (int)(recoveredValue1465);
                                                   int recoveredValue1469 = (int)(recoveredValue1466);
                                                   int recoveredValue1470 = (int)(recoveredValue1460);
                                                   looprecoveredValue1471: while (true) {
                                                      int recoveredValue1472 = ((java.util.List)(recoveredValue1451)).size();
                                                      if (recoveredValue1470 >= recoveredValue1472) {
                                                         joinrecoveredValue1473: {
                                                   if (recoveredValue1467 == 7) {
                                                            
                                                            break joinrecoveredValue1473;
                                                         } else {
                                                            ((java.io.ByteArrayOutputStream)(recoveredValue1463)).write((int)(recoveredValue1468));
                                                            
                                                            break joinrecoveredValue1473;
                                                         }
                                                         }
                                                         int recoveredValue1476 = ((java.io.ByteArrayOutputStream)(recoveredValue1463)).size();
                                                         int recoveredValue1477 = (recoveredValue1476 + 1);
                                                         long recoveredValue1478 = (long)(recoveredValue1477);
                                                         this.spr_u251A__u2339_((long)(recoveredValue1478));
                                                         joinrecoveredValue1479: {
                                                   if (recoveredValue1467 != 7) {
                                                            int recoveredValue1480 = (recoveredValue1467 + 1);
                                                            ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1480));
                                                            
                                                            break joinrecoveredValue1479;
                                                         } else {
                                                            ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                            
                                                            break joinrecoveredValue1479;
                                                         }
                                                         }
                                                         byte[] recoveredValue1483 = ((java.io.ByteArrayOutputStream)(recoveredValue1463)).toByteArray();
                                                         ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1483));
                                                         int recoveredValue1484 = (int)(recoveredValue1453);
                                                         int recoveredValue1485 = (int)(recoveredValue1453);
                                                         looprecoveredValue1486: while (true) {
                                                            int recoveredValue1487 = ((java.util.List)(recoveredValue1451)).size();
                                                            if (recoveredValue1485 >= recoveredValue1487) {
                                                               java.lang.String recoveredValue1488 = "";
                                                               java.io.OutputStream recoveredValue1489 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                               ((java.io.OutputStream)(recoveredValue1489)).flush();
                                                               java.lang.String recoveredValue1490 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1488));
                                                               ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1490));
                                                               return;
                                                            } else {
                                                               int recoveredValue1491 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                               joinrecoveredValue1492: {
                                                         if (recoveredValue1484 >= recoveredValue1491) {
                                                                  
                                                                  break joinrecoveredValue1492;
                                                               } else {
                                                                  com.spire.presentation.packages.sprenh recoveredValue1494 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                                  com.spire.presentation.packages.sprco recoveredValue1495 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1484));
                                                                  boolean recoveredValue1496 = ((com.spire.presentation.packages.sprenh)(recoveredValue1494)).equals((java.lang.Object)(recoveredValue1495));
                                                                  if ((recoveredValue1496 ? 1 : 0) != 0) {
                                                                     
                                                                     break joinrecoveredValue1492;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprco recoveredValue1498 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1484));
                                                                     java.lang.Object recoveredValue1499 = ((java.util.List)(recoveredValue1451)).get((int)(recoveredValue1484));
                                                                     com.spire.presentation.packages.sprvlh recoveredValue1500 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1499));
                                                                     ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1498), (com.spire.presentation.packages.sprvlh)(recoveredValue1500));
                                                                     
                                                                     break joinrecoveredValue1492;
                                                                  }
                                                               }
                                                               }
                                                               int recoveredValue1502 = recoveredValue1484 + (1);
                                                               int recoveredValue1503 = (int)(recoveredValue1502);
                                                               int recoveredValue1504 = (int)(recoveredValue1502);
                                                               recoveredValue1484 = recoveredValue1503;
                                                               recoveredValue1485 = recoveredValue1504;
                                                               continue looprecoveredValue1486;
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue1510;
                                                         int recoveredValue1511;
                                                         joinrecoveredValue1505: {
                                                   if (recoveredValue1467 >= 0) {
                                                            recoveredValue1510 = (int)(recoveredValue1467);
                                                   recoveredValue1511 = (int)(recoveredValue1468);
                                                            break joinrecoveredValue1505;
                                                         } else {
                                                            ((java.io.ByteArrayOutputStream)(recoveredValue1463)).write((int)(recoveredValue1468));
                                                            int recoveredValue1507 = 7;
                                                            int recoveredValue1508 = 0;
                                                            recoveredValue1510 = (int)(recoveredValue1507);
                                                   recoveredValue1511 = (int)(recoveredValue1508);
                                                            break joinrecoveredValue1505;
                                                         }
                                                         }
                                                         int recoveredValue1512 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                         int recoveredValue1524;
                                                         joinrecoveredValue1513: {
                                                   if (recoveredValue1469 >= recoveredValue1512) {
                                                            recoveredValue1524 = (int)(recoveredValue1511);
                                                            break joinrecoveredValue1513;
                                                         } else {
                                                            com.spire.presentation.packages.sprenh recoveredValue1515 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                            com.spire.presentation.packages.sprco recoveredValue1516 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1469));
                                                            boolean recoveredValue1517 = ((com.spire.presentation.packages.sprenh)(recoveredValue1515)).equals((java.lang.Object)(recoveredValue1516));
                                                            if ((recoveredValue1517 ? 1 : 0) != 0) {
                                                               recoveredValue1524 = (int)(recoveredValue1511);
                                                               break joinrecoveredValue1513;
                                                            } else {
                                                               int[] recoveredValue1519 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                               int recoveredValue1520 = recoveredValue1519[recoveredValue1510];
                                                               int recoveredValue1521 = (recoveredValue1511 | recoveredValue1520);
                                                               int recoveredValue1522 = recoveredValue1521;
                                                               recoveredValue1524 = (int)(recoveredValue1522);
                                                               break joinrecoveredValue1513;
                                                            }
                                                         }
                                                         }
                                                         int recoveredValue1525 = recoveredValue1510 + (-1);
                                                         int recoveredValue1526 = recoveredValue1469 + (1);
                                                         int recoveredValue1527 = (int)(recoveredValue1525);
                                                         int recoveredValue1528 = (int)(recoveredValue1524);
                                                         int recoveredValue1529 = (int)(recoveredValue1526);
                                                         int recoveredValue1530 = (int)(recoveredValue1526);
                                                         recoveredValue1467 = recoveredValue1527;
                                                         recoveredValue1468 = recoveredValue1528;
                                                         recoveredValue1469 = recoveredValue1529;
                                                         recoveredValue1470 = recoveredValue1530;
                                                         continue looprecoveredValue1471;
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.util.List recoveredValue1531 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                                java.lang.Object recoveredValue1532 = ((java.util.List)(recoveredValue1531)).get((int)(recoveredValue1453));
                                                com.spire.presentation.packages.sprvlh recoveredValue1533 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1532));
                                                com.spire.presentation.packages.sprvlh recoveredValue1534 = recoveredValue1533;
                                                com.spire.presentation.packages.sprvhh recoveredValue1535 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1533)).spr_u2583__u232E_();
                                                com.spire.presentation.packages.sprvhh recoveredValue1536 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                                if (((java.lang.Object)(recoveredValue1535)) != ((java.lang.Object)(recoveredValue1536))) {
                                                   int recoveredValue1537 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1534)).spr_u253A__u2339_();
                                                   if (recoveredValue1537 <= 0) {
                                                      com.spire.presentation.packages.sprco recoveredValue1538 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1453));
                                                      com.spire.presentation.packages.sprco recoveredValue1539 = recoveredValue1538;
                                                      com.spire.presentation.packages.spraj recoveredValue1540 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1534)).spr_u2159__u2339_();
                                                      com.spire.presentation.packages.sprvlh recoveredValue1549;
                                                      joinrecoveredValue1541: {
                                                if (recoveredValue1540 == null) {
                                                         recoveredValue1549 = (com.spire.presentation.packages.sprvlh)(recoveredValue1534);
                                                         break joinrecoveredValue1541;
                                                      } else {
                                                         com.spire.presentation.packages.spraj recoveredValue1543 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1534)).spr_u2159__u2339_();
                                                         com.spire.presentation.packages.sprbmh recoveredValue1545 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                                         com.spire.presentation.packages.sprvlh recoveredValue1546 = ((com.spire.presentation.packages.spraj)(recoveredValue1543)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue1545));
                                                         com.spire.presentation.packages.sprvlh recoveredValue1547 = recoveredValue1546;
                                                         recoveredValue1549 = (com.spire.presentation.packages.sprvlh)(recoveredValue1547);
                                                         break joinrecoveredValue1541;
                                                      }
                                                      }
                                                      com.spire.presentation.packages.sprco recoveredValue1550 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1549)).spr_u258F__u232E_();
                                                      joinrecoveredValue1551: {
                                                if (recoveredValue1550 == null) {
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1539), (com.spire.presentation.packages.sprvlh)(recoveredValue1549));
                                                         
                                                         break joinrecoveredValue1551;
                                                      } else {
                                                         com.spire.presentation.packages.sprco recoveredValue1553 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1549)).spr_u258F__u232E_();
                                                         boolean recoveredValue1554 = ((java.lang.Object)(recoveredValue1553)).equals((java.lang.Object)(recoveredValue1539));
                                                         if ((recoveredValue1554 ? 1 : 0) == 0) {
                                                            ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1539), (com.spire.presentation.packages.sprvlh)(recoveredValue1549));
                                                            
                                                            break joinrecoveredValue1551;
                                                         } else {
                                                            
                                                            break joinrecoveredValue1551;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue1557 = recoveredValue1453 + (1);
                                                      int recoveredValue1558 = (int)(recoveredValue1557);
                                                      int recoveredValue1559 = (int)(recoveredValue1557);
                                                      recoveredValue1453 = recoveredValue1558;
                                                      recoveredValue1454 = recoveredValue1559;
                                                      continue looprecoveredValue1455;
                                                   } else {
                                                      if (recoveredValue1108 == 0) {
                                                         java.lang.String recoveredValue1560 = "";
                                                         java.io.OutputStream recoveredValue1561 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                         ((java.io.OutputStream)(recoveredValue1561)).flush();
                                                         java.lang.String recoveredValue1562 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1560));
                                                         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1562));
                                                         return;
                                                      } else {
                                                         int recoveredValue1563 = recoveredValue1453;
                                                         java.io.ByteArrayOutputStream recoveredValue1565 = new java.io.ByteArrayOutputStream();
                                                         java.io.ByteArrayOutputStream recoveredValue1566 = recoveredValue1565;
                                                         int recoveredValue1567 = 7;
                                                         int recoveredValue1568 = 0;
                                                         int recoveredValue1569 = recoveredValue1563;
                                                         int recoveredValue1570 = (int)(recoveredValue1567);
                                                         int recoveredValue1571 = (int)(recoveredValue1568);
                                                         int recoveredValue1572 = (int)(recoveredValue1569);
                                                         int recoveredValue1573 = (int)(recoveredValue1563);
                                                         looprecoveredValue1574: while (true) {
                                                            int recoveredValue1575 = ((java.util.List)(recoveredValue1451)).size();
                                                            if (recoveredValue1573 >= recoveredValue1575) {
                                                               joinrecoveredValue1576: {
                                                         if (recoveredValue1570 == 7) {
                                                                  
                                                                  break joinrecoveredValue1576;
                                                               } else {
                                                                  ((java.io.ByteArrayOutputStream)(recoveredValue1566)).write((int)(recoveredValue1571));
                                                                  
                                                                  break joinrecoveredValue1576;
                                                               }
                                                               }
                                                               int recoveredValue1579 = ((java.io.ByteArrayOutputStream)(recoveredValue1566)).size();
                                                               int recoveredValue1580 = (recoveredValue1579 + 1);
                                                               long recoveredValue1581 = (long)(recoveredValue1580);
                                                               this.spr_u251A__u2339_((long)(recoveredValue1581));
                                                               joinrecoveredValue1582: {
                                                         if (recoveredValue1570 != 7) {
                                                                  int recoveredValue1583 = (recoveredValue1570 + 1);
                                                                  ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1583));
                                                                  
                                                                  break joinrecoveredValue1582;
                                                               } else {
                                                                  ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                                  
                                                                  break joinrecoveredValue1582;
                                                               }
                                                               }
                                                               byte[] recoveredValue1586 = ((java.io.ByteArrayOutputStream)(recoveredValue1566)).toByteArray();
                                                               ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1586));
                                                               int recoveredValue1587 = (int)(recoveredValue1453);
                                                               int recoveredValue1588 = (int)(recoveredValue1453);
                                                               looprecoveredValue1589: while (true) {
                                                                  int recoveredValue1590 = ((java.util.List)(recoveredValue1451)).size();
                                                                  if (recoveredValue1588 >= recoveredValue1590) {
                                                                     java.lang.String recoveredValue1591 = "";
                                                                     java.io.OutputStream recoveredValue1592 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                                     ((java.io.OutputStream)(recoveredValue1592)).flush();
                                                                     java.lang.String recoveredValue1593 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1591));
                                                                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1593));
                                                                     return;
                                                                  } else {
                                                                     int recoveredValue1594 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                                     joinrecoveredValue1595: {
                                                               if (recoveredValue1587 >= recoveredValue1594) {
                                                                        
                                                                        break joinrecoveredValue1595;
                                                                     } else {
                                                                        com.spire.presentation.packages.sprenh recoveredValue1597 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                                        com.spire.presentation.packages.sprco recoveredValue1598 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1587));
                                                                        boolean recoveredValue1599 = ((com.spire.presentation.packages.sprenh)(recoveredValue1597)).equals((java.lang.Object)(recoveredValue1598));
                                                                        if ((recoveredValue1599 ? 1 : 0) != 0) {
                                                                           
                                                                           break joinrecoveredValue1595;
                                                                        } else {
                                                                           com.spire.presentation.packages.sprco recoveredValue1601 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1587));
                                                                           java.lang.Object recoveredValue1602 = ((java.util.List)(recoveredValue1451)).get((int)(recoveredValue1587));
                                                                           com.spire.presentation.packages.sprvlh recoveredValue1603 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1602));
                                                                           ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1601), (com.spire.presentation.packages.sprvlh)(recoveredValue1603));
                                                                           
                                                                           break joinrecoveredValue1595;
                                                                        }
                                                                     }
                                                                     }
                                                                     int recoveredValue1605 = recoveredValue1587 + (1);
                                                                     int recoveredValue1606 = (int)(recoveredValue1605);
                                                                     int recoveredValue1607 = (int)(recoveredValue1605);
                                                                     recoveredValue1587 = recoveredValue1606;
                                                                     recoveredValue1588 = recoveredValue1607;
                                                                     continue looprecoveredValue1589;
                                                                  }
                                                               }
                                                            } else {
                                                               int recoveredValue1613;
                                                               int recoveredValue1614;
                                                               joinrecoveredValue1608: {
                                                         if (recoveredValue1570 >= 0) {
                                                                  recoveredValue1613 = (int)(recoveredValue1570);
                                                         recoveredValue1614 = (int)(recoveredValue1571);
                                                                  break joinrecoveredValue1608;
                                                               } else {
                                                                  ((java.io.ByteArrayOutputStream)(recoveredValue1566)).write((int)(recoveredValue1571));
                                                                  int recoveredValue1610 = 7;
                                                                  int recoveredValue1611 = 0;
                                                                  recoveredValue1613 = (int)(recoveredValue1610);
                                                         recoveredValue1614 = (int)(recoveredValue1611);
                                                                  break joinrecoveredValue1608;
                                                               }
                                                               }
                                                               int recoveredValue1615 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                               int recoveredValue1627;
                                                               joinrecoveredValue1616: {
                                                         if (recoveredValue1572 >= recoveredValue1615) {
                                                                  recoveredValue1627 = (int)(recoveredValue1614);
                                                                  break joinrecoveredValue1616;
                                                               } else {
                                                                  com.spire.presentation.packages.sprenh recoveredValue1618 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                                  com.spire.presentation.packages.sprco recoveredValue1619 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1572));
                                                                  boolean recoveredValue1620 = ((com.spire.presentation.packages.sprenh)(recoveredValue1618)).equals((java.lang.Object)(recoveredValue1619));
                                                                  if ((recoveredValue1620 ? 1 : 0) != 0) {
                                                                     recoveredValue1627 = (int)(recoveredValue1614);
                                                                     break joinrecoveredValue1616;
                                                                  } else {
                                                                     int[] recoveredValue1622 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                                     int recoveredValue1623 = recoveredValue1622[recoveredValue1613];
                                                                     int recoveredValue1624 = (recoveredValue1614 | recoveredValue1623);
                                                                     int recoveredValue1625 = recoveredValue1624;
                                                                     recoveredValue1627 = (int)(recoveredValue1625);
                                                                     break joinrecoveredValue1616;
                                                                  }
                                                               }
                                                               }
                                                               int recoveredValue1628 = recoveredValue1613 + (-1);
                                                               int recoveredValue1629 = recoveredValue1572 + (1);
                                                               int recoveredValue1630 = (int)(recoveredValue1628);
                                                               int recoveredValue1631 = (int)(recoveredValue1627);
                                                               int recoveredValue1632 = (int)(recoveredValue1629);
                                                               int recoveredValue1633 = (int)(recoveredValue1629);
                                                               recoveredValue1570 = recoveredValue1630;
                                                               recoveredValue1571 = recoveredValue1631;
                                                               recoveredValue1572 = recoveredValue1632;
                                                               recoveredValue1573 = recoveredValue1633;
                                                               continue looprecoveredValue1574;
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue1634 = recoveredValue1453 + (1);
                                                   int recoveredValue1635 = (int)(recoveredValue1634);
                                                   int recoveredValue1636 = (int)(recoveredValue1634);
                                                   recoveredValue1453 = recoveredValue1635;
                                                   recoveredValue1454 = recoveredValue1636;
                                                   continue looprecoveredValue1455;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue1637 = recoveredValue1121 + (1);
                                       int recoveredValue1638 = (int)(recoveredValue1119);
                                       int recoveredValue1639 = (int)(recoveredValue1120);
                                       int recoveredValue1640 = (int)(recoveredValue1637);
                                       int recoveredValue1641 = (int)(recoveredValue1637);
                                       recoveredValue1119 = recoveredValue1638;
                                       recoveredValue1120 = recoveredValue1639;
                                       recoveredValue1121 = recoveredValue1640;
                                       recoveredValue1122 = recoveredValue1641;
                                       continue looprecoveredValue1123;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue1649;
                     joinrecoveredValue1642: {
               if (recoveredValue546 == 0) {
                        recoveredValue1649 = (int)(recoveredValue18);
                        break joinrecoveredValue1642;
                     } else {
                        int[] recoveredValue1644 = com.spire.presentation.packages.spridh.spr_u203C_;
                        int recoveredValue1645 = recoveredValue1644[recoveredValue17];
                        int recoveredValue1646 = (recoveredValue18 | recoveredValue1645);
                        int recoveredValue1647 = recoveredValue1646;
                        recoveredValue1649 = (int)(recoveredValue1647);
                        break joinrecoveredValue1642;
                     }
                     }
                     int recoveredValue1650 = recoveredValue17 + (-1);
                     int recoveredValue1651 = 0;
                     int recoveredValue1652 = (int)(recoveredValue1650);
                     int recoveredValue1653 = (int)(recoveredValue1649);
                     int recoveredValue1654 = (int)(recoveredValue1651);
                     int recoveredValue1655 = (int)(0);
                     looprecoveredValue1656: while (true) {
                        java.util.List recoveredValue1657 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                        int recoveredValue1658 = ((java.util.List)(recoveredValue1657)).size();
                        if (recoveredValue1655 >= recoveredValue1658) {
                           joinrecoveredValue1659: {
                     if (recoveredValue1652 == 7) {
                              
                              break joinrecoveredValue1659;
                           } else {
                              java.io.OutputStream recoveredValue1661 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                              ((java.io.OutputStream)(recoveredValue1661)).write((int)(recoveredValue1653));
                              
                              break joinrecoveredValue1659;
                           }
                           }
                           java.util.List recoveredValue1663 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                           java.util.List recoveredValue1664 = recoveredValue1663;
                           int recoveredValue1665 = 0;
                           int recoveredValue1666 = (int)(recoveredValue1665);
                           int recoveredValue1667 = (int)(0);
                           looprecoveredValue1668: while (true) {
                              int recoveredValue1669 = ((java.util.List)(recoveredValue1664)).size();
                              if (recoveredValue1667 >= recoveredValue1669) {
                                 if (recoveredValue546 == 0) {
                                    java.lang.String recoveredValue1670 = "";
                                    java.io.OutputStream recoveredValue1671 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                    ((java.io.OutputStream)(recoveredValue1671)).flush();
                                    java.lang.String recoveredValue1672 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1670));
                                    ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1672));
                                    return;
                                 } else {
                                    int recoveredValue1673 = recoveredValue1666;
                                    java.io.ByteArrayOutputStream recoveredValue1675 = new java.io.ByteArrayOutputStream();
                                    java.io.ByteArrayOutputStream recoveredValue1676 = recoveredValue1675;
                                    int recoveredValue1677 = 7;
                                    int recoveredValue1678 = 0;
                                    int recoveredValue1679 = recoveredValue1673;
                                    int recoveredValue1680 = (int)(recoveredValue1677);
                                    int recoveredValue1681 = (int)(recoveredValue1678);
                                    int recoveredValue1682 = (int)(recoveredValue1679);
                                    int recoveredValue1683 = (int)(recoveredValue1673);
                                    looprecoveredValue1684: while (true) {
                                       int recoveredValue1685 = ((java.util.List)(recoveredValue1664)).size();
                                       if (recoveredValue1683 >= recoveredValue1685) {
                                          joinrecoveredValue1686: {
                                    if (recoveredValue1680 == 7) {
                                             
                                             break joinrecoveredValue1686;
                                          } else {
                                             ((java.io.ByteArrayOutputStream)(recoveredValue1676)).write((int)(recoveredValue1681));
                                             
                                             break joinrecoveredValue1686;
                                          }
                                          }
                                          int recoveredValue1689 = ((java.io.ByteArrayOutputStream)(recoveredValue1676)).size();
                                          int recoveredValue1690 = (recoveredValue1689 + 1);
                                          long recoveredValue1691 = (long)(recoveredValue1690);
                                          this.spr_u251A__u2339_((long)(recoveredValue1691));
                                          joinrecoveredValue1692: {
                                    if (recoveredValue1680 != 7) {
                                             int recoveredValue1693 = (recoveredValue1680 + 1);
                                             ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1693));
                                             
                                             break joinrecoveredValue1692;
                                          } else {
                                             ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                             
                                             break joinrecoveredValue1692;
                                          }
                                          }
                                          byte[] recoveredValue1696 = ((java.io.ByteArrayOutputStream)(recoveredValue1676)).toByteArray();
                                          ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1696));
                                          int recoveredValue1697 = (int)(recoveredValue1666);
                                          int recoveredValue1698 = (int)(recoveredValue1666);
                                          looprecoveredValue1699: while (true) {
                                             int recoveredValue1700 = ((java.util.List)(recoveredValue1664)).size();
                                             if (recoveredValue1698 >= recoveredValue1700) {
                                                java.lang.String recoveredValue1701 = "";
                                                java.io.OutputStream recoveredValue1702 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                ((java.io.OutputStream)(recoveredValue1702)).flush();
                                                java.lang.String recoveredValue1703 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1701));
                                                ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1703));
                                                return;
                                             } else {
                                                int recoveredValue1704 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                joinrecoveredValue1705: {
                                          if (recoveredValue1697 >= recoveredValue1704) {
                                                   
                                                   break joinrecoveredValue1705;
                                                } else {
                                                   com.spire.presentation.packages.sprenh recoveredValue1707 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                   com.spire.presentation.packages.sprco recoveredValue1708 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1697));
                                                   boolean recoveredValue1709 = ((com.spire.presentation.packages.sprenh)(recoveredValue1707)).equals((java.lang.Object)(recoveredValue1708));
                                                   if ((recoveredValue1709 ? 1 : 0) != 0) {
                                                      
                                                      break joinrecoveredValue1705;
                                                   } else {
                                                      com.spire.presentation.packages.sprco recoveredValue1711 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1697));
                                                      java.lang.Object recoveredValue1712 = ((java.util.List)(recoveredValue1664)).get((int)(recoveredValue1697));
                                                      com.spire.presentation.packages.sprvlh recoveredValue1713 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1712));
                                                      ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1711), (com.spire.presentation.packages.sprvlh)(recoveredValue1713));
                                                      
                                                      break joinrecoveredValue1705;
                                                   }
                                                }
                                                }
                                                int recoveredValue1715 = recoveredValue1697 + (1);
                                                int recoveredValue1716 = (int)(recoveredValue1715);
                                                int recoveredValue1717 = (int)(recoveredValue1715);
                                                recoveredValue1697 = recoveredValue1716;
                                                recoveredValue1698 = recoveredValue1717;
                                                continue looprecoveredValue1699;
                                             }
                                          }
                                       } else {
                                          int recoveredValue1723;
                                          int recoveredValue1724;
                                          joinrecoveredValue1718: {
                                    if (recoveredValue1680 >= 0) {
                                             recoveredValue1723 = (int)(recoveredValue1680);
                                    recoveredValue1724 = (int)(recoveredValue1681);
                                             break joinrecoveredValue1718;
                                          } else {
                                             ((java.io.ByteArrayOutputStream)(recoveredValue1676)).write((int)(recoveredValue1681));
                                             int recoveredValue1720 = 7;
                                             int recoveredValue1721 = 0;
                                             recoveredValue1723 = (int)(recoveredValue1720);
                                    recoveredValue1724 = (int)(recoveredValue1721);
                                             break joinrecoveredValue1718;
                                          }
                                          }
                                          int recoveredValue1725 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                          int recoveredValue1737;
                                          joinrecoveredValue1726: {
                                    if (recoveredValue1682 >= recoveredValue1725) {
                                             recoveredValue1737 = (int)(recoveredValue1724);
                                             break joinrecoveredValue1726;
                                          } else {
                                             com.spire.presentation.packages.sprenh recoveredValue1728 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                             com.spire.presentation.packages.sprco recoveredValue1729 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1682));
                                             boolean recoveredValue1730 = ((com.spire.presentation.packages.sprenh)(recoveredValue1728)).equals((java.lang.Object)(recoveredValue1729));
                                             if ((recoveredValue1730 ? 1 : 0) != 0) {
                                                recoveredValue1737 = (int)(recoveredValue1724);
                                                break joinrecoveredValue1726;
                                             } else {
                                                int[] recoveredValue1732 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                int recoveredValue1733 = recoveredValue1732[recoveredValue1723];
                                                int recoveredValue1734 = (recoveredValue1724 | recoveredValue1733);
                                                int recoveredValue1735 = recoveredValue1734;
                                                recoveredValue1737 = (int)(recoveredValue1735);
                                                break joinrecoveredValue1726;
                                             }
                                          }
                                          }
                                          int recoveredValue1738 = recoveredValue1723 + (-1);
                                          int recoveredValue1739 = recoveredValue1682 + (1);
                                          int recoveredValue1740 = (int)(recoveredValue1738);
                                          int recoveredValue1741 = (int)(recoveredValue1737);
                                          int recoveredValue1742 = (int)(recoveredValue1739);
                                          int recoveredValue1743 = (int)(recoveredValue1739);
                                          recoveredValue1680 = recoveredValue1740;
                                          recoveredValue1681 = recoveredValue1741;
                                          recoveredValue1682 = recoveredValue1742;
                                          recoveredValue1683 = recoveredValue1743;
                                          continue looprecoveredValue1684;
                                       }
                                    }
                                 }
                              } else {
                                 java.util.List recoveredValue1744 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                 java.lang.Object recoveredValue1745 = ((java.util.List)(recoveredValue1744)).get((int)(recoveredValue1666));
                                 com.spire.presentation.packages.sprvlh recoveredValue1746 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1745));
                                 com.spire.presentation.packages.sprvlh recoveredValue1747 = recoveredValue1746;
                                 com.spire.presentation.packages.sprvhh recoveredValue1748 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1746)).spr_u2583__u232E_();
                                 com.spire.presentation.packages.sprvhh recoveredValue1749 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                 if (((java.lang.Object)(recoveredValue1748)) != ((java.lang.Object)(recoveredValue1749))) {
                                    int recoveredValue1750 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1747)).spr_u253A__u2339_();
                                    if (recoveredValue1750 <= 0) {
                                       com.spire.presentation.packages.sprco recoveredValue1751 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1666));
                                       com.spire.presentation.packages.sprco recoveredValue1752 = recoveredValue1751;
                                       com.spire.presentation.packages.spraj recoveredValue1753 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1747)).spr_u2159__u2339_();
                                       com.spire.presentation.packages.sprvlh recoveredValue1762;
                                       joinrecoveredValue1754: {
                                 if (recoveredValue1753 == null) {
                                          recoveredValue1762 = (com.spire.presentation.packages.sprvlh)(recoveredValue1747);
                                          break joinrecoveredValue1754;
                                       } else {
                                          com.spire.presentation.packages.spraj recoveredValue1756 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1747)).spr_u2159__u2339_();
                                          com.spire.presentation.packages.sprbmh recoveredValue1758 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                          com.spire.presentation.packages.sprvlh recoveredValue1759 = ((com.spire.presentation.packages.spraj)(recoveredValue1756)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue1758));
                                          com.spire.presentation.packages.sprvlh recoveredValue1760 = recoveredValue1759;
                                          recoveredValue1762 = (com.spire.presentation.packages.sprvlh)(recoveredValue1760);
                                          break joinrecoveredValue1754;
                                       }
                                       }
                                       com.spire.presentation.packages.sprco recoveredValue1763 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1762)).spr_u258F__u232E_();
                                       joinrecoveredValue1764: {
                                 if (recoveredValue1763 == null) {
                                          ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1752), (com.spire.presentation.packages.sprvlh)(recoveredValue1762));
                                          
                                          break joinrecoveredValue1764;
                                       } else {
                                          com.spire.presentation.packages.sprco recoveredValue1766 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1762)).spr_u258F__u232E_();
                                          boolean recoveredValue1767 = ((java.lang.Object)(recoveredValue1766)).equals((java.lang.Object)(recoveredValue1752));
                                          if ((recoveredValue1767 ? 1 : 0) == 0) {
                                             ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1752), (com.spire.presentation.packages.sprvlh)(recoveredValue1762));
                                             
                                             break joinrecoveredValue1764;
                                          } else {
                                             
                                             break joinrecoveredValue1764;
                                          }
                                       }
                                       }
                                       int recoveredValue1770 = recoveredValue1666 + (1);
                                       int recoveredValue1771 = (int)(recoveredValue1770);
                                       int recoveredValue1772 = (int)(recoveredValue1770);
                                       recoveredValue1666 = recoveredValue1771;
                                       recoveredValue1667 = recoveredValue1772;
                                       continue looprecoveredValue1668;
                                    } else {
                                       if (recoveredValue546 == 0) {
                                          java.lang.String recoveredValue1773 = "";
                                          java.io.OutputStream recoveredValue1774 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                          ((java.io.OutputStream)(recoveredValue1774)).flush();
                                          java.lang.String recoveredValue1775 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1773));
                                          ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1775));
                                          return;
                                       } else {
                                          int recoveredValue1776 = recoveredValue1666;
                                          java.io.ByteArrayOutputStream recoveredValue1778 = new java.io.ByteArrayOutputStream();
                                          java.io.ByteArrayOutputStream recoveredValue1779 = recoveredValue1778;
                                          int recoveredValue1780 = 7;
                                          int recoveredValue1781 = 0;
                                          int recoveredValue1782 = recoveredValue1776;
                                          int recoveredValue1783 = (int)(recoveredValue1780);
                                          int recoveredValue1784 = (int)(recoveredValue1781);
                                          int recoveredValue1785 = (int)(recoveredValue1782);
                                          int recoveredValue1786 = (int)(recoveredValue1776);
                                          looprecoveredValue1787: while (true) {
                                             int recoveredValue1788 = ((java.util.List)(recoveredValue1664)).size();
                                             if (recoveredValue1786 >= recoveredValue1788) {
                                                joinrecoveredValue1789: {
                                          if (recoveredValue1783 == 7) {
                                                   
                                                   break joinrecoveredValue1789;
                                                } else {
                                                   ((java.io.ByteArrayOutputStream)(recoveredValue1779)).write((int)(recoveredValue1784));
                                                   
                                                   break joinrecoveredValue1789;
                                                }
                                                }
                                                int recoveredValue1792 = ((java.io.ByteArrayOutputStream)(recoveredValue1779)).size();
                                                int recoveredValue1793 = (recoveredValue1792 + 1);
                                                long recoveredValue1794 = (long)(recoveredValue1793);
                                                this.spr_u251A__u2339_((long)(recoveredValue1794));
                                                joinrecoveredValue1795: {
                                          if (recoveredValue1783 != 7) {
                                                   int recoveredValue1796 = (recoveredValue1783 + 1);
                                                   ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue1796));
                                                   
                                                   break joinrecoveredValue1795;
                                                } else {
                                                   ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                   
                                                   break joinrecoveredValue1795;
                                                }
                                                }
                                                byte[] recoveredValue1799 = ((java.io.ByteArrayOutputStream)(recoveredValue1779)).toByteArray();
                                                ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue1799));
                                                int recoveredValue1800 = (int)(recoveredValue1666);
                                                int recoveredValue1801 = (int)(recoveredValue1666);
                                                looprecoveredValue1802: while (true) {
                                                   int recoveredValue1803 = ((java.util.List)(recoveredValue1664)).size();
                                                   if (recoveredValue1801 >= recoveredValue1803) {
                                                      java.lang.String recoveredValue1804 = "";
                                                      java.io.OutputStream recoveredValue1805 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                      ((java.io.OutputStream)(recoveredValue1805)).flush();
                                                      java.lang.String recoveredValue1806 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1804));
                                                      ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1806));
                                                      return;
                                                   } else {
                                                      int recoveredValue1807 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                      joinrecoveredValue1808: {
                                                if (recoveredValue1800 >= recoveredValue1807) {
                                                         
                                                         break joinrecoveredValue1808;
                                                      } else {
                                                         com.spire.presentation.packages.sprenh recoveredValue1810 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                         com.spire.presentation.packages.sprco recoveredValue1811 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1800));
                                                         boolean recoveredValue1812 = ((com.spire.presentation.packages.sprenh)(recoveredValue1810)).equals((java.lang.Object)(recoveredValue1811));
                                                         if ((recoveredValue1812 ? 1 : 0) != 0) {
                                                            
                                                            break joinrecoveredValue1808;
                                                         } else {
                                                            com.spire.presentation.packages.sprco recoveredValue1814 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1800));
                                                            java.lang.Object recoveredValue1815 = ((java.util.List)(recoveredValue1664)).get((int)(recoveredValue1800));
                                                            com.spire.presentation.packages.sprvlh recoveredValue1816 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1815));
                                                            ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue1814), (com.spire.presentation.packages.sprvlh)(recoveredValue1816));
                                                            
                                                            break joinrecoveredValue1808;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue1818 = recoveredValue1800 + (1);
                                                      int recoveredValue1819 = (int)(recoveredValue1818);
                                                      int recoveredValue1820 = (int)(recoveredValue1818);
                                                      recoveredValue1800 = recoveredValue1819;
                                                      recoveredValue1801 = recoveredValue1820;
                                                      continue looprecoveredValue1802;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue1826;
                                                int recoveredValue1827;
                                                joinrecoveredValue1821: {
                                          if (recoveredValue1783 >= 0) {
                                                   recoveredValue1826 = (int)(recoveredValue1783);
                                          recoveredValue1827 = (int)(recoveredValue1784);
                                                   break joinrecoveredValue1821;
                                                } else {
                                                   ((java.io.ByteArrayOutputStream)(recoveredValue1779)).write((int)(recoveredValue1784));
                                                   int recoveredValue1823 = 7;
                                                   int recoveredValue1824 = 0;
                                                   recoveredValue1826 = (int)(recoveredValue1823);
                                          recoveredValue1827 = (int)(recoveredValue1824);
                                                   break joinrecoveredValue1821;
                                                }
                                                }
                                                int recoveredValue1828 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                int recoveredValue1840;
                                                joinrecoveredValue1829: {
                                          if (recoveredValue1785 >= recoveredValue1828) {
                                                   recoveredValue1840 = (int)(recoveredValue1827);
                                                   break joinrecoveredValue1829;
                                                } else {
                                                   com.spire.presentation.packages.sprenh recoveredValue1831 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                   com.spire.presentation.packages.sprco recoveredValue1832 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1785));
                                                   boolean recoveredValue1833 = ((com.spire.presentation.packages.sprenh)(recoveredValue1831)).equals((java.lang.Object)(recoveredValue1832));
                                                   if ((recoveredValue1833 ? 1 : 0) != 0) {
                                                      recoveredValue1840 = (int)(recoveredValue1827);
                                                      break joinrecoveredValue1829;
                                                   } else {
                                                      int[] recoveredValue1835 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                      int recoveredValue1836 = recoveredValue1835[recoveredValue1826];
                                                      int recoveredValue1837 = (recoveredValue1827 | recoveredValue1836);
                                                      int recoveredValue1838 = recoveredValue1837;
                                                      recoveredValue1840 = (int)(recoveredValue1838);
                                                      break joinrecoveredValue1829;
                                                   }
                                                }
                                                }
                                                int recoveredValue1841 = recoveredValue1826 + (-1);
                                                int recoveredValue1842 = recoveredValue1785 + (1);
                                                int recoveredValue1843 = (int)(recoveredValue1841);
                                                int recoveredValue1844 = (int)(recoveredValue1840);
                                                int recoveredValue1845 = (int)(recoveredValue1842);
                                                int recoveredValue1846 = (int)(recoveredValue1842);
                                                recoveredValue1783 = recoveredValue1843;
                                                recoveredValue1784 = recoveredValue1844;
                                                recoveredValue1785 = recoveredValue1845;
                                                recoveredValue1786 = recoveredValue1846;
                                                continue looprecoveredValue1787;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue1847 = recoveredValue1666 + (1);
                                    int recoveredValue1848 = (int)(recoveredValue1847);
                                    int recoveredValue1849 = (int)(recoveredValue1847);
                                    recoveredValue1666 = recoveredValue1848;
                                    recoveredValue1667 = recoveredValue1849;
                                    continue looprecoveredValue1668;
                                 }
                              }
                           }
                        } else {
                           java.util.List recoveredValue1850 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                           java.lang.Object recoveredValue1851 = ((java.util.List)(recoveredValue1850)).get((int)(recoveredValue1654));
                           com.spire.presentation.packages.sprvlh recoveredValue1852 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue1851));
                           com.spire.presentation.packages.sprvlh recoveredValue1853 = recoveredValue1852;
                           com.spire.presentation.packages.sprvhh recoveredValue1854 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1852)).spr_u2583__u232E_();
                           com.spire.presentation.packages.sprvhh recoveredValue1855 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                           if (((java.lang.Object)(recoveredValue1854)) != ((java.lang.Object)(recoveredValue1855))) {
                              int recoveredValue1856 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1853)).spr_u253A__u2339_();
                              if (recoveredValue1856 <= 0) {
                                 com.spire.presentation.packages.sprvlh recoveredValue1857 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue1853), (com.spire.presentation.packages.sprvlh)(arg1));
                                 com.spire.presentation.packages.sprvlh recoveredValue1858 = recoveredValue1857;
                                 com.spire.presentation.packages.spraj recoveredValue1859 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                                 com.spire.presentation.packages.sprvlh recoveredValue1870;
                                 joinrecoveredValue1860: {
                           if (recoveredValue1859 == null) {
                                    recoveredValue1870 = (com.spire.presentation.packages.sprvlh)(recoveredValue1858);
                                    break joinrecoveredValue1860;
                                 } else {
                                    com.spire.presentation.packages.spraj recoveredValue1862 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2159__u2339_();
                                    com.spire.presentation.packages.sprbmh recoveredValue1864 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                    com.spire.presentation.packages.sprvlh recoveredValue1865 = ((com.spire.presentation.packages.spraj)(recoveredValue1862)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue1864));
                                    com.spire.presentation.packages.sprvlh recoveredValue1866 = recoveredValue1865;
                                    com.spire.presentation.packages.sprvlh recoveredValue1867 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue1865), (com.spire.presentation.packages.sprvlh)(arg1));
                                    com.spire.presentation.packages.sprvlh recoveredValue1868 = recoveredValue1867;
                                    recoveredValue1870 = (com.spire.presentation.packages.sprvlh)(recoveredValue1868);
                                    break joinrecoveredValue1860;
                                 }
                                 }
                                 int recoveredValue1877;
                                 int recoveredValue1878;
                                 joinrecoveredValue1871: {
                           if (recoveredValue1652 >= 0) {
                                    recoveredValue1877 = (int)(recoveredValue1652);
                           recoveredValue1878 = (int)(recoveredValue1653);
                                    break joinrecoveredValue1871;
                                 } else {
                                    java.io.OutputStream recoveredValue1873 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                    ((java.io.OutputStream)(recoveredValue1873)).write((int)(recoveredValue1653));
                                    int recoveredValue1874 = 7;
                                    int recoveredValue1875 = 0;
                                    recoveredValue1877 = (int)(recoveredValue1874);
                           recoveredValue1878 = (int)(recoveredValue1875);
                                    break joinrecoveredValue1871;
                                 }
                                 }
                                 com.spire.presentation.packages.sprco recoveredValue1879 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1654));
                                 com.spire.presentation.packages.sprco recoveredValue1880 = recoveredValue1879;
                                 boolean recoveredValue1881 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u2546__u222B_();
                                 if ((recoveredValue1881 ? 1 : 0) == 0) {
                                    boolean recoveredValue1882 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u2546__u222B_();
                                    int recoveredValue1921;
                                    int recoveredValue1922;
                                    joinrecoveredValue1883: {
                              if ((recoveredValue1882 ? 1 : 0) != 0) {
                                       recoveredValue1921 = (int)(recoveredValue1877);
                              recoveredValue1922 = (int)(recoveredValue1878);
                                       break joinrecoveredValue1883;
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue1885 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1654));
                                       com.spire.presentation.packages.sprco recoveredValue1886 = recoveredValue1885;
                                       com.spire.presentation.packages.sprco recoveredValue1887 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                       int recoveredValue1918;
                                       joinrecoveredValue1888: {
                                 if (recoveredValue1887 == null) {
                                          com.spire.presentation.packages.sprenh recoveredValue1889 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          if (((java.lang.Object)(recoveredValue1880)) == ((java.lang.Object)(recoveredValue1889))) {
                                             recoveredValue1918 = (int)(recoveredValue1878);
                                             break joinrecoveredValue1888;
                                          } else {
                                             int[] recoveredValue1891 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue1892 = recoveredValue1891[recoveredValue1877];
                                             int recoveredValue1893 = (recoveredValue1878 | recoveredValue1892);
                                             int recoveredValue1894 = recoveredValue1893;
                                             recoveredValue1918 = (int)(recoveredValue1894);
                                             break joinrecoveredValue1888;
                                          }
                                       } else {
                                          boolean recoveredValue1896 = ((java.lang.Object)(recoveredValue1886) instanceof com.spire.presentation.packages.sprenh);
                                          if ((recoveredValue1896 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprco recoveredValue1897 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                             boolean recoveredValue1898 = ((java.lang.Object)(recoveredValue1897)).equals((java.lang.Object)(recoveredValue1886));
                                             if ((recoveredValue1898 ? 1 : 0) != 0) {
                                                recoveredValue1918 = (int)(recoveredValue1878);
                                                break joinrecoveredValue1888;
                                             } else {
                                                int[] recoveredValue1900 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                int recoveredValue1901 = recoveredValue1900[recoveredValue1877];
                                                int recoveredValue1902 = (recoveredValue1878 | recoveredValue1901);
                                                int recoveredValue1903 = recoveredValue1902;
                                                recoveredValue1918 = (int)(recoveredValue1903);
                                                break joinrecoveredValue1888;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprenh recoveredValue1905 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1886));
                                             boolean recoveredValue1906 = ((com.spire.presentation.packages.sprenh)(recoveredValue1905)).spr_u21C6__u2339_();
                                             if ((recoveredValue1906 ? 1 : 0) == 0) {
                                                recoveredValue1918 = (int)(recoveredValue1878);
                                                break joinrecoveredValue1888;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue1908 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1886));
                                                com.spire.presentation.packages.sprco recoveredValue1909 = ((com.spire.presentation.packages.sprenh)(recoveredValue1908)).spr_u2500_();
                                                com.spire.presentation.packages.sprco recoveredValue1910 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                                boolean recoveredValue1911 = ((java.lang.Object)(recoveredValue1909)).equals((java.lang.Object)(recoveredValue1910));
                                                if ((recoveredValue1911 ? 1 : 0) != 0) {
                                                   recoveredValue1918 = (int)(recoveredValue1878);
                                                   break joinrecoveredValue1888;
                                                } else {
                                                   int[] recoveredValue1913 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                   int recoveredValue1914 = recoveredValue1913[recoveredValue1877];
                                                   int recoveredValue1915 = (recoveredValue1878 | recoveredValue1914);
                                                   int recoveredValue1916 = recoveredValue1915;
                                                   recoveredValue1918 = (int)(recoveredValue1916);
                                                   break joinrecoveredValue1888;
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue1919 = recoveredValue1877 + (-1);
                                       recoveredValue1921 = (int)(recoveredValue1919);
                              recoveredValue1922 = (int)(recoveredValue1918);
                                       break joinrecoveredValue1883;
                                    }
                                    }
                                    int recoveredValue1923 = recoveredValue1654 + (1);
                                    int recoveredValue1924 = (int)(recoveredValue1921);
                                    int recoveredValue1925 = (int)(recoveredValue1922);
                                    int recoveredValue1926 = (int)(recoveredValue1923);
                                    int recoveredValue1927 = (int)(recoveredValue1923);
                                    recoveredValue1652 = recoveredValue1924;
                                    recoveredValue1653 = recoveredValue1925;
                                    recoveredValue1654 = recoveredValue1926;
                                    recoveredValue1655 = recoveredValue1927;
                                    continue looprecoveredValue1656;
                                 } else {
                                    boolean recoveredValue1928 = ((java.lang.Object)(recoveredValue1880) instanceof com.spire.presentation.packages.sprenh);
                                    if (!((recoveredValue1928 ? 1 : 0) == 0)) {
                                       java.lang.IllegalStateException recoveredValue1932 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("|qnvsg=`xbhvspx3x\u007fx~x}i3i{|g=zn3ovlftaxw=qd3rvo3yv{zszizr}"))))));
                                       throw recoveredValue1932;
                                    }
                                    boolean recoveredValue1933 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u2546__u222B_();
                                    int recoveredValue1972;
                                    int recoveredValue1973;
                                    joinrecoveredValue1934: {
                              if ((recoveredValue1933 ? 1 : 0) != 0) {
                                       recoveredValue1972 = (int)(recoveredValue1877);
                              recoveredValue1973 = (int)(recoveredValue1878);
                                       break joinrecoveredValue1934;
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue1936 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1654));
                                       com.spire.presentation.packages.sprco recoveredValue1937 = recoveredValue1936;
                                       com.spire.presentation.packages.sprco recoveredValue1938 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                       int recoveredValue1969;
                                       joinrecoveredValue1939: {
                                 if (recoveredValue1938 == null) {
                                          com.spire.presentation.packages.sprenh recoveredValue1940 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          if (((java.lang.Object)(recoveredValue1880)) == ((java.lang.Object)(recoveredValue1940))) {
                                             recoveredValue1969 = (int)(recoveredValue1878);
                                             break joinrecoveredValue1939;
                                          } else {
                                             int[] recoveredValue1942 = com.spire.presentation.packages.spridh.spr_u203C_;
                                             int recoveredValue1943 = recoveredValue1942[recoveredValue1877];
                                             int recoveredValue1944 = (recoveredValue1878 | recoveredValue1943);
                                             int recoveredValue1945 = recoveredValue1944;
                                             recoveredValue1969 = (int)(recoveredValue1945);
                                             break joinrecoveredValue1939;
                                          }
                                       } else {
                                          boolean recoveredValue1947 = ((java.lang.Object)(recoveredValue1937) instanceof com.spire.presentation.packages.sprenh);
                                          if ((recoveredValue1947 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprco recoveredValue1948 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                             boolean recoveredValue1949 = ((java.lang.Object)(recoveredValue1948)).equals((java.lang.Object)(recoveredValue1937));
                                             if ((recoveredValue1949 ? 1 : 0) != 0) {
                                                recoveredValue1969 = (int)(recoveredValue1878);
                                                break joinrecoveredValue1939;
                                             } else {
                                                int[] recoveredValue1951 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                int recoveredValue1952 = recoveredValue1951[recoveredValue1877];
                                                int recoveredValue1953 = (recoveredValue1878 | recoveredValue1952);
                                                int recoveredValue1954 = recoveredValue1953;
                                                recoveredValue1969 = (int)(recoveredValue1954);
                                                break joinrecoveredValue1939;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprenh recoveredValue1956 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1937));
                                             boolean recoveredValue1957 = ((com.spire.presentation.packages.sprenh)(recoveredValue1956)).spr_u21C6__u2339_();
                                             if ((recoveredValue1957 ? 1 : 0) == 0) {
                                                recoveredValue1969 = (int)(recoveredValue1878);
                                                break joinrecoveredValue1939;
                                             } else {
                                                com.spire.presentation.packages.sprenh recoveredValue1959 = (com.spire.presentation.packages.sprenh)((java.lang.Object)(recoveredValue1937));
                                                com.spire.presentation.packages.sprco recoveredValue1960 = ((com.spire.presentation.packages.sprenh)(recoveredValue1959)).spr_u2500_();
                                                com.spire.presentation.packages.sprco recoveredValue1961 = ((com.spire.presentation.packages.sprvlh)(recoveredValue1870)).spr_u258F__u232E_();
                                                boolean recoveredValue1962 = ((java.lang.Object)(recoveredValue1960)).equals((java.lang.Object)(recoveredValue1961));
                                                if ((recoveredValue1962 ? 1 : 0) != 0) {
                                                   recoveredValue1969 = (int)(recoveredValue1878);
                                                   break joinrecoveredValue1939;
                                                } else {
                                                   int[] recoveredValue1964 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                   int recoveredValue1965 = recoveredValue1964[recoveredValue1877];
                                                   int recoveredValue1966 = (recoveredValue1878 | recoveredValue1965);
                                                   int recoveredValue1967 = recoveredValue1966;
                                                   recoveredValue1969 = (int)(recoveredValue1967);
                                                   break joinrecoveredValue1939;
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue1970 = recoveredValue1877 + (-1);
                                       recoveredValue1972 = (int)(recoveredValue1970);
                              recoveredValue1973 = (int)(recoveredValue1969);
                                       break joinrecoveredValue1934;
                                    }
                                    }
                                    int recoveredValue1974 = recoveredValue1654 + (1);
                                    int recoveredValue1975 = (int)(recoveredValue1972);
                                    int recoveredValue1976 = (int)(recoveredValue1973);
                                    int recoveredValue1977 = (int)(recoveredValue1974);
                                    int recoveredValue1978 = (int)(recoveredValue1974);
                                    recoveredValue1652 = recoveredValue1975;
                                    recoveredValue1653 = recoveredValue1976;
                                    recoveredValue1654 = recoveredValue1977;
                                    recoveredValue1655 = recoveredValue1978;
                                    continue looprecoveredValue1656;
                                 }
                              } else {
                                 joinrecoveredValue1979: {
                           if (recoveredValue1652 == 7) {
                                    
                                    break joinrecoveredValue1979;
                                 } else {
                                    java.io.OutputStream recoveredValue1981 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                    ((java.io.OutputStream)(recoveredValue1981)).write((int)(recoveredValue1653));
                                    
                                    break joinrecoveredValue1979;
                                 }
                                 }
                                 java.util.List recoveredValue1983 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                 java.util.List recoveredValue1984 = recoveredValue1983;
                                 int recoveredValue1985 = 0;
                                 int recoveredValue1986 = (int)(recoveredValue1985);
                                 int recoveredValue1987 = (int)(0);
                                 looprecoveredValue1988: while (true) {
                                    int recoveredValue1989 = ((java.util.List)(recoveredValue1984)).size();
                                    if (recoveredValue1987 >= recoveredValue1989) {
                                       if (recoveredValue546 == 0) {
                                          java.lang.String recoveredValue1990 = "";
                                          java.io.OutputStream recoveredValue1991 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                          ((java.io.OutputStream)(recoveredValue1991)).flush();
                                          java.lang.String recoveredValue1992 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue1990));
                                          ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue1992));
                                          return;
                                       } else {
                                          int recoveredValue1993 = recoveredValue1986;
                                          java.io.ByteArrayOutputStream recoveredValue1995 = new java.io.ByteArrayOutputStream();
                                          java.io.ByteArrayOutputStream recoveredValue1996 = recoveredValue1995;
                                          int recoveredValue1997 = 7;
                                          int recoveredValue1998 = 0;
                                          int recoveredValue1999 = recoveredValue1993;
                                          int recoveredValue2000 = (int)(recoveredValue1997);
                                          int recoveredValue2001 = (int)(recoveredValue1998);
                                          int recoveredValue2002 = (int)(recoveredValue1999);
                                          int recoveredValue2003 = (int)(recoveredValue1993);
                                          looprecoveredValue2004: while (true) {
                                             int recoveredValue2005 = ((java.util.List)(recoveredValue1984)).size();
                                             if (recoveredValue2003 >= recoveredValue2005) {
                                                joinrecoveredValue2006: {
                                          if (recoveredValue2000 == 7) {
                                                   
                                                   break joinrecoveredValue2006;
                                                } else {
                                                   ((java.io.ByteArrayOutputStream)(recoveredValue1996)).write((int)(recoveredValue2001));
                                                   
                                                   break joinrecoveredValue2006;
                                                }
                                                }
                                                int recoveredValue2009 = ((java.io.ByteArrayOutputStream)(recoveredValue1996)).size();
                                                int recoveredValue2010 = (recoveredValue2009 + 1);
                                                long recoveredValue2011 = (long)(recoveredValue2010);
                                                this.spr_u251A__u2339_((long)(recoveredValue2011));
                                                joinrecoveredValue2012: {
                                          if (recoveredValue2000 != 7) {
                                                   int recoveredValue2013 = (recoveredValue2000 + 1);
                                                   ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue2013));
                                                   
                                                   break joinrecoveredValue2012;
                                                } else {
                                                   ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                   
                                                   break joinrecoveredValue2012;
                                                }
                                                }
                                                byte[] recoveredValue2016 = ((java.io.ByteArrayOutputStream)(recoveredValue1996)).toByteArray();
                                                ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue2016));
                                                int recoveredValue2017 = (int)(recoveredValue1986);
                                                int recoveredValue2018 = (int)(recoveredValue1986);
                                                looprecoveredValue2019: while (true) {
                                                   int recoveredValue2020 = ((java.util.List)(recoveredValue1984)).size();
                                                   if (recoveredValue2018 >= recoveredValue2020) {
                                                      java.lang.String recoveredValue2021 = "";
                                                      java.io.OutputStream recoveredValue2022 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                      ((java.io.OutputStream)(recoveredValue2022)).flush();
                                                      java.lang.String recoveredValue2023 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2021));
                                                      ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2023));
                                                      return;
                                                   } else {
                                                      int recoveredValue2024 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                      joinrecoveredValue2025: {
                                                if (recoveredValue2017 >= recoveredValue2024) {
                                                         
                                                         break joinrecoveredValue2025;
                                                      } else {
                                                         com.spire.presentation.packages.sprenh recoveredValue2027 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                         com.spire.presentation.packages.sprco recoveredValue2028 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2017));
                                                         boolean recoveredValue2029 = ((com.spire.presentation.packages.sprenh)(recoveredValue2027)).equals((java.lang.Object)(recoveredValue2028));
                                                         if ((recoveredValue2029 ? 1 : 0) != 0) {
                                                            
                                                            break joinrecoveredValue2025;
                                                         } else {
                                                            com.spire.presentation.packages.sprco recoveredValue2031 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2017));
                                                            java.lang.Object recoveredValue2032 = ((java.util.List)(recoveredValue1984)).get((int)(recoveredValue2017));
                                                            com.spire.presentation.packages.sprvlh recoveredValue2033 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue2032));
                                                            ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2031), (com.spire.presentation.packages.sprvlh)(recoveredValue2033));
                                                            
                                                            break joinrecoveredValue2025;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue2035 = recoveredValue2017 + (1);
                                                      int recoveredValue2036 = (int)(recoveredValue2035);
                                                      int recoveredValue2037 = (int)(recoveredValue2035);
                                                      recoveredValue2017 = recoveredValue2036;
                                                      recoveredValue2018 = recoveredValue2037;
                                                      continue looprecoveredValue2019;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue2043;
                                                int recoveredValue2044;
                                                joinrecoveredValue2038: {
                                          if (recoveredValue2000 >= 0) {
                                                   recoveredValue2043 = (int)(recoveredValue2000);
                                          recoveredValue2044 = (int)(recoveredValue2001);
                                                   break joinrecoveredValue2038;
                                                } else {
                                                   ((java.io.ByteArrayOutputStream)(recoveredValue1996)).write((int)(recoveredValue2001));
                                                   int recoveredValue2040 = 7;
                                                   int recoveredValue2041 = 0;
                                                   recoveredValue2043 = (int)(recoveredValue2040);
                                          recoveredValue2044 = (int)(recoveredValue2041);
                                                   break joinrecoveredValue2038;
                                                }
                                                }
                                                int recoveredValue2045 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                int recoveredValue2057;
                                                joinrecoveredValue2046: {
                                          if (recoveredValue2002 >= recoveredValue2045) {
                                                   recoveredValue2057 = (int)(recoveredValue2044);
                                                   break joinrecoveredValue2046;
                                                } else {
                                                   com.spire.presentation.packages.sprenh recoveredValue2048 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                   com.spire.presentation.packages.sprco recoveredValue2049 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2002));
                                                   boolean recoveredValue2050 = ((com.spire.presentation.packages.sprenh)(recoveredValue2048)).equals((java.lang.Object)(recoveredValue2049));
                                                   if ((recoveredValue2050 ? 1 : 0) != 0) {
                                                      recoveredValue2057 = (int)(recoveredValue2044);
                                                      break joinrecoveredValue2046;
                                                   } else {
                                                      int[] recoveredValue2052 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                      int recoveredValue2053 = recoveredValue2052[recoveredValue2043];
                                                      int recoveredValue2054 = (recoveredValue2044 | recoveredValue2053);
                                                      int recoveredValue2055 = recoveredValue2054;
                                                      recoveredValue2057 = (int)(recoveredValue2055);
                                                      break joinrecoveredValue2046;
                                                   }
                                                }
                                                }
                                                int recoveredValue2058 = recoveredValue2043 + (-1);
                                                int recoveredValue2059 = recoveredValue2002 + (1);
                                                int recoveredValue2060 = (int)(recoveredValue2058);
                                                int recoveredValue2061 = (int)(recoveredValue2057);
                                                int recoveredValue2062 = (int)(recoveredValue2059);
                                                int recoveredValue2063 = (int)(recoveredValue2059);
                                                recoveredValue2000 = recoveredValue2060;
                                                recoveredValue2001 = recoveredValue2061;
                                                recoveredValue2002 = recoveredValue2062;
                                                recoveredValue2003 = recoveredValue2063;
                                                continue looprecoveredValue2004;
                                             }
                                          }
                                       }
                                    } else {
                                       java.util.List recoveredValue2064 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
                                       java.lang.Object recoveredValue2065 = ((java.util.List)(recoveredValue2064)).get((int)(recoveredValue1986));
                                       com.spire.presentation.packages.sprvlh recoveredValue2066 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue2065));
                                       com.spire.presentation.packages.sprvlh recoveredValue2067 = recoveredValue2066;
                                       com.spire.presentation.packages.sprvhh recoveredValue2068 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2066)).spr_u2583__u232E_();
                                       com.spire.presentation.packages.sprvhh recoveredValue2069 = com.spire.presentation.packages.sprvhh.spr_u2026_;
                                       if (((java.lang.Object)(recoveredValue2068)) != ((java.lang.Object)(recoveredValue2069))) {
                                          int recoveredValue2070 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2067)).spr_u253A__u2339_();
                                          if (recoveredValue2070 <= 0) {
                                             com.spire.presentation.packages.sprco recoveredValue2071 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue1986));
                                             com.spire.presentation.packages.sprco recoveredValue2072 = recoveredValue2071;
                                             com.spire.presentation.packages.spraj recoveredValue2073 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2067)).spr_u2159__u2339_();
                                             com.spire.presentation.packages.sprvlh recoveredValue2082;
                                             joinrecoveredValue2074: {
                                       if (recoveredValue2073 == null) {
                                                recoveredValue2082 = (com.spire.presentation.packages.sprvlh)(recoveredValue2067);
                                                break joinrecoveredValue2074;
                                             } else {
                                                com.spire.presentation.packages.spraj recoveredValue2076 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2067)).spr_u2159__u2339_();
                                                com.spire.presentation.packages.sprbmh recoveredValue2078 = new com.spire.presentation.packages.sprbmh((com.spire.presentation.packages.sprszm)(recoveredValue16));
                                                com.spire.presentation.packages.sprvlh recoveredValue2079 = ((com.spire.presentation.packages.spraj)(recoveredValue2076)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue2078));
                                                com.spire.presentation.packages.sprvlh recoveredValue2080 = recoveredValue2079;
                                                recoveredValue2082 = (com.spire.presentation.packages.sprvlh)(recoveredValue2080);
                                                break joinrecoveredValue2074;
                                             }
                                             }
                                             com.spire.presentation.packages.sprco recoveredValue2083 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2082)).spr_u258F__u232E_();
                                             joinrecoveredValue2084: {
                                       if (recoveredValue2083 == null) {
                                                ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2072), (com.spire.presentation.packages.sprvlh)(recoveredValue2082));
                                                
                                                break joinrecoveredValue2084;
                                             } else {
                                                com.spire.presentation.packages.sprco recoveredValue2086 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2082)).spr_u258F__u232E_();
                                                boolean recoveredValue2087 = ((java.lang.Object)(recoveredValue2086)).equals((java.lang.Object)(recoveredValue2072));
                                                if ((recoveredValue2087 ? 1 : 0) == 0) {
                                                   ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2072), (com.spire.presentation.packages.sprvlh)(recoveredValue2082));
                                                   
                                                   break joinrecoveredValue2084;
                                                } else {
                                                   
                                                   break joinrecoveredValue2084;
                                                }
                                             }
                                             }
                                             int recoveredValue2090 = recoveredValue1986 + (1);
                                             int recoveredValue2091 = (int)(recoveredValue2090);
                                             int recoveredValue2092 = (int)(recoveredValue2090);
                                             recoveredValue1986 = recoveredValue2091;
                                             recoveredValue1987 = recoveredValue2092;
                                             continue looprecoveredValue1988;
                                          } else {
                                             if (recoveredValue546 == 0) {
                                                java.lang.String recoveredValue2093 = "";
                                                java.io.OutputStream recoveredValue2094 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                ((java.io.OutputStream)(recoveredValue2094)).flush();
                                                java.lang.String recoveredValue2095 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2093));
                                                ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2095));
                                                return;
                                             } else {
                                                int recoveredValue2096 = recoveredValue1986;
                                                java.io.ByteArrayOutputStream recoveredValue2098 = new java.io.ByteArrayOutputStream();
                                                java.io.ByteArrayOutputStream recoveredValue2099 = recoveredValue2098;
                                                int recoveredValue2100 = 7;
                                                int recoveredValue2101 = 0;
                                                int recoveredValue2102 = recoveredValue2096;
                                                int recoveredValue2103 = (int)(recoveredValue2100);
                                                int recoveredValue2104 = (int)(recoveredValue2101);
                                                int recoveredValue2105 = (int)(recoveredValue2102);
                                                int recoveredValue2106 = (int)(recoveredValue2096);
                                                looprecoveredValue2107: while (true) {
                                                   int recoveredValue2108 = ((java.util.List)(recoveredValue1984)).size();
                                                   if (recoveredValue2106 >= recoveredValue2108) {
                                                      joinrecoveredValue2109: {
                                                if (recoveredValue2103 == 7) {
                                                         
                                                         break joinrecoveredValue2109;
                                                      } else {
                                                         ((java.io.ByteArrayOutputStream)(recoveredValue2099)).write((int)(recoveredValue2104));
                                                         
                                                         break joinrecoveredValue2109;
                                                      }
                                                      }
                                                      int recoveredValue2112 = ((java.io.ByteArrayOutputStream)(recoveredValue2099)).size();
                                                      int recoveredValue2113 = (recoveredValue2112 + 1);
                                                      long recoveredValue2114 = (long)(recoveredValue2113);
                                                      this.spr_u251A__u2339_((long)(recoveredValue2114));
                                                      joinrecoveredValue2115: {
                                                if (recoveredValue2103 != 7) {
                                                         int recoveredValue2116 = (recoveredValue2103 + 1);
                                                         ((com.spire.presentation.packages.spridh)(this)).write((int)(recoveredValue2116));
                                                         
                                                         break joinrecoveredValue2115;
                                                      } else {
                                                         ((com.spire.presentation.packages.spridh)(this)).write((int)(0));
                                                         
                                                         break joinrecoveredValue2115;
                                                      }
                                                      }
                                                      byte[] recoveredValue2119 = ((java.io.ByteArrayOutputStream)(recoveredValue2099)).toByteArray();
                                                      ((com.spire.presentation.packages.spridh)(this)).write((byte[])(recoveredValue2119));
                                                      int recoveredValue2120 = (int)(recoveredValue1986);
                                                      int recoveredValue2121 = (int)(recoveredValue1986);
                                                      looprecoveredValue2122: while (true) {
                                                         int recoveredValue2123 = ((java.util.List)(recoveredValue1984)).size();
                                                         if (recoveredValue2121 >= recoveredValue2123) {
                                                            java.lang.String recoveredValue2124 = "";
                                                            java.io.OutputStream recoveredValue2125 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                                                            ((java.io.OutputStream)(recoveredValue2125)).flush();
                                                            java.lang.String recoveredValue2126 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2124));
                                                            ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2126));
                                                            return;
                                                         } else {
                                                            int recoveredValue2127 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                            joinrecoveredValue2128: {
                                                      if (recoveredValue2120 >= recoveredValue2127) {
                                                               
                                                               break joinrecoveredValue2128;
                                                            } else {
                                                               com.spire.presentation.packages.sprenh recoveredValue2130 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                               com.spire.presentation.packages.sprco recoveredValue2131 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2120));
                                                               boolean recoveredValue2132 = ((com.spire.presentation.packages.sprenh)(recoveredValue2130)).equals((java.lang.Object)(recoveredValue2131));
                                                               if ((recoveredValue2132 ? 1 : 0) != 0) {
                                                                  
                                                                  break joinrecoveredValue2128;
                                                               } else {
                                                                  com.spire.presentation.packages.sprco recoveredValue2134 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2120));
                                                                  java.lang.Object recoveredValue2135 = ((java.util.List)(recoveredValue1984)).get((int)(recoveredValue2120));
                                                                  com.spire.presentation.packages.sprvlh recoveredValue2136 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue2135));
                                                                  ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2134), (com.spire.presentation.packages.sprvlh)(recoveredValue2136));
                                                                  
                                                                  break joinrecoveredValue2128;
                                                               }
                                                            }
                                                            }
                                                            int recoveredValue2138 = recoveredValue2120 + (1);
                                                            int recoveredValue2139 = (int)(recoveredValue2138);
                                                            int recoveredValue2140 = (int)(recoveredValue2138);
                                                            recoveredValue2120 = recoveredValue2139;
                                                            recoveredValue2121 = recoveredValue2140;
                                                            continue looprecoveredValue2122;
                                                         }
                                                      }
                                                   } else {
                                                      int recoveredValue2146;
                                                      int recoveredValue2147;
                                                      joinrecoveredValue2141: {
                                                if (recoveredValue2103 >= 0) {
                                                         recoveredValue2146 = (int)(recoveredValue2103);
                                                recoveredValue2147 = (int)(recoveredValue2104);
                                                         break joinrecoveredValue2141;
                                                      } else {
                                                         ((java.io.ByteArrayOutputStream)(recoveredValue2099)).write((int)(recoveredValue2104));
                                                         int recoveredValue2143 = 7;
                                                         int recoveredValue2144 = 0;
                                                         recoveredValue2146 = (int)(recoveredValue2143);
                                                recoveredValue2147 = (int)(recoveredValue2144);
                                                         break joinrecoveredValue2141;
                                                      }
                                                      }
                                                      int recoveredValue2148 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                                                      int recoveredValue2160;
                                                      joinrecoveredValue2149: {
                                                if (recoveredValue2105 >= recoveredValue2148) {
                                                         recoveredValue2160 = (int)(recoveredValue2147);
                                                         break joinrecoveredValue2149;
                                                      } else {
                                                         com.spire.presentation.packages.sprenh recoveredValue2151 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                                         com.spire.presentation.packages.sprco recoveredValue2152 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2026__u222B_((int)(recoveredValue2105));
                                                         boolean recoveredValue2153 = ((com.spire.presentation.packages.sprenh)(recoveredValue2151)).equals((java.lang.Object)(recoveredValue2152));
                                                         if ((recoveredValue2153 ? 1 : 0) != 0) {
                                                            recoveredValue2160 = (int)(recoveredValue2147);
                                                            break joinrecoveredValue2149;
                                                         } else {
                                                            int[] recoveredValue2155 = com.spire.presentation.packages.spridh.spr_u203C_;
                                                            int recoveredValue2156 = recoveredValue2155[recoveredValue2146];
                                                            int recoveredValue2157 = (recoveredValue2147 | recoveredValue2156);
                                                            int recoveredValue2158 = recoveredValue2157;
                                                            recoveredValue2160 = (int)(recoveredValue2158);
                                                            break joinrecoveredValue2149;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue2161 = recoveredValue2146 + (-1);
                                                      int recoveredValue2162 = recoveredValue2105 + (1);
                                                      int recoveredValue2163 = (int)(recoveredValue2161);
                                                      int recoveredValue2164 = (int)(recoveredValue2160);
                                                      int recoveredValue2165 = (int)(recoveredValue2162);
                                                      int recoveredValue2166 = (int)(recoveredValue2162);
                                                      recoveredValue2103 = recoveredValue2163;
                                                      recoveredValue2104 = recoveredValue2164;
                                                      recoveredValue2105 = recoveredValue2165;
                                                      recoveredValue2106 = recoveredValue2166;
                                                      continue looprecoveredValue2107;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue2167 = recoveredValue1986 + (1);
                                          int recoveredValue2168 = (int)(recoveredValue2167);
                                          int recoveredValue2169 = (int)(recoveredValue2167);
                                          recoveredValue1986 = recoveredValue2168;
                                          recoveredValue1987 = recoveredValue2169;
                                          continue looprecoveredValue1988;
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue2170 = recoveredValue1654 + (1);
                              int recoveredValue2171 = (int)(recoveredValue1652);
                              int recoveredValue2172 = (int)(recoveredValue1653);
                              int recoveredValue2173 = (int)(recoveredValue2170);
                              int recoveredValue2174 = (int)(recoveredValue2170);
                              recoveredValue1652 = recoveredValue2171;
                              recoveredValue1653 = recoveredValue2172;
                              recoveredValue1654 = recoveredValue2173;
                              recoveredValue1655 = recoveredValue2174;
                              continue looprecoveredValue1656;
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         case 3: {
         boolean recoveredValue2175 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.spridn);
         if ((recoveredValue2175 ? 1 : 0) == 0) {
            boolean recoveredValue2176 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprszm);
            if ((recoveredValue2176 ? 1 : 0) == 0) {
               java.lang.IllegalStateException recoveredValue2180 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(("1>7?016<1p5$t6;\"t\u0003\u0011\u0001\u000b\u001f\u0012p=#t>;$t1t3;> 1=>1\""))))));
               throw recoveredValue2180;
            } else {
               com.spire.presentation.packages.sprszm recoveredValue2181 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue5));
               java.util.Enumeration recoveredValue2182 = ((com.spire.presentation.packages.sprszm)(recoveredValue2181)).spr_u2532__u222B_();
               java.util.Enumeration recoveredValue2183 = recoveredValue2182;
               com.spire.presentation.packages.sprszm recoveredValue2184 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue5));
               int recoveredValue2185 = ((com.spire.presentation.packages.sprszm)(recoveredValue2184)).spr_u2339_();
               long recoveredValue2186 = (long)(recoveredValue2185);
               this.spr_u25A8__u232E_((long)(recoveredValue2186));
               com.spire.presentation.packages.sprvlh recoveredValue2187 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u233C__u2339_();
               com.spire.presentation.packages.sprvlh recoveredValue2188 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue2187), (com.spire.presentation.packages.sprvlh)(arg1));
               com.spire.presentation.packages.sprvlh recoveredValue2189 = recoveredValue2188;
               java.util.Enumeration recoveredValue2190 = (java.util.Enumeration)(recoveredValue2183);
               looprecoveredValue2191: while (true) {
                  boolean recoveredValue2192 = ((java.util.Enumeration)(recoveredValue2190)).hasMoreElements();
                  if ((recoveredValue2192 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue2193 = "";
                     java.io.OutputStream recoveredValue2194 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2194)).flush();
                     java.lang.String recoveredValue2195 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2193));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2195));
                     return;
                  } else {
                     java.lang.Object recoveredValue2196 = ((java.util.Enumeration)(recoveredValue2183)).nextElement();
                     java.lang.Object recoveredValue2197 = recoveredValue2196;
                     com.spire.presentation.packages.sprco recoveredValue2198 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue2197));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2198), (com.spire.presentation.packages.sprvlh)(recoveredValue2189));
                     java.util.Enumeration recoveredValue2199 = (java.util.Enumeration)(recoveredValue2183);
                     recoveredValue2190 = recoveredValue2199;
                     continue looprecoveredValue2191;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spridn recoveredValue2200 = (com.spire.presentation.packages.spridn)((java.lang.Object)(recoveredValue5));
            java.util.Enumeration recoveredValue2201 = ((com.spire.presentation.packages.spridn)(recoveredValue2200)).spr_u2532__u222B_();
            java.util.Enumeration recoveredValue2202 = recoveredValue2201;
            com.spire.presentation.packages.spridn recoveredValue2203 = (com.spire.presentation.packages.spridn)((java.lang.Object)(recoveredValue5));
            int recoveredValue2204 = ((com.spire.presentation.packages.spridn)(recoveredValue2203)).spr_u2339_();
            long recoveredValue2205 = (long)(recoveredValue2204);
            this.spr_u25A8__u232E_((long)(recoveredValue2205));
            com.spire.presentation.packages.sprvlh recoveredValue2206 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u233C__u2339_();
            com.spire.presentation.packages.sprvlh recoveredValue2207 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue2206), (com.spire.presentation.packages.sprvlh)(arg1));
            com.spire.presentation.packages.sprvlh recoveredValue2208 = recoveredValue2207;
            java.util.Enumeration recoveredValue2209 = (java.util.Enumeration)(recoveredValue2202);
            looprecoveredValue2210: while (true) {
               boolean recoveredValue2211 = ((java.util.Enumeration)(recoveredValue2209)).hasMoreElements();
               if ((recoveredValue2211 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue2212 = "";
                  java.io.OutputStream recoveredValue2213 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2213)).flush();
                  java.lang.String recoveredValue2214 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2212));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2214));
                  return;
               } else {
                  java.lang.Object recoveredValue2215 = ((java.util.Enumeration)(recoveredValue2202)).nextElement();
                  java.lang.Object recoveredValue2216 = recoveredValue2215;
                  com.spire.presentation.packages.sprco recoveredValue2217 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue2216));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2217), (com.spire.presentation.packages.sprvlh)(recoveredValue2208));
                  java.util.Enumeration recoveredValue2218 = (java.util.Enumeration)(recoveredValue2202);
                  recoveredValue2209 = recoveredValue2218;
                  continue looprecoveredValue2210;
               }
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.sprxgf recoveredValue2219 = ((com.spire.presentation.packages.sprco)(recoveredValue5)).spr_u201C_();
         com.spire.presentation.packages.sprxgf recoveredValue2220 = recoveredValue2219;
         com.spire.presentation.packages.sprpfh recoveredValue2222 = new com.spire.presentation.packages.sprpfh();
         com.spire.presentation.packages.sprpfh recoveredValue2223 = recoveredValue2222;
         java.lang.Object recoveredValue2224 = null;
         boolean recoveredValue2225 = ((java.lang.Object)(recoveredValue2220) instanceof com.spire.presentation.packages.sprnvm);
         if ((recoveredValue2225 ? 1 : 0) == 0) {
            java.lang.IllegalStateException recoveredValue2229 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("|s\u007fd3nfmcrai3irztxw=|\u007fyxpi`"))))));
            throw recoveredValue2229;
         } else {
            com.spire.presentation.packages.sprnvm recoveredValue2230 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue2220));
            com.spire.presentation.packages.sprnvm recoveredValue2231 = recoveredValue2230;
            int recoveredValue2232 = ((com.spire.presentation.packages.sprnvm)(recoveredValue2231)).spr_u251D__u2013_();
            int recoveredValue2233 = recoveredValue2232;
            int recoveredValue2234 = (recoveredValue2232 & 128);
            com.spire.presentation.packages.sprpfh recoveredValue2235 = ((com.spire.presentation.packages.sprpfh)(recoveredValue2223)).spr_u2030__u233B_((int)(recoveredValue2234));
            int recoveredValue2236 = (recoveredValue2233 & 64);
            com.spire.presentation.packages.sprpfh recoveredValue2237 = ((com.spire.presentation.packages.sprpfh)(recoveredValue2235)).spr_u2030__u233B_((int)(recoveredValue2236));
            int recoveredValue2238 = ((com.spire.presentation.packages.sprnvm)(recoveredValue2231)).spr_u2502__uFEFF__u2014_();
            int recoveredValue2239 = recoveredValue2238;
            com.spire.presentation.packages.sprqqe recoveredValue2240 = ((com.spire.presentation.packages.sprnvm)(recoveredValue2231)).spr_u2444__u2502_();
            com.spire.presentation.packages.sprxgf recoveredValue2241 = ((com.spire.presentation.packages.sprqqe)(recoveredValue2240)).spr_u201C_();
            com.spire.presentation.packages.sprxgf recoveredValue2242 = recoveredValue2241;
            joinrecoveredValue2243: {
      if (recoveredValue2239 > 63) {
               com.spire.presentation.packages.sprpfh recoveredValue2244 = ((com.spire.presentation.packages.sprpfh)(recoveredValue2223)).spr_u2447__u233A_((long)(255L), (int)(6));
               ((com.spire.presentation.packages.sprpfh)(recoveredValue2223)).spr_u222B__u233B_((int)(recoveredValue2239));
               
               break joinrecoveredValue2243;
            } else {
               long recoveredValue2246 = (long)(recoveredValue2239);
               com.spire.presentation.packages.sprpfh recoveredValue2247 = ((com.spire.presentation.packages.sprpfh)(recoveredValue2223)).spr_u2447__u233A_((long)(recoveredValue2246), (int)(6));
               
               break joinrecoveredValue2243;
            }
            }
            java.io.PrintWriter recoveredValue2249 = ((com.spire.presentation.packages.spridh)(this)).spr_u2031_;
            com.spire.presentation.packages.sprnvm recoveredValue2265;
            joinrecoveredValue2250: {
      if (recoveredValue2249 == null) {
               recoveredValue2265 = (com.spire.presentation.packages.sprnvm)(recoveredValue2231);
               break joinrecoveredValue2250;
            } else {
               boolean recoveredValue2252 = ((java.lang.Object)(recoveredValue2220) instanceof com.spire.presentation.packages.sprnvm);
               if ((recoveredValue2252 ? 1 : 0) == 0) {
                  recoveredValue2265 = (com.spire.presentation.packages.sprnvm)(recoveredValue2231);
                  break joinrecoveredValue2250;
               } else {
                  com.spire.presentation.packages.sprnvm recoveredValue2254 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue2220));
                  com.spire.presentation.packages.sprnvm recoveredValue2255 = recoveredValue2254;
                  int recoveredValue2256 = ((com.spire.presentation.packages.sprnvm)(recoveredValue2255)).spr_u251D__u2013_();
                  if (64 != recoveredValue2256) {
                     java.lang.String recoveredValue2257 = "^@";
                     java.lang.String recoveredValue2258 = com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(recoveredValue2257));
                     java.lang.String recoveredValue2259 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2258));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2259));
                     recoveredValue2265 = (com.spire.presentation.packages.sprnvm)(recoveredValue2255);
                     break joinrecoveredValue2250;
                  } else {
                     java.lang.String recoveredValue2261 = "\u0015\u0003";
                     java.lang.String recoveredValue2262 = com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(recoveredValue2261));
                     java.lang.String recoveredValue2263 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2262));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2263));
                     recoveredValue2265 = (com.spire.presentation.packages.sprnvm)(recoveredValue2255);
                     break joinrecoveredValue2250;
                  }
               }
            }
            }
            java.io.OutputStream recoveredValue2266 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            int recoveredValue2267 = ((com.spire.presentation.packages.sprpfh)(recoveredValue2223)).spr_u2595__u233A_((java.io.OutputStream)(recoveredValue2266));
            java.util.List recoveredValue2268 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
            java.lang.Object recoveredValue2269 = ((java.util.List)(recoveredValue2268)).get((int)(recoveredValue2239));
            com.spire.presentation.packages.sprvlh recoveredValue2270 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue2269));
            com.spire.presentation.packages.sprvlh recoveredValue2271 = recoveredValue2270;
            com.spire.presentation.packages.sprvlh recoveredValue2272 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue2270), (com.spire.presentation.packages.sprvlh)(arg1));
            com.spire.presentation.packages.sprvlh recoveredValue2273 = recoveredValue2272;
            int recoveredValue2274 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2272)).spr_u253A__u2339_();
            joinrecoveredValue2275: {
      if (recoveredValue2274 <= 0) {
               ((com.spire.presentation.packages.spridh)(this)).spr_u253D__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2242), (com.spire.presentation.packages.sprvlh)(recoveredValue2273));
               
               break joinrecoveredValue2275;
            } else {
               ((com.spire.presentation.packages.spridh)(this)).spr_u2580__u232E_((com.spire.presentation.packages.sprco)(recoveredValue2242), (com.spire.presentation.packages.sprvlh)(recoveredValue2273));
               
               break joinrecoveredValue2275;
            }
            }
            java.io.OutputStream recoveredValue2278 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2278)).flush();
            return;
         }
         }
         case 5: {
         boolean recoveredValue2279 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprktm);
         java.math.BigInteger recoveredValue2289;
         joinrecoveredValue2280: {
   if ((recoveredValue2279 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprqvg recoveredValue2281 = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            java.math.BigInteger recoveredValue2282 = ((com.spire.presentation.packages.sprqvg)(recoveredValue2281)).spr_u2540_();
            java.math.BigInteger recoveredValue2283 = recoveredValue2282;
            recoveredValue2289 = (java.math.BigInteger)(recoveredValue2283);
            break joinrecoveredValue2280;
         } else {
            com.spire.presentation.packages.sprktm recoveredValue2285 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            java.math.BigInteger recoveredValue2286 = ((com.spire.presentation.packages.sprktm)(recoveredValue2285)).spr_u2540_();
            java.math.BigInteger recoveredValue2287 = recoveredValue2286;
            recoveredValue2289 = (java.math.BigInteger)(recoveredValue2287);
            break joinrecoveredValue2280;
         }
         }
         java.util.List recoveredValue2290 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue2291 = ((java.util.List)(recoveredValue2290)).iterator();
         java.util.Iterator recoveredValue2292 = recoveredValue2291;
         looprecoveredValue2293: while (true) {
            boolean recoveredValue2294 = ((java.util.Iterator)(recoveredValue2292)).hasNext();
            if ((recoveredValue2294 ? 1 : 0) == 0) {
               java.lang.IllegalArgumentException recoveredValue2311 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(("5:%9p\"18%1p"))))))))).append((java.lang.Object)(recoveredValue2289))))).append((java.lang.String)((" ")))))).append((java.lang.String)((com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])((((java.math.BigInteger)(recoveredValue2289)).toByteArray()))))))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("3s|=zs3yv{zsvy3~{t\u007fy3qzng"))))))))).toString())));
               throw recoveredValue2311;
            } else {
               java.lang.Object recoveredValue2312 = ((java.util.Iterator)(recoveredValue2292)).next();
               com.spire.presentation.packages.sprvlh recoveredValue2313 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue2312));
               com.spire.presentation.packages.sprvlh recoveredValue2314 = recoveredValue2313;
               com.spire.presentation.packages.sprvlh recoveredValue2315 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue2313), (com.spire.presentation.packages.sprvlh)(arg1));
               com.spire.presentation.packages.sprvlh recoveredValue2316 = recoveredValue2315;
               java.math.BigInteger recoveredValue2317 = ((com.spire.presentation.packages.sprvlh)(recoveredValue2315)).spr_u2539__u2339_();
               boolean recoveredValue2318 = ((java.math.BigInteger)(recoveredValue2317)).equals((java.lang.Object)(recoveredValue2289));
               if ((recoveredValue2318 ? 1 : 0) == 0) {
                  continue looprecoveredValue2293;
               } else {
                  java.math.BigInteger recoveredValue2319 = java.math.BigInteger.valueOf((long)(127L));
                  int recoveredValue2320 = ((java.math.BigInteger)(recoveredValue2289)).compareTo((java.math.BigInteger)(recoveredValue2319));
                  joinrecoveredValue2321: {
            if (recoveredValue2320 <= 0) {
                     java.io.OutputStream recoveredValue2322 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     int recoveredValue2323 = ((java.math.BigInteger)(recoveredValue2289)).intValue();
                     int recoveredValue2324 = (recoveredValue2323 & 127);
                     ((java.io.OutputStream)(recoveredValue2322)).write((int)(recoveredValue2324));
                     
                     break joinrecoveredValue2321;
                  } else {
                     byte[] recoveredValue2326 = ((java.math.BigInteger)(recoveredValue2289)).toByteArray();
                     byte[] recoveredValue2327 = recoveredValue2326;
                     int recoveredValue2328 = recoveredValue2327.length;
                     int recoveredValue2329 = (recoveredValue2328 & 255);
                     int recoveredValue2330 = (128 | recoveredValue2329);
                     int recoveredValue2331 = recoveredValue2330;
                     java.io.OutputStream recoveredValue2332 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2332)).write((int)(recoveredValue2331));
                     java.io.OutputStream recoveredValue2333 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2333)).write((byte[])(recoveredValue2327));
                     
                     break joinrecoveredValue2321;
                  }
                  }
                  java.io.OutputStream recoveredValue2335 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2335)).flush();
                  java.lang.String recoveredValue2336 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                  java.lang.String recoveredValue2337 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2336));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2337));
                  return;
               }
            }
         }
         }
         case 6: {
         com.spire.presentation.packages.sprktm recoveredValue2338 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprktm recoveredValue2339 = recoveredValue2338;
         int recoveredValue2340 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2551__u232E_();
         int recoveredValue2341 = recoveredValue2340;
         if (recoveredValue2340 <= 0) {
            if (recoveredValue2341 >= 0) {
               boolean recoveredValue2342 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2523__u2339_();
               byte[] recoveredValue2352;
               joinrecoveredValue2343: {
         if ((recoveredValue2342 ? 1 : 0) == 0) {
                  java.math.BigInteger recoveredValue2344 = ((com.spire.presentation.packages.sprktm)(recoveredValue2339)).spr_u2540_();
                  byte[] recoveredValue2345 = ((java.math.BigInteger)(recoveredValue2344)).toByteArray();
                  byte[] recoveredValue2346 = recoveredValue2345;
                  recoveredValue2352 = (byte[])(recoveredValue2346);
                  break joinrecoveredValue2343;
               } else {
                  java.math.BigInteger recoveredValue2348 = ((com.spire.presentation.packages.sprktm)(recoveredValue2339)).spr_u2540_();
                  byte[] recoveredValue2349 = com.spire.presentation.packages.sprhdf.spr_u2508__u201D_((java.math.BigInteger)(recoveredValue2348));
                  byte[] recoveredValue2350 = recoveredValue2349;
                  recoveredValue2352 = (byte[])(recoveredValue2350);
                  break joinrecoveredValue2343;
               }
               }
               int recoveredValue2353 = recoveredValue2352.length;
               long recoveredValue2354 = (long)(recoveredValue2353);
               this.spr_u251A__u2339_((long)(recoveredValue2354));
               java.io.OutputStream recoveredValue2355 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2355)).write((byte[])(recoveredValue2352));
               java.lang.String recoveredValue2356 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
               java.lang.String recoveredValue2357 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2356));
               ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2357));
               java.io.OutputStream recoveredValue2358 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2358)).flush();
               return;
            } else {
               java.math.BigInteger recoveredValue2359 = ((com.spire.presentation.packages.sprktm)(recoveredValue2339)).spr_u2540_();
               java.math.BigInteger recoveredValue2360 = recoveredValue2359;
               switch ((int)(recoveredValue2341)) {
                  case -8: {
                  if (0 != 0) {
                     java.math.BigInteger recoveredValue2361 = (java.math.BigInteger)(recoveredValue2360);
                     looprecoveredValue2362: while (true) {
                        if (0 != 0) {
                           java.math.BigInteger recoveredValue2363 = (java.math.BigInteger)(recoveredValue2361);
                           recoveredValue2361 = recoveredValue2363;
                           continue looprecoveredValue2362;
                        } else {
                           long recoveredValue2364 = com.spire.presentation.packages.sprhdf.spr_u232B__u222C_((java.math.BigInteger)(recoveredValue2361));
                           byte[] recoveredValue2365 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue2364));
                           byte[] recoveredValue2366 = recoveredValue2365;
                           java.io.OutputStream recoveredValue2367 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue2367)).write((byte[])(recoveredValue2366));
                           java.lang.String recoveredValue2368 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                           java.lang.String recoveredValue2369 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2368));
                           ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2369));
                           java.io.OutputStream recoveredValue2370 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                           ((java.io.OutputStream)(recoveredValue2370)).flush();
                           return;
                        }
                     }
                  } else {
                     long recoveredValue2371 = com.spire.presentation.packages.sprhdf.spr_u232B__u222C_((java.math.BigInteger)(recoveredValue2360));
                     byte[] recoveredValue2372 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue2371));
                     byte[] recoveredValue2373 = recoveredValue2372;
                     java.io.OutputStream recoveredValue2374 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2374)).write((byte[])(recoveredValue2373));
                     java.lang.String recoveredValue2375 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                     java.lang.String recoveredValue2376 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2375));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2376));
                     java.io.OutputStream recoveredValue2377 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2377)).flush();
                     return;
                  }
                  }
                  case -7: case -6: case -5: case -3: default: {
                  java.lang.IllegalStateException recoveredValue2381 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("h}v}rds3idr`=pr~m\u007ft~x}i3qvsti{"))))));
                  throw recoveredValue2381;
                  }
                  case -4: {
                  int recoveredValue2382 = com.spire.presentation.packages.sprhdf.spr_u253C__u222C_((java.math.BigInteger)(recoveredValue2360));
                  byte[] recoveredValue2383 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(recoveredValue2382));
                  byte[] recoveredValue2384 = recoveredValue2383;
                  java.io.OutputStream recoveredValue2385 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2385)).write((byte[])(recoveredValue2384));
                  java.lang.String recoveredValue2386 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                  java.lang.String recoveredValue2387 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2386));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2387));
                  java.io.OutputStream recoveredValue2388 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2388)).flush();
                  return;
                  }
                  case -2: {
                  short recoveredValue2389 = com.spire.presentation.packages.sprhdf.spr_u2520__u222C_((java.math.BigInteger)(recoveredValue2360));
                  byte[] recoveredValue2390 = com.spire.presentation.packages.sprpxe.spr_u215A__u222C_((short)(recoveredValue2389));
                  byte[] recoveredValue2391 = recoveredValue2390;
                  java.io.OutputStream recoveredValue2392 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2392)).write((byte[])(recoveredValue2391));
                  java.lang.String recoveredValue2393 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                  java.lang.String recoveredValue2394 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2393));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2394));
                  java.io.OutputStream recoveredValue2395 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2395)).flush();
                  return;
                  }
                  case -1: {
                  byte[] recoveredValue2396 = new byte[1];
                  byte recoveredValue2397 = com.spire.presentation.packages.sprhdf.spr_u3020__u222C_((java.math.BigInteger)(recoveredValue2360));
                  recoveredValue2396[0] = recoveredValue2397;
                  byte[] recoveredValue2398 = recoveredValue2396;
                  java.io.OutputStream recoveredValue2399 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2399)).write((byte[])(recoveredValue2398));
                  java.lang.String recoveredValue2400 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                  java.lang.String recoveredValue2401 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2400));
                  ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2401));
                  java.io.OutputStream recoveredValue2402 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue2402)).flush();
                  return;
                  }
               }
            }
         } else {
            java.math.BigInteger recoveredValue2403 = ((com.spire.presentation.packages.sprktm)(recoveredValue2339)).spr_u2540_();
            byte[] recoveredValue2404 = com.spire.presentation.packages.sprhdf.spr_u2517__u201D_((int)(recoveredValue2341), (java.math.BigInteger)(recoveredValue2403));
            byte[] recoveredValue2405 = recoveredValue2404;
            switch ((int)(recoveredValue2341)) {
               case 1: case 2: case 4: case 8: {
               com.spire.presentation.packages.spridh recoveredValue2406 = (com.spire.presentation.packages.spridh)(this);
               looprecoveredValue2407: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.spridh recoveredValue2408 = (com.spire.presentation.packages.spridh)(recoveredValue2406);
                     recoveredValue2406 = recoveredValue2408;
                     continue looprecoveredValue2407;
                  } else {
                     java.io.OutputStream recoveredValue2409 = ((com.spire.presentation.packages.spridh)(recoveredValue2406)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2409)).write((byte[])(recoveredValue2405));
                     java.lang.String recoveredValue2410 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
                     java.lang.String recoveredValue2411 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2410));
                     ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2411));
                     java.io.OutputStream recoveredValue2412 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
                     ((java.io.OutputStream)(recoveredValue2412)).flush();
                     return;
                  }
               }
               }
               case 3: case 5: case 6: case 7: default: {
               java.lang.IllegalStateException recoveredValue2421 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(("!>?>;':p!9:$t<1>3$<p"))))))))).append((int)(recoveredValue2341))))).toString())));
               throw recoveredValue2421;
               }
            }
         }
         }
         case 7: {
         com.spire.presentation.packages.sproug recoveredValue2422 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sproug recoveredValue2423 = recoveredValue2422;
         byte[] recoveredValue2424 = ((com.spire.presentation.packages.sproug)(recoveredValue2422)).spr_u222D__u21C6_();
         byte[] recoveredValue2425 = recoveredValue2424;
         boolean recoveredValue2426 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
         joinrecoveredValue2427: {
   if ((recoveredValue2426 ? 1 : 0) == 0) {
            int recoveredValue2428 = recoveredValue2425.length;
            long recoveredValue2429 = (long)(recoveredValue2428);
            this.spr_u251A__u2339_((long)(recoveredValue2429));
            java.io.OutputStream recoveredValue2430 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2430)).write((byte[])(recoveredValue2425));
            
            break joinrecoveredValue2427;
         } else {
            java.io.OutputStream recoveredValue2432 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2432)).write((byte[])(recoveredValue2425));
            
            break joinrecoveredValue2427;
         }
         }
         java.lang.String recoveredValue2434 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
         java.lang.String recoveredValue2435 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2434));
         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2435));
         java.io.OutputStream recoveredValue2436 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2436)).flush();
         return;
         }
         case 8: {
         com.spire.presentation.packages.sprupm recoveredValue2437 = com.spire.presentation.packages.sprupm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprupm recoveredValue2438 = recoveredValue2437;
         byte[] recoveredValue2439 = ((com.spire.presentation.packages.sprupm)(recoveredValue2437)).spr_u222D__u21C6_();
         byte[] recoveredValue2440 = recoveredValue2439;
         boolean recoveredValue2441 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
         if ((recoveredValue2441 ? 1 : 0) == 0) {
            boolean recoveredValue2442 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
            joinrecoveredValue2443: {
      if ((recoveredValue2442 ? 1 : 0) == 0) {
               int recoveredValue2444 = recoveredValue2440.length;
               long recoveredValue2445 = (long)(recoveredValue2444);
               this.spr_u251A__u2339_((long)(recoveredValue2445));
               java.io.OutputStream recoveredValue2446 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2446)).write((byte[])(recoveredValue2440));
               
               break joinrecoveredValue2443;
            } else {
               java.io.OutputStream recoveredValue2448 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2448)).write((byte[])(recoveredValue2440));
               
               break joinrecoveredValue2443;
            }
            }
            java.lang.String recoveredValue2450 = "";
            java.lang.String recoveredValue2451 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2450));
            ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2451));
            java.io.OutputStream recoveredValue2452 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2452)).flush();
            return;
         } else {
            java.math.BigInteger recoveredValue2453 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2503__u2339_();
            int recoveredValue2454 = ((java.math.BigInteger)(recoveredValue2453)).intValue();
            int recoveredValue2455 = recoveredValue2440.length;
            if (!(recoveredValue2454 == recoveredValue2455)) {
               java.io.IOException recoveredValue2469 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(("\u0019\u0015e\u0007$&9:7t# \"=>3p85:7 8t4;5'p:? p1!!18p057<5\"14t6=(14t<1>3$<p"))))))))).append((int)((recoveredValue2440.length)))))).append((java.lang.String)((" ")))))).append((java.lang.Object)((((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2503__u2339_())))))).toString())));
               throw recoveredValue2469;
            }
            boolean recoveredValue2470 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
            joinrecoveredValue2471: {
      if ((recoveredValue2470 ? 1 : 0) == 0) {
               int recoveredValue2472 = recoveredValue2440.length;
               long recoveredValue2473 = (long)(recoveredValue2472);
               this.spr_u251A__u2339_((long)(recoveredValue2473));
               java.io.OutputStream recoveredValue2474 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2474)).write((byte[])(recoveredValue2440));
               
               break joinrecoveredValue2471;
            } else {
               java.io.OutputStream recoveredValue2476 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue2476)).write((byte[])(recoveredValue2440));
               
               break joinrecoveredValue2471;
            }
            }
            java.lang.String recoveredValue2478 = "";
            java.lang.String recoveredValue2479 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2478));
            ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2479));
            java.io.OutputStream recoveredValue2480 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2480)).flush();
            return;
         }
         }
         case 9: {
         com.spire.presentation.packages.sprkgn recoveredValue2481 = com.spire.presentation.packages.sprkgn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprkgn recoveredValue2482 = recoveredValue2481;
         java.lang.String recoveredValue2483 = ((com.spire.presentation.packages.sprkgn)(recoveredValue2481)).spr_u2327_();
         byte[] recoveredValue2484 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(recoveredValue2483));
         byte[] recoveredValue2485 = recoveredValue2484;
         int recoveredValue2486 = recoveredValue2485.length;
         long recoveredValue2487 = (long)(recoveredValue2486);
         this.spr_u251A__u2339_((long)(recoveredValue2487));
         java.lang.String recoveredValue2488 = "";
         java.io.OutputStream recoveredValue2489 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2489)).write((byte[])(recoveredValue2485));
         java.lang.String recoveredValue2490 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2488));
         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2490));
         java.io.OutputStream recoveredValue2491 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2491)).flush();
         return;
         }
         case 10: {
         com.spire.presentation.packages.sprgbf recoveredValue2492 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprgbf recoveredValue2493 = recoveredValue2492;
         byte[] recoveredValue2494 = ((com.spire.presentation.packages.sprgbf)(recoveredValue2492)).spr_u00A7__u00AC_();
         byte[] recoveredValue2495 = recoveredValue2494;
         boolean recoveredValue2496 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
         joinrecoveredValue2497: {
   if ((recoveredValue2496 ? 1 : 0) == 0) {
            int recoveredValue2498 = ((com.spire.presentation.packages.sprgbf)(recoveredValue2493)).spr_u258C__uFEFF__u2014_();
            int recoveredValue2499 = recoveredValue2498;
            int recoveredValue2500 = recoveredValue2495.length;
            int recoveredValue2501 = (recoveredValue2500 + 1);
            long recoveredValue2502 = (long)(recoveredValue2501);
            this.spr_u251A__u2339_((long)(recoveredValue2502));
            java.io.OutputStream recoveredValue2503 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2503)).write((int)(recoveredValue2499));
            java.io.OutputStream recoveredValue2504 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2504)).write((byte[])(recoveredValue2495));
            java.lang.String recoveredValue2505 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
            java.lang.String recoveredValue2506 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2505));
            ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2506));
            
            break joinrecoveredValue2497;
         } else {
            java.io.OutputStream recoveredValue2508 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2508)).write((byte[])(recoveredValue2495));
            java.lang.String recoveredValue2509 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
            java.lang.String recoveredValue2510 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2509));
            ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2510));
            
            break joinrecoveredValue2497;
         }
         }
         java.io.OutputStream recoveredValue2512 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2512)).flush();
         return;
         }
         case 11: {
         return;
         }
         case 12: {
         com.spire.presentation.packages.sproug recoveredValue2513 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sproug recoveredValue2514 = recoveredValue2513;
         byte[] recoveredValue2515 = ((com.spire.presentation.packages.sproug)(recoveredValue2513)).spr_u222D__u21C6_();
         byte[] recoveredValue2516 = recoveredValue2515;
         boolean recoveredValue2517 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_uFE34__u2339_();
         joinrecoveredValue2518: {
   if ((recoveredValue2517 ? 1 : 0) == 0) {
            int recoveredValue2519 = recoveredValue2516.length;
            long recoveredValue2520 = (long)(recoveredValue2519);
            this.spr_u251A__u2339_((long)(recoveredValue2520));
            java.io.OutputStream recoveredValue2521 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2521)).write((byte[])(recoveredValue2516));
            
            break joinrecoveredValue2518;
         } else {
            java.io.OutputStream recoveredValue2523 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2523)).write((byte[])(recoveredValue2516));
            
            break joinrecoveredValue2518;
         }
         }
         java.lang.String recoveredValue2525 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u25A4__u232E_();
         java.lang.String recoveredValue2526 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u257B__u232E_((java.lang.String)(recoveredValue2525));
         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2526));
         java.io.OutputStream recoveredValue2527 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2527)).flush();
         return;
         }
         case 13: {
         return;
         }
         case 14: {
         java.lang.String recoveredValue2528 = ((com.spire.presentation.packages.sprvlh)(arg1)).spr_u2327__u2018_();
         ((com.spire.presentation.packages.spridh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue2528));
         com.spire.presentation.packages.sprbxm recoveredValue2529 = com.spire.presentation.packages.sprbxm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprbxm recoveredValue2530 = recoveredValue2529;
         boolean recoveredValue2531 = ((com.spire.presentation.packages.sprbxm)(recoveredValue2529)).spr_u2527__u222B_();
         joinrecoveredValue2532: {
   if ((recoveredValue2531 ? 1 : 0) == 0) {
            java.io.OutputStream recoveredValue2533 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2533)).write((int)(0));
            
            break joinrecoveredValue2532;
         } else {
            java.io.OutputStream recoveredValue2535 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
            ((java.io.OutputStream)(recoveredValue2535)).write((int)(255));
            
            break joinrecoveredValue2532;
         }
         }
         java.io.OutputStream recoveredValue2537 = ((com.spire.presentation.packages.spridh)(this)).spr_u201D_;
         ((java.io.OutputStream)(recoveredValue2537)).flush();
         return;
         }
         default: {
         return;
         }
      }
   }

   public static int spr_u257B__u2339_/* $VF was: spr╻⌹ */(long i) {
      long j = -72057594037927936L;

      int k;
      for (int l = k = 8; l > 0 && (i & j) == 0L; l = k) {
         k--;
         i <<= 8;
      }

      return k;
   }

   private void spr_u251A__u2339_(long arg0) throws IOException {
      if (arg0 <= 127L) {
         this.spr_u201D_.write((int)arg0);
      } else {
         byte[] var3 = sprhdf.spr_u2508__u201D_(BigInteger.valueOf(arg0));
         this.spr_u201D_.write(var3.length | 128);
         this.spr_u201D_.write(var3);
      }
   }

   private /* synthetic */ void spr_u25A8__u232E_(long arg0) throws IOException {
        byte[] byArray = sprhdf.spr_u2508__u201D_((BigInteger)BigInteger.valueOf(arg0));
        this.spr_u201D_.write(byArray.length);
        this.spr_u201D_.write(byArray);
    }
}
