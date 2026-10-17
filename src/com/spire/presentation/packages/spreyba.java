package com.spire.presentation.packages;

import com.spire.presentation.Shape;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;

public class spreyba implements Runnable {
   public final int spr_u2046_;
   public final int spr_u2122_;
   public final sprjjr spr_u2021_;
   public final int spr_u2022_;
   public final int spr_u00AE_;
   public final java.util.concurrent.CountDownLatch spr_u00A9_;
   public final java.util.concurrent.ThreadPoolExecutor spr_u00B6_;
   public final int spr_u201C_;
   public final sprnwba spr_u2018_;
   public final com.spire.presentation.Shape spr_u2020_;
   public final int[] spr_u2026_;
   public final int spr_u203C_;
   public final java.util.concurrent.atomic.AtomicInteger[] spr_u201D_;
   public final sprmrz spr_u2031_;

   public final sprxqr[] spr_u2019_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void run() {
      int recoveredValue1186;
      tryExitrecoveredValue0: {
try {
         int recoveredValue1 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2022_;
         int recoveredValue2 = recoveredValue1;
         int recoveredValue3 = (int)(recoveredValue2);
         int recoveredValue4 = (int)(recoveredValue1);
         looprecoveredValue5: while (true) {
            int recoveredValue6 = ((com.spire.presentation.packages.spreyba)(this)).spr_u203C_;
            if (recoveredValue4 >= recoveredValue6) {
               com.spire.presentation.packages.sprxqr[] recoveredValue7 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
               com.spire.presentation.packages.sprxqr recoveredValue8 = recoveredValue7[0];
               if (recoveredValue8 == null) {
                  recoveredValue1186 = (int)(recoveredValue3);
                  break tryExitrecoveredValue0;
               } else {
                  com.spire.presentation.packages.sprjjr recoveredValue10 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2021_;
                  com.spire.presentation.packages.sprxqr[] recoveredValue11 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                  com.spire.presentation.packages.sprxqr recoveredValue12 = recoveredValue11[0];
                  ((com.spire.presentation.packages.sprjjr)(recoveredValue10)).spr_u224C__u2541_((com.spire.presentation.packages.sprxqr)(recoveredValue12));
                  recoveredValue1186 = (int)(recoveredValue3);
                  break tryExitrecoveredValue0;
               }
            } else {
               com.spire.presentation.Shape recoveredValue14 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
               com.spire.presentation.packages.spruqr recoveredValue15 = ((com.spire.presentation.Shape)(recoveredValue14)).spr_u00A7__u253F_();
               int[] recoveredValue16 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
               int recoveredValue17 = recoveredValue16[1];
               int recoveredValue18 = (recoveredValue3 - recoveredValue17);
               float recoveredValue19 = (float)(recoveredValue18);
               int recoveredValue20 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
               int recoveredValue21 = (recoveredValue20 - 1);
               float[] recoveredValue22 = ((com.spire.presentation.packages.spruqr)(recoveredValue15)).spr_u251C__u2541_((float)(recoveredValue19), (int)(recoveredValue21));
               float[] recoveredValue23 = recoveredValue22;
               com.spire.presentation.Shape recoveredValue24 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
               com.spire.presentation.packages.spruqr recoveredValue25 = ((com.spire.presentation.Shape)(recoveredValue24)).spr_u00A7__u253F_();
               int[] recoveredValue26 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
               int recoveredValue27 = recoveredValue26[1];
               int recoveredValue28 = (recoveredValue3 - recoveredValue27);
               int recoveredValue29 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
               int recoveredValue30 = (recoveredValue29 - 1);
               float recoveredValue31 = ((com.spire.presentation.packages.spruqr)(recoveredValue25)).spr_u2541__u2541_((int)(recoveredValue28), (int)(recoveredValue30));
               float recoveredValue32 = recoveredValue31;
               java.awt.image.BufferedImage recoveredValue36 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(1));
               java.awt.image.BufferedImage recoveredValue37 = recoveredValue36;
               java.awt.Graphics2D recoveredValue38 = ((java.awt.image.BufferedImage)(recoveredValue36)).createGraphics();
               java.awt.Graphics2D recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprjjr recoveredValue40 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2021_;
               java.util.List recoveredValue41 = ((com.spire.presentation.packages.sprjjr)(recoveredValue40)).spr_u322E__u20DE__uFEFF__u2014_();
               java.util.Iterator recoveredValue42 = ((java.util.List)(recoveredValue41)).iterator();
               java.util.Iterator recoveredValue43 = recoveredValue42;
               looprecoveredValue44: while (true) {
                  boolean recoveredValue45 = ((java.util.Iterator)(recoveredValue43)).hasNext();
                  if ((recoveredValue45 ? 1 : 0) == 0) {
                     ((java.awt.Graphics2D)(recoveredValue39)).dispose();
                     java.lang.Object recoveredValue46 = null;
                     java.lang.Object recoveredValue47 = null;
                     java.io.BufferedInputStream recoveredValue48 = (java.io.BufferedInputStream)((java.io.BufferedInputStream)(recoveredValue46));
                     java.io.BufferedOutputStream recoveredValue49 = (java.io.BufferedOutputStream)((java.io.BufferedOutputStream)(recoveredValue47));
                     java.io.BufferedInputStream recoveredValue195;
                     java.io.BufferedOutputStream recoveredValue196;
                     java.lang.String recoveredValue197;
                     tryExitrecoveredValue50: {
               try {
                        java.lang.StringBuilder recoveredValue52 = new java.lang.StringBuilder();
                        com.spire.presentation.packages.sprmrz recoveredValue53 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2031_;
                        java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprmrz)(recoveredValue53)).spr_u322B__u20E1__u25A0_();
                        java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue52)).insert((int)(0), (java.lang.String)(recoveredValue54));
                        java.lang.String recoveredValue56 = "slide_%03d_frame_%05d.png";
                        java.lang.StringBuilder recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue55)).append((java.lang.String)(recoveredValue56));
                        java.lang.String recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue57)).toString();
                        java.lang.Object[] recoveredValue59 = new java.lang.Object[2];
                        int[] recoveredValue60 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                        int recoveredValue61 = recoveredValue60[0];
                        java.lang.Integer recoveredValue62 = java.lang.Integer.valueOf((int)(recoveredValue61));
                        ((java.lang.Object[])(recoveredValue59))[0] = recoveredValue62;
                        java.util.concurrent.atomic.AtomicInteger[] recoveredValue63 = ((com.spire.presentation.packages.spreyba)(this)).spr_u201D_;
                        int recoveredValue64 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2046_;
                        java.util.concurrent.atomic.AtomicInteger recoveredValue65 = recoveredValue63[recoveredValue64];
                        int recoveredValue66 = ((java.util.concurrent.atomic.AtomicInteger)(recoveredValue65)).getAndIncrement();
                        java.lang.Integer recoveredValue67 = java.lang.Integer.valueOf((int)(recoveredValue66));
                        ((java.lang.Object[])(recoveredValue59))[1] = recoveredValue67;
                        java.lang.String recoveredValue68 = java.lang.String.format((java.lang.String)(recoveredValue58), (java.lang.Object[])(recoveredValue59));
                        java.lang.String recoveredValue69 = recoveredValue68;
                        java.lang.String recoveredValue70 = "png";
                        java.io.File recoveredValue72 = new java.io.File((java.lang.String)(recoveredValue69));
                        boolean recoveredValue73 = javax.imageio.ImageIO.write((java.awt.image.RenderedImage)(recoveredValue37), (java.lang.String)(recoveredValue70), (java.io.File)(recoveredValue72));
                        if (recoveredValue3 != 0) {
                           recoveredValue195 = (java.io.BufferedInputStream)((java.io.BufferedInputStream)(recoveredValue46));
               recoveredValue196 = (java.io.BufferedOutputStream)((java.io.BufferedOutputStream)(recoveredValue47));
               recoveredValue197 = (java.lang.String)(recoveredValue69);
                           break tryExitrecoveredValue50;
                        } else {
                           byte[] recoveredValue75 = new byte[8192];
                           byte[] recoveredValue76 = recoveredValue75;
                           int recoveredValue77 = 0;
                           java.io.BufferedInputStream recoveredValue78 = (java.io.BufferedInputStream)((java.io.BufferedInputStream)(recoveredValue46));
                           java.io.BufferedOutputStream recoveredValue79 = (java.io.BufferedOutputStream)((java.io.BufferedOutputStream)(recoveredValue47));
                           int recoveredValue80 = (int)(recoveredValue77);
                           looprecoveredValue81: while (true) {
                              com.spire.presentation.packages.sprnwba recoveredValue82 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2018_;
                              int recoveredValue83 = com.spire.presentation.packages.sprnwba.spr_u251D__u2153_((com.spire.presentation.packages.sprnwba)(recoveredValue82));
                              if (recoveredValue80 >= recoveredValue83) {
                                 recoveredValue195 = (java.io.BufferedInputStream)(recoveredValue78);
               recoveredValue196 = (java.io.BufferedOutputStream)(recoveredValue79);
               recoveredValue197 = (java.lang.String)(recoveredValue69);
                                 break tryExitrecoveredValue50;
                              } else {
                                 java.io.BufferedInputStream recoveredValue88 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(recoveredValue69)))));
                                 java.io.BufferedInputStream recoveredValue89 = recoveredValue88;
                                 recoveredValue48 = (java.io.BufferedInputStream)(recoveredValue89);
                                 java.lang.StringBuilder recoveredValue91 = new java.lang.StringBuilder();
                                 com.spire.presentation.packages.sprmrz recoveredValue92 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2031_;
                                 java.lang.String recoveredValue93 = ((com.spire.presentation.packages.sprmrz)(recoveredValue92)).spr_u322B__u20E1__u25A0_();
                                 java.lang.StringBuilder recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue91)).insert((int)(0), (java.lang.String)(recoveredValue93));
                                 java.lang.String recoveredValue95 = "slide_%03d_frame_%05d.png";
                                 java.lang.StringBuilder recoveredValue96 = ((java.lang.StringBuilder)(recoveredValue94)).append((java.lang.String)(recoveredValue95));
                                 java.lang.String recoveredValue97 = ((java.lang.StringBuilder)(recoveredValue96)).toString();
                                 java.lang.Object[] recoveredValue98 = new java.lang.Object[2];
                                 int[] recoveredValue99 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                 int recoveredValue100 = recoveredValue99[0];
                                 java.lang.Integer recoveredValue101 = java.lang.Integer.valueOf((int)(recoveredValue100));
                                 ((java.lang.Object[])(recoveredValue98))[0] = recoveredValue101;
                                 java.util.concurrent.atomic.AtomicInteger[] recoveredValue102 = ((com.spire.presentation.packages.spreyba)(this)).spr_u201D_;
                                 int recoveredValue103 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2046_;
                                 java.util.concurrent.atomic.AtomicInteger recoveredValue104 = recoveredValue102[recoveredValue103];
                                 int recoveredValue105 = ((java.util.concurrent.atomic.AtomicInteger)(recoveredValue104)).getAndIncrement();
                                 java.lang.Integer recoveredValue106 = java.lang.Integer.valueOf((int)(recoveredValue105));
                                 ((java.lang.Object[])(recoveredValue98))[1] = recoveredValue106;
                                 java.lang.String recoveredValue107 = java.lang.String.format((java.lang.String)(recoveredValue97), (java.lang.Object[])(recoveredValue98));
                                 java.lang.String recoveredValue108 = recoveredValue107;
                                 java.io.BufferedOutputStream recoveredValue112 = new java.io.BufferedOutputStream((java.io.OutputStream)((new java.io.FileOutputStream((java.lang.String)(recoveredValue108)))));
                                 java.io.BufferedOutputStream recoveredValue113 = recoveredValue112;
                                 recoveredValue49 = (java.io.BufferedOutputStream)(recoveredValue113);
                                 java.io.BufferedInputStream recoveredValue114 = (java.io.BufferedInputStream)(recoveredValue89);
                                 looprecoveredValue115: while (true) {
                                    int recoveredValue116 = ((java.io.BufferedInputStream)(recoveredValue114)).read((byte[])(recoveredValue76));
                                    int recoveredValue117 = recoveredValue116;
                                    if (recoveredValue116 == -1) {
                                       int recoveredValue118 = recoveredValue80 + (1);
                                       ((java.io.BufferedOutputStream)(recoveredValue113)).flush();
                                       java.io.BufferedInputStream recoveredValue119 = (java.io.BufferedInputStream)(recoveredValue89);
                                       java.io.BufferedOutputStream recoveredValue120 = (java.io.BufferedOutputStream)(recoveredValue113);
                                       int recoveredValue121 = (int)(recoveredValue118);
                                       recoveredValue78 = recoveredValue119;
                                       recoveredValue79 = recoveredValue120;
                                       recoveredValue80 = recoveredValue121;
                                       continue looprecoveredValue81;
                                    } else {
                                       ((java.io.BufferedOutputStream)(recoveredValue113)).write((byte[])(recoveredValue76), (int)(0), (int)(recoveredValue117));
                                       java.io.BufferedInputStream recoveredValue122 = (java.io.BufferedInputStream)(recoveredValue89);
                                       recoveredValue114 = recoveredValue122;
                                       continue looprecoveredValue115;
                                    }
                                 }
                              }
                           }
                        }
                     } catch (java.io.IOException recoveredValue123) {
                        java.io.BufferedInputStream recoveredValue124 = recoveredValue48;
                        java.io.BufferedOutputStream recoveredValue125 = recoveredValue49;
                        tryExitrecoveredValue126: {
                  try {
                           ((java.io.IOException)(recoveredValue123)).printStackTrace();
                           
                           break tryExitrecoveredValue126;
                        } catch (java.lang.Throwable recoveredValue128) {
                           if (recoveredValue125 == null) {
                              if (recoveredValue124 == null) {
                                 throw recoveredValue128;
                              } else {
                                 tryExitrecoveredValue129: {
                           try {
                                    ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                    
                                    break tryExitrecoveredValue129;
                                 } catch (java.io.IOException recoveredValue131) {
                                    ((java.io.IOException)(recoveredValue131)).printStackTrace();
                                    throw recoveredValue128;
                                 }
                                 }
                                 throw recoveredValue128;
                              }
                           } else {
                              tryExitrecoveredValue132: {
                        try {
                                 ((java.io.BufferedOutputStream)(recoveredValue125)).close();
                                 
                                 break tryExitrecoveredValue132;
                              } catch (java.io.IOException recoveredValue134) {
                                 ((java.io.IOException)(recoveredValue134)).printStackTrace();
                                 if (recoveredValue124 == null) {
                                    throw recoveredValue128;
                                 } else {
                                    tryExitrecoveredValue135: {
                              try {
                                       ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                       
                                       break tryExitrecoveredValue135;
                                    } catch (java.io.IOException recoveredValue137) {
                                       ((java.io.IOException)(recoveredValue137)).printStackTrace();
                                       throw recoveredValue128;
                                    }
                                    }
                                    throw recoveredValue128;
                                 }
                              }
                              }
                              if (recoveredValue124 == null) {
                                 throw recoveredValue128;
                              } else {
                                 tryExitrecoveredValue138: {
                           try {
                                    ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                    
                                    break tryExitrecoveredValue138;
                                 } catch (java.io.IOException recoveredValue140) {
                                    ((java.io.IOException)(recoveredValue140)).printStackTrace();
                                    throw recoveredValue128;
                                 }
                                 }
                                 throw recoveredValue128;
                              }
                           }
                        }
                        }
                        if (recoveredValue125 == null) {
                           if (recoveredValue124 == null) {
                              int recoveredValue141 = recoveredValue3 + (1);
                              int recoveredValue142 = (int)(recoveredValue141);
                              int recoveredValue143 = (int)(recoveredValue141);
                              recoveredValue3 = recoveredValue142;
                              recoveredValue4 = recoveredValue143;
                              continue looprecoveredValue5;
                           } else {
                              tryExitrecoveredValue144: {
                        try {
                                 ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                 
                                 break tryExitrecoveredValue144;
                              } catch (java.io.IOException recoveredValue146) {
                                 ((java.io.IOException)(recoveredValue146)).printStackTrace();
                                 int recoveredValue147 = recoveredValue3 + (1);
                                 int recoveredValue148 = (int)(recoveredValue147);
                                 int recoveredValue149 = (int)(recoveredValue147);
                                 recoveredValue3 = recoveredValue148;
                                 recoveredValue4 = recoveredValue149;
                                 continue looprecoveredValue5;
                              }
                              }
                              int recoveredValue150 = recoveredValue3 + (1);
                              int recoveredValue151 = (int)(recoveredValue150);
                              int recoveredValue152 = (int)(recoveredValue150);
                              recoveredValue3 = recoveredValue151;
                              recoveredValue4 = recoveredValue152;
                              continue looprecoveredValue5;
                           }
                        } else {
                           tryExitrecoveredValue153: {
                     try {
                              ((java.io.BufferedOutputStream)(recoveredValue125)).close();
                              
                              break tryExitrecoveredValue153;
                           } catch (java.io.IOException recoveredValue155) {
                              ((java.io.IOException)(recoveredValue155)).printStackTrace();
                              if (recoveredValue124 == null) {
                                 int recoveredValue156 = recoveredValue3 + (1);
                                 int recoveredValue157 = (int)(recoveredValue156);
                                 int recoveredValue158 = (int)(recoveredValue156);
                                 recoveredValue3 = recoveredValue157;
                                 recoveredValue4 = recoveredValue158;
                                 continue looprecoveredValue5;
                              } else {
                                 tryExitrecoveredValue159: {
                           try {
                                    ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                    
                                    break tryExitrecoveredValue159;
                                 } catch (java.io.IOException recoveredValue161) {
                                    ((java.io.IOException)(recoveredValue161)).printStackTrace();
                                    int recoveredValue162 = recoveredValue3 + (1);
                                    int recoveredValue163 = (int)(recoveredValue162);
                                    int recoveredValue164 = (int)(recoveredValue162);
                                    recoveredValue3 = recoveredValue163;
                                    recoveredValue4 = recoveredValue164;
                                    continue looprecoveredValue5;
                                 }
                                 }
                                 int recoveredValue165 = recoveredValue3 + (1);
                                 int recoveredValue166 = (int)(recoveredValue165);
                                 int recoveredValue167 = (int)(recoveredValue165);
                                 recoveredValue3 = recoveredValue166;
                                 recoveredValue4 = recoveredValue167;
                                 continue looprecoveredValue5;
                              }
                           }
                           }
                           if (recoveredValue124 == null) {
                              int recoveredValue168 = recoveredValue3 + (1);
                              int recoveredValue169 = (int)(recoveredValue168);
                              int recoveredValue170 = (int)(recoveredValue168);
                              recoveredValue3 = recoveredValue169;
                              recoveredValue4 = recoveredValue170;
                              continue looprecoveredValue5;
                           } else {
                              tryExitrecoveredValue171: {
                        try {
                                 ((java.io.BufferedInputStream)(recoveredValue124)).close();
                                 
                                 break tryExitrecoveredValue171;
                              } catch (java.io.IOException recoveredValue173) {
                                 ((java.io.IOException)(recoveredValue173)).printStackTrace();
                                 int recoveredValue174 = recoveredValue3 + (1);
                                 int recoveredValue175 = (int)(recoveredValue174);
                                 int recoveredValue176 = (int)(recoveredValue174);
                                 recoveredValue3 = recoveredValue175;
                                 recoveredValue4 = recoveredValue176;
                                 continue looprecoveredValue5;
                              }
                              }
                              int recoveredValue177 = recoveredValue3 + (1);
                              int recoveredValue178 = (int)(recoveredValue177);
                              int recoveredValue179 = (int)(recoveredValue177);
                              recoveredValue3 = recoveredValue178;
                              recoveredValue4 = recoveredValue179;
                              continue looprecoveredValue5;
                           }
                        }
                     } catch (java.lang.Throwable recoveredValue180) {
                        java.io.BufferedInputStream recoveredValue181 = recoveredValue48;
                        java.io.BufferedOutputStream recoveredValue182 = recoveredValue49;
                        if (recoveredValue182 == null) {
                           if (recoveredValue181 == null) {
                              throw recoveredValue180;
                           } else {
                              tryExitrecoveredValue183: {
                        try {
                                 ((java.io.BufferedInputStream)(recoveredValue181)).close();
                                 
                                 break tryExitrecoveredValue183;
                              } catch (java.io.IOException recoveredValue185) {
                                 ((java.io.IOException)(recoveredValue185)).printStackTrace();
                                 throw recoveredValue180;
                              }
                              }
                              throw recoveredValue180;
                           }
                        } else {
                           tryExitrecoveredValue186: {
                     try {
                              ((java.io.BufferedOutputStream)(recoveredValue182)).close();
                              
                              break tryExitrecoveredValue186;
                           } catch (java.io.IOException recoveredValue188) {
                              ((java.io.IOException)(recoveredValue188)).printStackTrace();
                              if (recoveredValue181 == null) {
                                 throw recoveredValue180;
                              } else {
                                 tryExitrecoveredValue189: {
                           try {
                                    ((java.io.BufferedInputStream)(recoveredValue181)).close();
                                    
                                    break tryExitrecoveredValue189;
                                 } catch (java.io.IOException recoveredValue191) {
                                    ((java.io.IOException)(recoveredValue191)).printStackTrace();
                                    throw recoveredValue180;
                                 }
                                 }
                                 throw recoveredValue180;
                              }
                           }
                           }
                           if (recoveredValue181 == null) {
                              throw recoveredValue180;
                           } else {
                              tryExitrecoveredValue192: {
                        try {
                                 ((java.io.BufferedInputStream)(recoveredValue181)).close();
                                 
                                 break tryExitrecoveredValue192;
                              } catch (java.io.IOException recoveredValue194) {
                                 ((java.io.IOException)(recoveredValue194)).printStackTrace();
                                 throw recoveredValue180;
                              }
                              }
                              throw recoveredValue180;
                           }
                        }
                     }
                     }
                     if (recoveredValue196 == null) {
                        if (recoveredValue195 == null) {
                           int recoveredValue198 = recoveredValue3 + (1);
                           int recoveredValue199 = (int)(recoveredValue198);
                           int recoveredValue200 = (int)(recoveredValue198);
                           recoveredValue3 = recoveredValue199;
                           recoveredValue4 = recoveredValue200;
                           continue looprecoveredValue5;
                        } else {
                           tryExitrecoveredValue201: {
                     try {
                              ((java.io.BufferedInputStream)(recoveredValue195)).close();
                              
                              break tryExitrecoveredValue201;
                           } catch (java.io.IOException recoveredValue203) {
                              ((java.io.IOException)(recoveredValue203)).printStackTrace();
                              int recoveredValue204 = recoveredValue3 + (1);
                              int recoveredValue205 = (int)(recoveredValue204);
                              int recoveredValue206 = (int)(recoveredValue204);
                              recoveredValue3 = recoveredValue205;
                              recoveredValue4 = recoveredValue206;
                              continue looprecoveredValue5;
                           }
                           }
                           int recoveredValue207 = recoveredValue3 + (1);
                           int recoveredValue208 = (int)(recoveredValue207);
                           int recoveredValue209 = (int)(recoveredValue207);
                           recoveredValue3 = recoveredValue208;
                           recoveredValue4 = recoveredValue209;
                           continue looprecoveredValue5;
                        }
                     } else {
                        tryExitrecoveredValue210: {
                  try {
                           ((java.io.BufferedOutputStream)(recoveredValue196)).close();
                           
                           break tryExitrecoveredValue210;
                        } catch (java.io.IOException recoveredValue212) {
                           ((java.io.IOException)(recoveredValue212)).printStackTrace();
                           if (recoveredValue195 == null) {
                              int recoveredValue213 = recoveredValue3 + (1);
                              int recoveredValue214 = (int)(recoveredValue213);
                              int recoveredValue215 = (int)(recoveredValue213);
                              recoveredValue3 = recoveredValue214;
                              recoveredValue4 = recoveredValue215;
                              continue looprecoveredValue5;
                           } else {
                              tryExitrecoveredValue216: {
                        try {
                                 ((java.io.BufferedInputStream)(recoveredValue195)).close();
                                 
                                 break tryExitrecoveredValue216;
                              } catch (java.io.IOException recoveredValue218) {
                                 ((java.io.IOException)(recoveredValue218)).printStackTrace();
                                 int recoveredValue219 = recoveredValue3 + (1);
                                 int recoveredValue220 = (int)(recoveredValue219);
                                 int recoveredValue221 = (int)(recoveredValue219);
                                 recoveredValue3 = recoveredValue220;
                                 recoveredValue4 = recoveredValue221;
                                 continue looprecoveredValue5;
                              }
                              }
                              int recoveredValue222 = recoveredValue3 + (1);
                              int recoveredValue223 = (int)(recoveredValue222);
                              int recoveredValue224 = (int)(recoveredValue222);
                              recoveredValue3 = recoveredValue223;
                              recoveredValue4 = recoveredValue224;
                              continue looprecoveredValue5;
                           }
                        }
                        }
                        if (recoveredValue195 == null) {
                           int recoveredValue225 = recoveredValue3 + (1);
                           int recoveredValue226 = (int)(recoveredValue225);
                           int recoveredValue227 = (int)(recoveredValue225);
                           recoveredValue3 = recoveredValue226;
                           recoveredValue4 = recoveredValue227;
                           continue looprecoveredValue5;
                        } else {
                           tryExitrecoveredValue228: {
                     try {
                              ((java.io.BufferedInputStream)(recoveredValue195)).close();
                              
                              break tryExitrecoveredValue228;
                           } catch (java.io.IOException recoveredValue230) {
                              ((java.io.IOException)(recoveredValue230)).printStackTrace();
                              int recoveredValue231 = recoveredValue3 + (1);
                              int recoveredValue232 = (int)(recoveredValue231);
                              int recoveredValue233 = (int)(recoveredValue231);
                              recoveredValue3 = recoveredValue232;
                              recoveredValue4 = recoveredValue233;
                              continue looprecoveredValue5;
                           }
                           }
                           int recoveredValue234 = recoveredValue3 + (1);
                           int recoveredValue235 = (int)(recoveredValue234);
                           int recoveredValue236 = (int)(recoveredValue234);
                           recoveredValue3 = recoveredValue235;
                           recoveredValue4 = recoveredValue236;
                           continue looprecoveredValue5;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue237 = ((java.util.Iterator)(recoveredValue43)).next();
                     com.spire.presentation.packages.sprxqr recoveredValue238 = (com.spire.presentation.packages.sprxqr)((java.lang.Object)(recoveredValue237));
                     com.spire.presentation.packages.sprxqr recoveredValue239 = recoveredValue238;
                     com.spire.presentation.packages.sproxq recoveredValue240 = ((com.spire.presentation.packages.sprxqr)(recoveredValue238)).spr_u2525__u2541_();
                     com.spire.presentation.packages.sproxq recoveredValue241 = com.spire.presentation.packages.sproxq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue240)) == ((java.lang.Object)(recoveredValue241))) {
                        int recoveredValue242 = 0;
                        if (recoveredValue242 == 0) {
                           com.spire.presentation.packages.sproxq recoveredValue243 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                           com.spire.presentation.packages.sproxq recoveredValue244 = com.spire.presentation.packages.sproxq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue243)) != ((java.lang.Object)(recoveredValue244))) {
                              com.spire.presentation.packages.sproxq recoveredValue245 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                              com.spire.presentation.packages.sproxq recoveredValue246 = com.spire.presentation.packages.sproxq.spr_u2020_;
                              if (((java.lang.Object)(recoveredValue245)) != ((java.lang.Object)(recoveredValue246))) {
                                 continue looprecoveredValue44;
                              } else {
                                 java.awt.image.BufferedImage recoveredValue247 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                 boolean recoveredValue248 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue247), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                                 continue looprecoveredValue44;
                              }
                           } else {
                              java.util.List recoveredValue249 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                              java.lang.Object recoveredValue250 = ((java.util.List)(recoveredValue249)).get((int)(0));
                              com.spire.presentation.Shape recoveredValue251 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue250));
                              com.spire.presentation.Shape recoveredValue252 = recoveredValue251;
                              tryExitrecoveredValue253: {
                        try {
                                 java.awt.image.BufferedImage recoveredValue254 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                 float recoveredValue255 = ((com.spire.presentation.Shape)(recoveredValue252)).spr_u2546__uFEFF__u2014_();
                                 int recoveredValue256 = (int)(recoveredValue255);
                                 int recoveredValue257 = (recoveredValue256 * 1280);
                                 int recoveredValue258 = (recoveredValue257 / 960);
                                 float recoveredValue259 = ((com.spire.presentation.Shape)(recoveredValue252)).spr_u3181_();
                                 int recoveredValue260 = (int)(recoveredValue259);
                                 int recoveredValue261 = (recoveredValue260 * 1280);
                                 int recoveredValue262 = (recoveredValue261 / 960);
                                 boolean recoveredValue263 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue254), (int)(recoveredValue258), (int)(recoveredValue262), (java.awt.image.ImageObserver)(null));
                                 
                                 break tryExitrecoveredValue253;
                              } catch (java.lang.Exception recoveredValue265) {
                                 ((java.lang.Exception)(recoveredValue265)).printStackTrace();
                                 continue looprecoveredValue44;
                              }
                              }
                              continue looprecoveredValue44;
                           }
                        } else {
                           java.util.List recoveredValue266 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                           com.spire.presentation.Shape recoveredValue267 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                           boolean recoveredValue268 = ((java.util.List)(recoveredValue266)).contains((java.lang.Object)(recoveredValue267));
                           if ((recoveredValue268 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sproxq recoveredValue269 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                              com.spire.presentation.packages.sproxq recoveredValue270 = com.spire.presentation.packages.sproxq.spr_u201D_;
                              if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue270))) {
                                 com.spire.presentation.packages.sproxq recoveredValue271 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                                 com.spire.presentation.packages.sproxq recoveredValue272 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                 if (((java.lang.Object)(recoveredValue271)) != ((java.lang.Object)(recoveredValue272))) {
                                    continue looprecoveredValue44;
                                 } else {
                                    java.awt.image.BufferedImage recoveredValue273 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                    boolean recoveredValue274 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue273), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                                    continue looprecoveredValue44;
                                 }
                              } else {
                                 java.util.List recoveredValue275 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                                 java.lang.Object recoveredValue276 = ((java.util.List)(recoveredValue275)).get((int)(0));
                                 com.spire.presentation.Shape recoveredValue277 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue276));
                                 com.spire.presentation.Shape recoveredValue278 = recoveredValue277;
                                 tryExitrecoveredValue279: {
                           try {
                                    java.awt.image.BufferedImage recoveredValue280 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                    float recoveredValue281 = ((com.spire.presentation.Shape)(recoveredValue278)).spr_u2546__uFEFF__u2014_();
                                    int recoveredValue282 = (int)(recoveredValue281);
                                    int recoveredValue283 = (recoveredValue282 * 1280);
                                    int recoveredValue284 = (recoveredValue283 / 960);
                                    float recoveredValue285 = ((com.spire.presentation.Shape)(recoveredValue278)).spr_u3181_();
                                    int recoveredValue286 = (int)(recoveredValue285);
                                    int recoveredValue287 = (recoveredValue286 * 1280);
                                    int recoveredValue288 = (recoveredValue287 / 960);
                                    boolean recoveredValue289 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue280), (int)(recoveredValue284), (int)(recoveredValue288), (java.awt.image.ImageObserver)(null));
                                    
                                    break tryExitrecoveredValue279;
                                 } catch (java.lang.Exception recoveredValue291) {
                                    ((java.lang.Exception)(recoveredValue291)).printStackTrace();
                                    continue looprecoveredValue44;
                                 }
                                 }
                                 continue looprecoveredValue44;
                              }
                           } else {
                              java.awt.image.BufferedImage recoveredValue292 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                              java.awt.image.BufferedImage recoveredValue293 = recoveredValue292;
                              java.lang.Object recoveredValue294 = null;
                              com.spire.presentation.Shape recoveredValue295 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                              com.spire.presentation.packages.spruqr recoveredValue296 = ((com.spire.presentation.Shape)(recoveredValue295)).spr_u00A7__u253F_();
                              boolean recoveredValue297 = ((java.lang.Object)(recoveredValue296) instanceof com.spire.presentation.packages.sprnlr);
                              if ((recoveredValue297 ? 1 : 0) != 0) {
                                 com.spire.presentation.Shape recoveredValue298 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                 com.spire.presentation.packages.spruqr recoveredValue299 = ((com.spire.presentation.Shape)(recoveredValue298)).spr_u00A7__u253F_();
                                 com.spire.presentation.packages.sprygr recoveredValue300 = (com.spire.presentation.packages.sprygr)((java.lang.Object)(recoveredValue299));
                                 com.spire.presentation.packages.sprygr recoveredValue301 = recoveredValue300;
                                 float recoveredValue302 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                 int recoveredValue303 = (int)(recoveredValue302);
                                 ((com.spire.presentation.packages.sprygr)(recoveredValue301)).spr_u25CF__u2540_((int)(recoveredValue303));
                                 float recoveredValue304 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                 int recoveredValue305 = (int)(recoveredValue304);
                                 ((com.spire.presentation.packages.sprygr)(recoveredValue301)).spr_u2544__u2540_((int)(recoveredValue305));
                                 int[] recoveredValue306 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                 int recoveredValue307 = recoveredValue306[1];
                                 int recoveredValue308 = (recoveredValue3 - recoveredValue307);
                                 int recoveredValue309 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                 int recoveredValue310 = (recoveredValue309 - 1);
                                 java.awt.image.BufferedImage recoveredValue311 = ((com.spire.presentation.packages.sprygr)(recoveredValue301)).spr_u2444__u2540_((int)(recoveredValue308), (int)(recoveredValue310), (java.awt.image.BufferedImage)(recoveredValue293));
                                 java.awt.image.BufferedImage recoveredValue312 = recoveredValue311;
                                 float recoveredValue313 = recoveredValue23[0];
                                 int recoveredValue314 = (int)(recoveredValue313);
                                 int recoveredValue315 = (recoveredValue314 * 1280);
                                 int recoveredValue316 = (recoveredValue315 / 960);
                                 float recoveredValue317 = recoveredValue23[1];
                                 int recoveredValue318 = (int)(recoveredValue317);
                                 int recoveredValue319 = (recoveredValue318 * 1280);
                                 int recoveredValue320 = (recoveredValue319 / 960);
                                 boolean recoveredValue321 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue312), (int)(recoveredValue316), (int)(recoveredValue320), (java.awt.image.ImageObserver)(null));
                                 int recoveredValue322 = (recoveredValue3 + 1);
                                 int recoveredValue323 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                 int[] recoveredValue324 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                 int recoveredValue325 = recoveredValue324[1];
                                 int recoveredValue326 = (recoveredValue323 + recoveredValue325);
                                 if (recoveredValue322 != recoveredValue326) {
                                    continue looprecoveredValue44;
                                 } else {
                                    looprecoveredValue327: while (true) {
                                       java.util.concurrent.ThreadPoolExecutor recoveredValue328 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                       int recoveredValue329 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue328)).getActiveCount();
                                       if (recoveredValue329 != 1) {
                                          continue looprecoveredValue327;
                                       } else {
                                          com.spire.presentation.packages.sproxq recoveredValue330 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                          ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue330));
                                          java.awt.image.BufferedImage recoveredValue334 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                          java.awt.image.BufferedImage recoveredValue335 = recoveredValue334;
                                          java.awt.Graphics2D recoveredValue336 = ((java.awt.image.BufferedImage)(recoveredValue334)).createGraphics();
                                          java.awt.Graphics2D recoveredValue337 = recoveredValue336;
                                          java.awt.AlphaComposite recoveredValue338 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                          ((java.awt.Graphics2D)(recoveredValue337)).setComposite((java.awt.Composite)(recoveredValue338));
                                          com.spire.presentation.Shape recoveredValue339 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                          com.spire.presentation.packages.spruqr recoveredValue340 = ((com.spire.presentation.Shape)(recoveredValue339)).spr_u00A7__u253F_();
                                          boolean recoveredValue341 = ((java.lang.Object)(recoveredValue340) instanceof com.spire.presentation.packages.sprjor);
                                          if ((recoveredValue341 ? 1 : 0) == 0) {
                                             float recoveredValue342 = recoveredValue23[0];
                                             int recoveredValue343 = (int)(recoveredValue342);
                                             int recoveredValue344 = (recoveredValue343 * 1280);
                                             int recoveredValue345 = (recoveredValue344 / 960);
                                             float recoveredValue346 = recoveredValue23[1];
                                             int recoveredValue347 = (int)(recoveredValue346);
                                             int recoveredValue348 = (recoveredValue347 * 1280);
                                             int recoveredValue349 = (recoveredValue348 / 960);
                                             boolean recoveredValue350 = ((java.awt.Graphics2D)(recoveredValue337)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue345), (int)(recoveredValue349), (java.awt.image.ImageObserver)(null));
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue335));
                                             com.spire.presentation.packages.sprxqr[] recoveredValue351 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                             ((java.lang.Object[])(recoveredValue351))[0] = recoveredValue239;
                                             continue looprecoveredValue44;
                                          } else {
                                             float recoveredValue352 = recoveredValue23[0];
                                             int recoveredValue353 = (int)(recoveredValue352);
                                             int recoveredValue354 = (recoveredValue353 * 1280);
                                             int recoveredValue355 = (recoveredValue354 / 960);
                                             float recoveredValue356 = recoveredValue23[1];
                                             int recoveredValue357 = (int)(recoveredValue356);
                                             int recoveredValue358 = (recoveredValue357 * 1280);
                                             int recoveredValue359 = (recoveredValue358 / 960);
                                             boolean recoveredValue360 = ((java.awt.Graphics2D)(recoveredValue337)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue294)), (int)(recoveredValue355), (int)(recoveredValue359), (java.awt.image.ImageObserver)(null));
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue335));
                                             com.spire.presentation.packages.sprxqr[] recoveredValue361 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                             ((java.lang.Object[])(recoveredValue361))[0] = recoveredValue239;
                                             continue looprecoveredValue44;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.Shape recoveredValue362 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                 com.spire.presentation.packages.spruqr recoveredValue363 = ((com.spire.presentation.Shape)(recoveredValue362)).spr_u00A7__u253F_();
                                 boolean recoveredValue364 = ((java.lang.Object)(recoveredValue363) instanceof com.spire.presentation.packages.sprnrr);
                                 if ((recoveredValue364 ? 1 : 0) == 0) {
                                    com.spire.presentation.Shape recoveredValue365 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                    com.spire.presentation.packages.spruqr recoveredValue366 = ((com.spire.presentation.Shape)(recoveredValue365)).spr_u00A7__u253F_();
                                    boolean recoveredValue367 = ((java.lang.Object)(recoveredValue366) instanceof com.spire.presentation.packages.sprjor);
                                    if ((recoveredValue367 ? 1 : 0) == 0) {
                                       java.awt.AlphaComposite recoveredValue368 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                       ((java.awt.Graphics2D)(recoveredValue39)).setComposite((java.awt.Composite)(recoveredValue368));
                                       float recoveredValue369 = recoveredValue23[0];
                                       int recoveredValue370 = (int)(recoveredValue369);
                                       int recoveredValue371 = (recoveredValue370 * 1280);
                                       int recoveredValue372 = (recoveredValue371 / 960);
                                       float recoveredValue373 = recoveredValue23[1];
                                       int recoveredValue374 = (int)(recoveredValue373);
                                       int recoveredValue375 = (recoveredValue374 * 1280);
                                       int recoveredValue376 = (recoveredValue375 / 960);
                                       boolean recoveredValue377 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue372), (int)(recoveredValue376), (java.awt.image.ImageObserver)(null));
                                       java.awt.AlphaComposite recoveredValue378 = java.awt.AlphaComposite.getInstance((int)(3), (float)(1.0F));
                                       ((java.awt.Graphics2D)(recoveredValue39)).setComposite((java.awt.Composite)(recoveredValue378));
                                       int recoveredValue379 = (recoveredValue3 + 1);
                                       int recoveredValue380 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                       int[] recoveredValue381 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue382 = recoveredValue381[1];
                                       int recoveredValue383 = (recoveredValue380 + recoveredValue382);
                                       if (recoveredValue379 != recoveredValue383) {
                                          continue looprecoveredValue44;
                                       } else {
                                          looprecoveredValue384: while (true) {
                                             java.util.concurrent.ThreadPoolExecutor recoveredValue385 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                             int recoveredValue386 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue385)).getActiveCount();
                                             if (recoveredValue386 != 1) {
                                                continue looprecoveredValue384;
                                             } else {
                                                com.spire.presentation.packages.sproxq recoveredValue387 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue387));
                                                java.awt.image.BufferedImage recoveredValue391 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                java.awt.image.BufferedImage recoveredValue392 = recoveredValue391;
                                                java.awt.Graphics2D recoveredValue393 = ((java.awt.image.BufferedImage)(recoveredValue391)).createGraphics();
                                                java.awt.Graphics2D recoveredValue394 = recoveredValue393;
                                                java.awt.AlphaComposite recoveredValue395 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                ((java.awt.Graphics2D)(recoveredValue394)).setComposite((java.awt.Composite)(recoveredValue395));
                                                com.spire.presentation.Shape recoveredValue396 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                com.spire.presentation.packages.spruqr recoveredValue397 = ((com.spire.presentation.Shape)(recoveredValue396)).spr_u00A7__u253F_();
                                                boolean recoveredValue398 = ((java.lang.Object)(recoveredValue397) instanceof com.spire.presentation.packages.sprjor);
                                                if ((recoveredValue398 ? 1 : 0) == 0) {
                                                   float recoveredValue399 = recoveredValue23[0];
                                                   int recoveredValue400 = (int)(recoveredValue399);
                                                   int recoveredValue401 = (recoveredValue400 * 1280);
                                                   int recoveredValue402 = (recoveredValue401 / 960);
                                                   float recoveredValue403 = recoveredValue23[1];
                                                   int recoveredValue404 = (int)(recoveredValue403);
                                                   int recoveredValue405 = (recoveredValue404 * 1280);
                                                   int recoveredValue406 = (recoveredValue405 / 960);
                                                   boolean recoveredValue407 = ((java.awt.Graphics2D)(recoveredValue394)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue402), (int)(recoveredValue406), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue392));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue408 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue408))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                } else {
                                                   float recoveredValue409 = recoveredValue23[0];
                                                   int recoveredValue410 = (int)(recoveredValue409);
                                                   int recoveredValue411 = (recoveredValue410 * 1280);
                                                   int recoveredValue412 = (recoveredValue411 / 960);
                                                   float recoveredValue413 = recoveredValue23[1];
                                                   int recoveredValue414 = (int)(recoveredValue413);
                                                   int recoveredValue415 = (recoveredValue414 * 1280);
                                                   int recoveredValue416 = (recoveredValue415 / 960);
                                                   boolean recoveredValue417 = ((java.awt.Graphics2D)(recoveredValue394)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue294)), (int)(recoveredValue412), (int)(recoveredValue416), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue392));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue418 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue418))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       java.lang.StringBuilder recoveredValue420 = new java.lang.StringBuilder();
                                       com.spire.presentation.packages.sprmrz recoveredValue421 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2031_;
                                       java.lang.String recoveredValue422 = ((com.spire.presentation.packages.sprmrz)(recoveredValue421)).spr_u322B__u20E1__u25A0_();
                                       java.lang.StringBuilder recoveredValue423 = ((java.lang.StringBuilder)(recoveredValue420)).insert((int)(0), (java.lang.String)(recoveredValue422));
                                       com.spire.presentation.packages.sprnwba recoveredValue424 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2018_;
                                       int recoveredValue425 = ((com.spire.presentation.packages.sprnwba)(recoveredValue424)).getSlideNumber();
                                       java.lang.StringBuilder recoveredValue426 = ((java.lang.StringBuilder)(recoveredValue423)).append((int)(recoveredValue425));
                                       java.lang.String recoveredValue427 = "W\u0010]\u001c\u001f\nT\tP\u000bP\r^\u000b";
                                       java.lang.String recoveredValue428 = com.spire.presentation.packages.sprebz.spr_u2156__u201C_((java.lang.String)(recoveredValue427));
                                       java.lang.String recoveredValue429 = java.lang.System.getProperty((java.lang.String)(recoveredValue428));
                                       java.lang.StringBuilder recoveredValue430 = ((java.lang.StringBuilder)(recoveredValue426)).append((java.lang.String)(recoveredValue429));
                                       java.lang.String recoveredValue431 = "frame_%06d.png";
                                       java.lang.Object[] recoveredValue432 = new java.lang.Object[1];
                                       int recoveredValue433 = (recoveredValue3 + 1);
                                       int[] recoveredValue434 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue435 = recoveredValue434[1];
                                       int recoveredValue436 = (recoveredValue433 - recoveredValue435);
                                       java.lang.Integer recoveredValue437 = java.lang.Integer.valueOf((int)(recoveredValue436));
                                       ((java.lang.Object[])(recoveredValue432))[0] = recoveredValue437;
                                       java.lang.String recoveredValue438 = java.lang.String.format((java.lang.String)(recoveredValue431), (java.lang.Object[])(recoveredValue432));
                                       java.lang.StringBuilder recoveredValue439 = ((java.lang.StringBuilder)(recoveredValue430)).append((java.lang.String)(recoveredValue438));
                                       java.lang.String recoveredValue440 = ((java.lang.StringBuilder)(recoveredValue439)).toString();
                                       java.lang.String recoveredValue441 = recoveredValue440;
                                       java.lang.Object recoveredValue442 = null;
                                       java.lang.Object recoveredValue443 = (java.lang.Object)((java.lang.Object)(recoveredValue442));
                                       java.awt.image.BufferedImage recoveredValue550;
                                       tryExitrecoveredValue444: {
                                 try {
                                          java.io.File recoveredValue446 = new java.io.File((java.lang.String)(recoveredValue441));
                                          java.awt.image.BufferedImage recoveredValue447 = javax.imageio.ImageIO.read((java.io.File)(recoveredValue446));
                                          java.awt.image.BufferedImage recoveredValue448 = recoveredValue447;
                                          recoveredValue443 = (java.lang.Object)(recoveredValue448);
                                          recoveredValue550 = (java.awt.image.BufferedImage)(recoveredValue448);
                                          break tryExitrecoveredValue444;
                                       } catch (java.io.IOException recoveredValue450) {
                                          java.lang.Object recoveredValue451 = recoveredValue443;
                                          ((java.io.IOException)(recoveredValue450)).printStackTrace();
                                          float recoveredValue452 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                          int recoveredValue453 = (int)(recoveredValue452);
                                          float recoveredValue454 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                          int recoveredValue455 = (int)(recoveredValue454);
                                          java.awt.Image recoveredValue456 = ((java.awt.image.BufferedImage)(recoveredValue451)).getScaledInstance((int)(recoveredValue453), (int)(recoveredValue455), (int)(4));
                                          java.awt.Image recoveredValue457 = recoveredValue456;
                                          tryExitrecoveredValue458: {
                                    try {
                                             float recoveredValue459 = recoveredValue23[0];
                                             int recoveredValue460 = (int)(recoveredValue459);
                                             int recoveredValue461 = (recoveredValue460 * 1280);
                                             int recoveredValue462 = (recoveredValue461 / 960);
                                             float recoveredValue463 = recoveredValue23[1];
                                             int recoveredValue464 = (int)(recoveredValue463);
                                             int recoveredValue465 = (recoveredValue464 * 1280);
                                             int recoveredValue466 = (recoveredValue465 / 960);
                                             boolean recoveredValue467 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue457), (int)(recoveredValue462), (int)(recoveredValue466), (java.awt.image.ImageObserver)(null));
                                             
                                             break tryExitrecoveredValue458;
                                          } catch (java.lang.Exception recoveredValue469) {
                                             ((java.lang.Exception)(recoveredValue469)).printStackTrace();
                                             int recoveredValue470 = (recoveredValue3 + 1);
                                             int recoveredValue471 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                             int[] recoveredValue472 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                             int recoveredValue473 = recoveredValue472[1];
                                             int recoveredValue474 = (recoveredValue471 + recoveredValue473);
                                             if (recoveredValue470 != recoveredValue474) {
                                                continue looprecoveredValue44;
                                             } else {
                                                looprecoveredValue475: while (true) {
                                                   java.util.concurrent.ThreadPoolExecutor recoveredValue476 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                   int recoveredValue477 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue476)).getActiveCount();
                                                   if (recoveredValue477 != 1) {
                                                      continue looprecoveredValue475;
                                                   } else {
                                                      com.spire.presentation.packages.sproxq recoveredValue478 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue478));
                                                      java.awt.image.BufferedImage recoveredValue482 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                      java.awt.image.BufferedImage recoveredValue483 = recoveredValue482;
                                                      java.awt.Graphics2D recoveredValue484 = ((java.awt.image.BufferedImage)(recoveredValue482)).createGraphics();
                                                      java.awt.Graphics2D recoveredValue485 = recoveredValue484;
                                                      java.awt.AlphaComposite recoveredValue486 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                      ((java.awt.Graphics2D)(recoveredValue485)).setComposite((java.awt.Composite)(recoveredValue486));
                                                      com.spire.presentation.Shape recoveredValue487 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                      com.spire.presentation.packages.spruqr recoveredValue488 = ((com.spire.presentation.Shape)(recoveredValue487)).spr_u00A7__u253F_();
                                                      boolean recoveredValue489 = ((java.lang.Object)(recoveredValue488) instanceof com.spire.presentation.packages.sprjor);
                                                      if ((recoveredValue489 ? 1 : 0) == 0) {
                                                         float recoveredValue490 = recoveredValue23[0];
                                                         int recoveredValue491 = (int)(recoveredValue490);
                                                         int recoveredValue492 = (recoveredValue491 * 1280);
                                                         int recoveredValue493 = (recoveredValue492 / 960);
                                                         float recoveredValue494 = recoveredValue23[1];
                                                         int recoveredValue495 = (int)(recoveredValue494);
                                                         int recoveredValue496 = (recoveredValue495 * 1280);
                                                         int recoveredValue497 = (recoveredValue496 / 960);
                                                         boolean recoveredValue498 = ((java.awt.Graphics2D)(recoveredValue485)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue493), (int)(recoveredValue497), (java.awt.image.ImageObserver)(null));
                                                         ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue483));
                                                         com.spire.presentation.packages.sprxqr[] recoveredValue499 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                         ((java.lang.Object[])(recoveredValue499))[0] = recoveredValue239;
                                                         continue looprecoveredValue44;
                                                      } else {
                                                         float recoveredValue500 = recoveredValue23[0];
                                                         int recoveredValue501 = (int)(recoveredValue500);
                                                         int recoveredValue502 = (recoveredValue501 * 1280);
                                                         int recoveredValue503 = (recoveredValue502 / 960);
                                                         float recoveredValue504 = recoveredValue23[1];
                                                         int recoveredValue505 = (int)(recoveredValue504);
                                                         int recoveredValue506 = (recoveredValue505 * 1280);
                                                         int recoveredValue507 = (recoveredValue506 / 960);
                                                         boolean recoveredValue508 = ((java.awt.Graphics2D)(recoveredValue485)).drawImage((java.awt.Image)(recoveredValue457), (int)(recoveredValue503), (int)(recoveredValue507), (java.awt.image.ImageObserver)(null));
                                                         ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue483));
                                                         com.spire.presentation.packages.sprxqr[] recoveredValue509 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                         ((java.lang.Object[])(recoveredValue509))[0] = recoveredValue239;
                                                         continue looprecoveredValue44;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          int recoveredValue510 = (recoveredValue3 + 1);
                                          int recoveredValue511 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                          int[] recoveredValue512 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                          int recoveredValue513 = recoveredValue512[1];
                                          int recoveredValue514 = (recoveredValue511 + recoveredValue513);
                                          if (recoveredValue510 != recoveredValue514) {
                                             continue looprecoveredValue44;
                                          } else {
                                             looprecoveredValue515: while (true) {
                                                java.util.concurrent.ThreadPoolExecutor recoveredValue516 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                int recoveredValue517 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue516)).getActiveCount();
                                                if (recoveredValue517 != 1) {
                                                   continue looprecoveredValue515;
                                                } else {
                                                   com.spire.presentation.packages.sproxq recoveredValue518 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue518));
                                                   java.awt.image.BufferedImage recoveredValue522 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                   java.awt.image.BufferedImage recoveredValue523 = recoveredValue522;
                                                   java.awt.Graphics2D recoveredValue524 = ((java.awt.image.BufferedImage)(recoveredValue522)).createGraphics();
                                                   java.awt.Graphics2D recoveredValue525 = recoveredValue524;
                                                   java.awt.AlphaComposite recoveredValue526 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                   ((java.awt.Graphics2D)(recoveredValue525)).setComposite((java.awt.Composite)(recoveredValue526));
                                                   com.spire.presentation.Shape recoveredValue527 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                   com.spire.presentation.packages.spruqr recoveredValue528 = ((com.spire.presentation.Shape)(recoveredValue527)).spr_u00A7__u253F_();
                                                   boolean recoveredValue529 = ((java.lang.Object)(recoveredValue528) instanceof com.spire.presentation.packages.sprjor);
                                                   if ((recoveredValue529 ? 1 : 0) == 0) {
                                                      float recoveredValue530 = recoveredValue23[0];
                                                      int recoveredValue531 = (int)(recoveredValue530);
                                                      int recoveredValue532 = (recoveredValue531 * 1280);
                                                      int recoveredValue533 = (recoveredValue532 / 960);
                                                      float recoveredValue534 = recoveredValue23[1];
                                                      int recoveredValue535 = (int)(recoveredValue534);
                                                      int recoveredValue536 = (recoveredValue535 * 1280);
                                                      int recoveredValue537 = (recoveredValue536 / 960);
                                                      boolean recoveredValue538 = ((java.awt.Graphics2D)(recoveredValue525)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue533), (int)(recoveredValue537), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue523));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue539 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue539))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   } else {
                                                      float recoveredValue540 = recoveredValue23[0];
                                                      int recoveredValue541 = (int)(recoveredValue540);
                                                      int recoveredValue542 = (recoveredValue541 * 1280);
                                                      int recoveredValue543 = (recoveredValue542 / 960);
                                                      float recoveredValue544 = recoveredValue23[1];
                                                      int recoveredValue545 = (int)(recoveredValue544);
                                                      int recoveredValue546 = (recoveredValue545 * 1280);
                                                      int recoveredValue547 = (recoveredValue546 / 960);
                                                      boolean recoveredValue548 = ((java.awt.Graphics2D)(recoveredValue525)).drawImage((java.awt.Image)(recoveredValue457), (int)(recoveredValue543), (int)(recoveredValue547), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue523));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue549 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue549))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       float recoveredValue551 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                       int recoveredValue552 = (int)(recoveredValue551);
                                       float recoveredValue553 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                       int recoveredValue554 = (int)(recoveredValue553);
                                       java.awt.Image recoveredValue555 = ((java.awt.image.BufferedImage)(recoveredValue550)).getScaledInstance((int)(recoveredValue552), (int)(recoveredValue554), (int)(4));
                                       java.awt.Image recoveredValue556 = recoveredValue555;
                                       tryExitrecoveredValue557: {
                                 try {
                                          float recoveredValue558 = recoveredValue23[0];
                                          int recoveredValue559 = (int)(recoveredValue558);
                                          int recoveredValue560 = (recoveredValue559 * 1280);
                                          int recoveredValue561 = (recoveredValue560 / 960);
                                          float recoveredValue562 = recoveredValue23[1];
                                          int recoveredValue563 = (int)(recoveredValue562);
                                          int recoveredValue564 = (recoveredValue563 * 1280);
                                          int recoveredValue565 = (recoveredValue564 / 960);
                                          boolean recoveredValue566 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue556), (int)(recoveredValue561), (int)(recoveredValue565), (java.awt.image.ImageObserver)(null));
                                          
                                          break tryExitrecoveredValue557;
                                       } catch (java.lang.Exception recoveredValue568) {
                                          ((java.lang.Exception)(recoveredValue568)).printStackTrace();
                                          int recoveredValue569 = (recoveredValue3 + 1);
                                          int recoveredValue570 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                          int[] recoveredValue571 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                          int recoveredValue572 = recoveredValue571[1];
                                          int recoveredValue573 = (recoveredValue570 + recoveredValue572);
                                          if (recoveredValue569 != recoveredValue573) {
                                             continue looprecoveredValue44;
                                          } else {
                                             looprecoveredValue574: while (true) {
                                                java.util.concurrent.ThreadPoolExecutor recoveredValue575 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                int recoveredValue576 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue575)).getActiveCount();
                                                if (recoveredValue576 != 1) {
                                                   continue looprecoveredValue574;
                                                } else {
                                                   com.spire.presentation.packages.sproxq recoveredValue577 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue577));
                                                   java.awt.image.BufferedImage recoveredValue581 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                   java.awt.image.BufferedImage recoveredValue582 = recoveredValue581;
                                                   java.awt.Graphics2D recoveredValue583 = ((java.awt.image.BufferedImage)(recoveredValue581)).createGraphics();
                                                   java.awt.Graphics2D recoveredValue584 = recoveredValue583;
                                                   java.awt.AlphaComposite recoveredValue585 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                   ((java.awt.Graphics2D)(recoveredValue584)).setComposite((java.awt.Composite)(recoveredValue585));
                                                   com.spire.presentation.Shape recoveredValue586 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                   com.spire.presentation.packages.spruqr recoveredValue587 = ((com.spire.presentation.Shape)(recoveredValue586)).spr_u00A7__u253F_();
                                                   boolean recoveredValue588 = ((java.lang.Object)(recoveredValue587) instanceof com.spire.presentation.packages.sprjor);
                                                   if ((recoveredValue588 ? 1 : 0) == 0) {
                                                      float recoveredValue589 = recoveredValue23[0];
                                                      int recoveredValue590 = (int)(recoveredValue589);
                                                      int recoveredValue591 = (recoveredValue590 * 1280);
                                                      int recoveredValue592 = (recoveredValue591 / 960);
                                                      float recoveredValue593 = recoveredValue23[1];
                                                      int recoveredValue594 = (int)(recoveredValue593);
                                                      int recoveredValue595 = (recoveredValue594 * 1280);
                                                      int recoveredValue596 = (recoveredValue595 / 960);
                                                      boolean recoveredValue597 = ((java.awt.Graphics2D)(recoveredValue584)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue592), (int)(recoveredValue596), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue582));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue598 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue598))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   } else {
                                                      float recoveredValue599 = recoveredValue23[0];
                                                      int recoveredValue600 = (int)(recoveredValue599);
                                                      int recoveredValue601 = (recoveredValue600 * 1280);
                                                      int recoveredValue602 = (recoveredValue601 / 960);
                                                      float recoveredValue603 = recoveredValue23[1];
                                                      int recoveredValue604 = (int)(recoveredValue603);
                                                      int recoveredValue605 = (recoveredValue604 * 1280);
                                                      int recoveredValue606 = (recoveredValue605 / 960);
                                                      boolean recoveredValue607 = ((java.awt.Graphics2D)(recoveredValue584)).drawImage((java.awt.Image)(recoveredValue556), (int)(recoveredValue602), (int)(recoveredValue606), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue582));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue608 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue608))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue609 = (recoveredValue3 + 1);
                                       int recoveredValue610 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                       int[] recoveredValue611 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue612 = recoveredValue611[1];
                                       int recoveredValue613 = (recoveredValue610 + recoveredValue612);
                                       if (recoveredValue609 != recoveredValue613) {
                                          continue looprecoveredValue44;
                                       } else {
                                          looprecoveredValue614: while (true) {
                                             java.util.concurrent.ThreadPoolExecutor recoveredValue615 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                             int recoveredValue616 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue615)).getActiveCount();
                                             if (recoveredValue616 != 1) {
                                                continue looprecoveredValue614;
                                             } else {
                                                com.spire.presentation.packages.sproxq recoveredValue617 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue617));
                                                java.awt.image.BufferedImage recoveredValue621 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                java.awt.image.BufferedImage recoveredValue622 = recoveredValue621;
                                                java.awt.Graphics2D recoveredValue623 = ((java.awt.image.BufferedImage)(recoveredValue621)).createGraphics();
                                                java.awt.Graphics2D recoveredValue624 = recoveredValue623;
                                                java.awt.AlphaComposite recoveredValue625 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                ((java.awt.Graphics2D)(recoveredValue624)).setComposite((java.awt.Composite)(recoveredValue625));
                                                com.spire.presentation.Shape recoveredValue626 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                com.spire.presentation.packages.spruqr recoveredValue627 = ((com.spire.presentation.Shape)(recoveredValue626)).spr_u00A7__u253F_();
                                                boolean recoveredValue628 = ((java.lang.Object)(recoveredValue627) instanceof com.spire.presentation.packages.sprjor);
                                                if ((recoveredValue628 ? 1 : 0) == 0) {
                                                   float recoveredValue629 = recoveredValue23[0];
                                                   int recoveredValue630 = (int)(recoveredValue629);
                                                   int recoveredValue631 = (recoveredValue630 * 1280);
                                                   int recoveredValue632 = (recoveredValue631 / 960);
                                                   float recoveredValue633 = recoveredValue23[1];
                                                   int recoveredValue634 = (int)(recoveredValue633);
                                                   int recoveredValue635 = (recoveredValue634 * 1280);
                                                   int recoveredValue636 = (recoveredValue635 / 960);
                                                   boolean recoveredValue637 = ((java.awt.Graphics2D)(recoveredValue624)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue632), (int)(recoveredValue636), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue622));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue638 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue638))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                } else {
                                                   float recoveredValue639 = recoveredValue23[0];
                                                   int recoveredValue640 = (int)(recoveredValue639);
                                                   int recoveredValue641 = (recoveredValue640 * 1280);
                                                   int recoveredValue642 = (recoveredValue641 / 960);
                                                   float recoveredValue643 = recoveredValue23[1];
                                                   int recoveredValue644 = (int)(recoveredValue643);
                                                   int recoveredValue645 = (recoveredValue644 * 1280);
                                                   int recoveredValue646 = (recoveredValue645 / 960);
                                                   boolean recoveredValue647 = ((java.awt.Graphics2D)(recoveredValue624)).drawImage((java.awt.Image)(recoveredValue556), (int)(recoveredValue642), (int)(recoveredValue646), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue622));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue648 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue648))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.Shape recoveredValue649 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                    com.spire.presentation.packages.spruqr recoveredValue650 = ((com.spire.presentation.Shape)(recoveredValue649)).spr_u00A7__u253F_();
                                    com.spire.presentation.packages.sprygr recoveredValue651 = (com.spire.presentation.packages.sprygr)((java.lang.Object)(recoveredValue650));
                                    com.spire.presentation.packages.sprygr recoveredValue652 = recoveredValue651;
                                    float recoveredValue653 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                    int recoveredValue654 = (int)(recoveredValue653);
                                    ((com.spire.presentation.packages.sprygr)(recoveredValue652)).spr_u25CF__u2540_((int)(recoveredValue654));
                                    float recoveredValue655 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                    int recoveredValue656 = (int)(recoveredValue655);
                                    ((com.spire.presentation.packages.sprygr)(recoveredValue652)).spr_u2544__u2540_((int)(recoveredValue656));
                                    int[] recoveredValue657 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                    int recoveredValue658 = recoveredValue657[1];
                                    int recoveredValue659 = (recoveredValue3 - recoveredValue658);
                                    int recoveredValue660 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                    int recoveredValue661 = (recoveredValue660 - 1);
                                    java.awt.image.BufferedImage recoveredValue662 = ((com.spire.presentation.packages.sprygr)(recoveredValue652)).spr_u2444__u2540_((int)(recoveredValue659), (int)(recoveredValue661), (java.awt.image.BufferedImage)(recoveredValue293));
                                    java.awt.image.BufferedImage recoveredValue663 = recoveredValue662;
                                    float recoveredValue664 = recoveredValue23[0];
                                    int recoveredValue665 = (int)(recoveredValue664);
                                    int recoveredValue666 = (recoveredValue665 * 1280);
                                    int recoveredValue667 = (recoveredValue666 / 960);
                                    float recoveredValue668 = recoveredValue23[1];
                                    int recoveredValue669 = (int)(recoveredValue668);
                                    int recoveredValue670 = (recoveredValue669 * 1280);
                                    int recoveredValue671 = (recoveredValue670 / 960);
                                    boolean recoveredValue672 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue663), (int)(recoveredValue667), (int)(recoveredValue671), (java.awt.image.ImageObserver)(null));
                                    int recoveredValue673 = (recoveredValue3 + 1);
                                    int recoveredValue674 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                    int[] recoveredValue675 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                    int recoveredValue676 = recoveredValue675[1];
                                    int recoveredValue677 = (recoveredValue674 + recoveredValue676);
                                    if (recoveredValue673 != recoveredValue677) {
                                       continue looprecoveredValue44;
                                    } else {
                                       looprecoveredValue678: while (true) {
                                          java.util.concurrent.ThreadPoolExecutor recoveredValue679 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                          int recoveredValue680 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue679)).getActiveCount();
                                          if (recoveredValue680 != 1) {
                                             continue looprecoveredValue678;
                                          } else {
                                             com.spire.presentation.packages.sproxq recoveredValue681 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue681));
                                             java.awt.image.BufferedImage recoveredValue685 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                             java.awt.image.BufferedImage recoveredValue686 = recoveredValue685;
                                             java.awt.Graphics2D recoveredValue687 = ((java.awt.image.BufferedImage)(recoveredValue685)).createGraphics();
                                             java.awt.Graphics2D recoveredValue688 = recoveredValue687;
                                             java.awt.AlphaComposite recoveredValue689 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                             ((java.awt.Graphics2D)(recoveredValue688)).setComposite((java.awt.Composite)(recoveredValue689));
                                             com.spire.presentation.Shape recoveredValue690 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                             com.spire.presentation.packages.spruqr recoveredValue691 = ((com.spire.presentation.Shape)(recoveredValue690)).spr_u00A7__u253F_();
                                             boolean recoveredValue692 = ((java.lang.Object)(recoveredValue691) instanceof com.spire.presentation.packages.sprjor);
                                             if ((recoveredValue692 ? 1 : 0) == 0) {
                                                float recoveredValue693 = recoveredValue23[0];
                                                int recoveredValue694 = (int)(recoveredValue693);
                                                int recoveredValue695 = (recoveredValue694 * 1280);
                                                int recoveredValue696 = (recoveredValue695 / 960);
                                                float recoveredValue697 = recoveredValue23[1];
                                                int recoveredValue698 = (int)(recoveredValue697);
                                                int recoveredValue699 = (recoveredValue698 * 1280);
                                                int recoveredValue700 = (recoveredValue699 / 960);
                                                boolean recoveredValue701 = ((java.awt.Graphics2D)(recoveredValue688)).drawImage((java.awt.Image)(recoveredValue293), (int)(recoveredValue696), (int)(recoveredValue700), (java.awt.image.ImageObserver)(null));
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue686));
                                                com.spire.presentation.packages.sprxqr[] recoveredValue702 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                ((java.lang.Object[])(recoveredValue702))[0] = recoveredValue239;
                                                continue looprecoveredValue44;
                                             } else {
                                                float recoveredValue703 = recoveredValue23[0];
                                                int recoveredValue704 = (int)(recoveredValue703);
                                                int recoveredValue705 = (recoveredValue704 * 1280);
                                                int recoveredValue706 = (recoveredValue705 / 960);
                                                float recoveredValue707 = recoveredValue23[1];
                                                int recoveredValue708 = (int)(recoveredValue707);
                                                int recoveredValue709 = (recoveredValue708 * 1280);
                                                int recoveredValue710 = (recoveredValue709 / 960);
                                                boolean recoveredValue711 = ((java.awt.Graphics2D)(recoveredValue688)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue294)), (int)(recoveredValue706), (int)(recoveredValue710), (java.awt.image.ImageObserver)(null));
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue686));
                                                com.spire.presentation.packages.sprxqr[] recoveredValue712 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                ((java.lang.Object[])(recoveredValue712))[0] = recoveredValue239;
                                                continue looprecoveredValue44;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue713 = 1;
                        if (recoveredValue713 == 0) {
                           com.spire.presentation.packages.sproxq recoveredValue714 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                           com.spire.presentation.packages.sproxq recoveredValue715 = com.spire.presentation.packages.sproxq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue714)) != ((java.lang.Object)(recoveredValue715))) {
                              com.spire.presentation.packages.sproxq recoveredValue716 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                              com.spire.presentation.packages.sproxq recoveredValue717 = com.spire.presentation.packages.sproxq.spr_u2020_;
                              if (((java.lang.Object)(recoveredValue716)) != ((java.lang.Object)(recoveredValue717))) {
                                 continue looprecoveredValue44;
                              } else {
                                 java.awt.image.BufferedImage recoveredValue718 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                 boolean recoveredValue719 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue718), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                                 continue looprecoveredValue44;
                              }
                           } else {
                              java.util.List recoveredValue720 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                              java.lang.Object recoveredValue721 = ((java.util.List)(recoveredValue720)).get((int)(0));
                              com.spire.presentation.Shape recoveredValue722 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue721));
                              com.spire.presentation.Shape recoveredValue723 = recoveredValue722;
                              tryExitrecoveredValue724: {
                        try {
                                 java.awt.image.BufferedImage recoveredValue725 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                 float recoveredValue726 = ((com.spire.presentation.Shape)(recoveredValue723)).spr_u2546__uFEFF__u2014_();
                                 int recoveredValue727 = (int)(recoveredValue726);
                                 int recoveredValue728 = (recoveredValue727 * 1280);
                                 int recoveredValue729 = (recoveredValue728 / 960);
                                 float recoveredValue730 = ((com.spire.presentation.Shape)(recoveredValue723)).spr_u3181_();
                                 int recoveredValue731 = (int)(recoveredValue730);
                                 int recoveredValue732 = (recoveredValue731 * 1280);
                                 int recoveredValue733 = (recoveredValue732 / 960);
                                 boolean recoveredValue734 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue725), (int)(recoveredValue729), (int)(recoveredValue733), (java.awt.image.ImageObserver)(null));
                                 
                                 break tryExitrecoveredValue724;
                              } catch (java.lang.Exception recoveredValue736) {
                                 ((java.lang.Exception)(recoveredValue736)).printStackTrace();
                                 continue looprecoveredValue44;
                              }
                              }
                              continue looprecoveredValue44;
                           }
                        } else {
                           java.util.List recoveredValue737 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                           com.spire.presentation.Shape recoveredValue738 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                           boolean recoveredValue739 = ((java.util.List)(recoveredValue737)).contains((java.lang.Object)(recoveredValue738));
                           if ((recoveredValue739 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sproxq recoveredValue740 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                              com.spire.presentation.packages.sproxq recoveredValue741 = com.spire.presentation.packages.sproxq.spr_u201D_;
                              if (((java.lang.Object)(recoveredValue740)) != ((java.lang.Object)(recoveredValue741))) {
                                 com.spire.presentation.packages.sproxq recoveredValue742 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2525__u2541_();
                                 com.spire.presentation.packages.sproxq recoveredValue743 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                 if (((java.lang.Object)(recoveredValue742)) != ((java.lang.Object)(recoveredValue743))) {
                                    continue looprecoveredValue44;
                                 } else {
                                    java.awt.image.BufferedImage recoveredValue744 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                    boolean recoveredValue745 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue744), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                                    continue looprecoveredValue44;
                                 }
                              } else {
                                 java.util.List recoveredValue746 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u00AC__u00AE_();
                                 java.lang.Object recoveredValue747 = ((java.util.List)(recoveredValue746)).get((int)(0));
                                 com.spire.presentation.Shape recoveredValue748 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue747));
                                 com.spire.presentation.Shape recoveredValue749 = recoveredValue748;
                                 tryExitrecoveredValue750: {
                           try {
                                    java.awt.image.BufferedImage recoveredValue751 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                                    float recoveredValue752 = ((com.spire.presentation.Shape)(recoveredValue749)).spr_u2546__uFEFF__u2014_();
                                    int recoveredValue753 = (int)(recoveredValue752);
                                    int recoveredValue754 = (recoveredValue753 * 1280);
                                    int recoveredValue755 = (recoveredValue754 / 960);
                                    float recoveredValue756 = ((com.spire.presentation.Shape)(recoveredValue749)).spr_u3181_();
                                    int recoveredValue757 = (int)(recoveredValue756);
                                    int recoveredValue758 = (recoveredValue757 * 1280);
                                    int recoveredValue759 = (recoveredValue758 / 960);
                                    boolean recoveredValue760 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue751), (int)(recoveredValue755), (int)(recoveredValue759), (java.awt.image.ImageObserver)(null));
                                    
                                    break tryExitrecoveredValue750;
                                 } catch (java.lang.Exception recoveredValue762) {
                                    ((java.lang.Exception)(recoveredValue762)).printStackTrace();
                                    continue looprecoveredValue44;
                                 }
                                 }
                                 continue looprecoveredValue44;
                              }
                           } else {
                              java.awt.image.BufferedImage recoveredValue763 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2523__u00A7_();
                              java.awt.image.BufferedImage recoveredValue764 = recoveredValue763;
                              java.lang.Object recoveredValue765 = null;
                              com.spire.presentation.Shape recoveredValue766 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                              com.spire.presentation.packages.spruqr recoveredValue767 = ((com.spire.presentation.Shape)(recoveredValue766)).spr_u00A7__u253F_();
                              boolean recoveredValue768 = ((java.lang.Object)(recoveredValue767) instanceof com.spire.presentation.packages.sprnlr);
                              if ((recoveredValue768 ? 1 : 0) != 0) {
                                 com.spire.presentation.Shape recoveredValue769 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                 com.spire.presentation.packages.spruqr recoveredValue770 = ((com.spire.presentation.Shape)(recoveredValue769)).spr_u00A7__u253F_();
                                 com.spire.presentation.packages.sprygr recoveredValue771 = (com.spire.presentation.packages.sprygr)((java.lang.Object)(recoveredValue770));
                                 com.spire.presentation.packages.sprygr recoveredValue772 = recoveredValue771;
                                 float recoveredValue773 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                 int recoveredValue774 = (int)(recoveredValue773);
                                 ((com.spire.presentation.packages.sprygr)(recoveredValue772)).spr_u25CF__u2540_((int)(recoveredValue774));
                                 float recoveredValue775 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                 int recoveredValue776 = (int)(recoveredValue775);
                                 ((com.spire.presentation.packages.sprygr)(recoveredValue772)).spr_u2544__u2540_((int)(recoveredValue776));
                                 int[] recoveredValue777 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                 int recoveredValue778 = recoveredValue777[1];
                                 int recoveredValue779 = (recoveredValue3 - recoveredValue778);
                                 int recoveredValue780 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                 int recoveredValue781 = (recoveredValue780 - 1);
                                 java.awt.image.BufferedImage recoveredValue782 = ((com.spire.presentation.packages.sprygr)(recoveredValue772)).spr_u2444__u2540_((int)(recoveredValue779), (int)(recoveredValue781), (java.awt.image.BufferedImage)(recoveredValue764));
                                 java.awt.image.BufferedImage recoveredValue783 = recoveredValue782;
                                 float recoveredValue784 = recoveredValue23[0];
                                 int recoveredValue785 = (int)(recoveredValue784);
                                 int recoveredValue786 = (recoveredValue785 * 1280);
                                 int recoveredValue787 = (recoveredValue786 / 960);
                                 float recoveredValue788 = recoveredValue23[1];
                                 int recoveredValue789 = (int)(recoveredValue788);
                                 int recoveredValue790 = (recoveredValue789 * 1280);
                                 int recoveredValue791 = (recoveredValue790 / 960);
                                 boolean recoveredValue792 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue783), (int)(recoveredValue787), (int)(recoveredValue791), (java.awt.image.ImageObserver)(null));
                                 int recoveredValue793 = (recoveredValue3 + 1);
                                 int recoveredValue794 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                 int[] recoveredValue795 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                 int recoveredValue796 = recoveredValue795[1];
                                 int recoveredValue797 = (recoveredValue794 + recoveredValue796);
                                 if (recoveredValue793 != recoveredValue797) {
                                    continue looprecoveredValue44;
                                 } else {
                                    looprecoveredValue798: while (true) {
                                       java.util.concurrent.ThreadPoolExecutor recoveredValue799 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                       int recoveredValue800 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue799)).getActiveCount();
                                       if (recoveredValue800 != 1) {
                                          continue looprecoveredValue798;
                                       } else {
                                          com.spire.presentation.packages.sproxq recoveredValue801 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                          ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue801));
                                          java.awt.image.BufferedImage recoveredValue805 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                          java.awt.image.BufferedImage recoveredValue806 = recoveredValue805;
                                          java.awt.Graphics2D recoveredValue807 = ((java.awt.image.BufferedImage)(recoveredValue805)).createGraphics();
                                          java.awt.Graphics2D recoveredValue808 = recoveredValue807;
                                          java.awt.AlphaComposite recoveredValue809 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                          ((java.awt.Graphics2D)(recoveredValue808)).setComposite((java.awt.Composite)(recoveredValue809));
                                          com.spire.presentation.Shape recoveredValue810 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                          com.spire.presentation.packages.spruqr recoveredValue811 = ((com.spire.presentation.Shape)(recoveredValue810)).spr_u00A7__u253F_();
                                          boolean recoveredValue812 = ((java.lang.Object)(recoveredValue811) instanceof com.spire.presentation.packages.sprjor);
                                          if ((recoveredValue812 ? 1 : 0) == 0) {
                                             float recoveredValue813 = recoveredValue23[0];
                                             int recoveredValue814 = (int)(recoveredValue813);
                                             int recoveredValue815 = (recoveredValue814 * 1280);
                                             int recoveredValue816 = (recoveredValue815 / 960);
                                             float recoveredValue817 = recoveredValue23[1];
                                             int recoveredValue818 = (int)(recoveredValue817);
                                             int recoveredValue819 = (recoveredValue818 * 1280);
                                             int recoveredValue820 = (recoveredValue819 / 960);
                                             boolean recoveredValue821 = ((java.awt.Graphics2D)(recoveredValue808)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue816), (int)(recoveredValue820), (java.awt.image.ImageObserver)(null));
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue806));
                                             com.spire.presentation.packages.sprxqr[] recoveredValue822 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                             ((java.lang.Object[])(recoveredValue822))[0] = recoveredValue239;
                                             continue looprecoveredValue44;
                                          } else {
                                             float recoveredValue823 = recoveredValue23[0];
                                             int recoveredValue824 = (int)(recoveredValue823);
                                             int recoveredValue825 = (recoveredValue824 * 1280);
                                             int recoveredValue826 = (recoveredValue825 / 960);
                                             float recoveredValue827 = recoveredValue23[1];
                                             int recoveredValue828 = (int)(recoveredValue827);
                                             int recoveredValue829 = (recoveredValue828 * 1280);
                                             int recoveredValue830 = (recoveredValue829 / 960);
                                             boolean recoveredValue831 = ((java.awt.Graphics2D)(recoveredValue808)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue765)), (int)(recoveredValue826), (int)(recoveredValue830), (java.awt.image.ImageObserver)(null));
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue806));
                                             com.spire.presentation.packages.sprxqr[] recoveredValue832 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                             ((java.lang.Object[])(recoveredValue832))[0] = recoveredValue239;
                                             continue looprecoveredValue44;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.Shape recoveredValue833 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                 com.spire.presentation.packages.spruqr recoveredValue834 = ((com.spire.presentation.Shape)(recoveredValue833)).spr_u00A7__u253F_();
                                 boolean recoveredValue835 = ((java.lang.Object)(recoveredValue834) instanceof com.spire.presentation.packages.sprnrr);
                                 if ((recoveredValue835 ? 1 : 0) == 0) {
                                    com.spire.presentation.Shape recoveredValue836 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                    com.spire.presentation.packages.spruqr recoveredValue837 = ((com.spire.presentation.Shape)(recoveredValue836)).spr_u00A7__u253F_();
                                    boolean recoveredValue838 = ((java.lang.Object)(recoveredValue837) instanceof com.spire.presentation.packages.sprjor);
                                    if ((recoveredValue838 ? 1 : 0) == 0) {
                                       java.awt.AlphaComposite recoveredValue839 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                       ((java.awt.Graphics2D)(recoveredValue39)).setComposite((java.awt.Composite)(recoveredValue839));
                                       float recoveredValue840 = recoveredValue23[0];
                                       int recoveredValue841 = (int)(recoveredValue840);
                                       int recoveredValue842 = (recoveredValue841 * 1280);
                                       int recoveredValue843 = (recoveredValue842 / 960);
                                       float recoveredValue844 = recoveredValue23[1];
                                       int recoveredValue845 = (int)(recoveredValue844);
                                       int recoveredValue846 = (recoveredValue845 * 1280);
                                       int recoveredValue847 = (recoveredValue846 / 960);
                                       boolean recoveredValue848 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue843), (int)(recoveredValue847), (java.awt.image.ImageObserver)(null));
                                       java.awt.AlphaComposite recoveredValue849 = java.awt.AlphaComposite.getInstance((int)(3), (float)(1.0F));
                                       ((java.awt.Graphics2D)(recoveredValue39)).setComposite((java.awt.Composite)(recoveredValue849));
                                       int recoveredValue850 = (recoveredValue3 + 1);
                                       int recoveredValue851 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                       int[] recoveredValue852 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue853 = recoveredValue852[1];
                                       int recoveredValue854 = (recoveredValue851 + recoveredValue853);
                                       if (recoveredValue850 != recoveredValue854) {
                                          continue looprecoveredValue44;
                                       } else {
                                          looprecoveredValue855: while (true) {
                                             java.util.concurrent.ThreadPoolExecutor recoveredValue856 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                             int recoveredValue857 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue856)).getActiveCount();
                                             if (recoveredValue857 != 1) {
                                                continue looprecoveredValue855;
                                             } else {
                                                com.spire.presentation.packages.sproxq recoveredValue858 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue858));
                                                java.awt.image.BufferedImage recoveredValue862 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                java.awt.image.BufferedImage recoveredValue863 = recoveredValue862;
                                                java.awt.Graphics2D recoveredValue864 = ((java.awt.image.BufferedImage)(recoveredValue862)).createGraphics();
                                                java.awt.Graphics2D recoveredValue865 = recoveredValue864;
                                                java.awt.AlphaComposite recoveredValue866 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                ((java.awt.Graphics2D)(recoveredValue865)).setComposite((java.awt.Composite)(recoveredValue866));
                                                com.spire.presentation.Shape recoveredValue867 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                com.spire.presentation.packages.spruqr recoveredValue868 = ((com.spire.presentation.Shape)(recoveredValue867)).spr_u00A7__u253F_();
                                                boolean recoveredValue869 = ((java.lang.Object)(recoveredValue868) instanceof com.spire.presentation.packages.sprjor);
                                                if ((recoveredValue869 ? 1 : 0) == 0) {
                                                   float recoveredValue870 = recoveredValue23[0];
                                                   int recoveredValue871 = (int)(recoveredValue870);
                                                   int recoveredValue872 = (recoveredValue871 * 1280);
                                                   int recoveredValue873 = (recoveredValue872 / 960);
                                                   float recoveredValue874 = recoveredValue23[1];
                                                   int recoveredValue875 = (int)(recoveredValue874);
                                                   int recoveredValue876 = (recoveredValue875 * 1280);
                                                   int recoveredValue877 = (recoveredValue876 / 960);
                                                   boolean recoveredValue878 = ((java.awt.Graphics2D)(recoveredValue865)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue873), (int)(recoveredValue877), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue863));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue879 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue879))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                } else {
                                                   float recoveredValue880 = recoveredValue23[0];
                                                   int recoveredValue881 = (int)(recoveredValue880);
                                                   int recoveredValue882 = (recoveredValue881 * 1280);
                                                   int recoveredValue883 = (recoveredValue882 / 960);
                                                   float recoveredValue884 = recoveredValue23[1];
                                                   int recoveredValue885 = (int)(recoveredValue884);
                                                   int recoveredValue886 = (recoveredValue885 * 1280);
                                                   int recoveredValue887 = (recoveredValue886 / 960);
                                                   boolean recoveredValue888 = ((java.awt.Graphics2D)(recoveredValue865)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue765)), (int)(recoveredValue883), (int)(recoveredValue887), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue863));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue889 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue889))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       java.lang.StringBuilder recoveredValue891 = new java.lang.StringBuilder();
                                       com.spire.presentation.packages.sprmrz recoveredValue892 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2031_;
                                       java.lang.String recoveredValue893 = ((com.spire.presentation.packages.sprmrz)(recoveredValue892)).spr_u322B__u20E1__u25A0_();
                                       java.lang.StringBuilder recoveredValue894 = ((java.lang.StringBuilder)(recoveredValue891)).insert((int)(0), (java.lang.String)(recoveredValue893));
                                       com.spire.presentation.packages.sprnwba recoveredValue895 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2018_;
                                       int recoveredValue896 = ((com.spire.presentation.packages.sprnwba)(recoveredValue895)).getSlideNumber();
                                       java.lang.StringBuilder recoveredValue897 = ((java.lang.StringBuilder)(recoveredValue894)).append((int)(recoveredValue896));
                                       java.lang.String recoveredValue898 = "W\u0010]\u001c\u001f\nT\tP\u000bP\r^\u000b";
                                       java.lang.String recoveredValue899 = com.spire.presentation.packages.sprebz.spr_u2156__u201C_((java.lang.String)(recoveredValue898));
                                       java.lang.String recoveredValue900 = java.lang.System.getProperty((java.lang.String)(recoveredValue899));
                                       java.lang.StringBuilder recoveredValue901 = ((java.lang.StringBuilder)(recoveredValue897)).append((java.lang.String)(recoveredValue900));
                                       java.lang.String recoveredValue902 = "frame_%06d.png";
                                       java.lang.Object[] recoveredValue903 = new java.lang.Object[1];
                                       int recoveredValue904 = (recoveredValue3 + 1);
                                       int[] recoveredValue905 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue906 = recoveredValue905[1];
                                       int recoveredValue907 = (recoveredValue904 - recoveredValue906);
                                       java.lang.Integer recoveredValue908 = java.lang.Integer.valueOf((int)(recoveredValue907));
                                       ((java.lang.Object[])(recoveredValue903))[0] = recoveredValue908;
                                       java.lang.String recoveredValue909 = java.lang.String.format((java.lang.String)(recoveredValue902), (java.lang.Object[])(recoveredValue903));
                                       java.lang.StringBuilder recoveredValue910 = ((java.lang.StringBuilder)(recoveredValue901)).append((java.lang.String)(recoveredValue909));
                                       java.lang.String recoveredValue911 = ((java.lang.StringBuilder)(recoveredValue910)).toString();
                                       java.lang.String recoveredValue912 = recoveredValue911;
                                       java.lang.Object recoveredValue913 = null;
                                       java.lang.Object recoveredValue914 = (java.lang.Object)((java.lang.Object)(recoveredValue913));
                                       java.awt.image.BufferedImage recoveredValue1021;
                                       tryExitrecoveredValue915: {
                                 try {
                                          java.io.File recoveredValue917 = new java.io.File((java.lang.String)(recoveredValue912));
                                          java.awt.image.BufferedImage recoveredValue918 = javax.imageio.ImageIO.read((java.io.File)(recoveredValue917));
                                          java.awt.image.BufferedImage recoveredValue919 = recoveredValue918;
                                          recoveredValue914 = (java.lang.Object)(recoveredValue919);
                                          recoveredValue1021 = (java.awt.image.BufferedImage)(recoveredValue919);
                                          break tryExitrecoveredValue915;
                                       } catch (java.io.IOException recoveredValue921) {
                                          java.lang.Object recoveredValue922 = recoveredValue914;
                                          ((java.io.IOException)(recoveredValue921)).printStackTrace();
                                          float recoveredValue923 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                          int recoveredValue924 = (int)(recoveredValue923);
                                          float recoveredValue925 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                          int recoveredValue926 = (int)(recoveredValue925);
                                          java.awt.Image recoveredValue927 = ((java.awt.image.BufferedImage)(recoveredValue922)).getScaledInstance((int)(recoveredValue924), (int)(recoveredValue926), (int)(4));
                                          java.awt.Image recoveredValue928 = recoveredValue927;
                                          tryExitrecoveredValue929: {
                                    try {
                                             float recoveredValue930 = recoveredValue23[0];
                                             int recoveredValue931 = (int)(recoveredValue930);
                                             int recoveredValue932 = (recoveredValue931 * 1280);
                                             int recoveredValue933 = (recoveredValue932 / 960);
                                             float recoveredValue934 = recoveredValue23[1];
                                             int recoveredValue935 = (int)(recoveredValue934);
                                             int recoveredValue936 = (recoveredValue935 * 1280);
                                             int recoveredValue937 = (recoveredValue936 / 960);
                                             boolean recoveredValue938 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue928), (int)(recoveredValue933), (int)(recoveredValue937), (java.awt.image.ImageObserver)(null));
                                             
                                             break tryExitrecoveredValue929;
                                          } catch (java.lang.Exception recoveredValue940) {
                                             ((java.lang.Exception)(recoveredValue940)).printStackTrace();
                                             int recoveredValue941 = (recoveredValue3 + 1);
                                             int recoveredValue942 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                             int[] recoveredValue943 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                             int recoveredValue944 = recoveredValue943[1];
                                             int recoveredValue945 = (recoveredValue942 + recoveredValue944);
                                             if (recoveredValue941 != recoveredValue945) {
                                                continue looprecoveredValue44;
                                             } else {
                                                looprecoveredValue946: while (true) {
                                                   java.util.concurrent.ThreadPoolExecutor recoveredValue947 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                   int recoveredValue948 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue947)).getActiveCount();
                                                   if (recoveredValue948 != 1) {
                                                      continue looprecoveredValue946;
                                                   } else {
                                                      com.spire.presentation.packages.sproxq recoveredValue949 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue949));
                                                      java.awt.image.BufferedImage recoveredValue953 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                      java.awt.image.BufferedImage recoveredValue954 = recoveredValue953;
                                                      java.awt.Graphics2D recoveredValue955 = ((java.awt.image.BufferedImage)(recoveredValue953)).createGraphics();
                                                      java.awt.Graphics2D recoveredValue956 = recoveredValue955;
                                                      java.awt.AlphaComposite recoveredValue957 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                      ((java.awt.Graphics2D)(recoveredValue956)).setComposite((java.awt.Composite)(recoveredValue957));
                                                      com.spire.presentation.Shape recoveredValue958 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                      com.spire.presentation.packages.spruqr recoveredValue959 = ((com.spire.presentation.Shape)(recoveredValue958)).spr_u00A7__u253F_();
                                                      boolean recoveredValue960 = ((java.lang.Object)(recoveredValue959) instanceof com.spire.presentation.packages.sprjor);
                                                      if ((recoveredValue960 ? 1 : 0) == 0) {
                                                         float recoveredValue961 = recoveredValue23[0];
                                                         int recoveredValue962 = (int)(recoveredValue961);
                                                         int recoveredValue963 = (recoveredValue962 * 1280);
                                                         int recoveredValue964 = (recoveredValue963 / 960);
                                                         float recoveredValue965 = recoveredValue23[1];
                                                         int recoveredValue966 = (int)(recoveredValue965);
                                                         int recoveredValue967 = (recoveredValue966 * 1280);
                                                         int recoveredValue968 = (recoveredValue967 / 960);
                                                         boolean recoveredValue969 = ((java.awt.Graphics2D)(recoveredValue956)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue964), (int)(recoveredValue968), (java.awt.image.ImageObserver)(null));
                                                         ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue954));
                                                         com.spire.presentation.packages.sprxqr[] recoveredValue970 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                         ((java.lang.Object[])(recoveredValue970))[0] = recoveredValue239;
                                                         continue looprecoveredValue44;
                                                      } else {
                                                         float recoveredValue971 = recoveredValue23[0];
                                                         int recoveredValue972 = (int)(recoveredValue971);
                                                         int recoveredValue973 = (recoveredValue972 * 1280);
                                                         int recoveredValue974 = (recoveredValue973 / 960);
                                                         float recoveredValue975 = recoveredValue23[1];
                                                         int recoveredValue976 = (int)(recoveredValue975);
                                                         int recoveredValue977 = (recoveredValue976 * 1280);
                                                         int recoveredValue978 = (recoveredValue977 / 960);
                                                         boolean recoveredValue979 = ((java.awt.Graphics2D)(recoveredValue956)).drawImage((java.awt.Image)(recoveredValue928), (int)(recoveredValue974), (int)(recoveredValue978), (java.awt.image.ImageObserver)(null));
                                                         ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue954));
                                                         com.spire.presentation.packages.sprxqr[] recoveredValue980 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                         ((java.lang.Object[])(recoveredValue980))[0] = recoveredValue239;
                                                         continue looprecoveredValue44;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          int recoveredValue981 = (recoveredValue3 + 1);
                                          int recoveredValue982 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                          int[] recoveredValue983 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                          int recoveredValue984 = recoveredValue983[1];
                                          int recoveredValue985 = (recoveredValue982 + recoveredValue984);
                                          if (recoveredValue981 != recoveredValue985) {
                                             continue looprecoveredValue44;
                                          } else {
                                             looprecoveredValue986: while (true) {
                                                java.util.concurrent.ThreadPoolExecutor recoveredValue987 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                int recoveredValue988 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue987)).getActiveCount();
                                                if (recoveredValue988 != 1) {
                                                   continue looprecoveredValue986;
                                                } else {
                                                   com.spire.presentation.packages.sproxq recoveredValue989 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue989));
                                                   java.awt.image.BufferedImage recoveredValue993 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                   java.awt.image.BufferedImage recoveredValue994 = recoveredValue993;
                                                   java.awt.Graphics2D recoveredValue995 = ((java.awt.image.BufferedImage)(recoveredValue993)).createGraphics();
                                                   java.awt.Graphics2D recoveredValue996 = recoveredValue995;
                                                   java.awt.AlphaComposite recoveredValue997 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                   ((java.awt.Graphics2D)(recoveredValue996)).setComposite((java.awt.Composite)(recoveredValue997));
                                                   com.spire.presentation.Shape recoveredValue998 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                   com.spire.presentation.packages.spruqr recoveredValue999 = ((com.spire.presentation.Shape)(recoveredValue998)).spr_u00A7__u253F_();
                                                   boolean recoveredValue1000 = ((java.lang.Object)(recoveredValue999) instanceof com.spire.presentation.packages.sprjor);
                                                   if ((recoveredValue1000 ? 1 : 0) == 0) {
                                                      float recoveredValue1001 = recoveredValue23[0];
                                                      int recoveredValue1002 = (int)(recoveredValue1001);
                                                      int recoveredValue1003 = (recoveredValue1002 * 1280);
                                                      int recoveredValue1004 = (recoveredValue1003 / 960);
                                                      float recoveredValue1005 = recoveredValue23[1];
                                                      int recoveredValue1006 = (int)(recoveredValue1005);
                                                      int recoveredValue1007 = (recoveredValue1006 * 1280);
                                                      int recoveredValue1008 = (recoveredValue1007 / 960);
                                                      boolean recoveredValue1009 = ((java.awt.Graphics2D)(recoveredValue996)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue1004), (int)(recoveredValue1008), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue994));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue1010 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue1010))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   } else {
                                                      float recoveredValue1011 = recoveredValue23[0];
                                                      int recoveredValue1012 = (int)(recoveredValue1011);
                                                      int recoveredValue1013 = (recoveredValue1012 * 1280);
                                                      int recoveredValue1014 = (recoveredValue1013 / 960);
                                                      float recoveredValue1015 = recoveredValue23[1];
                                                      int recoveredValue1016 = (int)(recoveredValue1015);
                                                      int recoveredValue1017 = (recoveredValue1016 * 1280);
                                                      int recoveredValue1018 = (recoveredValue1017 / 960);
                                                      boolean recoveredValue1019 = ((java.awt.Graphics2D)(recoveredValue996)).drawImage((java.awt.Image)(recoveredValue928), (int)(recoveredValue1014), (int)(recoveredValue1018), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue994));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue1020 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue1020))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       float recoveredValue1022 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                       int recoveredValue1023 = (int)(recoveredValue1022);
                                       float recoveredValue1024 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                       int recoveredValue1025 = (int)(recoveredValue1024);
                                       java.awt.Image recoveredValue1026 = ((java.awt.image.BufferedImage)(recoveredValue1021)).getScaledInstance((int)(recoveredValue1023), (int)(recoveredValue1025), (int)(4));
                                       java.awt.Image recoveredValue1027 = recoveredValue1026;
                                       tryExitrecoveredValue1028: {
                                 try {
                                          float recoveredValue1029 = recoveredValue23[0];
                                          int recoveredValue1030 = (int)(recoveredValue1029);
                                          int recoveredValue1031 = (recoveredValue1030 * 1280);
                                          int recoveredValue1032 = (recoveredValue1031 / 960);
                                          float recoveredValue1033 = recoveredValue23[1];
                                          int recoveredValue1034 = (int)(recoveredValue1033);
                                          int recoveredValue1035 = (recoveredValue1034 * 1280);
                                          int recoveredValue1036 = (recoveredValue1035 / 960);
                                          boolean recoveredValue1037 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue1027), (int)(recoveredValue1032), (int)(recoveredValue1036), (java.awt.image.ImageObserver)(null));
                                          
                                          break tryExitrecoveredValue1028;
                                       } catch (java.lang.Exception recoveredValue1039) {
                                          ((java.lang.Exception)(recoveredValue1039)).printStackTrace();
                                          int recoveredValue1040 = (recoveredValue3 + 1);
                                          int recoveredValue1041 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                          int[] recoveredValue1042 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                          int recoveredValue1043 = recoveredValue1042[1];
                                          int recoveredValue1044 = (recoveredValue1041 + recoveredValue1043);
                                          if (recoveredValue1040 != recoveredValue1044) {
                                             continue looprecoveredValue44;
                                          } else {
                                             looprecoveredValue1045: while (true) {
                                                java.util.concurrent.ThreadPoolExecutor recoveredValue1046 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                                int recoveredValue1047 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue1046)).getActiveCount();
                                                if (recoveredValue1047 != 1) {
                                                   continue looprecoveredValue1045;
                                                } else {
                                                   com.spire.presentation.packages.sproxq recoveredValue1048 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue1048));
                                                   java.awt.image.BufferedImage recoveredValue1052 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                   java.awt.image.BufferedImage recoveredValue1053 = recoveredValue1052;
                                                   java.awt.Graphics2D recoveredValue1054 = ((java.awt.image.BufferedImage)(recoveredValue1052)).createGraphics();
                                                   java.awt.Graphics2D recoveredValue1055 = recoveredValue1054;
                                                   java.awt.AlphaComposite recoveredValue1056 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                   ((java.awt.Graphics2D)(recoveredValue1055)).setComposite((java.awt.Composite)(recoveredValue1056));
                                                   com.spire.presentation.Shape recoveredValue1057 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                   com.spire.presentation.packages.spruqr recoveredValue1058 = ((com.spire.presentation.Shape)(recoveredValue1057)).spr_u00A7__u253F_();
                                                   boolean recoveredValue1059 = ((java.lang.Object)(recoveredValue1058) instanceof com.spire.presentation.packages.sprjor);
                                                   if ((recoveredValue1059 ? 1 : 0) == 0) {
                                                      float recoveredValue1060 = recoveredValue23[0];
                                                      int recoveredValue1061 = (int)(recoveredValue1060);
                                                      int recoveredValue1062 = (recoveredValue1061 * 1280);
                                                      int recoveredValue1063 = (recoveredValue1062 / 960);
                                                      float recoveredValue1064 = recoveredValue23[1];
                                                      int recoveredValue1065 = (int)(recoveredValue1064);
                                                      int recoveredValue1066 = (recoveredValue1065 * 1280);
                                                      int recoveredValue1067 = (recoveredValue1066 / 960);
                                                      boolean recoveredValue1068 = ((java.awt.Graphics2D)(recoveredValue1055)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue1063), (int)(recoveredValue1067), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1053));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue1069 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue1069))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   } else {
                                                      float recoveredValue1070 = recoveredValue23[0];
                                                      int recoveredValue1071 = (int)(recoveredValue1070);
                                                      int recoveredValue1072 = (recoveredValue1071 * 1280);
                                                      int recoveredValue1073 = (recoveredValue1072 / 960);
                                                      float recoveredValue1074 = recoveredValue23[1];
                                                      int recoveredValue1075 = (int)(recoveredValue1074);
                                                      int recoveredValue1076 = (recoveredValue1075 * 1280);
                                                      int recoveredValue1077 = (recoveredValue1076 / 960);
                                                      boolean recoveredValue1078 = ((java.awt.Graphics2D)(recoveredValue1055)).drawImage((java.awt.Image)(recoveredValue1027), (int)(recoveredValue1073), (int)(recoveredValue1077), (java.awt.image.ImageObserver)(null));
                                                      ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1053));
                                                      com.spire.presentation.packages.sprxqr[] recoveredValue1079 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                      ((java.lang.Object[])(recoveredValue1079))[0] = recoveredValue239;
                                                      continue looprecoveredValue44;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue1080 = (recoveredValue3 + 1);
                                       int recoveredValue1081 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                       int[] recoveredValue1082 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                       int recoveredValue1083 = recoveredValue1082[1];
                                       int recoveredValue1084 = (recoveredValue1081 + recoveredValue1083);
                                       if (recoveredValue1080 != recoveredValue1084) {
                                          continue looprecoveredValue44;
                                       } else {
                                          looprecoveredValue1085: while (true) {
                                             java.util.concurrent.ThreadPoolExecutor recoveredValue1086 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                             int recoveredValue1087 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue1086)).getActiveCount();
                                             if (recoveredValue1087 != 1) {
                                                continue looprecoveredValue1085;
                                             } else {
                                                com.spire.presentation.packages.sproxq recoveredValue1088 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue1088));
                                                java.awt.image.BufferedImage recoveredValue1092 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                                java.awt.image.BufferedImage recoveredValue1093 = recoveredValue1092;
                                                java.awt.Graphics2D recoveredValue1094 = ((java.awt.image.BufferedImage)(recoveredValue1092)).createGraphics();
                                                java.awt.Graphics2D recoveredValue1095 = recoveredValue1094;
                                                java.awt.AlphaComposite recoveredValue1096 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                                ((java.awt.Graphics2D)(recoveredValue1095)).setComposite((java.awt.Composite)(recoveredValue1096));
                                                com.spire.presentation.Shape recoveredValue1097 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                                com.spire.presentation.packages.spruqr recoveredValue1098 = ((com.spire.presentation.Shape)(recoveredValue1097)).spr_u00A7__u253F_();
                                                boolean recoveredValue1099 = ((java.lang.Object)(recoveredValue1098) instanceof com.spire.presentation.packages.sprjor);
                                                if ((recoveredValue1099 ? 1 : 0) == 0) {
                                                   float recoveredValue1100 = recoveredValue23[0];
                                                   int recoveredValue1101 = (int)(recoveredValue1100);
                                                   int recoveredValue1102 = (recoveredValue1101 * 1280);
                                                   int recoveredValue1103 = (recoveredValue1102 / 960);
                                                   float recoveredValue1104 = recoveredValue23[1];
                                                   int recoveredValue1105 = (int)(recoveredValue1104);
                                                   int recoveredValue1106 = (recoveredValue1105 * 1280);
                                                   int recoveredValue1107 = (recoveredValue1106 / 960);
                                                   boolean recoveredValue1108 = ((java.awt.Graphics2D)(recoveredValue1095)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue1103), (int)(recoveredValue1107), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1093));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue1109 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue1109))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                } else {
                                                   float recoveredValue1110 = recoveredValue23[0];
                                                   int recoveredValue1111 = (int)(recoveredValue1110);
                                                   int recoveredValue1112 = (recoveredValue1111 * 1280);
                                                   int recoveredValue1113 = (recoveredValue1112 / 960);
                                                   float recoveredValue1114 = recoveredValue23[1];
                                                   int recoveredValue1115 = (int)(recoveredValue1114);
                                                   int recoveredValue1116 = (recoveredValue1115 * 1280);
                                                   int recoveredValue1117 = (recoveredValue1116 / 960);
                                                   boolean recoveredValue1118 = ((java.awt.Graphics2D)(recoveredValue1095)).drawImage((java.awt.Image)(recoveredValue1027), (int)(recoveredValue1113), (int)(recoveredValue1117), (java.awt.image.ImageObserver)(null));
                                                   ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1093));
                                                   com.spire.presentation.packages.sprxqr[] recoveredValue1119 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                   ((java.lang.Object[])(recoveredValue1119))[0] = recoveredValue239;
                                                   continue looprecoveredValue44;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.Shape recoveredValue1120 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                    com.spire.presentation.packages.spruqr recoveredValue1121 = ((com.spire.presentation.Shape)(recoveredValue1120)).spr_u00A7__u253F_();
                                    com.spire.presentation.packages.sprygr recoveredValue1122 = (com.spire.presentation.packages.sprygr)((java.lang.Object)(recoveredValue1121));
                                    com.spire.presentation.packages.sprygr recoveredValue1123 = recoveredValue1122;
                                    float recoveredValue1124 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u257E__u251B_();
                                    int recoveredValue1125 = (int)(recoveredValue1124);
                                    ((com.spire.presentation.packages.sprygr)(recoveredValue1123)).spr_u25CF__u2540_((int)(recoveredValue1125));
                                    float recoveredValue1126 = ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u2541__u251B_();
                                    int recoveredValue1127 = (int)(recoveredValue1126);
                                    ((com.spire.presentation.packages.sprygr)(recoveredValue1123)).spr_u2544__u2540_((int)(recoveredValue1127));
                                    int[] recoveredValue1128 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                    int recoveredValue1129 = recoveredValue1128[1];
                                    int recoveredValue1130 = (recoveredValue3 - recoveredValue1129);
                                    int recoveredValue1131 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                    int recoveredValue1132 = (recoveredValue1131 - 1);
                                    java.awt.image.BufferedImage recoveredValue1133 = ((com.spire.presentation.packages.sprygr)(recoveredValue1123)).spr_u2444__u2540_((int)(recoveredValue1130), (int)(recoveredValue1132), (java.awt.image.BufferedImage)(recoveredValue764));
                                    java.awt.image.BufferedImage recoveredValue1134 = recoveredValue1133;
                                    float recoveredValue1135 = recoveredValue23[0];
                                    int recoveredValue1136 = (int)(recoveredValue1135);
                                    int recoveredValue1137 = (recoveredValue1136 * 1280);
                                    int recoveredValue1138 = (recoveredValue1137 / 960);
                                    float recoveredValue1139 = recoveredValue23[1];
                                    int recoveredValue1140 = (int)(recoveredValue1139);
                                    int recoveredValue1141 = (recoveredValue1140 * 1280);
                                    int recoveredValue1142 = (recoveredValue1141 / 960);
                                    boolean recoveredValue1143 = ((java.awt.Graphics2D)(recoveredValue39)).drawImage((java.awt.Image)(recoveredValue1134), (int)(recoveredValue1138), (int)(recoveredValue1142), (java.awt.image.ImageObserver)(null));
                                    int recoveredValue1144 = (recoveredValue3 + 1);
                                    int recoveredValue1145 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2122_;
                                    int[] recoveredValue1146 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2026_;
                                    int recoveredValue1147 = recoveredValue1146[1];
                                    int recoveredValue1148 = (recoveredValue1145 + recoveredValue1147);
                                    if (recoveredValue1144 != recoveredValue1148) {
                                       continue looprecoveredValue44;
                                    } else {
                                       looprecoveredValue1149: while (true) {
                                          java.util.concurrent.ThreadPoolExecutor recoveredValue1150 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00B6_;
                                          int recoveredValue1151 = ((java.util.concurrent.ThreadPoolExecutor)(recoveredValue1150)).getActiveCount();
                                          if (recoveredValue1151 != 1) {
                                             continue looprecoveredValue1149;
                                          } else {
                                             com.spire.presentation.packages.sproxq recoveredValue1152 = com.spire.presentation.packages.sproxq.spr_u2020_;
                                             ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u253B__u2541_((com.spire.presentation.packages.sproxq)(recoveredValue1152));
                                             java.awt.image.BufferedImage recoveredValue1156 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.spreyba)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.spreyba)(this)).spr_u00AE_)), (int)(2));
                                             java.awt.image.BufferedImage recoveredValue1157 = recoveredValue1156;
                                             java.awt.Graphics2D recoveredValue1158 = ((java.awt.image.BufferedImage)(recoveredValue1156)).createGraphics();
                                             java.awt.Graphics2D recoveredValue1159 = recoveredValue1158;
                                             java.awt.AlphaComposite recoveredValue1160 = java.awt.AlphaComposite.getInstance((int)(3), (float)(recoveredValue32));
                                             ((java.awt.Graphics2D)(recoveredValue1159)).setComposite((java.awt.Composite)(recoveredValue1160));
                                             com.spire.presentation.Shape recoveredValue1161 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2020_;
                                             com.spire.presentation.packages.spruqr recoveredValue1162 = ((com.spire.presentation.Shape)(recoveredValue1161)).spr_u00A7__u253F_();
                                             boolean recoveredValue1163 = ((java.lang.Object)(recoveredValue1162) instanceof com.spire.presentation.packages.sprjor);
                                             if ((recoveredValue1163 ? 1 : 0) == 0) {
                                                float recoveredValue1164 = recoveredValue23[0];
                                                int recoveredValue1165 = (int)(recoveredValue1164);
                                                int recoveredValue1166 = (recoveredValue1165 * 1280);
                                                int recoveredValue1167 = (recoveredValue1166 / 960);
                                                float recoveredValue1168 = recoveredValue23[1];
                                                int recoveredValue1169 = (int)(recoveredValue1168);
                                                int recoveredValue1170 = (recoveredValue1169 * 1280);
                                                int recoveredValue1171 = (recoveredValue1170 / 960);
                                                boolean recoveredValue1172 = ((java.awt.Graphics2D)(recoveredValue1159)).drawImage((java.awt.Image)(recoveredValue764), (int)(recoveredValue1167), (int)(recoveredValue1171), (java.awt.image.ImageObserver)(null));
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1157));
                                                com.spire.presentation.packages.sprxqr[] recoveredValue1173 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                ((java.lang.Object[])(recoveredValue1173))[0] = recoveredValue239;
                                                continue looprecoveredValue44;
                                             } else {
                                                float recoveredValue1174 = recoveredValue23[0];
                                                int recoveredValue1175 = (int)(recoveredValue1174);
                                                int recoveredValue1176 = (recoveredValue1175 * 1280);
                                                int recoveredValue1177 = (recoveredValue1176 / 960);
                                                float recoveredValue1178 = recoveredValue23[1];
                                                int recoveredValue1179 = (int)(recoveredValue1178);
                                                int recoveredValue1180 = (recoveredValue1179 * 1280);
                                                int recoveredValue1181 = (recoveredValue1180 / 960);
                                                boolean recoveredValue1182 = ((java.awt.Graphics2D)(recoveredValue1159)).drawImage((java.awt.Image)((java.awt.Image)(recoveredValue765)), (int)(recoveredValue1177), (int)(recoveredValue1181), (java.awt.image.ImageObserver)(null));
                                                ((com.spire.presentation.packages.sprxqr)(recoveredValue239)).spr_u233B__u2540_((java.awt.image.BufferedImage)(recoveredValue1157));
                                                com.spire.presentation.packages.sprxqr[] recoveredValue1183 = ((com.spire.presentation.packages.spreyba)(this)).spr_u2019_;
                                                ((java.lang.Object[])(recoveredValue1183))[0] = recoveredValue239;
                                                continue looprecoveredValue44;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue1184) {
         java.util.concurrent.CountDownLatch recoveredValue1185 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00A9_;
         ((java.util.concurrent.CountDownLatch)(recoveredValue1185)).countDown();
         throw recoveredValue1184;
      }
      }
      java.util.concurrent.CountDownLatch recoveredValue1187 = ((com.spire.presentation.packages.spreyba)(this)).spr_u00A9_;
      ((java.util.concurrent.CountDownLatch)(recoveredValue1187)).countDown();
      return;
   }

   public spreyba(
      sprnwba sprnwba,
      int i,
      int j,
      Shape shape,
      int[] aint,
      int k,
      int l,
      int i1,
      sprjjr sprjjr,
      sprmrz sprmrz,
      ThreadPoolExecutor threadpoolexecutor,
      AtomicInteger[] aatomicinteger,
      int j1,
      CountDownLatch countdownlatch
   ) {
      this.spr_u2018_ = sprnwba;
      this.spr_u2022_ = i;
      this.spr_u203C_ = j;
      this.spr_u2020_ = shape;
      this.spr_u2026_ = aint;
      this.spr_u2122_ = k;
      this.spr_u201C_ = l;
      this.spr_u00AE_ = i1;
      this.spr_u2021_ = sprjjr;
      this.spr_u2031_ = sprmrz;
      this.spr_u00B6_ = threadpoolexecutor;
      this.spr_u201D_ = aatomicinteger;
      this.spr_u2046_ = j1;
      this.spr_u00A9_ = countdownlatch;
      sprxqr[] asprxqr = new sprxqr[1];
      boolean flag = true;
      asprxqr[0] = null;
      this.spr_u2019_ = asprxqr;
   }
}
