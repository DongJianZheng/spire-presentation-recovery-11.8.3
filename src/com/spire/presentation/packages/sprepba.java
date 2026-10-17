package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprepba extends sprjtba {
   public static String spr_u00B6_ = "ser";
   public sprwvn spr_u201C_;
   public sprvoba spr_u2018_;
   public sprkzba spr_u2020_;
   public sprwvn spr_u2026_ = new sprwvn();
   public sprgyba spr_u203C_;
   public sprvoba spr_u201D_;
   public sprvoba spr_u2031_;

   @Override
   public void spr_u2546__u3020_/* $VF was: spr╆〠 */(sprvoba sprvoba) {
      this.spr_u201D_ = sprvoba;
   }

   @Override
   public void spr_u00AC__u3027_/* $VF was: spr¬〧 */(sprvoba sprvoba) {
      this.spr_u2031_ = sprvoba;
   }

   @Override
   public sprvoba spr_u2519__u3020_/* $VF was: spr┙〠 */() {
      return this.spr_u2018_;
   }

   @Override
   public sprvoba spr_u2507__u3027_/* $VF was: spr┇〧 */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504__u2538_(com.spire.presentation.packages.sprhfr arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprepba.spr_u00B6_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhfr recoveredValue8;
      joinrecoveredValue4: {
if (recoveredValue2 == null) {
         recoveredValue8 = (com.spire.presentation.packages.sprhfr)(arg0);
         break joinrecoveredValue4;
      } else {
         com.spire.presentation.packages.sprhfr recoveredValue6 = recoveredValue3;
         recoveredValue8 = (com.spire.presentation.packages.sprhfr)(recoveredValue6);
         break joinrecoveredValue4;
      }
      }
      java.lang.String recoveredValue9 = com.spire.presentation.packages.sprgyba.spr_u2031_;
      java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue10));
      joinrecoveredValue12: {
if (recoveredValue11 == null) {
         
         break joinrecoveredValue12;
      } else {
         com.spire.presentation.packages.sprgyba recoveredValue15 = new com.spire.presentation.packages.sprgyba();
         ((com.spire.presentation.packages.sprepba)(this)).spr_u203C_ = recoveredValue15;
         com.spire.presentation.packages.sprgyba recoveredValue16 = ((com.spire.presentation.packages.sprepba)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprgyba)(recoveredValue16)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
         
         break joinrecoveredValue12;
      }
      }
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprvoba.spr_u201C_;
      java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19));
      joinrecoveredValue21: {
if (recoveredValue20 == null) {
         
         break joinrecoveredValue21;
      } else {
         com.spire.presentation.packages.sprvoba recoveredValue24 = new com.spire.presentation.packages.sprvoba();
         ((com.spire.presentation.packages.sprepba)(this)).spr_u2031_ = recoveredValue24;
         com.spire.presentation.packages.sprvoba recoveredValue25 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2031_;
         java.lang.String recoveredValue26 = com.spire.presentation.packages.sprvoba.spr_u201C_;
         ((com.spire.presentation.packages.sprvoba)(recoveredValue25)).spr_u25A5__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue8), (java.lang.String)(recoveredValue26));
         
         break joinrecoveredValue21;
      }
      }
      java.lang.String recoveredValue28 = com.spire.presentation.packages.sprbgca.spr_u00AE_;
      java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue30 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue29));
      joinrecoveredValue31: {
if (recoveredValue30 == null) {
         
         break joinrecoveredValue31;
      } else {
         com.spire.presentation.packages.sprbgca recoveredValue34 = new com.spire.presentation.packages.sprbgca();
         ((com.spire.presentation.packages.sprjtba)(this)).spr_u2022_ = recoveredValue34;
         tryExitrecoveredValue35: {
   try {
            com.spire.presentation.packages.sprbgca recoveredValue36 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2022_;
            ((com.spire.presentation.packages.sprbgca)(recoveredValue36)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
            
            break tryExitrecoveredValue35;
         } catch (java.lang.IllegalAccessException recoveredValue38) {
            ((java.lang.IllegalAccessException)(recoveredValue38)).printStackTrace();
            
            break joinrecoveredValue31;
         } catch (java.lang.InstantiationException recoveredValue40) {
            ((java.lang.InstantiationException)(recoveredValue40)).printStackTrace();
            
            break joinrecoveredValue31;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue42) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue42)).printStackTrace();
            
            break joinrecoveredValue31;
         } catch (com.spire.presentation.DocumentEditException recoveredValue44) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue44)).printStackTrace();
            
            break joinrecoveredValue31;
         }
         }
         
         break joinrecoveredValue31;
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue47)).clear();
      java.lang.String recoveredValue48 = com.spire.presentation.packages.sprwfca.spr_u00B6_;
      java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr[] recoveredValue50 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2122__u253C_((java.lang.String)(recoveredValue48), (java.lang.String)(recoveredValue49));
      com.spire.presentation.packages.sprhfr[] recoveredValue51 = recoveredValue50;
      com.spire.presentation.packages.sprhfr[] recoveredValue52 = recoveredValue50;
      int recoveredValue53 = recoveredValue52.length;
      int recoveredValue54 = recoveredValue53;
      int recoveredValue55 = 0;
      int recoveredValue56 = (int)(recoveredValue55);
      int recoveredValue57 = (int)(0);
      looprecoveredValue58: while (true) {
         if (recoveredValue57 >= recoveredValue54) {
            com.spire.presentation.packages.sprwvn recoveredValue59 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue59)).clear();
            java.lang.String recoveredValue60 = com.spire.presentation.packages.spregca.spr_u2022_;
            java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr[] recoveredValue62 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2122__u253C_((java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue61));
            com.spire.presentation.packages.sprhfr[] recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprhfr[] recoveredValue64 = recoveredValue62;
            int recoveredValue65 = recoveredValue64.length;
            int recoveredValue66 = recoveredValue65;
            int recoveredValue67 = 0;
            int recoveredValue68 = (int)(recoveredValue67);
            int recoveredValue69 = (int)(0);
            looprecoveredValue70: while (true) {
               if (recoveredValue69 >= recoveredValue66) {
                  java.lang.String recoveredValue71 = "extLst";
                  java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue73 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue71), (java.lang.String)(recoveredValue72));
                  ((com.spire.presentation.packages.sprjtba)(this)).spr_u201D_ = recoveredValue73;
                  java.lang.String recoveredValue74 = com.spire.presentation.packages.sprdfca.spr_u2031_;
                  java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue76 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75));
                  joinrecoveredValue77: {
            if (recoveredValue76 == null) {
                     
                     break joinrecoveredValue77;
                  } else {
                     com.spire.presentation.packages.sprdfca recoveredValue80 = new com.spire.presentation.packages.sprdfca();
                     ((com.spire.presentation.packages.sprjtba)(this)).spr_u2018_ = recoveredValue80;
                     com.spire.presentation.packages.sprdfca recoveredValue81 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.sprdfca)(recoveredValue81)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
                     
                     break joinrecoveredValue77;
                  }
                  }
                  java.lang.String recoveredValue83 = com.spire.presentation.packages.sprkzba.spr_u2031_;
                  java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue85 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue84));
                  joinrecoveredValue86: {
            if (recoveredValue85 == null) {
                     
                     break joinrecoveredValue86;
                  } else {
                     com.spire.presentation.packages.sprkzba recoveredValue89 = new com.spire.presentation.packages.sprkzba();
                     ((com.spire.presentation.packages.sprepba)(this)).spr_u2020_ = recoveredValue89;
                     com.spire.presentation.packages.sprkzba recoveredValue90 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprkzba)(recoveredValue90)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
                     
                     break joinrecoveredValue86;
                  }
                  }
                  java.lang.String recoveredValue92 = com.spire.presentation.packages.sprcqba.spr_u201D_;
                  java.lang.String recoveredValue93 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue94 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue92), (java.lang.String)(recoveredValue93));
                  joinrecoveredValue95: {
            if (recoveredValue94 == null) {
                     
                     break joinrecoveredValue95;
                  } else {
                     com.spire.presentation.packages.sprcqba recoveredValue98 = new com.spire.presentation.packages.sprcqba();
                     ((com.spire.presentation.packages.sprjtba)(this)).spr_u2020_ = recoveredValue98;
                     com.spire.presentation.packages.sprcqba recoveredValue99 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprcqba)(recoveredValue99)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
                     
                     break joinrecoveredValue95;
                  }
                  }
                  java.lang.String recoveredValue101 = "spPr";
                  java.lang.String recoveredValue102 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue101), (java.lang.String)(recoveredValue102));
                  com.spire.presentation.packages.sprecz recoveredValue104 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue103));
                  ((com.spire.presentation.packages.sprjtba)(this)).spr_u00A9_ = recoveredValue104;
                  com.spire.presentation.packages.sprwvn recoveredValue105 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).clear();
                  java.lang.String recoveredValue106 = com.spire.presentation.packages.sprenba.spr_u2026_;
                  java.lang.String recoveredValue107 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                  com.spire.presentation.packages.sprhfr[] recoveredValue108 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2122__u253C_((java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue107));
                  com.spire.presentation.packages.sprhfr[] recoveredValue109 = recoveredValue108;
                  com.spire.presentation.packages.sprhfr[] recoveredValue110 = recoveredValue108;
                  int recoveredValue111 = recoveredValue110.length;
                  int recoveredValue112 = recoveredValue111;
                  int recoveredValue113 = 0;
                  int recoveredValue114 = (int)(recoveredValue113);
                  int recoveredValue115 = (int)(0);
                  looprecoveredValue116: while (true) {
                     if (recoveredValue115 >= recoveredValue112) {
                        java.lang.String recoveredValue117 = com.spire.presentation.packages.sprhtba.spr_u2031_;
                        java.lang.String recoveredValue118 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue119 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue117), (java.lang.String)(recoveredValue118));
                        joinrecoveredValue120: {
                  if (recoveredValue119 == null) {
                           
                           break joinrecoveredValue120;
                        } else {
                           com.spire.presentation.packages.sprhtba recoveredValue123 = new com.spire.presentation.packages.sprhtba();
                           ((com.spire.presentation.packages.sprjtba)(this)).spr_u201C_ = recoveredValue123;
                           com.spire.presentation.packages.sprhtba recoveredValue124 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhtba)(recoveredValue124)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
                           
                           break joinrecoveredValue120;
                        }
                        }
                        java.lang.String recoveredValue126 = com.spire.presentation.packages.sprvoba.spr_u201D_;
                        java.lang.String recoveredValue127 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue128 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue126), (java.lang.String)(recoveredValue127));
                        joinrecoveredValue129: {
                  if (recoveredValue128 == null) {
                           
                           break joinrecoveredValue129;
                        } else {
                           com.spire.presentation.packages.sprvoba recoveredValue132 = new com.spire.presentation.packages.sprvoba();
                           ((com.spire.presentation.packages.sprepba)(this)).spr_u2018_ = recoveredValue132;
                           com.spire.presentation.packages.sprvoba recoveredValue133 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2018_;
                           java.lang.String recoveredValue134 = com.spire.presentation.packages.sprvoba.spr_u201D_;
                           ((com.spire.presentation.packages.sprvoba)(recoveredValue133)).spr_u25A5__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue8), (java.lang.String)(recoveredValue134));
                           
                           break joinrecoveredValue129;
                        }
                        }
                        java.lang.String recoveredValue136 = com.spire.presentation.packages.sprvoba.spr_u2026_;
                        java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A0__u250E_();
                        com.spire.presentation.packages.sprhfr recoveredValue138 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u2120__u253A_((java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue137));
                        joinrecoveredValue139: {
                  if (recoveredValue138 == null) {
                           
                           break joinrecoveredValue139;
                        } else {
                           com.spire.presentation.packages.sprvoba recoveredValue142 = new com.spire.presentation.packages.sprvoba();
                           ((com.spire.presentation.packages.sprepba)(this)).spr_u201D_ = recoveredValue142;
                           com.spire.presentation.packages.sprvoba recoveredValue143 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201D_;
                           java.lang.String recoveredValue144 = com.spire.presentation.packages.sprvoba.spr_u2026_;
                           ((com.spire.presentation.packages.sprvoba)(recoveredValue143)).spr_u25A5__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue8), (java.lang.String)(recoveredValue144));
                           
                           break joinrecoveredValue139;
                        }
                        }
                        return;
                     } else {
                        com.spire.presentation.packages.sprhfr recoveredValue146 = recoveredValue110[recoveredValue114];
                        com.spire.presentation.packages.sprhfr recoveredValue147 = recoveredValue146;
                        com.spire.presentation.packages.sprenba recoveredValue149 = new com.spire.presentation.packages.sprenba();
                        com.spire.presentation.packages.sprenba recoveredValue150 = recoveredValue149;
                        ((com.spire.presentation.packages.sprenba)(recoveredValue150)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue147));
                        int recoveredValue151 = recoveredValue114 + (1);
                        com.spire.presentation.packages.sprwvn recoveredValue152 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201C_;
                        int recoveredValue153 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue152), (java.lang.Object)(recoveredValue150));
                        int recoveredValue154 = (int)(recoveredValue151);
                        int recoveredValue155 = (int)(recoveredValue151);
                        recoveredValue114 = recoveredValue154;
                        recoveredValue115 = recoveredValue155;
                        continue looprecoveredValue116;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue156 = recoveredValue64[recoveredValue68];
                  com.spire.presentation.packages.sprhfr recoveredValue157 = recoveredValue156;
                  com.spire.presentation.packages.spregca recoveredValue159 = new com.spire.presentation.packages.spregca();
                  com.spire.presentation.packages.spregca recoveredValue160 = recoveredValue159;
                  ((com.spire.presentation.packages.spregca)(recoveredValue160)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue157));
                  int recoveredValue161 = recoveredValue68 + (1);
                  com.spire.presentation.packages.sprwvn recoveredValue162 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2026_;
                  int recoveredValue163 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue162), (java.lang.Object)(recoveredValue160));
                  int recoveredValue164 = (int)(recoveredValue161);
                  int recoveredValue165 = (int)(recoveredValue161);
                  recoveredValue68 = recoveredValue164;
                  recoveredValue69 = recoveredValue165;
                  continue looprecoveredValue70;
               }
            }
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue166 = recoveredValue52[recoveredValue56];
            com.spire.presentation.packages.sprhfr recoveredValue167 = recoveredValue166;
            com.spire.presentation.packages.sprwfca recoveredValue169 = new com.spire.presentation.packages.sprwfca();
            com.spire.presentation.packages.sprwfca recoveredValue170 = recoveredValue169;
            ((com.spire.presentation.packages.sprwfca)(recoveredValue170)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue167));
            int recoveredValue171 = recoveredValue56 + (1);
            com.spire.presentation.packages.sprwvn recoveredValue172 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2031_;
            int recoveredValue173 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue172), (java.lang.Object)(recoveredValue170));
            int recoveredValue174 = (int)(recoveredValue171);
            int recoveredValue175 = (int)(recoveredValue171);
            recoveredValue56 = recoveredValue174;
            recoveredValue57 = recoveredValue175;
            continue looprecoveredValue58;
         }
      }
   }

   @Override
   public void spr_u2021__u2539_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException, com.spire.presentation.packages.sprftaa {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprepba.spr_u00B6_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgyba recoveredValue4 = ((com.spire.presentation.packages.sprepba)(this)).spr_u203C_;
      joinrecoveredValue5: {
if (recoveredValue4 == null) {
         
         break joinrecoveredValue5;
      } else {
         com.spire.presentation.packages.sprgyba recoveredValue7 = ((com.spire.presentation.packages.sprepba)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprgyba)(recoveredValue7)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue5;
      }
      }
      com.spire.presentation.packages.sprvoba recoveredValue9 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2031_;
      joinrecoveredValue10: {
if (recoveredValue9 == null) {
         
         break joinrecoveredValue10;
      } else {
         com.spire.presentation.packages.sprvoba recoveredValue12 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2031_;
         java.lang.String recoveredValue13 = com.spire.presentation.packages.sprvoba.spr_u201C_;
         ((com.spire.presentation.packages.sprvoba)(recoveredValue12)).spr_u251C__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue3), (java.lang.String)(recoveredValue13));
         
         break joinrecoveredValue10;
      }
      }
      com.spire.presentation.packages.sprbgca recoveredValue15 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2022_;
      joinrecoveredValue16: {
if (recoveredValue15 == null) {
         
         break joinrecoveredValue16;
      } else {
         com.spire.presentation.packages.sprbgca recoveredValue18 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2022_;
         ((com.spire.presentation.packages.sprbgca)(recoveredValue18)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
         
         break joinrecoveredValue16;
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue20 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2031_;
      java.util.Iterator recoveredValue21 = ((java.lang.Iterable)(recoveredValue20)).iterator();
      java.util.Iterator recoveredValue22 = recoveredValue21;
      java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue21);
      looprecoveredValue24: while (true) {
         boolean recoveredValue25 = ((java.util.Iterator)(recoveredValue23)).hasNext();
         if ((recoveredValue25 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2026_;
            int recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).size();
            if (!(recoveredValue27 <= 2)) {
               com.spire.presentation.packages.sprftaa recoveredValue31 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprppr.spr_u2156__u201C_((java.lang.String)(("\u001a8\u0012\u0015\u0005%\u0016\u0015\u0004I4\b\u0002\t\u0003GIGE"))))));
               throw recoveredValue31;
            }
            com.spire.presentation.packages.sprwvn recoveredValue32 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2026_;
            java.util.Iterator recoveredValue33 = ((java.lang.Iterable)(recoveredValue32)).iterator();
            java.util.Iterator recoveredValue34 = recoveredValue33;
            java.util.Iterator recoveredValue35 = (java.util.Iterator)(recoveredValue33);
            looprecoveredValue36: while (true) {
               boolean recoveredValue37 = ((java.util.Iterator)(recoveredValue35)).hasNext();
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhfr recoveredValue38 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201D_;
                  joinrecoveredValue39: {
            if (recoveredValue38 == null) {
                     
                     break joinrecoveredValue39;
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue41 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprkgr recoveredValue42 = ((com.spire.presentation.packages.sprhfr)(recoveredValue3)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue41));
                     
                     break joinrecoveredValue39;
                  }
                  }
                  com.spire.presentation.packages.sprdfca recoveredValue44 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2018_;
                  joinrecoveredValue45: {
            if (recoveredValue44 == null) {
                     
                     break joinrecoveredValue45;
                  } else {
                     com.spire.presentation.packages.sprdfca recoveredValue47 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.sprdfca)(recoveredValue47)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                     
                     break joinrecoveredValue45;
                  }
                  }
                  com.spire.presentation.packages.sprkzba recoveredValue49 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2020_;
                  joinrecoveredValue50: {
            if (recoveredValue49 == null) {
                     
                     break joinrecoveredValue50;
                  } else {
                     com.spire.presentation.packages.sprkzba recoveredValue52 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprkzba)(recoveredValue52)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                     
                     break joinrecoveredValue50;
                  }
                  }
                  com.spire.presentation.packages.sprcqba recoveredValue54 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2020_;
                  joinrecoveredValue55: {
            if (recoveredValue54 == null) {
                     
                     break joinrecoveredValue55;
                  } else {
                     com.spire.presentation.packages.sprcqba recoveredValue57 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprcqba)(recoveredValue57)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                     
                     break joinrecoveredValue55;
                  }
                  }
                  com.spire.presentation.packages.sprecz recoveredValue59 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u00A9_;
                  joinrecoveredValue60: {
            if (recoveredValue59 == null) {
                     
                     break joinrecoveredValue60;
                  } else {
                     com.spire.presentation.packages.sprecz recoveredValue62 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprkgr recoveredValue63 = ((com.spire.presentation.packages.sprhfr)(recoveredValue3)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue62));
                     
                     break joinrecoveredValue60;
                  }
                  }
                  com.spire.presentation.packages.sprwvn recoveredValue65 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201C_;
                  java.util.Iterator recoveredValue66 = ((java.lang.Iterable)(recoveredValue65)).iterator();
                  java.util.Iterator recoveredValue67 = recoveredValue66;
                  java.util.Iterator recoveredValue68 = (java.util.Iterator)(recoveredValue66);
                  looprecoveredValue69: while (true) {
                     boolean recoveredValue70 = ((java.util.Iterator)(recoveredValue68)).hasNext();
                     if ((recoveredValue70 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhtba recoveredValue71 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201C_;
                        joinrecoveredValue72: {
                  if (recoveredValue71 == null) {
                           
                           break joinrecoveredValue72;
                        } else {
                           com.spire.presentation.packages.sprhtba recoveredValue74 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhtba)(recoveredValue74)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                           
                           break joinrecoveredValue72;
                        }
                        }
                        com.spire.presentation.packages.sprvoba recoveredValue76 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2018_;
                        joinrecoveredValue77: {
                  if (recoveredValue76 == null) {
                           
                           break joinrecoveredValue77;
                        } else {
                           com.spire.presentation.packages.sprvoba recoveredValue79 = ((com.spire.presentation.packages.sprepba)(this)).spr_u2018_;
                           java.lang.String recoveredValue80 = com.spire.presentation.packages.sprvoba.spr_u201D_;
                           ((com.spire.presentation.packages.sprvoba)(recoveredValue79)).spr_u251C__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue3), (java.lang.String)(recoveredValue80));
                           
                           break joinrecoveredValue77;
                        }
                        }
                        com.spire.presentation.packages.sprvoba recoveredValue82 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201D_;
                        joinrecoveredValue83: {
                  if (recoveredValue82 == null) {
                           
                           break joinrecoveredValue83;
                        } else {
                           com.spire.presentation.packages.sprvoba recoveredValue85 = ((com.spire.presentation.packages.sprepba)(this)).spr_u201D_;
                           java.lang.String recoveredValue86 = com.spire.presentation.packages.sprvoba.spr_u2026_;
                           ((com.spire.presentation.packages.sprvoba)(recoveredValue85)).spr_u251C__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue3), (java.lang.String)(recoveredValue86));
                           
                           break joinrecoveredValue83;
                        }
                        }
                        com.spire.presentation.packages.sprhfr recoveredValue88 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201D_;
                        joinrecoveredValue89: {
                  if (recoveredValue88 == null) {
                           
                           break joinrecoveredValue89;
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue91 = ((com.spire.presentation.packages.sprjtba)(this)).spr_u201D_;
                           com.spire.presentation.packages.sprkgr recoveredValue92 = ((com.spire.presentation.packages.sprhfr)(recoveredValue3)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue91));
                           
                           break joinrecoveredValue89;
                        }
                        }
                        return;
                     } else {
                        java.lang.Object recoveredValue94 = ((java.util.Iterator)(recoveredValue67)).next();
                        com.spire.presentation.packages.sprenba recoveredValue95 = (com.spire.presentation.packages.sprenba)((java.lang.Object)(recoveredValue94));
                        com.spire.presentation.packages.sprenba recoveredValue96 = recoveredValue95;
                        ((com.spire.presentation.packages.sprenba)(recoveredValue96)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                        java.util.Iterator recoveredValue97 = (java.util.Iterator)(recoveredValue67);
                        recoveredValue68 = recoveredValue97;
                        continue looprecoveredValue69;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue98 = ((java.util.Iterator)(recoveredValue34)).next();
                  com.spire.presentation.packages.spregca recoveredValue99 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue98));
                  com.spire.presentation.packages.spregca recoveredValue100 = recoveredValue99;
                  ((com.spire.presentation.packages.spregca)(recoveredValue100)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
                  java.util.Iterator recoveredValue101 = (java.util.Iterator)(recoveredValue34);
                  recoveredValue35 = recoveredValue101;
                  continue looprecoveredValue36;
               }
            }
         } else {
            java.lang.Object recoveredValue102 = ((java.util.Iterator)(recoveredValue22)).next();
            com.spire.presentation.packages.sprwfca recoveredValue103 = (com.spire.presentation.packages.sprwfca)((java.lang.Object)(recoveredValue102));
            com.spire.presentation.packages.sprwfca recoveredValue104 = recoveredValue103;
            ((com.spire.presentation.packages.sprwfca)(recoveredValue104)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
            java.util.Iterator recoveredValue105 = (java.util.Iterator)(recoveredValue22);
            recoveredValue23 = recoveredValue105;
            continue looprecoveredValue24;
         }
      }
   }

   @Override
   public void spr_u251D__u3020_/* $VF was: spr┝〠 */(sprvoba sprvoba) {
      this.spr_u2018_ = sprvoba;
   }

   public sprepba() {
      this.spr_u201C_ = new sprwvn();
   }

   @Override
   public sprvoba spr_u2528__u3027_/* $VF was: spr┨〧 */() {
      return this.spr_u2031_;
   }
}
