package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class sprhzfa extends CharsetDecoder implements sprqua {
   public static final boolean spr_u2031_ = !sprjdga.class.desiredAssertionStatus();

   private char spr_u201D_;

   @Override
   public java.nio.charset.CoderResult decodeLoop(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      boolean recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).hasArray();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.nio.charset.CoderResult recoveredValue1 = this.spr_u00B6__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
         return (java.nio.charset.CoderResult)(recoveredValue1);
      } else {
         boolean recoveredValue2 = ((java.nio.CharBuffer)(arg1)).hasArray();
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.nio.charset.CoderResult recoveredValue3 = this.spr_u00B6__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue3);
         } else {
            java.nio.charset.CoderResult recoveredValue4 = this.spr_u244A__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue4);
         }
      }
   }

   @Override
   public void implReplaceWith(String s) {
      this.spr_u201D_ = s.charAt(0);
   }

   @Override
   public int spr_u2541__u2018_/* $VF was: spr╁‘ */(byte[] abyte, int i, int j, char[] achar) {
      int k = 0;
      j = Math.min(j, achar.length);

      while (k < j) {
         byte b0;
         byte b1 = b0 = abyte[i];
         i++;
         if (b1 >= 0) {
            int l = k;
            char c0 = (char)b0;
            k++;
            achar[l] = c0;
         } else {
            achar[k++] = this.spr_u201D_;
         }
      }

      return k;
   }

   public sprhzfa(java.nio.charset.Charset arg0, com.spire.presentation.packages.sprjhga arg1) {
      this((java.nio.charset.Charset)(arg0));
   }

   private sprhzfa(java.nio.charset.Charset arg0) {
      super((java.nio.charset.Charset)(arg0), (float)(1.0F), (float)(1.0F));
      this.spr_u201D_ = (char)65533;
   }

   private java.nio.charset.CoderResult spr_u00B6__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      int recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).position();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      java.nio.ByteBuffer recoveredValue3 = (java.nio.ByteBuffer)(arg0);
      looprecoveredValue4: while (true) {
         int recoveredValue21;
         java.nio.charset.CoderResult recoveredValue22;
         int recoveredValue23;
         int recoveredValue24;
         tryExitrecoveredValue5: {
   tryExitrecoveredValue6: {
   tryExitrecoveredValue7: {
   tryExitrecoveredValue8: {
   try {
            boolean recoveredValue9 = ((java.nio.ByteBuffer)(recoveredValue3)).hasRemaining();
            if ((recoveredValue9 ? 1 : 0) == 0) {
               
               break tryExitrecoveredValue8;
            } else {
               byte recoveredValue11 = ((java.nio.ByteBuffer)(arg0)).get();
               byte recoveredValue12 = recoveredValue11;
               if (recoveredValue11 < 0) {
                  recoveredValue24 = (int)(recoveredValue12);
                  break tryExitrecoveredValue7;
               } else {
                  boolean recoveredValue14 = ((java.nio.CharBuffer)(arg1)).hasRemaining();
                  if (!((recoveredValue14 ? 1 : 0) != 0)) {
                     java.nio.charset.CoderResult recoveredValue15 = java.nio.charset.CoderResult.OVERFLOW;
                     java.nio.charset.CoderResult recoveredValue16 = recoveredValue15;
                     recoveredValue21 = (int)(recoveredValue12);
   recoveredValue22 = (java.nio.charset.CoderResult)(recoveredValue16);
                     break tryExitrecoveredValue5;
                  }
                  recoveredValue23 = (int)(recoveredValue12);
                  break tryExitrecoveredValue6;
               }
            }
         } catch (java.lang.Throwable recoveredValue19) {
            java.nio.Buffer recoveredValue20 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue19;
         }
         }
         java.nio.charset.CoderResult recoveredValue31;
         tryExitrecoveredValue25: {
   try {
            java.nio.charset.CoderResult recoveredValue26 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue27 = recoveredValue26;
            recoveredValue31 = (java.nio.charset.CoderResult)(recoveredValue27);
            break tryExitrecoveredValue25;
         } catch (java.lang.Throwable recoveredValue29) {
            java.nio.Buffer recoveredValue30 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue29;
         }
         }
         java.nio.Buffer recoveredValue32 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue31);
   
         }
         java.nio.charset.CoderResult recoveredValue39;
         tryExitrecoveredValue33: {
   try {
            java.nio.charset.CoderResult recoveredValue34 = java.nio.charset.CoderResult.malformedForLength((int)(1));
            java.nio.charset.CoderResult recoveredValue35 = recoveredValue34;
            recoveredValue39 = (java.nio.charset.CoderResult)(recoveredValue35);
            break tryExitrecoveredValue33;
         } catch (java.lang.Throwable recoveredValue37) {
            java.nio.Buffer recoveredValue38 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue37;
         }
         }
         java.nio.Buffer recoveredValue40 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue39);
   
         }
         int recoveredValue41 = (int)(recoveredValue2);
         int recoveredValue50;
         tryExitrecoveredValue42: {
   try {
            int recoveredValue43 = recoveredValue2 + (1);
            recoveredValue41 = (int)(recoveredValue43);
            char recoveredValue44 = (char)(recoveredValue23);
            java.nio.CharBuffer recoveredValue45 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue44));
            recoveredValue50 = (int)(recoveredValue43);
            break tryExitrecoveredValue42;
         } catch (java.lang.Throwable recoveredValue47) {
            int recoveredValue48 = recoveredValue41;
            java.nio.Buffer recoveredValue49 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue48));
            throw recoveredValue47;
         }
         }
         int recoveredValue51 = (int)(recoveredValue50);
         java.nio.ByteBuffer recoveredValue52 = (java.nio.ByteBuffer)(arg0);
         recoveredValue2 = recoveredValue51;
         recoveredValue3 = recoveredValue52;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue53 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue22);
      }
   }

   private java.nio.charset.CoderResult spr_u244A__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      byte[] recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).array();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
      int recoveredValue3 = ((java.nio.ByteBuffer)(arg0)).position();
      int recoveredValue4 = (recoveredValue2 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
      int recoveredValue7 = ((java.nio.ByteBuffer)(arg0)).limit();
      int recoveredValue8 = (recoveredValue6 + recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = com.spire.presentation.packages.sprhzfa.spr_u2031_;
      if ((recoveredValue10 ? 1 : 0) != 0) {
         int recoveredValue14;
         joinrecoveredValue11: {
   if (recoveredValue5 > recoveredValue9) {
            recoveredValue14 = (int)(recoveredValue9);
            break joinrecoveredValue11;
         } else {
            recoveredValue14 = (int)(recoveredValue5);
            break joinrecoveredValue11;
         }
         }
         int recoveredValue15 = recoveredValue14;
         char[] recoveredValue16 = ((java.nio.CharBuffer)(arg1)).array();
         char[] recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue19 = ((java.nio.CharBuffer)(arg1)).position();
         int recoveredValue20 = (recoveredValue18 + recoveredValue19);
         int recoveredValue21 = recoveredValue20;
         int recoveredValue22 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue23 = ((java.nio.CharBuffer)(arg1)).limit();
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         int recoveredValue25 = recoveredValue24;
         boolean recoveredValue26 = com.spire.presentation.packages.sprhzfa.spr_u2031_;
         if ((recoveredValue26 ? 1 : 0) != 0) {
            int recoveredValue30;
            joinrecoveredValue27: {
      if (recoveredValue21 > recoveredValue25) {
               recoveredValue30 = (int)(recoveredValue25);
               break joinrecoveredValue27;
            } else {
               recoveredValue30 = (int)(recoveredValue21);
               break joinrecoveredValue27;
            }
            }
            int recoveredValue31 = recoveredValue30;
            int recoveredValue32 = (int)(recoveredValue15);
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(recoveredValue15);
            looprecoveredValue35: while (true) {
               int recoveredValue55;
               java.nio.charset.CoderResult recoveredValue56;
               int recoveredValue57;
               int recoveredValue58;
               tryExitrecoveredValue36: {
         tryExitrecoveredValue37: {
         tryExitrecoveredValue38: {
         tryExitrecoveredValue39: {
         try {
                  if (recoveredValue34 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue39;
                  } else {
                     byte recoveredValue41 = recoveredValue1[recoveredValue32];
                     byte recoveredValue42 = recoveredValue41;
                     if (recoveredValue41 < 0) {
                        recoveredValue58 = (int)(recoveredValue42);
                        break tryExitrecoveredValue38;
                     } else {
                        if (!(recoveredValue33 < recoveredValue25)) {
                           java.nio.charset.CoderResult recoveredValue44 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue45 = recoveredValue44;
                           recoveredValue55 = (int)(recoveredValue42);
         recoveredValue56 = (java.nio.charset.CoderResult)(recoveredValue45);
                           break tryExitrecoveredValue36;
                        }
                        recoveredValue57 = (int)(recoveredValue42);
                        break tryExitrecoveredValue37;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue48) {
                  int recoveredValue49 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue50 = (recoveredValue32 - recoveredValue49);
                  java.nio.Buffer recoveredValue51 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue50));
                  int recoveredValue52 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue53 = (recoveredValue33 - recoveredValue52);
                  java.nio.Buffer recoveredValue54 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue53));
                  throw recoveredValue48;
               }
               }
               java.nio.charset.CoderResult recoveredValue70;
               tryExitrecoveredValue59: {
         try {
                  java.nio.charset.CoderResult recoveredValue60 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue61 = recoveredValue60;
                  recoveredValue70 = (java.nio.charset.CoderResult)(recoveredValue61);
                  break tryExitrecoveredValue59;
               } catch (java.lang.Throwable recoveredValue63) {
                  int recoveredValue64 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue65 = (recoveredValue32 - recoveredValue64);
                  java.nio.Buffer recoveredValue66 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue65));
                  int recoveredValue67 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue68 = (recoveredValue33 - recoveredValue67);
                  java.nio.Buffer recoveredValue69 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue68));
                  throw recoveredValue63;
               }
               }
               int recoveredValue71 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue72 = (recoveredValue32 - recoveredValue71);
               java.nio.Buffer recoveredValue73 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue72));
               int recoveredValue74 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue75 = (recoveredValue33 - recoveredValue74);
               java.nio.Buffer recoveredValue76 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue75));
               return (java.nio.charset.CoderResult)(recoveredValue70);
         
               }
               java.nio.charset.CoderResult recoveredValue88;
               tryExitrecoveredValue77: {
         try {
                  java.nio.charset.CoderResult recoveredValue78 = java.nio.charset.CoderResult.malformedForLength((int)(1));
                  java.nio.charset.CoderResult recoveredValue79 = recoveredValue78;
                  recoveredValue88 = (java.nio.charset.CoderResult)(recoveredValue79);
                  break tryExitrecoveredValue77;
               } catch (java.lang.Throwable recoveredValue81) {
                  int recoveredValue82 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue83 = (recoveredValue32 - recoveredValue82);
                  java.nio.Buffer recoveredValue84 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue83));
                  int recoveredValue85 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue86 = (recoveredValue33 - recoveredValue85);
                  java.nio.Buffer recoveredValue87 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue86));
                  throw recoveredValue81;
               }
               }
               int recoveredValue89 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue90 = (recoveredValue32 - recoveredValue89);
               java.nio.Buffer recoveredValue91 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue90));
               int recoveredValue92 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue93 = (recoveredValue33 - recoveredValue92);
               java.nio.Buffer recoveredValue94 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue93));
               return (java.nio.charset.CoderResult)(recoveredValue88);
         
               }
               int recoveredValue95 = (int)(recoveredValue32);
               int recoveredValue96 = (int)(recoveredValue33);
               int recoveredValue111;
               int recoveredValue112;
               int recoveredValue113;
               tryExitrecoveredValue97: {
         try {
                  char recoveredValue98 = (char)(recoveredValue57);
                  int recoveredValue99 = recoveredValue33 + (1);
                  recoveredValue96 = (int)(recoveredValue99);
                  int recoveredValue100 = recoveredValue32 + (1);
                  recoveredValue95 = (int)(recoveredValue100);
                  recoveredValue17[recoveredValue33] = recoveredValue98;
                  recoveredValue111 = (int)(recoveredValue100);
         recoveredValue112 = (int)(recoveredValue99);
         recoveredValue113 = (int)(recoveredValue100);
                  break tryExitrecoveredValue97;
               } catch (java.lang.Throwable recoveredValue102) {
                  int recoveredValue103 = recoveredValue95;
                  int recoveredValue104 = recoveredValue96;
                  int recoveredValue105 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue106 = (recoveredValue103 - recoveredValue105);
                  java.nio.Buffer recoveredValue107 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue106));
                  int recoveredValue108 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue109 = (recoveredValue104 - recoveredValue108);
                  java.nio.Buffer recoveredValue110 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue109));
                  throw recoveredValue102;
               }
               }
               int recoveredValue114 = (int)(recoveredValue111);
               int recoveredValue115 = (int)(recoveredValue112);
               int recoveredValue116 = (int)(recoveredValue113);
               recoveredValue32 = recoveredValue114;
               recoveredValue33 = recoveredValue115;
               recoveredValue34 = recoveredValue116;
               continue looprecoveredValue35;
         
               }
               int recoveredValue117 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue118 = (recoveredValue32 - recoveredValue117);
               java.nio.Buffer recoveredValue119 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue118));
               int recoveredValue120 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue121 = (recoveredValue33 - recoveredValue120);
               java.nio.Buffer recoveredValue122 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue121));
               return (java.nio.charset.CoderResult)(recoveredValue56);
            }
         } else {
            if (!(recoveredValue21 <= recoveredValue25)) {
               java.lang.AssertionError recoveredValue124 = new java.lang.AssertionError();
               throw recoveredValue124;
            }
            int recoveredValue128;
            joinrecoveredValue125: {
      if (recoveredValue21 > recoveredValue25) {
               recoveredValue128 = (int)(recoveredValue25);
               break joinrecoveredValue125;
            } else {
               recoveredValue128 = (int)(recoveredValue21);
               break joinrecoveredValue125;
            }
            }
            int recoveredValue129 = recoveredValue128;
            int recoveredValue130 = (int)(recoveredValue15);
            int recoveredValue131 = (int)(recoveredValue129);
            int recoveredValue132 = (int)(recoveredValue15);
            looprecoveredValue133: while (true) {
               int recoveredValue153;
               java.nio.charset.CoderResult recoveredValue154;
               int recoveredValue155;
               int recoveredValue156;
               tryExitrecoveredValue134: {
         tryExitrecoveredValue135: {
         tryExitrecoveredValue136: {
         tryExitrecoveredValue137: {
         try {
                  if (recoveredValue132 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue137;
                  } else {
                     byte recoveredValue139 = recoveredValue1[recoveredValue130];
                     byte recoveredValue140 = recoveredValue139;
                     if (recoveredValue139 < 0) {
                        recoveredValue156 = (int)(recoveredValue140);
                        break tryExitrecoveredValue136;
                     } else {
                        if (!(recoveredValue131 < recoveredValue25)) {
                           java.nio.charset.CoderResult recoveredValue142 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue143 = recoveredValue142;
                           recoveredValue153 = (int)(recoveredValue140);
         recoveredValue154 = (java.nio.charset.CoderResult)(recoveredValue143);
                           break tryExitrecoveredValue134;
                        }
                        recoveredValue155 = (int)(recoveredValue140);
                        break tryExitrecoveredValue135;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue146) {
                  int recoveredValue147 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue148 = (recoveredValue130 - recoveredValue147);
                  java.nio.Buffer recoveredValue149 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue148));
                  int recoveredValue150 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue151 = (recoveredValue131 - recoveredValue150);
                  java.nio.Buffer recoveredValue152 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue151));
                  throw recoveredValue146;
               }
               }
               java.nio.charset.CoderResult recoveredValue168;
               tryExitrecoveredValue157: {
         try {
                  java.nio.charset.CoderResult recoveredValue158 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue159 = recoveredValue158;
                  recoveredValue168 = (java.nio.charset.CoderResult)(recoveredValue159);
                  break tryExitrecoveredValue157;
               } catch (java.lang.Throwable recoveredValue161) {
                  int recoveredValue162 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue163 = (recoveredValue130 - recoveredValue162);
                  java.nio.Buffer recoveredValue164 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue163));
                  int recoveredValue165 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue166 = (recoveredValue131 - recoveredValue165);
                  java.nio.Buffer recoveredValue167 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue166));
                  throw recoveredValue161;
               }
               }
               int recoveredValue169 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue170 = (recoveredValue130 - recoveredValue169);
               java.nio.Buffer recoveredValue171 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue170));
               int recoveredValue172 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue173 = (recoveredValue131 - recoveredValue172);
               java.nio.Buffer recoveredValue174 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue173));
               return (java.nio.charset.CoderResult)(recoveredValue168);
         
               }
               java.nio.charset.CoderResult recoveredValue186;
               tryExitrecoveredValue175: {
         try {
                  java.nio.charset.CoderResult recoveredValue176 = java.nio.charset.CoderResult.malformedForLength((int)(1));
                  java.nio.charset.CoderResult recoveredValue177 = recoveredValue176;
                  recoveredValue186 = (java.nio.charset.CoderResult)(recoveredValue177);
                  break tryExitrecoveredValue175;
               } catch (java.lang.Throwable recoveredValue179) {
                  int recoveredValue180 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue181 = (recoveredValue130 - recoveredValue180);
                  java.nio.Buffer recoveredValue182 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue181));
                  int recoveredValue183 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue184 = (recoveredValue131 - recoveredValue183);
                  java.nio.Buffer recoveredValue185 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue184));
                  throw recoveredValue179;
               }
               }
               int recoveredValue187 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue188 = (recoveredValue130 - recoveredValue187);
               java.nio.Buffer recoveredValue189 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue188));
               int recoveredValue190 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue191 = (recoveredValue131 - recoveredValue190);
               java.nio.Buffer recoveredValue192 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue191));
               return (java.nio.charset.CoderResult)(recoveredValue186);
         
               }
               int recoveredValue193 = (int)(recoveredValue130);
               int recoveredValue194 = (int)(recoveredValue131);
               int recoveredValue209;
               int recoveredValue210;
               int recoveredValue211;
               tryExitrecoveredValue195: {
         try {
                  char recoveredValue196 = (char)(recoveredValue155);
                  int recoveredValue197 = recoveredValue131 + (1);
                  recoveredValue194 = (int)(recoveredValue197);
                  int recoveredValue198 = recoveredValue130 + (1);
                  recoveredValue193 = (int)(recoveredValue198);
                  recoveredValue17[recoveredValue131] = recoveredValue196;
                  recoveredValue209 = (int)(recoveredValue198);
         recoveredValue210 = (int)(recoveredValue197);
         recoveredValue211 = (int)(recoveredValue198);
                  break tryExitrecoveredValue195;
               } catch (java.lang.Throwable recoveredValue200) {
                  int recoveredValue201 = recoveredValue193;
                  int recoveredValue202 = recoveredValue194;
                  int recoveredValue203 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue204 = (recoveredValue201 - recoveredValue203);
                  java.nio.Buffer recoveredValue205 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue204));
                  int recoveredValue206 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue207 = (recoveredValue202 - recoveredValue206);
                  java.nio.Buffer recoveredValue208 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue207));
                  throw recoveredValue200;
               }
               }
               int recoveredValue212 = (int)(recoveredValue209);
               int recoveredValue213 = (int)(recoveredValue210);
               int recoveredValue214 = (int)(recoveredValue211);
               recoveredValue130 = recoveredValue212;
               recoveredValue131 = recoveredValue213;
               recoveredValue132 = recoveredValue214;
               continue looprecoveredValue133;
         
               }
               int recoveredValue215 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue216 = (recoveredValue130 - recoveredValue215);
               java.nio.Buffer recoveredValue217 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue216));
               int recoveredValue218 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue219 = (recoveredValue131 - recoveredValue218);
               java.nio.Buffer recoveredValue220 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue219));
               return (java.nio.charset.CoderResult)(recoveredValue154);
            }
         }
      } else {
         if (!(recoveredValue5 <= recoveredValue9)) {
            java.lang.AssertionError recoveredValue222 = new java.lang.AssertionError();
            throw recoveredValue222;
         }
         int recoveredValue226;
         joinrecoveredValue223: {
   if (recoveredValue5 > recoveredValue9) {
            recoveredValue226 = (int)(recoveredValue9);
            break joinrecoveredValue223;
         } else {
            recoveredValue226 = (int)(recoveredValue5);
            break joinrecoveredValue223;
         }
         }
         int recoveredValue227 = recoveredValue226;
         char[] recoveredValue228 = ((java.nio.CharBuffer)(arg1)).array();
         char[] recoveredValue229 = recoveredValue228;
         int recoveredValue230 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue231 = ((java.nio.CharBuffer)(arg1)).position();
         int recoveredValue232 = (recoveredValue230 + recoveredValue231);
         int recoveredValue233 = recoveredValue232;
         int recoveredValue234 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue235 = ((java.nio.CharBuffer)(arg1)).limit();
         int recoveredValue236 = (recoveredValue234 + recoveredValue235);
         int recoveredValue237 = recoveredValue236;
         boolean recoveredValue238 = com.spire.presentation.packages.sprhzfa.spr_u2031_;
         if ((recoveredValue238 ? 1 : 0) != 0) {
            int recoveredValue242;
            joinrecoveredValue239: {
      if (recoveredValue233 > recoveredValue237) {
               recoveredValue242 = (int)(recoveredValue237);
               break joinrecoveredValue239;
            } else {
               recoveredValue242 = (int)(recoveredValue233);
               break joinrecoveredValue239;
            }
            }
            int recoveredValue243 = recoveredValue242;
            int recoveredValue244 = (int)(recoveredValue227);
            int recoveredValue245 = (int)(recoveredValue243);
            int recoveredValue246 = (int)(recoveredValue227);
            looprecoveredValue247: while (true) {
               int recoveredValue267;
               java.nio.charset.CoderResult recoveredValue268;
               int recoveredValue269;
               int recoveredValue270;
               tryExitrecoveredValue248: {
         tryExitrecoveredValue249: {
         tryExitrecoveredValue250: {
         tryExitrecoveredValue251: {
         try {
                  if (recoveredValue246 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue251;
                  } else {
                     byte recoveredValue253 = recoveredValue1[recoveredValue244];
                     byte recoveredValue254 = recoveredValue253;
                     if (recoveredValue253 < 0) {
                        recoveredValue270 = (int)(recoveredValue254);
                        break tryExitrecoveredValue250;
                     } else {
                        if (!(recoveredValue245 < recoveredValue237)) {
                           java.nio.charset.CoderResult recoveredValue256 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue257 = recoveredValue256;
                           recoveredValue267 = (int)(recoveredValue254);
         recoveredValue268 = (java.nio.charset.CoderResult)(recoveredValue257);
                           break tryExitrecoveredValue248;
                        }
                        recoveredValue269 = (int)(recoveredValue254);
                        break tryExitrecoveredValue249;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue260) {
                  int recoveredValue261 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue262 = (recoveredValue244 - recoveredValue261);
                  java.nio.Buffer recoveredValue263 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue262));
                  int recoveredValue264 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue265 = (recoveredValue245 - recoveredValue264);
                  java.nio.Buffer recoveredValue266 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue265));
                  throw recoveredValue260;
               }
               }
               java.nio.charset.CoderResult recoveredValue282;
               tryExitrecoveredValue271: {
         try {
                  java.nio.charset.CoderResult recoveredValue272 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue273 = recoveredValue272;
                  recoveredValue282 = (java.nio.charset.CoderResult)(recoveredValue273);
                  break tryExitrecoveredValue271;
               } catch (java.lang.Throwable recoveredValue275) {
                  int recoveredValue276 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue277 = (recoveredValue244 - recoveredValue276);
                  java.nio.Buffer recoveredValue278 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue277));
                  int recoveredValue279 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue280 = (recoveredValue245 - recoveredValue279);
                  java.nio.Buffer recoveredValue281 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue280));
                  throw recoveredValue275;
               }
               }
               int recoveredValue283 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue284 = (recoveredValue244 - recoveredValue283);
               java.nio.Buffer recoveredValue285 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue284));
               int recoveredValue286 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue287 = (recoveredValue245 - recoveredValue286);
               java.nio.Buffer recoveredValue288 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue287));
               return (java.nio.charset.CoderResult)(recoveredValue282);
         
               }
               java.nio.charset.CoderResult recoveredValue300;
               tryExitrecoveredValue289: {
         try {
                  java.nio.charset.CoderResult recoveredValue290 = java.nio.charset.CoderResult.malformedForLength((int)(1));
                  java.nio.charset.CoderResult recoveredValue291 = recoveredValue290;
                  recoveredValue300 = (java.nio.charset.CoderResult)(recoveredValue291);
                  break tryExitrecoveredValue289;
               } catch (java.lang.Throwable recoveredValue293) {
                  int recoveredValue294 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue295 = (recoveredValue244 - recoveredValue294);
                  java.nio.Buffer recoveredValue296 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue295));
                  int recoveredValue297 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue298 = (recoveredValue245 - recoveredValue297);
                  java.nio.Buffer recoveredValue299 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue298));
                  throw recoveredValue293;
               }
               }
               int recoveredValue301 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue302 = (recoveredValue244 - recoveredValue301);
               java.nio.Buffer recoveredValue303 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue302));
               int recoveredValue304 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue305 = (recoveredValue245 - recoveredValue304);
               java.nio.Buffer recoveredValue306 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue305));
               return (java.nio.charset.CoderResult)(recoveredValue300);
         
               }
               int recoveredValue307 = (int)(recoveredValue244);
               int recoveredValue308 = (int)(recoveredValue245);
               int recoveredValue323;
               int recoveredValue324;
               int recoveredValue325;
               tryExitrecoveredValue309: {
         try {
                  char recoveredValue310 = (char)(recoveredValue269);
                  int recoveredValue311 = recoveredValue245 + (1);
                  recoveredValue308 = (int)(recoveredValue311);
                  int recoveredValue312 = recoveredValue244 + (1);
                  recoveredValue307 = (int)(recoveredValue312);
                  recoveredValue229[recoveredValue245] = recoveredValue310;
                  recoveredValue323 = (int)(recoveredValue312);
         recoveredValue324 = (int)(recoveredValue311);
         recoveredValue325 = (int)(recoveredValue312);
                  break tryExitrecoveredValue309;
               } catch (java.lang.Throwable recoveredValue314) {
                  int recoveredValue315 = recoveredValue307;
                  int recoveredValue316 = recoveredValue308;
                  int recoveredValue317 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue318 = (recoveredValue315 - recoveredValue317);
                  java.nio.Buffer recoveredValue319 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue318));
                  int recoveredValue320 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue321 = (recoveredValue316 - recoveredValue320);
                  java.nio.Buffer recoveredValue322 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue321));
                  throw recoveredValue314;
               }
               }
               int recoveredValue326 = (int)(recoveredValue323);
               int recoveredValue327 = (int)(recoveredValue324);
               int recoveredValue328 = (int)(recoveredValue325);
               recoveredValue244 = recoveredValue326;
               recoveredValue245 = recoveredValue327;
               recoveredValue246 = recoveredValue328;
               continue looprecoveredValue247;
         
               }
               int recoveredValue329 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue330 = (recoveredValue244 - recoveredValue329);
               java.nio.Buffer recoveredValue331 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue330));
               int recoveredValue332 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue333 = (recoveredValue245 - recoveredValue332);
               java.nio.Buffer recoveredValue334 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue333));
               return (java.nio.charset.CoderResult)(recoveredValue268);
            }
         } else {
            if (!(recoveredValue233 <= recoveredValue237)) {
               java.lang.AssertionError recoveredValue336 = new java.lang.AssertionError();
               throw recoveredValue336;
            }
            int recoveredValue340;
            joinrecoveredValue337: {
      if (recoveredValue233 > recoveredValue237) {
               recoveredValue340 = (int)(recoveredValue237);
               break joinrecoveredValue337;
            } else {
               recoveredValue340 = (int)(recoveredValue233);
               break joinrecoveredValue337;
            }
            }
            int recoveredValue341 = recoveredValue340;
            int recoveredValue342 = (int)(recoveredValue227);
            int recoveredValue343 = (int)(recoveredValue341);
            int recoveredValue344 = (int)(recoveredValue227);
            looprecoveredValue345: while (true) {
               int recoveredValue365;
               java.nio.charset.CoderResult recoveredValue366;
               int recoveredValue367;
               int recoveredValue368;
               tryExitrecoveredValue346: {
         tryExitrecoveredValue347: {
         tryExitrecoveredValue348: {
         tryExitrecoveredValue349: {
         try {
                  if (recoveredValue344 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue349;
                  } else {
                     byte recoveredValue351 = recoveredValue1[recoveredValue342];
                     byte recoveredValue352 = recoveredValue351;
                     if (recoveredValue351 < 0) {
                        recoveredValue368 = (int)(recoveredValue352);
                        break tryExitrecoveredValue348;
                     } else {
                        if (!(recoveredValue343 < recoveredValue237)) {
                           java.nio.charset.CoderResult recoveredValue354 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue355 = recoveredValue354;
                           recoveredValue365 = (int)(recoveredValue352);
         recoveredValue366 = (java.nio.charset.CoderResult)(recoveredValue355);
                           break tryExitrecoveredValue346;
                        }
                        recoveredValue367 = (int)(recoveredValue352);
                        break tryExitrecoveredValue347;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue358) {
                  int recoveredValue359 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue360 = (recoveredValue342 - recoveredValue359);
                  java.nio.Buffer recoveredValue361 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue360));
                  int recoveredValue362 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue363 = (recoveredValue343 - recoveredValue362);
                  java.nio.Buffer recoveredValue364 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue363));
                  throw recoveredValue358;
               }
               }
               java.nio.charset.CoderResult recoveredValue380;
               tryExitrecoveredValue369: {
         try {
                  java.nio.charset.CoderResult recoveredValue370 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue371 = recoveredValue370;
                  recoveredValue380 = (java.nio.charset.CoderResult)(recoveredValue371);
                  break tryExitrecoveredValue369;
               } catch (java.lang.Throwable recoveredValue373) {
                  int recoveredValue374 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue375 = (recoveredValue342 - recoveredValue374);
                  java.nio.Buffer recoveredValue376 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue375));
                  int recoveredValue377 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue378 = (recoveredValue343 - recoveredValue377);
                  java.nio.Buffer recoveredValue379 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue378));
                  throw recoveredValue373;
               }
               }
               int recoveredValue381 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue382 = (recoveredValue342 - recoveredValue381);
               java.nio.Buffer recoveredValue383 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue382));
               int recoveredValue384 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue385 = (recoveredValue343 - recoveredValue384);
               java.nio.Buffer recoveredValue386 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue385));
               return (java.nio.charset.CoderResult)(recoveredValue380);
         
               }
               java.nio.charset.CoderResult recoveredValue398;
               tryExitrecoveredValue387: {
         try {
                  java.nio.charset.CoderResult recoveredValue388 = java.nio.charset.CoderResult.malformedForLength((int)(1));
                  java.nio.charset.CoderResult recoveredValue389 = recoveredValue388;
                  recoveredValue398 = (java.nio.charset.CoderResult)(recoveredValue389);
                  break tryExitrecoveredValue387;
               } catch (java.lang.Throwable recoveredValue391) {
                  int recoveredValue392 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue393 = (recoveredValue342 - recoveredValue392);
                  java.nio.Buffer recoveredValue394 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue393));
                  int recoveredValue395 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue396 = (recoveredValue343 - recoveredValue395);
                  java.nio.Buffer recoveredValue397 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue396));
                  throw recoveredValue391;
               }
               }
               int recoveredValue399 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue400 = (recoveredValue342 - recoveredValue399);
               java.nio.Buffer recoveredValue401 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue400));
               int recoveredValue402 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue403 = (recoveredValue343 - recoveredValue402);
               java.nio.Buffer recoveredValue404 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue403));
               return (java.nio.charset.CoderResult)(recoveredValue398);
         
               }
               int recoveredValue405 = (int)(recoveredValue342);
               int recoveredValue406 = (int)(recoveredValue343);
               int recoveredValue421;
               int recoveredValue422;
               int recoveredValue423;
               tryExitrecoveredValue407: {
         try {
                  char recoveredValue408 = (char)(recoveredValue367);
                  int recoveredValue409 = recoveredValue343 + (1);
                  recoveredValue406 = (int)(recoveredValue409);
                  int recoveredValue410 = recoveredValue342 + (1);
                  recoveredValue405 = (int)(recoveredValue410);
                  recoveredValue229[recoveredValue343] = recoveredValue408;
                  recoveredValue421 = (int)(recoveredValue410);
         recoveredValue422 = (int)(recoveredValue409);
         recoveredValue423 = (int)(recoveredValue410);
                  break tryExitrecoveredValue407;
               } catch (java.lang.Throwable recoveredValue412) {
                  int recoveredValue413 = recoveredValue405;
                  int recoveredValue414 = recoveredValue406;
                  int recoveredValue415 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue416 = (recoveredValue413 - recoveredValue415);
                  java.nio.Buffer recoveredValue417 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue416));
                  int recoveredValue418 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue419 = (recoveredValue414 - recoveredValue418);
                  java.nio.Buffer recoveredValue420 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue419));
                  throw recoveredValue412;
               }
               }
               int recoveredValue424 = (int)(recoveredValue421);
               int recoveredValue425 = (int)(recoveredValue422);
               int recoveredValue426 = (int)(recoveredValue423);
               recoveredValue342 = recoveredValue424;
               recoveredValue343 = recoveredValue425;
               recoveredValue344 = recoveredValue426;
               continue looprecoveredValue345;
         
               }
               int recoveredValue427 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue428 = (recoveredValue342 - recoveredValue427);
               java.nio.Buffer recoveredValue429 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue428));
               int recoveredValue430 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue431 = (recoveredValue343 - recoveredValue430);
               java.nio.Buffer recoveredValue432 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue431));
               return (java.nio.charset.CoderResult)(recoveredValue366);
            }
         }
      }
   }
}
