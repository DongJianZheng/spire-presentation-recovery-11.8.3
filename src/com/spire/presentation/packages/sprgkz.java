package com.spire.presentation.packages;

public class sprgkz {
   private int spr_u2026_;
   private spreaa spr_u203C_;
   private spralq spr_u201D_ = new spralq();
   private spralq spr_u2031_ = new spralq();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3;
      int k1 = 4 << 4 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public byte[] spr_u215A__u2595_(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprqgz recoveredValue0 = com.spire.presentation.packages.sprqgz.spr_u203C_;
      com.spire.presentation.packages.sprykz recoveredValue1 = this.spr_u25A4__u2595_((java.lang.String)(arg0), (java.lang.String)(arg1), (com.spire.presentation.packages.sprqgz)(recoveredValue0));
      com.spire.presentation.packages.sprykz recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spregz recoveredValue3 = ((com.spire.presentation.packages.sprykz)(recoveredValue1)).spr_u00B6__u2595_();
      com.spire.presentation.packages.spregz recoveredValue4 = com.spire.presentation.packages.spregz.spr_u2031_;
      if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(recoveredValue4))) {
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprykz)(recoveredValue2)).spr_u2157__u2595_();
         boolean recoveredValue6 = com.spire.presentation.packages.sprnsz.spr_u257B__u2595_((byte[])(recoveredValue5));
         if ((recoveredValue6 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spregz recoveredValue7 = ((com.spire.presentation.packages.sprykz)(recoveredValue2)).spr_u00B6__u2595_();
            com.spire.presentation.packages.spregz recoveredValue8 = com.spire.presentation.packages.spregz.spr_u2026_;
            if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue8))) {
               byte[] recoveredValue9 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
               return (byte[])(recoveredValue9);
            } else {
               byte[] recoveredValue10 = this.spr_u2540__u2595_((java.lang.String)(arg0), (java.lang.String)(arg1));
               byte[] recoveredValue11 = recoveredValue10;
               boolean recoveredValue12 = com.spire.presentation.packages.sprnsz.spr_u257B__u2595_((byte[])(recoveredValue10));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  byte[] recoveredValue13 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
                  return (byte[])(recoveredValue13);
               } else {
                  return (byte[])(recoveredValue11);
               }
            }
         } else {
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprykz)(recoveredValue2)).spr_u2157__u2595_();
            return (byte[])(recoveredValue14);
         }
      } else {
         return (byte[])(null);
      }
   }

   public sprgkz() {
      this.spr_u2026_ = 100000;
   }

   private byte[] spr_u2540__u2595_(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.spralq recoveredValue0 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.spralq)(recoveredValue0)).spr_u2444__u00A9_((java.lang.Object)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.spralq recoveredValue2 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u2031_;
         java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.spralq)(recoveredValue2)).remove((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprqgz recoveredValue4 = com.spire.presentation.packages.sprqgz.spr_u203C_;
         com.spire.presentation.packages.sprykz recoveredValue5 = this.spr_u25A4__u2595_((java.lang.String)(arg0), (java.lang.String)(arg1), (com.spire.presentation.packages.sprqgz)(recoveredValue4));
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprykz)(recoveredValue5)).spr_u2157__u2595_();
         return (byte[])(recoveredValue6);
      }
   }

   private com.spire.presentation.packages.sprykz spr_u25A4__u2595_(java.lang.String arg0, java.lang.String arg1, com.spire.presentation.packages.sprqgz arg2) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.spregz recoveredValue1 = com.spire.presentation.packages.spregz.spr_u2026_;
      com.spire.presentation.packages.spregz recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprrup.spr_u2030__u2523_((java.lang.String)(arg0), (java.lang.String)(arg1));
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spreaa recoveredValue5 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u203C_;
      if (recoveredValue5 != null) {
         com.spire.presentation.packages.sprlhz recoveredValue7 = new com.spire.presentation.packages.sprlhz((java.lang.String)(recoveredValue4), (java.lang.String)(arg1), (com.spire.presentation.packages.sprqgz)(arg2));
         com.spire.presentation.packages.sprlhz recoveredValue8 = recoveredValue7;
         int[] recoveredValue9 = com.spire.presentation.packages.sprkkz.spr_u201D_;
         com.spire.presentation.packages.spreaa recoveredValue10 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u203C_;
         com.spire.presentation.packages.spregz recoveredValue11 = ((com.spire.presentation.packages.spreaa)(recoveredValue10)).spr_u258D__u2122_((com.spire.presentation.packages.sprlhz)(recoveredValue8));
         int recoveredValue12 = ((com.spire.presentation.packages.spregz)(recoveredValue11)).ordinal();
         int recoveredValue13 = recoveredValue9[recoveredValue12];
         switch (recoveredValue13) {
            case 1: {
            com.spire.presentation.packages.sprgkz recoveredValue14 = (com.spire.presentation.packages.sprgkz)(this);
            looprecoveredValue15: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprgkz recoveredValue16 = (com.spire.presentation.packages.sprgkz)(recoveredValue14);
                  recoveredValue14 = recoveredValue16;
                  continue looprecoveredValue15;
               } else {
                  java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprlhz)(recoveredValue8)).spr_u250A__u21C7_();
                  byte[] recoveredValue18 = recoveredValue14.spr_u25A0__u2595_((java.lang.String)(arg1), (java.lang.String)(recoveredValue17), (com.spire.presentation.packages.sprqgz)(arg2));
                  byte[] recoveredValue19 = recoveredValue18;
                  com.spire.presentation.packages.sprqgz recoveredValue20 = com.spire.presentation.packages.sprqgz.spr_u203C_;
                  if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue20))) {
                     com.spire.presentation.packages.sprykz recoveredValue22 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue19), (com.spire.presentation.packages.spregz)(recoveredValue2));
                     return (com.spire.presentation.packages.sprykz)(recoveredValue22);
                  } else {
                     com.spire.presentation.packages.sprykz recoveredValue24 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue19), (com.spire.presentation.packages.spregz)(recoveredValue2));
                     return (com.spire.presentation.packages.sprykz)(recoveredValue24);
                  }
               }
            }
            }
            case 2: {
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprlhz)(recoveredValue8)).spr_u2534__u00AE_();
            byte[] recoveredValue26 = recoveredValue25;
            com.spire.presentation.packages.spregz recoveredValue27 = com.spire.presentation.packages.spregz.spr_u201D_;
            com.spire.presentation.packages.spregz recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.sprqgz recoveredValue29 = com.spire.presentation.packages.sprqgz.spr_u203C_;
            if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue29))) {
               com.spire.presentation.packages.sprykz recoveredValue31 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue26), (com.spire.presentation.packages.spregz)(recoveredValue28));
               return (com.spire.presentation.packages.sprykz)(recoveredValue31);
            } else {
               com.spire.presentation.packages.sprykz recoveredValue33 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue26), (com.spire.presentation.packages.spregz)(recoveredValue28));
               return (com.spire.presentation.packages.sprykz)(recoveredValue33);
            }
            }
            default: {
            com.spire.presentation.packages.spregz recoveredValue34 = com.spire.presentation.packages.spregz.spr_u2031_;
            com.spire.presentation.packages.spregz recoveredValue35 = recoveredValue34;
            com.spire.presentation.packages.sprqgz recoveredValue36 = com.spire.presentation.packages.sprqgz.spr_u203C_;
            if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue36))) {
               com.spire.presentation.packages.sprykz recoveredValue38 = new com.spire.presentation.packages.sprykz((byte[])((byte[])(recoveredValue0)), (com.spire.presentation.packages.spregz)(recoveredValue35));
               return (com.spire.presentation.packages.sprykz)(recoveredValue38);
            } else {
               com.spire.presentation.packages.sprykz recoveredValue40 = new com.spire.presentation.packages.sprykz((byte[])((byte[])(recoveredValue0)), (com.spire.presentation.packages.spregz)(recoveredValue35));
               return (com.spire.presentation.packages.sprykz)(recoveredValue40);
            }
            }
         }
      } else {
         byte[] recoveredValue41 = this.spr_u25A0__u2595_((java.lang.String)(arg1), (java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprqgz)(arg2));
         byte[] recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprqgz recoveredValue43 = com.spire.presentation.packages.sprqgz.spr_u203C_;
         if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue43))) {
            com.spire.presentation.packages.sprykz recoveredValue45 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue42), (com.spire.presentation.packages.spregz)(recoveredValue2));
            return (com.spire.presentation.packages.sprykz)(recoveredValue45);
         } else {
            com.spire.presentation.packages.sprykz recoveredValue47 = new com.spire.presentation.packages.sprykz((byte[])(recoveredValue42), (com.spire.presentation.packages.spregz)(recoveredValue2));
            return (com.spire.presentation.packages.sprykz)(recoveredValue47);
         }
      }
   }

   private byte[] spr_u25A0__u2595_(java.lang.String arg0, java.lang.String arg1, com.spire.presentation.packages.sprqgz arg2) {
      com.spire.presentation.packages.spralq recoveredValue0 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.spralq)(recoveredValue0)).spr_u2444__u00A9_((java.lang.Object)(arg0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spralq recoveredValue2 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u201D_;
         boolean recoveredValue3 = ((com.spire.presentation.packages.spralq)(recoveredValue2)).spr_u2444__u00A9_((java.lang.Object)(arg1));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            byte[] recoveredValue4 = this.spr_u232D__u2595_((java.lang.String)(arg1), (com.spire.presentation.packages.sprqgz)(arg2));
            byte[] recoveredValue5 = recoveredValue4;
            if (recoveredValue4 == null) {
               return (byte[])(recoveredValue5);
            } else {
               com.spire.presentation.packages.spralq recoveredValue6 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u201D_;
               ((com.spire.presentation.packages.spralq)(recoveredValue6)).spr_u2545__u00AC_((java.lang.Object)(arg1), (java.lang.Object)(recoveredValue5));
               return (byte[])(recoveredValue5);
            }
         } else {
            com.spire.presentation.packages.spralq recoveredValue7 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u201D_;
            java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.spralq)(recoveredValue7)).get((java.lang.Object)(arg1));
            byte[] recoveredValue9 = (byte[])((java.lang.Object)(recoveredValue8));
            byte[] recoveredValue10 = (byte[])((java.lang.Object)(recoveredValue9));
            return (byte[])(recoveredValue10);
         }
      } else {
         com.spire.presentation.packages.spralq recoveredValue11 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u2031_;
         java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.spralq)(recoveredValue11)).get((java.lang.Object)(arg0));
         byte[] recoveredValue13 = (byte[])((java.lang.Object)(recoveredValue12));
         byte[] recoveredValue14 = (byte[])((java.lang.Object)(recoveredValue13));
         return (byte[])(recoveredValue14);
      }
   }

   private byte[] spr_u232D__u2595_(java.lang.String arg0, com.spire.presentation.packages.sprqgz arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprkkz.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprqgz)(arg1)).ordinal();
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      switch (recoveredValue2) {
         case 1: case 2: {
         com.spire.presentation.packages.sprgkz recoveredValue3 = (com.spire.presentation.packages.sprgkz)(this);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprgkz recoveredValue5 = (com.spire.presentation.packages.sprgkz)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               byte[] recoveredValue6 = recoveredValue3.spr_u2509__u2595_((java.lang.String)(arg0));
               return (byte[])(recoveredValue6);
            }
         }
         }
         case 3: {
         byte[] recoveredValue7 = com.spire.presentation.packages.sprviz.spr_u25A5__u2595_((java.lang.String)(arg0));
         byte[] recoveredValue8 = recoveredValue7;
         if (recoveredValue7 != null) {
            if (recoveredValue8 != null) {
               return (byte[])(recoveredValue8);
            } else {
               byte[] recoveredValue9 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
               byte[] recoveredValue10 = recoveredValue9;
               return (byte[])(recoveredValue10);
            }
         } else {
            boolean recoveredValue11 = com.spire.presentation.packages.sprrup.spr_u2339__u2523_((java.lang.String)(arg0));
            if ((recoveredValue11 ? 1 : 0) != 0) {
               if (recoveredValue8 != null) {
                  return (byte[])(recoveredValue8);
               } else {
                  byte[] recoveredValue12 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
                  byte[] recoveredValue13 = recoveredValue12;
                  return (byte[])(recoveredValue13);
               }
            } else {
               byte[] recoveredValue14 = this.spr_u2509__u2595_((java.lang.String)(arg0));
               byte[] recoveredValue15 = recoveredValue14;
               if (recoveredValue15 != null) {
                  return (byte[])(recoveredValue15);
               } else {
                  byte[] recoveredValue16 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
                  byte[] recoveredValue17 = recoveredValue16;
                  return (byte[])(recoveredValue17);
               }
            }
         }
         }
         default: {
         return (byte[])(null);
         }
      }
   }

   private byte[] spr_u2509__u2595_(java.lang.String arg0) {
      java.lang.Object recoveredValue0 = null;
      try {
         int recoveredValue1 = ((com.spire.presentation.packages.sprgkz)(this)).spr_u2026_;
         com.spire.presentation.packages.spreen recoveredValue2 = com.spire.presentation.packages.sprefp.spr_u3004__u2528_((java.lang.String)(arg0), (int)(recoveredValue1));
         com.spire.presentation.packages.spreen recoveredValue3 = recoveredValue2;
         long recoveredValue4 = ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u2031__u2013_();
         int recoveredValue5 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
         byte[] recoveredValue11;
         joinrecoveredValue6: {
   if (recoveredValue5 <= 0) {
            recoveredValue11 = (byte[])((byte[])(recoveredValue0));
            break joinrecoveredValue6;
         } else {
            byte[] recoveredValue8 = com.spire.presentation.packages.sprmvo.spr_u25A2__u2516_((com.spire.presentation.packages.spreen)(recoveredValue3));
            byte[] recoveredValue9 = recoveredValue8;
            recoveredValue11 = (byte[])(recoveredValue9);
            break joinrecoveredValue6;
         }
         }
         return (byte[])(recoveredValue11);
      } catch (java.lang.Exception recoveredValue12) {
         return (byte[])(null);
      }
   }
}
