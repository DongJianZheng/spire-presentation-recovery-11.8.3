package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprjjb {
   public static com.spire.presentation.packages.sprt spr_u2242__u2031_(com.spire.presentation.packages.sprmpb arg0, java.security.spec.AlgorithmParameterSpec arg1, int arg2, int arg3, int arg4) {
      if (arg1 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvbz.spr_u2156__u201C_((java.lang.String)(("l\"G#\u0002&\u0002\u0017`\u0002r&P&O\"V\"PgQ7G$\u00020K3JgCgr\u0005ggI\"[i"))))));
         throw recoveredValue3;
      } else {
         boolean recoveredValue4 = ((java.lang.Object)(arg1) instanceof javax.crypto.spec.PBEParameterSpec);
         if (!((recoveredValue4 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvbz.spr_u2156__u201C_((java.lang.String)(("l\"G#\u0002&\u0002\u0017`\u0002r&P&O\"V\"PgQ7G$\u00020K3JgCgr\u0005ggI\"[i"))))));
            throw recoveredValue8;
         }
         javax.crypto.spec.PBEParameterSpec recoveredValue9 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg1));
         javax.crypto.spec.PBEParameterSpec recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprxsb recoveredValue11 = com.spire.presentation.packages.sprjjb.spr_u252F__u2030_((int)(arg2), (int)(arg3));
         com.spire.presentation.packages.sprxsb recoveredValue12 = recoveredValue11;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprmpb)(arg0)).getEncoded();
         byte[] recoveredValue14 = recoveredValue13;
         byte[] recoveredValue15 = ((javax.crypto.spec.PBEParameterSpec)(recoveredValue10)).getSalt();
         int recoveredValue16 = ((javax.crypto.spec.PBEParameterSpec)(recoveredValue10)).getIterationCount();
         ((com.spire.presentation.packages.sprxsb)(recoveredValue12)).spr_u2508__u2031_((byte[])(recoveredValue14), (byte[])(recoveredValue15), (int)(recoveredValue16));
         com.spire.presentation.packages.sprt recoveredValue17 = ((com.spire.presentation.packages.sprxsb)(recoveredValue12)).spr_u257D__u2030_((int)(arg4));
         com.spire.presentation.packages.sprt recoveredValue18 = recoveredValue17;
         int recoveredValue19 = 0;
         int recoveredValue20 = (int)(recoveredValue19);
         int recoveredValue21 = (int)(0);
         looprecoveredValue22: while (true) {
            int recoveredValue23 = recoveredValue14.length;
            if (recoveredValue21 == recoveredValue23) {
               return (com.spire.presentation.packages.sprt)(recoveredValue18);
            } else {
               int recoveredValue24 = recoveredValue20 + (1);
               recoveredValue14[recoveredValue20] = (byte)(0);
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               recoveredValue20 = recoveredValue25;
               recoveredValue21 = recoveredValue26;
               continue looprecoveredValue22;
            }
         }
      }
   }

   public static com.spire.presentation.packages.sprt spr_u2502__u2031_(com.spire.presentation.packages.sprmpb arg0, java.security.spec.AlgorithmParameterSpec arg1, int arg2, int arg3, java.lang.String arg4, int arg5, int arg6) {
      if (arg1 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("\u0017\n<\u000by\u000ey?\u001b*\t\u000e+\u000e4\n-\n+O*\u001f<\fy\u00180\u001b1O8O\t-\u001cO2\n A"))))));
         throw recoveredValue3;
      } else {
         boolean recoveredValue4 = ((java.lang.Object)(arg1) instanceof javax.crypto.spec.PBEParameterSpec);
         if (!((recoveredValue4 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("\u0017\n<\u000by\u000ey?\u001b*\t\u000e+\u000e4\n-\n+O*\u001f<\fy\u00180\u001b1O8O\t-\u001cO2\n A"))))));
            throw recoveredValue8;
         }
         javax.crypto.spec.PBEParameterSpec recoveredValue9 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg1));
         javax.crypto.spec.PBEParameterSpec recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprxsb recoveredValue11 = com.spire.presentation.packages.sprjjb.spr_u252F__u2030_((int)(arg2), (int)(arg3));
         com.spire.presentation.packages.sprxsb recoveredValue12 = recoveredValue11;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprmpb)(arg0)).getEncoded();
         byte[] recoveredValue14 = recoveredValue13;
         byte[] recoveredValue15 = ((javax.crypto.spec.PBEParameterSpec)(recoveredValue10)).getSalt();
         int recoveredValue16 = ((javax.crypto.spec.PBEParameterSpec)(recoveredValue10)).getIterationCount();
         ((com.spire.presentation.packages.sprxsb)(recoveredValue12)).spr_u2508__u2031_((byte[])(recoveredValue14), (byte[])(recoveredValue15), (int)(recoveredValue16));
         if (arg6 == 0) {
            com.spire.presentation.packages.sprt recoveredValue17 = ((com.spire.presentation.packages.sprxsb)(recoveredValue12)).spr_u2122__u2031_((int)(arg5));
            com.spire.presentation.packages.sprt recoveredValue18 = recoveredValue17;
            java.lang.String recoveredValue19 = "DES";
            boolean recoveredValue20 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue19));
            if ((recoveredValue20 ? 1 : 0) == 0) {
               int recoveredValue21 = 0;
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(0);
               looprecoveredValue24: while (true) {
                  int recoveredValue25 = recoveredValue14.length;
                  if (recoveredValue23 == recoveredValue25) {
                     return (com.spire.presentation.packages.sprt)(recoveredValue18);
                  } else {
                     int recoveredValue26 = recoveredValue22 + (1);
                     recoveredValue14[recoveredValue22] = (byte)(0);
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue26);
                     recoveredValue22 = recoveredValue27;
                     recoveredValue23 = recoveredValue28;
                     continue looprecoveredValue24;
                  }
               }
            } else {
               boolean recoveredValue29 = ((java.lang.Object)(recoveredValue18) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue29 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnld recoveredValue30 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue18));
                  com.spire.presentation.packages.sprnld recoveredValue31 = recoveredValue30;
                  byte[] recoveredValue32 = ((com.spire.presentation.packages.sprnld)(recoveredValue30)).spr_u2447_();
                  com.spire.presentation.packages.sprjjb.spr_u2509__u2030_((byte[])(recoveredValue32));
                  int recoveredValue33 = 0;
                  int recoveredValue34 = (int)(recoveredValue33);
                  int recoveredValue35 = (int)(0);
                  looprecoveredValue36: while (true) {
                     int recoveredValue37 = recoveredValue14.length;
                     if (recoveredValue35 == recoveredValue37) {
                        return (com.spire.presentation.packages.sprt)(recoveredValue18);
                     } else {
                        int recoveredValue38 = recoveredValue34 + (1);
                        recoveredValue14[recoveredValue34] = (byte)(0);
                        int recoveredValue39 = (int)(recoveredValue38);
                        int recoveredValue40 = (int)(recoveredValue38);
                        recoveredValue34 = recoveredValue39;
                        recoveredValue35 = recoveredValue40;
                        continue looprecoveredValue36;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprnjd recoveredValue41 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue18));
                  com.spire.presentation.packages.sprt recoveredValue42 = ((com.spire.presentation.packages.sprnjd)(recoveredValue41)).spr_u25D1_();
                  com.spire.presentation.packages.sprnld recoveredValue43 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue42));
                  com.spire.presentation.packages.sprnld recoveredValue44 = recoveredValue43;
                  byte[] recoveredValue45 = ((com.spire.presentation.packages.sprnld)(recoveredValue43)).spr_u2447_();
                  com.spire.presentation.packages.sprjjb.spr_u2509__u2030_((byte[])(recoveredValue45));
                  int recoveredValue46 = 0;
                  int recoveredValue47 = (int)(recoveredValue46);
                  int recoveredValue48 = (int)(0);
                  looprecoveredValue49: while (true) {
                     int recoveredValue50 = recoveredValue14.length;
                     if (recoveredValue48 == recoveredValue50) {
                        return (com.spire.presentation.packages.sprt)(recoveredValue18);
                     } else {
                        int recoveredValue51 = recoveredValue47 + (1);
                        recoveredValue14[recoveredValue47] = (byte)(0);
                        int recoveredValue52 = (int)(recoveredValue51);
                        int recoveredValue53 = (int)(recoveredValue51);
                        recoveredValue47 = recoveredValue52;
                        recoveredValue48 = recoveredValue53;
                        continue looprecoveredValue49;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprt recoveredValue54 = ((com.spire.presentation.packages.sprxsb)(recoveredValue12)).spr_u222F__u2030_((int)(arg5), (int)(arg6));
            com.spire.presentation.packages.sprt recoveredValue55 = recoveredValue54;
            java.lang.String recoveredValue56 = "DES";
            boolean recoveredValue57 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue56));
            if ((recoveredValue57 ? 1 : 0) == 0) {
               int recoveredValue58 = 0;
               int recoveredValue59 = (int)(recoveredValue58);
               int recoveredValue60 = (int)(0);
               looprecoveredValue61: while (true) {
                  int recoveredValue62 = recoveredValue14.length;
                  if (recoveredValue60 == recoveredValue62) {
                     return (com.spire.presentation.packages.sprt)(recoveredValue55);
                  } else {
                     int recoveredValue63 = recoveredValue59 + (1);
                     recoveredValue14[recoveredValue59] = (byte)(0);
                     int recoveredValue64 = (int)(recoveredValue63);
                     int recoveredValue65 = (int)(recoveredValue63);
                     recoveredValue59 = recoveredValue64;
                     recoveredValue60 = recoveredValue65;
                     continue looprecoveredValue61;
                  }
               }
            } else {
               boolean recoveredValue66 = ((java.lang.Object)(recoveredValue55) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue66 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnld recoveredValue67 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue55));
                  com.spire.presentation.packages.sprnld recoveredValue68 = recoveredValue67;
                  byte[] recoveredValue69 = ((com.spire.presentation.packages.sprnld)(recoveredValue67)).spr_u2447_();
                  com.spire.presentation.packages.sprjjb.spr_u2509__u2030_((byte[])(recoveredValue69));
                  int recoveredValue70 = 0;
                  int recoveredValue71 = (int)(recoveredValue70);
                  int recoveredValue72 = (int)(0);
                  looprecoveredValue73: while (true) {
                     int recoveredValue74 = recoveredValue14.length;
                     if (recoveredValue72 == recoveredValue74) {
                        return (com.spire.presentation.packages.sprt)(recoveredValue55);
                     } else {
                        int recoveredValue75 = recoveredValue71 + (1);
                        recoveredValue14[recoveredValue71] = (byte)(0);
                        int recoveredValue76 = (int)(recoveredValue75);
                        int recoveredValue77 = (int)(recoveredValue75);
                        recoveredValue71 = recoveredValue76;
                        recoveredValue72 = recoveredValue77;
                        continue looprecoveredValue73;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprnjd recoveredValue78 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue55));
                  com.spire.presentation.packages.sprt recoveredValue79 = ((com.spire.presentation.packages.sprnjd)(recoveredValue78)).spr_u25D1_();
                  com.spire.presentation.packages.sprnld recoveredValue80 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue79));
                  com.spire.presentation.packages.sprnld recoveredValue81 = recoveredValue80;
                  byte[] recoveredValue82 = ((com.spire.presentation.packages.sprnld)(recoveredValue80)).spr_u2447_();
                  com.spire.presentation.packages.sprjjb.spr_u2509__u2030_((byte[])(recoveredValue82));
                  int recoveredValue83 = 0;
                  int recoveredValue84 = (int)(recoveredValue83);
                  int recoveredValue85 = (int)(0);
                  looprecoveredValue86: while (true) {
                     int recoveredValue87 = recoveredValue14.length;
                     if (recoveredValue85 == recoveredValue87) {
                        return (com.spire.presentation.packages.sprt)(recoveredValue55);
                     } else {
                        int recoveredValue88 = recoveredValue84 + (1);
                        recoveredValue14[recoveredValue84] = (byte)(0);
                        int recoveredValue89 = (int)(recoveredValue88);
                        int recoveredValue90 = (int)(recoveredValue88);
                        recoveredValue84 = recoveredValue89;
                        recoveredValue85 = recoveredValue90;
                        continue looprecoveredValue86;
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2509__u2030_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            byte recoveredValue5 = arg0[recoveredValue1];
            byte recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (recoveredValue6 & 254);
            int recoveredValue8 = (recoveredValue6 >> 1);
            int recoveredValue9 = (recoveredValue6 >> 2);
            int recoveredValue10 = (recoveredValue8 ^ recoveredValue9);
            int recoveredValue11 = (recoveredValue6 >> 3);
            int recoveredValue12 = (recoveredValue10 ^ recoveredValue11);
            int recoveredValue13 = (recoveredValue6 >> 4);
            int recoveredValue14 = (recoveredValue12 ^ recoveredValue13);
            int recoveredValue15 = (recoveredValue6 >> 5);
            int recoveredValue16 = (recoveredValue14 ^ recoveredValue15);
            int recoveredValue17 = (recoveredValue6 >> 6);
            int recoveredValue18 = (recoveredValue16 ^ recoveredValue17);
            int recoveredValue19 = (recoveredValue6 >> 7);
            int recoveredValue20 = (recoveredValue18 ^ recoveredValue19);
            int recoveredValue21 = (recoveredValue20 ^ 1);
            int recoveredValue22 = (recoveredValue7 | recoveredValue21);
            byte recoveredValue23 = (byte)(recoveredValue22);
            int recoveredValue24 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue23;
            int recoveredValue25 = (int)(recoveredValue24);
            int recoveredValue26 = (int)(recoveredValue24);
            recoveredValue1 = recoveredValue25;
            recoveredValue2 = recoveredValue26;
            continue looprecoveredValue3;
         }
      }
   }

   private static com.spire.presentation.packages.sprxsb spr_u252F__u2030_(int arg0, int arg1) {
      if (arg0 != 0) {
         if (!(arg0 != 1)) {
            com.spire.presentation.packages.sprryca recoveredValue1 = new com.spire.presentation.packages.sprryca();
            com.spire.presentation.packages.sprryca recoveredValue2 = recoveredValue1;
            return (com.spire.presentation.packages.sprxsb)(recoveredValue1);
         }
         if (arg0 != 3) {
            switch (arg1) {
               case 0: {
               com.spire.presentation.packages.sprbyca recoveredValue6 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprfmd())));
               com.spire.presentation.packages.sprbyca recoveredValue7 = recoveredValue6;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue6);
               }
               case 1: {
               com.spire.presentation.packages.sprbyca recoveredValue11 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
               com.spire.presentation.packages.sprbyca recoveredValue12 = recoveredValue11;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue11);
               }
               case 2: {
               com.spire.presentation.packages.sprbyca recoveredValue16 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprand())));
               com.spire.presentation.packages.sprbyca recoveredValue17 = recoveredValue16;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue16);
               }
               default: {
               java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("\u001a7\u00047\u0000.\u0001y\u000b0\b<\u001c-O*\f1\n4\ny\t6\u001dy?\u001b*y\n7\f+\u0016)\u001b0\u00007A"))))));
               throw recoveredValue21;
               }
            }
         } else {
            switch (arg1) {
               case 0: {
               com.spire.presentation.packages.sprlnb recoveredValue25 = new com.spire.presentation.packages.sprlnb((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprfmd())));
               com.spire.presentation.packages.sprlnb recoveredValue26 = recoveredValue25;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue25);
               }
               case 1: {
               com.spire.presentation.packages.sprlnb recoveredValue30 = new com.spire.presentation.packages.sprlnb((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
               com.spire.presentation.packages.sprlnb recoveredValue31 = recoveredValue30;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue30);
               }
               case 2: {
               com.spire.presentation.packages.sprlnb recoveredValue35 = new com.spire.presentation.packages.sprlnb((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprand())));
               com.spire.presentation.packages.sprlnb recoveredValue36 = recoveredValue35;
               return (com.spire.presentation.packages.sprxsb)(recoveredValue35);
               }
               default: {
               java.lang.IllegalStateException recoveredValue40 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvbz.spr_u2156__u201C_((java.lang.String)(("2L,L(U)\u0002#K G4VgQ$J\"O\"\u0002!M5\u0002\u0017`\u0002\u0002\"L$P>R3K(Li"))))));
               throw recoveredValue40;
               }
            }
         }
      } else {
         switch (arg1) {
            case 0: {
            com.spire.presentation.packages.sproeda recoveredValue44 = new com.spire.presentation.packages.sproeda((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprfmd())));
            com.spire.presentation.packages.sproeda recoveredValue45 = recoveredValue44;
            return (com.spire.presentation.packages.sprxsb)(recoveredValue44);
            }
            case 1: {
            com.spire.presentation.packages.sproeda recoveredValue49 = new com.spire.presentation.packages.sproeda((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
            com.spire.presentation.packages.sproeda recoveredValue50 = recoveredValue49;
            return (com.spire.presentation.packages.sprxsb)(recoveredValue49);
            }
            default: {
            java.lang.IllegalStateException recoveredValue54 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("?\u0012,\nZy\u001c:\u0007<\u0002<OhO6\u00015\u0016y\u001c,\u001f)\u0000+\u001b*O6\u00015\u0016y\"\u001dZy\u000e7\u000by<\u0011.hA"))))));
            throw recoveredValue54;
            }
         }
      }
   }
}
