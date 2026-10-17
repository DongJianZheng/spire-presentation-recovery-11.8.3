/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spravaa;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprhtc;
import com.spire.presentation.packages.spropo;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprvfja;
import java.awt.Rectangle;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprdnaa {
    private char spr_u203C_;
    private sprcta spr_u201D_ ;
    private int spr_u2031_;

    public static void spr_u2518__u25A5_(sprdrja graphicsPath, StringBuilder closed, StringBuilder nonclosed) {
        sprdnaa.spr_u251B__u25A5_(graphicsPath, closed, nonclosed, 0.0f, 0.0f, 0.0f);
    }

    private /* synthetic */ String spr_u06E9__u25A5_(double coord) {
        if (coord < 0.0) {
            return sprssja.spr_u2508__u233E__uFEFF__u2014_((double)coord, (sprcta)this.spr_u201D_);
        }
        return new StringBuilder().insert(0, " ").append(sprssja.spr_u2508__u233E__uFEFF__u2014_((double)coord, (sprcta)this.spr_u201D_)).toString();
    }

    private /* synthetic */ double spr_u2524__u25A5_(double coord) {
        return sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(coord * (double)this.spr_u2031_)) / (double)this.spr_u2031_;
    }

    public static void spr_u2476__u25A5_(sprdrja graphicsPath, StringBuilder closed, StringBuilder nonclosed, boolean integerCoordinates) {
        sprdnaa a = new sprdnaa();
        sprgeja a2 = sprgeja.spr_u2122__u2339__uFEFF__u2014_((sprpeja)sprpeja.spr_u2581__u232E__uFEFF__u2014_((Rectangle)graphicsPath.getBounds()));
        float a3 = Math.max(Math.abs(a2.spr_u222B__u00AC_()), Math.abs(a2.spr_u2525__uFEFF__u2014_()));
        int a4 = 1;
        if (!integerCoordinates) {
            while (1000.0 / (double)a4 > (double)a3) {
                a4 *= 10;
            }
        }
        a.spr_u2031_ = a4;
        a.spr_u2529__u25A5_(graphicsPath, closed, nonclosed, 0.0f, 0.0f, 0.0f);
    }

    public static String spr_u2156__u201C_(String s) {
        int n = s.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n4 = n2;
        int n5 = 3 << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(s.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(s.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    private void spr_u2529__u25A5_(com.spire.presentation.packages.sprdrja arg0, java.lang.StringBuilder arg1, java.lang.StringBuilder arg2, float arg3, float arg4, float arg5) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u203B__u2516_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprsuja[] recoveredValue2 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u258D__u2515_();
      com.spire.presentation.packages.sprsuja[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      float recoveredValue5 = java.lang.Math.abs((float)(arg3));
      float recoveredValue6 = java.lang.Math.abs((float)(arg4));
      float recoveredValue7 = (recoveredValue5 + recoveredValue6);
      double recoveredValue8 = (double)(recoveredValue7);
      int recoveredValue9 = (recoveredValue8 < 0.01D ? -1 : recoveredValue8 == 0.01D ? 0 : 1);
      int recoveredValue13;
      joinrecoveredValue10: {
if (recoveredValue9 >= 0) {
         recoveredValue13 = (int)(0);
         break joinrecoveredValue10;
      } else {
         recoveredValue13 = (int)(1);
         break joinrecoveredValue10;
      }
      }
      int recoveredValue14 = recoveredValue13;
      float recoveredValue15 = 0.0F;
      float recoveredValue16 = 0.0F;
      int recoveredValue17 = (arg5 < 16.0F ? -1 : arg5 == 16.0F ? 0 : 1);
      float recoveredValue23;
      joinrecoveredValue18: {
if (recoveredValue17 >= 0) {
         float recoveredValue19 = (arg5 / 4.0F);
         recoveredValue23 = (float)(recoveredValue19);
         break joinrecoveredValue18;
      } else {
         float recoveredValue21 = (arg5 / 2.0F);
         recoveredValue23 = (float)(recoveredValue21);
         break joinrecoveredValue18;
      }
      }
      float recoveredValue24 = recoveredValue23;
      int recoveredValue25 = (arg3 > 0.0F ? 1 : arg3 == 0.0F ? 0 : -1);
      float recoveredValue33;
      joinrecoveredValue26: {
if (recoveredValue25 <= 0) {
         recoveredValue33 = (float)(recoveredValue15);
         break joinrecoveredValue26;
      } else {
         float recoveredValue28 = (arg3 + recoveredValue24);
         float recoveredValue29 = recoveredValue28;
         float recoveredValue30 = (recoveredValue28 * recoveredValue28);
         float recoveredValue31 = recoveredValue30;
         recoveredValue33 = (float)(recoveredValue31);
         break joinrecoveredValue26;
      }
      }
      int recoveredValue34 = (arg4 > 0.0F ? 1 : arg4 == 0.0F ? 0 : -1);
      float recoveredValue42;
      joinrecoveredValue35: {
if (recoveredValue34 <= 0) {
         recoveredValue42 = (float)(recoveredValue16);
         break joinrecoveredValue35;
      } else {
         float recoveredValue37 = (arg4 + recoveredValue24);
         float recoveredValue38 = recoveredValue37;
         float recoveredValue39 = (recoveredValue37 * recoveredValue37);
         float recoveredValue40 = recoveredValue39;
         recoveredValue42 = (float)(recoveredValue40);
         break joinrecoveredValue35;
      }
      }
      int recoveredValue43 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u2528__u2519_();
      int recoveredValue44 = recoveredValue43;
      int recoveredValue46 = (int)(recoveredValue4);
      int recoveredValue2649;
      loopExitrecoveredValue45: {
looprecoveredValue47: while (true) {
         int recoveredValue48 = recoveredValue1.length;
         if (recoveredValue46 >= recoveredValue48) {
            recoveredValue2649 = (int)(recoveredValue46);
            break loopExitrecoveredValue45;
         } else {
            int recoveredValue50 = 0;
            int recoveredValue51 = recoveredValue46;
            int recoveredValue52 = (int)(recoveredValue46);
            looprecoveredValue53: while (true) {
               int recoveredValue54 = (int)(recoveredValue52);
               int recoveredValue55 = (int)(recoveredValue50);
               int recoveredValue56 = (int)(recoveredValue52);
               looprecoveredValue57: while (true) {
                  joinrecoveredValue58: {
            if (recoveredValue56 >= recoveredValue44) {
                     
                     break joinrecoveredValue58;
                  } else {
                     if (recoveredValue55 != 0) {
                        
                        break joinrecoveredValue58;
                     } else {
                        byte recoveredValue61 = recoveredValue1[recoveredValue54];
                        int recoveredValue62 = (recoveredValue61 & 255);
                        int recoveredValue63 = (recoveredValue62 & 31);
                        if (recoveredValue63 != 0) {
                           byte recoveredValue64 = recoveredValue1[recoveredValue54];
                           int recoveredValue65 = (recoveredValue64 & 255);
                           int recoveredValue66 = (recoveredValue65 & 31);
                           int recoveredValue75;
                           joinrecoveredValue67: {
                     switch ((int)(recoveredValue66)) {
                              case 0: case 1: default: {
                              int recoveredValue68 = recoveredValue54 + (1);
                              recoveredValue75 = (int)(recoveredValue68);
                              break joinrecoveredValue67;
                              }
                              case 2: {
                              int recoveredValue70 = recoveredValue54 + (2);
                              looprecoveredValue71: while (true) {
                                 recoveredValue75 = (int)(recoveredValue70);
                                 break joinrecoveredValue67;
                              }
                              }
                              case 3: {
                              int recoveredValue73 = recoveredValue54 + (3);
                              recoveredValue75 = (int)(recoveredValue73);
                              break joinrecoveredValue67;
                              }
                           }
                           }
                           int recoveredValue76 = (recoveredValue75 - 1);
                           byte recoveredValue77 = recoveredValue1[recoveredValue76];
                           int recoveredValue78 = (recoveredValue77 & 255);
                           int recoveredValue79 = (recoveredValue78 & 128);
                           if (recoveredValue79 == 0) {
                              int recoveredValue80 = (int)(recoveredValue75);
                              recoveredValue52 = recoveredValue80;
                              continue looprecoveredValue53;
                           } else {
                              int recoveredValue81 = 1;
                              int recoveredValue82 = (int)(recoveredValue75);
                              int recoveredValue83 = (int)(recoveredValue81);
                              int recoveredValue84 = (int)(recoveredValue75);
                              recoveredValue54 = recoveredValue82;
                              recoveredValue55 = recoveredValue83;
                              recoveredValue56 = recoveredValue84;
                              continue looprecoveredValue57;
                           }
                        } else {
                           if (recoveredValue54 <= recoveredValue51) {
                              byte recoveredValue85 = recoveredValue1[recoveredValue54];
                              int recoveredValue86 = (recoveredValue85 & 255);
                              int recoveredValue87 = (recoveredValue86 & 31);
                              int recoveredValue96;
                              joinrecoveredValue88: {
                        switch ((int)(recoveredValue87)) {
                                 case 0: case 1: default: {
                                 int recoveredValue89 = recoveredValue54 + (1);
                                 recoveredValue96 = (int)(recoveredValue89);
                                 break joinrecoveredValue88;
                                 }
                                 case 2: {
                                 int recoveredValue91 = recoveredValue54 + (2);
                                 looprecoveredValue92: while (true) {
                                    recoveredValue96 = (int)(recoveredValue91);
                                    break joinrecoveredValue88;
                                 }
                                 }
                                 case 3: {
                                 int recoveredValue94 = recoveredValue54 + (3);
                                 recoveredValue96 = (int)(recoveredValue94);
                                 break joinrecoveredValue88;
                                 }
                              }
                              }
                              int recoveredValue97 = (recoveredValue96 - 1);
                              byte recoveredValue98 = recoveredValue1[recoveredValue97];
                              int recoveredValue99 = (recoveredValue98 & 255);
                              int recoveredValue100 = (recoveredValue99 & 128);
                              if (recoveredValue100 == 0) {
                                 int recoveredValue101 = (int)(recoveredValue96);
                                 recoveredValue52 = recoveredValue101;
                                 continue looprecoveredValue53;
                              } else {
                                 int recoveredValue102 = 1;
                                 int recoveredValue103 = (int)(recoveredValue96);
                                 int recoveredValue104 = (int)(recoveredValue102);
                                 int recoveredValue105 = (int)(recoveredValue96);
                                 recoveredValue54 = recoveredValue103;
                                 recoveredValue55 = recoveredValue104;
                                 recoveredValue56 = recoveredValue105;
                                 continue looprecoveredValue57;
                              }
                           } else {
                              
                              break joinrecoveredValue58;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue111;
                  joinrecoveredValue107: {
            if (recoveredValue54 <= recoveredValue44) {
                     recoveredValue111 = (int)(recoveredValue54);
                     break joinrecoveredValue107;
                  } else {
                     int recoveredValue109 = recoveredValue44;
                     recoveredValue111 = (int)(recoveredValue109);
                     break joinrecoveredValue107;
                  }
                  }
                  java.lang.StringBuilder recoveredValue2642;
                  joinrecoveredValue112: {
            if (recoveredValue55 != 0) {
                     java.lang.StringBuilder recoveredValue113 = this.spr_u215F__u25A5_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprsuja[])(recoveredValue3), (int)(recoveredValue51), (int)(recoveredValue111));
                     java.lang.StringBuilder recoveredValue114 = recoveredValue113;
                     recoveredValue2642 = (java.lang.StringBuilder)(recoveredValue114);
                     break joinrecoveredValue112;
                  } else {
                     if (recoveredValue14 != 0) {
                        java.lang.StringBuilder recoveredValue116 = this.spr_u215F__u25A5_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprsuja[])(recoveredValue3), (int)(recoveredValue51), (int)(recoveredValue111));
                        java.lang.StringBuilder recoveredValue117 = recoveredValue116;
                        recoveredValue2642 = (java.lang.StringBuilder)(recoveredValue117);
                        break joinrecoveredValue112;
                     } else {
                        int recoveredValue119 = (recoveredValue111 - recoveredValue51);
                        if (recoveredValue119 != 1) {
                           int recoveredValue120 = (recoveredValue51 + 1);
                           int recoveredValue121 = recoveredValue120;
                           int recoveredValue122 = (recoveredValue111 - 1);
                           int recoveredValue123 = recoveredValue122;
                           int recoveredValue124 = recoveredValue122;
                           double recoveredValue125 = -1.0D;
                           double recoveredValue126 = -1.0D;
                           com.spire.presentation.packages.sprsuja recoveredValue127 = recoveredValue3[recoveredValue51];
                           float recoveredValue128 = ((com.spire.presentation.packages.sprsuja)(recoveredValue127)).spr_u2546__uFEFF__u2014_();
                           double recoveredValue129 = (double)(recoveredValue128);
                           double recoveredValue130 = recoveredValue129;
                           com.spire.presentation.packages.sprsuja recoveredValue131 = recoveredValue3[recoveredValue51];
                           float recoveredValue132 = ((com.spire.presentation.packages.sprsuja)(recoveredValue131)).spr_u3181_();
                           double recoveredValue133 = (double)(recoveredValue132);
                           double recoveredValue134 = recoveredValue133;
                           com.spire.presentation.packages.sprsuja recoveredValue135 = recoveredValue3[recoveredValue123];
                           float recoveredValue136 = ((com.spire.presentation.packages.sprsuja)(recoveredValue135)).spr_u2546__uFEFF__u2014_();
                           double recoveredValue137 = (double)(recoveredValue136);
                           double recoveredValue138 = recoveredValue137;
                           com.spire.presentation.packages.sprsuja recoveredValue139 = recoveredValue3[recoveredValue123];
                           float recoveredValue140 = ((com.spire.presentation.packages.sprsuja)(recoveredValue139)).spr_u3181_();
                           double recoveredValue141 = (double)(recoveredValue140);
                           double recoveredValue142 = recoveredValue141;
                           double recoveredValue143 = (double)(arg3);
                           int recoveredValue144 = (recoveredValue143 < 0.0001D ? -1 : recoveredValue143 == 0.0001D ? 0 : 1);
                           int recoveredValue148;
                           joinrecoveredValue145: {
                     if (recoveredValue144 >= 0) {
                              recoveredValue148 = (int)(0);
                              break joinrecoveredValue145;
                           } else {
                              recoveredValue148 = (int)(1);
                              break joinrecoveredValue145;
                           }
                           }
                           int recoveredValue149 = recoveredValue148;
                           int recoveredValue150 = (int)(recoveredValue121);
                           double recoveredValue151 = (double)(recoveredValue125);
                           int recoveredValue152 = (int)(recoveredValue149);
                           looprecoveredValue153: while (true) {
                              int recoveredValue154 = (int)(recoveredValue150);
                              double recoveredValue155 = (double)(recoveredValue151);
                              int recoveredValue156 = (int)(recoveredValue152);
                              int recoveredValue157 = (int)(recoveredValue150);
                              looprecoveredValue158: while (true) {
                                 joinrecoveredValue159: {
                           if (recoveredValue157 >= recoveredValue111) {
                                    
                                    break joinrecoveredValue159;
                                 } else {
                                    if (recoveredValue156 != 0) {
                                       
                                       break joinrecoveredValue159;
                                    } else {
                                       byte recoveredValue162 = recoveredValue1[recoveredValue154];
                                       int recoveredValue163 = (recoveredValue162 & 255);
                                       int recoveredValue164 = (recoveredValue163 & 31);
                                       switch ((int)(recoveredValue164)) {
                                          case 1: default: {
                                          com.spire.presentation.packages.sprsuja recoveredValue165 = recoveredValue3[recoveredValue51];
                                          com.spire.presentation.packages.sprsuja recoveredValue166 = recoveredValue3[recoveredValue154];
                                          float recoveredValue167 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue165), (com.spire.presentation.packages.sprsuja)(recoveredValue166));
                                          int recoveredValue168 = (recoveredValue167 > recoveredValue33 ? 1 : recoveredValue167 == recoveredValue33 ? 0 : -1);
                                          if (recoveredValue168 <= 0) {
                                             int recoveredValue169 = recoveredValue154 + (1);
                                             int recoveredValue170 = (int)(recoveredValue169);
                                             double recoveredValue171 = (double)(recoveredValue155);
                                             int recoveredValue172 = (int)(recoveredValue156);
                                             int recoveredValue173 = (int)(recoveredValue169);
                                             recoveredValue154 = recoveredValue170;
                                             recoveredValue155 = recoveredValue171;
                                             recoveredValue156 = recoveredValue172;
                                             recoveredValue157 = recoveredValue173;
                                             continue looprecoveredValue158;
                                          } else {
                                             int recoveredValue174 = (recoveredValue154 - 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue175 = recoveredValue3[recoveredValue174];
                                             float recoveredValue176 = ((com.spire.presentation.packages.sprsuja)(recoveredValue175)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue177 = (double)(recoveredValue176);
                                             double recoveredValue178 = (recoveredValue177 - recoveredValue130);
                                             double recoveredValue179 = recoveredValue178;
                                             int recoveredValue180 = (recoveredValue154 - 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue181 = recoveredValue3[recoveredValue180];
                                             float recoveredValue182 = ((com.spire.presentation.packages.sprsuja)(recoveredValue181)).spr_u3181_();
                                             double recoveredValue183 = (double)(recoveredValue182);
                                             double recoveredValue184 = (recoveredValue183 - recoveredValue134);
                                             double recoveredValue185 = recoveredValue184;
                                             com.spire.presentation.packages.sprsuja recoveredValue186 = recoveredValue3[recoveredValue154];
                                             float recoveredValue187 = ((com.spire.presentation.packages.sprsuja)(recoveredValue186)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue188 = (double)(recoveredValue187);
                                             double recoveredValue189 = (recoveredValue188 - recoveredValue130);
                                             double recoveredValue190 = (recoveredValue189 - recoveredValue179);
                                             double recoveredValue191 = recoveredValue190;
                                             com.spire.presentation.packages.sprsuja recoveredValue192 = recoveredValue3[recoveredValue154];
                                             float recoveredValue193 = ((com.spire.presentation.packages.sprsuja)(recoveredValue192)).spr_u3181_();
                                             double recoveredValue194 = (double)(recoveredValue193);
                                             double recoveredValue195 = (recoveredValue194 - recoveredValue134);
                                             double recoveredValue196 = (recoveredValue195 - recoveredValue185);
                                             double recoveredValue197 = recoveredValue196;
                                             double recoveredValue198 = (recoveredValue191 + recoveredValue197);
                                             double recoveredValue199 = (2.0D * recoveredValue198);
                                             double recoveredValue200 = recoveredValue199;
                                             double recoveredValue201 = (recoveredValue191 * recoveredValue191);
                                             double recoveredValue202 = (recoveredValue197 * recoveredValue197);
                                             double recoveredValue203 = (recoveredValue201 + recoveredValue202);
                                             double recoveredValue204 = recoveredValue203;
                                             double recoveredValue205 = (recoveredValue200 * recoveredValue200);
                                             double recoveredValue206 = (4.0D * recoveredValue204);
                                             double recoveredValue207 = (recoveredValue179 * recoveredValue179);
                                             double recoveredValue208 = (recoveredValue185 * recoveredValue185);
                                             double recoveredValue209 = (recoveredValue207 + recoveredValue208);
                                             double recoveredValue210 = (double)(recoveredValue33);
                                             double recoveredValue211 = (recoveredValue209 - recoveredValue210);
                                             double recoveredValue212 = (recoveredValue206 * recoveredValue211);
                                             double recoveredValue213 = (recoveredValue205 - recoveredValue212);
                                             double recoveredValue214 = recoveredValue213;
                                             double recoveredValue215 = java.lang.Math.sqrt((double)(recoveredValue213));
                                             double recoveredValue216 = recoveredValue215;
                                             double recoveredValue217 = -(recoveredValue200);
                                             double recoveredValue218 = (recoveredValue217 - recoveredValue216);
                                             double recoveredValue219 = (recoveredValue218 / 2.0D);
                                             double recoveredValue220 = (recoveredValue219 / recoveredValue204);
                                             double recoveredValue221 = recoveredValue220;
                                             double recoveredValue222 = -(recoveredValue200);
                                             double recoveredValue223 = (recoveredValue222 + recoveredValue216);
                                             double recoveredValue224 = (recoveredValue223 / 2.0D);
                                             double recoveredValue225 = (recoveredValue224 / recoveredValue204);
                                             double recoveredValue226 = recoveredValue225;
                                             int recoveredValue227 = (recoveredValue221 > 0.0D ? 1 : recoveredValue221 == 0.0D ? 0 : -1);
                                             double recoveredValue233;
                                             joinrecoveredValue228: {
                                       if (recoveredValue227 < 0) {
                                                recoveredValue233 = (double)(recoveredValue226);
                                                break joinrecoveredValue228;
                                             } else {
                                                int recoveredValue230 = (recoveredValue221 < 1.0D ? -1 : recoveredValue221 == 1.0D ? 0 : 1);
                                                if (recoveredValue230 > 0) {
                                                   recoveredValue233 = (double)(recoveredValue226);
                                                   break joinrecoveredValue228;
                                                } else {
                                                   recoveredValue233 = (double)(recoveredValue221);
                                                   break joinrecoveredValue228;
                                                }
                                             }
                                             }
                                             double recoveredValue234 = recoveredValue233;
                                             int recoveredValue235 = 1;
                                             int recoveredValue236 = (int)(recoveredValue154);
                                             double recoveredValue237 = (double)(recoveredValue234);
                                             int recoveredValue238 = (int)(recoveredValue235);
                                             int recoveredValue239 = (int)(recoveredValue154);
                                             recoveredValue154 = recoveredValue236;
                                             recoveredValue155 = recoveredValue237;
                                             recoveredValue156 = recoveredValue238;
                                             recoveredValue157 = recoveredValue239;
                                             continue looprecoveredValue158;
                                          }
                                          }
                                          case 2: {
                                          int recoveredValue240 = (int)(recoveredValue154);
                                          double recoveredValue241 = (double)(recoveredValue155);
                                          int recoveredValue242 = (int)(recoveredValue156);
                                          com.spire.presentation.packages.sprsuja[] recoveredValue243 = (com.spire.presentation.packages.sprsuja[])(recoveredValue3);
                                          looprecoveredValue244: while (true) {
                                             com.spire.presentation.packages.sprsuja recoveredValue245 = recoveredValue243[recoveredValue51];
                                             com.spire.presentation.packages.sprsuja recoveredValue246 = recoveredValue3[recoveredValue240];
                                             float recoveredValue247 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue245), (com.spire.presentation.packages.sprsuja)(recoveredValue246));
                                             int recoveredValue248 = (recoveredValue247 > recoveredValue33 ? 1 : recoveredValue247 == recoveredValue33 ? 0 : -1);
                                             if (recoveredValue248 > 0) {
                                                int recoveredValue249 = (recoveredValue240 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue250 = recoveredValue3[recoveredValue249];
                                                float recoveredValue251 = ((com.spire.presentation.packages.sprsuja)(recoveredValue250)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue252 = (double)(recoveredValue251);
                                                double recoveredValue253 = (recoveredValue252 - recoveredValue130);
                                                double recoveredValue254 = recoveredValue253;
                                                int recoveredValue255 = (recoveredValue240 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue256 = recoveredValue3[recoveredValue255];
                                                float recoveredValue257 = ((com.spire.presentation.packages.sprsuja)(recoveredValue256)).spr_u3181_();
                                                double recoveredValue258 = (double)(recoveredValue257);
                                                double recoveredValue259 = (recoveredValue258 - recoveredValue134);
                                                double recoveredValue260 = recoveredValue259;
                                                com.spire.presentation.packages.sprsuja recoveredValue261 = recoveredValue3[recoveredValue240];
                                                float recoveredValue262 = ((com.spire.presentation.packages.sprsuja)(recoveredValue261)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue263 = (double)(recoveredValue262);
                                                double recoveredValue264 = (recoveredValue263 - recoveredValue130);
                                                double recoveredValue265 = recoveredValue264;
                                                com.spire.presentation.packages.sprsuja recoveredValue266 = recoveredValue3[recoveredValue240];
                                                float recoveredValue267 = ((com.spire.presentation.packages.sprsuja)(recoveredValue266)).spr_u3181_();
                                                double recoveredValue268 = (double)(recoveredValue267);
                                                double recoveredValue269 = (recoveredValue268 - recoveredValue134);
                                                double recoveredValue270 = recoveredValue269;
                                                int recoveredValue271 = (recoveredValue240 + 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue272 = recoveredValue3[recoveredValue271];
                                                float recoveredValue273 = ((com.spire.presentation.packages.sprsuja)(recoveredValue272)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue274 = (double)(recoveredValue273);
                                                double recoveredValue275 = (recoveredValue274 - recoveredValue130);
                                                double recoveredValue276 = recoveredValue275;
                                                int recoveredValue277 = (recoveredValue240 + 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue278 = recoveredValue3[recoveredValue277];
                                                float recoveredValue279 = ((com.spire.presentation.packages.sprsuja)(recoveredValue278)).spr_u3181_();
                                                double recoveredValue280 = (double)(recoveredValue279);
                                                double recoveredValue281 = (recoveredValue280 - recoveredValue134);
                                                double recoveredValue282 = recoveredValue281;
                                                double recoveredValue283 = (2.0D * recoveredValue265);
                                                double recoveredValue284 = (recoveredValue254 - recoveredValue283);
                                                double recoveredValue285 = (recoveredValue284 + recoveredValue276);
                                                double recoveredValue286 = recoveredValue285;
                                                double recoveredValue287 = (recoveredValue265 - recoveredValue254);
                                                double recoveredValue288 = (2.0D * recoveredValue287);
                                                double recoveredValue289 = recoveredValue288;
                                                double recoveredValue290 = recoveredValue254;
                                                double recoveredValue291 = (2.0D * recoveredValue270);
                                                double recoveredValue292 = (recoveredValue260 - recoveredValue291);
                                                double recoveredValue293 = (recoveredValue292 + recoveredValue282);
                                                double recoveredValue294 = recoveredValue293;
                                                double recoveredValue295 = (recoveredValue270 - recoveredValue260);
                                                double recoveredValue296 = (2.0D * recoveredValue295);
                                                double recoveredValue297 = recoveredValue296;
                                                double recoveredValue298 = recoveredValue260;
                                                double[] recoveredValue299 = new double[5];
                                                double recoveredValue300 = (recoveredValue290 * recoveredValue290);
                                                double recoveredValue301 = (recoveredValue298 * recoveredValue298);
                                                double recoveredValue302 = (recoveredValue300 + recoveredValue301);
                                                double recoveredValue303 = (double)(recoveredValue33);
                                                double recoveredValue304 = (recoveredValue302 - recoveredValue303);
                                                recoveredValue299[0] = recoveredValue304;
                                                double recoveredValue305 = (recoveredValue290 * recoveredValue289);
                                                double recoveredValue306 = (recoveredValue298 * recoveredValue297);
                                                double recoveredValue307 = (recoveredValue305 + recoveredValue306);
                                                double recoveredValue308 = (2.0D * recoveredValue307);
                                                recoveredValue299[1] = recoveredValue308;
                                                double recoveredValue309 = (recoveredValue289 * recoveredValue289);
                                                double recoveredValue310 = (recoveredValue290 * recoveredValue286);
                                                double recoveredValue311 = (recoveredValue298 * recoveredValue297);
                                                double recoveredValue312 = (recoveredValue310 + recoveredValue311);
                                                double recoveredValue313 = (2.0D * recoveredValue312);
                                                double recoveredValue314 = (recoveredValue309 + recoveredValue313);
                                                double recoveredValue315 = (recoveredValue297 * recoveredValue297);
                                                double recoveredValue316 = (recoveredValue314 + recoveredValue315);
                                                recoveredValue299[2] = recoveredValue316;
                                                double recoveredValue317 = (recoveredValue286 * recoveredValue289);
                                                double recoveredValue318 = (recoveredValue294 * recoveredValue297);
                                                double recoveredValue319 = (recoveredValue317 + recoveredValue318);
                                                double recoveredValue320 = (2.0D * recoveredValue319);
                                                recoveredValue299[3] = recoveredValue320;
                                                double recoveredValue321 = (recoveredValue286 * recoveredValue286);
                                                double recoveredValue322 = (recoveredValue294 * recoveredValue294);
                                                double recoveredValue323 = (recoveredValue321 + recoveredValue322);
                                                recoveredValue299[4] = recoveredValue323;
                                                double[] recoveredValue324 = recoveredValue299;
                                                double[] recoveredValue325 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue299), (double)(0.0D), (double)(1.0D));
                                                double[] recoveredValue326 = recoveredValue325;
                                                int recoveredValue327 = recoveredValue325.length;
                                                if (recoveredValue327 <= 0) {
                                                   int recoveredValue328 = recoveredValue240 + (2);
                                                   int recoveredValue329 = (int)(recoveredValue328);
                                                   double recoveredValue330 = (double)(recoveredValue241);
                                                   int recoveredValue331 = (int)(recoveredValue242);
                                                   recoveredValue150 = recoveredValue329;
                                                   recoveredValue151 = recoveredValue330;
                                                   recoveredValue152 = recoveredValue331;
                                                   continue looprecoveredValue153;
                                                } else {
                                                   double recoveredValue332 = recoveredValue326[0];
                                                   double recoveredValue333 = recoveredValue332;
                                                   int recoveredValue334 = 1;
                                                   int recoveredValue335 = (int)(recoveredValue240);
                                                   double recoveredValue336 = (double)(recoveredValue333);
                                                   int recoveredValue337 = (int)(recoveredValue334);
                                                   recoveredValue150 = recoveredValue335;
                                                   recoveredValue151 = recoveredValue336;
                                                   recoveredValue152 = recoveredValue337;
                                                   continue looprecoveredValue153;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprsuja recoveredValue338 = recoveredValue3[recoveredValue51];
                                                int recoveredValue339 = (recoveredValue240 + 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue340 = recoveredValue3[recoveredValue339];
                                                float recoveredValue341 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue338), (com.spire.presentation.packages.sprsuja)(recoveredValue340));
                                                int recoveredValue342 = (recoveredValue341 > recoveredValue33 ? 1 : recoveredValue341 == recoveredValue33 ? 0 : -1);
                                                if (recoveredValue342 <= 0) {
                                                   int recoveredValue343 = recoveredValue240 + (2);
                                                   int recoveredValue344 = (int)(recoveredValue343);
                                                   double recoveredValue345 = (double)(recoveredValue241);
                                                   int recoveredValue346 = (int)(recoveredValue242);
                                                   int recoveredValue347 = (int)(recoveredValue343);
                                                   recoveredValue154 = recoveredValue344;
                                                   recoveredValue155 = recoveredValue345;
                                                   recoveredValue156 = recoveredValue346;
                                                   recoveredValue157 = recoveredValue347;
                                                   continue looprecoveredValue158;
                                                } else {
                                                   int recoveredValue348 = (recoveredValue240 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue349 = recoveredValue3[recoveredValue348];
                                                   float recoveredValue350 = ((com.spire.presentation.packages.sprsuja)(recoveredValue349)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue351 = (double)(recoveredValue350);
                                                   double recoveredValue352 = (recoveredValue351 - recoveredValue130);
                                                   double recoveredValue353 = recoveredValue352;
                                                   int recoveredValue354 = (recoveredValue240 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue355 = recoveredValue3[recoveredValue354];
                                                   float recoveredValue356 = ((com.spire.presentation.packages.sprsuja)(recoveredValue355)).spr_u3181_();
                                                   double recoveredValue357 = (double)(recoveredValue356);
                                                   double recoveredValue358 = (recoveredValue357 - recoveredValue134);
                                                   double recoveredValue359 = recoveredValue358;
                                                   com.spire.presentation.packages.sprsuja recoveredValue360 = recoveredValue3[recoveredValue240];
                                                   float recoveredValue361 = ((com.spire.presentation.packages.sprsuja)(recoveredValue360)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue362 = (double)(recoveredValue361);
                                                   double recoveredValue363 = (recoveredValue362 - recoveredValue130);
                                                   double recoveredValue364 = recoveredValue363;
                                                   com.spire.presentation.packages.sprsuja recoveredValue365 = recoveredValue3[recoveredValue240];
                                                   float recoveredValue366 = ((com.spire.presentation.packages.sprsuja)(recoveredValue365)).spr_u3181_();
                                                   double recoveredValue367 = (double)(recoveredValue366);
                                                   double recoveredValue368 = (recoveredValue367 - recoveredValue134);
                                                   double recoveredValue369 = recoveredValue368;
                                                   int recoveredValue370 = (recoveredValue240 + 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue371 = recoveredValue3[recoveredValue370];
                                                   float recoveredValue372 = ((com.spire.presentation.packages.sprsuja)(recoveredValue371)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue373 = (double)(recoveredValue372);
                                                   double recoveredValue374 = (recoveredValue373 - recoveredValue130);
                                                   double recoveredValue375 = recoveredValue374;
                                                   int recoveredValue376 = (recoveredValue240 + 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue377 = recoveredValue3[recoveredValue376];
                                                   float recoveredValue378 = ((com.spire.presentation.packages.sprsuja)(recoveredValue377)).spr_u3181_();
                                                   double recoveredValue379 = (double)(recoveredValue378);
                                                   double recoveredValue380 = (recoveredValue379 - recoveredValue134);
                                                   double recoveredValue381 = recoveredValue380;
                                                   double recoveredValue382 = (2.0D * recoveredValue364);
                                                   double recoveredValue383 = (recoveredValue353 - recoveredValue382);
                                                   double recoveredValue384 = (recoveredValue383 + recoveredValue375);
                                                   double recoveredValue385 = recoveredValue384;
                                                   double recoveredValue386 = (recoveredValue364 - recoveredValue353);
                                                   double recoveredValue387 = (2.0D * recoveredValue386);
                                                   double recoveredValue388 = recoveredValue387;
                                                   double recoveredValue389 = recoveredValue353;
                                                   double recoveredValue390 = (2.0D * recoveredValue369);
                                                   double recoveredValue391 = (recoveredValue359 - recoveredValue390);
                                                   double recoveredValue392 = (recoveredValue391 + recoveredValue381);
                                                   double recoveredValue393 = recoveredValue392;
                                                   double recoveredValue394 = (recoveredValue369 - recoveredValue359);
                                                   double recoveredValue395 = (2.0D * recoveredValue394);
                                                   double recoveredValue396 = recoveredValue395;
                                                   double recoveredValue397 = recoveredValue359;
                                                   double[] recoveredValue398 = new double[5];
                                                   double recoveredValue399 = (recoveredValue389 * recoveredValue389);
                                                   double recoveredValue400 = (recoveredValue397 * recoveredValue397);
                                                   double recoveredValue401 = (recoveredValue399 + recoveredValue400);
                                                   double recoveredValue402 = (double)(recoveredValue33);
                                                   double recoveredValue403 = (recoveredValue401 - recoveredValue402);
                                                   recoveredValue398[0] = recoveredValue403;
                                                   double recoveredValue404 = (recoveredValue389 * recoveredValue388);
                                                   double recoveredValue405 = (recoveredValue397 * recoveredValue396);
                                                   double recoveredValue406 = (recoveredValue404 + recoveredValue405);
                                                   double recoveredValue407 = (2.0D * recoveredValue406);
                                                   recoveredValue398[1] = recoveredValue407;
                                                   double recoveredValue408 = (recoveredValue388 * recoveredValue388);
                                                   double recoveredValue409 = (recoveredValue389 * recoveredValue385);
                                                   double recoveredValue410 = (recoveredValue397 * recoveredValue396);
                                                   double recoveredValue411 = (recoveredValue409 + recoveredValue410);
                                                   double recoveredValue412 = (2.0D * recoveredValue411);
                                                   double recoveredValue413 = (recoveredValue408 + recoveredValue412);
                                                   double recoveredValue414 = (recoveredValue396 * recoveredValue396);
                                                   double recoveredValue415 = (recoveredValue413 + recoveredValue414);
                                                   recoveredValue398[2] = recoveredValue415;
                                                   double recoveredValue416 = (recoveredValue385 * recoveredValue388);
                                                   double recoveredValue417 = (recoveredValue393 * recoveredValue396);
                                                   double recoveredValue418 = (recoveredValue416 + recoveredValue417);
                                                   double recoveredValue419 = (2.0D * recoveredValue418);
                                                   recoveredValue398[3] = recoveredValue419;
                                                   double recoveredValue420 = (recoveredValue385 * recoveredValue385);
                                                   double recoveredValue421 = (recoveredValue393 * recoveredValue393);
                                                   double recoveredValue422 = (recoveredValue420 + recoveredValue421);
                                                   recoveredValue398[4] = recoveredValue422;
                                                   double[] recoveredValue423 = recoveredValue398;
                                                   double[] recoveredValue424 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue398), (double)(0.0D), (double)(1.0D));
                                                   double[] recoveredValue425 = recoveredValue424;
                                                   int recoveredValue426 = recoveredValue424.length;
                                                   if (recoveredValue426 <= 0) {
                                                      int recoveredValue427 = recoveredValue240 + (2);
                                                      int recoveredValue428 = (int)(recoveredValue427);
                                                      double recoveredValue429 = (double)(recoveredValue241);
                                                      int recoveredValue430 = (int)(recoveredValue242);
                                                      recoveredValue150 = recoveredValue428;
                                                      recoveredValue151 = recoveredValue429;
                                                      recoveredValue152 = recoveredValue430;
                                                      continue looprecoveredValue153;
                                                   } else {
                                                      double recoveredValue431 = recoveredValue425[0];
                                                      double recoveredValue432 = recoveredValue431;
                                                      int recoveredValue433 = 1;
                                                      int recoveredValue434 = (int)(recoveredValue240);
                                                      double recoveredValue435 = (double)(recoveredValue432);
                                                      int recoveredValue436 = (int)(recoveredValue433);
                                                      recoveredValue150 = recoveredValue434;
                                                      recoveredValue151 = recoveredValue435;
                                                      recoveredValue152 = recoveredValue436;
                                                      continue looprecoveredValue153;
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprsuja recoveredValue437 = recoveredValue3[recoveredValue51];
                                          com.spire.presentation.packages.sprsuja recoveredValue438 = recoveredValue3[recoveredValue154];
                                          float recoveredValue439 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue437), (com.spire.presentation.packages.sprsuja)(recoveredValue438));
                                          int recoveredValue440 = (recoveredValue439 > recoveredValue33 ? 1 : recoveredValue439 == recoveredValue33 ? 0 : -1);
                                          if (recoveredValue440 > 0) {
                                             int recoveredValue441 = (recoveredValue154 - 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue442 = recoveredValue3[recoveredValue441];
                                             float recoveredValue443 = ((com.spire.presentation.packages.sprsuja)(recoveredValue442)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue444 = (double)(recoveredValue443);
                                             double recoveredValue445 = (recoveredValue444 - recoveredValue130);
                                             double recoveredValue446 = recoveredValue445;
                                             int recoveredValue447 = (recoveredValue154 - 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue448 = recoveredValue3[recoveredValue447];
                                             float recoveredValue449 = ((com.spire.presentation.packages.sprsuja)(recoveredValue448)).spr_u3181_();
                                             double recoveredValue450 = (double)(recoveredValue449);
                                             double recoveredValue451 = (recoveredValue450 - recoveredValue134);
                                             double recoveredValue452 = recoveredValue451;
                                             com.spire.presentation.packages.sprsuja recoveredValue453 = recoveredValue3[recoveredValue154];
                                             float recoveredValue454 = ((com.spire.presentation.packages.sprsuja)(recoveredValue453)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue455 = (double)(recoveredValue454);
                                             double recoveredValue456 = (recoveredValue455 - recoveredValue130);
                                             double recoveredValue457 = recoveredValue456;
                                             com.spire.presentation.packages.sprsuja recoveredValue458 = recoveredValue3[recoveredValue154];
                                             float recoveredValue459 = ((com.spire.presentation.packages.sprsuja)(recoveredValue458)).spr_u3181_();
                                             double recoveredValue460 = (double)(recoveredValue459);
                                             double recoveredValue461 = (recoveredValue460 - recoveredValue134);
                                             double recoveredValue462 = recoveredValue461;
                                             int recoveredValue463 = (recoveredValue154 + 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue464 = recoveredValue3[recoveredValue463];
                                             float recoveredValue465 = ((com.spire.presentation.packages.sprsuja)(recoveredValue464)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue466 = (double)(recoveredValue465);
                                             double recoveredValue467 = (recoveredValue466 - recoveredValue130);
                                             double recoveredValue468 = recoveredValue467;
                                             int recoveredValue469 = (recoveredValue154 + 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue470 = recoveredValue3[recoveredValue469];
                                             float recoveredValue471 = ((com.spire.presentation.packages.sprsuja)(recoveredValue470)).spr_u3181_();
                                             double recoveredValue472 = (double)(recoveredValue471);
                                             double recoveredValue473 = (recoveredValue472 - recoveredValue134);
                                             double recoveredValue474 = recoveredValue473;
                                             int recoveredValue475 = (recoveredValue154 + 2);
                                             com.spire.presentation.packages.sprsuja recoveredValue476 = recoveredValue3[recoveredValue475];
                                             float recoveredValue477 = ((com.spire.presentation.packages.sprsuja)(recoveredValue476)).spr_u2546__uFEFF__u2014_();
                                             double recoveredValue478 = (double)(recoveredValue477);
                                             double recoveredValue479 = (recoveredValue478 - recoveredValue130);
                                             double recoveredValue480 = recoveredValue479;
                                             int recoveredValue481 = (recoveredValue154 + 2);
                                             com.spire.presentation.packages.sprsuja recoveredValue482 = recoveredValue3[recoveredValue481];
                                             float recoveredValue483 = ((com.spire.presentation.packages.sprsuja)(recoveredValue482)).spr_u3181_();
                                             double recoveredValue484 = (double)(recoveredValue483);
                                             double recoveredValue485 = (recoveredValue484 - recoveredValue134);
                                             double recoveredValue486 = recoveredValue485;
                                             double recoveredValue487 = (3.0D * recoveredValue468);
                                             double recoveredValue488 = (recoveredValue480 - recoveredValue487);
                                             double recoveredValue489 = (3.0D * recoveredValue457);
                                             double recoveredValue490 = (recoveredValue488 + recoveredValue489);
                                             double recoveredValue491 = (recoveredValue490 - recoveredValue446);
                                             double recoveredValue492 = recoveredValue491;
                                             double recoveredValue493 = (2.0D * recoveredValue457);
                                             double recoveredValue494 = (recoveredValue468 - recoveredValue493);
                                             double recoveredValue495 = (recoveredValue494 + recoveredValue446);
                                             double recoveredValue496 = (3.0D * recoveredValue495);
                                             double recoveredValue497 = recoveredValue496;
                                             double recoveredValue498 = (recoveredValue457 - recoveredValue446);
                                             double recoveredValue499 = (3.0D * recoveredValue498);
                                             double recoveredValue500 = recoveredValue499;
                                             double recoveredValue501 = recoveredValue446;
                                             double recoveredValue502 = (3.0D * recoveredValue474);
                                             double recoveredValue503 = (recoveredValue486 - recoveredValue502);
                                             double recoveredValue504 = (3.0D * recoveredValue462);
                                             double recoveredValue505 = (recoveredValue503 + recoveredValue504);
                                             double recoveredValue506 = (recoveredValue505 - recoveredValue452);
                                             double recoveredValue507 = recoveredValue506;
                                             double recoveredValue508 = (2.0D * recoveredValue462);
                                             double recoveredValue509 = (recoveredValue474 - recoveredValue508);
                                             double recoveredValue510 = (recoveredValue509 + recoveredValue452);
                                             double recoveredValue511 = (3.0D * recoveredValue510);
                                             double recoveredValue512 = recoveredValue511;
                                             double recoveredValue513 = (recoveredValue462 - recoveredValue452);
                                             double recoveredValue514 = (3.0D * recoveredValue513);
                                             double recoveredValue515 = recoveredValue514;
                                             double recoveredValue516 = recoveredValue452;
                                             double[] recoveredValue517 = new double[7];
                                             double recoveredValue518 = (recoveredValue501 * recoveredValue501);
                                             double recoveredValue519 = (recoveredValue516 * recoveredValue516);
                                             double recoveredValue520 = (recoveredValue518 + recoveredValue519);
                                             double recoveredValue521 = (double)(recoveredValue33);
                                             double recoveredValue522 = (recoveredValue520 - recoveredValue521);
                                             recoveredValue517[0] = recoveredValue522;
                                             double recoveredValue523 = (recoveredValue501 * recoveredValue500);
                                             double recoveredValue524 = (recoveredValue516 * recoveredValue515);
                                             double recoveredValue525 = (recoveredValue523 + recoveredValue524);
                                             double recoveredValue526 = (2.0D * recoveredValue525);
                                             recoveredValue517[1] = recoveredValue526;
                                             double recoveredValue527 = (recoveredValue500 * recoveredValue500);
                                             double recoveredValue528 = (recoveredValue501 * recoveredValue497);
                                             double recoveredValue529 = (recoveredValue516 * recoveredValue512);
                                             double recoveredValue530 = (recoveredValue528 + recoveredValue529);
                                             double recoveredValue531 = (2.0D * recoveredValue530);
                                             double recoveredValue532 = (recoveredValue527 + recoveredValue531);
                                             double recoveredValue533 = (recoveredValue515 * recoveredValue515);
                                             double recoveredValue534 = (recoveredValue532 + recoveredValue533);
                                             recoveredValue517[2] = recoveredValue534;
                                             double recoveredValue535 = (recoveredValue492 * recoveredValue501);
                                             double recoveredValue536 = (recoveredValue500 * recoveredValue497);
                                             double recoveredValue537 = (recoveredValue535 + recoveredValue536);
                                             double recoveredValue538 = (recoveredValue507 * recoveredValue516);
                                             double recoveredValue539 = (recoveredValue537 + recoveredValue538);
                                             double recoveredValue540 = (recoveredValue515 * recoveredValue512);
                                             double recoveredValue541 = (recoveredValue539 + recoveredValue540);
                                             double recoveredValue542 = (2.0D * recoveredValue541);
                                             recoveredValue517[3] = recoveredValue542;
                                             double recoveredValue543 = (recoveredValue497 * recoveredValue497);
                                             double recoveredValue544 = (recoveredValue492 * recoveredValue500);
                                             double recoveredValue545 = (recoveredValue507 * recoveredValue515);
                                             double recoveredValue546 = (recoveredValue544 + recoveredValue545);
                                             double recoveredValue547 = (2.0D * recoveredValue546);
                                             double recoveredValue548 = (recoveredValue543 + recoveredValue547);
                                             double recoveredValue549 = (recoveredValue512 * recoveredValue512);
                                             double recoveredValue550 = (recoveredValue548 + recoveredValue549);
                                             recoveredValue517[4] = recoveredValue550;
                                             double recoveredValue551 = (recoveredValue492 * recoveredValue497);
                                             double recoveredValue552 = (recoveredValue507 * recoveredValue512);
                                             double recoveredValue553 = (recoveredValue551 + recoveredValue552);
                                             double recoveredValue554 = (2.0D * recoveredValue553);
                                             recoveredValue517[5] = recoveredValue554;
                                             double recoveredValue555 = (recoveredValue492 * recoveredValue492);
                                             double recoveredValue556 = (recoveredValue507 * recoveredValue507);
                                             double recoveredValue557 = (recoveredValue555 + recoveredValue556);
                                             recoveredValue517[6] = recoveredValue557;
                                             double[] recoveredValue558 = recoveredValue517;
                                             double[] recoveredValue559 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue517), (double)(0.0D), (double)(1.0D));
                                             double[] recoveredValue560 = recoveredValue559;
                                             int recoveredValue561 = recoveredValue559.length;
                                             if (recoveredValue561 <= 0) {
                                                int recoveredValue562 = recoveredValue154 + (3);
                                                int recoveredValue563 = (int)(recoveredValue562);
                                                double recoveredValue564 = (double)(recoveredValue155);
                                                int recoveredValue565 = (int)(recoveredValue156);
                                                recoveredValue150 = recoveredValue563;
                                                recoveredValue151 = recoveredValue564;
                                                recoveredValue152 = recoveredValue565;
                                                continue looprecoveredValue153;
                                             } else {
                                                double recoveredValue566 = recoveredValue560[0];
                                                double recoveredValue567 = recoveredValue566;
                                                int recoveredValue568 = 1;
                                                int recoveredValue569 = (int)(recoveredValue154);
                                                double recoveredValue570 = (double)(recoveredValue567);
                                                int recoveredValue571 = (int)(recoveredValue568);
                                                recoveredValue150 = recoveredValue569;
                                                recoveredValue151 = recoveredValue570;
                                                recoveredValue152 = recoveredValue571;
                                                continue looprecoveredValue153;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprsuja recoveredValue572 = recoveredValue3[recoveredValue51];
                                             int recoveredValue573 = (recoveredValue154 + 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue574 = recoveredValue3[recoveredValue573];
                                             float recoveredValue575 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue572), (com.spire.presentation.packages.sprsuja)(recoveredValue574));
                                             int recoveredValue576 = (recoveredValue575 > recoveredValue33 ? 1 : recoveredValue575 == recoveredValue33 ? 0 : -1);
                                             if (recoveredValue576 > 0) {
                                                int recoveredValue577 = (recoveredValue154 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue578 = recoveredValue3[recoveredValue577];
                                                float recoveredValue579 = ((com.spire.presentation.packages.sprsuja)(recoveredValue578)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue580 = (double)(recoveredValue579);
                                                double recoveredValue581 = (recoveredValue580 - recoveredValue130);
                                                double recoveredValue582 = recoveredValue581;
                                                int recoveredValue583 = (recoveredValue154 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue584 = recoveredValue3[recoveredValue583];
                                                float recoveredValue585 = ((com.spire.presentation.packages.sprsuja)(recoveredValue584)).spr_u3181_();
                                                double recoveredValue586 = (double)(recoveredValue585);
                                                double recoveredValue587 = (recoveredValue586 - recoveredValue134);
                                                double recoveredValue588 = recoveredValue587;
                                                com.spire.presentation.packages.sprsuja recoveredValue589 = recoveredValue3[recoveredValue154];
                                                float recoveredValue590 = ((com.spire.presentation.packages.sprsuja)(recoveredValue589)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue591 = (double)(recoveredValue590);
                                                double recoveredValue592 = (recoveredValue591 - recoveredValue130);
                                                double recoveredValue593 = recoveredValue592;
                                                com.spire.presentation.packages.sprsuja recoveredValue594 = recoveredValue3[recoveredValue154];
                                                float recoveredValue595 = ((com.spire.presentation.packages.sprsuja)(recoveredValue594)).spr_u3181_();
                                                double recoveredValue596 = (double)(recoveredValue595);
                                                double recoveredValue597 = (recoveredValue596 - recoveredValue134);
                                                double recoveredValue598 = recoveredValue597;
                                                int recoveredValue599 = (recoveredValue154 + 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue600 = recoveredValue3[recoveredValue599];
                                                float recoveredValue601 = ((com.spire.presentation.packages.sprsuja)(recoveredValue600)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue602 = (double)(recoveredValue601);
                                                double recoveredValue603 = (recoveredValue602 - recoveredValue130);
                                                double recoveredValue604 = recoveredValue603;
                                                int recoveredValue605 = (recoveredValue154 + 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue606 = recoveredValue3[recoveredValue605];
                                                float recoveredValue607 = ((com.spire.presentation.packages.sprsuja)(recoveredValue606)).spr_u3181_();
                                                double recoveredValue608 = (double)(recoveredValue607);
                                                double recoveredValue609 = (recoveredValue608 - recoveredValue134);
                                                double recoveredValue610 = recoveredValue609;
                                                int recoveredValue611 = (recoveredValue154 + 2);
                                                com.spire.presentation.packages.sprsuja recoveredValue612 = recoveredValue3[recoveredValue611];
                                                float recoveredValue613 = ((com.spire.presentation.packages.sprsuja)(recoveredValue612)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue614 = (double)(recoveredValue613);
                                                double recoveredValue615 = (recoveredValue614 - recoveredValue130);
                                                double recoveredValue616 = recoveredValue615;
                                                int recoveredValue617 = (recoveredValue154 + 2);
                                                com.spire.presentation.packages.sprsuja recoveredValue618 = recoveredValue3[recoveredValue617];
                                                float recoveredValue619 = ((com.spire.presentation.packages.sprsuja)(recoveredValue618)).spr_u3181_();
                                                double recoveredValue620 = (double)(recoveredValue619);
                                                double recoveredValue621 = (recoveredValue620 - recoveredValue134);
                                                double recoveredValue622 = recoveredValue621;
                                                double recoveredValue623 = (3.0D * recoveredValue604);
                                                double recoveredValue624 = (recoveredValue616 - recoveredValue623);
                                                double recoveredValue625 = (3.0D * recoveredValue593);
                                                double recoveredValue626 = (recoveredValue624 + recoveredValue625);
                                                double recoveredValue627 = (recoveredValue626 - recoveredValue582);
                                                double recoveredValue628 = recoveredValue627;
                                                double recoveredValue629 = (2.0D * recoveredValue593);
                                                double recoveredValue630 = (recoveredValue604 - recoveredValue629);
                                                double recoveredValue631 = (recoveredValue630 + recoveredValue582);
                                                double recoveredValue632 = (3.0D * recoveredValue631);
                                                double recoveredValue633 = recoveredValue632;
                                                double recoveredValue634 = (recoveredValue593 - recoveredValue582);
                                                double recoveredValue635 = (3.0D * recoveredValue634);
                                                double recoveredValue636 = recoveredValue635;
                                                double recoveredValue637 = recoveredValue582;
                                                double recoveredValue638 = (3.0D * recoveredValue610);
                                                double recoveredValue639 = (recoveredValue622 - recoveredValue638);
                                                double recoveredValue640 = (3.0D * recoveredValue598);
                                                double recoveredValue641 = (recoveredValue639 + recoveredValue640);
                                                double recoveredValue642 = (recoveredValue641 - recoveredValue588);
                                                double recoveredValue643 = recoveredValue642;
                                                double recoveredValue644 = (2.0D * recoveredValue598);
                                                double recoveredValue645 = (recoveredValue610 - recoveredValue644);
                                                double recoveredValue646 = (recoveredValue645 + recoveredValue588);
                                                double recoveredValue647 = (3.0D * recoveredValue646);
                                                double recoveredValue648 = recoveredValue647;
                                                double recoveredValue649 = (recoveredValue598 - recoveredValue588);
                                                double recoveredValue650 = (3.0D * recoveredValue649);
                                                double recoveredValue651 = recoveredValue650;
                                                double recoveredValue652 = recoveredValue588;
                                                double[] recoveredValue653 = new double[7];
                                                double recoveredValue654 = (recoveredValue637 * recoveredValue637);
                                                double recoveredValue655 = (recoveredValue652 * recoveredValue652);
                                                double recoveredValue656 = (recoveredValue654 + recoveredValue655);
                                                double recoveredValue657 = (double)(recoveredValue33);
                                                double recoveredValue658 = (recoveredValue656 - recoveredValue657);
                                                recoveredValue653[0] = recoveredValue658;
                                                double recoveredValue659 = (recoveredValue637 * recoveredValue636);
                                                double recoveredValue660 = (recoveredValue652 * recoveredValue651);
                                                double recoveredValue661 = (recoveredValue659 + recoveredValue660);
                                                double recoveredValue662 = (2.0D * recoveredValue661);
                                                recoveredValue653[1] = recoveredValue662;
                                                double recoveredValue663 = (recoveredValue636 * recoveredValue636);
                                                double recoveredValue664 = (recoveredValue637 * recoveredValue633);
                                                double recoveredValue665 = (recoveredValue652 * recoveredValue648);
                                                double recoveredValue666 = (recoveredValue664 + recoveredValue665);
                                                double recoveredValue667 = (2.0D * recoveredValue666);
                                                double recoveredValue668 = (recoveredValue663 + recoveredValue667);
                                                double recoveredValue669 = (recoveredValue651 * recoveredValue651);
                                                double recoveredValue670 = (recoveredValue668 + recoveredValue669);
                                                recoveredValue653[2] = recoveredValue670;
                                                double recoveredValue671 = (recoveredValue628 * recoveredValue637);
                                                double recoveredValue672 = (recoveredValue636 * recoveredValue633);
                                                double recoveredValue673 = (recoveredValue671 + recoveredValue672);
                                                double recoveredValue674 = (recoveredValue643 * recoveredValue652);
                                                double recoveredValue675 = (recoveredValue673 + recoveredValue674);
                                                double recoveredValue676 = (recoveredValue651 * recoveredValue648);
                                                double recoveredValue677 = (recoveredValue675 + recoveredValue676);
                                                double recoveredValue678 = (2.0D * recoveredValue677);
                                                recoveredValue653[3] = recoveredValue678;
                                                double recoveredValue679 = (recoveredValue633 * recoveredValue633);
                                                double recoveredValue680 = (recoveredValue628 * recoveredValue636);
                                                double recoveredValue681 = (recoveredValue643 * recoveredValue651);
                                                double recoveredValue682 = (recoveredValue680 + recoveredValue681);
                                                double recoveredValue683 = (2.0D * recoveredValue682);
                                                double recoveredValue684 = (recoveredValue679 + recoveredValue683);
                                                double recoveredValue685 = (recoveredValue648 * recoveredValue648);
                                                double recoveredValue686 = (recoveredValue684 + recoveredValue685);
                                                recoveredValue653[4] = recoveredValue686;
                                                double recoveredValue687 = (recoveredValue628 * recoveredValue633);
                                                double recoveredValue688 = (recoveredValue643 * recoveredValue648);
                                                double recoveredValue689 = (recoveredValue687 + recoveredValue688);
                                                double recoveredValue690 = (2.0D * recoveredValue689);
                                                recoveredValue653[5] = recoveredValue690;
                                                double recoveredValue691 = (recoveredValue628 * recoveredValue628);
                                                double recoveredValue692 = (recoveredValue643 * recoveredValue643);
                                                double recoveredValue693 = (recoveredValue691 + recoveredValue692);
                                                recoveredValue653[6] = recoveredValue693;
                                                double[] recoveredValue694 = recoveredValue653;
                                                double[] recoveredValue695 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue653), (double)(0.0D), (double)(1.0D));
                                                double[] recoveredValue696 = recoveredValue695;
                                                int recoveredValue697 = recoveredValue695.length;
                                                if (recoveredValue697 <= 0) {
                                                   int recoveredValue698 = recoveredValue154 + (3);
                                                   int recoveredValue699 = (int)(recoveredValue698);
                                                   double recoveredValue700 = (double)(recoveredValue155);
                                                   int recoveredValue701 = (int)(recoveredValue156);
                                                   recoveredValue150 = recoveredValue699;
                                                   recoveredValue151 = recoveredValue700;
                                                   recoveredValue152 = recoveredValue701;
                                                   continue looprecoveredValue153;
                                                } else {
                                                   double recoveredValue702 = recoveredValue696[0];
                                                   double recoveredValue703 = recoveredValue702;
                                                   int recoveredValue704 = 1;
                                                   int recoveredValue705 = (int)(recoveredValue154);
                                                   double recoveredValue706 = (double)(recoveredValue703);
                                                   int recoveredValue707 = (int)(recoveredValue704);
                                                   recoveredValue150 = recoveredValue705;
                                                   recoveredValue151 = recoveredValue706;
                                                   recoveredValue152 = recoveredValue707;
                                                   continue looprecoveredValue153;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprsuja recoveredValue708 = recoveredValue3[recoveredValue51];
                                                int recoveredValue709 = (recoveredValue154 + 2);
                                                com.spire.presentation.packages.sprsuja recoveredValue710 = recoveredValue3[recoveredValue709];
                                                float recoveredValue711 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue708), (com.spire.presentation.packages.sprsuja)(recoveredValue710));
                                                int recoveredValue712 = (recoveredValue711 > recoveredValue33 ? 1 : recoveredValue711 == recoveredValue33 ? 0 : -1);
                                                if (recoveredValue712 <= 0) {
                                                   int recoveredValue713 = recoveredValue154 + (3);
                                                   int recoveredValue714 = (int)(recoveredValue713);
                                                   double recoveredValue715 = (double)(recoveredValue155);
                                                   int recoveredValue716 = (int)(recoveredValue156);
                                                   int recoveredValue717 = (int)(recoveredValue713);
                                                   recoveredValue154 = recoveredValue714;
                                                   recoveredValue155 = recoveredValue715;
                                                   recoveredValue156 = recoveredValue716;
                                                   recoveredValue157 = recoveredValue717;
                                                   continue looprecoveredValue158;
                                                } else {
                                                   int recoveredValue718 = (recoveredValue154 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue719 = recoveredValue3[recoveredValue718];
                                                   float recoveredValue720 = ((com.spire.presentation.packages.sprsuja)(recoveredValue719)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue721 = (double)(recoveredValue720);
                                                   double recoveredValue722 = (recoveredValue721 - recoveredValue130);
                                                   double recoveredValue723 = recoveredValue722;
                                                   int recoveredValue724 = (recoveredValue154 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue725 = recoveredValue3[recoveredValue724];
                                                   float recoveredValue726 = ((com.spire.presentation.packages.sprsuja)(recoveredValue725)).spr_u3181_();
                                                   double recoveredValue727 = (double)(recoveredValue726);
                                                   double recoveredValue728 = (recoveredValue727 - recoveredValue134);
                                                   double recoveredValue729 = recoveredValue728;
                                                   com.spire.presentation.packages.sprsuja recoveredValue730 = recoveredValue3[recoveredValue154];
                                                   float recoveredValue731 = ((com.spire.presentation.packages.sprsuja)(recoveredValue730)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue732 = (double)(recoveredValue731);
                                                   double recoveredValue733 = (recoveredValue732 - recoveredValue130);
                                                   double recoveredValue734 = recoveredValue733;
                                                   com.spire.presentation.packages.sprsuja recoveredValue735 = recoveredValue3[recoveredValue154];
                                                   float recoveredValue736 = ((com.spire.presentation.packages.sprsuja)(recoveredValue735)).spr_u3181_();
                                                   double recoveredValue737 = (double)(recoveredValue736);
                                                   double recoveredValue738 = (recoveredValue737 - recoveredValue134);
                                                   double recoveredValue739 = recoveredValue738;
                                                   int recoveredValue740 = (recoveredValue154 + 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue741 = recoveredValue3[recoveredValue740];
                                                   float recoveredValue742 = ((com.spire.presentation.packages.sprsuja)(recoveredValue741)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue743 = (double)(recoveredValue742);
                                                   double recoveredValue744 = (recoveredValue743 - recoveredValue130);
                                                   double recoveredValue745 = recoveredValue744;
                                                   int recoveredValue746 = (recoveredValue154 + 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue747 = recoveredValue3[recoveredValue746];
                                                   float recoveredValue748 = ((com.spire.presentation.packages.sprsuja)(recoveredValue747)).spr_u3181_();
                                                   double recoveredValue749 = (double)(recoveredValue748);
                                                   double recoveredValue750 = (recoveredValue749 - recoveredValue134);
                                                   double recoveredValue751 = recoveredValue750;
                                                   int recoveredValue752 = (recoveredValue154 + 2);
                                                   com.spire.presentation.packages.sprsuja recoveredValue753 = recoveredValue3[recoveredValue752];
                                                   float recoveredValue754 = ((com.spire.presentation.packages.sprsuja)(recoveredValue753)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue755 = (double)(recoveredValue754);
                                                   double recoveredValue756 = (recoveredValue755 - recoveredValue130);
                                                   double recoveredValue757 = recoveredValue756;
                                                   int recoveredValue758 = (recoveredValue154 + 2);
                                                   com.spire.presentation.packages.sprsuja recoveredValue759 = recoveredValue3[recoveredValue758];
                                                   float recoveredValue760 = ((com.spire.presentation.packages.sprsuja)(recoveredValue759)).spr_u3181_();
                                                   double recoveredValue761 = (double)(recoveredValue760);
                                                   double recoveredValue762 = (recoveredValue761 - recoveredValue134);
                                                   double recoveredValue763 = recoveredValue762;
                                                   double recoveredValue764 = (3.0D * recoveredValue745);
                                                   double recoveredValue765 = (recoveredValue757 - recoveredValue764);
                                                   double recoveredValue766 = (3.0D * recoveredValue734);
                                                   double recoveredValue767 = (recoveredValue765 + recoveredValue766);
                                                   double recoveredValue768 = (recoveredValue767 - recoveredValue723);
                                                   double recoveredValue769 = recoveredValue768;
                                                   double recoveredValue770 = (2.0D * recoveredValue734);
                                                   double recoveredValue771 = (recoveredValue745 - recoveredValue770);
                                                   double recoveredValue772 = (recoveredValue771 + recoveredValue723);
                                                   double recoveredValue773 = (3.0D * recoveredValue772);
                                                   double recoveredValue774 = recoveredValue773;
                                                   double recoveredValue775 = (recoveredValue734 - recoveredValue723);
                                                   double recoveredValue776 = (3.0D * recoveredValue775);
                                                   double recoveredValue777 = recoveredValue776;
                                                   double recoveredValue778 = recoveredValue723;
                                                   double recoveredValue779 = (3.0D * recoveredValue751);
                                                   double recoveredValue780 = (recoveredValue763 - recoveredValue779);
                                                   double recoveredValue781 = (3.0D * recoveredValue739);
                                                   double recoveredValue782 = (recoveredValue780 + recoveredValue781);
                                                   double recoveredValue783 = (recoveredValue782 - recoveredValue729);
                                                   double recoveredValue784 = recoveredValue783;
                                                   double recoveredValue785 = (2.0D * recoveredValue739);
                                                   double recoveredValue786 = (recoveredValue751 - recoveredValue785);
                                                   double recoveredValue787 = (recoveredValue786 + recoveredValue729);
                                                   double recoveredValue788 = (3.0D * recoveredValue787);
                                                   double recoveredValue789 = recoveredValue788;
                                                   double recoveredValue790 = (recoveredValue739 - recoveredValue729);
                                                   double recoveredValue791 = (3.0D * recoveredValue790);
                                                   double recoveredValue792 = recoveredValue791;
                                                   double recoveredValue793 = recoveredValue729;
                                                   double[] recoveredValue794 = new double[7];
                                                   double recoveredValue795 = (recoveredValue778 * recoveredValue778);
                                                   double recoveredValue796 = (recoveredValue793 * recoveredValue793);
                                                   double recoveredValue797 = (recoveredValue795 + recoveredValue796);
                                                   double recoveredValue798 = (double)(recoveredValue33);
                                                   double recoveredValue799 = (recoveredValue797 - recoveredValue798);
                                                   recoveredValue794[0] = recoveredValue799;
                                                   double recoveredValue800 = (recoveredValue778 * recoveredValue777);
                                                   double recoveredValue801 = (recoveredValue793 * recoveredValue792);
                                                   double recoveredValue802 = (recoveredValue800 + recoveredValue801);
                                                   double recoveredValue803 = (2.0D * recoveredValue802);
                                                   recoveredValue794[1] = recoveredValue803;
                                                   double recoveredValue804 = (recoveredValue777 * recoveredValue777);
                                                   double recoveredValue805 = (recoveredValue778 * recoveredValue774);
                                                   double recoveredValue806 = (recoveredValue793 * recoveredValue789);
                                                   double recoveredValue807 = (recoveredValue805 + recoveredValue806);
                                                   double recoveredValue808 = (2.0D * recoveredValue807);
                                                   double recoveredValue809 = (recoveredValue804 + recoveredValue808);
                                                   double recoveredValue810 = (recoveredValue792 * recoveredValue792);
                                                   double recoveredValue811 = (recoveredValue809 + recoveredValue810);
                                                   recoveredValue794[2] = recoveredValue811;
                                                   double recoveredValue812 = (recoveredValue769 * recoveredValue778);
                                                   double recoveredValue813 = (recoveredValue777 * recoveredValue774);
                                                   double recoveredValue814 = (recoveredValue812 + recoveredValue813);
                                                   double recoveredValue815 = (recoveredValue784 * recoveredValue793);
                                                   double recoveredValue816 = (recoveredValue814 + recoveredValue815);
                                                   double recoveredValue817 = (recoveredValue792 * recoveredValue789);
                                                   double recoveredValue818 = (recoveredValue816 + recoveredValue817);
                                                   double recoveredValue819 = (2.0D * recoveredValue818);
                                                   recoveredValue794[3] = recoveredValue819;
                                                   double recoveredValue820 = (recoveredValue774 * recoveredValue774);
                                                   double recoveredValue821 = (recoveredValue769 * recoveredValue777);
                                                   double recoveredValue822 = (recoveredValue784 * recoveredValue792);
                                                   double recoveredValue823 = (recoveredValue821 + recoveredValue822);
                                                   double recoveredValue824 = (2.0D * recoveredValue823);
                                                   double recoveredValue825 = (recoveredValue820 + recoveredValue824);
                                                   double recoveredValue826 = (recoveredValue789 * recoveredValue789);
                                                   double recoveredValue827 = (recoveredValue825 + recoveredValue826);
                                                   recoveredValue794[4] = recoveredValue827;
                                                   double recoveredValue828 = (recoveredValue769 * recoveredValue774);
                                                   double recoveredValue829 = (recoveredValue784 * recoveredValue789);
                                                   double recoveredValue830 = (recoveredValue828 + recoveredValue829);
                                                   double recoveredValue831 = (2.0D * recoveredValue830);
                                                   recoveredValue794[5] = recoveredValue831;
                                                   double recoveredValue832 = (recoveredValue769 * recoveredValue769);
                                                   double recoveredValue833 = (recoveredValue784 * recoveredValue784);
                                                   double recoveredValue834 = (recoveredValue832 + recoveredValue833);
                                                   recoveredValue794[6] = recoveredValue834;
                                                   double[] recoveredValue835 = recoveredValue794;
                                                   double[] recoveredValue836 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue794), (double)(0.0D), (double)(1.0D));
                                                   double[] recoveredValue837 = recoveredValue836;
                                                   int recoveredValue838 = recoveredValue836.length;
                                                   if (recoveredValue838 <= 0) {
                                                      int recoveredValue839 = recoveredValue154 + (3);
                                                      int recoveredValue840 = (int)(recoveredValue839);
                                                      double recoveredValue841 = (double)(recoveredValue155);
                                                      int recoveredValue842 = (int)(recoveredValue156);
                                                      recoveredValue150 = recoveredValue840;
                                                      recoveredValue151 = recoveredValue841;
                                                      recoveredValue152 = recoveredValue842;
                                                      continue looprecoveredValue153;
                                                   } else {
                                                      double recoveredValue843 = recoveredValue837[0];
                                                      double recoveredValue844 = recoveredValue843;
                                                      int recoveredValue845 = 1;
                                                      int recoveredValue846 = (int)(recoveredValue154);
                                                      double recoveredValue847 = (double)(recoveredValue844);
                                                      int recoveredValue848 = (int)(recoveredValue845);
                                                      recoveredValue150 = recoveredValue846;
                                                      recoveredValue151 = recoveredValue847;
                                                      recoveredValue152 = recoveredValue848;
                                                      continue looprecoveredValue153;
                                                   }
                                                }
                                             }
                                          }
                                          }
                                       }
                                    }
                                 }
                                 }
                                 double recoveredValue849 = (double)(arg4);
                                 int recoveredValue850 = (recoveredValue849 < 0.0001D ? -1 : recoveredValue849 == 0.0001D ? 0 : 1);
                                 int recoveredValue854;
                                 joinrecoveredValue851: {
                           if (recoveredValue850 >= 0) {
                                    recoveredValue854 = (int)(0);
                                    break joinrecoveredValue851;
                                 } else {
                                    recoveredValue854 = (int)(1);
                                    break joinrecoveredValue851;
                                 }
                                 }
                                 int recoveredValue855 = recoveredValue854;
                                 int recoveredValue856 = (int)(recoveredValue124);
                                 double recoveredValue857 = (double)(recoveredValue126);
                                 int recoveredValue858 = (int)(recoveredValue855);
                                 looprecoveredValue859: while (true) {
                                    int recoveredValue860 = (int)(recoveredValue856);
                                    double recoveredValue861 = (double)(recoveredValue857);
                                    int recoveredValue862 = (int)(recoveredValue858);
                                    int recoveredValue863 = (int)(recoveredValue51);
                                    looprecoveredValue864: while (true) {
                                       joinrecoveredValue865: {
                                 if (recoveredValue863 >= recoveredValue860) {
                                          
                                          break joinrecoveredValue865;
                                       } else {
                                          if (recoveredValue862 != 0) {
                                             
                                             break joinrecoveredValue865;
                                          } else {
                                             byte recoveredValue868 = recoveredValue1[recoveredValue860];
                                             int recoveredValue869 = (recoveredValue868 & 255);
                                             int recoveredValue870 = (recoveredValue869 & 31);
                                             switch ((int)(recoveredValue870)) {
                                                case 1: default: {
                                                com.spire.presentation.packages.sprsuja recoveredValue871 = recoveredValue3[recoveredValue123];
                                                int recoveredValue872 = (recoveredValue860 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue873 = recoveredValue3[recoveredValue872];
                                                float recoveredValue874 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue871), (com.spire.presentation.packages.sprsuja)(recoveredValue873));
                                                int recoveredValue875 = (recoveredValue874 > recoveredValue42 ? 1 : recoveredValue874 == recoveredValue42 ? 0 : -1);
                                                if (recoveredValue875 <= 0) {
                                                   int recoveredValue876 = recoveredValue860 + (-1);
                                                   int recoveredValue877 = (int)(recoveredValue876);
                                                   double recoveredValue878 = (double)(recoveredValue861);
                                                   int recoveredValue879 = (int)(recoveredValue862);
                                                   int recoveredValue880 = (int)(recoveredValue51);
                                                   recoveredValue860 = recoveredValue877;
                                                   recoveredValue861 = recoveredValue878;
                                                   recoveredValue862 = recoveredValue879;
                                                   recoveredValue863 = recoveredValue880;
                                                   continue looprecoveredValue864;
                                                } else {
                                                   com.spire.presentation.packages.sprsuja recoveredValue881 = recoveredValue3[recoveredValue860];
                                                   float recoveredValue882 = ((com.spire.presentation.packages.sprsuja)(recoveredValue881)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue883 = (double)(recoveredValue882);
                                                   double recoveredValue884 = (recoveredValue883 - recoveredValue138);
                                                   double recoveredValue885 = recoveredValue884;
                                                   com.spire.presentation.packages.sprsuja recoveredValue886 = recoveredValue3[recoveredValue860];
                                                   float recoveredValue887 = ((com.spire.presentation.packages.sprsuja)(recoveredValue886)).spr_u3181_();
                                                   double recoveredValue888 = (double)(recoveredValue887);
                                                   double recoveredValue889 = (recoveredValue888 - recoveredValue142);
                                                   double recoveredValue890 = recoveredValue889;
                                                   int recoveredValue891 = (recoveredValue860 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue892 = recoveredValue3[recoveredValue891];
                                                   float recoveredValue893 = ((com.spire.presentation.packages.sprsuja)(recoveredValue892)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue894 = (double)(recoveredValue893);
                                                   double recoveredValue895 = (recoveredValue894 - recoveredValue138);
                                                   double recoveredValue896 = (recoveredValue895 - recoveredValue885);
                                                   double recoveredValue897 = recoveredValue896;
                                                   int recoveredValue898 = (recoveredValue860 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue899 = recoveredValue3[recoveredValue898];
                                                   float recoveredValue900 = ((com.spire.presentation.packages.sprsuja)(recoveredValue899)).spr_u3181_();
                                                   double recoveredValue901 = (double)(recoveredValue900);
                                                   double recoveredValue902 = (recoveredValue901 - recoveredValue142);
                                                   double recoveredValue903 = (recoveredValue902 - recoveredValue890);
                                                   double recoveredValue904 = recoveredValue903;
                                                   double recoveredValue905 = (recoveredValue897 + recoveredValue904);
                                                   double recoveredValue906 = (2.0D * recoveredValue905);
                                                   double recoveredValue907 = recoveredValue906;
                                                   double recoveredValue908 = (recoveredValue897 * recoveredValue897);
                                                   double recoveredValue909 = (recoveredValue904 * recoveredValue904);
                                                   double recoveredValue910 = (recoveredValue908 + recoveredValue909);
                                                   double recoveredValue911 = recoveredValue910;
                                                   double recoveredValue912 = (recoveredValue907 * recoveredValue907);
                                                   double recoveredValue913 = (4.0D * recoveredValue911);
                                                   double recoveredValue914 = (recoveredValue885 * recoveredValue885);
                                                   double recoveredValue915 = (recoveredValue890 * recoveredValue890);
                                                   double recoveredValue916 = (recoveredValue914 + recoveredValue915);
                                                   double recoveredValue917 = (double)(recoveredValue42);
                                                   double recoveredValue918 = (recoveredValue916 - recoveredValue917);
                                                   double recoveredValue919 = (recoveredValue913 * recoveredValue918);
                                                   double recoveredValue920 = (recoveredValue912 - recoveredValue919);
                                                   double recoveredValue921 = recoveredValue920;
                                                   double recoveredValue922 = java.lang.Math.sqrt((double)(recoveredValue920));
                                                   double recoveredValue923 = recoveredValue922;
                                                   double recoveredValue924 = -(recoveredValue907);
                                                   double recoveredValue925 = (recoveredValue924 - recoveredValue923);
                                                   double recoveredValue926 = (recoveredValue925 / 2.0D);
                                                   double recoveredValue927 = (recoveredValue926 / recoveredValue911);
                                                   double recoveredValue928 = recoveredValue927;
                                                   double recoveredValue929 = -(recoveredValue907);
                                                   double recoveredValue930 = (recoveredValue929 + recoveredValue923);
                                                   double recoveredValue931 = (recoveredValue930 / 2.0D);
                                                   double recoveredValue932 = (recoveredValue931 / recoveredValue911);
                                                   double recoveredValue933 = recoveredValue932;
                                                   int recoveredValue934 = (recoveredValue928 > 0.0D ? 1 : recoveredValue928 == 0.0D ? 0 : -1);
                                                   double recoveredValue940;
                                                   joinrecoveredValue935: {
                                             if (recoveredValue934 < 0) {
                                                      recoveredValue940 = (double)(recoveredValue933);
                                                      break joinrecoveredValue935;
                                                   } else {
                                                      int recoveredValue937 = (recoveredValue928 < 1.0D ? -1 : recoveredValue928 == 1.0D ? 0 : 1);
                                                      if (recoveredValue937 > 0) {
                                                         recoveredValue940 = (double)(recoveredValue933);
                                                         break joinrecoveredValue935;
                                                      } else {
                                                         recoveredValue940 = (double)(recoveredValue928);
                                                         break joinrecoveredValue935;
                                                      }
                                                   }
                                                   }
                                                   double recoveredValue941 = recoveredValue940;
                                                   int recoveredValue942 = 1;
                                                   int recoveredValue943 = (int)(recoveredValue860);
                                                   double recoveredValue944 = (double)(recoveredValue941);
                                                   int recoveredValue945 = (int)(recoveredValue942);
                                                   int recoveredValue946 = (int)(recoveredValue51);
                                                   recoveredValue860 = recoveredValue943;
                                                   recoveredValue861 = recoveredValue944;
                                                   recoveredValue862 = recoveredValue945;
                                                   recoveredValue863 = recoveredValue946;
                                                   continue looprecoveredValue864;
                                                }
                                                }
                                                case 2: {
                                                int recoveredValue947 = (int)(recoveredValue860);
                                                double recoveredValue948 = (double)(recoveredValue861);
                                                int recoveredValue949 = (int)(recoveredValue862);
                                                com.spire.presentation.packages.sprsuja[] recoveredValue950 = (com.spire.presentation.packages.sprsuja[])(recoveredValue3);
                                                looprecoveredValue951: while (true) {
                                                   com.spire.presentation.packages.sprsuja recoveredValue952 = recoveredValue950[recoveredValue123];
                                                   int recoveredValue953 = (recoveredValue947 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue954 = recoveredValue3[recoveredValue953];
                                                   float recoveredValue955 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue952), (com.spire.presentation.packages.sprsuja)(recoveredValue954));
                                                   int recoveredValue956 = (recoveredValue955 > recoveredValue42 ? 1 : recoveredValue955 == recoveredValue42 ? 0 : -1);
                                                   if (recoveredValue956 > 0) {
                                                      com.spire.presentation.packages.sprsuja recoveredValue957 = recoveredValue3[recoveredValue947];
                                                      float recoveredValue958 = ((com.spire.presentation.packages.sprsuja)(recoveredValue957)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue959 = (double)(recoveredValue958);
                                                      double recoveredValue960 = (recoveredValue959 - recoveredValue138);
                                                      double recoveredValue961 = recoveredValue960;
                                                      com.spire.presentation.packages.sprsuja recoveredValue962 = recoveredValue3[recoveredValue947];
                                                      float recoveredValue963 = ((com.spire.presentation.packages.sprsuja)(recoveredValue962)).spr_u3181_();
                                                      double recoveredValue964 = (double)(recoveredValue963);
                                                      double recoveredValue965 = (recoveredValue964 - recoveredValue142);
                                                      double recoveredValue966 = recoveredValue965;
                                                      int recoveredValue967 = (recoveredValue947 - 1);
                                                      com.spire.presentation.packages.sprsuja recoveredValue968 = recoveredValue3[recoveredValue967];
                                                      float recoveredValue969 = ((com.spire.presentation.packages.sprsuja)(recoveredValue968)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue970 = (double)(recoveredValue969);
                                                      double recoveredValue971 = (recoveredValue970 - recoveredValue138);
                                                      double recoveredValue972 = recoveredValue971;
                                                      int recoveredValue973 = (recoveredValue947 - 1);
                                                      com.spire.presentation.packages.sprsuja recoveredValue974 = recoveredValue3[recoveredValue973];
                                                      float recoveredValue975 = ((com.spire.presentation.packages.sprsuja)(recoveredValue974)).spr_u3181_();
                                                      double recoveredValue976 = (double)(recoveredValue975);
                                                      double recoveredValue977 = (recoveredValue976 - recoveredValue142);
                                                      double recoveredValue978 = recoveredValue977;
                                                      int recoveredValue979 = (recoveredValue947 - 2);
                                                      com.spire.presentation.packages.sprsuja recoveredValue980 = recoveredValue3[recoveredValue979];
                                                      float recoveredValue981 = ((com.spire.presentation.packages.sprsuja)(recoveredValue980)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue982 = (double)(recoveredValue981);
                                                      double recoveredValue983 = (recoveredValue982 - recoveredValue138);
                                                      double recoveredValue984 = recoveredValue983;
                                                      int recoveredValue985 = (recoveredValue947 - 2);
                                                      com.spire.presentation.packages.sprsuja recoveredValue986 = recoveredValue3[recoveredValue985];
                                                      float recoveredValue987 = ((com.spire.presentation.packages.sprsuja)(recoveredValue986)).spr_u3181_();
                                                      double recoveredValue988 = (double)(recoveredValue987);
                                                      double recoveredValue989 = (recoveredValue988 - recoveredValue142);
                                                      double recoveredValue990 = recoveredValue989;
                                                      double recoveredValue991 = (2.0D * recoveredValue972);
                                                      double recoveredValue992 = (recoveredValue961 - recoveredValue991);
                                                      double recoveredValue993 = (recoveredValue992 + recoveredValue984);
                                                      double recoveredValue994 = recoveredValue993;
                                                      double recoveredValue995 = (recoveredValue972 - recoveredValue961);
                                                      double recoveredValue996 = (2.0D * recoveredValue995);
                                                      double recoveredValue997 = recoveredValue996;
                                                      double recoveredValue998 = recoveredValue961;
                                                      double recoveredValue999 = (2.0D * recoveredValue978);
                                                      double recoveredValue1000 = (recoveredValue966 - recoveredValue999);
                                                      double recoveredValue1001 = (recoveredValue1000 + recoveredValue990);
                                                      double recoveredValue1002 = recoveredValue1001;
                                                      double recoveredValue1003 = (recoveredValue978 - recoveredValue966);
                                                      double recoveredValue1004 = (2.0D * recoveredValue1003);
                                                      double recoveredValue1005 = recoveredValue1004;
                                                      double recoveredValue1006 = recoveredValue966;
                                                      double[] recoveredValue1007 = new double[5];
                                                      double recoveredValue1008 = (recoveredValue998 * recoveredValue998);
                                                      double recoveredValue1009 = (recoveredValue1006 * recoveredValue1006);
                                                      double recoveredValue1010 = (recoveredValue1008 + recoveredValue1009);
                                                      double recoveredValue1011 = (double)(recoveredValue42);
                                                      double recoveredValue1012 = (recoveredValue1010 - recoveredValue1011);
                                                      recoveredValue1007[0] = recoveredValue1012;
                                                      double recoveredValue1013 = (recoveredValue998 * recoveredValue997);
                                                      double recoveredValue1014 = (recoveredValue1006 * recoveredValue1005);
                                                      double recoveredValue1015 = (recoveredValue1013 + recoveredValue1014);
                                                      double recoveredValue1016 = (2.0D * recoveredValue1015);
                                                      recoveredValue1007[1] = recoveredValue1016;
                                                      double recoveredValue1017 = (recoveredValue997 * recoveredValue997);
                                                      double recoveredValue1018 = (recoveredValue998 * recoveredValue994);
                                                      double recoveredValue1019 = (recoveredValue1006 * recoveredValue1005);
                                                      double recoveredValue1020 = (recoveredValue1018 + recoveredValue1019);
                                                      double recoveredValue1021 = (2.0D * recoveredValue1020);
                                                      double recoveredValue1022 = (recoveredValue1017 + recoveredValue1021);
                                                      double recoveredValue1023 = (recoveredValue1005 * recoveredValue1005);
                                                      double recoveredValue1024 = (recoveredValue1022 + recoveredValue1023);
                                                      recoveredValue1007[2] = recoveredValue1024;
                                                      double recoveredValue1025 = (recoveredValue994 * recoveredValue997);
                                                      double recoveredValue1026 = (recoveredValue1002 * recoveredValue1005);
                                                      double recoveredValue1027 = (recoveredValue1025 + recoveredValue1026);
                                                      double recoveredValue1028 = (2.0D * recoveredValue1027);
                                                      recoveredValue1007[3] = recoveredValue1028;
                                                      double recoveredValue1029 = (recoveredValue994 * recoveredValue994);
                                                      double recoveredValue1030 = (recoveredValue1002 * recoveredValue1002);
                                                      double recoveredValue1031 = (recoveredValue1029 + recoveredValue1030);
                                                      recoveredValue1007[4] = recoveredValue1031;
                                                      double[] recoveredValue1032 = recoveredValue1007;
                                                      double[] recoveredValue1033 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue1007), (double)(0.0D), (double)(1.0D));
                                                      double[] recoveredValue1034 = recoveredValue1033;
                                                      int recoveredValue1035 = recoveredValue1033.length;
                                                      if (recoveredValue1035 <= 0) {
                                                         int recoveredValue1036 = recoveredValue947 + (-2);
                                                         int recoveredValue1037 = (int)(recoveredValue1036);
                                                         double recoveredValue1038 = (double)(recoveredValue948);
                                                         int recoveredValue1039 = (int)(recoveredValue949);
                                                         recoveredValue856 = recoveredValue1037;
                                                         recoveredValue857 = recoveredValue1038;
                                                         recoveredValue858 = recoveredValue1039;
                                                         continue looprecoveredValue859;
                                                      } else {
                                                         double recoveredValue1040 = recoveredValue1034[0];
                                                         double recoveredValue1041 = recoveredValue1040;
                                                         int recoveredValue1042 = 1;
                                                         int recoveredValue1043 = (int)(recoveredValue947);
                                                         double recoveredValue1044 = (double)(recoveredValue1041);
                                                         int recoveredValue1045 = (int)(recoveredValue1042);
                                                         recoveredValue856 = recoveredValue1043;
                                                         recoveredValue857 = recoveredValue1044;
                                                         recoveredValue858 = recoveredValue1045;
                                                         continue looprecoveredValue859;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprsuja recoveredValue1046 = recoveredValue3[recoveredValue123];
                                                      int recoveredValue1047 = (recoveredValue947 - 2);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1048 = recoveredValue3[recoveredValue1047];
                                                      float recoveredValue1049 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue1046), (com.spire.presentation.packages.sprsuja)(recoveredValue1048));
                                                      int recoveredValue1050 = (recoveredValue1049 > recoveredValue42 ? 1 : recoveredValue1049 == recoveredValue42 ? 0 : -1);
                                                      if (recoveredValue1050 <= 0) {
                                                         int recoveredValue1051 = recoveredValue947 + (-2);
                                                         int recoveredValue1052 = (int)(recoveredValue1051);
                                                         double recoveredValue1053 = (double)(recoveredValue948);
                                                         int recoveredValue1054 = (int)(recoveredValue949);
                                                         int recoveredValue1055 = (int)(recoveredValue51);
                                                         recoveredValue860 = recoveredValue1052;
                                                         recoveredValue861 = recoveredValue1053;
                                                         recoveredValue862 = recoveredValue1054;
                                                         recoveredValue863 = recoveredValue1055;
                                                         continue looprecoveredValue864;
                                                      } else {
                                                         com.spire.presentation.packages.sprsuja recoveredValue1056 = recoveredValue3[recoveredValue947];
                                                         float recoveredValue1057 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1056)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1058 = (double)(recoveredValue1057);
                                                         double recoveredValue1059 = (recoveredValue1058 - recoveredValue138);
                                                         double recoveredValue1060 = recoveredValue1059;
                                                         com.spire.presentation.packages.sprsuja recoveredValue1061 = recoveredValue3[recoveredValue947];
                                                         float recoveredValue1062 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1061)).spr_u3181_();
                                                         double recoveredValue1063 = (double)(recoveredValue1062);
                                                         double recoveredValue1064 = (recoveredValue1063 - recoveredValue142);
                                                         double recoveredValue1065 = recoveredValue1064;
                                                         int recoveredValue1066 = (recoveredValue947 - 1);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1067 = recoveredValue3[recoveredValue1066];
                                                         float recoveredValue1068 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1067)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1069 = (double)(recoveredValue1068);
                                                         double recoveredValue1070 = (recoveredValue1069 - recoveredValue138);
                                                         double recoveredValue1071 = recoveredValue1070;
                                                         int recoveredValue1072 = (recoveredValue947 - 1);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1073 = recoveredValue3[recoveredValue1072];
                                                         float recoveredValue1074 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1073)).spr_u3181_();
                                                         double recoveredValue1075 = (double)(recoveredValue1074);
                                                         double recoveredValue1076 = (recoveredValue1075 - recoveredValue142);
                                                         double recoveredValue1077 = recoveredValue1076;
                                                         int recoveredValue1078 = (recoveredValue947 - 2);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1079 = recoveredValue3[recoveredValue1078];
                                                         float recoveredValue1080 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1079)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1081 = (double)(recoveredValue1080);
                                                         double recoveredValue1082 = (recoveredValue1081 - recoveredValue138);
                                                         double recoveredValue1083 = recoveredValue1082;
                                                         int recoveredValue1084 = (recoveredValue947 - 2);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1085 = recoveredValue3[recoveredValue1084];
                                                         float recoveredValue1086 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1085)).spr_u3181_();
                                                         double recoveredValue1087 = (double)(recoveredValue1086);
                                                         double recoveredValue1088 = (recoveredValue1087 - recoveredValue142);
                                                         double recoveredValue1089 = recoveredValue1088;
                                                         double recoveredValue1090 = (2.0D * recoveredValue1071);
                                                         double recoveredValue1091 = (recoveredValue1060 - recoveredValue1090);
                                                         double recoveredValue1092 = (recoveredValue1091 + recoveredValue1083);
                                                         double recoveredValue1093 = recoveredValue1092;
                                                         double recoveredValue1094 = (recoveredValue1071 - recoveredValue1060);
                                                         double recoveredValue1095 = (2.0D * recoveredValue1094);
                                                         double recoveredValue1096 = recoveredValue1095;
                                                         double recoveredValue1097 = recoveredValue1060;
                                                         double recoveredValue1098 = (2.0D * recoveredValue1077);
                                                         double recoveredValue1099 = (recoveredValue1065 - recoveredValue1098);
                                                         double recoveredValue1100 = (recoveredValue1099 + recoveredValue1089);
                                                         double recoveredValue1101 = recoveredValue1100;
                                                         double recoveredValue1102 = (recoveredValue1077 - recoveredValue1065);
                                                         double recoveredValue1103 = (2.0D * recoveredValue1102);
                                                         double recoveredValue1104 = recoveredValue1103;
                                                         double recoveredValue1105 = recoveredValue1065;
                                                         double[] recoveredValue1106 = new double[5];
                                                         double recoveredValue1107 = (recoveredValue1097 * recoveredValue1097);
                                                         double recoveredValue1108 = (recoveredValue1105 * recoveredValue1105);
                                                         double recoveredValue1109 = (recoveredValue1107 + recoveredValue1108);
                                                         double recoveredValue1110 = (double)(recoveredValue42);
                                                         double recoveredValue1111 = (recoveredValue1109 - recoveredValue1110);
                                                         recoveredValue1106[0] = recoveredValue1111;
                                                         double recoveredValue1112 = (recoveredValue1097 * recoveredValue1096);
                                                         double recoveredValue1113 = (recoveredValue1105 * recoveredValue1104);
                                                         double recoveredValue1114 = (recoveredValue1112 + recoveredValue1113);
                                                         double recoveredValue1115 = (2.0D * recoveredValue1114);
                                                         recoveredValue1106[1] = recoveredValue1115;
                                                         double recoveredValue1116 = (recoveredValue1096 * recoveredValue1096);
                                                         double recoveredValue1117 = (recoveredValue1097 * recoveredValue1093);
                                                         double recoveredValue1118 = (recoveredValue1105 * recoveredValue1104);
                                                         double recoveredValue1119 = (recoveredValue1117 + recoveredValue1118);
                                                         double recoveredValue1120 = (2.0D * recoveredValue1119);
                                                         double recoveredValue1121 = (recoveredValue1116 + recoveredValue1120);
                                                         double recoveredValue1122 = (recoveredValue1104 * recoveredValue1104);
                                                         double recoveredValue1123 = (recoveredValue1121 + recoveredValue1122);
                                                         recoveredValue1106[2] = recoveredValue1123;
                                                         double recoveredValue1124 = (recoveredValue1093 * recoveredValue1096);
                                                         double recoveredValue1125 = (recoveredValue1101 * recoveredValue1104);
                                                         double recoveredValue1126 = (recoveredValue1124 + recoveredValue1125);
                                                         double recoveredValue1127 = (2.0D * recoveredValue1126);
                                                         recoveredValue1106[3] = recoveredValue1127;
                                                         double recoveredValue1128 = (recoveredValue1093 * recoveredValue1093);
                                                         double recoveredValue1129 = (recoveredValue1101 * recoveredValue1101);
                                                         double recoveredValue1130 = (recoveredValue1128 + recoveredValue1129);
                                                         recoveredValue1106[4] = recoveredValue1130;
                                                         double[] recoveredValue1131 = recoveredValue1106;
                                                         double[] recoveredValue1132 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue1106), (double)(0.0D), (double)(1.0D));
                                                         double[] recoveredValue1133 = recoveredValue1132;
                                                         int recoveredValue1134 = recoveredValue1132.length;
                                                         if (recoveredValue1134 <= 0) {
                                                            int recoveredValue1135 = recoveredValue947 + (-2);
                                                            int recoveredValue1136 = (int)(recoveredValue1135);
                                                            double recoveredValue1137 = (double)(recoveredValue948);
                                                            int recoveredValue1138 = (int)(recoveredValue949);
                                                            recoveredValue856 = recoveredValue1136;
                                                            recoveredValue857 = recoveredValue1137;
                                                            recoveredValue858 = recoveredValue1138;
                                                            continue looprecoveredValue859;
                                                         } else {
                                                            double recoveredValue1139 = recoveredValue1133[0];
                                                            double recoveredValue1140 = recoveredValue1139;
                                                            int recoveredValue1141 = 1;
                                                            int recoveredValue1142 = (int)(recoveredValue947);
                                                            double recoveredValue1143 = (double)(recoveredValue1140);
                                                            int recoveredValue1144 = (int)(recoveredValue1141);
                                                            recoveredValue856 = recoveredValue1142;
                                                            recoveredValue857 = recoveredValue1143;
                                                            recoveredValue858 = recoveredValue1144;
                                                            continue looprecoveredValue859;
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                                case 3: {
                                                com.spire.presentation.packages.sprsuja recoveredValue1145 = recoveredValue3[recoveredValue123];
                                                int recoveredValue1146 = (recoveredValue860 - 1);
                                                com.spire.presentation.packages.sprsuja recoveredValue1147 = recoveredValue3[recoveredValue1146];
                                                float recoveredValue1148 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue1145), (com.spire.presentation.packages.sprsuja)(recoveredValue1147));
                                                int recoveredValue1149 = (recoveredValue1148 > recoveredValue42 ? 1 : recoveredValue1148 == recoveredValue42 ? 0 : -1);
                                                if (recoveredValue1149 > 0) {
                                                   com.spire.presentation.packages.sprsuja recoveredValue1150 = recoveredValue3[recoveredValue860];
                                                   float recoveredValue1151 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1150)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue1152 = (double)(recoveredValue1151);
                                                   double recoveredValue1153 = (recoveredValue1152 - recoveredValue138);
                                                   double recoveredValue1154 = recoveredValue1153;
                                                   com.spire.presentation.packages.sprsuja recoveredValue1155 = recoveredValue3[recoveredValue860];
                                                   float recoveredValue1156 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1155)).spr_u3181_();
                                                   double recoveredValue1157 = (double)(recoveredValue1156);
                                                   double recoveredValue1158 = (recoveredValue1157 - recoveredValue142);
                                                   double recoveredValue1159 = recoveredValue1158;
                                                   int recoveredValue1160 = (recoveredValue860 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1161 = recoveredValue3[recoveredValue1160];
                                                   float recoveredValue1162 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1161)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue1163 = (double)(recoveredValue1162);
                                                   double recoveredValue1164 = (recoveredValue1163 - recoveredValue138);
                                                   double recoveredValue1165 = recoveredValue1164;
                                                   int recoveredValue1166 = (recoveredValue860 - 1);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1167 = recoveredValue3[recoveredValue1166];
                                                   float recoveredValue1168 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1167)).spr_u3181_();
                                                   double recoveredValue1169 = (double)(recoveredValue1168);
                                                   double recoveredValue1170 = (recoveredValue1169 - recoveredValue142);
                                                   double recoveredValue1171 = recoveredValue1170;
                                                   int recoveredValue1172 = (recoveredValue860 - 2);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1173 = recoveredValue3[recoveredValue1172];
                                                   float recoveredValue1174 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1173)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue1175 = (double)(recoveredValue1174);
                                                   double recoveredValue1176 = (recoveredValue1175 - recoveredValue138);
                                                   double recoveredValue1177 = recoveredValue1176;
                                                   int recoveredValue1178 = (recoveredValue860 - 2);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1179 = recoveredValue3[recoveredValue1178];
                                                   float recoveredValue1180 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1179)).spr_u3181_();
                                                   double recoveredValue1181 = (double)(recoveredValue1180);
                                                   double recoveredValue1182 = (recoveredValue1181 - recoveredValue142);
                                                   double recoveredValue1183 = recoveredValue1182;
                                                   int recoveredValue1184 = (recoveredValue860 - 3);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1185 = recoveredValue3[recoveredValue1184];
                                                   float recoveredValue1186 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1185)).spr_u2546__uFEFF__u2014_();
                                                   double recoveredValue1187 = (double)(recoveredValue1186);
                                                   double recoveredValue1188 = (recoveredValue1187 - recoveredValue138);
                                                   double recoveredValue1189 = recoveredValue1188;
                                                   int recoveredValue1190 = (recoveredValue860 - 3);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1191 = recoveredValue3[recoveredValue1190];
                                                   float recoveredValue1192 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1191)).spr_u3181_();
                                                   double recoveredValue1193 = (double)(recoveredValue1192);
                                                   double recoveredValue1194 = (recoveredValue1193 - recoveredValue142);
                                                   double recoveredValue1195 = recoveredValue1194;
                                                   double recoveredValue1196 = (3.0D * recoveredValue1177);
                                                   double recoveredValue1197 = (recoveredValue1189 - recoveredValue1196);
                                                   double recoveredValue1198 = (3.0D * recoveredValue1165);
                                                   double recoveredValue1199 = (recoveredValue1197 + recoveredValue1198);
                                                   double recoveredValue1200 = (recoveredValue1199 - recoveredValue1154);
                                                   double recoveredValue1201 = recoveredValue1200;
                                                   double recoveredValue1202 = (2.0D * recoveredValue1165);
                                                   double recoveredValue1203 = (recoveredValue1177 - recoveredValue1202);
                                                   double recoveredValue1204 = (recoveredValue1203 + recoveredValue1154);
                                                   double recoveredValue1205 = (3.0D * recoveredValue1204);
                                                   double recoveredValue1206 = recoveredValue1205;
                                                   double recoveredValue1207 = (recoveredValue1165 - recoveredValue1154);
                                                   double recoveredValue1208 = (3.0D * recoveredValue1207);
                                                   double recoveredValue1209 = recoveredValue1208;
                                                   double recoveredValue1210 = recoveredValue1154;
                                                   double recoveredValue1211 = (3.0D * recoveredValue1183);
                                                   double recoveredValue1212 = (recoveredValue1195 - recoveredValue1211);
                                                   double recoveredValue1213 = (3.0D * recoveredValue1171);
                                                   double recoveredValue1214 = (recoveredValue1212 + recoveredValue1213);
                                                   double recoveredValue1215 = (recoveredValue1214 - recoveredValue1159);
                                                   double recoveredValue1216 = recoveredValue1215;
                                                   double recoveredValue1217 = (2.0D * recoveredValue1171);
                                                   double recoveredValue1218 = (recoveredValue1183 - recoveredValue1217);
                                                   double recoveredValue1219 = (recoveredValue1218 + recoveredValue1159);
                                                   double recoveredValue1220 = (3.0D * recoveredValue1219);
                                                   double recoveredValue1221 = recoveredValue1220;
                                                   double recoveredValue1222 = (recoveredValue1171 - recoveredValue1159);
                                                   double recoveredValue1223 = (3.0D * recoveredValue1222);
                                                   double recoveredValue1224 = recoveredValue1223;
                                                   double recoveredValue1225 = recoveredValue1159;
                                                   double[] recoveredValue1226 = new double[7];
                                                   double recoveredValue1227 = (recoveredValue1210 * recoveredValue1210);
                                                   double recoveredValue1228 = (recoveredValue1225 * recoveredValue1225);
                                                   double recoveredValue1229 = (recoveredValue1227 + recoveredValue1228);
                                                   double recoveredValue1230 = (double)(recoveredValue42);
                                                   double recoveredValue1231 = (recoveredValue1229 - recoveredValue1230);
                                                   recoveredValue1226[0] = recoveredValue1231;
                                                   double recoveredValue1232 = (recoveredValue1210 * recoveredValue1209);
                                                   double recoveredValue1233 = (recoveredValue1225 * recoveredValue1224);
                                                   double recoveredValue1234 = (recoveredValue1232 + recoveredValue1233);
                                                   double recoveredValue1235 = (2.0D * recoveredValue1234);
                                                   recoveredValue1226[1] = recoveredValue1235;
                                                   double recoveredValue1236 = (recoveredValue1209 * recoveredValue1209);
                                                   double recoveredValue1237 = (recoveredValue1210 * recoveredValue1206);
                                                   double recoveredValue1238 = (recoveredValue1225 * recoveredValue1221);
                                                   double recoveredValue1239 = (recoveredValue1237 + recoveredValue1238);
                                                   double recoveredValue1240 = (2.0D * recoveredValue1239);
                                                   double recoveredValue1241 = (recoveredValue1236 + recoveredValue1240);
                                                   double recoveredValue1242 = (recoveredValue1224 * recoveredValue1224);
                                                   double recoveredValue1243 = (recoveredValue1241 + recoveredValue1242);
                                                   recoveredValue1226[2] = recoveredValue1243;
                                                   double recoveredValue1244 = (recoveredValue1201 * recoveredValue1210);
                                                   double recoveredValue1245 = (recoveredValue1209 * recoveredValue1206);
                                                   double recoveredValue1246 = (recoveredValue1244 + recoveredValue1245);
                                                   double recoveredValue1247 = (recoveredValue1216 * recoveredValue1225);
                                                   double recoveredValue1248 = (recoveredValue1246 + recoveredValue1247);
                                                   double recoveredValue1249 = (recoveredValue1224 * recoveredValue1221);
                                                   double recoveredValue1250 = (recoveredValue1248 + recoveredValue1249);
                                                   double recoveredValue1251 = (2.0D * recoveredValue1250);
                                                   recoveredValue1226[3] = recoveredValue1251;
                                                   double recoveredValue1252 = (recoveredValue1206 * recoveredValue1206);
                                                   double recoveredValue1253 = (recoveredValue1201 * recoveredValue1209);
                                                   double recoveredValue1254 = (recoveredValue1216 * recoveredValue1224);
                                                   double recoveredValue1255 = (recoveredValue1253 + recoveredValue1254);
                                                   double recoveredValue1256 = (2.0D * recoveredValue1255);
                                                   double recoveredValue1257 = (recoveredValue1252 + recoveredValue1256);
                                                   double recoveredValue1258 = (recoveredValue1221 * recoveredValue1221);
                                                   double recoveredValue1259 = (recoveredValue1257 + recoveredValue1258);
                                                   recoveredValue1226[4] = recoveredValue1259;
                                                   double recoveredValue1260 = (recoveredValue1201 * recoveredValue1206);
                                                   double recoveredValue1261 = (recoveredValue1216 * recoveredValue1221);
                                                   double recoveredValue1262 = (recoveredValue1260 + recoveredValue1261);
                                                   double recoveredValue1263 = (2.0D * recoveredValue1262);
                                                   recoveredValue1226[5] = recoveredValue1263;
                                                   double recoveredValue1264 = (recoveredValue1201 * recoveredValue1201);
                                                   double recoveredValue1265 = (recoveredValue1216 * recoveredValue1216);
                                                   double recoveredValue1266 = (recoveredValue1264 + recoveredValue1265);
                                                   recoveredValue1226[6] = recoveredValue1266;
                                                   double[] recoveredValue1267 = recoveredValue1226;
                                                   double[] recoveredValue1268 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue1226), (double)(0.0D), (double)(1.0D));
                                                   double[] recoveredValue1269 = recoveredValue1268;
                                                   int recoveredValue1270 = recoveredValue1268.length;
                                                   if (recoveredValue1270 <= 0) {
                                                      int recoveredValue1271 = recoveredValue860 + (-3);
                                                      int recoveredValue1272 = (int)(recoveredValue1271);
                                                      double recoveredValue1273 = (double)(recoveredValue861);
                                                      int recoveredValue1274 = (int)(recoveredValue862);
                                                      recoveredValue856 = recoveredValue1272;
                                                      recoveredValue857 = recoveredValue1273;
                                                      recoveredValue858 = recoveredValue1274;
                                                      continue looprecoveredValue859;
                                                   } else {
                                                      double recoveredValue1275 = recoveredValue1269[0];
                                                      double recoveredValue1276 = recoveredValue1275;
                                                      int recoveredValue1277 = 1;
                                                      int recoveredValue1278 = (int)(recoveredValue860);
                                                      double recoveredValue1279 = (double)(recoveredValue1276);
                                                      int recoveredValue1280 = (int)(recoveredValue1277);
                                                      recoveredValue856 = recoveredValue1278;
                                                      recoveredValue857 = recoveredValue1279;
                                                      recoveredValue858 = recoveredValue1280;
                                                      continue looprecoveredValue859;
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprsuja recoveredValue1281 = recoveredValue3[recoveredValue123];
                                                   int recoveredValue1282 = (recoveredValue860 - 2);
                                                   com.spire.presentation.packages.sprsuja recoveredValue1283 = recoveredValue3[recoveredValue1282];
                                                   float recoveredValue1284 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue1281), (com.spire.presentation.packages.sprsuja)(recoveredValue1283));
                                                   int recoveredValue1285 = (recoveredValue1284 > recoveredValue42 ? 1 : recoveredValue1284 == recoveredValue42 ? 0 : -1);
                                                   if (recoveredValue1285 > 0) {
                                                      com.spire.presentation.packages.sprsuja recoveredValue1286 = recoveredValue3[recoveredValue860];
                                                      float recoveredValue1287 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1286)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue1288 = (double)(recoveredValue1287);
                                                      double recoveredValue1289 = (recoveredValue1288 - recoveredValue138);
                                                      double recoveredValue1290 = recoveredValue1289;
                                                      com.spire.presentation.packages.sprsuja recoveredValue1291 = recoveredValue3[recoveredValue860];
                                                      float recoveredValue1292 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1291)).spr_u3181_();
                                                      double recoveredValue1293 = (double)(recoveredValue1292);
                                                      double recoveredValue1294 = (recoveredValue1293 - recoveredValue142);
                                                      double recoveredValue1295 = recoveredValue1294;
                                                      int recoveredValue1296 = (recoveredValue860 - 1);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1297 = recoveredValue3[recoveredValue1296];
                                                      float recoveredValue1298 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1297)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue1299 = (double)(recoveredValue1298);
                                                      double recoveredValue1300 = (recoveredValue1299 - recoveredValue138);
                                                      double recoveredValue1301 = recoveredValue1300;
                                                      int recoveredValue1302 = (recoveredValue860 - 1);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1303 = recoveredValue3[recoveredValue1302];
                                                      float recoveredValue1304 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1303)).spr_u3181_();
                                                      double recoveredValue1305 = (double)(recoveredValue1304);
                                                      double recoveredValue1306 = (recoveredValue1305 - recoveredValue142);
                                                      double recoveredValue1307 = recoveredValue1306;
                                                      int recoveredValue1308 = (recoveredValue860 - 2);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1309 = recoveredValue3[recoveredValue1308];
                                                      float recoveredValue1310 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1309)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue1311 = (double)(recoveredValue1310);
                                                      double recoveredValue1312 = (recoveredValue1311 - recoveredValue138);
                                                      double recoveredValue1313 = recoveredValue1312;
                                                      int recoveredValue1314 = (recoveredValue860 - 2);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1315 = recoveredValue3[recoveredValue1314];
                                                      float recoveredValue1316 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1315)).spr_u3181_();
                                                      double recoveredValue1317 = (double)(recoveredValue1316);
                                                      double recoveredValue1318 = (recoveredValue1317 - recoveredValue142);
                                                      double recoveredValue1319 = recoveredValue1318;
                                                      int recoveredValue1320 = (recoveredValue860 - 3);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1321 = recoveredValue3[recoveredValue1320];
                                                      float recoveredValue1322 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1321)).spr_u2546__uFEFF__u2014_();
                                                      double recoveredValue1323 = (double)(recoveredValue1322);
                                                      double recoveredValue1324 = (recoveredValue1323 - recoveredValue138);
                                                      double recoveredValue1325 = recoveredValue1324;
                                                      int recoveredValue1326 = (recoveredValue860 - 3);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1327 = recoveredValue3[recoveredValue1326];
                                                      float recoveredValue1328 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1327)).spr_u3181_();
                                                      double recoveredValue1329 = (double)(recoveredValue1328);
                                                      double recoveredValue1330 = (recoveredValue1329 - recoveredValue142);
                                                      double recoveredValue1331 = recoveredValue1330;
                                                      double recoveredValue1332 = (3.0D * recoveredValue1313);
                                                      double recoveredValue1333 = (recoveredValue1325 - recoveredValue1332);
                                                      double recoveredValue1334 = (3.0D * recoveredValue1301);
                                                      double recoveredValue1335 = (recoveredValue1333 + recoveredValue1334);
                                                      double recoveredValue1336 = (recoveredValue1335 - recoveredValue1290);
                                                      double recoveredValue1337 = recoveredValue1336;
                                                      double recoveredValue1338 = (2.0D * recoveredValue1301);
                                                      double recoveredValue1339 = (recoveredValue1313 - recoveredValue1338);
                                                      double recoveredValue1340 = (recoveredValue1339 + recoveredValue1290);
                                                      double recoveredValue1341 = (3.0D * recoveredValue1340);
                                                      double recoveredValue1342 = recoveredValue1341;
                                                      double recoveredValue1343 = (recoveredValue1301 - recoveredValue1290);
                                                      double recoveredValue1344 = (3.0D * recoveredValue1343);
                                                      double recoveredValue1345 = recoveredValue1344;
                                                      double recoveredValue1346 = recoveredValue1290;
                                                      double recoveredValue1347 = (3.0D * recoveredValue1319);
                                                      double recoveredValue1348 = (recoveredValue1331 - recoveredValue1347);
                                                      double recoveredValue1349 = (3.0D * recoveredValue1307);
                                                      double recoveredValue1350 = (recoveredValue1348 + recoveredValue1349);
                                                      double recoveredValue1351 = (recoveredValue1350 - recoveredValue1295);
                                                      double recoveredValue1352 = recoveredValue1351;
                                                      double recoveredValue1353 = (2.0D * recoveredValue1307);
                                                      double recoveredValue1354 = (recoveredValue1319 - recoveredValue1353);
                                                      double recoveredValue1355 = (recoveredValue1354 + recoveredValue1295);
                                                      double recoveredValue1356 = (3.0D * recoveredValue1355);
                                                      double recoveredValue1357 = recoveredValue1356;
                                                      double recoveredValue1358 = (recoveredValue1307 - recoveredValue1295);
                                                      double recoveredValue1359 = (3.0D * recoveredValue1358);
                                                      double recoveredValue1360 = recoveredValue1359;
                                                      double recoveredValue1361 = recoveredValue1295;
                                                      double[] recoveredValue1362 = new double[7];
                                                      double recoveredValue1363 = (recoveredValue1346 * recoveredValue1346);
                                                      double recoveredValue1364 = (recoveredValue1361 * recoveredValue1361);
                                                      double recoveredValue1365 = (recoveredValue1363 + recoveredValue1364);
                                                      double recoveredValue1366 = (double)(recoveredValue42);
                                                      double recoveredValue1367 = (recoveredValue1365 - recoveredValue1366);
                                                      recoveredValue1362[0] = recoveredValue1367;
                                                      double recoveredValue1368 = (recoveredValue1346 * recoveredValue1345);
                                                      double recoveredValue1369 = (recoveredValue1361 * recoveredValue1360);
                                                      double recoveredValue1370 = (recoveredValue1368 + recoveredValue1369);
                                                      double recoveredValue1371 = (2.0D * recoveredValue1370);
                                                      recoveredValue1362[1] = recoveredValue1371;
                                                      double recoveredValue1372 = (recoveredValue1345 * recoveredValue1345);
                                                      double recoveredValue1373 = (recoveredValue1346 * recoveredValue1342);
                                                      double recoveredValue1374 = (recoveredValue1361 * recoveredValue1357);
                                                      double recoveredValue1375 = (recoveredValue1373 + recoveredValue1374);
                                                      double recoveredValue1376 = (2.0D * recoveredValue1375);
                                                      double recoveredValue1377 = (recoveredValue1372 + recoveredValue1376);
                                                      double recoveredValue1378 = (recoveredValue1360 * recoveredValue1360);
                                                      double recoveredValue1379 = (recoveredValue1377 + recoveredValue1378);
                                                      recoveredValue1362[2] = recoveredValue1379;
                                                      double recoveredValue1380 = (recoveredValue1337 * recoveredValue1346);
                                                      double recoveredValue1381 = (recoveredValue1345 * recoveredValue1342);
                                                      double recoveredValue1382 = (recoveredValue1380 + recoveredValue1381);
                                                      double recoveredValue1383 = (recoveredValue1352 * recoveredValue1361);
                                                      double recoveredValue1384 = (recoveredValue1382 + recoveredValue1383);
                                                      double recoveredValue1385 = (recoveredValue1360 * recoveredValue1357);
                                                      double recoveredValue1386 = (recoveredValue1384 + recoveredValue1385);
                                                      double recoveredValue1387 = (2.0D * recoveredValue1386);
                                                      recoveredValue1362[3] = recoveredValue1387;
                                                      double recoveredValue1388 = (recoveredValue1342 * recoveredValue1342);
                                                      double recoveredValue1389 = (recoveredValue1337 * recoveredValue1345);
                                                      double recoveredValue1390 = (recoveredValue1352 * recoveredValue1360);
                                                      double recoveredValue1391 = (recoveredValue1389 + recoveredValue1390);
                                                      double recoveredValue1392 = (2.0D * recoveredValue1391);
                                                      double recoveredValue1393 = (recoveredValue1388 + recoveredValue1392);
                                                      double recoveredValue1394 = (recoveredValue1357 * recoveredValue1357);
                                                      double recoveredValue1395 = (recoveredValue1393 + recoveredValue1394);
                                                      recoveredValue1362[4] = recoveredValue1395;
                                                      double recoveredValue1396 = (recoveredValue1337 * recoveredValue1342);
                                                      double recoveredValue1397 = (recoveredValue1352 * recoveredValue1357);
                                                      double recoveredValue1398 = (recoveredValue1396 + recoveredValue1397);
                                                      double recoveredValue1399 = (2.0D * recoveredValue1398);
                                                      recoveredValue1362[5] = recoveredValue1399;
                                                      double recoveredValue1400 = (recoveredValue1337 * recoveredValue1337);
                                                      double recoveredValue1401 = (recoveredValue1352 * recoveredValue1352);
                                                      double recoveredValue1402 = (recoveredValue1400 + recoveredValue1401);
                                                      recoveredValue1362[6] = recoveredValue1402;
                                                      double[] recoveredValue1403 = recoveredValue1362;
                                                      double[] recoveredValue1404 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue1362), (double)(0.0D), (double)(1.0D));
                                                      double[] recoveredValue1405 = recoveredValue1404;
                                                      int recoveredValue1406 = recoveredValue1404.length;
                                                      if (recoveredValue1406 <= 0) {
                                                         int recoveredValue1407 = recoveredValue860 + (-3);
                                                         int recoveredValue1408 = (int)(recoveredValue1407);
                                                         double recoveredValue1409 = (double)(recoveredValue861);
                                                         int recoveredValue1410 = (int)(recoveredValue862);
                                                         recoveredValue856 = recoveredValue1408;
                                                         recoveredValue857 = recoveredValue1409;
                                                         recoveredValue858 = recoveredValue1410;
                                                         continue looprecoveredValue859;
                                                      } else {
                                                         double recoveredValue1411 = recoveredValue1405[0];
                                                         double recoveredValue1412 = recoveredValue1411;
                                                         int recoveredValue1413 = 1;
                                                         int recoveredValue1414 = (int)(recoveredValue860);
                                                         double recoveredValue1415 = (double)(recoveredValue1412);
                                                         int recoveredValue1416 = (int)(recoveredValue1413);
                                                         recoveredValue856 = recoveredValue1414;
                                                         recoveredValue857 = recoveredValue1415;
                                                         recoveredValue858 = recoveredValue1416;
                                                         continue looprecoveredValue859;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprsuja recoveredValue1417 = recoveredValue3[recoveredValue123];
                                                      int recoveredValue1418 = (recoveredValue860 - 3);
                                                      com.spire.presentation.packages.sprsuja recoveredValue1419 = recoveredValue3[recoveredValue1418];
                                                      float recoveredValue1420 = com.spire.presentation.packages.sprdnaa.spr_u2531__u25A5_((com.spire.presentation.packages.sprsuja)(recoveredValue1417), (com.spire.presentation.packages.sprsuja)(recoveredValue1419));
                                                      int recoveredValue1421 = (recoveredValue1420 > recoveredValue42 ? 1 : recoveredValue1420 == recoveredValue42 ? 0 : -1);
                                                      if (recoveredValue1421 <= 0) {
                                                         int recoveredValue1422 = recoveredValue860 + (-3);
                                                         int recoveredValue1423 = (int)(recoveredValue1422);
                                                         double recoveredValue1424 = (double)(recoveredValue861);
                                                         int recoveredValue1425 = (int)(recoveredValue862);
                                                         int recoveredValue1426 = (int)(recoveredValue51);
                                                         recoveredValue860 = recoveredValue1423;
                                                         recoveredValue861 = recoveredValue1424;
                                                         recoveredValue862 = recoveredValue1425;
                                                         recoveredValue863 = recoveredValue1426;
                                                         continue looprecoveredValue864;
                                                      } else {
                                                         com.spire.presentation.packages.sprsuja recoveredValue1427 = recoveredValue3[recoveredValue860];
                                                         float recoveredValue1428 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1427)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1429 = (double)(recoveredValue1428);
                                                         double recoveredValue1430 = (recoveredValue1429 - recoveredValue138);
                                                         double recoveredValue1431 = recoveredValue1430;
                                                         com.spire.presentation.packages.sprsuja recoveredValue1432 = recoveredValue3[recoveredValue860];
                                                         float recoveredValue1433 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1432)).spr_u3181_();
                                                         double recoveredValue1434 = (double)(recoveredValue1433);
                                                         double recoveredValue1435 = (recoveredValue1434 - recoveredValue142);
                                                         double recoveredValue1436 = recoveredValue1435;
                                                         int recoveredValue1437 = (recoveredValue860 - 1);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1438 = recoveredValue3[recoveredValue1437];
                                                         float recoveredValue1439 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1438)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1440 = (double)(recoveredValue1439);
                                                         double recoveredValue1441 = (recoveredValue1440 - recoveredValue138);
                                                         double recoveredValue1442 = recoveredValue1441;
                                                         int recoveredValue1443 = (recoveredValue860 - 1);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1444 = recoveredValue3[recoveredValue1443];
                                                         float recoveredValue1445 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1444)).spr_u3181_();
                                                         double recoveredValue1446 = (double)(recoveredValue1445);
                                                         double recoveredValue1447 = (recoveredValue1446 - recoveredValue142);
                                                         double recoveredValue1448 = recoveredValue1447;
                                                         int recoveredValue1449 = (recoveredValue860 - 2);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1450 = recoveredValue3[recoveredValue1449];
                                                         float recoveredValue1451 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1450)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1452 = (double)(recoveredValue1451);
                                                         double recoveredValue1453 = (recoveredValue1452 - recoveredValue138);
                                                         double recoveredValue1454 = recoveredValue1453;
                                                         int recoveredValue1455 = (recoveredValue860 - 2);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1456 = recoveredValue3[recoveredValue1455];
                                                         float recoveredValue1457 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1456)).spr_u3181_();
                                                         double recoveredValue1458 = (double)(recoveredValue1457);
                                                         double recoveredValue1459 = (recoveredValue1458 - recoveredValue142);
                                                         double recoveredValue1460 = recoveredValue1459;
                                                         int recoveredValue1461 = (recoveredValue860 - 3);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1462 = recoveredValue3[recoveredValue1461];
                                                         float recoveredValue1463 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1462)).spr_u2546__uFEFF__u2014_();
                                                         double recoveredValue1464 = (double)(recoveredValue1463);
                                                         double recoveredValue1465 = (recoveredValue1464 - recoveredValue138);
                                                         double recoveredValue1466 = recoveredValue1465;
                                                         int recoveredValue1467 = (recoveredValue860 - 3);
                                                         com.spire.presentation.packages.sprsuja recoveredValue1468 = recoveredValue3[recoveredValue1467];
                                                         float recoveredValue1469 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1468)).spr_u3181_();
                                                         double recoveredValue1470 = (double)(recoveredValue1469);
                                                         double recoveredValue1471 = (recoveredValue1470 - recoveredValue142);
                                                         double recoveredValue1472 = recoveredValue1471;
                                                         double recoveredValue1473 = (3.0D * recoveredValue1454);
                                                         double recoveredValue1474 = (recoveredValue1466 - recoveredValue1473);
                                                         double recoveredValue1475 = (3.0D * recoveredValue1442);
                                                         double recoveredValue1476 = (recoveredValue1474 + recoveredValue1475);
                                                         double recoveredValue1477 = (recoveredValue1476 - recoveredValue1431);
                                                         double recoveredValue1478 = recoveredValue1477;
                                                         double recoveredValue1479 = (2.0D * recoveredValue1442);
                                                         double recoveredValue1480 = (recoveredValue1454 - recoveredValue1479);
                                                         double recoveredValue1481 = (recoveredValue1480 + recoveredValue1431);
                                                         double recoveredValue1482 = (3.0D * recoveredValue1481);
                                                         double recoveredValue1483 = recoveredValue1482;
                                                         double recoveredValue1484 = (recoveredValue1442 - recoveredValue1431);
                                                         double recoveredValue1485 = (3.0D * recoveredValue1484);
                                                         double recoveredValue1486 = recoveredValue1485;
                                                         double recoveredValue1487 = recoveredValue1431;
                                                         double recoveredValue1488 = (3.0D * recoveredValue1460);
                                                         double recoveredValue1489 = (recoveredValue1472 - recoveredValue1488);
                                                         double recoveredValue1490 = (3.0D * recoveredValue1448);
                                                         double recoveredValue1491 = (recoveredValue1489 + recoveredValue1490);
                                                         double recoveredValue1492 = (recoveredValue1491 - recoveredValue1436);
                                                         double recoveredValue1493 = recoveredValue1492;
                                                         double recoveredValue1494 = (2.0D * recoveredValue1448);
                                                         double recoveredValue1495 = (recoveredValue1460 - recoveredValue1494);
                                                         double recoveredValue1496 = (recoveredValue1495 + recoveredValue1436);
                                                         double recoveredValue1497 = (3.0D * recoveredValue1496);
                                                         double recoveredValue1498 = recoveredValue1497;
                                                         double recoveredValue1499 = (recoveredValue1448 - recoveredValue1436);
                                                         double recoveredValue1500 = (3.0D * recoveredValue1499);
                                                         double recoveredValue1501 = recoveredValue1500;
                                                         double recoveredValue1502 = recoveredValue1436;
                                                         double[] recoveredValue1503 = new double[7];
                                                         double recoveredValue1504 = (recoveredValue1487 * recoveredValue1487);
                                                         double recoveredValue1505 = (recoveredValue1502 * recoveredValue1502);
                                                         double recoveredValue1506 = (recoveredValue1504 + recoveredValue1505);
                                                         double recoveredValue1507 = (double)(recoveredValue42);
                                                         double recoveredValue1508 = (recoveredValue1506 - recoveredValue1507);
                                                         recoveredValue1503[0] = recoveredValue1508;
                                                         double recoveredValue1509 = (recoveredValue1487 * recoveredValue1486);
                                                         double recoveredValue1510 = (recoveredValue1502 * recoveredValue1501);
                                                         double recoveredValue1511 = (recoveredValue1509 + recoveredValue1510);
                                                         double recoveredValue1512 = (2.0D * recoveredValue1511);
                                                         recoveredValue1503[1] = recoveredValue1512;
                                                         double recoveredValue1513 = (recoveredValue1486 * recoveredValue1486);
                                                         double recoveredValue1514 = (recoveredValue1487 * recoveredValue1483);
                                                         double recoveredValue1515 = (recoveredValue1502 * recoveredValue1498);
                                                         double recoveredValue1516 = (recoveredValue1514 + recoveredValue1515);
                                                         double recoveredValue1517 = (2.0D * recoveredValue1516);
                                                         double recoveredValue1518 = (recoveredValue1513 + recoveredValue1517);
                                                         double recoveredValue1519 = (recoveredValue1501 * recoveredValue1501);
                                                         double recoveredValue1520 = (recoveredValue1518 + recoveredValue1519);
                                                         recoveredValue1503[2] = recoveredValue1520;
                                                         double recoveredValue1521 = (recoveredValue1478 * recoveredValue1487);
                                                         double recoveredValue1522 = (recoveredValue1486 * recoveredValue1483);
                                                         double recoveredValue1523 = (recoveredValue1521 + recoveredValue1522);
                                                         double recoveredValue1524 = (recoveredValue1493 * recoveredValue1502);
                                                         double recoveredValue1525 = (recoveredValue1523 + recoveredValue1524);
                                                         double recoveredValue1526 = (recoveredValue1501 * recoveredValue1498);
                                                         double recoveredValue1527 = (recoveredValue1525 + recoveredValue1526);
                                                         double recoveredValue1528 = (2.0D * recoveredValue1527);
                                                         recoveredValue1503[3] = recoveredValue1528;
                                                         double recoveredValue1529 = (recoveredValue1483 * recoveredValue1483);
                                                         double recoveredValue1530 = (recoveredValue1478 * recoveredValue1486);
                                                         double recoveredValue1531 = (recoveredValue1493 * recoveredValue1501);
                                                         double recoveredValue1532 = (recoveredValue1530 + recoveredValue1531);
                                                         double recoveredValue1533 = (2.0D * recoveredValue1532);
                                                         double recoveredValue1534 = (recoveredValue1529 + recoveredValue1533);
                                                         double recoveredValue1535 = (recoveredValue1498 * recoveredValue1498);
                                                         double recoveredValue1536 = (recoveredValue1534 + recoveredValue1535);
                                                         recoveredValue1503[4] = recoveredValue1536;
                                                         double recoveredValue1537 = (recoveredValue1478 * recoveredValue1483);
                                                         double recoveredValue1538 = (recoveredValue1493 * recoveredValue1498);
                                                         double recoveredValue1539 = (recoveredValue1537 + recoveredValue1538);
                                                         double recoveredValue1540 = (2.0D * recoveredValue1539);
                                                         recoveredValue1503[5] = recoveredValue1540;
                                                         double recoveredValue1541 = (recoveredValue1478 * recoveredValue1478);
                                                         double recoveredValue1542 = (recoveredValue1493 * recoveredValue1493);
                                                         double recoveredValue1543 = (recoveredValue1541 + recoveredValue1542);
                                                         recoveredValue1503[6] = recoveredValue1543;
                                                         double[] recoveredValue1544 = recoveredValue1503;
                                                         double[] recoveredValue1545 = com.spire.presentation.packages.spravaa.spr_u2242__u25A5_((double[])(recoveredValue1503), (double)(0.0D), (double)(1.0D));
                                                         double[] recoveredValue1546 = recoveredValue1545;
                                                         int recoveredValue1547 = recoveredValue1545.length;
                                                         if (recoveredValue1547 <= 0) {
                                                            int recoveredValue1548 = recoveredValue860 + (-3);
                                                            int recoveredValue1549 = (int)(recoveredValue1548);
                                                            double recoveredValue1550 = (double)(recoveredValue861);
                                                            int recoveredValue1551 = (int)(recoveredValue862);
                                                            recoveredValue856 = recoveredValue1549;
                                                            recoveredValue857 = recoveredValue1550;
                                                            recoveredValue858 = recoveredValue1551;
                                                            continue looprecoveredValue859;
                                                         } else {
                                                            double recoveredValue1552 = recoveredValue1546[0];
                                                            double recoveredValue1553 = recoveredValue1552;
                                                            int recoveredValue1554 = 1;
                                                            int recoveredValue1555 = (int)(recoveredValue860);
                                                            double recoveredValue1556 = (double)(recoveredValue1553);
                                                            int recoveredValue1557 = (int)(recoveredValue1554);
                                                            recoveredValue856 = recoveredValue1555;
                                                            recoveredValue857 = recoveredValue1556;
                                                            recoveredValue858 = recoveredValue1557;
                                                            continue looprecoveredValue859;
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       if (recoveredValue860 < recoveredValue154) {
                                          byte[] recoveredValue1558 = new byte[4];
                                          recoveredValue1558[0] = (byte)(0);
                                          recoveredValue1558[1] = (byte)(1);
                                          recoveredValue1558[2] = (byte)(1);
                                          recoveredValue1558[3] = (byte)(1);
                                          byte[] recoveredValue1559 = recoveredValue1558;
                                          com.spire.presentation.packages.sprsuja[] recoveredValue1560 = new com.spire.presentation.packages.sprsuja[4];
                                          com.spire.presentation.packages.sprsuja[] recoveredValue1561 = recoveredValue1560;
                                          int recoveredValue1562 = (recoveredValue155 > 0.0D ? 1 : recoveredValue155 == 0.0D ? 0 : -1);
                                          joinrecoveredValue1563: {
                                    if (recoveredValue1562 < 0) {
                                             com.spire.presentation.packages.sprsuja recoveredValue1564 = recoveredValue3[recoveredValue123];
                                             float recoveredValue1565 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1564)).spr_u2546__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprsuja recoveredValue1566 = recoveredValue3[recoveredValue51];
                                             float recoveredValue1567 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1566)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue1568 = (recoveredValue1565 - recoveredValue1567);
                                             double recoveredValue1569 = (double)(recoveredValue1568);
                                             double recoveredValue1570 = recoveredValue1569;
                                             com.spire.presentation.packages.sprsuja recoveredValue1571 = recoveredValue3[recoveredValue123];
                                             float recoveredValue1572 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1571)).spr_u3181_();
                                             com.spire.presentation.packages.sprsuja recoveredValue1573 = recoveredValue3[recoveredValue51];
                                             float recoveredValue1574 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1573)).spr_u3181_();
                                             float recoveredValue1575 = (recoveredValue1572 - recoveredValue1574);
                                             double recoveredValue1576 = (double)(recoveredValue1575);
                                             double recoveredValue1577 = recoveredValue1576;
                                             double recoveredValue1578 = (recoveredValue1570 * recoveredValue1570);
                                             double recoveredValue1579 = (recoveredValue1577 * recoveredValue1577);
                                             double recoveredValue1580 = (recoveredValue1578 + recoveredValue1579);
                                             double recoveredValue1581 = java.lang.Math.sqrt((double)(recoveredValue1580));
                                             double recoveredValue1582 = recoveredValue1581;
                                             double recoveredValue1583 = (double)(recoveredValue33);
                                             double recoveredValue1584 = java.lang.Math.sqrt((double)(recoveredValue1583));
                                             double recoveredValue1585 = recoveredValue1584;
                                             com.spire.presentation.packages.sprsuja recoveredValue1601 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue51]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue1570 / recoveredValue1582)) * recoveredValue1585))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue51]))).spr_u3181_()))) + ((((recoveredValue1577 / recoveredValue1582)) * recoveredValue1585))))))));
                                             ((java.lang.Object[])(recoveredValue1561))[1] = recoveredValue1601;
                                             
                                             break joinrecoveredValue1563;
                                          } else {
                                             byte recoveredValue1603 = recoveredValue1[recoveredValue123];
                                             int recoveredValue1604 = (recoveredValue1603 & 255);
                                             int recoveredValue1605 = (recoveredValue1604 & 3);
                                             switch ((int)(recoveredValue1605)) {
                                                case 1: default: {
                                                com.spire.presentation.packages.sprsuja recoveredValue1631 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((1.0D - recoveredValue155)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((1.0D - recoveredValue155)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u3181_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue1561))[1] = recoveredValue1631;
                                                
                                                break joinrecoveredValue1563;
                                                }
                                                case 2: {
                                                double recoveredValue1634 = (double)(1.0D);
                                                loopExitrecoveredValue1633: {
                                          looprecoveredValue1635: while (true) {
                                                   double recoveredValue1636 = (recoveredValue1634 - recoveredValue155);
                                                   double recoveredValue1637 = recoveredValue1636;
                                                   double recoveredValue1638 = (recoveredValue155 * recoveredValue155);
                                                   double recoveredValue1639 = recoveredValue1638;
                                                   double recoveredValue1640 = (recoveredValue1637 * recoveredValue1637);
                                                   double recoveredValue1641 = recoveredValue1640;
                                                   double recoveredValue1642 = (recoveredValue155 * recoveredValue1637);
                                                   double recoveredValue1643 = recoveredValue1642;
                                                   com.spire.presentation.packages.sprsuja recoveredValue1681 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue1641 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue1643)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue1639 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 1))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue1641 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u3181_()))))) + ((((2.0D * recoveredValue1643)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u3181_()))))))) + ((recoveredValue1639 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 1))]))).spr_u3181_())))))))))));
                                                   ((java.lang.Object[])(recoveredValue1561))[1] = recoveredValue1681;
                                                   
                                                   break loopExitrecoveredValue1633;
                                                }
                                                }
                                                
                                                break joinrecoveredValue1563;
                                                }
                                                case 3: {
                                                double recoveredValue1684 = (1.0D - recoveredValue155);
                                                double recoveredValue1685 = recoveredValue1684;
                                                double recoveredValue1686 = (recoveredValue155 * recoveredValue155);
                                                double recoveredValue1687 = recoveredValue1686;
                                                double recoveredValue1688 = (recoveredValue1685 * recoveredValue1685);
                                                double recoveredValue1689 = recoveredValue1688;
                                                double recoveredValue1690 = (recoveredValue1687 * recoveredValue155);
                                                double recoveredValue1691 = recoveredValue1690;
                                                double recoveredValue1692 = (recoveredValue1689 * recoveredValue1685);
                                                double recoveredValue1693 = recoveredValue1692;
                                                com.spire.presentation.packages.sprsuja recoveredValue1749 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((((recoveredValue1693 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u2546__uFEFF__u2014_()))))) + ((((((3.0D * recoveredValue155)) * recoveredValue1689)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u2546__uFEFF__u2014_()))))))) + ((((((3.0D * recoveredValue1687)) * recoveredValue1685)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 1))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue1691 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 2))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((((recoveredValue1693 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 - 1))]))).spr_u3181_()))))) + ((((((3.0D * recoveredValue155)) * recoveredValue1689)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue154]))).spr_u3181_()))))))) + ((((((3.0D * recoveredValue1687)) * recoveredValue1685)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 1))]))).spr_u3181_()))))))) + ((recoveredValue1691 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue154 + 2))]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue1561))[1] = recoveredValue1749;
                                                
                                                break joinrecoveredValue1563;
                                                }
                                             }
                                          }
                                          }
                                          int recoveredValue1751 = (recoveredValue861 > 0.0D ? 1 : recoveredValue861 == 0.0D ? 0 : -1);
                                          joinrecoveredValue1752: {
                                    if (recoveredValue1751 < 0) {
                                             com.spire.presentation.packages.sprsuja recoveredValue1753 = recoveredValue3[recoveredValue51];
                                             float recoveredValue1754 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1753)).spr_u2546__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprsuja recoveredValue1755 = recoveredValue3[recoveredValue123];
                                             float recoveredValue1756 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1755)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue1757 = (recoveredValue1754 - recoveredValue1756);
                                             double recoveredValue1758 = (double)(recoveredValue1757);
                                             double recoveredValue1759 = recoveredValue1758;
                                             com.spire.presentation.packages.sprsuja recoveredValue1760 = recoveredValue3[recoveredValue51];
                                             float recoveredValue1761 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1760)).spr_u3181_();
                                             com.spire.presentation.packages.sprsuja recoveredValue1762 = recoveredValue3[recoveredValue123];
                                             float recoveredValue1763 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1762)).spr_u3181_();
                                             float recoveredValue1764 = (recoveredValue1761 - recoveredValue1763);
                                             double recoveredValue1765 = (double)(recoveredValue1764);
                                             double recoveredValue1766 = recoveredValue1765;
                                             double recoveredValue1767 = (recoveredValue1759 * recoveredValue1759);
                                             double recoveredValue1768 = (recoveredValue1766 * recoveredValue1766);
                                             double recoveredValue1769 = (recoveredValue1767 + recoveredValue1768);
                                             double recoveredValue1770 = java.lang.Math.sqrt((double)(recoveredValue1769));
                                             double recoveredValue1771 = recoveredValue1770;
                                             double recoveredValue1772 = (double)(recoveredValue42);
                                             double recoveredValue1773 = java.lang.Math.sqrt((double)(recoveredValue1772));
                                             double recoveredValue1774 = recoveredValue1773;
                                             com.spire.presentation.packages.sprsuja recoveredValue1790 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue123]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue1759 / recoveredValue1771)) * recoveredValue1774))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue123]))).spr_u3181_()))) + ((((recoveredValue1766 / recoveredValue1771)) * recoveredValue1774))))))));
                                             ((java.lang.Object[])(recoveredValue1561))[2] = recoveredValue1790;
                                             
                                             break joinrecoveredValue1752;
                                          } else {
                                             byte recoveredValue1792 = recoveredValue1[recoveredValue123];
                                             int recoveredValue1793 = (recoveredValue1792 & 255);
                                             int recoveredValue1794 = (recoveredValue1793 & 3);
                                             switch ((int)(recoveredValue1794)) {
                                                case 1: default: {
                                                com.spire.presentation.packages.sprsuja recoveredValue1820 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((1.0D - recoveredValue861)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue861 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((1.0D - recoveredValue861)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u3181_()))))) + ((recoveredValue861 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue1561))[2] = recoveredValue1820;
                                                
                                                break joinrecoveredValue1752;
                                                }
                                                case 2: {
                                                double recoveredValue1823 = (double)(1.0D);
                                                loopExitrecoveredValue1822: {
                                          looprecoveredValue1824: while (true) {
                                                   double recoveredValue1825 = (recoveredValue1823 - recoveredValue861);
                                                   double recoveredValue1826 = recoveredValue1825;
                                                   double recoveredValue1827 = (recoveredValue861 * recoveredValue861);
                                                   double recoveredValue1828 = recoveredValue1827;
                                                   double recoveredValue1829 = (recoveredValue1826 * recoveredValue1826);
                                                   double recoveredValue1830 = recoveredValue1829;
                                                   double recoveredValue1831 = (recoveredValue861 * recoveredValue1826);
                                                   double recoveredValue1832 = recoveredValue1831;
                                                   com.spire.presentation.packages.sprsuja recoveredValue1870 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue1830 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue1832)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue1828 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 2))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue1830 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u3181_()))))) + ((((2.0D * recoveredValue1832)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u3181_()))))))) + ((recoveredValue1828 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 2))]))).spr_u3181_())))))))))));
                                                   ((java.lang.Object[])(recoveredValue1561))[2] = recoveredValue1870;
                                                   
                                                   break loopExitrecoveredValue1822;
                                                }
                                                }
                                                
                                                break joinrecoveredValue1752;
                                                }
                                                case 3: {
                                                double recoveredValue1873 = (1.0D - recoveredValue861);
                                                double recoveredValue1874 = recoveredValue1873;
                                                double recoveredValue1875 = (recoveredValue861 * recoveredValue861);
                                                double recoveredValue1876 = recoveredValue1875;
                                                double recoveredValue1877 = (recoveredValue1874 * recoveredValue1874);
                                                double recoveredValue1878 = recoveredValue1877;
                                                double recoveredValue1879 = (recoveredValue1876 * recoveredValue861);
                                                double recoveredValue1880 = recoveredValue1879;
                                                double recoveredValue1881 = (recoveredValue1878 * recoveredValue1874);
                                                double recoveredValue1882 = recoveredValue1881;
                                                com.spire.presentation.packages.sprsuja recoveredValue1938 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((((recoveredValue1882 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u2546__uFEFF__u2014_()))))) + ((((((3.0D * recoveredValue861)) * recoveredValue1878)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u2546__uFEFF__u2014_()))))))) + ((((((3.0D * recoveredValue1876)) * recoveredValue1874)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 2))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue1880 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 3))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((((recoveredValue1882 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[recoveredValue860]))).spr_u3181_()))))) + ((((((3.0D * recoveredValue861)) * recoveredValue1878)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 1))]))).spr_u3181_()))))))) + ((((((3.0D * recoveredValue1876)) * recoveredValue1874)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 2))]))).spr_u3181_()))))))) + ((recoveredValue1880 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue3[((recoveredValue860 - 3))]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue1561))[2] = recoveredValue1938;
                                                
                                                break joinrecoveredValue1752;
                                                }
                                             }
                                          }
                                          }
                                          com.spire.presentation.packages.sprsuja recoveredValue1940 = recoveredValue3[recoveredValue51];
                                          float recoveredValue1941 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1940)).spr_u2546__uFEFF__u2014_();
                                          com.spire.presentation.packages.sprsuja recoveredValue1942 = recoveredValue1561[1];
                                          float recoveredValue1943 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1942)).spr_u2546__uFEFF__u2014_();
                                          float recoveredValue1944 = (recoveredValue1941 - recoveredValue1943);
                                          double recoveredValue1945 = (double)(recoveredValue1944);
                                          double recoveredValue1946 = recoveredValue1945;
                                          com.spire.presentation.packages.sprsuja recoveredValue1947 = recoveredValue3[recoveredValue51];
                                          float recoveredValue1948 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1947)).spr_u3181_();
                                          com.spire.presentation.packages.sprsuja recoveredValue1949 = recoveredValue1561[1];
                                          float recoveredValue1950 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1949)).spr_u3181_();
                                          float recoveredValue1951 = (recoveredValue1948 - recoveredValue1950);
                                          double recoveredValue1952 = (double)(recoveredValue1951);
                                          double recoveredValue1953 = recoveredValue1952;
                                          double recoveredValue1954 = (recoveredValue1946 * recoveredValue1946);
                                          double recoveredValue1955 = (recoveredValue1953 * recoveredValue1953);
                                          double recoveredValue1956 = (recoveredValue1954 + recoveredValue1955);
                                          double recoveredValue1957 = java.lang.Math.sqrt((double)(recoveredValue1956));
                                          double recoveredValue1958 = recoveredValue1957;
                                          com.spire.presentation.packages.sprsuja recoveredValue1976 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue1561[1]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue1946 / recoveredValue1958)) * ((double)(recoveredValue24))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue1561[1]))).spr_u3181_()))) + ((((recoveredValue1953 / recoveredValue1958)) * ((double)(recoveredValue24))))))))));
                                          ((java.lang.Object[])(recoveredValue1561))[0] = recoveredValue1976;
                                          com.spire.presentation.packages.sprsuja recoveredValue1977 = recoveredValue3[recoveredValue123];
                                          float recoveredValue1978 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1977)).spr_u2546__uFEFF__u2014_();
                                          com.spire.presentation.packages.sprsuja recoveredValue1979 = recoveredValue1561[2];
                                          float recoveredValue1980 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1979)).spr_u2546__uFEFF__u2014_();
                                          float recoveredValue1981 = (recoveredValue1978 - recoveredValue1980);
                                          double recoveredValue1982 = (double)(recoveredValue1981);
                                          double recoveredValue1983 = recoveredValue1982;
                                          com.spire.presentation.packages.sprsuja recoveredValue1984 = recoveredValue3[recoveredValue123];
                                          float recoveredValue1985 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1984)).spr_u3181_();
                                          com.spire.presentation.packages.sprsuja recoveredValue1986 = recoveredValue1561[2];
                                          float recoveredValue1987 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1986)).spr_u3181_();
                                          float recoveredValue1988 = (recoveredValue1985 - recoveredValue1987);
                                          double recoveredValue1989 = (double)(recoveredValue1988);
                                          double recoveredValue1990 = recoveredValue1989;
                                          double recoveredValue1991 = (recoveredValue1983 * recoveredValue1983);
                                          double recoveredValue1992 = (recoveredValue1990 * recoveredValue1990);
                                          double recoveredValue1993 = (recoveredValue1991 + recoveredValue1992);
                                          double recoveredValue1994 = java.lang.Math.sqrt((double)(recoveredValue1993));
                                          double recoveredValue1995 = recoveredValue1994;
                                          com.spire.presentation.packages.sprsuja recoveredValue2013 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue1561[2]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue1983 / recoveredValue1995)) * ((double)(recoveredValue24))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue1561[2]))).spr_u3181_()))) + ((((recoveredValue1990 / recoveredValue1995)) * ((double)(recoveredValue24))))))))));
                                          ((java.lang.Object[])(recoveredValue1561))[3] = recoveredValue2013;
                                          int recoveredValue2014 = recoveredValue1559.length;
                                          java.lang.StringBuilder recoveredValue2015 = this.spr_u215F__u25A5_((byte[])(recoveredValue1559), (com.spire.presentation.packages.sprsuja[])(recoveredValue1561), (int)(0), (int)(recoveredValue2014));
                                          java.lang.StringBuilder recoveredValue2016 = recoveredValue2015;
                                          recoveredValue2642 = (java.lang.StringBuilder)(recoveredValue2016);
                                          break joinrecoveredValue112;
                                       } else {
                                          int recoveredValue2018 = (recoveredValue860 - recoveredValue154);
                                          int recoveredValue2019 = (recoveredValue2018 + 2);
                                          int recoveredValue2020 = recoveredValue2019;
                                          int recoveredValue2021 = (arg3 > 0.0F ? 1 : arg3 == 0.0F ? 0 : -1);
                                          int recoveredValue2026;
                                          joinrecoveredValue2022: {
                                    if (recoveredValue2021 <= 0) {
                                             recoveredValue2026 = (int)(recoveredValue2020);
                                             break joinrecoveredValue2022;
                                          } else {
                                             int recoveredValue2024 = recoveredValue2020 + (1);
                                             recoveredValue2026 = (int)(recoveredValue2024);
                                             break joinrecoveredValue2022;
                                          }
                                          }
                                          int recoveredValue2027 = (arg4 > 0.0F ? 1 : arg4 == 0.0F ? 0 : -1);
                                          int recoveredValue2032;
                                          joinrecoveredValue2028: {
                                    if (recoveredValue2027 <= 0) {
                                             recoveredValue2032 = (int)(recoveredValue2026);
                                             break joinrecoveredValue2028;
                                          } else {
                                             int recoveredValue2030 = recoveredValue2026 + (1);
                                             recoveredValue2032 = (int)(recoveredValue2030);
                                             break joinrecoveredValue2028;
                                          }
                                          }
                                          com.spire.presentation.packages.sprsuja[] recoveredValue2033 = new com.spire.presentation.packages.sprsuja[recoveredValue2032];
                                          com.spire.presentation.packages.sprsuja[] recoveredValue2034 = recoveredValue2033;
                                          byte[] recoveredValue2035 = new byte[recoveredValue2032];
                                          byte[] recoveredValue2036 = recoveredValue2035;
                                          int recoveredValue2037 = (recoveredValue155 > 0.0D ? 1 : recoveredValue155 == 0.0D ? 0 : -1);
                                          int recoveredValue2041;
                                          joinrecoveredValue2038: {
                                    if (recoveredValue2037 < 0) {
                                             recoveredValue2041 = (int)(0);
                                             break joinrecoveredValue2038;
                                          } else {
                                             recoveredValue2041 = (int)(1);
                                             break joinrecoveredValue2038;
                                          }
                                          }
                                          int recoveredValue2042 = recoveredValue2041;
                                          int recoveredValue2043 = (recoveredValue154 - 1);
                                          int recoveredValue2044 = recoveredValue2043;
                                          int recoveredValue2046 = (int)(recoveredValue2042);
                                          int recoveredValue2047 = (int)(recoveredValue2044);
                                          int recoveredValue2048 = (int)(recoveredValue2043);
                                          int recoveredValue2058;
                                          int recoveredValue2059;
                                          loopExitrecoveredValue2045: {
                                    looprecoveredValue2049: while (true) {
                                             if (recoveredValue2048 > recoveredValue860) {
                                                recoveredValue2058 = (int)(recoveredValue2046);
                                    recoveredValue2059 = (int)(recoveredValue2047);
                                                break loopExitrecoveredValue2045;
                                             } else {
                                                byte recoveredValue2051 = recoveredValue1[recoveredValue2047];
                                                recoveredValue2036[recoveredValue2046] = recoveredValue2051;
                                                com.spire.presentation.packages.sprsuja recoveredValue2052 = recoveredValue3[recoveredValue2047];
                                                int recoveredValue2053 = recoveredValue2047 + (1);
                                                ((java.lang.Object[])(recoveredValue2034))[recoveredValue2046] = recoveredValue2052;
                                                int recoveredValue2054 = recoveredValue2046 + (1);
                                                int recoveredValue2055 = (int)(recoveredValue2054);
                                                int recoveredValue2056 = (int)(recoveredValue2053);
                                                int recoveredValue2057 = (int)(recoveredValue2053);
                                                recoveredValue2046 = recoveredValue2055;
                                                recoveredValue2047 = recoveredValue2056;
                                                recoveredValue2048 = recoveredValue2057;
                                                continue looprecoveredValue2049;
                                             }
                                          }
                                          }
                                          recoveredValue2036[0] = (byte)(0);
                                          int recoveredValue2060 = (recoveredValue155 > 0.0D ? 1 : recoveredValue155 == 0.0D ? 0 : -1);
                                          joinrecoveredValue2061: {
                                    if (recoveredValue2060 < 0) {
                                             
                                             break joinrecoveredValue2061;
                                          } else {
                                             byte recoveredValue2063 = recoveredValue2036[2];
                                             int recoveredValue2064 = (recoveredValue2063 & 255);
                                             int recoveredValue2065 = (recoveredValue2064 & 3);
                                             joinrecoveredValue2066: {
                                       switch ((int)(recoveredValue2065)) {
                                                case 1: default: {
                                                com.spire.presentation.packages.sprsuja recoveredValue2090 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((1.0D - recoveredValue155)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((1.0D - recoveredValue155)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u3181_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue2034))[1] = recoveredValue2090;
                                                
                                                break joinrecoveredValue2066;
                                                }
                                                case 2: {
                                                double recoveredValue2093 = (double)(recoveredValue155);
                                                loopExitrecoveredValue2092: {
                                          looprecoveredValue2094: while (true) {
                                                   double recoveredValue2095 = (recoveredValue2093 * recoveredValue2093);
                                                   double recoveredValue2096 = recoveredValue2095;
                                                   double recoveredValue2097 = (1.0D - recoveredValue155);
                                                   double recoveredValue2098 = recoveredValue2097;
                                                   double recoveredValue2099 = (recoveredValue2097 * recoveredValue2097);
                                                   double recoveredValue2100 = recoveredValue2099;
                                                   double recoveredValue2101 = (recoveredValue155 * recoveredValue2098);
                                                   double recoveredValue2102 = recoveredValue2101;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2136 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue2100 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue2102)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2096 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue2100 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u3181_()))))) + ((((2.0D * recoveredValue2102)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u3181_()))))))) + ((recoveredValue2096 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u3181_())))))))))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2137 = recoveredValue2136;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2159 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((recoveredValue2098 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((recoveredValue2098 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u3181_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u3181_())))))))))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2160 = recoveredValue2159;
                                                   ((java.lang.Object[])(recoveredValue2034))[1] = recoveredValue2137;
                                                   ((java.lang.Object[])(recoveredValue2034))[2] = recoveredValue2160;
                                                   
                                                   break loopExitrecoveredValue2092;
                                                }
                                                }
                                                
                                                break joinrecoveredValue2066;
                                                }
                                                case 3: {
                                                double recoveredValue2163 = (1.0D - recoveredValue155);
                                                double recoveredValue2164 = recoveredValue2163;
                                                double recoveredValue2165 = (recoveredValue155 * recoveredValue155);
                                                double recoveredValue2166 = recoveredValue2165;
                                                double recoveredValue2167 = (recoveredValue2165 * recoveredValue155);
                                                double recoveredValue2168 = recoveredValue2167;
                                                double recoveredValue2169 = (recoveredValue155 * recoveredValue2164);
                                                double recoveredValue2170 = recoveredValue2169;
                                                double recoveredValue2171 = (recoveredValue2164 * recoveredValue2164);
                                                double recoveredValue2172 = recoveredValue2171;
                                                double recoveredValue2173 = (recoveredValue2166 * recoveredValue2164);
                                                double recoveredValue2174 = recoveredValue2173;
                                                double recoveredValue2175 = (recoveredValue155 * recoveredValue2172);
                                                double recoveredValue2176 = recoveredValue2175;
                                                double recoveredValue2177 = (recoveredValue2172 * recoveredValue2164);
                                                double recoveredValue2178 = recoveredValue2177;
                                                com.spire.presentation.packages.sprsuja recoveredValue2224 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((((recoveredValue2178 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u2546__uFEFF__u2014_()))))) + ((((3.0D * recoveredValue2176)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u2546__uFEFF__u2014_()))))))) + ((((3.0D * recoveredValue2174)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2168 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((((recoveredValue2178 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u3181_()))))) + ((((3.0D * recoveredValue2176)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u3181_()))))))) + ((((3.0D * recoveredValue2174)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u3181_()))))))) + ((recoveredValue2168 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2225 = recoveredValue2224;
                                                com.spire.presentation.packages.sprsuja recoveredValue2259 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue2172 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue2170)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2166 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue2172 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[2]))).spr_u3181_()))))) + ((((2.0D * recoveredValue2170)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u3181_()))))))) + ((recoveredValue2166 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2260 = recoveredValue2259;
                                                com.spire.presentation.packages.sprsuja recoveredValue2282 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((recoveredValue2164 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((recoveredValue2164 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[3]))).spr_u3181_()))))) + ((recoveredValue155 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[4]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2283 = recoveredValue2282;
                                                ((java.lang.Object[])(recoveredValue2034))[1] = recoveredValue2225;
                                                ((java.lang.Object[])(recoveredValue2034))[2] = recoveredValue2260;
                                                ((java.lang.Object[])(recoveredValue2034))[3] = recoveredValue2283;
                                                
                                                break joinrecoveredValue2066;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprsuja recoveredValue2285 = recoveredValue3[recoveredValue51];
                                             float recoveredValue2286 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2285)).spr_u2546__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprsuja recoveredValue2287 = recoveredValue2034[1];
                                             float recoveredValue2288 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2287)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue2289 = (recoveredValue2286 - recoveredValue2288);
                                             double recoveredValue2290 = (double)(recoveredValue2289);
                                             double recoveredValue2291 = recoveredValue2290;
                                             com.spire.presentation.packages.sprsuja recoveredValue2292 = recoveredValue3[recoveredValue51];
                                             float recoveredValue2293 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2292)).spr_u3181_();
                                             com.spire.presentation.packages.sprsuja recoveredValue2294 = recoveredValue2034[1];
                                             float recoveredValue2295 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2294)).spr_u3181_();
                                             float recoveredValue2296 = (recoveredValue2293 - recoveredValue2295);
                                             double recoveredValue2297 = (double)(recoveredValue2296);
                                             double recoveredValue2298 = recoveredValue2297;
                                             double recoveredValue2299 = (recoveredValue2291 * recoveredValue2291);
                                             double recoveredValue2300 = (recoveredValue2298 * recoveredValue2298);
                                             double recoveredValue2301 = (recoveredValue2299 + recoveredValue2300);
                                             double recoveredValue2302 = java.lang.Math.sqrt((double)(recoveredValue2301));
                                             double recoveredValue2303 = recoveredValue2302;
                                             com.spire.presentation.packages.sprsuja recoveredValue2321 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue2291 / recoveredValue2303)) * ((double)(recoveredValue24))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[1]))).spr_u3181_()))) + ((((recoveredValue2298 / recoveredValue2303)) * ((double)(recoveredValue24))))))))));
                                             ((java.lang.Object[])(recoveredValue2034))[0] = recoveredValue2321;
                                             recoveredValue2036[1] = (byte)(1);
                                             
                                             break joinrecoveredValue2061;
                                          }
                                          }
                                          int recoveredValue2323 = (recoveredValue861 > 0.0D ? 1 : recoveredValue861 == 0.0D ? 0 : -1);
                                          double recoveredValue2634;
                                          joinrecoveredValue2324: {
                                    if (recoveredValue2323 < 0) {
                                             recoveredValue2634 = (double)(recoveredValue861);
                                             break joinrecoveredValue2324;
                                          } else {
                                             int recoveredValue2326 = (recoveredValue860 - recoveredValue154);
                                             byte recoveredValue2327 = recoveredValue1[recoveredValue860];
                                             int recoveredValue2328 = (recoveredValue2327 & 255);
                                             int recoveredValue2329 = (recoveredValue2328 & 3);
                                             double recoveredValue2339;
                                             joinrecoveredValue2330: {
                                       if (recoveredValue2326 >= recoveredValue2329) {
                                                recoveredValue2339 = (double)(recoveredValue861);
                                                break joinrecoveredValue2330;
                                             } else {
                                                int recoveredValue2332 = (recoveredValue155 > 0.0D ? 1 : recoveredValue155 == 0.0D ? 0 : -1);
                                                if (recoveredValue2332 < 0) {
                                                   recoveredValue2339 = (double)(recoveredValue861);
                                                   break joinrecoveredValue2330;
                                                } else {
                                                   double recoveredValue2334 = (1.0D - recoveredValue155);
                                                   double recoveredValue2335 = (recoveredValue861 / recoveredValue2334);
                                                   double recoveredValue2336 = (recoveredValue2335 + 0.001D);
                                                   double recoveredValue2337 = recoveredValue2336;
                                                   recoveredValue2339 = (double)(recoveredValue2337);
                                                   break joinrecoveredValue2330;
                                                }
                                             }
                                             }
                                             int recoveredValue2340 = recoveredValue2036.length;
                                             int recoveredValue2341 = (recoveredValue2340 - 2);
                                             int recoveredValue2342 = recoveredValue2341;
                                             byte recoveredValue2343 = recoveredValue2036[recoveredValue2342];
                                             int recoveredValue2344 = (recoveredValue2343 & 255);
                                             int recoveredValue2345 = (recoveredValue2344 & 31);
                                             joinrecoveredValue2346: {
                                       switch ((int)(recoveredValue2345)) {
                                                case 1: default: {
                                                com.spire.presentation.packages.sprsuja recoveredValue2372 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((1.0D - recoveredValue2339)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((1.0D - recoveredValue2339)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u3181_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u3181_())))))))))));
                                                ((java.lang.Object[])(recoveredValue2034))[recoveredValue2342] = recoveredValue2372;
                                                
                                                break joinrecoveredValue2346;
                                                }
                                                case 2: {
                                                double recoveredValue2375 = (double)(recoveredValue2339);
                                                loopExitrecoveredValue2374: {
                                          looprecoveredValue2376: while (true) {
                                                   double recoveredValue2377 = (recoveredValue2375 * recoveredValue2375);
                                                   double recoveredValue2378 = recoveredValue2377;
                                                   double recoveredValue2379 = (1.0D - recoveredValue2339);
                                                   double recoveredValue2380 = recoveredValue2379;
                                                   double recoveredValue2381 = (recoveredValue2379 * recoveredValue2379);
                                                   double recoveredValue2382 = recoveredValue2381;
                                                   double recoveredValue2383 = (recoveredValue2339 * recoveredValue2380);
                                                   double recoveredValue2384 = recoveredValue2383;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2422 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue2382 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue2384)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2378 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue2382 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u3181_()))))) + ((((2.0D * recoveredValue2384)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u3181_()))))))) + ((recoveredValue2378 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u3181_())))))))))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2423 = recoveredValue2422;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2449 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((recoveredValue2380 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((recoveredValue2380 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u3181_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u3181_())))))))))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2450 = recoveredValue2449;
                                                   ((java.lang.Object[])(recoveredValue2034))[recoveredValue2342] = recoveredValue2423;
                                                   int recoveredValue2451 = (recoveredValue2342 - 1);
                                                   ((java.lang.Object[])(recoveredValue2034))[recoveredValue2451] = recoveredValue2450;
                                                   
                                                   break loopExitrecoveredValue2374;
                                                }
                                                }
                                                
                                                break joinrecoveredValue2346;
                                                }
                                                case 3: {
                                                double recoveredValue2454 = (1.0D - recoveredValue2339);
                                                double recoveredValue2455 = recoveredValue2454;
                                                double recoveredValue2456 = (recoveredValue2339 * recoveredValue2339);
                                                double recoveredValue2457 = recoveredValue2456;
                                                double recoveredValue2458 = (recoveredValue2456 * recoveredValue2339);
                                                double recoveredValue2459 = recoveredValue2458;
                                                double recoveredValue2460 = (recoveredValue2339 * recoveredValue2455);
                                                double recoveredValue2461 = recoveredValue2460;
                                                double recoveredValue2462 = (recoveredValue2455 * recoveredValue2455);
                                                double recoveredValue2463 = recoveredValue2462;
                                                double recoveredValue2464 = (recoveredValue2457 * recoveredValue2455);
                                                double recoveredValue2465 = recoveredValue2464;
                                                double recoveredValue2466 = (recoveredValue2339 * recoveredValue2463);
                                                double recoveredValue2467 = recoveredValue2466;
                                                double recoveredValue2468 = (recoveredValue2463 * recoveredValue2455);
                                                double recoveredValue2469 = recoveredValue2468;
                                                com.spire.presentation.packages.sprsuja recoveredValue2521 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((((recoveredValue2469 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u2546__uFEFF__u2014_()))))) + ((((3.0D * recoveredValue2467)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u2546__uFEFF__u2014_()))))))) + ((((3.0D * recoveredValue2465)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2459 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((((recoveredValue2469 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u3181_()))))) + ((((3.0D * recoveredValue2467)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u3181_()))))))) + ((((3.0D * recoveredValue2465)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u3181_()))))))) + ((recoveredValue2459 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2522 = recoveredValue2521;
                                                com.spire.presentation.packages.sprsuja recoveredValue2562 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((recoveredValue2463 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u2546__uFEFF__u2014_()))))) + ((((2.0D * recoveredValue2461)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u2546__uFEFF__u2014_()))))))) + ((recoveredValue2457 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((((recoveredValue2463 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 1))]))).spr_u3181_()))))) + ((((2.0D * recoveredValue2461)) * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u3181_()))))))) + ((recoveredValue2457 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2563 = recoveredValue2562;
                                                com.spire.presentation.packages.sprsuja recoveredValue2589 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((recoveredValue2455 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u2546__uFEFF__u2014_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u2546__uFEFF__u2014_())))))))))), (float)(((float)(((((recoveredValue2455 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 2))]))).spr_u3181_()))))) + ((recoveredValue2339 * ((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[((recoveredValue2342 - 3))]))).spr_u3181_())))))))))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2590 = recoveredValue2589;
                                                ((java.lang.Object[])(recoveredValue2034))[recoveredValue2342] = recoveredValue2522;
                                                int recoveredValue2591 = (recoveredValue2342 - 1);
                                                ((java.lang.Object[])(recoveredValue2034))[recoveredValue2591] = recoveredValue2563;
                                                int recoveredValue2592 = (recoveredValue2342 - 2);
                                                ((java.lang.Object[])(recoveredValue2034))[recoveredValue2592] = recoveredValue2590;
                                                
                                                break joinrecoveredValue2346;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprsuja recoveredValue2594 = recoveredValue3[recoveredValue123];
                                             float recoveredValue2595 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2594)).spr_u2546__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprsuja recoveredValue2596 = recoveredValue2034[recoveredValue2342];
                                             float recoveredValue2597 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2596)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue2598 = (recoveredValue2595 - recoveredValue2597);
                                             double recoveredValue2599 = (double)(recoveredValue2598);
                                             double recoveredValue2600 = recoveredValue2599;
                                             com.spire.presentation.packages.sprsuja recoveredValue2601 = recoveredValue3[recoveredValue123];
                                             float recoveredValue2602 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2601)).spr_u3181_();
                                             com.spire.presentation.packages.sprsuja recoveredValue2603 = recoveredValue2034[recoveredValue2342];
                                             float recoveredValue2604 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2603)).spr_u3181_();
                                             float recoveredValue2605 = (recoveredValue2602 - recoveredValue2604);
                                             double recoveredValue2606 = (double)(recoveredValue2605);
                                             double recoveredValue2607 = recoveredValue2606;
                                             double recoveredValue2608 = (recoveredValue2600 * recoveredValue2600);
                                             double recoveredValue2609 = (recoveredValue2607 * recoveredValue2607);
                                             double recoveredValue2610 = (recoveredValue2608 + recoveredValue2609);
                                             double recoveredValue2611 = java.lang.Math.sqrt((double)(recoveredValue2610));
                                             double recoveredValue2612 = recoveredValue2611;
                                             int recoveredValue2613 = (recoveredValue2342 + 1);
                                             com.spire.presentation.packages.sprsuja recoveredValue2631 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue2600 / recoveredValue2612)) * ((double)(recoveredValue24))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)((recoveredValue2034[recoveredValue2342]))).spr_u3181_()))) + ((((recoveredValue2607 / recoveredValue2612)) * ((double)(recoveredValue24))))))))));
                                             ((java.lang.Object[])(recoveredValue2034))[recoveredValue2613] = recoveredValue2631;
                                             int recoveredValue2632 = (recoveredValue2342 + 1);
                                             recoveredValue2036[recoveredValue2632] = (byte)(1);
                                             recoveredValue2634 = (double)(recoveredValue2339);
                                             break joinrecoveredValue2324;
                                          }
                                          }
                                          int recoveredValue2635 = recoveredValue2036.length;
                                          java.lang.StringBuilder recoveredValue2636 = this.spr_u215F__u25A5_((byte[])(recoveredValue2036), (com.spire.presentation.packages.sprsuja[])(recoveredValue2034), (int)(0), (int)(recoveredValue2635));
                                          java.lang.StringBuilder recoveredValue2637 = recoveredValue2636;
                                          recoveredValue2642 = (java.lang.StringBuilder)(recoveredValue2637);
                                          break joinrecoveredValue112;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue2639 = this.spr_u215F__u25A5_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprsuja[])(recoveredValue3), (int)(recoveredValue51), (int)(recoveredValue111));
                           java.lang.StringBuilder recoveredValue2640 = recoveredValue2639;
                           recoveredValue2642 = (java.lang.StringBuilder)(recoveredValue2640);
                           break joinrecoveredValue112;
                        }
                     }
                  }
                  }
                  if (recoveredValue55 == 0) {
                     if (arg2 == null) {
                        int recoveredValue2643 = (int)(recoveredValue111);
                        recoveredValue46 = recoveredValue2643;
                        continue looprecoveredValue47;
                     } else {
                        java.lang.StringBuilder recoveredValue2644 = com.spire.presentation.packages.sprghha.spr_u201C__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg2), (java.lang.Object)(recoveredValue2642));
                        int recoveredValue2645 = (int)(recoveredValue111);
                        recoveredValue46 = recoveredValue2645;
                        continue looprecoveredValue47;
                     }
                  } else {
                     if (arg1 == null) {
                        int recoveredValue2646 = (int)(recoveredValue111);
                        recoveredValue46 = recoveredValue2646;
                        continue looprecoveredValue47;
                     } else {
                        java.lang.StringBuilder recoveredValue2647 = com.spire.presentation.packages.sprghha.spr_u201C__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.Object)(recoveredValue2642));
                        int recoveredValue2648 = (int)(recoveredValue111);
                        recoveredValue46 = recoveredValue2648;
                        continue looprecoveredValue47;
                     }
                  }
               }
            }
         }
      }
      }
      return;
   }

    public static void spr_u251B__u25A5_(sprdrja graphicsPath, StringBuilder closed, StringBuilder nonclosed, float beginInset, float endInset, float width) {
        sprdnaa a = new sprdnaa();
        sprgeja a2 = sprgeja.spr_u2122__u2339__uFEFF__u2014_((sprpeja)sprpeja.spr_u2581__u232E__uFEFF__u2014_((Rectangle)graphicsPath.getBounds()));
        float a3 = Math.max(Math.abs(a2.spr_u222B__u00AC_()), Math.abs(a2.spr_u2525__uFEFF__u2014_()));
        int a4 = 1;
        while (1000.0 / (double)a4 > (double)a3) {
            a4 *= 10;
        }
        a.spr_u2031_ = a4;
        a.spr_u2529__u25A5_(graphicsPath, closed, nonclosed, beginInset, endInset, width);
    }

    private java.lang.StringBuilder spr_u215F__u25A5_(byte[] arg0, com.spire.presentation.packages.sprsuja[] arg1, int arg2, int arg3) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      int recoveredValue3 = arg2;
      double recoveredValue4 = 0.0D;
      double recoveredValue5 = 0.0D;
      ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(42);
      int recoveredValue6 = (int)(recoveredValue3);
      double recoveredValue7 = (double)(recoveredValue4);
      double recoveredValue8 = (double)(recoveredValue5);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = (int)(recoveredValue6);
         double recoveredValue11 = (double)(recoveredValue7);
         double recoveredValue12 = (double)(recoveredValue8);
         int recoveredValue13 = (int)(recoveredValue6);
         looprecoveredValue14: while (true) {
            if (recoveredValue13 >= arg3) {
               return (java.lang.StringBuilder)(recoveredValue2);
            } else {
               byte recoveredValue15 = arg0[recoveredValue10];
               int recoveredValue16 = (recoveredValue15 & 255);
               int recoveredValue17 = (recoveredValue16 & 31);
               switch (recoveredValue17) {
                  case 0: {
                  int recoveredValue18 = (int)(recoveredValue10);
                  double recoveredValue19 = (double)(recoveredValue11);
                  double recoveredValue20 = (double)(recoveredValue12);
                  com.spire.presentation.packages.sprdnaa recoveredValue21 = (com.spire.presentation.packages.sprdnaa)(this);
                  looprecoveredValue22: while (true) {
                     if (0 != 0) {
                        int recoveredValue23 = (int)(recoveredValue18);
                        double recoveredValue24 = (double)(recoveredValue19);
                        double recoveredValue25 = (double)(recoveredValue20);
                        com.spire.presentation.packages.sprdnaa recoveredValue26 = (com.spire.presentation.packages.sprdnaa)(recoveredValue21);
                        recoveredValue18 = recoveredValue23;
                        recoveredValue19 = recoveredValue24;
                        recoveredValue20 = recoveredValue25;
                        recoveredValue21 = recoveredValue26;
                        continue looprecoveredValue22;
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue27 = arg1[recoveredValue18];
                        float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u2546__uFEFF__u2014_();
                        double recoveredValue29 = (double)(recoveredValue28);
                        double recoveredValue30 = recoveredValue21.spr_u2524__u25A5_((double)(recoveredValue29));
                        double recoveredValue31 = recoveredValue30;
                        com.spire.presentation.packages.sprsuja recoveredValue32 = arg1[recoveredValue18];
                        float recoveredValue33 = ((com.spire.presentation.packages.sprsuja)(recoveredValue32)).spr_u3181_();
                        int recoveredValue34 = recoveredValue18 + (1);
                        double recoveredValue35 = (double)(recoveredValue33);
                        double recoveredValue36 = recoveredValue21.spr_u2524__u25A5_((double)(recoveredValue35));
                        double recoveredValue37 = recoveredValue36;
                        java.lang.String recoveredValue38 = "\tltj?&9";
                        java.lang.String recoveredValue39 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                        java.lang.Object[] recoveredValue40 = new java.lang.Object[2];
                        java.lang.String recoveredValue41 = this.spr_u2022__u25A4_((double)(recoveredValue31));
                        ((java.lang.Object[])(recoveredValue40))[0] = recoveredValue41;
                        java.lang.String recoveredValue42 = this.spr_u06E9__u25A5_((double)(recoveredValue37));
                        ((java.lang.Object[])(recoveredValue40))[1] = recoveredValue42;
                        java.lang.String recoveredValue43 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue39), (java.lang.Object[])(recoveredValue40));
                        java.lang.String recoveredValue44 = recoveredValue43;
                        java.lang.String recoveredValue45 = "x;%=nqh";
                        java.lang.String recoveredValue46 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                        java.lang.Object[] recoveredValue47 = new java.lang.Object[2];
                        double recoveredValue48 = (recoveredValue31 - recoveredValue19);
                        java.lang.String recoveredValue49 = this.spr_u2022__u25A4_((double)(recoveredValue48));
                        ((java.lang.Object[])(recoveredValue47))[0] = recoveredValue49;
                        double recoveredValue50 = (recoveredValue37 - recoveredValue20);
                        java.lang.String recoveredValue51 = this.spr_u06E9__u25A5_((double)(recoveredValue50));
                        ((java.lang.Object[])(recoveredValue47))[1] = recoveredValue51;
                        java.lang.String recoveredValue52 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue46), (java.lang.Object[])(recoveredValue47));
                        java.lang.String recoveredValue53 = recoveredValue52;
                        double recoveredValue54 = recoveredValue31;
                        double recoveredValue55 = recoveredValue37;
                        int recoveredValue56 = ((java.lang.String)(recoveredValue44)).length();
                        int recoveredValue57 = ((java.lang.String)(recoveredValue53)).length();
                        if (recoveredValue56 > recoveredValue57) {
                           java.lang.StringBuilder recoveredValue58 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue53));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(109);
                           int recoveredValue59 = (recoveredValue34 - 1);
                           byte recoveredValue60 = arg0[recoveredValue59];
                           int recoveredValue61 = (recoveredValue60 & 255);
                           int recoveredValue62 = (recoveredValue61 & 128);
                           if (recoveredValue62 == 0) {
                              int recoveredValue63 = (int)(recoveredValue34);
                              double recoveredValue64 = (double)(recoveredValue54);
                              double recoveredValue65 = (double)(recoveredValue55);
                              recoveredValue6 = recoveredValue63;
                              recoveredValue7 = recoveredValue64;
                              recoveredValue8 = recoveredValue65;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue66 = "z";
                              java.lang.StringBuilder recoveredValue67 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue66));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue68 = (int)(recoveredValue34);
                              double recoveredValue69 = (double)(recoveredValue54);
                              double recoveredValue70 = (double)(recoveredValue55);
                              int recoveredValue71 = (int)(recoveredValue34);
                              recoveredValue10 = recoveredValue68;
                              recoveredValue11 = recoveredValue69;
                              recoveredValue12 = recoveredValue70;
                              recoveredValue13 = recoveredValue71;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue72 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue44));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(77);
                           int recoveredValue73 = (recoveredValue34 - 1);
                           byte recoveredValue74 = arg0[recoveredValue73];
                           int recoveredValue75 = (recoveredValue74 & 255);
                           int recoveredValue76 = (recoveredValue75 & 128);
                           if (recoveredValue76 == 0) {
                              int recoveredValue77 = (int)(recoveredValue34);
                              double recoveredValue78 = (double)(recoveredValue54);
                              double recoveredValue79 = (double)(recoveredValue55);
                              recoveredValue6 = recoveredValue77;
                              recoveredValue7 = recoveredValue78;
                              recoveredValue8 = recoveredValue79;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue80 = "z";
                              java.lang.StringBuilder recoveredValue81 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue80));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue82 = (int)(recoveredValue34);
                              double recoveredValue83 = (double)(recoveredValue54);
                              double recoveredValue84 = (double)(recoveredValue55);
                              int recoveredValue85 = (int)(recoveredValue34);
                              recoveredValue10 = recoveredValue82;
                              recoveredValue11 = recoveredValue83;
                              recoveredValue12 = recoveredValue84;
                              recoveredValue13 = recoveredValue85;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  }
                  }
                  case 1: {
                  com.spire.presentation.packages.sprsuja recoveredValue86 = arg1[recoveredValue10];
                  float recoveredValue87 = ((com.spire.presentation.packages.sprsuja)(recoveredValue86)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue88 = (double)(recoveredValue87);
                  double recoveredValue89 = this.spr_u2524__u25A5_((double)(recoveredValue88));
                  double recoveredValue90 = recoveredValue89;
                  com.spire.presentation.packages.sprsuja recoveredValue91 = arg1[recoveredValue10];
                  float recoveredValue92 = ((com.spire.presentation.packages.sprsuja)(recoveredValue91)).spr_u3181_();
                  int recoveredValue93 = recoveredValue10 + (1);
                  double recoveredValue94 = (double)(recoveredValue92);
                  double recoveredValue95 = this.spr_u2524__u25A5_((double)(recoveredValue94));
                  double recoveredValue96 = recoveredValue95;
                  char recoveredValue97 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                  if (recoveredValue97 != 76) {
                     java.lang.String recoveredValue98 = "\bltj?&9";
                     java.lang.String recoveredValue99 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                     java.lang.Object[] recoveredValue100 = new java.lang.Object[2];
                     java.lang.String recoveredValue101 = this.spr_u2022__u25A4_((double)(recoveredValue90));
                     ((java.lang.Object[])(recoveredValue100))[0] = recoveredValue101;
                     java.lang.String recoveredValue102 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                     ((java.lang.Object[])(recoveredValue100))[1] = recoveredValue102;
                     java.lang.String recoveredValue103 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue99), (java.lang.Object[])(recoveredValue100));
                     java.lang.String recoveredValue104 = recoveredValue103;
                     char recoveredValue105 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue105 != 108) {
                        java.lang.String recoveredValue106 = "y;%=nqh";
                        java.lang.String recoveredValue107 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
                        java.lang.Object[] recoveredValue108 = new java.lang.Object[2];
                        java.lang.String recoveredValue109 = this.spr_u2022__u25A4_((double)(recoveredValue90));
                        ((java.lang.Object[])(recoveredValue108))[0] = recoveredValue109;
                        java.lang.String recoveredValue110 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                        ((java.lang.Object[])(recoveredValue108))[1] = recoveredValue110;
                        java.lang.String recoveredValue111 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue107), (java.lang.Object[])(recoveredValue108));
                        java.lang.String recoveredValue112 = recoveredValue111;
                        double recoveredValue113 = recoveredValue90;
                        double recoveredValue114 = recoveredValue96;
                        int recoveredValue115 = ((java.lang.String)(recoveredValue104)).length();
                        int recoveredValue116 = ((java.lang.String)(recoveredValue112)).length();
                        if (recoveredValue115 > recoveredValue116) {
                           java.lang.StringBuilder recoveredValue117 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue112));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(108);
                           int recoveredValue118 = (recoveredValue93 - 1);
                           byte recoveredValue119 = arg0[recoveredValue118];
                           int recoveredValue120 = (recoveredValue119 & 255);
                           int recoveredValue121 = (recoveredValue120 & 128);
                           if (recoveredValue121 == 0) {
                              int recoveredValue122 = (int)(recoveredValue93);
                              double recoveredValue123 = (double)(recoveredValue113);
                              double recoveredValue124 = (double)(recoveredValue114);
                              recoveredValue6 = recoveredValue122;
                              recoveredValue7 = recoveredValue123;
                              recoveredValue8 = recoveredValue124;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue125 = "z";
                              java.lang.StringBuilder recoveredValue126 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue125));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue127 = (int)(recoveredValue93);
                              double recoveredValue128 = (double)(recoveredValue113);
                              double recoveredValue129 = (double)(recoveredValue114);
                              int recoveredValue130 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue127;
                              recoveredValue11 = recoveredValue128;
                              recoveredValue12 = recoveredValue129;
                              recoveredValue13 = recoveredValue130;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue131 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue104));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(76);
                           int recoveredValue132 = (recoveredValue93 - 1);
                           byte recoveredValue133 = arg0[recoveredValue132];
                           int recoveredValue134 = (recoveredValue133 & 255);
                           int recoveredValue135 = (recoveredValue134 & 128);
                           if (recoveredValue135 == 0) {
                              int recoveredValue136 = (int)(recoveredValue93);
                              double recoveredValue137 = (double)(recoveredValue113);
                              double recoveredValue138 = (double)(recoveredValue114);
                              recoveredValue6 = recoveredValue136;
                              recoveredValue7 = recoveredValue137;
                              recoveredValue8 = recoveredValue138;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue139 = "z";
                              java.lang.StringBuilder recoveredValue140 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue139));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue141 = (int)(recoveredValue93);
                              double recoveredValue142 = (double)(recoveredValue113);
                              double recoveredValue143 = (double)(recoveredValue114);
                              int recoveredValue144 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue141;
                              recoveredValue11 = recoveredValue142;
                              recoveredValue12 = recoveredValue143;
                              recoveredValue13 = recoveredValue144;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.StringBuilder recoveredValue146 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue147 = this.spr_u06E9__u25A5_((double)(recoveredValue90));
                        java.lang.StringBuilder recoveredValue148 = ((java.lang.StringBuilder)(recoveredValue146)).insert((int)(0), (java.lang.String)(recoveredValue147));
                        java.lang.String recoveredValue149 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                        java.lang.StringBuilder recoveredValue150 = ((java.lang.StringBuilder)(recoveredValue148)).append((java.lang.String)(recoveredValue149));
                        java.lang.String recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue150)).toString();
                        java.lang.String recoveredValue152 = recoveredValue151;
                        double recoveredValue153 = recoveredValue90;
                        double recoveredValue154 = recoveredValue96;
                        int recoveredValue155 = ((java.lang.String)(recoveredValue104)).length();
                        int recoveredValue156 = ((java.lang.String)(recoveredValue152)).length();
                        if (recoveredValue155 > recoveredValue156) {
                           java.lang.StringBuilder recoveredValue157 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue152));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(108);
                           int recoveredValue158 = (recoveredValue93 - 1);
                           byte recoveredValue159 = arg0[recoveredValue158];
                           int recoveredValue160 = (recoveredValue159 & 255);
                           int recoveredValue161 = (recoveredValue160 & 128);
                           if (recoveredValue161 == 0) {
                              int recoveredValue162 = (int)(recoveredValue93);
                              double recoveredValue163 = (double)(recoveredValue153);
                              double recoveredValue164 = (double)(recoveredValue154);
                              recoveredValue6 = recoveredValue162;
                              recoveredValue7 = recoveredValue163;
                              recoveredValue8 = recoveredValue164;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue165 = "z";
                              java.lang.StringBuilder recoveredValue166 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue165));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue167 = (int)(recoveredValue93);
                              double recoveredValue168 = (double)(recoveredValue153);
                              double recoveredValue169 = (double)(recoveredValue154);
                              int recoveredValue170 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue167;
                              recoveredValue11 = recoveredValue168;
                              recoveredValue12 = recoveredValue169;
                              recoveredValue13 = recoveredValue170;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue171 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue104));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(76);
                           int recoveredValue172 = (recoveredValue93 - 1);
                           byte recoveredValue173 = arg0[recoveredValue172];
                           int recoveredValue174 = (recoveredValue173 & 255);
                           int recoveredValue175 = (recoveredValue174 & 128);
                           if (recoveredValue175 == 0) {
                              int recoveredValue176 = (int)(recoveredValue93);
                              double recoveredValue177 = (double)(recoveredValue153);
                              double recoveredValue178 = (double)(recoveredValue154);
                              recoveredValue6 = recoveredValue176;
                              recoveredValue7 = recoveredValue177;
                              recoveredValue8 = recoveredValue178;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue179 = "z";
                              java.lang.StringBuilder recoveredValue180 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue179));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue181 = (int)(recoveredValue93);
                              double recoveredValue182 = (double)(recoveredValue153);
                              double recoveredValue183 = (double)(recoveredValue154);
                              int recoveredValue184 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue181;
                              recoveredValue11 = recoveredValue182;
                              recoveredValue12 = recoveredValue183;
                              recoveredValue13 = recoveredValue184;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  } else {
                     java.lang.StringBuilder recoveredValue186 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue187 = this.spr_u06E9__u25A5_((double)(recoveredValue90));
                     java.lang.StringBuilder recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue186)).insert((int)(0), (java.lang.String)(recoveredValue187));
                     java.lang.String recoveredValue189 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                     java.lang.StringBuilder recoveredValue190 = ((java.lang.StringBuilder)(recoveredValue188)).append((java.lang.String)(recoveredValue189));
                     java.lang.String recoveredValue191 = ((java.lang.StringBuilder)(recoveredValue190)).toString();
                     java.lang.String recoveredValue192 = recoveredValue191;
                     char recoveredValue193 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue193 != 108) {
                        java.lang.String recoveredValue194 = "y;%=nqh";
                        java.lang.String recoveredValue195 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue194));
                        java.lang.Object[] recoveredValue196 = new java.lang.Object[2];
                        java.lang.String recoveredValue197 = this.spr_u2022__u25A4_((double)(recoveredValue90));
                        ((java.lang.Object[])(recoveredValue196))[0] = recoveredValue197;
                        java.lang.String recoveredValue198 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                        ((java.lang.Object[])(recoveredValue196))[1] = recoveredValue198;
                        java.lang.String recoveredValue199 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue195), (java.lang.Object[])(recoveredValue196));
                        java.lang.String recoveredValue200 = recoveredValue199;
                        double recoveredValue201 = recoveredValue90;
                        double recoveredValue202 = recoveredValue96;
                        int recoveredValue203 = ((java.lang.String)(recoveredValue192)).length();
                        int recoveredValue204 = ((java.lang.String)(recoveredValue200)).length();
                        if (recoveredValue203 > recoveredValue204) {
                           java.lang.StringBuilder recoveredValue205 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue200));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(108);
                           int recoveredValue206 = (recoveredValue93 - 1);
                           byte recoveredValue207 = arg0[recoveredValue206];
                           int recoveredValue208 = (recoveredValue207 & 255);
                           int recoveredValue209 = (recoveredValue208 & 128);
                           if (recoveredValue209 == 0) {
                              int recoveredValue210 = (int)(recoveredValue93);
                              double recoveredValue211 = (double)(recoveredValue201);
                              double recoveredValue212 = (double)(recoveredValue202);
                              recoveredValue6 = recoveredValue210;
                              recoveredValue7 = recoveredValue211;
                              recoveredValue8 = recoveredValue212;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue213 = "z";
                              java.lang.StringBuilder recoveredValue214 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue213));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue215 = (int)(recoveredValue93);
                              double recoveredValue216 = (double)(recoveredValue201);
                              double recoveredValue217 = (double)(recoveredValue202);
                              int recoveredValue218 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue215;
                              recoveredValue11 = recoveredValue216;
                              recoveredValue12 = recoveredValue217;
                              recoveredValue13 = recoveredValue218;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue219 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue192));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(76);
                           int recoveredValue220 = (recoveredValue93 - 1);
                           byte recoveredValue221 = arg0[recoveredValue220];
                           int recoveredValue222 = (recoveredValue221 & 255);
                           int recoveredValue223 = (recoveredValue222 & 128);
                           if (recoveredValue223 == 0) {
                              int recoveredValue224 = (int)(recoveredValue93);
                              double recoveredValue225 = (double)(recoveredValue201);
                              double recoveredValue226 = (double)(recoveredValue202);
                              recoveredValue6 = recoveredValue224;
                              recoveredValue7 = recoveredValue225;
                              recoveredValue8 = recoveredValue226;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue227 = "z";
                              java.lang.StringBuilder recoveredValue228 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue227));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue229 = (int)(recoveredValue93);
                              double recoveredValue230 = (double)(recoveredValue201);
                              double recoveredValue231 = (double)(recoveredValue202);
                              int recoveredValue232 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue229;
                              recoveredValue11 = recoveredValue230;
                              recoveredValue12 = recoveredValue231;
                              recoveredValue13 = recoveredValue232;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.StringBuilder recoveredValue234 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue235 = this.spr_u06E9__u25A5_((double)(recoveredValue90));
                        java.lang.StringBuilder recoveredValue236 = ((java.lang.StringBuilder)(recoveredValue234)).insert((int)(0), (java.lang.String)(recoveredValue235));
                        java.lang.String recoveredValue237 = this.spr_u06E9__u25A5_((double)(recoveredValue96));
                        java.lang.StringBuilder recoveredValue238 = ((java.lang.StringBuilder)(recoveredValue236)).append((java.lang.String)(recoveredValue237));
                        java.lang.String recoveredValue239 = ((java.lang.StringBuilder)(recoveredValue238)).toString();
                        java.lang.String recoveredValue240 = recoveredValue239;
                        double recoveredValue241 = recoveredValue90;
                        double recoveredValue242 = recoveredValue96;
                        int recoveredValue243 = ((java.lang.String)(recoveredValue192)).length();
                        int recoveredValue244 = ((java.lang.String)(recoveredValue240)).length();
                        if (recoveredValue243 > recoveredValue244) {
                           java.lang.StringBuilder recoveredValue245 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue240));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(108);
                           int recoveredValue246 = (recoveredValue93 - 1);
                           byte recoveredValue247 = arg0[recoveredValue246];
                           int recoveredValue248 = (recoveredValue247 & 255);
                           int recoveredValue249 = (recoveredValue248 & 128);
                           if (recoveredValue249 == 0) {
                              int recoveredValue250 = (int)(recoveredValue93);
                              double recoveredValue251 = (double)(recoveredValue241);
                              double recoveredValue252 = (double)(recoveredValue242);
                              recoveredValue6 = recoveredValue250;
                              recoveredValue7 = recoveredValue251;
                              recoveredValue8 = recoveredValue252;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue253 = "z";
                              java.lang.StringBuilder recoveredValue254 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue253));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue255 = (int)(recoveredValue93);
                              double recoveredValue256 = (double)(recoveredValue241);
                              double recoveredValue257 = (double)(recoveredValue242);
                              int recoveredValue258 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue255;
                              recoveredValue11 = recoveredValue256;
                              recoveredValue12 = recoveredValue257;
                              recoveredValue13 = recoveredValue258;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue259 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue192));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(76);
                           int recoveredValue260 = (recoveredValue93 - 1);
                           byte recoveredValue261 = arg0[recoveredValue260];
                           int recoveredValue262 = (recoveredValue261 & 255);
                           int recoveredValue263 = (recoveredValue262 & 128);
                           if (recoveredValue263 == 0) {
                              int recoveredValue264 = (int)(recoveredValue93);
                              double recoveredValue265 = (double)(recoveredValue241);
                              double recoveredValue266 = (double)(recoveredValue242);
                              recoveredValue6 = recoveredValue264;
                              recoveredValue7 = recoveredValue265;
                              recoveredValue8 = recoveredValue266;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue267 = "z";
                              java.lang.StringBuilder recoveredValue268 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue267));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue269 = (int)(recoveredValue93);
                              double recoveredValue270 = (double)(recoveredValue241);
                              double recoveredValue271 = (double)(recoveredValue242);
                              int recoveredValue272 = (int)(recoveredValue93);
                              recoveredValue10 = recoveredValue269;
                              recoveredValue11 = recoveredValue270;
                              recoveredValue12 = recoveredValue271;
                              recoveredValue13 = recoveredValue272;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprsuja recoveredValue273 = arg1[recoveredValue10];
                  float recoveredValue274 = ((com.spire.presentation.packages.sprsuja)(recoveredValue273)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue275 = (double)(recoveredValue274);
                  double recoveredValue276 = this.spr_u2524__u25A5_((double)(recoveredValue275));
                  double recoveredValue277 = recoveredValue276;
                  com.spire.presentation.packages.sprsuja recoveredValue278 = arg1[recoveredValue10];
                  float recoveredValue279 = ((com.spire.presentation.packages.sprsuja)(recoveredValue278)).spr_u3181_();
                  int recoveredValue280 = recoveredValue10 + (1);
                  double recoveredValue281 = (double)(recoveredValue279);
                  double recoveredValue282 = this.spr_u2524__u25A5_((double)(recoveredValue281));
                  double recoveredValue283 = recoveredValue282;
                  com.spire.presentation.packages.sprsuja recoveredValue284 = arg1[recoveredValue280];
                  float recoveredValue285 = ((com.spire.presentation.packages.sprsuja)(recoveredValue284)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue286 = (double)(recoveredValue285);
                  double recoveredValue287 = this.spr_u2524__u25A5_((double)(recoveredValue286));
                  double recoveredValue288 = recoveredValue287;
                  com.spire.presentation.packages.sprsuja recoveredValue289 = arg1[recoveredValue280];
                  float recoveredValue290 = ((com.spire.presentation.packages.sprsuja)(recoveredValue289)).spr_u3181_();
                  int recoveredValue291 = recoveredValue280 + (1);
                  double recoveredValue292 = (double)(recoveredValue290);
                  double recoveredValue293 = this.spr_u2524__u25A5_((double)(recoveredValue292));
                  double recoveredValue294 = recoveredValue293;
                  char recoveredValue295 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                  if (recoveredValue295 != 81) {
                     java.lang.String recoveredValue296 = "D;%=nqh;'=nsh";
                     java.lang.String recoveredValue297 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue296));
                     java.lang.Object[] recoveredValue298 = new java.lang.Object[4];
                     java.lang.String recoveredValue299 = this.spr_u2022__u25A4_((double)(recoveredValue277));
                     ((java.lang.Object[])(recoveredValue298))[0] = recoveredValue299;
                     java.lang.String recoveredValue300 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                     ((java.lang.Object[])(recoveredValue298))[1] = recoveredValue300;
                     java.lang.String recoveredValue301 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                     ((java.lang.Object[])(recoveredValue298))[2] = recoveredValue301;
                     java.lang.String recoveredValue302 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                     ((java.lang.Object[])(recoveredValue298))[3] = recoveredValue302;
                     java.lang.String recoveredValue303 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue297), (java.lang.Object[])(recoveredValue298));
                     java.lang.String recoveredValue304 = recoveredValue303;
                     char recoveredValue305 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue305 != 113) {
                        java.lang.String recoveredValue306 = "d;%=nqh;'=nsh";
                        java.lang.String recoveredValue307 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue306));
                        java.lang.Object[] recoveredValue308 = new java.lang.Object[4];
                        java.lang.String recoveredValue309 = this.spr_u2022__u25A4_((double)(recoveredValue277));
                        ((java.lang.Object[])(recoveredValue308))[0] = recoveredValue309;
                        java.lang.String recoveredValue310 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                        ((java.lang.Object[])(recoveredValue308))[1] = recoveredValue310;
                        java.lang.String recoveredValue311 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                        ((java.lang.Object[])(recoveredValue308))[2] = recoveredValue311;
                        java.lang.String recoveredValue312 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                        ((java.lang.Object[])(recoveredValue308))[3] = recoveredValue312;
                        java.lang.String recoveredValue313 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue307), (java.lang.Object[])(recoveredValue308));
                        java.lang.String recoveredValue314 = recoveredValue313;
                        double recoveredValue315 = recoveredValue288;
                        double recoveredValue316 = recoveredValue294;
                        int recoveredValue317 = ((java.lang.String)(recoveredValue304)).length();
                        int recoveredValue318 = ((java.lang.String)(recoveredValue314)).length();
                        if (recoveredValue317 > recoveredValue318) {
                           java.lang.StringBuilder recoveredValue319 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue314));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(113);
                           int recoveredValue320 = recoveredValue291 + (2);
                           int recoveredValue321 = (recoveredValue320 - 1);
                           byte recoveredValue322 = arg0[recoveredValue321];
                           int recoveredValue323 = (recoveredValue322 & 255);
                           int recoveredValue324 = (recoveredValue323 & 128);
                           if (recoveredValue324 == 0) {
                              int recoveredValue325 = (int)(recoveredValue320);
                              double recoveredValue326 = (double)(recoveredValue315);
                              double recoveredValue327 = (double)(recoveredValue316);
                              recoveredValue6 = recoveredValue325;
                              recoveredValue7 = recoveredValue326;
                              recoveredValue8 = recoveredValue327;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue328 = "z";
                              java.lang.StringBuilder recoveredValue329 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue328));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue330 = (int)(recoveredValue320);
                              double recoveredValue331 = (double)(recoveredValue315);
                              double recoveredValue332 = (double)(recoveredValue316);
                              int recoveredValue333 = (int)(recoveredValue320);
                              recoveredValue10 = recoveredValue330;
                              recoveredValue11 = recoveredValue331;
                              recoveredValue12 = recoveredValue332;
                              recoveredValue13 = recoveredValue333;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue334 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue304));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(81);
                           int recoveredValue335 = recoveredValue291 + (2);
                           int recoveredValue336 = (recoveredValue335 - 1);
                           byte recoveredValue337 = arg0[recoveredValue336];
                           int recoveredValue338 = (recoveredValue337 & 255);
                           int recoveredValue339 = (recoveredValue338 & 128);
                           if (recoveredValue339 == 0) {
                              int recoveredValue340 = (int)(recoveredValue335);
                              double recoveredValue341 = (double)(recoveredValue315);
                              double recoveredValue342 = (double)(recoveredValue316);
                              recoveredValue6 = recoveredValue340;
                              recoveredValue7 = recoveredValue341;
                              recoveredValue8 = recoveredValue342;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue343 = "z";
                              java.lang.StringBuilder recoveredValue344 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue343));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue345 = (int)(recoveredValue335);
                              double recoveredValue346 = (double)(recoveredValue315);
                              double recoveredValue347 = (double)(recoveredValue316);
                              int recoveredValue348 = (int)(recoveredValue335);
                              recoveredValue10 = recoveredValue345;
                              recoveredValue11 = recoveredValue346;
                              recoveredValue12 = recoveredValue347;
                              recoveredValue13 = recoveredValue348;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue349 = "ltj?&9lvj?$9";
                        java.lang.String recoveredValue350 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue349));
                        java.lang.Object[] recoveredValue351 = new java.lang.Object[4];
                        java.lang.String recoveredValue352 = this.spr_u06E9__u25A5_((double)(recoveredValue277));
                        ((java.lang.Object[])(recoveredValue351))[0] = recoveredValue352;
                        java.lang.String recoveredValue353 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                        ((java.lang.Object[])(recoveredValue351))[1] = recoveredValue353;
                        java.lang.String recoveredValue354 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                        ((java.lang.Object[])(recoveredValue351))[2] = recoveredValue354;
                        java.lang.String recoveredValue355 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                        ((java.lang.Object[])(recoveredValue351))[3] = recoveredValue355;
                        java.lang.String recoveredValue356 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue350), (java.lang.Object[])(recoveredValue351));
                        java.lang.String recoveredValue357 = recoveredValue356;
                        double recoveredValue358 = recoveredValue288;
                        double recoveredValue359 = recoveredValue294;
                        int recoveredValue360 = ((java.lang.String)(recoveredValue304)).length();
                        int recoveredValue361 = ((java.lang.String)(recoveredValue357)).length();
                        if (recoveredValue360 > recoveredValue361) {
                           java.lang.StringBuilder recoveredValue362 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue357));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(113);
                           int recoveredValue363 = recoveredValue291 + (2);
                           int recoveredValue364 = (recoveredValue363 - 1);
                           byte recoveredValue365 = arg0[recoveredValue364];
                           int recoveredValue366 = (recoveredValue365 & 255);
                           int recoveredValue367 = (recoveredValue366 & 128);
                           if (recoveredValue367 == 0) {
                              int recoveredValue368 = (int)(recoveredValue363);
                              double recoveredValue369 = (double)(recoveredValue358);
                              double recoveredValue370 = (double)(recoveredValue359);
                              recoveredValue6 = recoveredValue368;
                              recoveredValue7 = recoveredValue369;
                              recoveredValue8 = recoveredValue370;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue371 = "z";
                              java.lang.StringBuilder recoveredValue372 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue371));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue373 = (int)(recoveredValue363);
                              double recoveredValue374 = (double)(recoveredValue358);
                              double recoveredValue375 = (double)(recoveredValue359);
                              int recoveredValue376 = (int)(recoveredValue363);
                              recoveredValue10 = recoveredValue373;
                              recoveredValue11 = recoveredValue374;
                              recoveredValue12 = recoveredValue375;
                              recoveredValue13 = recoveredValue376;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue377 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue304));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(81);
                           int recoveredValue378 = recoveredValue291 + (2);
                           int recoveredValue379 = (recoveredValue378 - 1);
                           byte recoveredValue380 = arg0[recoveredValue379];
                           int recoveredValue381 = (recoveredValue380 & 255);
                           int recoveredValue382 = (recoveredValue381 & 128);
                           if (recoveredValue382 == 0) {
                              int recoveredValue383 = (int)(recoveredValue378);
                              double recoveredValue384 = (double)(recoveredValue358);
                              double recoveredValue385 = (double)(recoveredValue359);
                              recoveredValue6 = recoveredValue383;
                              recoveredValue7 = recoveredValue384;
                              recoveredValue8 = recoveredValue385;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue386 = "z";
                              java.lang.StringBuilder recoveredValue387 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue386));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue388 = (int)(recoveredValue378);
                              double recoveredValue389 = (double)(recoveredValue358);
                              double recoveredValue390 = (double)(recoveredValue359);
                              int recoveredValue391 = (int)(recoveredValue378);
                              recoveredValue10 = recoveredValue388;
                              recoveredValue11 = recoveredValue389;
                              recoveredValue12 = recoveredValue390;
                              recoveredValue13 = recoveredValue391;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue392 = "ltj?&9lvj?$9";
                     java.lang.String recoveredValue393 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue392));
                     java.lang.Object[] recoveredValue394 = new java.lang.Object[4];
                     java.lang.String recoveredValue395 = this.spr_u06E9__u25A5_((double)(recoveredValue277));
                     ((java.lang.Object[])(recoveredValue394))[0] = recoveredValue395;
                     java.lang.String recoveredValue396 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                     ((java.lang.Object[])(recoveredValue394))[1] = recoveredValue396;
                     java.lang.String recoveredValue397 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                     ((java.lang.Object[])(recoveredValue394))[2] = recoveredValue397;
                     java.lang.String recoveredValue398 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                     ((java.lang.Object[])(recoveredValue394))[3] = recoveredValue398;
                     java.lang.String recoveredValue399 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue393), (java.lang.Object[])(recoveredValue394));
                     java.lang.String recoveredValue400 = recoveredValue399;
                     char recoveredValue401 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue401 != 113) {
                        java.lang.String recoveredValue402 = "d;%=nqh;'=nsh";
                        java.lang.String recoveredValue403 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue402));
                        java.lang.Object[] recoveredValue404 = new java.lang.Object[4];
                        java.lang.String recoveredValue405 = this.spr_u2022__u25A4_((double)(recoveredValue277));
                        ((java.lang.Object[])(recoveredValue404))[0] = recoveredValue405;
                        java.lang.String recoveredValue406 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                        ((java.lang.Object[])(recoveredValue404))[1] = recoveredValue406;
                        java.lang.String recoveredValue407 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                        ((java.lang.Object[])(recoveredValue404))[2] = recoveredValue407;
                        java.lang.String recoveredValue408 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                        ((java.lang.Object[])(recoveredValue404))[3] = recoveredValue408;
                        java.lang.String recoveredValue409 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue403), (java.lang.Object[])(recoveredValue404));
                        java.lang.String recoveredValue410 = recoveredValue409;
                        double recoveredValue411 = recoveredValue288;
                        double recoveredValue412 = recoveredValue294;
                        int recoveredValue413 = ((java.lang.String)(recoveredValue400)).length();
                        int recoveredValue414 = ((java.lang.String)(recoveredValue410)).length();
                        if (recoveredValue413 > recoveredValue414) {
                           java.lang.StringBuilder recoveredValue415 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue410));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(113);
                           int recoveredValue416 = recoveredValue291 + (2);
                           int recoveredValue417 = (recoveredValue416 - 1);
                           byte recoveredValue418 = arg0[recoveredValue417];
                           int recoveredValue419 = (recoveredValue418 & 255);
                           int recoveredValue420 = (recoveredValue419 & 128);
                           if (recoveredValue420 == 0) {
                              int recoveredValue421 = (int)(recoveredValue416);
                              double recoveredValue422 = (double)(recoveredValue411);
                              double recoveredValue423 = (double)(recoveredValue412);
                              recoveredValue6 = recoveredValue421;
                              recoveredValue7 = recoveredValue422;
                              recoveredValue8 = recoveredValue423;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue424 = "z";
                              java.lang.StringBuilder recoveredValue425 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue424));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue426 = (int)(recoveredValue416);
                              double recoveredValue427 = (double)(recoveredValue411);
                              double recoveredValue428 = (double)(recoveredValue412);
                              int recoveredValue429 = (int)(recoveredValue416);
                              recoveredValue10 = recoveredValue426;
                              recoveredValue11 = recoveredValue427;
                              recoveredValue12 = recoveredValue428;
                              recoveredValue13 = recoveredValue429;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue430 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue400));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(81);
                           int recoveredValue431 = recoveredValue291 + (2);
                           int recoveredValue432 = (recoveredValue431 - 1);
                           byte recoveredValue433 = arg0[recoveredValue432];
                           int recoveredValue434 = (recoveredValue433 & 255);
                           int recoveredValue435 = (recoveredValue434 & 128);
                           if (recoveredValue435 == 0) {
                              int recoveredValue436 = (int)(recoveredValue431);
                              double recoveredValue437 = (double)(recoveredValue411);
                              double recoveredValue438 = (double)(recoveredValue412);
                              recoveredValue6 = recoveredValue436;
                              recoveredValue7 = recoveredValue437;
                              recoveredValue8 = recoveredValue438;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue439 = "z";
                              java.lang.StringBuilder recoveredValue440 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue439));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue441 = (int)(recoveredValue431);
                              double recoveredValue442 = (double)(recoveredValue411);
                              double recoveredValue443 = (double)(recoveredValue412);
                              int recoveredValue444 = (int)(recoveredValue431);
                              recoveredValue10 = recoveredValue441;
                              recoveredValue11 = recoveredValue442;
                              recoveredValue12 = recoveredValue443;
                              recoveredValue13 = recoveredValue444;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue445 = "ltj?&9lvj?$9";
                        java.lang.String recoveredValue446 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue445));
                        java.lang.Object[] recoveredValue447 = new java.lang.Object[4];
                        java.lang.String recoveredValue448 = this.spr_u06E9__u25A5_((double)(recoveredValue277));
                        ((java.lang.Object[])(recoveredValue447))[0] = recoveredValue448;
                        java.lang.String recoveredValue449 = this.spr_u06E9__u25A5_((double)(recoveredValue283));
                        ((java.lang.Object[])(recoveredValue447))[1] = recoveredValue449;
                        java.lang.String recoveredValue450 = this.spr_u06E9__u25A5_((double)(recoveredValue288));
                        ((java.lang.Object[])(recoveredValue447))[2] = recoveredValue450;
                        java.lang.String recoveredValue451 = this.spr_u06E9__u25A5_((double)(recoveredValue294));
                        ((java.lang.Object[])(recoveredValue447))[3] = recoveredValue451;
                        java.lang.String recoveredValue452 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue446), (java.lang.Object[])(recoveredValue447));
                        java.lang.String recoveredValue453 = recoveredValue452;
                        double recoveredValue454 = recoveredValue288;
                        double recoveredValue455 = recoveredValue294;
                        int recoveredValue456 = ((java.lang.String)(recoveredValue400)).length();
                        int recoveredValue457 = ((java.lang.String)(recoveredValue453)).length();
                        if (recoveredValue456 > recoveredValue457) {
                           java.lang.StringBuilder recoveredValue458 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue453));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(113);
                           int recoveredValue459 = recoveredValue291 + (2);
                           int recoveredValue460 = (recoveredValue459 - 1);
                           byte recoveredValue461 = arg0[recoveredValue460];
                           int recoveredValue462 = (recoveredValue461 & 255);
                           int recoveredValue463 = (recoveredValue462 & 128);
                           if (recoveredValue463 == 0) {
                              int recoveredValue464 = (int)(recoveredValue459);
                              double recoveredValue465 = (double)(recoveredValue454);
                              double recoveredValue466 = (double)(recoveredValue455);
                              recoveredValue6 = recoveredValue464;
                              recoveredValue7 = recoveredValue465;
                              recoveredValue8 = recoveredValue466;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue467 = "z";
                              java.lang.StringBuilder recoveredValue468 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue467));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue469 = (int)(recoveredValue459);
                              double recoveredValue470 = (double)(recoveredValue454);
                              double recoveredValue471 = (double)(recoveredValue455);
                              int recoveredValue472 = (int)(recoveredValue459);
                              recoveredValue10 = recoveredValue469;
                              recoveredValue11 = recoveredValue470;
                              recoveredValue12 = recoveredValue471;
                              recoveredValue13 = recoveredValue472;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue473 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue400));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(81);
                           int recoveredValue474 = recoveredValue291 + (2);
                           int recoveredValue475 = (recoveredValue474 - 1);
                           byte recoveredValue476 = arg0[recoveredValue475];
                           int recoveredValue477 = (recoveredValue476 & 255);
                           int recoveredValue478 = (recoveredValue477 & 128);
                           if (recoveredValue478 == 0) {
                              int recoveredValue479 = (int)(recoveredValue474);
                              double recoveredValue480 = (double)(recoveredValue454);
                              double recoveredValue481 = (double)(recoveredValue455);
                              recoveredValue6 = recoveredValue479;
                              recoveredValue7 = recoveredValue480;
                              recoveredValue8 = recoveredValue481;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue482 = "z";
                              java.lang.StringBuilder recoveredValue483 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue482));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue484 = (int)(recoveredValue474);
                              double recoveredValue485 = (double)(recoveredValue454);
                              double recoveredValue486 = (double)(recoveredValue455);
                              int recoveredValue487 = (int)(recoveredValue474);
                              recoveredValue10 = recoveredValue484;
                              recoveredValue11 = recoveredValue485;
                              recoveredValue12 = recoveredValue486;
                              recoveredValue13 = recoveredValue487;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  }
                  }
                  case 3: {
                  com.spire.presentation.packages.sprsuja recoveredValue488 = arg1[recoveredValue10];
                  float recoveredValue489 = ((com.spire.presentation.packages.sprsuja)(recoveredValue488)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue490 = (double)(recoveredValue489);
                  double recoveredValue491 = this.spr_u2524__u25A5_((double)(recoveredValue490));
                  double recoveredValue492 = recoveredValue491;
                  com.spire.presentation.packages.sprsuja recoveredValue493 = arg1[recoveredValue10];
                  float recoveredValue494 = ((com.spire.presentation.packages.sprsuja)(recoveredValue493)).spr_u3181_();
                  int recoveredValue495 = recoveredValue10 + (1);
                  double recoveredValue496 = (double)(recoveredValue494);
                  double recoveredValue497 = this.spr_u2524__u25A5_((double)(recoveredValue496));
                  double recoveredValue498 = recoveredValue497;
                  com.spire.presentation.packages.sprsuja recoveredValue499 = arg1[recoveredValue495];
                  float recoveredValue500 = ((com.spire.presentation.packages.sprsuja)(recoveredValue499)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue501 = (double)(recoveredValue500);
                  double recoveredValue502 = this.spr_u2524__u25A5_((double)(recoveredValue501));
                  double recoveredValue503 = recoveredValue502;
                  com.spire.presentation.packages.sprsuja recoveredValue504 = arg1[recoveredValue495];
                  float recoveredValue505 = ((com.spire.presentation.packages.sprsuja)(recoveredValue504)).spr_u3181_();
                  int recoveredValue506 = recoveredValue495 + (1);
                  double recoveredValue507 = (double)(recoveredValue505);
                  double recoveredValue508 = this.spr_u2524__u25A5_((double)(recoveredValue507));
                  double recoveredValue509 = recoveredValue508;
                  com.spire.presentation.packages.sprsuja recoveredValue510 = arg1[recoveredValue506];
                  float recoveredValue511 = ((com.spire.presentation.packages.sprsuja)(recoveredValue510)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue512 = (double)(recoveredValue511);
                  double recoveredValue513 = this.spr_u2524__u25A5_((double)(recoveredValue512));
                  double recoveredValue514 = recoveredValue513;
                  com.spire.presentation.packages.sprsuja recoveredValue515 = arg1[recoveredValue506];
                  float recoveredValue516 = ((com.spire.presentation.packages.sprsuja)(recoveredValue515)).spr_u3181_();
                  int recoveredValue517 = recoveredValue506 + (1);
                  double recoveredValue518 = (double)(recoveredValue516);
                  double recoveredValue519 = this.spr_u2524__u25A5_((double)(recoveredValue518));
                  double recoveredValue520 = recoveredValue519;
                  char recoveredValue521 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                  if (recoveredValue521 != 67) {
                     java.lang.String recoveredValue522 = "V;%=nqh;'=nsh;!=nuh";
                     java.lang.String recoveredValue523 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue522));
                     java.lang.Object[] recoveredValue524 = new java.lang.Object[6];
                     java.lang.String recoveredValue525 = this.spr_u2022__u25A4_((double)(recoveredValue492));
                     ((java.lang.Object[])(recoveredValue524))[0] = recoveredValue525;
                     java.lang.String recoveredValue526 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                     ((java.lang.Object[])(recoveredValue524))[1] = recoveredValue526;
                     java.lang.String recoveredValue527 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                     ((java.lang.Object[])(recoveredValue524))[2] = recoveredValue527;
                     java.lang.String recoveredValue528 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                     ((java.lang.Object[])(recoveredValue524))[3] = recoveredValue528;
                     java.lang.String recoveredValue529 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                     ((java.lang.Object[])(recoveredValue524))[4] = recoveredValue529;
                     java.lang.String recoveredValue530 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                     ((java.lang.Object[])(recoveredValue524))[5] = recoveredValue530;
                     java.lang.String recoveredValue531 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue523), (java.lang.Object[])(recoveredValue524));
                     java.lang.String recoveredValue532 = recoveredValue531;
                     char recoveredValue533 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue533 != 99) {
                        java.lang.String recoveredValue534 = "v;%=nqh;'=nsh;!=nuh";
                        java.lang.String recoveredValue535 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue534));
                        java.lang.Object[] recoveredValue536 = new java.lang.Object[6];
                        java.lang.String recoveredValue537 = this.spr_u2022__u25A4_((double)(recoveredValue492));
                        ((java.lang.Object[])(recoveredValue536))[0] = recoveredValue537;
                        java.lang.String recoveredValue538 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                        ((java.lang.Object[])(recoveredValue536))[1] = recoveredValue538;
                        java.lang.String recoveredValue539 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                        ((java.lang.Object[])(recoveredValue536))[2] = recoveredValue539;
                        java.lang.String recoveredValue540 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                        ((java.lang.Object[])(recoveredValue536))[3] = recoveredValue540;
                        java.lang.String recoveredValue541 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                        ((java.lang.Object[])(recoveredValue536))[4] = recoveredValue541;
                        java.lang.String recoveredValue542 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                        ((java.lang.Object[])(recoveredValue536))[5] = recoveredValue542;
                        java.lang.String recoveredValue543 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue535), (java.lang.Object[])(recoveredValue536));
                        java.lang.String recoveredValue544 = recoveredValue543;
                        double recoveredValue545 = recoveredValue514;
                        double recoveredValue546 = recoveredValue520;
                        int recoveredValue547 = ((java.lang.String)(recoveredValue532)).length();
                        int recoveredValue548 = ((java.lang.String)(recoveredValue544)).length();
                        if (recoveredValue547 > recoveredValue548) {
                           java.lang.StringBuilder recoveredValue549 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue544));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(99);
                           int recoveredValue550 = (recoveredValue517 - 1);
                           byte recoveredValue551 = arg0[recoveredValue550];
                           int recoveredValue552 = (recoveredValue551 & 255);
                           int recoveredValue553 = (recoveredValue552 & 128);
                           if (recoveredValue553 == 0) {
                              int recoveredValue554 = (int)(recoveredValue517);
                              double recoveredValue555 = (double)(recoveredValue545);
                              double recoveredValue556 = (double)(recoveredValue546);
                              recoveredValue6 = recoveredValue554;
                              recoveredValue7 = recoveredValue555;
                              recoveredValue8 = recoveredValue556;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue557 = "z";
                              java.lang.StringBuilder recoveredValue558 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue557));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue559 = (int)(recoveredValue517);
                              double recoveredValue560 = (double)(recoveredValue545);
                              double recoveredValue561 = (double)(recoveredValue546);
                              int recoveredValue562 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue559;
                              recoveredValue11 = recoveredValue560;
                              recoveredValue12 = recoveredValue561;
                              recoveredValue13 = recoveredValue562;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue563 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue532));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(67);
                           int recoveredValue564 = (recoveredValue517 - 1);
                           byte recoveredValue565 = arg0[recoveredValue564];
                           int recoveredValue566 = (recoveredValue565 & 255);
                           int recoveredValue567 = (recoveredValue566 & 128);
                           if (recoveredValue567 == 0) {
                              int recoveredValue568 = (int)(recoveredValue517);
                              double recoveredValue569 = (double)(recoveredValue545);
                              double recoveredValue570 = (double)(recoveredValue546);
                              recoveredValue6 = recoveredValue568;
                              recoveredValue7 = recoveredValue569;
                              recoveredValue8 = recoveredValue570;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue571 = "z";
                              java.lang.StringBuilder recoveredValue572 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue571));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue573 = (int)(recoveredValue517);
                              double recoveredValue574 = (double)(recoveredValue545);
                              double recoveredValue575 = (double)(recoveredValue546);
                              int recoveredValue576 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue573;
                              recoveredValue11 = recoveredValue574;
                              recoveredValue12 = recoveredValue575;
                              recoveredValue13 = recoveredValue576;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue577 = "ltj?&9lvj?$9lpj?\"9";
                        java.lang.String recoveredValue578 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue577));
                        java.lang.Object[] recoveredValue579 = new java.lang.Object[6];
                        java.lang.String recoveredValue580 = this.spr_u06E9__u25A5_((double)(recoveredValue492));
                        ((java.lang.Object[])(recoveredValue579))[0] = recoveredValue580;
                        java.lang.String recoveredValue581 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                        ((java.lang.Object[])(recoveredValue579))[1] = recoveredValue581;
                        java.lang.String recoveredValue582 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                        ((java.lang.Object[])(recoveredValue579))[2] = recoveredValue582;
                        java.lang.String recoveredValue583 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                        ((java.lang.Object[])(recoveredValue579))[3] = recoveredValue583;
                        java.lang.String recoveredValue584 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                        ((java.lang.Object[])(recoveredValue579))[4] = recoveredValue584;
                        java.lang.String recoveredValue585 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                        ((java.lang.Object[])(recoveredValue579))[5] = recoveredValue585;
                        java.lang.String recoveredValue586 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue578), (java.lang.Object[])(recoveredValue579));
                        java.lang.String recoveredValue587 = recoveredValue586;
                        double recoveredValue588 = recoveredValue514;
                        double recoveredValue589 = recoveredValue520;
                        int recoveredValue590 = ((java.lang.String)(recoveredValue532)).length();
                        int recoveredValue591 = ((java.lang.String)(recoveredValue587)).length();
                        if (recoveredValue590 > recoveredValue591) {
                           java.lang.StringBuilder recoveredValue592 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue587));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(99);
                           int recoveredValue593 = (recoveredValue517 - 1);
                           byte recoveredValue594 = arg0[recoveredValue593];
                           int recoveredValue595 = (recoveredValue594 & 255);
                           int recoveredValue596 = (recoveredValue595 & 128);
                           if (recoveredValue596 == 0) {
                              int recoveredValue597 = (int)(recoveredValue517);
                              double recoveredValue598 = (double)(recoveredValue588);
                              double recoveredValue599 = (double)(recoveredValue589);
                              recoveredValue6 = recoveredValue597;
                              recoveredValue7 = recoveredValue598;
                              recoveredValue8 = recoveredValue599;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue600 = "z";
                              java.lang.StringBuilder recoveredValue601 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue600));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue602 = (int)(recoveredValue517);
                              double recoveredValue603 = (double)(recoveredValue588);
                              double recoveredValue604 = (double)(recoveredValue589);
                              int recoveredValue605 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue602;
                              recoveredValue11 = recoveredValue603;
                              recoveredValue12 = recoveredValue604;
                              recoveredValue13 = recoveredValue605;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue606 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue532));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(67);
                           int recoveredValue607 = (recoveredValue517 - 1);
                           byte recoveredValue608 = arg0[recoveredValue607];
                           int recoveredValue609 = (recoveredValue608 & 255);
                           int recoveredValue610 = (recoveredValue609 & 128);
                           if (recoveredValue610 == 0) {
                              int recoveredValue611 = (int)(recoveredValue517);
                              double recoveredValue612 = (double)(recoveredValue588);
                              double recoveredValue613 = (double)(recoveredValue589);
                              recoveredValue6 = recoveredValue611;
                              recoveredValue7 = recoveredValue612;
                              recoveredValue8 = recoveredValue613;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue614 = "z";
                              java.lang.StringBuilder recoveredValue615 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue614));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue616 = (int)(recoveredValue517);
                              double recoveredValue617 = (double)(recoveredValue588);
                              double recoveredValue618 = (double)(recoveredValue589);
                              int recoveredValue619 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue616;
                              recoveredValue11 = recoveredValue617;
                              recoveredValue12 = recoveredValue618;
                              recoveredValue13 = recoveredValue619;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue620 = "ltj?&9lvj?$9lpj?\"9";
                     java.lang.String recoveredValue621 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue620));
                     java.lang.Object[] recoveredValue622 = new java.lang.Object[6];
                     java.lang.String recoveredValue623 = this.spr_u06E9__u25A5_((double)(recoveredValue492));
                     ((java.lang.Object[])(recoveredValue622))[0] = recoveredValue623;
                     java.lang.String recoveredValue624 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                     ((java.lang.Object[])(recoveredValue622))[1] = recoveredValue624;
                     java.lang.String recoveredValue625 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                     ((java.lang.Object[])(recoveredValue622))[2] = recoveredValue625;
                     java.lang.String recoveredValue626 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                     ((java.lang.Object[])(recoveredValue622))[3] = recoveredValue626;
                     java.lang.String recoveredValue627 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                     ((java.lang.Object[])(recoveredValue622))[4] = recoveredValue627;
                     java.lang.String recoveredValue628 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                     ((java.lang.Object[])(recoveredValue622))[5] = recoveredValue628;
                     java.lang.String recoveredValue629 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue621), (java.lang.Object[])(recoveredValue622));
                     java.lang.String recoveredValue630 = recoveredValue629;
                     char recoveredValue631 = ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_;
                     if (recoveredValue631 != 99) {
                        java.lang.String recoveredValue632 = "v;%=nqh;'=nsh;!=nuh";
                        java.lang.String recoveredValue633 = com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(recoveredValue632));
                        java.lang.Object[] recoveredValue634 = new java.lang.Object[6];
                        java.lang.String recoveredValue635 = this.spr_u2022__u25A4_((double)(recoveredValue492));
                        ((java.lang.Object[])(recoveredValue634))[0] = recoveredValue635;
                        java.lang.String recoveredValue636 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                        ((java.lang.Object[])(recoveredValue634))[1] = recoveredValue636;
                        java.lang.String recoveredValue637 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                        ((java.lang.Object[])(recoveredValue634))[2] = recoveredValue637;
                        java.lang.String recoveredValue638 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                        ((java.lang.Object[])(recoveredValue634))[3] = recoveredValue638;
                        java.lang.String recoveredValue639 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                        ((java.lang.Object[])(recoveredValue634))[4] = recoveredValue639;
                        java.lang.String recoveredValue640 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                        ((java.lang.Object[])(recoveredValue634))[5] = recoveredValue640;
                        java.lang.String recoveredValue641 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue633), (java.lang.Object[])(recoveredValue634));
                        java.lang.String recoveredValue642 = recoveredValue641;
                        double recoveredValue643 = recoveredValue514;
                        double recoveredValue644 = recoveredValue520;
                        int recoveredValue645 = ((java.lang.String)(recoveredValue630)).length();
                        int recoveredValue646 = ((java.lang.String)(recoveredValue642)).length();
                        if (recoveredValue645 > recoveredValue646) {
                           java.lang.StringBuilder recoveredValue647 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue642));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(99);
                           int recoveredValue648 = (recoveredValue517 - 1);
                           byte recoveredValue649 = arg0[recoveredValue648];
                           int recoveredValue650 = (recoveredValue649 & 255);
                           int recoveredValue651 = (recoveredValue650 & 128);
                           if (recoveredValue651 == 0) {
                              int recoveredValue652 = (int)(recoveredValue517);
                              double recoveredValue653 = (double)(recoveredValue643);
                              double recoveredValue654 = (double)(recoveredValue644);
                              recoveredValue6 = recoveredValue652;
                              recoveredValue7 = recoveredValue653;
                              recoveredValue8 = recoveredValue654;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue655 = "z";
                              java.lang.StringBuilder recoveredValue656 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue655));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue657 = (int)(recoveredValue517);
                              double recoveredValue658 = (double)(recoveredValue643);
                              double recoveredValue659 = (double)(recoveredValue644);
                              int recoveredValue660 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue657;
                              recoveredValue11 = recoveredValue658;
                              recoveredValue12 = recoveredValue659;
                              recoveredValue13 = recoveredValue660;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue661 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue630));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(67);
                           int recoveredValue662 = (recoveredValue517 - 1);
                           byte recoveredValue663 = arg0[recoveredValue662];
                           int recoveredValue664 = (recoveredValue663 & 255);
                           int recoveredValue665 = (recoveredValue664 & 128);
                           if (recoveredValue665 == 0) {
                              int recoveredValue666 = (int)(recoveredValue517);
                              double recoveredValue667 = (double)(recoveredValue643);
                              double recoveredValue668 = (double)(recoveredValue644);
                              recoveredValue6 = recoveredValue666;
                              recoveredValue7 = recoveredValue667;
                              recoveredValue8 = recoveredValue668;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue669 = "z";
                              java.lang.StringBuilder recoveredValue670 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue669));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue671 = (int)(recoveredValue517);
                              double recoveredValue672 = (double)(recoveredValue643);
                              double recoveredValue673 = (double)(recoveredValue644);
                              int recoveredValue674 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue671;
                              recoveredValue11 = recoveredValue672;
                              recoveredValue12 = recoveredValue673;
                              recoveredValue13 = recoveredValue674;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue675 = "ltj?&9lvj?$9lpj?\"9";
                        java.lang.String recoveredValue676 = com.spire.presentation.packages.spropo.spr_u2156__u201C_((java.lang.String)(recoveredValue675));
                        java.lang.Object[] recoveredValue677 = new java.lang.Object[6];
                        java.lang.String recoveredValue678 = this.spr_u06E9__u25A5_((double)(recoveredValue492));
                        ((java.lang.Object[])(recoveredValue677))[0] = recoveredValue678;
                        java.lang.String recoveredValue679 = this.spr_u06E9__u25A5_((double)(recoveredValue498));
                        ((java.lang.Object[])(recoveredValue677))[1] = recoveredValue679;
                        java.lang.String recoveredValue680 = this.spr_u06E9__u25A5_((double)(recoveredValue503));
                        ((java.lang.Object[])(recoveredValue677))[2] = recoveredValue680;
                        java.lang.String recoveredValue681 = this.spr_u06E9__u25A5_((double)(recoveredValue509));
                        ((java.lang.Object[])(recoveredValue677))[3] = recoveredValue681;
                        java.lang.String recoveredValue682 = this.spr_u06E9__u25A5_((double)(recoveredValue514));
                        ((java.lang.Object[])(recoveredValue677))[4] = recoveredValue682;
                        java.lang.String recoveredValue683 = this.spr_u06E9__u25A5_((double)(recoveredValue520));
                        ((java.lang.Object[])(recoveredValue677))[5] = recoveredValue683;
                        java.lang.String recoveredValue684 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue676), (java.lang.Object[])(recoveredValue677));
                        java.lang.String recoveredValue685 = recoveredValue684;
                        double recoveredValue686 = recoveredValue514;
                        double recoveredValue687 = recoveredValue520;
                        int recoveredValue688 = ((java.lang.String)(recoveredValue630)).length();
                        int recoveredValue689 = ((java.lang.String)(recoveredValue685)).length();
                        if (recoveredValue688 > recoveredValue689) {
                           java.lang.StringBuilder recoveredValue690 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue685));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(99);
                           int recoveredValue691 = (recoveredValue517 - 1);
                           byte recoveredValue692 = arg0[recoveredValue691];
                           int recoveredValue693 = (recoveredValue692 & 255);
                           int recoveredValue694 = (recoveredValue693 & 128);
                           if (recoveredValue694 == 0) {
                              int recoveredValue695 = (int)(recoveredValue517);
                              double recoveredValue696 = (double)(recoveredValue686);
                              double recoveredValue697 = (double)(recoveredValue687);
                              recoveredValue6 = recoveredValue695;
                              recoveredValue7 = recoveredValue696;
                              recoveredValue8 = recoveredValue697;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue698 = "z";
                              java.lang.StringBuilder recoveredValue699 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue698));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue700 = (int)(recoveredValue517);
                              double recoveredValue701 = (double)(recoveredValue686);
                              double recoveredValue702 = (double)(recoveredValue687);
                              int recoveredValue703 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue700;
                              recoveredValue11 = recoveredValue701;
                              recoveredValue12 = recoveredValue702;
                              recoveredValue13 = recoveredValue703;
                              continue looprecoveredValue14;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue704 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue630));
                           ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(67);
                           int recoveredValue705 = (recoveredValue517 - 1);
                           byte recoveredValue706 = arg0[recoveredValue705];
                           int recoveredValue707 = (recoveredValue706 & 255);
                           int recoveredValue708 = (recoveredValue707 & 128);
                           if (recoveredValue708 == 0) {
                              int recoveredValue709 = (int)(recoveredValue517);
                              double recoveredValue710 = (double)(recoveredValue686);
                              double recoveredValue711 = (double)(recoveredValue687);
                              recoveredValue6 = recoveredValue709;
                              recoveredValue7 = recoveredValue710;
                              recoveredValue8 = recoveredValue711;
                              continue looprecoveredValue9;
                           } else {
                              java.lang.String recoveredValue712 = "z";
                              java.lang.StringBuilder recoveredValue713 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue712));
                              ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                              int recoveredValue714 = (int)(recoveredValue517);
                              double recoveredValue715 = (double)(recoveredValue686);
                              double recoveredValue716 = (double)(recoveredValue687);
                              int recoveredValue717 = (int)(recoveredValue517);
                              recoveredValue10 = recoveredValue714;
                              recoveredValue11 = recoveredValue715;
                              recoveredValue12 = recoveredValue716;
                              recoveredValue13 = recoveredValue717;
                              continue looprecoveredValue14;
                           }
                        }
                     }
                  }
                  }
                  default: {
                  int recoveredValue718 = (recoveredValue10 - 1);
                  byte recoveredValue719 = arg0[recoveredValue718];
                  int recoveredValue720 = (recoveredValue719 & 255);
                  int recoveredValue721 = (recoveredValue720 & 128);
                  if (recoveredValue721 == 0) {
                     int recoveredValue722 = (int)(recoveredValue10);
                     double recoveredValue723 = (double)(recoveredValue11);
                     double recoveredValue724 = (double)(recoveredValue12);
                     recoveredValue6 = recoveredValue722;
                     recoveredValue7 = recoveredValue723;
                     recoveredValue8 = recoveredValue724;
                     continue looprecoveredValue9;
                  } else {
                     java.lang.String recoveredValue725 = "z";
                     java.lang.StringBuilder recoveredValue726 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue725));
                     ((com.spire.presentation.packages.sprdnaa)(this)).spr_u203C_ = (char)(122);
                     int recoveredValue727 = (int)(recoveredValue10);
                     double recoveredValue728 = (double)(recoveredValue11);
                     double recoveredValue729 = (double)(recoveredValue12);
                     int recoveredValue730 = (int)(recoveredValue10);
                     recoveredValue10 = recoveredValue727;
                     recoveredValue11 = recoveredValue728;
                     recoveredValue12 = recoveredValue729;
                     recoveredValue13 = recoveredValue730;
                     continue looprecoveredValue14;
                  }
                  }
               }
            }
         }
      }
   }

    private static /* synthetic */ float spr_u2531__u25A5_(sprsuja point1, sprsuja point2) {
        sprsuja sprsuja2 = point1;
        float a = sprsuja2.spr_u2546__uFEFF__u2014_() - point2.spr_u2546__uFEFF__u2014_();
        float a2 = sprsuja2.spr_u3181_() - point2.spr_u3181_();
        float f = a;
        float f2 = a2;
        return f * f + f2 * f2;
    }

    private /* synthetic */ String spr_u2022__u25A4_(double coord) {
        return sprssja.spr_u2508__u233E__uFEFF__u2014_((double)coord, (sprcta)this.spr_u201D_);
    }

    public static sprgeja spr_u25A6__u25A5_(String viewbox) {
        int a;
        float a2 = 0.0f;
        float a3 = 0.0f;
        float a4 = 0.0f;
        float a5 = 0.0f;
        int n = a = 0;
        while (n < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n = ++a;
        }
        int a6 = a;
        if (a < viewbox.length() && (viewbox.charAt(a) == '-' || viewbox.charAt(a) == '+')) {
            int n2 = ++a;
            while (n2 < viewbox.length() && viewbox.charAt(a) <= ' ') {
                n2 = ++a;
            }
        }
        int n3 = a;
        while (n3 < viewbox.length() && (viewbox.charAt(a) >= '0' && viewbox.charAt(a) <= '9' || viewbox.charAt(a) == '.')) {
            n3 = ++a;
        }
        if (a6 != a) {
            int n4 = a6;
            a2 = sprpaia.spr_u251E__u2512_((String)viewbox.substring(n4, n4 + (a - n4)));
        }
        int n5 = a;
        while (n5 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n5 = ++a;
        }
        if (a >= viewbox.length() || viewbox.charAt(a) == ',') {
            // empty if block
        }
        int n6 = ++a;
        while (n6 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n6 = ++a;
        }
        a6 = a;
        if (a < viewbox.length() && (viewbox.charAt(a) == '-' || viewbox.charAt(a) == '+')) {
            int n7 = ++a;
            while (n7 < viewbox.length() && viewbox.charAt(a) <= ' ') {
                n7 = ++a;
            }
        }
        int n8 = a;
        while (n8 < viewbox.length() && (viewbox.charAt(a) >= '0' && viewbox.charAt(a) <= '9' || viewbox.charAt(a) == '.')) {
            n8 = ++a;
        }
        if (a6 != a) {
            int n9 = a6;
            a3 = sprpaia.spr_u251E__u2512_((String)viewbox.substring(n9, n9 + (a - n9)));
        }
        int n10 = a;
        while (n10 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n10 = ++a;
        }
        if (a >= viewbox.length() || viewbox.charAt(a) == ',') {
            // empty if block
        }
        int n11 = ++a;
        while (n11 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n11 = ++a;
        }
        a6 = a;
        if (a < viewbox.length() && (viewbox.charAt(a) == '-' || viewbox.charAt(a) == '+')) {
            int n12 = ++a;
            while (n12 < viewbox.length() && viewbox.charAt(a) <= ' ') {
                n12 = ++a;
            }
        }
        int n13 = a;
        while (n13 < viewbox.length() && (viewbox.charAt(a) >= '0' && viewbox.charAt(a) <= '9' || viewbox.charAt(a) == '.')) {
            n13 = ++a;
        }
        if (a6 != a) {
            int n14 = a6;
            a4 = sprpaia.spr_u251E__u2512_((String)viewbox.substring(n14, n14 + (a - n14)));
        }
        int n15 = a;
        while (n15 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n15 = ++a;
        }
        if (a >= viewbox.length() || viewbox.charAt(a) == ',') {
            // empty if block
        }
        int n16 = ++a;
        while (n16 < viewbox.length() && viewbox.charAt(a) <= ' ') {
            n16 = ++a;
        }
        a6 = a;
        if (a < viewbox.length() && (viewbox.charAt(a) == '-' || viewbox.charAt(a) == '+')) {
            int n17 = ++a;
            while (n17 < viewbox.length() && viewbox.charAt(a) <= ' ') {
                n17 = ++a;
            }
        }
        int n18 = a;
        while (n18 < viewbox.length() && (viewbox.charAt(a) >= '0' && viewbox.charAt(a) <= '9' || viewbox.charAt(a) == '.')) {
            n18 = ++a;
        }
        if (a6 != a) {
            int n19 = a6;
            a5 = sprpaia.spr_u251E__u2512_((String)viewbox.substring(n19, n19 + (a - n19)));
        }
        return new sprgeja(a2, a3, a4, a5);
    }


   public sprdnaa() {
      super();
      com.spire.presentation.packages.sprvfja recoveredValue0 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
      com.spire.presentation.packages.sprxija recoveredValue1 = ((com.spire.presentation.packages.sprvfja)(recoveredValue0)).spr_u2156__u322C__u20DD_();
      this.spr_u201D_ = recoveredValue1;
      return;
   }
}

