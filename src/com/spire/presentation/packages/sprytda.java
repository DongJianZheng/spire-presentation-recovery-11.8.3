package com.spire.presentation.packages;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.Selector;

public class sprytda implements sprwea {
   private Socket spr_u2031_;

   @Override
   public spryqia spr_u258B__u2018_/* $VF was: spr▋‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;

      InetSocketAddress inetsocketaddress1;
      label23: {
         try {
            inetsocketaddress = (InetSocketAddress)this.spr_u2031_.getLocalSocketAddress();
         } catch (Exception exception) {
            inetsocketaddress1 = inetsocketaddress = null;
            break label23;
         }

         inetsocketaddress1 = inetsocketaddress;
      }

      if (inetsocketaddress1 != null && inetsocketaddress.getAddress() != null && inetsocketaddress.getPort() >= 0) {
         sprhtia sprhtia = spryvia.spr_u25A7__u2533_/* $VF was: spr▧┳ */(inetsocketaddress.getHostName());
         return new sprwxia(sprhtia.spr_u233A__u2328__uFEFF__u2014_/* $VF was: spr⌺⌨﻿— */()[0], inetsocketaddress.getPort());
      } else {
         return null;
      }
   }

   @Override
   public int spr_u2556__u2018_/* $VF was: spr╖‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            if ((l = this.spr_u2031_.getInputStream().read(sprnzda.spr_u2550__u215F_/* $VF was: spr═⅟ */(abyte), i, j)) < 0) {
               l = 0;
            }
         } catch (Exception exception) {
            aint[0] = 10054;
            l = 0;
         }

         return l;
      } else {
         aint[0] = 10057;
         return l;
      }
   }

   @Override
   public int spr_u2589__u2018_/* $VF was: spr▉‘ */(byte[] abyte, int i, int j, int k, spretia[] aspretia, int[] aint) {
      return this.spr_u2556__u2018_/* $VF was: spr╖‘ */(abyte, i, j, k, aint);
   }

   @Override
   public int spr_u2521__u2018_/* $VF was: spr┡‘ */(byte[] abyte, int i, int j, int k, spryqia spryqia, int[] aint) {
      return this.spr_u252F__u2018_/* $VF was: spr┯‘ */(abyte, i, j, k, aint);
   }

   @Override
   public boolean spr_u233A__u2019_/* $VF was: spr⌺’ */() {
      return false;
   }

   @Override
   public void spr_u222B__u2019_/* $VF was: spr∫’ */(int i, int[] aint) {
      aint[0] = 10022;
   }

   @Override
   public int spr_u2522__u2019_/* $VF was: spr┢’ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public void spr_u2156__u2018_/* $VF was: spr⅖‘ */(boolean i, int[] aint) {
      aint[0] = 0;
      if (!i) {
         throw new sprmmia();
      }
   }

   @Override
   public sprwea spr_u21A0__u2019_/* $VF was: spr↠’ */(spryqia spryqia) {
      return this;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ == null ? -1 : this.spr_u2031_.toString().hashCode();
   }

   @Override
   public sprmja spr_u21AE__u2019_/* $VF was: spr↮’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public boolean spr_uFEFF__u2014__u2019_/* $VF was: spr﻿—’ */() {
      throw new spreica();
   }

   @Override
   public void spr_u2501__u2019_/* $VF was: spr━’ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u2031_ == null) {
         aint[0] = 10022;
      } else if (this.spr_u2031_.isConnected()) {
         aint[0] = 10056;
      } else {
         try {
            this.spr_u2031_
               .connect(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
         } catch (Exception exception) {
            aint[0] = 10061;
         }
      }
   }

   @Override
   public void spr_u3020__u2018_/* $VF was: spr〠‘ */(Selector selector, int i, spriwia spriwia, int[] aint) {
      throw new spreica();
   }

   @Override
   public void spr_u251B__u2018_/* $VF was: spr┛‘ */(int i, int j, byte[][] abyte, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   @Override
   public spriwia spr_u2520__u2019_/* $VF was: spr┠’ */(byte[][] abyte, int[] aint, sprmja sprmja) {
      return null;
   }

   @Override
   public sprmja spr_u2446__u2019_/* $VF was: spr⑆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public void spr_u2504__u2019_/* $VF was: spr┄’ */(int i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            switch (i) {
               case 0:

                  this.spr_u2031_.shutdownInput();
                  return;
               case 1:
                  this.spr_u2031_.shutdownOutput();
                  return;
               case 2:
                  this.spr_u2031_.shutdownInput();
                  this.spr_u2031_.shutdownOutput();
            }
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      } else {
         aint[0] = 10057;
      }
   }

   @Override
   public void spr_u253C__u2018_(int arg0, int arg1, java.lang.Object[] arg2, int[] arg3) {
      ((java.lang.Object[])(arg2))[0] = null;
      arg3[0] = 0;
      java.net.Socket recoveredValue0 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
      if (!(recoveredValue0 != null)) {
         arg3[0] = 10022;
         return;
      }
      switch ((int)(arg0)) {
         case 0: {
         int recoveredValue1 = (int)(arg1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               if (!(recoveredValue1 == 1)) {
                  arg3[0] = 10042;
                  return;
               }
               try {
                  int recoveredValue4 = 0;
                  int recoveredValue5 = 0;
                  switch ((int)(arg1)) {
                     case -129: {
                     int recoveredValue6 = (int)(recoveredValue4);
                     int recoveredValue7 = (int)(recoveredValue5);
                     com.spire.presentation.packages.sprytda recoveredValue8 = (com.spire.presentation.packages.sprytda)(this);
                     looprecoveredValue9: while (true) {
                        if (!(0 != 0)) {
                           java.net.Socket recoveredValue10 = ((com.spire.presentation.packages.sprytda)(recoveredValue8)).spr_u2031_;
                           int recoveredValue11 = ((java.net.Socket)(recoveredValue10)).getSoLinger();
                           int recoveredValue12 = recoveredValue11;
                           if (!(recoveredValue11 != -1)) {
                              java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(1));
                              java.lang.Object recoveredValue14 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue13));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue14;
                              return;
                           }
                           java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue16 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue15));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue16;
                           return;
                        }
                        int recoveredValue17 = (int)(recoveredValue6);
                        int recoveredValue18 = (int)(recoveredValue7);
                        com.spire.presentation.packages.sprytda recoveredValue19 = (com.spire.presentation.packages.sprytda)(recoveredValue8);
                        recoveredValue6 = recoveredValue17;
                        recoveredValue7 = recoveredValue18;
                        recoveredValue8 = recoveredValue19;
                        continue looprecoveredValue9;
                     }
                     }
                     case 1: {
                     java.net.Socket recoveredValue20 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     boolean recoveredValue21 = ((java.net.Socket)(recoveredValue20)).getTcpNoDelay();
                     boolean recoveredValue22 = recoveredValue21;
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue23 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue24 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue23));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue24;
                        return;
                     } else {
                        java.lang.Integer recoveredValue25 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue25));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue26;
                        return;
                     }
                     }
                     case 4: {
                     java.net.Socket recoveredValue27 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     boolean recoveredValue28 = ((java.net.Socket)(recoveredValue27)).getReuseAddress();
                     boolean recoveredValue29 = recoveredValue28;
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue30 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue31 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue30));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue31;
                        return;
                     } else {
                        java.lang.Integer recoveredValue32 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue33 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue32));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue33;
                        return;
                     }
                     }
                     case 8: {
                     java.net.Socket recoveredValue34 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     boolean recoveredValue35 = ((java.net.Socket)(recoveredValue34)).getKeepAlive();
                     boolean recoveredValue36 = recoveredValue35;
                     if ((recoveredValue36 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue37 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue38 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue37));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue38;
                        return;
                     } else {
                        java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue40 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue39));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue40;
                        return;
                     }
                     }
                     case 128: {
                     java.net.Socket recoveredValue41 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     int recoveredValue42 = ((java.net.Socket)(recoveredValue41)).getSoLinger();
                     int recoveredValue43 = recoveredValue42;
                     if (recoveredValue42 != -1) {
                        if (recoveredValue43 == 0) {
                           com.spire.presentation.packages.sprxria recoveredValue45 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue43));
                           com.spire.presentation.packages.sprxria recoveredValue46 = recoveredValue45;
                           ((java.lang.Object[])(arg2))[0] = recoveredValue46;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxria recoveredValue47 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue43));
                           com.spire.presentation.packages.sprxria recoveredValue48 = recoveredValue47;
                           ((java.lang.Object[])(arg2))[0] = recoveredValue48;
                           return;
                        }
                     } else {
                        int recoveredValue49 = 0;
                        if (recoveredValue49 == 0) {
                           com.spire.presentation.packages.sprxria recoveredValue51 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue49));
                           com.spire.presentation.packages.sprxria recoveredValue52 = recoveredValue51;
                           ((java.lang.Object[])(arg2))[0] = recoveredValue52;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxria recoveredValue53 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue49));
                           com.spire.presentation.packages.sprxria recoveredValue54 = recoveredValue53;
                           ((java.lang.Object[])(arg2))[0] = recoveredValue54;
                           return;
                        }
                     }
                     }
                     case 256: {
                     java.net.Socket recoveredValue55 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     boolean recoveredValue56 = ((java.net.Socket)(recoveredValue55)).getOOBInline();
                     boolean recoveredValue57 = recoveredValue56;
                     if ((recoveredValue57 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue58 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue59 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue58));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue59;
                        return;
                     } else {
                        java.lang.Integer recoveredValue60 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue61 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue60));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue61;
                        return;
                     }
                     }
                     case 4097: {
                     java.net.Socket recoveredValue62 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     int recoveredValue63 = ((java.net.Socket)(recoveredValue62)).getSendBufferSize();
                     int recoveredValue64 = recoveredValue63;
                     java.lang.Integer recoveredValue65 = java.lang.Integer.valueOf((int)(recoveredValue64));
                     java.lang.Object recoveredValue66 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue65));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue66;
                     return;
                     }
                     case 4098: {
                     java.net.Socket recoveredValue67 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     int recoveredValue68 = ((java.net.Socket)(recoveredValue67)).getReceiveBufferSize();
                     int recoveredValue69 = recoveredValue68;
                     java.lang.Integer recoveredValue70 = java.lang.Integer.valueOf((int)(recoveredValue69));
                     java.lang.Object recoveredValue71 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue70));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue71;
                     return;
                     }
                     case 4102: {
                     java.net.Socket recoveredValue72 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
                     int recoveredValue73 = ((java.net.Socket)(recoveredValue72)).getSoTimeout();
                     int recoveredValue74 = recoveredValue73;
                     java.lang.Integer recoveredValue75 = java.lang.Integer.valueOf((int)(recoveredValue74));
                     java.lang.Object recoveredValue76 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue75));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue76;
                     return;
                     }
                     default: {
                     arg3[0] = 10022;
                     return;
                     }
                  }
               } catch (java.lang.Exception recoveredValue77) {
                  arg3[0] = 10022;
                  ((java.lang.Object[])(arg2))[0] = null;
                  return;
               }
            }
         }
         }
         case 6: {
         if (!(arg1 == 1)) {
            arg3[0] = 10022;
            return;
         }
         try {
            int recoveredValue78 = 0;
            int recoveredValue79 = 0;
            switch ((int)(arg1)) {
               case -129: {
               int recoveredValue80 = (int)(recoveredValue78);
               int recoveredValue81 = (int)(recoveredValue79);
               com.spire.presentation.packages.sprytda recoveredValue82 = (com.spire.presentation.packages.sprytda)(this);
               looprecoveredValue83: while (true) {
                  if (!(0 != 0)) {
                     java.net.Socket recoveredValue84 = ((com.spire.presentation.packages.sprytda)(recoveredValue82)).spr_u2031_;
                     int recoveredValue85 = ((java.net.Socket)(recoveredValue84)).getSoLinger();
                     int recoveredValue86 = recoveredValue85;
                     if (!(recoveredValue85 != -1)) {
                        java.lang.Integer recoveredValue87 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue88 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue87));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue88;
                        return;
                     }
                     java.lang.Integer recoveredValue89 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue90 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue89));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue90;
                     return;
                  }
                  int recoveredValue91 = (int)(recoveredValue80);
                  int recoveredValue92 = (int)(recoveredValue81);
                  com.spire.presentation.packages.sprytda recoveredValue93 = (com.spire.presentation.packages.sprytda)(recoveredValue82);
                  recoveredValue80 = recoveredValue91;
                  recoveredValue81 = recoveredValue92;
                  recoveredValue82 = recoveredValue93;
                  continue looprecoveredValue83;
               }
               }
               case 1: {
               java.net.Socket recoveredValue94 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue95 = ((java.net.Socket)(recoveredValue94)).getTcpNoDelay();
               boolean recoveredValue96 = recoveredValue95;
               if ((recoveredValue96 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue97 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue98 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue97));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue98;
                  return;
               } else {
                  java.lang.Integer recoveredValue99 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue100 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue99));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue100;
                  return;
               }
               }
               case 4: {
               java.net.Socket recoveredValue101 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue102 = ((java.net.Socket)(recoveredValue101)).getReuseAddress();
               boolean recoveredValue103 = recoveredValue102;
               if ((recoveredValue103 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue104 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue105 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue104));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue105;
                  return;
               } else {
                  java.lang.Integer recoveredValue106 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue107 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue106));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue107;
                  return;
               }
               }
               case 8: {
               java.net.Socket recoveredValue108 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue109 = ((java.net.Socket)(recoveredValue108)).getKeepAlive();
               boolean recoveredValue110 = recoveredValue109;
               if ((recoveredValue110 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue111 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue112 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue111));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue112;
                  return;
               } else {
                  java.lang.Integer recoveredValue113 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue114 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue113));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue114;
                  return;
               }
               }
               case 128: {
               java.net.Socket recoveredValue115 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue116 = ((java.net.Socket)(recoveredValue115)).getSoLinger();
               int recoveredValue117 = recoveredValue116;
               if (recoveredValue116 != -1) {
                  if (recoveredValue117 == 0) {
                     com.spire.presentation.packages.sprxria recoveredValue119 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue117));
                     com.spire.presentation.packages.sprxria recoveredValue120 = recoveredValue119;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue120;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxria recoveredValue121 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue117));
                     com.spire.presentation.packages.sprxria recoveredValue122 = recoveredValue121;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue122;
                     return;
                  }
               } else {
                  int recoveredValue123 = 0;
                  if (recoveredValue123 == 0) {
                     com.spire.presentation.packages.sprxria recoveredValue125 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue123));
                     com.spire.presentation.packages.sprxria recoveredValue126 = recoveredValue125;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue126;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxria recoveredValue127 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue123));
                     com.spire.presentation.packages.sprxria recoveredValue128 = recoveredValue127;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue128;
                     return;
                  }
               }
               }
               case 256: {
               java.net.Socket recoveredValue129 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue130 = ((java.net.Socket)(recoveredValue129)).getOOBInline();
               boolean recoveredValue131 = recoveredValue130;
               if ((recoveredValue131 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue132 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue133 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue132));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue133;
                  return;
               } else {
                  java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue135 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue134));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue135;
                  return;
               }
               }
               case 4097: {
               java.net.Socket recoveredValue136 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue137 = ((java.net.Socket)(recoveredValue136)).getSendBufferSize();
               int recoveredValue138 = recoveredValue137;
               java.lang.Integer recoveredValue139 = java.lang.Integer.valueOf((int)(recoveredValue138));
               java.lang.Object recoveredValue140 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue139));
               ((java.lang.Object[])(arg2))[0] = recoveredValue140;
               return;
               }
               case 4098: {
               java.net.Socket recoveredValue141 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue142 = ((java.net.Socket)(recoveredValue141)).getReceiveBufferSize();
               int recoveredValue143 = recoveredValue142;
               java.lang.Integer recoveredValue144 = java.lang.Integer.valueOf((int)(recoveredValue143));
               java.lang.Object recoveredValue145 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue144));
               ((java.lang.Object[])(arg2))[0] = recoveredValue145;
               return;
               }
               case 4102: {
               java.net.Socket recoveredValue146 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue147 = ((java.net.Socket)(recoveredValue146)).getSoTimeout();
               int recoveredValue148 = recoveredValue147;
               java.lang.Integer recoveredValue149 = java.lang.Integer.valueOf((int)(recoveredValue148));
               java.lang.Object recoveredValue150 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue149));
               ((java.lang.Object[])(arg2))[0] = recoveredValue150;
               return;
               }
               default: {
               arg3[0] = 10022;
               return;
               }
            }
         } catch (java.lang.Exception recoveredValue151) {
            arg3[0] = 10022;
            ((java.lang.Object[])(arg2))[0] = null;
            return;
         }
         }
         case 17: {
         if (!(arg1 != 1)) {
            arg3[0] = 10042;
            return;
         }
         arg3[0] = 10022;
         return;
         }
         case 41: {
         arg3[0] = 10042;
         return;
         }
         default: {
         try {
            int recoveredValue152 = 0;
            int recoveredValue153 = 0;
            switch ((int)(arg1)) {
               case -129: {
               int recoveredValue154 = (int)(recoveredValue152);
               int recoveredValue155 = (int)(recoveredValue153);
               com.spire.presentation.packages.sprytda recoveredValue156 = (com.spire.presentation.packages.sprytda)(this);
               looprecoveredValue157: while (true) {
                  if (!(0 != 0)) {
                     java.net.Socket recoveredValue158 = ((com.spire.presentation.packages.sprytda)(recoveredValue156)).spr_u2031_;
                     int recoveredValue159 = ((java.net.Socket)(recoveredValue158)).getSoLinger();
                     int recoveredValue160 = recoveredValue159;
                     if (!(recoveredValue159 != -1)) {
                        java.lang.Integer recoveredValue161 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue162 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue161));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue162;
                        return;
                     }
                     java.lang.Integer recoveredValue163 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue164 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue163));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue164;
                     return;
                  }
                  int recoveredValue165 = (int)(recoveredValue154);
                  int recoveredValue166 = (int)(recoveredValue155);
                  com.spire.presentation.packages.sprytda recoveredValue167 = (com.spire.presentation.packages.sprytda)(recoveredValue156);
                  recoveredValue154 = recoveredValue165;
                  recoveredValue155 = recoveredValue166;
                  recoveredValue156 = recoveredValue167;
                  continue looprecoveredValue157;
               }
               }
               case 1: {
               java.net.Socket recoveredValue168 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue169 = ((java.net.Socket)(recoveredValue168)).getTcpNoDelay();
               boolean recoveredValue170 = recoveredValue169;
               if ((recoveredValue170 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue171 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue172 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue171));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue172;
                  return;
               } else {
                  java.lang.Integer recoveredValue173 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue174 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue173));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue174;
                  return;
               }
               }
               case 4: {
               java.net.Socket recoveredValue175 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue176 = ((java.net.Socket)(recoveredValue175)).getReuseAddress();
               boolean recoveredValue177 = recoveredValue176;
               if ((recoveredValue177 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue178 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue179 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue178));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue179;
                  return;
               } else {
                  java.lang.Integer recoveredValue180 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue181 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue180));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue181;
                  return;
               }
               }
               case 8: {
               java.net.Socket recoveredValue182 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue183 = ((java.net.Socket)(recoveredValue182)).getKeepAlive();
               boolean recoveredValue184 = recoveredValue183;
               if ((recoveredValue184 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue185 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue186 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue185));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue186;
                  return;
               } else {
                  java.lang.Integer recoveredValue187 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue188 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue187));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue188;
                  return;
               }
               }
               case 128: {
               java.net.Socket recoveredValue189 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue190 = ((java.net.Socket)(recoveredValue189)).getSoLinger();
               int recoveredValue191 = recoveredValue190;
               if (recoveredValue190 != -1) {
                  if (recoveredValue191 == 0) {
                     com.spire.presentation.packages.sprxria recoveredValue193 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue191));
                     com.spire.presentation.packages.sprxria recoveredValue194 = recoveredValue193;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue194;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxria recoveredValue195 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue191));
                     com.spire.presentation.packages.sprxria recoveredValue196 = recoveredValue195;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue196;
                     return;
                  }
               } else {
                  int recoveredValue197 = 0;
                  if (recoveredValue197 == 0) {
                     com.spire.presentation.packages.sprxria recoveredValue199 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue197));
                     com.spire.presentation.packages.sprxria recoveredValue200 = recoveredValue199;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue200;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxria recoveredValue201 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue197));
                     com.spire.presentation.packages.sprxria recoveredValue202 = recoveredValue201;
                     ((java.lang.Object[])(arg2))[0] = recoveredValue202;
                     return;
                  }
               }
               }
               case 256: {
               java.net.Socket recoveredValue203 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               boolean recoveredValue204 = ((java.net.Socket)(recoveredValue203)).getOOBInline();
               boolean recoveredValue205 = recoveredValue204;
               if ((recoveredValue205 ? 1 : 0) == 0) {
                  java.lang.Integer recoveredValue206 = java.lang.Integer.valueOf((int)(0));
                  java.lang.Object recoveredValue207 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue206));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue207;
                  return;
               } else {
                  java.lang.Integer recoveredValue208 = java.lang.Integer.valueOf((int)(1));
                  java.lang.Object recoveredValue209 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue208));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue209;
                  return;
               }
               }
               case 4097: {
               java.net.Socket recoveredValue210 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue211 = ((java.net.Socket)(recoveredValue210)).getSendBufferSize();
               int recoveredValue212 = recoveredValue211;
               java.lang.Integer recoveredValue213 = java.lang.Integer.valueOf((int)(recoveredValue212));
               java.lang.Object recoveredValue214 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue213));
               ((java.lang.Object[])(arg2))[0] = recoveredValue214;
               return;
               }
               case 4098: {
               java.net.Socket recoveredValue215 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue216 = ((java.net.Socket)(recoveredValue215)).getReceiveBufferSize();
               int recoveredValue217 = recoveredValue216;
               java.lang.Integer recoveredValue218 = java.lang.Integer.valueOf((int)(recoveredValue217));
               java.lang.Object recoveredValue219 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue218));
               ((java.lang.Object[])(arg2))[0] = recoveredValue219;
               return;
               }
               case 4102: {
               java.net.Socket recoveredValue220 = ((com.spire.presentation.packages.sprytda)(this)).spr_u2031_;
               int recoveredValue221 = ((java.net.Socket)(recoveredValue220)).getSoTimeout();
               int recoveredValue222 = recoveredValue221;
               java.lang.Integer recoveredValue223 = java.lang.Integer.valueOf((int)(recoveredValue222));
               java.lang.Object recoveredValue224 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue223));
               ((java.lang.Object[])(arg2))[0] = recoveredValue224;
               return;
               }
               default: {
               arg3[0] = 10022;
               return;
               }
            }
         } catch (java.lang.Exception recoveredValue225) {
            arg3[0] = 10022;
            ((java.lang.Object[])(arg2))[0] = null;
            return;
         }
         }
      }
   }

   @Override
   public boolean spr_u251C__u2019_/* $VF was: spr├’ */(int i, int j, spriwia spriwia, int[] aint) {
      aint[0] = 0;
      throw new sprrdia();
   }

   @Override
   public spryqia spr_u2547__u2018_/* $VF was: spr╇‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;
      if (this.spr_u2031_ != null && this.spr_u2031_.isBound()) {
         InetSocketAddress inetsocketaddress1;
         label25: {
            try {
               inetsocketaddress = (InetSocketAddress)this.spr_u2031_.getRemoteSocketAddress();
            } catch (Exception exception) {
               inetsocketaddress1 = inetsocketaddress = null;
               break label25;
            }

            inetsocketaddress1 = inetsocketaddress;
         }

         if (inetsocketaddress1 != null && inetsocketaddress.getAddress() != null && inetsocketaddress.getPort() > 0) {
            sprhtia sprhtia = spryvia.spr_u25A7__u2533_/* $VF was: spr▧┳ */(inetsocketaddress.getHostName());
            return new sprwxia(sprhtia.spr_u233A__u2328__uFEFF__u2014_/* $VF was: spr⌺⌨﻿— */()[0], inetsocketaddress.getPort());
         } else {
            aint[0] = 10057;
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public int spr_u257E__u2018_/* $VF was: spr╾‘ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public void spr_u2514__u2018_/* $VF was: spr└‘ */(int i, int j, Object object, byte[] abyte, int k, int[] aint) {
      aint[0] = 0;
      if (abyte != null) {
         aint[0] = -1;
         throw new sprrdia();
      }

      if (this.spr_u2031_ == null) {
         aint[0] = 10022;
      } else {
         switch (i) {
            case 0:

               if (j != 1) {
                  aint[0] = 10042;
                  return;
               }
               break;
            case 6:
               if (j != 1) {
                  aint[0] = 10022;
                  return;
               }
               break;
            case 17:
               if (j == 1) {
                  aint[0] = 10042;
                  return;
               }

               aint[0] = 10022;
               return;
            case 41:
               aint[0] = 10042;
               return;
         }

         try {
            boolean flag = false;
            int l = 0;
            switch (j) {
               case -129:

                  this.spr_u2031_.setSoLinger(false, 0);
                  return;
               case 1:
                  sprytda sprytda;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprytda = this;
                  } else {
                     flag = k != 0;
                     sprytda = this;
                  }

                  sprytda.spr_u2031_.setTcpNoDelay(flag);
                  return;
               case 4:
                  sprytda sprytdax;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprytdax = this;
                  } else {
                     flag = k != 0;
                     sprytdax = this;
                  }

                  sprytdax.spr_u2031_.setReuseAddress(flag);
                  return;
               case 8:
                  sprytda sprytdaxx;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprytdaxx = this;
                  } else {
                     flag = k != 0;
                     sprytdaxx = this;
                  }

                  sprytdaxx.spr_u2031_.setKeepAlive(flag);
                  return;
               case 128:
                  sprxria sprxria;
                  if ((sprxria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxria.class)) != null) {
                     this.spr_u2031_.setSoLinger(sprxria.spr_u2153__u2530_/* $VF was: spr⅓┰ */(), sprxria.spr_u257A__u224C__uFEFF__u2014_/* $VF was: spr╺≌﻿— */());
                     return;
                  }

                  aint[0] = 10022;
                  return;
               case 256:
                  sprytda sprytdaxxx;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprytdaxxx = this;
                  } else {
                     flag = k != 0;
                     sprytdaxxx = this;
                  }

                  sprytdaxxx.spr_u2031_.setOOBInline(flag);
                  return;
               case 4097:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u2031_.setSendBufferSize(l);
                  return;
               case 4098:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u2031_.setReceiveBufferSize(l);
                  return;
               case 4102:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u2031_.setSoTimeout(l);
                  return;
               default:
                  aint[0] = 10022;
            }
         } catch (Exception exception) {
            aint[0] = 10022;
            object = null;
         }
      }
   }

   @Override
   public int spr_u2540__u2019_/* $VF was: spr╀’ */(int[] aint) {
      int i = aint[0] = 0;
      if (this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            return this.spr_u2031_.getInputStream().available();
         } catch (Exception exception) {
            aint[0] = 10054;
            boolean flag = false;
            return 0;
         }
      } else {
         return i;
      }
   }

   @Override
   public int spr_u2578__u2018_/* $VF was: spr╸‘ */(int i, byte[] abyte, byte[] abyte1, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   @Override
   public sprwea spr_u25CD__u2018_/* $VF was: spr◍‘ */(int[] aint) {
      aint[0] = 10022;
      return null;
   }

   @Override
   public sprmja spr_u2587__u2018_/* $VF was: spr▇‘ */(spriwia spriwia, int i, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public void spr_u25A5__u2018_/* $VF was: spr▥‘ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u2031_ != null && !this.spr_u2031_.isBound() && !this.spr_u2031_.isConnected()) {
         try {
            this.spr_u2031_
               .bind(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
         } catch (Exception exception) {
            aint[0] = 10048;
         }
      } else {
         aint[0] = 10022;
      }
   }

   @Override
   public int spr_u252F__u2018_/* $VF was: spr┯‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            this.spr_u2031_.getOutputStream().write(sprnzda.spr_u2550__u215F_/* $VF was: spr═⅟ */(abyte), i, j);
            return j;
         } catch (Exception exception) {
            aint[0] = 10054;
            boolean flag = false;
            return 0;
         }
      } else {
         aint[0] = 10057;
         return l;
      }
   }

   @Override
   public void spr_u2505__u2018_/* $VF was: spr┅‘ */(int[] aint) {
      aint[0] = 0;

      try {
         if (this.spr_u2031_ != null) {
            this.spr_u2031_.close();
            this.spr_u2031_ = null;
            return;
         }
      } catch (Exception exception) {
         aint[0] = 10022;
      }
   }

   @Override
   public boolean spr_u2159__u2018_/* $VF was: spr⅙‘ */() {
      return false;
   }

   @Override
   public sprmja spr_u2339__u2019_/* $VF was: spr⌹’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   public sprytda(Socket socket) {
      this.spr_u2031_ = socket;
   }

   @Override
   public sprmja spr_u2506__u2019_/* $VF was: spr┆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }
}
